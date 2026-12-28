package p578y9;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.logging.Level;
import java.util.logging.Logger;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: y9.fe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12400fe {
    /* JADX INFO: renamed from: a */
    public static String m21916a(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strM8494k;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            length = objArr.length;
            if (i12 >= length) {
                break;
            }
            Object obj = objArr[i12];
            if (obj == null) {
                strM8494k = "null";
            } else {
                try {
                    strM8494k = obj.toString();
                } catch (Exception e2) {
                    String strM19442h = AbstractC10177l0.m19442h(obj.getClass().getName(), Log.TAG_SEPARATOR, Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strM19442h), (Throwable) e2);
                    strM8494k = AbstractC2834b.m8494k("<", strM19442h, " threw ", e2.getClass().getName(), ">");
                }
            }
            objArr[i12] = strM8494k;
            i12++;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + (length * 16));
        int i13 = 0;
        while (true) {
            length2 = objArr.length;
            if (i11 >= length2 || (iIndexOf = str.indexOf("%s", i13)) == -1) {
                break;
            }
            sb2.append((CharSequence) str, i13, iIndexOf);
            sb2.append(objArr[i11]);
            i11++;
            i13 = iIndexOf + 2;
        }
        sb2.append((CharSequence) str, i13, str.length());
        if (i11 < length2) {
            sb2.append(" [");
            sb2.append(objArr[i11]);
            for (int i14 = i11 + 1; i14 < objArr.length; i14++) {
                sb2.append(ArcCommonLog.TAG_COMMA);
                sb2.append(objArr[i14]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21917b(String str) {
        return str == null || str.isEmpty();
    }
}
