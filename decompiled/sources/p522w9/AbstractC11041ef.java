package p522w9;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import p301m3.C7143f;

/* JADX INFO: renamed from: w9.ef */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11041ef {
    /* JADX INFO: renamed from: a */
    public static float[] m20371a(int i11, float[] fArr) {
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i11, length);
        float[] fArr2 = new float[i11];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d7 A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static C7143f[] m20372b(String str) {
        int i11;
        String strTrim;
        float[] fArrM20371a;
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        int i13 = 0;
        int i14 = 1;
        while (i14 < str.length()) {
            while (i14 < str.length()) {
                char cCharAt = str.charAt(i14);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i13, i14).trim();
                        if (strTrim.isEmpty()) {
                            if (strTrim.charAt(i12) != 'z' || strTrim.charAt(i12) == 'Z') {
                                fArrM20371a = new float[i12];
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i15 = i12;
                                    int i16 = 1;
                                    while (i16 < length) {
                                        int i17 = i12;
                                        int i18 = i17;
                                        int i19 = i18;
                                        int i21 = i19;
                                        for (int i22 = i16; i22 < strTrim.length(); i22++) {
                                            char cCharAt2 = strTrim.charAt(i22);
                                            if (cCharAt2 == ' ') {
                                                i17 = 0;
                                                i19 = 1;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case ',':
                                                        i17 = 0;
                                                        i19 = 1;
                                                        break;
                                                    case '-':
                                                        if (i22 == i16 || i17 != 0) {
                                                            i17 = 0;
                                                        } else {
                                                            i17 = 0;
                                                            i19 = 1;
                                                            i21 = 1;
                                                        }
                                                        break;
                                                    case '.':
                                                        if (i18 == 0) {
                                                            i17 = 0;
                                                            i18 = 1;
                                                        } else {
                                                            i17 = 0;
                                                            i19 = 1;
                                                            i21 = 1;
                                                        }
                                                        break;
                                                    default:
                                                        i17 = 0;
                                                        break;
                                                }
                                            } else {
                                                i17 = 1;
                                            }
                                            if (i19 != 0) {
                                                if (i16 < i22) {
                                                    fArr[i15] = Float.parseFloat(strTrim.substring(i16, i22));
                                                    i15++;
                                                }
                                                if (i21 != 0) {
                                                    i16 = i22;
                                                } else {
                                                    i16 = i22 + 1;
                                                }
                                                i12 = 0;
                                            }
                                        }
                                        if (i16 < i22) {
                                            fArr[i15] = Float.parseFloat(strTrim.substring(i16, i22));
                                            i15++;
                                        }
                                        if (i21 != 0) {
                                            i16 = i22;
                                        } else {
                                            i16 = i22 + 1;
                                        }
                                        i12 = 0;
                                    }
                                    fArrM20371a = m20371a(i15, fArr);
                                    i12 = 0;
                                } catch (NumberFormatException e2) {
                                    throw new RuntimeException(AbstractC2834b.m8493j("error in parsing \"", strTrim, "\""), e2);
                                }
                            }
                            arrayList.add(new C7143f(strTrim.charAt(i12), fArrM20371a));
                        }
                        i13 = i14;
                        i14++;
                        i12 = 0;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i14++;
            }
            strTrim = str.substring(i13, i14).trim();
            if (strTrim.isEmpty()) {
                if (strTrim.charAt(i12) != 'z') {
                    fArrM20371a = new float[i12];
                } else {
                    fArrM20371a = new float[i12];
                }
                arrayList.add(new C7143f(strTrim.charAt(i12), fArrM20371a));
            }
            i13 = i14;
            i14++;
            i12 = 0;
        }
        if (i14 - i13 != 1 || i13 >= str.length()) {
            i11 = 0;
        } else {
            i11 = 0;
            arrayList.add(new C7143f(str.charAt(i13), new float[0]));
        }
        return (C7143f[]) arrayList.toArray(new C7143f[i11]);
    }

    /* JADX INFO: renamed from: c */
    public static C7143f[] m20373c(C7143f[] c7143fArr) {
        C7143f[] c7143fArr2 = new C7143f[c7143fArr.length];
        for (int i11 = 0; i11 < c7143fArr.length; i11++) {
            c7143fArr2[i11] = new C7143f(c7143fArr[i11]);
        }
        return c7143fArr2;
    }
}
