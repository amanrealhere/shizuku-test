package androidx.room;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.concurrent.CloseBarrier;
import androidx.room.support.AutoCloser;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteDriver;
import androidx.sqlite.p018db.SupportSQLiteDatabase;
import androidx.sqlite.p018db.SupportSQLiteOpenHelper;
import androidx.sqlite.p018db.SupportSQLiteQuery;
import androidx.sqlite.p018db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import kotlinx.coroutines.AbstractC6422a;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;
import lu.C6862k;
import lu.InterfaceC6854c;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7340w;
import mu.C7341x;
import p004a3.C0080h;
import p007a6.AbstractC0118a;
import p008a7.C0119a;
import p008a7.C0153r;
import p021ay.AbstractC0878d0;
import p021ay.C0921r1;
import p021ay.C0940y;
import p021ay.ExecutorC0896j0;
import p029b6.AbstractC1072a;
import p029b6.AbstractC1073b;
import p113e6.InterfaceC4197a;
import p186h6.C5325a;
import p203hy.C5518c;
import p405qu.C8699c;
import p405qu.InterfaceC8701e;
import p474u9.AbstractC10184l7;
import p474u9.AbstractC10319z;
import p545x9.AbstractC11960z6;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12329bf;
import p578y9.AbstractC12489ke;
import p578y9.AbstractC12670uf;

/* JADX INFO: loaded from: classes.dex */
public abstract class RoomDatabase {
    public static final Companion Companion = new Companion();
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;
    private AutoCloser autoCloser;
    private DatabaseConfiguration configuration;
    private RoomConnectionManager connectionManager;
    private CoroutineScope coroutineScope;
    private Executor internalQueryExecutor;
    private InvalidationTracker internalTracker;
    private Executor internalTransactionExecutor;
    protected List<? extends C0119a> mCallbacks;
    protected volatile SupportSQLiteDatabase mDatabase;
    private CoroutineContext transactionContext;
    private final CloseBarrier closeBarrier = new CloseBarrier(new C0648i0(0, this, RoomDatabase.class, "onClosed", "onClosed()V", 0, 0));
    private final ThreadLocal<CoroutineContext> suspendingTransactionContext = new ThreadLocal<>();
    private final Map<KClass, Object> typeConverters = new LinkedHashMap();
    private boolean useTempTrackingTable = true;

    public static final class Companion {
    }

