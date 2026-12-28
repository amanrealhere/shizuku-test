package com.google.protobuf;

import java.math.BigInteger;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.s9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1979s9 {

    /* JADX INFO: renamed from: a */
    public static final Logger f8084a = Logger.getLogger(AbstractC1979s9.class.getName());

    static {
        int i11 = C2003u9.f8140a;
        C2003u9 c2003u9 = AbstractC1991t9.f8111a;
    }

    /* JADX INFO: renamed from: a */
    public static int m4610a(byte b9) {
        if (48 > b9 || b9 > 57) {
            return (97 > b9 || b9 > 122) ? b9 - 55 : b9 - 87;
        }
        return b9 - 48;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4611b(byte b9) {
        if (48 <= b9 && b9 <= 57) {
            return true;
        }
        if (97 > b9 || b9 > 102) {
            return 65 <= b9 && b9 <= 70;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static long m4612c(String str, boolean z9, boolean z11) {
        int i11;
        int i12 = 0;
        if (str.startsWith("-", 0)) {
            if (!z9) {
                throw new NumberFormatException("Number must be positive: ".concat(str));
            }
            i12 = 1;
        }
        int i13 = i12;
        if (str.startsWith("0x", i12)) {
            i12 += 2;
            i11 = 16;
        } else {
            i11 = str.startsWith("0", i12) ? 8 : 10;
        }
        String strSubstring = str.substring(i12);
        if (strSubstring.length() < 16) {
            long j11 = Long.parseLong(strSubstring, i11);
            if (i13 != 0) {
                j11 = -j11;
            }
            if (!z11) {
                if (z9) {
                    if (j11 > 2147483647L || j11 < -2147483648L) {
                        throw new NumberFormatException("Number out of range for 32-bit signed integer: ".concat(str));
                    }
                } else if (j11 >= 4294967296L || j11 < 0) {
                    throw new NumberFormatException("Number out of range for 32-bit unsigned integer: ".concat(str));
                }
            }
            return j11;
        }
        BigInteger bigInteger = new BigInteger(strSubstring, i11);
        if (i13 != 0) {
            bigInteger = bigInteger.negate();
        }
        if (z11) {
            if (z9) {
                if (bigInteger.bitLength() > 63) {
                    throw new NumberFormatException("Number out of range for 64-bit signed integer: ".concat(str));
                }
            } else if (bigInteger.bitLength() > 64) {
                throw new NumberFormatException("Number out of range for 64-bit unsigned integer: ".concat(str));
            }
        } else if (z9) {
            if (bigInteger.bitLength() > 31) {
                throw new NumberFormatException("Number out of range for 32-bit signed integer: ".concat(str));
            }
        } else if (bigInteger.bitLength() > 32) {
            throw new NumberFormatException("Number out of range for 32-bit unsigned integer: ".concat(str));
        }
        return bigInteger.longValue();
    }

    /* JADX INFO: renamed from: d */
    public static C1897m m4613d(String str) throws C1943p9 {
        int i11;
        int i12;
        int length;
        int i13;
        byte b9;
        byte b11;
        String string = str.toString();
        C1897m c1897m = ByteString.f7388b;
        byte[] bytes = string.getBytes(AbstractC2048y6.f8318a);
        C1897m c1897m2 = new C1897m(bytes);
        int length2 = bytes.length;
        byte[] bArr = new byte[length2];
        int i14 = 0;
        int i15 = 0;
        while (i14 < bytes.length) {
            byte b12 = bytes[i14];
            if (b12 == 92) {
                int i16 = i14 + 1;
                if (i16 >= bytes.length) {
                    throw new C1943p9("Invalid escape sequence: '\\' at end of string.");
                }
                byte b13 = bytes[i16];
                if (48 > b13 || b13 > 55) {
                    if (b13 == 34) {
                        i11 = i15 + 1;
                        bArr[i15] = 34;
                    } else if (b13 == 39) {
                        i11 = i15 + 1;
                        bArr[i15] = 39;
                    } else if (b13 != 63) {
                        if (b13 == 85) {
                            int i17 = i14 + 2;
                            i12 = i14 + 9;
                            if (i12 >= bytes.length) {
                                throw new C1943p9("Invalid escape sequence: '\\U' with too few hex chars");
                            }
                            int iM4610a = 0;
                            int i18 = i17;
                            while (true) {
                                int i19 = i14 + 10;
                                if (i18 < i19) {
                                    byte b14 = bytes[i18];
                                    if (!m4611b(b14)) {
                                        throw new C1943p9("Invalid escape sequence: '\\U' with too few hex chars");
                                    }
                                    iM4610a = (iM4610a << 4) | m4610a(b14);
                                    i18++;
                                } else {
                                    if (!Character.isValidCodePoint(iM4610a)) {
                                        throw new C1943p9("Invalid escape sequence: '\\U" + c1897m2.mo3833A(i17, i19).m3836D() + "' is not a valid code point value");
                                    }
                                    Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(iM4610a);
                                    if (unicodeBlockOf != null && (unicodeBlockOf.equals(Character.UnicodeBlock.LOW_SURROGATES) || unicodeBlockOf.equals(Character.UnicodeBlock.HIGH_SURROGATES) || unicodeBlockOf.equals(Character.UnicodeBlock.HIGH_PRIVATE_USE_SURROGATES))) {
                                        throw new C1943p9("Invalid escape sequence: '\\U" + c1897m2.mo3833A(i17, i19).m3836D() + "' refers to a surrogate code unit");
                                    }
                                    byte[] bytes2 = new String(new int[]{iM4610a}, 0, 1).getBytes(AbstractC2048y6.f8318a);
                                    System.arraycopy(bytes2, 0, bArr, i15, bytes2.length);
                                    length = bytes2.length;
                                }
                            }
                        } else if (b13 == 92) {
                            i11 = i15 + 1;
                            bArr[i15] = 92;
                        } else if (b13 == 102) {
                            i11 = i15 + 1;
                            bArr[i15] = 12;
                        } else if (b13 == 110) {
                            i11 = i15 + 1;
                            bArr[i15] = 10;
                        } else if (b13 == 114) {
                            i11 = i15 + 1;
                            bArr[i15] = 13;
                        } else if (b13 == 120) {
                            int i21 = i14 + 2;
                            if (i21 >= bytes.length || !m4611b(bytes[i21])) {
                                throw new C1943p9("Invalid escape sequence: '\\x' with no digits");
                            }
                            int iM4610a2 = m4610a(bytes[i21]);
                            i14 += 3;
                            if (i14 >= bytes.length || !m4611b(bytes[i14])) {
                                i14 = i21;
                            } else {
                                iM4610a2 = (iM4610a2 * 16) + m4610a(bytes[i14]);
                            }
                            i13 = i15 + 1;
                            bArr[i15] = (byte) iM4610a2;
                        } else if (b13 == 97) {
                            i11 = i15 + 1;
                            bArr[i15] = 7;
                        } else if (b13 != 98) {
                            switch (b13) {
                                case 116:
                                    i11 = i15 + 1;
                                    bArr[i15] = 9;
                                    break;
                                case 117:
                                    int i22 = i14 + 2;
                                    i12 = i14 + 5;
                                    if (i12 < bytes.length && m4611b(bytes[i22])) {
                                        int i23 = i14 + 3;
                                        if (m4611b(bytes[i23])) {
                                            int i24 = i14 + 4;
                                            if (m4611b(bytes[i24]) && m4611b(bytes[i12])) {
                                                char cM4610a = (char) ((m4610a(bytes[i24]) << 4) | (m4610a(bytes[i22]) << 12) | (m4610a(bytes[i23]) << 8) | m4610a(bytes[i12]));
                                                if (cM4610a >= 55296 && cM4610a <= 57343) {
                                                    throw new C1943p9("Invalid escape sequence: '\\u' refers to a surrogate");
                                                }
                                                byte[] bytes3 = Character.toString(cM4610a).getBytes(AbstractC2048y6.f8318a);
                                                System.arraycopy(bytes3, 0, bArr, i15, bytes3.length);
                                                length = bytes3.length;
                                                break;
                                            }
                                        }
                                    }
                                    throw new C1943p9("Invalid escape sequence: '\\u' with too few hex chars");
                                case 118:
                                    i11 = i15 + 1;
                                    bArr[i15] = 11;
                                    break;
                                default:
                                    throw new C1943p9("Invalid escape sequence: '\\" + ((char) b13) + '\'');
                            }
                        } else {
                            i11 = i15 + 1;
                            bArr[i15] = 8;
                        }
                        i15 += length;
                        i14 = i12;
                    } else {
                        i11 = i15 + 1;
                        bArr[i15] = 63;
                    }
                    i15 = i11;
                    i14 = i16;
                } else {
                    int iM4610a3 = m4610a(b13);
                    int i25 = i14 + 2;
                    if (i25 < bytes.length && 48 <= (b11 = bytes[i25]) && b11 <= 55) {
                        iM4610a3 = (iM4610a3 * 8) + m4610a(b11);
                        i16 = i25;
                    }
                    i14 = i16 + 1;
                    if (i14 >= bytes.length || 48 > (b9 = bytes[i14]) || b9 > 55) {
                        i14 = i16;
                    } else {
                        iM4610a3 = (iM4610a3 * 8) + m4610a(b9);
                    }
                    i13 = i15 + 1;
                    bArr[i15] = (byte) iM4610a3;
                }
                i15 = i13;
            } else {
                bArr[i15] = b12;
                i15++;
            }
            i14++;
        }
        return length2 == i15 ? new C1897m(bArr) : ByteString.m3832l(0, i15, bArr);
    }
}
