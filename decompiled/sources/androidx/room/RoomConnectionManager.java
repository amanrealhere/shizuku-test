package androidx.room;

import android.content.Context;
import android.content.Intent;
import androidx.sqlite.SQLiteDriver;
import androidx.sqlite.p018db.InterfaceC0690a;
import androidx.sqlite.p018db.SupportSQLiteDatabase;
import androidx.sqlite.p018db.SupportSQLiteOpenHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import net.zetetic.database.sqlcipher.SQLiteDatabaseConfiguration;
import p004a3.C0080h;
import p008a7.C0119a;
import p403qr.C8642l;
import p605z5.C13002e;
import p605z5.C13014q;
import p605z5.InterfaceC12997b;

/* JADX INFO: loaded from: classes.dex */
public final class RoomConnectionManager extends AbstractC0626b {

    /* JADX INFO: renamed from: c */
    public final DatabaseConfiguration f3115c;

    /* JADX INFO: renamed from: d */
    public final AbstractC0675s0 f3116d;

    /* JADX INFO: renamed from: e */
    public final List f3117e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC12997b f3118f;

    /* JADX INFO: renamed from: g */
    public final SupportSQLiteOpenHelper f3119g;

    /* JADX INFO: renamed from: h */
    public SupportSQLiteDatabase f3120h;

    public RoomConnectionManager(DatabaseConfiguration databaseConfiguration, C0624a0 c0624a0, C0651j0 c0651j0) {
        EnumC0642g0 journalMode = databaseConfiguration.f3085g;
        this.f3115c = databaseConfiguration;
        this.f3116d = new C0627b0(-1, "", "");
        List list = databaseConfiguration.f3083e;
        C7339v c7339v = C7339v.f30921a;
        this.f3117e = list == null ? c7339v : list;
        ArrayList arrayListM15745g0 = AbstractC7332o.m15745g0(list == null ? c7339v : list, new C0119a(new C0624a0(0, this)));
        Context context = databaseConfiguration.f3079a;
        String str = databaseConfiguration.f3080b;
        InterfaceC0690a interfaceC0690a = databaseConfiguration.f3081c;
        C0645h0 migrationContainer = databaseConfiguration.f3082d;
        boolean z9 = databaseConfiguration.f3084f;
        Executor queryExecutor = databaseConfiguration.f3086h;
        Executor transactionExecutor = databaseConfiguration.f3087i;
        Intent intent = databaseConfiguration.f3088j;
        boolean z11 = databaseConfiguration.f3089k;
        boolean z12 = databaseConfiguration.f3090l;
        Set set = databaseConfiguration.f3091m;
        String str2 = databaseConfiguration.f3092n;
        File file = databaseConfiguration.f3093o;
        Callable callable = databaseConfiguration.f3094p;
        List typeConverters = databaseConfiguration.f3095q;
        List autoMigrationSpecs = databaseConfiguration.f3096r;
        boolean z13 = databaseConfiguration.f3097s;
        SQLiteDriver sQLiteDriver = databaseConfiguration.f3098t;
        CoroutineContext coroutineContext = databaseConfiguration.f3099u;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(migrationContainer, "migrationContainer");
        AbstractC6405j.m14278f(journalMode, "journalMode");
        AbstractC6405j.m14278f(queryExecutor, "queryExecutor");
        AbstractC6405j.m14278f(transactionExecutor, "transactionExecutor");
        AbstractC6405j.m14278f(typeConverters, "typeConverters");
        AbstractC6405j.m14278f(autoMigrationSpecs, "autoMigrationSpecs");
        DatabaseConfiguration databaseConfiguration2 = new DatabaseConfiguration(context, str, interfaceC0690a, migrationContainer, arrayListM15745g0, z9, journalMode, queryExecutor, transactionExecutor, intent, z11, z12, set, str2, file, callable, typeConverters, autoMigrationSpecs, z13, sQLiteDriver, coroutineContext);
        databaseConfiguration2.f3100v = databaseConfiguration.f3100v;
        SupportSQLiteOpenHelper supportSQLiteOpenHelper = (SupportSQLiteOpenHelper) c0624a0.invoke(databaseConfiguration2);
        this.f3119g = supportSQLiteOpenHelper;
        C8642l c8642l = new C8642l(supportSQLiteOpenHelper);
        String str3 = databaseConfiguration.f3080b;
        this.f3118f = new C13014q(c8642l, str3 == null ? SQLiteDatabaseConfiguration.MEMORY_DB_PATH : str3, c0651j0);
        boolean z14 = journalMode == EnumC0642g0.WRITE_AHEAD_LOGGING;
        if (supportSQLiteOpenHelper != null) {
            supportSQLiteOpenHelper.setWriteAheadLoggingEnabled(z14);
        }
    }

