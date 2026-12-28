package androidx.room;

import android.content.Context;
import android.content.Intent;
import androidx.sqlite.SQLiteDriver;
import androidx.sqlite.p018db.InterfaceC0690a;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
public final class DatabaseConfiguration {

    /* JADX INFO: renamed from: a */
    public final Context f3079a;

    /* JADX INFO: renamed from: b */
    public final String f3080b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0690a f3081c;

    /* JADX INFO: renamed from: d */
    public final C0645h0 f3082d;

    /* JADX INFO: renamed from: e */
    public final List f3083e;

    /* JADX INFO: renamed from: f */
    public final boolean f3084f;

    /* JADX INFO: renamed from: g */
    public final EnumC0642g0 f3085g;

    /* JADX INFO: renamed from: h */
    public final Executor f3086h;

    /* JADX INFO: renamed from: i */
    public final Executor f3087i;

    /* JADX INFO: renamed from: j */
    public final Intent f3088j;

    /* JADX INFO: renamed from: k */
    public final boolean f3089k;

    /* JADX INFO: renamed from: l */
    public final boolean f3090l;

    /* JADX INFO: renamed from: m */
    public final Set f3091m;

    /* JADX INFO: renamed from: n */
    public final String f3092n;

    /* JADX INFO: renamed from: o */
    public final File f3093o;

    /* JADX INFO: renamed from: p */
    public final Callable f3094p;

    /* JADX INFO: renamed from: q */
    public final List f3095q;

    /* JADX INFO: renamed from: r */
    public final List f3096r;

    /* JADX INFO: renamed from: s */
    public final boolean f3097s;

    /* JADX INFO: renamed from: t */
    public final SQLiteDriver f3098t;

    /* JADX INFO: renamed from: u */
    public final CoroutineContext f3099u;

    /* JADX INFO: renamed from: v */
    public boolean f3100v;

    public DatabaseConfiguration(Context context, String str, InterfaceC0690a interfaceC0690a, C0645h0 migrationContainer, List list, boolean z9, EnumC0642g0 journalMode, Executor queryExecutor, Executor transactionExecutor, Intent intent, boolean z11, boolean z12, Set set, String str2, File file, Callable callable, List typeConverters, List autoMigrationSpecs, boolean z13, SQLiteDriver sQLiteDriver, CoroutineContext coroutineContext) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(migrationContainer, "migrationContainer");
        AbstractC6405j.m14278f(journalMode, "journalMode");
        AbstractC6405j.m14278f(queryExecutor, "queryExecutor");
        AbstractC6405j.m14278f(transactionExecutor, "transactionExecutor");
        AbstractC6405j.m14278f(typeConverters, "typeConverters");
        AbstractC6405j.m14278f(autoMigrationSpecs, "autoMigrationSpecs");
        this.f3079a = context;
        this.f3080b = str;
        this.f3081c = interfaceC0690a;
        this.f3082d = migrationContainer;
        this.f3083e = list;
        this.f3084f = z9;
        this.f3085g = journalMode;
        this.f3086h = queryExecutor;
        this.f3087i = transactionExecutor;
        this.f3088j = intent;
        this.f3089k = z11;
        this.f3090l = z12;
        this.f3091m = set;
        this.f3092n = str2;
        this.f3093o = file;
        this.f3094p = callable;
        this.f3095q = typeConverters;
        this.f3096r = autoMigrationSpecs;
        this.f3097s = z13;
        this.f3098t = sQLiteDriver;
        this.f3099u = coroutineContext;
        this.f3100v = true;
    }
}