    public static final void access$onClosed(RoomDatabase roomDatabase) throws Exception {
        CoroutineScope coroutineScope = roomDatabase.coroutineScope;
        if (coroutineScope == null) {
            AbstractC6405j.m14283k("coroutineScope");
            throw null;
        }
        AbstractC0878d0.m2368j(coroutineScope, null);
        C0674s c0674s = roomDatabase.getInvalidationTracker().f3109i;
        if (c0674s != null && c0674s.f3285e.compareAndSet(false, true)) {
            InvalidationTracker invalidationTracker = c0674s.f3282b;
            C0080h observer = c0674s.f3289i;
            AbstractC6405j.m14278f(observer, "observer");
            ReentrantLock reentrantLock = invalidationTracker.f3105e;
            reentrantLock.lock();
            try {
                C0686y c0686y = (C0686y) invalidationTracker.f3104d.remove(observer);
                reentrantLock.unlock();
                if (c0686y != null) {
                    C0667o1 c0667o1 = invalidationTracker.f3103c;
                    int[] tableIds = c0686y.f3322b;
                    c0667o1.getClass();
                    AbstractC6405j.m14278f(tableIds, "tableIds");
                    if (c0667o1.f3269h.m2095b(tableIds)) {
                        AbstractC12329bf.m21859a(new C0659m(invalidationTracker, null, 0));
                    }
                }
                try {
                    InterfaceC0653k interfaceC0653k = c0674s.f3287g;
                    if (interfaceC0653k != null) {
                        interfaceC0653k.mo2075F(c0674s.f3290j, c0674s.f3286f);
                    }
                } catch (RemoteException e2) {
                    Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e2);
                }
                c0674s.f3283c.unbindService(c0674s.f3291k);
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        RoomConnectionManager roomConnectionManager = roomDatabase.connectionManager;
        if (roomConnectionManager == null) {
            AbstractC6405j.m14283k("connectionManager");
            throw null;
        }
        roomConnectionManager.f3118f.close();
        SupportSQLiteOpenHelper supportSQLiteOpenHelper = roomConnectionManager.f3119g;
        if (supportSQLiteOpenHelper != null) {
            supportSQLiteOpenHelper.close();
        }
    }

    @InterfaceC6854c
    public static /* synthetic */ void getMCallbacks$annotations() {
    }

    @InterfaceC6854c
    public static /* synthetic */ void getMDatabase$annotations() {
    }

    public static /* synthetic */ Cursor query$default(RoomDatabase roomDatabase, SupportSQLiteQuery supportSQLiteQuery, CancellationSignal cancellationSignal, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i11 & 2) != 0) {
            cancellationSignal = null;
        }
        return roomDatabase.query(supportSQLiteQuery, cancellationSignal);
    }

    /* JADX INFO: renamed from: a */
    public final Object m2047a(Function0 function0) {
        if (!inCompatibilityMode()) {
            return AbstractC10319z.m19575c(this, false, true, new C0636e0(0, function0));
        }
        beginTransaction();
        try {
            Object objInvoke = function0.invoke();
            setTransactionSuccessful();
            return objInvoke;
        } finally {
            endTransaction();
        }
    }

    public final void addTypeConverter$room_runtime(KClass kclass, Object converter) {
        AbstractC6405j.m14278f(kclass, "kclass");
        AbstractC6405j.m14278f(converter, "converter");
        this.typeConverters.put(kclass, converter);
    }

    public void assertNotMainThread() {
        if (!this.allowMainThreadQueries && isMainThread$room_runtime()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (!inCompatibilityMode() || inTransaction()) {
            return;
        }
        CoroutineContext coroutineContext = this.suspendingTransactionContext.get();
        if ((coroutineContext != null ? (C0689z0) coroutineContext.mo2090U(C0689z0.f3325b) : null) != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @InterfaceC6854c
    public void beginTransaction() {
        assertNotMainThread();
        assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = getOpenHelper().getWritableDatabase();
        if (!writableDatabase.inTransaction()) {
            InvalidationTracker invalidationTracker = getInvalidationTracker();
            invalidationTracker.getClass();
            AbstractC12329bf.m21859a(new C0659m(invalidationTracker, null, 1));
        }
        if (writableDatabase.isWriteAheadLoggingEnabled()) {
            writableDatabase.beginTransactionNonExclusive();
        } else {
            writableDatabase.beginTransaction();
        }
    }

    public abstract void clearAllTables();

    public void close() throws Exception {
        CloseBarrier closeBarrier = this.closeBarrier;
        synchronized (closeBarrier) {
            if (closeBarrier.f3138c.compareAndSet(false, true)) {
                while (closeBarrier.f3137b.get() != 0) {
                }
                closeBarrier.f3136a.invoke();
            }
        }
    }

    public SupportSQLiteStatement compileStatement(String sql) {
        AbstractC6405j.m14278f(sql, "sql");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().getWritableDatabase().compileStatement(sql);
    }

    public List<AbstractC0118a> createAutoMigrations(Map<KClass, Object> autoMigrationSpecs) {
        AbstractC6405j.m14278f(autoMigrationSpecs, "autoMigrationSpecs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7315c0.m15647a(autoMigrationSpecs.size()));
        Iterator<T> it = autoMigrationSpecs.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(AbstractC12670uf.m22192b((KClass) entry.getKey()), entry.getValue());
        }
        return getAutoMigrations(linkedHashMap);
    }

    public final RoomConnectionManager createConnectionManager$room_runtime(DatabaseConfiguration configuration) {
        AbstractC0675s0 abstractC0675s0;
        AbstractC6405j.m14278f(configuration, "configuration");
        try {
            RoomOpenDelegateMarker roomOpenDelegateMarkerCreateOpenDelegate = createOpenDelegate();
            AbstractC6405j.m14276d(roomOpenDelegateMarkerCreateOpenDelegate, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate");
            abstractC0675s0 = (AbstractC0675s0) roomOpenDelegateMarkerCreateOpenDelegate;
        } catch (C6862k unused) {
            abstractC0675s0 = null;
        }
        return abstractC0675s0 == null ? new RoomConnectionManager(configuration, new C0624a0(1, this), new C0651j0(2, this, AbstractC0669p0.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, 0)) : new RoomConnectionManager(configuration, abstractC0675s0, new C0651j0(2, this, AbstractC0669p0.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, 1));
    }

    public abstract InvalidationTracker createInvalidationTracker();

    public RoomOpenDelegateMarker createOpenDelegate() {
        throw new C6862k();
    }

    @InterfaceC6854c
    public SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration config) {
        AbstractC6405j.m14278f(config, "config");
        throw new C6862k();
    }

    @InterfaceC6854c
    public void endTransaction() {
        getOpenHelper().getWritableDatabase().endTransaction();
        if (inTransaction()) {
            return;
        }
        InvalidationTracker invalidationTracker = getInvalidationTracker();
        invalidationTracker.f3103c.m2083e(invalidationTracker.f3106f, invalidationTracker.f3107g);
    }

    @InterfaceC6854c
    public List<AbstractC0118a> getAutoMigrations(Map<Class<Object>, Object> autoMigrationSpecs) {
        AbstractC6405j.m14278f(autoMigrationSpecs, "autoMigrationSpecs");
        return C7339v.f30921a;
    }

    public final CloseBarrier getCloseBarrier$room_runtime() {
        return this.closeBarrier;
    }

    public final CoroutineScope getCoroutineScope() {
        CoroutineScope coroutineScope = this.coroutineScope;
        if (coroutineScope != null) {
            return coroutineScope;
        }
        AbstractC6405j.m14283k("coroutineScope");
        throw null;
    }

    public final SQLiteDriver getDriver() {
        DatabaseConfiguration databaseConfiguration = this.configuration;
        if (databaseConfiguration == null) {
            AbstractC6405j.m14283k("configuration");
            throw null;
        }
        SQLiteDriver sQLiteDriver = databaseConfiguration.f3098t;
        if (sQLiteDriver != null) {
            return sQLiteDriver;
        }
        throw new IllegalStateException("No SQLiteDriver was configured with Room.");
    }

    public InvalidationTracker getInvalidationTracker() {
        InvalidationTracker invalidationTracker = this.internalTracker;
        if (invalidationTracker != null) {
            return invalidationTracker;
        }
        AbstractC6405j.m14283k("internalTracker");
        throw null;
    }

    public SupportSQLiteOpenHelper getOpenHelper() {
        RoomConnectionManager roomConnectionManager = this.connectionManager;
        if (roomConnectionManager == null) {
            AbstractC6405j.m14283k("connectionManager");
            throw null;
        }
        SupportSQLiteOpenHelper supportSQLiteOpenHelper = roomConnectionManager.f3119g;
        if (supportSQLiteOpenHelper != null) {
            return supportSQLiteOpenHelper;
        }
        throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
    }

    public final String getPath() {
        DatabaseConfiguration databaseConfiguration = this.configuration;
        if (databaseConfiguration == null) {
            AbstractC6405j.m14283k("configuration");
            throw null;
        }
        String str = databaseConfiguration.f3080b;
        if (str == null) {
            return null;
        }
        if (databaseConfiguration != null) {
            return databaseConfiguration.f3079a.getDatabasePath(str).getPath();
        }
        AbstractC6405j.m14283k("configuration");
        throw null;
    }

    public final CoroutineContext getQueryContext() {
        CoroutineScope coroutineScope = this.coroutineScope;
        if (coroutineScope != null) {
            return coroutineScope.mo1514d();
        }
        AbstractC6405j.m14283k("coroutineScope");
        throw null;
    }

    public Executor getQueryExecutor() {
        Executor executor = this.internalQueryExecutor;
        if (executor != null) {
            return executor;
        }
        AbstractC6405j.m14283k("internalQueryExecutor");
        throw null;
    }

    public Set<KClass> getRequiredAutoMigrationSpecClasses() {
        Set<Class<Object>> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(requiredAutoMigrationSpecs, 10));
        Iterator<T> it = requiredAutoMigrationSpecs.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC12670uf.m22195e((Class) it.next()));
        }
        return AbstractC7332o.m15711A0(arrayList);
    }

    @InterfaceC6854c
    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return C7341x.f30923a;
    }

    public Map<KClass, List<KClass>> getRequiredTypeConverterClasses() {
        Set<Map.Entry<Class<?>, List<Class<?>>>> setEntrySet = getRequiredTypeConverters().entrySet();
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(setEntrySet, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            KClass kClassM22195e = AbstractC12670uf.m22195e(cls);
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(AbstractC12670uf.m22195e((Class) it2.next()));
            }
            linkedHashMap.put(kClassM22195e, arrayList);
        }
        return linkedHashMap;
    }

    public final Map<KClass, List<KClass>> getRequiredTypeConverterClassesMap$room_runtime() {
        return getRequiredTypeConverterClasses();
    }

    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return C7340w.f30922a;
    }

    public final ThreadLocal<CoroutineContext> getSuspendingTransactionContext() {
        return this.suspendingTransactionContext;
    }

    public final CoroutineContext getTransactionContext$room_runtime() {
        CoroutineContext coroutineContext = this.transactionContext;
        if (coroutineContext != null) {
            return coroutineContext;
        }
        AbstractC6405j.m14283k("transactionContext");
        throw null;
    }

    public Executor getTransactionExecutor() {
        Executor executor = this.internalTransactionExecutor;
        if (executor != null) {
            return executor;
        }
        AbstractC6405j.m14283k("internalTransactionExecutor");
        throw null;
    }

    @InterfaceC6854c
    public <T> T getTypeConverter(Class<T> klass) {
        AbstractC6405j.m14278f(klass, "klass");
        return (T) this.typeConverters.get(AbstractC12670uf.m22195e(klass));
    }

    public final boolean getUseTempTrackingTable$room_runtime() {
        return this.useTempTrackingTable;
    }

    public final boolean inCompatibilityMode() {
        RoomConnectionManager roomConnectionManager = this.connectionManager;
        if (roomConnectionManager != null) {
            return roomConnectionManager.f3119g != null;
        }
        AbstractC6405j.m14283k("connectionManager");
        throw null;
    }

    public boolean inTransaction() {
        return isOpenInternal$room_runtime() && getOpenHelper().getWritableDatabase().inTransaction();
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x006c A[LOOP:0: B:3:0x0038->B:16:0x006c, LOOP_END] */
    public void init(DatabaseConfiguration configuration) {
        Executor executorC0896j0;
        CoroutineContext coroutineContextMo1514d;
        boolean zContainsKey;
        int i11;
        int i12;
        AbstractC6405j.m14278f(configuration, "configuration");
        String str = configuration.f3080b;
        Intent intent = configuration.f3088j;
        CoroutineContext coroutineContext = configuration.f3099u;
        this.configuration = configuration;
        this.useTempTrackingTable = configuration.f3100v;
        this.connectionManager = createConnectionManager$room_runtime(configuration);
        this.internalTracker = createInvalidationTracker();
        C0645h0 c0645h0 = configuration.f3082d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<KClass> requiredAutoMigrationSpecClasses = getRequiredAutoMigrationSpecClasses();
        List list = configuration.f3096r;
        int size = list.size();
        boolean[] zArr = new boolean[size];
        Iterator<KClass> it = requiredAutoMigrationSpecClasses.iterator();
        while (true) {
            int i13 = -1;
            if (!it.hasNext()) {
                int size2 = list.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i14 = size2 - 1;
                        if (size2 >= size || !zArr[size2]) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        }
                        if (i14 < 0) {
                            break;
                        } else {
                            size2 = i14;
                        }
                    }
                }
                for (AbstractC0118a abstractC0118a : createAutoMigrations(linkedHashMap)) {
                    int i15 = abstractC0118a.f305a;
                    int i16 = abstractC0118a.f306b;
                    LinkedHashMap linkedHashMap2 = c0645h0.f3181a;
                    if (linkedHashMap2.containsKey(Integer.valueOf(i15))) {
                        Map map = (Map) linkedHashMap2.get(Integer.valueOf(i15));
                        if (map == null) {
                            map = C7340w.f30922a;
                        }
                        zContainsKey = map.containsKey(Integer.valueOf(i16));
                    } else {
                        zContainsKey = false;
                    }
                    if (!zContainsKey) {
                        c0645h0.m2073a(abstractC0118a);
                    }
                }
                Map<KClass, List<KClass>> requiredTypeConverterClassesMap$room_runtime = getRequiredTypeConverterClassesMap$room_runtime();
                List list2 = configuration.f3095q;
                boolean[] zArr2 = new boolean[list2.size()];
                for (Map.Entry<KClass, List<KClass>> entry : requiredTypeConverterClassesMap$room_runtime.entrySet()) {
                    KClass key = entry.getKey();
                    for (KClass kClass : entry.getValue()) {
                        int size3 = list2.size() - 1;
                        if (size3 < 0) {
                            size3 = -1;
                            break;
                        }
                        while (true) {
                            int i17 = size3 - 1;
                            if (kClass.mo14270n(list2.get(size3))) {
                                zArr2[size3] = true;
                                break;
                            } else {
                                if (i17 < 0) {
                                    size3 = -1;
                                    break;
                                }
                                size3 = i17;
                            }
                        }
                        if (size3 < 0) {
                            throw new IllegalArgumentException(("A required type converter (" + kClass.mo14266i() + ") for " + key.mo14266i() + " is missing in the database configuration.").toString());
                        }
                        addTypeConverter$room_runtime(kClass, list2.get(size3));
                    }
                }
                int size4 = list2.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i18 = size4 - 1;
                        if (!zArr2[size4]) {
                            throw new IllegalArgumentException("Unexpected type converter " + list2.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                        }
                        if (i18 < 0) {
                            break;
                        } else {
                            size4 = i18;
                        }
                    }
                }
                SupportSQLiteOpenHelper supportSQLiteOpenHelper = null;
                if (coroutineContext != null) {
                    InterfaceC8701e interfaceC8701eMo2090U = coroutineContext.mo2090U(C8699c.f36529a);
                    AbstractC6405j.m14276d(interfaceC8701eMo2090U, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
                    AbstractC6422a abstractC6422a = (AbstractC6422a) interfaceC8701eMo2090U;
                    ExecutorCoroutineDispatcher executorCoroutineDispatcher = abstractC6422a instanceof ExecutorCoroutineDispatcher ? (ExecutorCoroutineDispatcher) abstractC6422a : null;
                    if (executorCoroutineDispatcher == null || (executorC0896j0 = executorCoroutineDispatcher.mo2479i0()) == null) {
                        executorC0896j0 = new ExecutorC0896j0(abstractC6422a);
                    }
                    this.internalQueryExecutor = executorC0896j0;
                    this.internalTransactionExecutor = new ExecutorC0625a1(executorC0896j0, 0);
                    this.coroutineScope = AbstractC0878d0.m2361c(coroutineContext.mo2091j(new C0921r1((Job) coroutineContext.mo2090U(C0940y.f3999b))));
                    if (inCompatibilityMode()) {
                        CoroutineScope coroutineScope = this.coroutineScope;
                        if (coroutineScope == null) {
                            AbstractC6405j.m14283k("coroutineScope");
                            throw null;
                        }
                        coroutineContextMo1514d = coroutineScope.mo1514d().mo2091j(abstractC6422a.mo2470h0(1));
                    } else {
                        CoroutineScope coroutineScope2 = this.coroutineScope;
                        if (coroutineScope2 == null) {
                            AbstractC6405j.m14283k("coroutineScope");
                            throw null;
                        }
                        coroutineContextMo1514d = coroutineScope2.mo1514d();
                    }
                    this.transactionContext = coroutineContextMo1514d;
                } else {
                    this.internalQueryExecutor = configuration.f3086h;
                    this.internalTransactionExecutor = new ExecutorC0625a1(configuration.f3087i, 0);
                    Executor executor = this.internalQueryExecutor;
                    if (executor == null) {
                        AbstractC6405j.m14283k("internalQueryExecutor");
                        throw null;
                    }
                    C5518c c5518cM2361c = AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(AbstractC0878d0.m2363e(), AbstractC0878d0.m2376r(executor)));
                    this.coroutineScope = c5518cM2361c;
                    CoroutineContext coroutineContext2 = c5518cM2361c.f25365b;
                    Executor executor2 = this.internalTransactionExecutor;
                    if (executor2 == null) {
                        AbstractC6405j.m14283k("internalTransactionExecutor");
                        throw null;
                    }
                    this.transactionContext = coroutineContext2.mo2091j(AbstractC0878d0.m2376r(executor2));
                }
                this.allowMainThreadQueries = configuration.f3084f;
                RoomConnectionManager roomConnectionManager = this.connectionManager;
                if (roomConnectionManager == null) {
                    AbstractC6405j.m14283k("connectionManager");
                    throw null;
                }
                SupportSQLiteOpenHelper supportSQLiteOpenHelperM2066a = roomConnectionManager.f3119g;
                if (supportSQLiteOpenHelperM2066a == null) {
                    supportSQLiteOpenHelperM2066a = null;
                    break;
                }
                while (!(supportSQLiteOpenHelperM2066a instanceof AbstractC1073b)) {
                    if (!(supportSQLiteOpenHelperM2066a instanceof InterfaceC0632d)) {
                        supportSQLiteOpenHelperM2066a = null;
                        break;
                    }
                    supportSQLiteOpenHelperM2066a = ((InterfaceC0632d) supportSQLiteOpenHelperM2066a).m2066a();
                }
                RoomConnectionManager roomConnectionManager2 = this.connectionManager;
                if (roomConnectionManager2 == null) {
                    AbstractC6405j.m14283k("connectionManager");
                    throw null;
                }
                SupportSQLiteOpenHelper supportSQLiteOpenHelperM2066a2 = roomConnectionManager2.f3119g;
                if (supportSQLiteOpenHelperM2066a2 != null) {
                    while (true) {
                        if (supportSQLiteOpenHelperM2066a2 instanceof AbstractC1072a) {
                            supportSQLiteOpenHelper = supportSQLiteOpenHelperM2066a2;
                            break;
                        } else if (!(supportSQLiteOpenHelperM2066a2 instanceof InterfaceC0632d)) {
                            break;
                        } else {
                            supportSQLiteOpenHelperM2066a2 = ((InterfaceC0632d) supportSQLiteOpenHelperM2066a2).m2066a();
                        }
                    }
                }
                if (intent != null) {
                    if (str == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    InvalidationTracker invalidationTracker = getInvalidationTracker();
                    Context context = configuration.f3079a;
                    invalidationTracker.getClass();
                    AbstractC6405j.m14278f(context, "context");
                    invalidationTracker.f3108h = intent;
                    invalidationTracker.f3109i = new C0674s(context, str, invalidationTracker);
                    return;
                }
                return;
            }
            KClass next = it.next();
            int size5 = list.size() - 1;
            if (size5 >= 0) {
                while (true) {
                    int i19 = size5 - 1;
                    i11 = i13;
                    if (next.mo14270n(list.get(size5))) {
                        zArr[size5] = true;
                        i12 = size5;
                        break;
                    } else if (i19 >= 0) {
                        size5 = i19;
                        i13 = i11;
                    }
                }
                if (i12 >= 0) {
                    throw new IllegalArgumentException(("A required auto migration spec (" + next.mo14266i() + ") is missing in the database configuration.").toString());
                }
                linkedHashMap.put(next, list.get(i12));
            } else {
                i11 = -1;
            }
            i12 = i11;
            if (i12 >= 0) {
                throw new IllegalArgumentException(("A required auto migration spec (" + next.mo14266i() + ") is missing in the database configuration.").toString());
            }
            linkedHashMap.put(next, list.get(i12));
        }
    }

    @InterfaceC6854c
    public void internalInitInvalidationTracker(SupportSQLiteDatabase db2) {
        AbstractC6405j.m14278f(db2, "db");
        internalInitInvalidationTracker(new C5325a(db2));
    }

    public final boolean isMainThread$room_runtime() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean isOpen() {
        if (this.autoCloser != null) {
            return true;
        }
        RoomConnectionManager roomConnectionManager = this.connectionManager;
        if (roomConnectionManager == null) {
            AbstractC6405j.m14283k("connectionManager");
            throw null;
        }
        SupportSQLiteDatabase supportSQLiteDatabase = roomConnectionManager.f3120h;
        if (supportSQLiteDatabase != null) {
            return supportSQLiteDatabase.isOpen();
        }
        return false;
    }

    public final boolean isOpenInternal$room_runtime() {
        if (this.autoCloser != null) {
            return false;
        }
        RoomConnectionManager roomConnectionManager = this.connectionManager;
        if (roomConnectionManager == null) {
            AbstractC6405j.m14283k("connectionManager");
            throw null;
        }
        SupportSQLiteDatabase supportSQLiteDatabase = roomConnectionManager.f3120h;
        if (supportSQLiteDatabase != null) {
            return supportSQLiteDatabase.isOpen();
        }
        return false;
    }

    public final void performClear(boolean z9, String... tableNames) {
        AbstractC6405j.m14278f(tableNames, "tableNames");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        AbstractC12329bf.m21859a(new C0660m0(this, z9, tableNames, null));
    }

    public final Cursor query(SupportSQLiteQuery query) {
        AbstractC6405j.m14278f(query, "query");
        return query$default(this, query, null, 2, null);
    }

    public void runInTransaction(Runnable body) {
        AbstractC6405j.m14278f(body, "body");
        m2047a(new C0633d0(0, body));
    }

    @InterfaceC6854c
    public void setTransactionSuccessful() {
        getOpenHelper().getWritableDatabase().setTransactionSuccessful();
    }

    public final void setUseTempTrackingTable$room_runtime(boolean z9) {
        this.useTempTrackingTable = z9;
    }

    public final <R> Object useConnection(boolean z9, Function2 function2, Continuation<? super R> continuation) {
        RoomConnectionManager roomConnectionManager = this.connectionManager;
        if (roomConnectionManager != null) {
            return roomConnectionManager.f3118f.mo22518q(z9, function2, continuation);
        }
        AbstractC6405j.m14283k("connectionManager");
        throw null;
    }

    public final <T> T getTypeConverter(KClass klass) {
        AbstractC6405j.m14278f(klass, "klass");
        T t5 = (T) this.typeConverters.get(klass);
        AbstractC6405j.m14276d(t5, "null cannot be cast to non-null type T of androidx.room.RoomDatabase.getTypeConverter");
        return t5;
    }

    public final void internalInitInvalidationTracker(SQLiteConnection connection) {
        AbstractC6405j.m14278f(connection, "connection");
        InvalidationTracker invalidationTracker = getInvalidationTracker();
        invalidationTracker.getClass();
        C0667o1 c0667o1 = invalidationTracker.f3103c;
        c0667o1.getClass();
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0("PRAGMA query_only");
        try {
            interfaceC4197aMo2099d0.step();
            boolean zMo2057w = interfaceC4197aMo2099d0.mo2057w();
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            if (!zMo2057w) {
                AbstractC10184l7.m19463a("PRAGMA temp_store = MEMORY", connection);
                AbstractC10184l7.m19463a("PRAGMA recursive_triggers = 1", connection);
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS room_table_modification_log", connection);
                if (c0667o1.f3265d) {
                    AbstractC10184l7.m19463a("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", connection);
                } else {
                    AbstractC10184l7.m19463a(AbstractC12172v.m21691l("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", "", false), connection);
                }
                C0682w c0682w = c0667o1.f3269h;
                ReentrantLock reentrantLock = c0682w.f3303a;
                reentrantLock.lock();
                try {
                    c0682w.f3306d = true;
                    reentrantLock.unlock();
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
            synchronized (invalidationTracker.f3110j) {
                try {
                    C0674s c0674s = invalidationTracker.f3109i;
                    if (c0674s != null) {
                        Intent intent = invalidationTracker.f3108h;
                        if (intent == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        c0674s.m2092a(intent);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th4);
                throw th5;
            }
        }
    }

    public Cursor query(String query, Object[] objArr) {
        AbstractC6405j.m14278f(query, "query");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().getWritableDatabase().query(new C0080h(28, query, objArr));
    }

    public <V> V runInTransaction(Callable<V> body) {
        AbstractC6405j.m14278f(body, "body");
        return (V) m2047a(new C0153r(4, body));
    }

    public Cursor query(SupportSQLiteQuery query, CancellationSignal cancellationSignal) {
        AbstractC6405j.m14278f(query, "query");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (cancellationSignal != null) {
            return getOpenHelper().getWritableDatabase().query(query, cancellationSignal);
        }
        return getOpenHelper().getWritableDatabase().query(query);
    }
}
