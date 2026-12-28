package p522w9;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7322g;

/* JADX INFO: renamed from: w9.jg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11136jg {
    /* JADX INFO: renamed from: a */
    public static final String m20434a(Object[] objArr, int i11, int i12, AbstractC7322g abstractC7322g) {
        StringBuilder sb2 = new StringBuilder((i12 * 3) + 2);
        sb2.append("[");
        for (int i13 = 0; i13 < i12; i13++) {
            if (i13 > 0) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            Object obj = objArr[i11 + i13];
            if (obj == abstractC7322g) {
                sb2.append("(this Collection)");
            } else {
                sb2.append(obj);
            }
        }
        sb2.append("]");
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static final void m20435b(int i11, int i12, Object[] objArr) {
        AbstractC6405j.m14278f(objArr, "<this>");
        while (i11 < i12) {
            objArr[i11] = null;
            i11++;
        }
    }
}
