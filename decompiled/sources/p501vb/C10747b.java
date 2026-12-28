package p501vb;

import p578y9.AbstractC12575pa;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: vb.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10747b extends AbstractC12575pa {

    /* JADX INFO: renamed from: c */
    public static final char[] f42889c = {'+'};

    /* JADX INFO: renamed from: d */
    public static final char[] f42890d = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: renamed from: a */
    public final boolean f42891a;

    /* JADX INFO: renamed from: b */
    public final boolean[] f42892b;

    public C10747b(String str, boolean z9) {
        if (str.matches(".*[0-9A-Za-z].*")) {
            throw new IllegalArgumentException("Alphanumeric ASCII characters are always 'safe' and should not be escaped.");
        }
        if (z9 && str.contains(" ")) {
            throw new IllegalArgumentException("plusForSpace cannot be specified when space is a 'safe' character");
        }
        if (str.contains("%")) {
            throw new IllegalArgumentException("The '%' character cannot be specified as 'safe'");
        }
        this.f42891a = z9;
        char[] charArray = str.toCharArray();
        int iMax = 122;
        for (char c11 : charArray) {
            iMax = Math.max((int) c11, iMax);
        }
        boolean[] zArr = new boolean[iMax + 1];
        for (int i11 = 48; i11 <= 57; i11++) {
            zArr[i11] = true;
        }
        for (int i12 = 65; i12 <= 90; i12++) {
            zArr[i12] = true;
        }
        for (int i13 = 97; i13 <= 122; i13++) {
            zArr[i13] = true;
        }
        for (char c12 : charArray) {
            zArr[c12] = true;
        }
        this.f42892b = zArr;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:55:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:58:0x01af  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d7  */
    /* JADX INFO: renamed from: a */
    public final String m20080a(String str) {
        int i11;
        char[] cArr;
        int i12;
        int i13;
        char cCharAt;
        int i14;
        int i15;
        int length;
        char[] cArr2;
        int length2 = str.length();
        int i16 = 0;
        while (i16 < length2) {
            char cCharAt2 = str.charAt(i16);
            boolean[] zArr = this.f42892b;
            if (cCharAt2 >= zArr.length || !zArr[cCharAt2]) {
                int length3 = str.length();
                char[] cArr3 = (char[]) AbstractC10748c.f42893a.get();
                int i17 = 0;
                int length4 = 0;
                while (i16 < length3) {
                    if (i16 >= length3) {
                        throw new IndexOutOfBoundsException("Index exceeds specified range");
                    }
                    int i18 = i16 + 1;
                    char cCharAt3 = str.charAt(i16);
                    int codePoint = cCharAt3;
                    if (cCharAt3 >= 55296) {
                        codePoint = cCharAt3;
                        if (cCharAt3 <= 57343) {
                            if (cCharAt3 > 56319) {
                                throw new IllegalArgumentException("Unexpected low surrogate character '" + cCharAt3 + "' with value " + ((int) cCharAt3) + " at index " + i16);
                            }
                            if (i18 == length3) {
                                codePoint = -cCharAt3;
                            } else {
                                char cCharAt4 = str.charAt(i18);
                                if (!Character.isLowSurrogate(cCharAt4)) {
                                    throw new IllegalArgumentException("Expected low surrogate but got char '" + cCharAt4 + "' with value " + ((int) cCharAt4) + " at index " + i18);
                                }
                                codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                            }
                        }
                    }
                    if (codePoint < 0) {
                        throw new IllegalArgumentException("Trailing high surrogate at end of input");
                    }
                    if (codePoint >= zArr.length || !zArr[codePoint]) {
                        if (codePoint == 32 && this.f42891a) {
                            cArr = f42889c;
                        } else {
                            char[] cArr4 = f42890d;
                            i11 = 1;
                            if (codePoint <= 127) {
                                cArr = new char[]{'%', cArr4[codePoint >>> 4], cArr4[codePoint & 15]};
                            } else if (codePoint <= 2047) {
                                cArr = new char[]{'%', cArr4[12 | (codePoint >>> 10)], cArr4[(codePoint >>> 6) & 15], '%', cArr4[((codePoint >>> 4) & 3) | 8], cArr4[codePoint & 15]};
                            } else if (codePoint <= 65535) {
                                cArr = new char[]{'%', 'E', cArr4[codePoint >>> 12], '%', cArr4[((codePoint >>> 10) & 3) | 8], cArr4[(codePoint >>> 6) & 15], '%', cArr4[((codePoint >>> 4) & 3) | 8], cArr4[codePoint & 15]};
                            } else {
                                if (codePoint > 1114111) {
                                    throw new IllegalArgumentException(AbstractC8471a.m17545f(codePoint, "Invalid unicode character value "));
                                }
                                cArr = new char[]{'%', 'F', cArr4[(codePoint >>> 18) & 7], '%', cArr4[((codePoint >>> 16) & 3) | 8], cArr4[(codePoint >>> 12) & 15], '%', cArr4[((codePoint >>> 10) & 3) | 8], cArr4[(codePoint >>> 6) & 15], '%', cArr4[((codePoint >>> 4) & 3) | 8], cArr4[codePoint & 15]};
                            }
                        }
                        if (Character.isSupplementaryCodePoint(codePoint)) {
                            i12 = 2;
                        } else {
                            i12 = i11;
                        }
                        i13 = i12 + i16;
                        if (cArr != null) {
                            i14 = i16 - i17;
                            i15 = length4 + i14;
                            length = cArr.length + i15;
                            if (cArr3.length < length) {
                                cArr2 = new char[((length + length3) - i16) + 32];
                                if (length4 > 0) {
                                    System.arraycopy(cArr3, 0, cArr2, 0, length4);
                                }
                                cArr3 = cArr2;
                            }
                            if (i14 > 0) {
                                str.getChars(i17, i16, cArr3, length4);
                                length4 = i15;
                            }
                            if (cArr.length > 0) {
                                System.arraycopy(cArr, 0, cArr3, length4, cArr.length);
                                length4 += cArr.length;
                            }
                            i17 = i13;
                        }
                        i16 = i13;
                        while (i16 < length3) {
                            cCharAt = str.charAt(i16);
                            if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                                break;
                            }
                            i16++;
                        }
                    } else {
                        cArr = null;
                    }
                    i11 = 1;
                    if (Character.isSupplementaryCodePoint(codePoint)) {
                        i12 = 2;
                    } else {
                        i12 = i11;
                    }
                    i13 = i12 + i16;
                    if (cArr != null) {
                        i14 = i16 - i17;
                        i15 = length4 + i14;
                        length = cArr.length + i15;
                        if (cArr3.length < length) {
                            cArr2 = new char[((length + length3) - i16) + 32];
                            if (length4 > 0) {
                                System.arraycopy(cArr3, 0, cArr2, 0, length4);
                            }
                            cArr3 = cArr2;
                        }
                        if (i14 > 0) {
                            str.getChars(i17, i16, cArr3, length4);
                            length4 = i15;
                        }
                        if (cArr.length > 0) {
                            System.arraycopy(cArr, 0, cArr3, length4, cArr.length);
                            length4 += cArr.length;
                        }
                        i17 = i13;
                    }
                    i16 = i13;
                    while (i16 < length3) {
                        cCharAt = str.charAt(i16);
                        if (cCharAt >= zArr.length) {
                            break;
                        }
                        break;
                        break;
                    }
                }
                int i19 = length3 - i17;
                if (i19 > 0) {
                    int i21 = i19 + length4;
                    if (cArr3.length < i21) {
                        char[] cArr5 = new char[i21];
                        if (length4 > 0) {
                            System.arraycopy(cArr3, 0, cArr5, 0, length4);
                        }
                        cArr3 = cArr5;
                    }
                    str.getChars(i17, length3, cArr3, length4);
                    length4 = i21;
                }
                return new String(cArr3, 0, length4);
            }
            i16++;
        }
        return str;
    }
}