    public RoomConnectionManager(DatabaseConfiguration databaseConfiguration, AbstractC0675s0 abstractC0675s0, C0651j0 c0651j0) {
        int i11;
        C13002e c13002e;
        InterfaceC12997b c13014q;
        EnumC0642g0 enumC0642g0 = databaseConfiguration.f3085g;
        InterfaceC0690a interfaceC0690a = databaseConfiguration.f3081c;
        SQLiteDriver sQLiteDriver = databaseConfiguration.f3098t;
        String str = databaseConfiguration.f3080b;
        this.f3115c = databaseConfiguration;
        this.f3116d = abstractC0675s0;
        List list = databaseConfiguration.f3083e;
        this.f3117e = list == null ? C7339v.f30921a : list;
        if (sQLiteDriver != null) {
            this.f3119g = null;
            if (sQLiteDriver.mo280o()) {
                c13014q = new C13014q(new C0080h(this, sQLiteDriver), str == null ? SQLiteDatabaseConfiguration.MEMORY_DB_PATH : str, c0651j0);
            } else {
                if (str == null) {
                    c13002e = new C13002e(new C0080h(this, sQLiteDriver));
                } else {
                    C0080h c0080h = new C0080h(this, sQLiteDriver);
                    AbstractC6405j.m14278f(enumC0642g0, "<this>");
                    int[] iArr = AbstractC0623a.f3123a;
                    int i12 = iArr[enumC0642g0.ordinal()];
                    if (i12 == 1) {
                        i11 = 1;
                    } else {
                        if (i12 != 2) {
                            throw new IllegalStateException(("Can't get max number of reader for journal mode '" + enumC0642g0 + '\'').toString());
                        }
                        i11 = 4;
                    }
                    int i13 = iArr[enumC0642g0.ordinal()];
                    if (i13 != 1 && i13 != 2) {
                        throw new IllegalStateException(("Can't get max number of writers for journal mode '" + enumC0642g0 + '\'').toString());
                    }
                    c13002e = new C13002e(c0080h, str, i11);
                }
                c13014q = c13002e;
            }
            this.f3118f = c13014q;
        } else if (interfaceC0690a != null) {
            Context context = databaseConfiguration.f3079a;
            AbstractC6405j.m14278f(context, "context");
            SupportSQLiteOpenHelper supportSQLiteOpenHelperCreate = interfaceC0690a.create(new SupportSQLiteOpenHelper.Configuration(context, str, new C0630c0(this, abstractC0675s0.f3292a), false, false));
            this.f3119g = supportSQLiteOpenHelperCreate;
            this.f3118f = new C13014q(new C8642l(supportSQLiteOpenHelperCreate), str == null ? SQLiteDatabaseConfiguration.MEMORY_DB_PATH : str, c0651j0);
        } else {
            throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
        }
        boolean z9 = enumC0642g0 == EnumC0642g0.WRITE_AHEAD_LOGGING;
        SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.f3119g;
        if (supportSQLiteOpenHelper != null) {
            supportSQLiteOpenHelper.setWriteAheadLoggingEnabled(z9);
        }
    }
}
