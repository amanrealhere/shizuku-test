package androidx.room;

import android.content.Context;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import p008a7.AbstractC0161v;
import p606z6.C13066y;

/* JADX INFO: renamed from: androidx.room.p0 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0669p0 {
    /* JADX INFO: renamed from: a */
    public static final void m2087a(Context context) {
        Map mapM15648b;
        AbstractC6405j.m14278f(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        AbstractC6405j.m14277e(databasePath, "getDatabasePath(...)");
        if (databasePath.exists()) {
            C13066y.m22547e().m22549a(AbstractC0161v.f461a, "Migrating WorkDatabase to the no-backup directory");
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            AbstractC6405j.m14277e(databasePath2, "getDatabasePath(...)");
            File noBackupFilesDir = context.getNoBackupFilesDir();
            AbstractC6405j.m14277e(noBackupFilesDir, "getNoBackupFilesDir(...)");
            String[] strArr = AbstractC0161v.f462b;
            int iM15647a = AbstractC7315c0.m15647a(strArr.length);
            if (iM15647a < 16) {
                iM15647a = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
            for (String str : strArr) {
                linkedHashMap.put(new File(databasePath2.getPath() + str), new File(noBackupFilesDir.getPath() + str));
            }
            Pair pair = new Pair(databasePath2, noBackupFilesDir);
            if (linkedHashMap.isEmpty()) {
                mapM15648b = AbstractC7315c0.m15648b(pair);
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                linkedHashMap2.put(databasePath2, noBackupFilesDir);
                mapM15648b = linkedHashMap2;
            }
            for (Map.Entry entry : mapM15648b.entrySet()) {
                File file = (File) entry.getKey();
                File file2 = (File) entry.getValue();
                if (file.exists()) {
                    if (file2.exists()) {
                        C13066y.m22547e().m22554h(AbstractC0161v.f461a, "Over-writing contents of " + file2);
                    }
                    C13066y.m22547e().m22549a(AbstractC0161v.f461a, file.renameTo(file2) ? "Migrated " + file + "to " + file2 : "Renaming " + file + " to " + file2 + " failed");
                }
            }
        }
    }
}
