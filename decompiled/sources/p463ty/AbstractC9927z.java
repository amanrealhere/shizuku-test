package p463ty;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ty.z */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9927z {

    /* JADX INFO: renamed from: a */
    public static final String[] f40631a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f40632b;

    static {
        String[] strArr = new String[93];
        for (int i11 = 0; i11 < 32; i11++) {
            strArr[i11] = "\\u" + m19181b(i11 >> 12) + m19181b(i11 >> 8) + m19181b(i11 >> 4) + m19181b(i11);
        }
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        f40631a = strArr;
        byte[] bArr = new byte[93];
        for (int i12 = 0; i12 < 32; i12++) {
            bArr[i12] = 1;
        }
        bArr[34] = 34;
        bArr[92] = 92;
        bArr[9] = 116;
        bArr[8] = 98;
        bArr[10] = 110;
        bArr[13] = 114;
        bArr[12] = 102;
        f40632b = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static final void m19180a(StringBuilder sb2, String value) {
        AbstractC6405j.m14278f(value, "value");
        sb2.append('\"');
        int length = value.length();
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = value.charAt(i12);
            String[] strArr = f40631a;
            if (cCharAt < strArr.length && strArr[cCharAt] != null) {
                sb2.append((CharSequence) value, i11, i12);
                sb2.append(strArr[cCharAt]);
                i11 = i12 + 1;
            }
        }
        if (i11 != 0) {
            sb2.append((CharSequence) value, i11, value.length());
        } else {
            sb2.append(value);
        }
        sb2.append('\"');
    }

    /* JADX INFO: renamed from: b */
    public static final char m19181b(int i11) {
        int i12 = i11 & 15;
        return (char) (i12 < 10 ? i12 + 48 : i12 + 87);
    }
}
