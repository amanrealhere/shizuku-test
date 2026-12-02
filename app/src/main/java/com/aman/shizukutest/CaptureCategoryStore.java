package com.aman.shizukutest;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.provider.DocumentsContract;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/** Persistent category configuration. Category deletion never touches destination files. */
public final class CaptureCategoryStore {
    public static final String DEFAULT_DIRECTORY =
            "/storage/emulated/0/Pictures/Screenshot Test";
    private static final String PREFS = "capture_categories";
    private static final String KEY_LIST = "categories_json";
    private static final String KEY_ACTIVE = "active_category_id";
    public static final int MAX_CATEGORIES = 30;

    public static final class Category {
        public final String id;
        public final String name;
        public final String path;
        public Category(String id, String name, String path) {
            this.id = id; this.name = name; this.path = path;
        }
    }

    private CaptureCategoryStore() {}

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static synchronized List<Category> getAll(Context context) {
        List<Category> result = new ArrayList<>();
        try {
            JSONArray array = new JSONArray(prefs(context).getString(KEY_LIST, "[]"));
            for (int i = 0; i < array.length(); i++) {
                JSONObject item = array.optJSONObject(i);
                if (item == null) continue;
                String id = item.optString("id", "");
                String name = item.optString("name", "").trim();
                String path = item.optString("path", "").trim();
                if (!id.isEmpty() && !name.isEmpty() && isValidAbsolutePath(path)) {
                    result.add(new Category(id, name, path));
                }
            }
        } catch (Exception ignored) {}
        return result;
    }

    public static synchronized Category getById(Context context, String id) {
        if (id == null || id.isEmpty()) return null;
        for (Category category : getAll(context)) {
            if (id.equals(category.id)) return category;
        }
        return null;
    }

    public static synchronized Category getActive(Context context) {
        return getById(context, prefs(context).getString(KEY_ACTIVE, ""));
    }

    public static synchronized String getActivePath(Context context) {
        Category active = getActive(context);
        return active == null ? DEFAULT_DIRECTORY : active.path;
    }

    public static synchronized String getActiveId(Context context) {
        Category active = getActive(context);
        return active == null ? "" : active.id;
    }

    public static synchronized String getActiveName(Context context) {
        Category active = getActive(context);
        return active == null ? "" : active.name;
    }

    public static synchronized Category add(Context context, String name, String path)
            throws Exception {
        String safeName = name == null ? "" : name.trim();
        String safePath = normalizePath(path);
        if (safeName.isEmpty()) throw new IllegalArgumentException("Enter a category name.");
        if (safeName.length() > 48) throw new IllegalArgumentException("Category names must be 48 characters or fewer.");
        List<Category> all = getAll(context);
        if (all.size() >= MAX_CATEGORIES) throw new IllegalStateException("You can create up to 30 categories.");
        for (Category item : all) {
            if (item.name.equalsIgnoreCase(safeName)) throw new IllegalArgumentException("A category with that name already exists.");
        }
        Category created = new Category(UUID.randomUUID().toString(), safeName, safePath);
        all.add(created);
        save(context, all);
        return created;
    }

    public static synchronized void rename(Context context, String id, String name, String path)
            throws Exception {
        String safeName = name == null ? "" : name.trim();
        String safePath = normalizePath(path);
        if (safeName.isEmpty() || safeName.length() > 48) throw new IllegalArgumentException("Enter a category name (up to 48 characters).");
        List<Category> all = getAll(context);
        boolean found = false;
        for (int i = 0; i < all.size(); i++) {
            Category item = all.get(i);
            if (!item.id.equals(id) && item.name.equalsIgnoreCase(safeName)) {
                throw new IllegalArgumentException("A category with that name already exists.");
            }
            if (item.id.equals(id)) {
                all.set(i, new Category(id, safeName, safePath));
                found = true;
            }
        }
        if (!found) throw new IllegalArgumentException("Category no longer exists.");
        save(context, all);
    }

    public static synchronized void delete(Context context, String id) throws Exception {
        List<Category> all = getAll(context);
        boolean removed = false;
        for (int i = all.size() - 1; i >= 0; i--) {
            if (all.get(i).id.equals(id)) {
                all.remove(i); removed = true;
            }
        }
        if (!removed) return;
        SharedPreferences.Editor editor = prefs(context).edit();
        editor.putString(KEY_LIST, toJson(all).toString());
        if (id.equals(editorPrefActive(context))) editor.remove(KEY_ACTIVE);
        editor.apply();
    }

    public static synchronized void setActive(Context context, String id) {
        if (id == null || id.isEmpty()) {
            prefs(context).edit().remove(KEY_ACTIVE).apply();
            return;
        }
        if (getById(context, id) != null) prefs(context).edit().putString(KEY_ACTIVE, id).apply();
    }

    public static boolean isValidAbsolutePath(String path) {
        if (path == null || !path.startsWith("/") || path.length() < 2
                || path.indexOf('\u0000') >= 0) return false;
        String[] parts = path.split("/");
        for (String part : parts) if ("..".equals(part)) return false;
        return true;
    }

    public static String normalizePath(String path) {
        String value = path == null ? "" : path.trim();
        if (!isValidAbsolutePath(value)) throw new IllegalArgumentException("Enter a valid absolute path beginning with /.");
        while (value.length() > 1 && value.endsWith("/")) value = value.substring(0, value.length() - 1);
        if ("/".equals(value)) throw new IllegalArgumentException("The filesystem root cannot be a screenshot destination.");
        return value;
    }

    /** Resolves only Android's local external-storage DocumentsProvider IDs to real paths. */
    public static String resolveDocumentsTreePath(Uri treeUri) {
        if (treeUri == null || !"com.android.externalstorage.documents".equals(treeUri.getAuthority())) return null;
        try {
            String documentId = DocumentsContract.getTreeDocumentId(treeUri);
            int separator = documentId.indexOf(':');
            if (separator <= 0) return null;
            String volume = documentId.substring(0, separator);
            String relative = documentId.substring(separator + 1);
            String root = "primary".equalsIgnoreCase(volume)
                    ? "/storage/emulated/0"
                    : "/storage/" + volume;
            String resolved = relative.isEmpty() ? root : root + "/" + relative;
            return normalizePath(resolved);
        } catch (Exception ignored) {
            return null;
        }
    }

    private static String editorPrefActive(Context context) {
        return prefs(context).getString(KEY_ACTIVE, "");
    }

    private static JSONArray toJson(List<Category> categories) throws Exception {
        JSONArray array = new JSONArray();
        for (Category item : categories) {
            JSONObject object = new JSONObject();
            object.put("id", item.id);
            object.put("name", item.name);
            object.put("path", item.path);
            array.put(object);
        }
        return array;
    }

    private static void save(Context context, List<Category> categories) throws Exception {
        prefs(context).edit().putString(KEY_LIST, toJson(categories).toString()).apply();
    }
}
