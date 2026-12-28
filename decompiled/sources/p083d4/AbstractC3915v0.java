package p083d4;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import androidx.sqlite.p018db.SupportSQLiteDatabase;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import net.zetetic.database.sqlcipher.SQLiteDatabaseConfiguration;
import p004a3.C0080h;

/* JADX INFO: renamed from: d4.v0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3915v0 {

    /* JADX INFO: renamed from: a */
    public final int f20496a;

    /* JADX INFO: renamed from: a */
    public static void m11336a(String str) {
        if (str.equalsIgnoreCase(SQLiteDatabaseConfiguration.MEMORY_DB_PATH)) {
            return;
        }
        int length = str.length() - 1;
        int i11 = 0;
        boolean z9 = false;
        while (i11 <= length) {
            boolean z11 = AbstractC6405j.m14279g(str.charAt(!z9 ? i11 : length), 32) <= 0;
            if (z9) {
                if (!z11) {
                    break;
                } else {
                    length--;
                }
            } else if (z11) {
                i11++;
            } else {
                z9 = true;
            }
        }
        if (str.subSequence(i11, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e2) {
            Log.w("SupportSQLite", "delete failed: ", e2);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo11337b();

    /* JADX INFO: renamed from: c */
    public abstract int mo11338c();

    /* JADX INFO: renamed from: d */
    public abstract int mo11339d();

    /* JADX INFO: renamed from: e */
    public abstract int mo11340e();

    /* JADX INFO: renamed from: f */
    public abstract int mo11341f();

    /* JADX INFO: renamed from: g */
    public void mo2093g(SupportSQLiteDatabase db2) {
        AbstractC6405j.m14278f(db2, "db");
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo2058h(SupportSQLiteDatabase supportSQLiteDatabase);

    /* JADX INFO: renamed from: i */
    public abstract void mo2059i(SupportSQLiteDatabase supportSQLiteDatabase, int i11, int i12);

    /* JADX INFO: renamed from: j */
    public void mo11342j(C3919x0 c3919x0) {
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo2060k(SupportSQLiteDatabase supportSQLiteDatabase);

    /* JADX INFO: renamed from: l */
    public void mo11343l(C3919x0 c3919x0) {
    }

    /* JADX INFO: renamed from: m */
    public abstract C3896m1 mo11344m(C3896m1 c3896m1, List list);

    /* JADX INFO: renamed from: n */
    public abstract C0080h mo11345n(C3919x0 c3919x0, C0080h c0080h);

    /* JADX INFO: renamed from: o */
    public abstract void mo2061o(SupportSQLiteDatabase supportSQLiteDatabase, int i11, int i12);
}
