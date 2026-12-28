package c10;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: c10.r1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1383r1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5637a;

    /* JADX INFO: renamed from: b */
    public final byte[] f5638b;

    /* JADX INFO: renamed from: c */
    public final byte[] f5639c;

    public C1383r1(int i11) {
        this.f5637a = i11;
        int i12 = 0;
        switch (i11) {
            case 3:
                this.f5638b = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
                byte[] bArr = new byte[128];
                this.f5639c = bArr;
                for (int i13 = 0; i13 < bArr.length; i13++) {
                    bArr[i13] = -1;
                }
                while (true) {
                    byte[] bArr2 = this.f5638b;
                    if (i12 >= bArr2.length) {
                        bArr[65] = bArr[97];
                        bArr[66] = bArr[98];
                        bArr[67] = bArr[99];
                        bArr[68] = bArr[100];
                        bArr[69] = bArr[101];
                        bArr[70] = bArr[102];
                    } else {
                        bArr[bArr2[i12]] = (byte) i12;
                        i12++;
                    }
                    break;
                }
                break;
            default:
                this.f5638b = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
                byte[] bArr3 = new byte[128];
                this.f5639c = bArr3;
                for (int i14 = 0; i14 < 128; i14++) {
                    bArr3[i14] = -1;
                }
                while (true) {
                    byte[] bArr4 = this.f5638b;
                    if (i12 < bArr4.length) {
                        bArr3[bArr4[i12]] = (byte) i12;
                        i12++;
                    }
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m3054d(char c11) {
        return c11 == '\n' || c11 == '\r' || c11 == '\t' || c11 == ' ';
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3055e(char c11) {
        return c11 == '\n' || c11 == '\r' || c11 == '\t' || c11 == ' ';
    }

    /* JADX INFO: renamed from: f */
    public static int m3056f(int i11, int i12, String str) {
        while (i11 < i12 && m3054d(str.charAt(i11))) {
            i11++;
        }
        return i11;
    }

    /* JADX INFO: renamed from: a */
    public int m3057a(String str, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        char c11;
        switch (this.f5637a) {
            case 2:
                byte[] bArr = new byte[54];
                int length = str.length();
                while (length > 0 && m3054d(str.charAt(length - 1))) {
                    length--;
                }
                if (length == 0) {
                    return 0;
                }
                int i11 = length;
                int i12 = 0;
                while (true) {
                    c11 = 4;
                    if (i11 > 0 && i12 != 4) {
                        if (!m3054d(str.charAt(i11 - 1))) {
                            i12++;
                        }
                        i11--;
                    }
                }
                int iM3056f = m3056f(0, i11, str);
                int i13 = 0;
                int i14 = 0;
                while (true) {
                    byte[] bArr2 = this.f5639c;
                    if (iM3056f >= i11) {
                        if (i13 > 0) {
                            byteArrayOutputStream.write(bArr, 0, i13);
                        }
                        int iM3056f2 = m3056f(iM3056f, length, str);
                        int iM3056f3 = m3056f(iM3056f2 + 1, length, str);
                        int iM3056f4 = m3056f(iM3056f3 + 1, length, str);
                        int iM3056f5 = m3056f(iM3056f4 + 1, length, str);
                        char cCharAt = str.charAt(iM3056f2);
                        char cCharAt2 = str.charAt(iM3056f3);
                        char cCharAt3 = str.charAt(iM3056f4);
                        char cCharAt4 = str.charAt(iM3056f5);
                        int i15 = 2;
                        if (cCharAt3 == '=') {
                            if (cCharAt4 != '=') {
                                throw new IOException("invalid characters encountered at end of base64 data");
                            }
                            byte b9 = bArr2[cCharAt];
                            byte b11 = bArr2[cCharAt2];
                            if ((b9 | b11) < 0) {
                                throw new IOException("invalid characters encountered at end of base64 data");
                            }
                            byteArrayOutputStream.write((b9 << 2) | (b11 >> 4));
                            i15 = 1;
                        } else if (cCharAt4 == '=') {
                            byte b12 = bArr2[cCharAt];
                            byte b13 = bArr2[cCharAt2];
                            byte b14 = bArr2[cCharAt3];
                            if ((b12 | b13 | b14) < 0) {
                                throw new IOException("invalid characters encountered at end of base64 data");
                            }
                            byteArrayOutputStream.write((b12 << 2) | (b13 >> 4));
                            byteArrayOutputStream.write((b13 << 4) | (b14 >> 2));
                        } else {
                            byte b15 = bArr2[cCharAt];
                            byte b16 = bArr2[cCharAt2];
                            byte b17 = bArr2[cCharAt3];
                            byte b18 = bArr2[cCharAt4];
                            if ((b15 | b16 | b17 | b18) < 0) {
                                throw new IOException("invalid characters encountered at end of base64 data");
                            }
                            byteArrayOutputStream.write((b15 << 2) | (b16 >> 4));
                            byteArrayOutputStream.write((b16 << 4) | (b17 >> 2));
                            byteArrayOutputStream.write((b17 << 6) | b18);
                            i15 = 3;
                        }
                        return i14 + i15;
                    }
                    int i16 = iM3056f + 1;
                    byte b19 = bArr2[str.charAt(iM3056f)];
                    int iM3056f6 = m3056f(i16, i11, str);
                    int i17 = iM3056f6 + 1;
                    byte b20 = bArr2[str.charAt(iM3056f6)];
                    int iM3056f7 = m3056f(i17, i11, str);
                    int i18 = iM3056f7 + 1;
                    byte b21 = bArr2[str.charAt(iM3056f7)];
                    int iM3056f8 = m3056f(i18, i11, str);
                    char c12 = c11;
                    int i19 = iM3056f8 + 1;
                    byte b22 = bArr2[str.charAt(iM3056f8)];
                    if ((b19 | b20 | b21 | b22) < 0) {
                        throw new IOException("invalid characters encountered in base64 data");
                    }
                    bArr[i13] = (byte) ((b19 << 2) | (b20 >> 4));
                    int i21 = i13 + 2;
                    bArr[i13 + 1] = (byte) ((b20 << 4) | (b21 >> 2));
                    i13 += 3;
                    bArr[i21] = (byte) (b22 | (b21 << 6));
                    i14 += 3;
                    if (i13 == 54) {
                        byteArrayOutputStream.write(bArr);
                        i13 = 0;
                    }
                    iM3056f = m3056f(i19, i11, str);
                    c11 = c12;
                }
                break;
            default:
                byte[] bArr3 = new byte[36];
                int length2 = str.length();
                while (length2 > 0 && m3055e(str.charAt(length2 - 1))) {
                    length2--;
                }
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (i22 < length2) {
                    while (i22 < length2 && m3055e(str.charAt(i22))) {
                        i22++;
                    }
                    int i25 = i22 + 1;
                    char cCharAt5 = str.charAt(i22);
                    byte[] bArr4 = this.f5639c;
                    byte b23 = bArr4[cCharAt5];
                    while (i25 < length2 && m3055e(str.charAt(i25))) {
                        i25++;
                    }
                    int i26 = i25 + 1;
                    byte b24 = bArr4[str.charAt(i25)];
                    if ((b23 | b24) < 0) {
                        throw new IOException("invalid characters encountered in Hex string");
                    }
                    int i27 = i23 + 1;
                    bArr3[i23] = (byte) ((b23 << 4) | b24);
                    if (i27 == 36) {
                        byteArrayOutputStream.write(bArr3);
                        i23 = 0;
                    } else {
                        i23 = i27;
                    }
                    i24++;
                    i22 = i26;
                }
                if (i23 > 0) {
                    byteArrayOutputStream.write(bArr3, 0, i23);
                }
                return i24;
        }
    }

    /* JADX INFO: renamed from: b */
    public byte[] m3058b(int i11, int i12, String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("'str' cannot be null");
        }
        if (i11 < 0 || i12 < 0 || i11 > str.length() - i12) {
            throw new IndexOutOfBoundsException("invalid offset and/or length specified");
        }
        if ((i12 & 1) != 0) {
            throw new IOException("a hexadecimal encoding must have an even number of characters");
        }
        int i13 = i12 >>> 1;
        byte[] bArr = new byte[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            char cCharAt = str.charAt(i11);
            byte[] bArr2 = this.f5639c;
            i11 += 2;
            int i15 = bArr2[str.charAt(i11 + 1)] | (bArr2[cCharAt] << 4);
            if (i15 < 0) {
                throw new IOException("invalid characters encountered in Hex string");
            }
            bArr[i14] = (byte) i15;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public int m3059c(byte[] bArr, int i11, int i12, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        byte[] bArr2;
        if (i12 < 0) {
            return 0;
        }
        byte[] bArr3 = new byte[72];
        int i13 = i12;
        int i14 = 0;
        while (i13 > 0) {
            int iMin = Math.min(54, i13);
            int i15 = i14 + iMin;
            int i16 = i15 - 2;
            int i17 = 0;
            int i18 = i14;
            while (true) {
                bArr2 = this.f5638b;
                if (i18 >= i16) {
                    break;
                }
                byte b9 = bArr[i18];
                int i19 = i18 + 2;
                int i21 = bArr[i18 + 1] & 255;
                i18 += 3;
                byte b11 = bArr[i19];
                bArr3[i17] = bArr2[(b9 >>> 2) & 63];
                bArr3[i17 + 1] = bArr2[((b9 << 4) | (i21 >>> 4)) & 63];
                int i22 = i17 + 3;
                bArr3[i17 + 2] = bArr2[((i21 << 2) | ((b11 & 255) >>> 6)) & 63];
                i17 += 4;
                bArr3[i22] = bArr2[b11 & 63];
            }
            int i23 = iMin - (i18 - i14);
            if (i23 == 1) {
                int i24 = bArr[i18] & 255;
                bArr3[i17] = bArr2[(i24 >>> 2) & 63];
                bArr3[i17 + 1] = bArr2[(i24 << 4) & 63];
                int i25 = i17 + 3;
                bArr3[i17 + 2] = 61;
                i17 += 4;
                bArr3[i25] = 61;
            } else if (i23 == 2) {
                int i26 = i18 + 1;
                int i27 = bArr[i18] & 255;
                int i28 = bArr[i26] & 255;
                bArr3[i17] = bArr2[(i27 >>> 2) & 63];
                bArr3[i17 + 1] = bArr2[((i27 << 4) | (i28 >>> 4)) & 63];
                int i29 = i17 + 3;
                bArr3[i17 + 2] = bArr2[(i28 << 2) & 63];
                i17 += 4;
                bArr3[i29] = 61;
            }
            byteArrayOutputStream.write(bArr3, 0, i17);
            i13 -= iMin;
            i14 = i15;
        }
        return ((i12 + 2) / 3) * 4;
    }

    public /* synthetic */ C1383r1(int i11, byte[] bArr, byte[] bArr2) {
        this.f5637a = i11;
        this.f5638b = bArr;
        this.f5639c = bArr2;
    }
}
