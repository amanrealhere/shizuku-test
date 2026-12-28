package p578y9;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: y9.qf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12598qf {
    /* JADX INFO: renamed from: a */
    public static String m22132a(String str, Object... objArr) {
        int iIndexOf;
        String strValueOf = String.valueOf(str);
        StringBuilder sb2 = new StringBuilder((objArr.length * 16) + strValueOf.length());
        int i11 = 0;
        int i12 = 0;
        while (i11 < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i12)) != -1) {
            sb2.append((CharSequence) strValueOf, i12, iIndexOf);
            sb2.append(m22133b(objArr[i11]));
            i12 = iIndexOf + 2;
            i11++;
        }
        sb2.append((CharSequence) strValueOf, i12, strValueOf.length());
        if (i11 < objArr.length) {
            String str2 = " [";
            while (i11 < objArr.length) {
                sb2.append(str2);
                sb2.append(m22133b(objArr[i11]));
                i11++;
                str2 = ArcCommonLog.TAG_COMMA;
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m22133b(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e2) {
            String str = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
            Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str, (Throwable) e2);
            StringBuilder sbM8501r = AbstractC2834b.m8501r("<", str, " threw ");
            sbM8501r.append(e2.getClass().getName());
            sbM8501r.append(">");
            return sbM8501r.toString();
        }
    }
}
