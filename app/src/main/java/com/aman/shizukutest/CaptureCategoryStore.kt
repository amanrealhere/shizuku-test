package com.aman.shizukutest

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.datastore.preferences.SharedPreferencesMigration
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import org.json.JSONArray
import org.json.JSONObject
import java.util.Collections
import java.util.UUID

private const val LEGACY_PREFERENCES = "capture_categories"
private val Context.captureCategoryDataStore by preferencesDataStore(
    name = "capture_categories",
    produceMigrations = { context ->
        listOf(SharedPreferencesMigration(context, LEGACY_PREFERENCES))
    }
)

fun interface CategoryOperationCallback {
    fun onComplete(category: CaptureCategoryStore.Category?, error: String?)
}

/** One source of truth for category definitions and the active selection. */
object CaptureCategoryStore {
    const val DEFAULT_DIRECTORY = "/storage/emulated/0/Pictures/Screenshot"
    private const val LEGACY_DEFAULT_DIRECTORY = "/storage/emulated/0/Pictures/Screenshot Test"
    const val MAX_CATEGORIES = 25

    class Category(
        @JvmField val id: String,
        @JvmField val name: String,
        @JvmField val path: String
    )

    class Snapshot(
        @JvmField val categories: List<Category>,
        @JvmField val activeCategoryId: String,
        @JvmField val loaded: Boolean,
        @JvmField val error: String
    )

    interface Listener {
        fun onCategoryStateChanged(snapshot: Snapshot)
    }

    fun interface ReadyCallback {
        fun onReady(snapshot: Snapshot)
    }

    private val categoriesKey = stringPreferencesKey("categories_json")
    private val activeKey = stringPreferencesKey("active_category_id")
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val mainHandler = Handler(Looper.getMainLooper())
    private val listeners = java.util.concurrent.CopyOnWriteArrayList<Listener>()
    private val readyCallbacks = java.util.concurrent.CopyOnWriteArrayList<ReadyCallback>()
    private val lock = Any()
    @Volatile private var initialized = false
    @Volatile private var currentSnapshot = Snapshot(emptyList(), "", false, "")

    @JvmStatic
    fun initialize(context: Context) {
        if (initialized) return
        synchronized(lock) {
            if (initialized) return
            initialized = true
            val store = context.applicationContext.captureCategoryDataStore
            scope.launch {
                while (isActive) {
                    try {
                        // Upgrade only categories that point to the former built-in default.
                        // User-defined destinations must remain exactly as the user configured them.
                        store.updateData { preferences ->
                            val saved = decode(preferences[categoriesKey] ?: "[]")
                            var changed = false
                            val migrated = saved.map { category ->
                                if (category.path == LEGACY_DEFAULT_DIRECTORY) {
                                    changed = true
                                    Category(category.id, category.name, DEFAULT_DIRECTORY)
                                } else category
                            }
                            if (changed) {
                                preferences.toMutablePreferences().apply {
                                    this[categoriesKey] = encode(migrated)
                                }.toPreferences()
                            } else preferences
                        }
                        store.data
                            .catch { error ->
                                publish(Snapshot(
                                    currentSnapshot.categories,
                                    currentSnapshot.activeCategoryId,
                                    false,
                                    "Could not read saved categories: " + safeMessage(error)
                                ))
                                throw error
                            }
                            .collect { preferences -> publish(snapshotFrom(preferences)) }
                        return@launch
                    } catch (error: Exception) {
                        Log.e("CaptureCategoryStore", "Category DataStore read failed; retrying.", error)
                        delay(1_000L)
                    }
                }
            }
        }
    }

    @JvmStatic fun getSnapshot(context: Context): Snapshot {
        initialize(context)
        return currentSnapshot
    }

    @JvmStatic fun addListener(context: Context, listener: Listener) {
        initialize(context)
        listeners.addIfAbsent(listener)
        mainHandler.post {
            if (listeners.contains(listener)) listener.onCategoryStateChanged(currentSnapshot)
        }
    }

