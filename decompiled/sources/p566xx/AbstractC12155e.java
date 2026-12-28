package p566xx;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11287rf;

/* JADX INFO: renamed from: xx.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12155e {

    /* JADX INFO: renamed from: a */
    public static final int[] f46102a;

    /* JADX INFO: renamed from: b */
    public static final long[] f46103b;

    static {
        int[] iArr = new int[256];
        int i11 = 0;
        for (int i12 = 0; i12 < 256; i12++) {
            iArr[i12] = "0123456789abcdef".charAt(i12 & 15) | ("0123456789abcdef".charAt(i12 >> 4) << '\b');
        }
        f46102a = iArr;
        int[] iArr2 = new int[256];
        for (int i13 = 0; i13 < 256; i13++) {
            iArr2[i13] = "0123456789ABCDEF".charAt(i13 & 15) | ("0123456789ABCDEF".charAt(i13 >> 4) << '\b');
        }
        int[] iArr3 = new int[256];
        for (int i14 = 0; i14 < 256; i14++) {
            iArr3[i14] = -1;
        }
        int i15 = 0;
        int i16 = 0;
        while (i15 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i15)] = i16;
            i15++;
            i16++;
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i17)] = i18;
            i17++;
            i18++;
        }
        long[] jArr = new long[256];
        for (int i19 = 0; i19 < 256; i19++) {
            jArr[i19] = -1;
        }
        int i21 = 0;
        int i22 = 0;
        while (i21 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i21)] = i22;
            i21++;
            i22++;
        }
        int i23 = 0;
        while (i11 < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i11)] = i23;
            i11++;
            i23++;
        }
        f46103b = jArr;
    }

    /* JADX INFO: renamed from: a */
    public static final void m21630a(int i11, int i12, String str) {
        int i13 = i12 - i11;
        if (i13 < 1) {
            String strSubstring = str.substring(i11, i12);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            StringBuilder sbM8499p = AbstractC2834b.m8499p("Expected at least 1 hexadecimal digits at index ", i11, ", but was \"", strSubstring, "\" of length ");
            sbM8499p.append(i13);
            throw new NumberFormatException(sbM8499p.toString());
        }
        if (i13 > 16) {
            int i14 = (i13 + i11) - 16;
            while (i11 < i14) {
                if (str.charAt(i11) != '0') {
                    StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Expected the hexadecimal digit '0' at index ", ", but was '");
                    sbM19444j.append(str.charAt(i11));
                    sbM19444j.append("'.\nThe result won't fit the type being parsed.");
                    throw new NumberFormatException(sbM19444j.toString());
                }
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m21631b(int i11, int i12, String str) {
        C12158h format = C12158h.f46107d;
        AbstractC6405j.m14278f(format, "format");
        AbstractC11287rf.m20550a(i11, i12, str.length());
        if (format.f46110c.f46106a) {
            m21630a(i11, i12, str);
            return m21632c(i11, i12, str);
        }
        if (i12 - i11 > 0) {
            m21630a(i11, i12, str);
            return m21632c(i11, i12, str);
        }
        String strSubstring = str.substring(i11, i12);
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected a hexadecimal number with prefix \"\" and suffix \"\", but was ".concat(strSubstring));
    }

    /* JADX INFO: renamed from: c */
    public static final long m21632c(int i11, int i12, String str) {
        long j11 = 0;
        while (i11 < i12) {
            long j12 = j11 << 4;
            char cCharAt = str.charAt(i11);
            if ((cCharAt >>> '\b') == 0) {
                long j13 = f46103b[cCharAt];
                if (j13 >= 0) {
                    j11 = j12 | j13;
                    i11++;
                }
            }
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Expected a hexadecimal digit at index ", ", but was ");
            sbM19444j.append(str.charAt(i11));
            throw new NumberFormatException(sbM19444j.toString());
        }
        return j11;
    }
}
