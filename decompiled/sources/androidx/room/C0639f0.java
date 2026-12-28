package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import androidx.sqlite.p018db.InterfaceC0690a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import p007a6.AbstractC0118a;
import p169g6.C5087j;
import p316n5.ExecutorC7483d;
import p515w.C10889a;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12670uf;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: androidx.room.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0639f0 {

    /* JADX INFO: renamed from: a */
    public final KClass f3150a;

    /* JADX INFO: renamed from: b */
    public final Context f3151b;

    /* JADX INFO: renamed from: c */
    public final String f3152c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f3153d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f3154e;

    /* JADX INFO: renamed from: f */
    public Executor f3155f;

    /* JADX INFO: renamed from: g */
    public Executor f3156g;

    /* JADX INFO: renamed from: h */
    public InterfaceC0690a f3157h;

    /* JADX INFO: renamed from: i */
    public boolean f3158i;

    /* JADX INFO: renamed from: j */
    public final EnumC0642g0 f3159j;

    /* JADX INFO: renamed from: k */
    public final long f3160k;

    /* JADX INFO: renamed from: l */
    public final C0645h0 f3161l;

    /* JADX INFO: renamed from: m */
    public final LinkedHashSet f3162m;

    /* JADX INFO: renamed from: n */
    public final LinkedHashSet f3163n;

    /* JADX INFO: renamed from: o */
    public final ArrayList f3164o;

    /* JADX INFO: renamed from: p */
    public boolean f3165p;

    /* JADX INFO: renamed from: q */
    public boolean f3166q;

    /* JADX INFO: renamed from: r */
    public boolean f3167r;

    /* JADX INFO: renamed from: s */
    public final boolean f3168s;

    public C0639f0(Context context, String str, Class cls) {
        AbstractC6405j.m14278f(context, "context");
        this.f3153d = new ArrayList();
        this.f3154e = new ArrayList();
        this.f3159j = EnumC0642g0.AUTOMATIC;
        this.f3160k = -1L;
        this.f3161l = new C0645h0(0);
        this.f3162m = new LinkedHashSet();
        this.f3163n = new LinkedHashSet();
        this.f3164o = new ArrayList();
        this.f3165p = true;
        this.f3168s = true;
        this.f3150a = AbstractC12670uf.m22195e(cls);
        this.f3151b = context;
        this.f3152c = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m2067a(AbstractC0118a... migrations) {
        AbstractC6405j.m14278f(migrations, "migrations");
        for (AbstractC0118a abstractC0118a : migrations) {
            Integer numValueOf = Integer.valueOf(abstractC0118a.f305a);
            LinkedHashSet linkedHashSet = this.f3163n;
            linkedHashSet.add(numValueOf);
            linkedHashSet.add(Integer.valueOf(abstractC0118a.f306b));
        }
        AbstractC0118a[] migrations2 = (AbstractC0118a[]) Arrays.copyOf(migrations, migrations.length);
        C0645h0 c0645h0 = this.f3161l;
        c0645h0.getClass();
        AbstractC6405j.m14278f(migrations2, "migrations");
        for (AbstractC0118a abstractC0118a2 : migrations2) {
            c0645h0.m2073a(abstractC0118a2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final RoomDatabase m2068b() {
        String name;
        String str;
        Executor executor = this.f3155f;
        if (executor == null && this.f3156g == null) {
            ExecutorC7483d executorC7483d = C10889a.f43422c;
            this.f3156g = executorC7483d;
            this.f3155f = executorC7483d;
        } else if (executor != null && this.f3156g == null) {
            this.f3156g = executor;
        } else if (executor == null) {
            this.f3155f = this.f3156g;
        }
        LinkedHashSet migrationStartAndEndVersions = this.f3163n;
        AbstractC6405j.m14278f(migrationStartAndEndVersions, "migrationStartAndEndVersions");
        LinkedHashSet migrationsNotRequiredFrom = this.f3162m;
        AbstractC6405j.m14278f(migrationsNotRequiredFrom, "migrationsNotRequiredFrom");
        if (!migrationStartAndEndVersions.isEmpty()) {
            Iterator it = migrationStartAndEndVersions.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (migrationsNotRequiredFrom.contains(Integer.valueOf(iIntValue))) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: ").toString());
                }
            }
        }
        InterfaceC0690a c5087j = this.f3157h;
        if (c5087j == null) {
            c5087j = new C5087j();
        }
        InterfaceC0690a interfaceC0690a = c5087j;
        if (this.f3160k > 0) {
            if (this.f3152c != null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
        }
        boolean z9 = this.f3158i;
        EnumC0642g0 enumC0642g0 = this.f3159j;
        enumC0642g0.getClass();
        Context context = this.f3151b;
        AbstractC6405j.m14278f(context, "context");
        if (enumC0642g0 == EnumC0642g0.AUTOMATIC) {
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            enumC0642g0 = (activityManager == null || activityManager.isLowRamDevice()) ? EnumC0642g0.TRUNCATE : EnumC0642g0.WRITE_AHEAD_LOGGING;
        }
        EnumC0642g0 enumC0642g1 = enumC0642g0;
        Executor executor2 = this.f3155f;
        if (executor2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Executor executor3 = this.f3156g;
        if (executor3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        DatabaseConfiguration databaseConfiguration = new DatabaseConfiguration(context, this.f3152c, interfaceC0690a, this.f3161l, this.f3153d, z9, enumC0642g1, executor2, executor3, null, this.f3165p, this.f3166q, migrationsNotRequiredFrom, null, null, null, this.f3154e, this.f3164o, this.f3167r, null, null);
        databaseConfiguration.f3100v = this.f3168s;
        Class clsM22192b = AbstractC12670uf.m22192b(this.f3150a);
        Package r1 = clsM22192b.getPackage();
        if (r1 == null || (name = r1.getName()) == null) {
            name = "";
        }
        String canonicalName = clsM22192b.getCanonicalName();
        AbstractC6405j.m14275c(canonicalName);
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
            AbstractC6405j.m14277e(canonicalName, "substring(...)");
        }
        String strConcat = AbstractC12172v.m21692m(canonicalName, '.', '_').concat("_Impl");
        try {
            if (name.length() == 0) {
                str = strConcat;
            } else {
                str = name + '.' + strConcat;
            }
            Class<?> cls = Class.forName(str, true, clsM22192b.getClassLoader());
            AbstractC6405j.m14276d(cls, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.util.KClassUtil.findAndInstantiateDatabaseImpl>");
            RoomDatabase roomDatabase = (RoomDatabase) cls.getDeclaredConstructor(null).newInstance(null);
            roomDatabase.init(databaseConfiguration);
            return roomDatabase;
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException("Cannot find implementation for " + clsM22192b.getCanonicalName() + ". " + strConcat + " does not exist. Is Room annotation processor correctly configured?", e2);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("Cannot access the constructor " + clsM22192b.getCanonicalName(), e11);
        } catch (InstantiationException e12) {
            throw new RuntimeException("Failed to create an instance of " + clsM22192b.getCanonicalName(), e12);
        }
    }
}