    @JvmStatic fun removeListener(listener: Listener) { listeners.remove(listener) }

    @JvmStatic
    fun whenLoaded(context: Context, callback: ReadyCallback) {
        initialize(context)
        val immediate: Snapshot?
        synchronized(lock) {
            val current = currentSnapshot
            if (current.loaded || current.error.isNotEmpty()) immediate = current
            else {
                readyCallbacks.add(callback)
                immediate = null
            }
        }
        if (immediate != null) mainHandler.post { callback.onReady(immediate) }
    }
    @JvmStatic fun getAll(context: Context): List<Category> = getSnapshot(context).categories

    @JvmStatic
    fun getById(context: Context, id: String?): Category? {
        if (id.isNullOrEmpty()) return null
        return getSnapshot(context).categories.firstOrNull { it.id == id }
    }

    @JvmStatic
    fun getActive(context: Context): Category? {
        val state = getSnapshot(context)
        return state.categories.firstOrNull { it.id == state.activeCategoryId }
    }

    @JvmStatic fun getActivePath(context: Context): String = getActive(context)?.path ?: DEFAULT_DIRECTORY
    @JvmStatic fun getActiveId(context: Context): String = getActive(context)?.id ?: ""
    @JvmStatic fun getActiveName(context: Context): String = getActive(context)?.name ?: "Default"

    @JvmStatic
    fun setActive(context: Context, id: String?, callback: CategoryOperationCallback?) {
        execute(context, callback) { store ->
            var selected: Category? = null
            store.updateData { current ->
                val all = decode(current[categoriesKey] ?: "[]")
                val mutable = current.toMutablePreferences()
                if (id.isNullOrEmpty()) mutable.remove(activeKey)
                else {
                    selected = all.firstOrNull { it.id == id }
                        ?: throw IllegalArgumentException("Category no longer exists.")
                    mutable[activeKey] = id
                }
                mutable.toPreferences()
            }
            selected
        }
    }

    @JvmStatic
    fun add(context: Context, name: String, path: String, callback: CategoryOperationCallback?) {
        execute(context, callback) { store ->
            var created: Category? = null
            store.updateData { current ->
                val safeName = validateName(name)
                val safePath = normalizePath(path)
                val all = decode(current[categoriesKey] ?: "[]").toMutableList()
                if (all.size >= MAX_CATEGORIES) throw IllegalStateException("You can create up to 25 categories.")
                if (all.any { it.name.equals(safeName, ignoreCase = true) }) {
                    throw IllegalArgumentException("A category with that name already exists.")
                }
                created = Category(UUID.randomUUID().toString(), safeName, safePath)
                all.add(created!!)
                current.toMutablePreferences().apply { this[categoriesKey] = encode(all) }.toPreferences()
            }
            created
        }
    }

    @JvmStatic
    fun rename(context: Context, id: String, name: String, path: String,
               callback: CategoryOperationCallback?) {
        execute(context, callback) { store ->
            var updated: Category? = null
            store.updateData { current ->
                val safeName = validateName(name)
                val safePath = normalizePath(path)
                val all = decode(current[categoriesKey] ?: "[]").toMutableList()
                val index = all.indexOfFirst { it.id == id }
                if (index < 0) throw IllegalArgumentException("Category no longer exists.")
                if (all.any { it.id != id && it.name.equals(safeName, ignoreCase = true) }) {
                    throw IllegalArgumentException("A category with that name already exists.")
                }
                updated = Category(id, safeName, safePath)
                all[index] = updated!!
                current.toMutablePreferences().apply { this[categoriesKey] = encode(all) }.toPreferences()
            }
            updated
        }
    }

    @JvmStatic
    fun delete(context: Context, id: String, callback: CategoryOperationCallback?) {
        execute(context, callback) { store ->
            var deleted: Category? = null
            store.updateData { current ->
                val all = decode(current[categoriesKey] ?: "[]").toMutableList()
                val index = all.indexOfFirst { it.id == id }
                if (index < 0) return@updateData current
                deleted = all.removeAt(index)
                current.toMutablePreferences().apply {
                    this[categoriesKey] = encode(all)
                    if (this[activeKey] == id) remove(activeKey)
                }.toPreferences()
            }
            deleted
        }
    }

