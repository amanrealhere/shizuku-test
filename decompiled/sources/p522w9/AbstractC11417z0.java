package p522w9;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.internal.AbstractC6405j;
import p115e8.C4206c;
import p169g6.C5080c;

/* JADX INFO: renamed from: w9.z0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11417z0 {
    /* JADX INFO: renamed from: a */
    public static C5080c m20684a(C4206c refHolder, SQLiteDatabase sQLiteDatabase) {
        AbstractC6405j.m14278f(refHolder, "refHolder");
        C5080c c5080c = (C5080c) refHolder.f21320b;
        if (c5080c != null && c5080c.f23904a.equals(sQLiteDatabase)) {
            return c5080c;
        }
        C5080c c5080c2 = new C5080c(sQLiteDatabase);
        refHolder.f21320b = c5080c2;
        return c5080c2;
    }
}
