package p474u9;

import android.database.Cursor;
import android.util.Log;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: u9.y */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10309y {
    /* JADX INFO: renamed from: a */
    public static final int m19570a(String str, Cursor c11) {
        String strM15671E;
        AbstractC6405j.m14278f(c11, "c");
        int columnIndex = c11.getColumnIndex(str);
        if (columnIndex < 0) {
            columnIndex = c11.getColumnIndex("`" + str + '`');
            if (columnIndex < 0) {
                columnIndex = -1;
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames = c11.getColumnNames();
            AbstractC6405j.m14277e(columnNames, "getColumnNames(...)");
            strM15671E = AbstractC7329l.m15671E(columnNames, null, null, null, null, 63);
        } catch (Exception e2) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e2);
            strM15671E = ModelDownloader.MODEL_FEATURE_UNKNOWN;
        }
        throw new IllegalArgumentException(AbstractC0073a.m162n("column '", str, "' does not exist. Available columns: ", strM15671E));
    }
}