    private fun execute(
        context: Context,
        callback: CategoryOperationCallback?,
        operation: suspend (androidx.datastore.core.DataStore<Preferences>) -> Category?
    ) {
        initialize(context)
        val store = context.applicationContext.captureCategoryDataStore
        scope.launch {
            try {
                val category = operation(store)
                mainHandler.post { callback?.onComplete(category, null) }
            } catch (error: Exception) {
                Log.e("CaptureCategoryStore", "Category operation failed.", error)
                mainHandler.post { callback?.onComplete(null, safeMessage(error)) }
            }
        }
    }

    private fun publish(snapshot: Snapshot) {
        val ready = ArrayList<ReadyCallback>()
        synchronized(lock) {
            currentSnapshot = snapshot
            if (snapshot.loaded || snapshot.error.isNotEmpty()) {
                ready.addAll(readyCallbacks)
                readyCallbacks.clear()
            }
        }
        mainHandler.post {
            listeners.forEach { listener ->
                try { listener.onCategoryStateChanged(snapshot) }
                catch (error: Exception) { Log.e("CaptureCategoryStore", "Category listener failed.", error) }
            }
            ready.forEach { callback ->
                try { callback.onReady(snapshot) }
                catch (error: Exception) { Log.e("CaptureCategoryStore", "Category-ready callback failed.", error) }
            }
        }
    }

    private fun snapshotFrom(preferences: Preferences): Snapshot {
        val all = decode(preferences[categoriesKey] ?: "[]")
        val storedId = preferences[activeKey] ?: ""
        val activeId = if (all.any { it.id == storedId }) storedId else ""
        return Snapshot(Collections.unmodifiableList(all), activeId, true, "")
    }

    private fun decode(raw: String): List<Category> {
        val result = ArrayList<Category>()
        try {
            val array = JSONArray(raw)
            for (index in 0 until array.length()) {
                val item = array.optJSONObject(index) ?: continue
                val id = item.optString("id", "")
                val name = item.optString("name", "").trim()
                val path = item.optString("path", "").trim()
                if (id.isNotEmpty() && name.isNotEmpty() && isValidAbsolutePath(path)) {
                    result.add(Category(id, name, path))
                }
            }
        } catch (error: Exception) {
            Log.e("CaptureCategoryStore", "Saved category JSON is invalid.", error)
        }
        return result
    }

    private fun encode(categories: List<Category>): String {
        val array = JSONArray()
        categories.forEach { category ->
            array.put(JSONObject().put("id", category.id).put("name", category.name).put("path", category.path))
        }
        return array.toString()
    }

    private fun validateName(name: String?): String {
        val value = name?.trim().orEmpty()
        if (value.isEmpty()) throw IllegalArgumentException("Enter a category name.")
        if (value.length > 48) throw IllegalArgumentException("Category names must be 48 characters or fewer.")
        return value
    }

    @JvmStatic
    fun isValidAbsolutePath(path: String?): Boolean {
        if (path == null) return false
        val value = path.trim()
        if (!value.startsWith("/") || value.length < 2 || value.indexOf(0.toChar()) >= 0) return false
        return value.split("/").none { it == ".." || it == "." }
    }

    @JvmStatic
    fun normalizePath(path: String?): String {
        var value = path?.trim().orEmpty()
        if (!isValidAbsolutePath(value)) {
            throw IllegalArgumentException("Enter an absolute directory path beginning with /.")
        }
        value = value.replace(Regex("/+"), "/").trimEnd('/')
        if (value.isEmpty()) value = "/"
        if (value == "/") throw IllegalArgumentException("The filesystem root cannot be a screenshot destination.")
        return value
    }

    private fun safeMessage(error: Throwable): String =
        error.message?.takeIf { it.isNotBlank() } ?: error.javaClass.simpleName
}
