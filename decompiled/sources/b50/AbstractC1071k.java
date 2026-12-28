package b50;

import c50.AbstractC1560d;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.AccessController;
import java.util.Vector;

/* JADX INFO: renamed from: b50.k */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1071k {

    /* JADX INFO: renamed from: a */
    public static final String f4808a;

    static {
        try {
            try {
                f4808a = (String) AccessController.doPrivileged(new C1070j());
            } catch (Exception unused) {
                f4808a = String.format("%n", new Object[0]);
            }
        } catch (Exception unused2) {
            f4808a = "\n";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m2673a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i11 = 0; i11 != length; i11++) {
            cArr[i11] = (char) (bArr[i11] & 255);
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: b */
    public static String m2674b(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        short[] sArr = AbstractC1560d.f6370a;
        int i11 = 0;
        int i12 = 0;
        loop0: while (i11 < length) {
            int i13 = i11 + 1;
            byte b9 = bArr[i11];
            if (b9 < 0) {
                short s5 = AbstractC1560d.f6370a[b9 & 127];
                int i14 = s5 >>> 8;
                byte b11 = (byte) s5;
                while (true) {
                    if (b11 >= 0) {
                        if (i13 < length) {
                            int i15 = i13 + 1;
                            byte b12 = bArr[i13];
                            i14 = (i14 << 6) | (b12 & 63);
                            b11 = AbstractC1560d.f6371b[b11 + ((b12 & 255) >>> 4)];
                            i13 = i15;
                        }
                    } else if (b11 != -2) {
                        if (i14 <= 65535) {
                            if (i12 < length) {
                                cArr[i12] = (char) i14;
                                i12++;
                                i11 = i13;
                            }
                        } else if (i12 < length - 1) {
                            int i16 = i12 + 1;
                            cArr[i12] = (char) ((i14 >>> 10) + 55232);
                            i12 += 2;
                            cArr[i16] = (char) ((i14 & 1023) | 56320);
                            i11 = i13;
                        }
                    }
                    i12 = -1;
                    break;
                }
            }
            if (i12 >= length) {
                i12 = -1;
                break;
            }
            cArr[i12] = (char) b9;
            i11 = i13;
            i12++;
        }
        if (i12 >= 0) {
            return new String(cArr, 0, i12);
        }
        throw new IllegalArgumentException("Invalid UTF-8 input");
    }

    /* JADX INFO: renamed from: c */
    public static String[] m2675c(String str) {
        int i11;
        Vector vector = new Vector();
        boolean z9 = true;
        while (true) {
            if (!z9) {
                break;
            }
            int iIndexOf = str.indexOf(46);
            if (iIndexOf >= 0) {
                vector.addElement(str.substring(0, iIndexOf));
                str = str.substring(iIndexOf + 1);
            } else {
                vector.addElement(str);
                z9 = false;
            }
        }
        int size = vector.size();
        String[] strArr = new String[size];
        for (i11 = 0; i11 != size; i11++) {
            strArr[i11] = (String) vector.elementAt(i11);
        }
        return strArr;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m2676d(String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 != length; i11++) {
            bArr[i11] = (byte) str.charAt(i11);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: e */
    public static String m2677e(String str) {
        char[] charArray = str.toCharArray();
        boolean z9 = false;
        for (int i11 = 0; i11 != charArray.length; i11++) {
            char c11 = charArray[i11];
            if ('A' <= c11 && 'Z' >= c11) {
                charArray[i11] = (char) (c11 + ' ');
                z9 = true;
            }
        }
        return z9 ? new String(charArray) : str;
    }

    /* JADX INFO: renamed from: f */
    public static void m2678f(char[] cArr, int i11, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        int i12;
        int i13;
        if (i11 < 1) {
            return;
        }
        byte[] bArr = new byte[64];
        int i14 = 0;
        int i15 = 0;
        while (true) {
            int i16 = i14 + 1;
            char c11 = cArr[i14];
            if (c11 < 128) {
                i12 = i15 + 1;
                bArr[i15] = (byte) c11;
            } else {
                if (c11 < 2048) {
                    int i17 = i15 + 1;
                    bArr[i15] = (byte) ((c11 >> 6) | 192);
                    i13 = i15 + 2;
                    bArr[i17] = (byte) ((c11 & '?') | 128);
                } else if (c11 < 55296 || c11 > 57343) {
                    bArr[i15] = (byte) ((c11 >> '\f') | 224);
                    bArr[i15 + 1] = (byte) (((c11 >> 6) & 63) | 128);
                    i12 = i15 + 3;
                    bArr[i15 + 2] = (byte) ((c11 & '?') | 128);
                } else {
                    if (c11 > 56319) {
                        throw new IllegalStateException("invalid UTF-16 high surrogate");
                    }
                    if (i16 >= i11) {
                        throw new IllegalStateException("invalid UTF-16 codepoint (truncated surrogate pair)");
                    }
                    int i18 = i14 + 2;
                    char c12 = cArr[i16];
                    if (c12 < 56320 || c12 > 57343) {
                        throw new IllegalStateException("invalid UTF-16 low surrogate");
                    }
                    int i19 = ((c12 & 1023) | ((c11 & 1023) << 10)) + SpenSettingSelectionInfo.FIND_TYPE_LINK;
                    bArr[i15] = (byte) ((i19 >> 18) | 240);
                    bArr[i15 + 1] = (byte) (((i19 >> 12) & 63) | 128);
                    int i21 = i15 + 3;
                    bArr[i15 + 2] = (byte) (((i19 >> 6) & 63) | 128);
                    i13 = i15 + 4;
                    bArr[i21] = (byte) ((i19 & 63) | 128);
                    i16 = i18;
                }
                i12 = i13;
            }
            if (i12 + 4 > 64) {
                byteArrayOutputStream.write(bArr, 0, i12);
                i15 = 0;
            } else {
                i15 = i12;
            }
            if (i16 >= i11) {
                if (i15 > 0) {
                    byteArrayOutputStream.write(bArr, 0, i15);
                    return;
                }
                return;
            }
            i14 = i16;
        }
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m2679g(char[] cArr) {
        int length = cArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m2678f(cArr, length, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            throw AbstractC1064d.m2614B(e2, "cannot encode string to byte array!");
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m2680h(String str) {
        char[] charArray = str.toCharArray();
        boolean z9 = false;
        for (int i11 = 0; i11 != charArray.length; i11++) {
            char c11 = charArray[i11];
            if ('a' <= c11 && 'z' >= c11) {
                charArray[i11] = (char) (c11 - ' ');
                z9 = true;
            }
        }
        return z9 ? new String(charArray) : str;
    }
}
