package p169g6;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import androidx.fragment.app.C0436e0;
import androidx.sqlite.p018db.SupportSQLiteDatabase;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.AbstractC3915v0;
import p115e8.C4206c;
import p212i6.C5646a;
import p522w9.AbstractC11417z0;

/* JADX INFO: renamed from: g6.h */
/* JADX INFO: loaded from: classes.dex */
public final class C5085h extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ int f23910H = 0;

    /* JADX INFO: renamed from: a */
    public final Context f23911a;

    /* JADX INFO: renamed from: b */
    public final C4206c f23912b;

    /* JADX INFO: renamed from: c */
    public final AbstractC3915v0 f23913c;

    /* JADX INFO: renamed from: d */
    public final boolean f23914d;

    /* JADX INFO: renamed from: e */
    public boolean f23915e;

    /* JADX INFO: renamed from: f */
    public final C5646a f23916f;

    /* JADX INFO: renamed from: s */
    public boolean f23917s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5085h(Context context, String str, final C4206c c4206c, final AbstractC3915v0 callback, boolean z9) {
        String string;
        super(context, str, null, callback.f20496a, new DatabaseErrorHandler() { // from class: g6.d
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i11 = C5085h.f23910H;
                AbstractC6405j.m14275c(sQLiteDatabase);
                C5080c c5080cM20684a = AbstractC11417z0.m20684a(c4206c, sQLiteDatabase);
                callback.getClass();
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + c5080cM20684a + ".path");
                SQLiteDatabase sQLiteDatabase2 = c5080cM20684a.f23904a;
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        AbstractC3915v0.m11336a(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } finally {
                        if (attachedDbs != null) {
                            Iterator<T> it = attachedDbs.iterator();
                            while (it.hasNext()) {
                                Object second = ((Pair) it.next()).second;
                                AbstractC6405j.m14277e(second, "second");
                                AbstractC3915v0.m11336a((String) second);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                AbstractC3915v0.m11336a(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    c5080cM20684a.close();
                } catch (IOException unused2) {
                }
                if (attachedDbs != null) {
                    return;
                }
            }
        });
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(callback, "callback");
        this.f23911a = context;
        this.f23912b = c4206c;
        this.f23913c = callback;
        this.f23914d = z9;
        if (str == null) {
            string = UUID.randomUUID().toString();
            AbstractC6405j.m14277e(string, "toString(...)");
        } else {
            string = str;
        }
        this.f23916f = new C5646a(string, context.getCacheDir(), false);
    }

    /* JADX INFO: renamed from: a */
    public final SupportSQLiteDatabase m12545a(boolean z9) {
        C5646a c5646a = this.f23916f;
        try {
            c5646a.m13171a((this.f23917s || getDatabaseName() == null) ? false : true);
            this.f23915e = false;
            SQLiteDatabase sQLiteDatabaseM12546d = m12546d(z9);
            if (!this.f23915e) {
                return AbstractC11417z0.m20684a(this.f23912b, sQLiteDatabaseM12546d);
            }
            close();
            return m12545a(z9);
        } finally {
            c5646a.m13172b();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        C5646a c5646a = this.f23916f;
        try {
            c5646a.m13171a(c5646a.f25733a);
            super.close();
            this.f23912b.f21320b = null;
            this.f23917s = false;
        } finally {
            c5646a.m13172b();
        }
    }

    /* JADX INFO: renamed from: d */
    public final SQLiteDatabase m12546d(boolean z9) throws Throwable {
        SQLiteDatabase readableDatabase;
        SQLiteDatabase readableDatabase2;
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z11 = this.f23917s;
        Context context = this.f23911a;
        if (databaseName != null && !z11 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            if (z9) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                AbstractC6405j.m14275c(writableDatabase);
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase3 = getReadableDatabase();
            AbstractC6405j.m14275c(readableDatabase3);
            return readableDatabase3;
        } catch (Throwable unused) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (z9) {
                    readableDatabase2 = getWritableDatabase();
                    AbstractC6405j.m14275c(readableDatabase2);
                } else {
                    readableDatabase2 = getReadableDatabase();
                    AbstractC6405j.m14275c(readableDatabase2);
                }
                return readableDatabase2;
            } catch (Throwable th2) {
                th = th2;
                if (th instanceof C5082e) {
                    C5082e c5082e = (C5082e) th;
                    int i11 = AbstractC5084g.f23909a[c5082e.f23907a.ordinal()];
                    th = c5082e.f23908b;
                    if (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) {
                        throw th;
                    }
                    if (i11 != 5) {
                        throw new C0436e0(7);
                    }
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                }
                if (!(th instanceof SQLiteException) || databaseName == null || !this.f23914d) {
                    throw th;
                }
                context.deleteDatabase(databaseName);
                try {
                    if (z9) {
                        readableDatabase = getWritableDatabase();
                        AbstractC6405j.m14275c(readableDatabase);
                    } else {
                        readableDatabase = getReadableDatabase();
                        AbstractC6405j.m14275c(readableDatabase);
                    }
                    return readableDatabase;
                } catch (C5082e e2) {
                    throw e2.f23908b;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase db2) {
        AbstractC6405j.m14278f(db2, "db");
        boolean z9 = this.f23915e;
        AbstractC3915v0 abstractC3915v0 = this.f23913c;
        if (!z9 && abstractC3915v0.f20496a != db2.getVersion()) {
            db2.setMaxSqlCacheSize(1);
        }
        try {
            abstractC3915v0.mo2093g(AbstractC11417z0.m20684a(this.f23912b, db2));
        } catch (Throwable th2) {
            throw new C5082e(EnumC5083f.ON_CONFIGURE, th2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sqLiteDatabase) {
        AbstractC6405j.m14278f(sqLiteDatabase, "sqLiteDatabase");
        try {
            this.f23913c.mo2058h(AbstractC11417z0.m20684a(this.f23912b, sqLiteDatabase));
        } catch (Throwable th2) {
            throw new C5082e(EnumC5083f.ON_CREATE, th2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase db2, int i11, int i12) {
        AbstractC6405j.m14278f(db2, "db");
        this.f23915e = true;
        try {
            this.f23913c.mo2059i(AbstractC11417z0.m20684a(this.f23912b, db2), i11, i12);
        } catch (Throwable th2) {
            throw new C5082e(EnumC5083f.ON_DOWNGRADE, th2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase db2) {
        AbstractC6405j.m14278f(db2, "db");
        if (!this.f23915e) {
            try {
                this.f23913c.mo2060k(AbstractC11417z0.m20684a(this.f23912b, db2));
            } catch (Throwable th2) {
                throw new C5082e(EnumC5083f.ON_OPEN, th2);
            }
        }
        this.f23917s = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sqLiteDatabase, int i11, int i12) {
        AbstractC6405j.m14278f(sqLiteDatabase, "sqLiteDatabase");
        this.f23915e = true;
        try {
            this.f23913c.mo2061o(AbstractC11417z0.m20684a(this.f23912b, sqLiteDatabase), i11, i12);
        } catch (Throwable th2) {
            throw new C5082e(EnumC5083f.ON_UPGRADE, th2);
        }
    }
}
