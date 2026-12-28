package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import p474u9.AbstractC10160j5;

/* JADX INFO: renamed from: com.google.protobuf.ma */
/* JADX INFO: loaded from: classes.dex */
public final class C1908ma {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7822a;

    public /* synthetic */ C1908ma(int i11) {
        this.f7822a = i11;
    }

    /* JADX INFO: renamed from: b */
    public static String m4311b(ByteBuffer byteBuffer, int i11, int i12) throws C1760a7 {
        if ((i11 | i12 | ((byteBuffer.limit() - i11) - i12)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i11), Integer.valueOf(i12)));
        }
        int i13 = i11 + i12;
        char[] cArr = new char[i12];
        int i14 = 0;
        while (i11 < i13) {
            byte b9 = byteBuffer.get(i11);
            if (b9 < 0) {
                break;
            }
            i11++;
            cArr[i14] = (char) b9;
            i14++;
        }
        int i15 = i14;
        while (i11 < i13) {
            int i16 = i11 + 1;
            byte b11 = byteBuffer.get(i11);
            if (b11 >= 0) {
                int i17 = i15 + 1;
                cArr[i15] = (char) b11;
                int i18 = i16;
                while (i18 < i13) {
                    byte b12 = byteBuffer.get(i18);
                    if (b12 < 0) {
                        break;
                    }
                    i18++;
                    cArr[i17] = (char) b12;
                    i17++;
                }
                i15 = i17;
                i11 = i18;
            } else if (b11 < -32) {
                if (i16 >= i13) {
                    throw C1760a7.m3913c();
                }
                i11 += 2;
                AbstractC10160j5.m19410b(b11, byteBuffer.get(i16), cArr, i15);
                i15++;
            } else if (b11 < -16) {
                if (i16 >= i13 - 1) {
                    throw C1760a7.m3913c();
                }
                int i19 = i11 + 2;
                i11 += 3;
                AbstractC10160j5.m19411c(b11, byteBuffer.get(i16), byteBuffer.get(i19), cArr, i15);
                i15++;
            } else {
                if (i16 >= i13 - 2) {
                    throw C1760a7.m3913c();
                }
                byte b13 = byteBuffer.get(i16);
                int i21 = i11 + 3;
                byte b14 = byteBuffer.get(i11 + 2);
                i11 += 4;
                AbstractC10160j5.m19409a(b11, b13, b14, byteBuffer.get(i21), cArr, i15);
                i15 += 2;
            }
        }
        return new String(cArr, 0, i15);
    }

    /* JADX INFO: renamed from: f */
    public static int m4312f(long j11, byte[] bArr, int i11, int i12) {
        if (i12 == 0) {
            C1908ma c1908ma = AbstractC1932oa.f7904a;
            if (i11 > -12) {
                return -1;
            }
            return i11;
        }
        if (i12 == 1) {
            return AbstractC1932oa.m4403d(i11, AbstractC1896la.m4291g(j11, bArr));
        }
        if (i12 == 2) {
            return AbstractC1932oa.m4404e(i11, AbstractC1896la.m4291g(j11, bArr), AbstractC1896la.m4291g(j11 + 1, bArr));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e A[LOOP:2: B:24:0x0058->B:27:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x0088  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:54:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0067 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final String m4313a(int i11, int i12, byte[] bArr) {
        int i13;
        int i14;
        byte b9;
        int i15;
        int i16;
        byte b11;
        switch (this.f7822a) {
            case 0:
                if ((i11 | i12 | ((bArr.length - i11) - i12)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
                }
                int i17 = i11 + i12;
                char[] cArr = new char[i12];
                int i18 = 0;
                while (i11 < i17) {
                    byte b12 = bArr[i11];
                    if (b12 < 0) {
                        i13 = i18;
                        while (i11 < i17) {
                            i14 = i11 + 1;
                            b9 = bArr[i11];
                            if (b9 >= 0) {
                                i15 = i13 + 1;
                                cArr[i13] = (char) b9;
                                i16 = i14;
                                while (i16 < i17) {
                                    b11 = bArr[i16];
                                    if (b11 >= 0) {
                                        i16++;
                                        cArr[i15] = (char) b11;
                                        i15++;
                                    } else {
                                        i13 = i15;
                                        i11 = i16;
                                    }
                                }
                                i13 = i15;
                                i11 = i16;
                            } else if (b9 < -32) {
                                if (i14 < i17) {
                                    throw C1760a7.m3913c();
                                }
                                i11 += 2;
                                AbstractC10160j5.m19410b(b9, bArr[i14], cArr, i13);
                                i13++;
                            } else if (b9 < -16) {
                                if (i14 < i17 - 1) {
                                    throw C1760a7.m3913c();
                                }
                                int i19 = i11 + 2;
                                i11 += 3;
                                AbstractC10160j5.m19411c(b9, bArr[i14], bArr[i19], cArr, i13);
                                i13++;
                            } else {
                                if (i14 < i17 - 2) {
                                    throw C1760a7.m3913c();
                                }
                                byte b13 = bArr[i14];
                                int i21 = i11 + 3;
                                byte b14 = bArr[i11 + 2];
                                i11 += 4;
                                AbstractC10160j5.m19409a(b9, b13, b14, bArr[i21], cArr, i13);
                                i13 += 2;
                            }
                        }
                        return new String(cArr, 0, i13);
                    }
                    i11++;
                    cArr[i18] = (char) b12;
                    i18++;
                }
                i13 = i18;
                while (i11 < i17) {
                    i14 = i11 + 1;
                    b9 = bArr[i11];
                    if (b9 >= 0) {
                        i15 = i13 + 1;
                        cArr[i13] = (char) b9;
                        i16 = i14;
                        while (i16 < i17) {
                            b11 = bArr[i16];
                            if (b11 >= 0) {
                                i16++;
                                cArr[i15] = (char) b11;
                                i15++;
                            } else {
                                i13 = i15;
                                i11 = i16;
                            }
                        }
                        i13 = i15;
                        i11 = i16;
                    } else if (b9 < -32) {
                        if (i14 < i17) {
                            throw C1760a7.m3913c();
                        }
                        i11 += 2;
                        AbstractC10160j5.m19410b(b9, bArr[i14], cArr, i13);
                        i13++;
                    } else if (b9 < -16) {
                        if (i14 < i17 - 1) {
                            throw C1760a7.m3913c();
                        }
                        int i110 = i11 + 2;
                        i11 += 3;
                        AbstractC10160j5.m19411c(b9, bArr[i14], bArr[i110], cArr, i13);
                        i13++;
                    } else {
                        if (i14 < i17 - 2) {
                            throw C1760a7.m3913c();
                        }
                        byte b15 = bArr[i14];
                        int i22 = i11 + 3;
                        byte b16 = bArr[i11 + 2];
                        i11 += 4;
                        AbstractC10160j5.m19409a(b9, b15, b16, bArr[i22], cArr, i13);
                        i13 += 2;
                    }
                }
                return new String(cArr, 0, i13);
            default:
                Charset charset = AbstractC2048y6.f8318a;
                String str = new String(bArr, i11, i12, charset);
                if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i11, i12 + i11))) {
                    throw C1760a7.m3913c();
                }
                return str;
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m4314c(String str, byte[] bArr, int i11, int i12) {
        int i13;
        int i14;
        char cCharAt;
        long j11;
        long j12;
        long j13;
        int i15;
        char cCharAt2;
        switch (this.f7822a) {
            case 0:
                int length = str.length();
                int i16 = i12 + i11;
                int i17 = 0;
                while (i17 < length && (i14 = i17 + i11) < i16 && (cCharAt = str.charAt(i17)) < 128) {
                    bArr[i14] = (byte) cCharAt;
                    i17++;
                }
                if (i17 == length) {
                    return i11 + length;
                }
                int i18 = i11 + i17;
                while (i17 < length) {
                    char cCharAt3 = str.charAt(i17);
                    if (cCharAt3 < 128 && i18 < i16) {
                        bArr[i18] = (byte) cCharAt3;
                        i18++;
                    } else if (cCharAt3 < 2048 && i18 <= i16 - 2) {
                        int i19 = i18 + 1;
                        bArr[i18] = (byte) ((cCharAt3 >>> 6) | 960);
                        i18 += 2;
                        bArr[i19] = (byte) ((cCharAt3 & '?') | 128);
                    } else {
                        if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || i18 > i16 - 3) {
                            if (i18 > i16 - 4) {
                                if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i13 = i17 + 1) == str.length() || !Character.isSurrogatePair(cCharAt3, str.charAt(i13)))) {
                                    throw new C1920na(i17, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt3 + " at index " + i18);
                            }
                            int i21 = i17 + 1;
                            if (i21 != str.length()) {
                                char cCharAt4 = str.charAt(i21);
                                if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                    int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                    bArr[i18] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i18 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i22 = i18 + 3;
                                    bArr[i18 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i18 += 4;
                                    bArr[i22] = (byte) ((codePoint & 63) | 128);
                                    i17 = i21;
                                } else {
                                    i17 = i21;
                                }
                            }
                            throw new C1920na(i17 - 1, length);
                        }
                        bArr[i18] = (byte) ((cCharAt3 >>> '\f') | 480);
                        int i23 = i18 + 2;
                        bArr[i18 + 1] = (byte) (((cCharAt3 >>> 6) & 63) | 128);
                        i18 += 3;
                        bArr[i23] = (byte) ((cCharAt3 & '?') | 128);
                    }
                    i17++;
                }
                return i18;
            default:
                long j14 = i11;
                long j15 = ((long) i12) + j14;
                int length2 = str.length();
                if (length2 > i12 || bArr.length - i12 < i11) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i11 + i12));
                }
                int i24 = 0;
                while (true) {
                    j11 = 1;
                    if (i24 < length2 && (cCharAt2 = str.charAt(i24)) < 128) {
                        AbstractC1896la.m4295k(bArr, j14, (byte) cCharAt2);
                        i24++;
                        j14 = 1 + j14;
                    }
                }
                if (i24 != length2) {
                    while (i24 < length2) {
                        char cCharAt5 = str.charAt(i24);
                        if (cCharAt5 < 128 && j14 < j15) {
                            AbstractC1896la.m4295k(bArr, j14, (byte) cCharAt5);
                            j13 = j15;
                            j12 = j11;
                            j14 += j11;
                        } else if (cCharAt5 >= 2048 || j14 > j15 - 2) {
                            j12 = j11;
                            if ((cCharAt5 >= 55296 && 57343 >= cCharAt5) || j14 > j15 - 3) {
                                j13 = j15;
                                if (j14 > j13 - 4) {
                                    if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i15 = i24 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, str.charAt(i15)))) {
                                        throw new C1920na(i24, length2);
                                    }
                                    throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt5 + " at index " + j14);
                                }
                                int i25 = i24 + 1;
                                if (i25 != length2) {
                                    char cCharAt6 = str.charAt(i25);
                                    if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                        int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                        AbstractC1896la.m4295k(bArr, j14, (byte) ((codePoint2 >>> 18) | 240));
                                        AbstractC1896la.m4295k(bArr, j14 + j12, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j16 = j14 + 3;
                                        AbstractC1896la.m4295k(bArr, j14 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        j14 += 4;
                                        AbstractC1896la.m4295k(bArr, j16, (byte) ((codePoint2 & 63) | 128));
                                        i24 = i25;
                                    } else {
                                        i24 = i25;
                                    }
                                }
                                throw new C1920na(i24 - 1, length2);
                            }
                            AbstractC1896la.m4295k(bArr, j14, (byte) ((cCharAt5 >>> '\f') | 480));
                            long j17 = j14 + 2;
                            j13 = j15;
                            AbstractC1896la.m4295k(bArr, j14 + j12, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                            j14 += 3;
                            AbstractC1896la.m4295k(bArr, j17, (byte) ((cCharAt5 & '?') | 128));
                        } else {
                            j12 = j11;
                            long j18 = j14 + j12;
                            AbstractC1896la.m4295k(bArr, j14, (byte) ((cCharAt5 >>> 6) | 960));
                            j14 += 2;
                            AbstractC1896la.m4295k(bArr, j18, (byte) ((cCharAt5 & '?') | 128));
                            j13 = j15;
                        }
                        i24++;
                        j11 = j12;
                        j15 = j13;
                    }
                }
                return (int) j14;
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m4315d(int i11, int i12, byte[] bArr) {
        return m4316e(bArr, 0, i11, i12) == 0;
    }

    /* JADX WARN: Code duplicated, block: B:171:0x025d  */
    /* JADX WARN: Code duplicated, block: B:176:0x0267 A[ADDED_TO_REGION, LOOP:6: B:176:0x0267->B:265:0x0267, LOOP_START, PHI: r2
      0x0267: PHI (r2v3 int) = (r2v2 int), (r2v7 int) binds: [B:174:0x0264, B:265:0x0267] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:178:0x026b  */
    /* JADX WARN: Code duplicated, block: B:183:0x0277 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x0279  */
    /* JADX WARN: Code duplicated, block: B:191:0x028b  */
    /* JADX WARN: Code duplicated, block: B:193:0x0291 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:205:0x02af  */
    /* JADX WARN: Code duplicated, block: B:207:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:209:0x02be  */
    /* JADX WARN: Code duplicated, block: B:244:? A[PHI: r2
      PHI (r2v1 int) = (r2v0 int), (r2v13 int), (r2v19 int), (r2v22 int) binds: [B:125:0x01d5, B:168:0x0258, B:149:0x0215, B:134:0x01e8] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x02c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x0280 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x01eb A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x02a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x0286 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x02a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x0282 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x0271 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x0267 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x0267 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (com.google.protobuf.AbstractC1896la.m4291g(r2, r23) > (-65)) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        r2 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006e, code lost:
    
        if (com.google.protobuf.AbstractC1896la.m4291g(r2, r23) > (-65)) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b5, code lost:
    
        if (com.google.protobuf.AbstractC1896la.m4291g(r2, r23) > (-65)) goto L18;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m4316e(byte[] bArr, int i11, int i12, int i13) {
        int i14;
        byte b9;
        byte b11;
        int i15;
        byte b12;
        int i16;
        byte b13;
        int i17;
        byte b14;
        int i18;
        long j11;
        int i19;
        byte bM4291g;
        long j12;
        long j13;
        byte bM4291g2;
        long j14;
        int i21 = i12;
        switch (this.f7822a) {
            case 0:
                if (i11 == 0) {
                    while (i21 < i13 && bArr[i21] >= 0) {
                        i21++;
                    }
                    if (i21 < i13) {
                        while (i21 < i13) {
                            i14 = i21 + 1;
                            b9 = bArr[i21];
                            if (b9 < 0) {
                                i21 = i14;
                            } else if (b9 < -32) {
                                if (i14 >= i13) {
                                    return b9;
                                }
                                if (b9 >= -62) {
                                    i21 += 2;
                                    if (bArr[i14] > -65) {
                                    }
                                }
                            } else if (b9 < -16) {
                                if (i14 >= i13 - 1) {
                                    return AbstractC1932oa.m4400a(i14, i13, bArr);
                                }
                                int i22 = i21 + 2;
                                b11 = bArr[i14];
                                if (b11 > -65 && ((b9 != -32 || b11 >= -96) && (b9 != -19 || b11 < -96))) {
                                    i21 += 3;
                                    if (bArr[i22] > -65) {
                                    }
                                }
                            } else {
                                if (i14 >= i13 - 2) {
                                    return AbstractC1932oa.m4400a(i14, i13, bArr);
                                }
                                i15 = i21 + 2;
                                b12 = bArr[i14];
                                if (b12 <= -65) {
                                    if ((((b12 + 112) + (b9 << 28)) >> 30) == 0) {
                                        i16 = i21 + 3;
                                        if (bArr[i15] <= -65) {
                                            i21 += 4;
                                            if (bArr[i16] > -65) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return 0;
                }
                if (i21 >= i13) {
                    return i11;
                }
                byte b15 = (byte) i11;
                if (b15 < -32) {
                    if (b15 >= -62) {
                        int i23 = i21 + 1;
                        if (bArr[i21] <= -65) {
                            i21 = i23;
                            while (i21 < i13) {
                                i21++;
                            }
                            if (i21 < i13) {
                                while (i21 < i13) {
                                    i14 = i21 + 1;
                                    b9 = bArr[i21];
                                    if (b9 < 0) {
                                        i21 = i14;
                                    } else if (b9 < -32) {
                                        if (i14 >= i13) {
                                            return b9;
                                        }
                                        if (b9 >= -62) {
                                            i21 += 2;
                                            if (bArr[i14] > -65) {
                                            }
                                        }
                                    } else if (b9 < -16) {
                                        if (i14 >= i13 - 1) {
                                            return AbstractC1932oa.m4400a(i14, i13, bArr);
                                        }
                                        int i24 = i21 + 2;
                                        b11 = bArr[i14];
                                        if (b11 > -65) {
                                        }
                                    } else {
                                        if (i14 >= i13 - 2) {
                                            return AbstractC1932oa.m4400a(i14, i13, bArr);
                                        }
                                        i15 = i21 + 2;
                                        b12 = bArr[i14];
                                        if (b12 <= -65) {
                                            if ((((b12 + 112) + (b9 << 28)) >> 30) == 0) {
                                                i16 = i21 + 3;
                                                if (bArr[i15] <= -65) {
                                                    i21 += 4;
                                                    if (bArr[i16] > -65) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return 0;
                        }
                    }
                } else if (b15 < -16) {
                    byte b16 = (byte) (~(i11 >> 8));
                    if (b16 == 0) {
                        i18 = i21 + 1;
                        b14 = bArr[i21];
                        if (i18 >= i13) {
                            return AbstractC1932oa.m4403d(b15, b14);
                        }
                    } else {
                        b14 = b16;
                        i18 = i21;
                    }
                    if (b14 <= -65 && ((b15 != -32 || b14 >= -96) && (b15 != -19 || b14 < -96))) {
                        i21 = i18 + 1;
                        if (bArr[i18] <= -65) {
                            while (i21 < i13) {
                                i21++;
                            }
                            if (i21 < i13) {
                                while (i21 < i13) {
                                    i14 = i21 + 1;
                                    b9 = bArr[i21];
                                    if (b9 < 0) {
                                        i21 = i14;
                                    } else if (b9 < -32) {
                                        if (i14 >= i13) {
                                            return b9;
                                        }
                                        if (b9 >= -62) {
                                            i21 += 2;
                                            if (bArr[i14] > -65) {
                                            }
                                        }
                                    } else if (b9 < -16) {
                                        if (i14 >= i13 - 1) {
                                            return AbstractC1932oa.m4400a(i14, i13, bArr);
                                        }
                                        int i25 = i21 + 2;
                                        b11 = bArr[i14];
                                        if (b11 > -65) {
                                        }
                                    } else {
                                        if (i14 >= i13 - 2) {
                                            return AbstractC1932oa.m4400a(i14, i13, bArr);
                                        }
                                        i15 = i21 + 2;
                                        b12 = bArr[i14];
                                        if (b12 <= -65) {
                                            if ((((b12 + 112) + (b9 << 28)) >> 30) == 0) {
                                                i16 = i21 + 3;
                                                if (bArr[i15] <= -65) {
                                                    i21 += 4;
                                                    if (bArr[i16] > -65) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return 0;
                        }
                    }
                } else {
                    byte b17 = (byte) (~(i11 >> 8));
                    if (b17 == 0) {
                        i17 = i21 + 1;
                        b17 = bArr[i21];
                        if (i17 >= i13) {
                            return AbstractC1932oa.m4403d(b15, b17);
                        }
                        b13 = 0;
                    } else {
                        b13 = (byte) (i11 >> 16);
                        i17 = i21;
                    }
                    if (b13 == 0) {
                        int i26 = i17 + 1;
                        byte b18 = bArr[i17];
                        if (i26 >= i13) {
                            return AbstractC1932oa.m4404e(b15, b17, b18);
                        }
                        b13 = b18;
                        i17 = i26;
                    }
                    if (b17 <= -65) {
                        if ((((b17 + 112) + (b15 << 28)) >> 30) == 0 && b13 <= -65) {
                            i21 = i17 + 1;
                            if (bArr[i17] <= -65) {
                                while (i21 < i13) {
                                    i21++;
                                }
                                if (i21 < i13) {
                                    while (i21 < i13) {
                                        i14 = i21 + 1;
                                        b9 = bArr[i21];
                                        if (b9 < 0) {
                                            i21 = i14;
                                        } else if (b9 < -32) {
                                            if (i14 >= i13) {
                                                return b9;
                                            }
                                            if (b9 >= -62) {
                                                i21 += 2;
                                                if (bArr[i14] > -65) {
                                                }
                                            }
                                        } else if (b9 < -16) {
                                            if (i14 >= i13 - 1) {
                                                return AbstractC1932oa.m4400a(i14, i13, bArr);
                                            }
                                            int i27 = i21 + 2;
                                            b11 = bArr[i14];
                                            if (b11 > -65) {
                                            }
                                        } else {
                                            if (i14 >= i13 - 2) {
                                                return AbstractC1932oa.m4400a(i14, i13, bArr);
                                            }
                                            i15 = i21 + 2;
                                            b12 = bArr[i14];
                                            if (b12 <= -65) {
                                                if ((((b12 + 112) + (b9 << 28)) >> 30) == 0) {
                                                    i16 = i21 + 3;
                                                    if (bArr[i15] <= -65) {
                                                        i21 += 4;
                                                        if (bArr[i16] > -65) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                return 0;
                            }
                        }
                    }
                }
                return -1;
            default:
                if ((i21 | i13 | (bArr.length - i13)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i21), Integer.valueOf(i13)));
                }
                long j15 = i21;
                long j16 = i13;
                if (i11 != 0) {
                    if (j15 >= j16) {
                        return i11;
                    }
                    byte b19 = (byte) i11;
                    if (b19 >= -32) {
                        if (b19 >= -16) {
                            byte bM4291g3 = (byte) (~(i11 >> 8));
                            if (bM4291g3 == 0) {
                                long j17 = j15 + 1;
                                bM4291g3 = AbstractC1896la.m4291g(j15, bArr);
                                if (j17 >= j16) {
                                    return AbstractC1932oa.m4403d(b19, bM4291g3);
                                }
                                j15 = j17;
                                bM4291g2 = 0;
                            } else {
                                bM4291g2 = (byte) (i11 >> 16);
                            }
                            if (bM4291g2 == 0) {
                                long j18 = j15 + 1;
                                bM4291g2 = AbstractC1896la.m4291g(j15, bArr);
                                if (j18 >= j16) {
                                    return AbstractC1932oa.m4404e(b19, bM4291g3, bM4291g2);
                                }
                                j15 = j18;
                            }
                            if (bM4291g3 <= -65) {
                                if ((((bM4291g3 + 112) + (b19 << 28)) >> 30) == 0 && bM4291g2 <= -65) {
                                    j14 = j15 + 1;
                                }
                            }
                        } else {
                            byte bM4291g4 = (byte) (~(i11 >> 8));
                            if (bM4291g4 == 0) {
                                long j19 = j15 + 1;
                                bM4291g4 = AbstractC1896la.m4291g(j15, bArr);
                                if (j19 >= j16) {
                                    return AbstractC1932oa.m4403d(b19, bM4291g4);
                                }
                                j15 = j19;
                            }
                            if (bM4291g4 <= -65 && ((b19 != -32 || bM4291g4 >= -96) && (b19 != -19 || bM4291g4 < -96))) {
                                j14 = j15 + 1;
                            }
                        }
                    } else if (b19 >= -62) {
                        j14 = j15 + 1;
                    }
                    break;
                } else {
                    int i28 = (int) (j16 - j15);
                    if (i28 < 16) {
                        j11 = 1;
                        i19 = 0;
                    } else {
                        int i29 = 8 - (((int) j15) & 7);
                        j11 = 1;
                        i19 = 0;
                        long j21 = j15;
                        while (true) {
                            if (i19 < i29) {
                                long j22 = j21 + 1;
                                if (AbstractC1896la.m4291g(j21, bArr) >= 0) {
                                    i19++;
                                    j21 = j22;
                                }
                            } else {
                                while (true) {
                                    int i31 = i19 + 8;
                                    if (i31 <= i28) {
                                        if ((AbstractC1896la.f7806c.m4234j(AbstractC1896la.f7809f + j21, bArr) & (-9187201950435737472L)) == 0) {
                                            j21 += 8;
                                            i19 = i31;
                                        }
                                    }
                                }
                                while (true) {
                                    if (i19 < i28) {
                                        long j23 = j21 + 1;
                                        if (AbstractC1896la.m4291g(j21, bArr) >= 0) {
                                            i19++;
                                            j21 = j23;
                                        }
                                    } else {
                                        i19 = i28;
                                    }
                                }
                            }
                        }
                    }
                    int i32 = i28 - i19;
                    long j24 = j15 + ((long) i19);
                    while (true) {
                        byte b20 = 0;
                        while (true) {
                            if (i32 > 0) {
                                j12 = j24 + j11;
                                bM4291g = AbstractC1896la.m4291g(j24, bArr);
                                if (bM4291g >= 0) {
                                    i32--;
                                    b20 = bM4291g;
                                    j24 = j12;
                                }
                            } else {
                                long j25 = j24;
                                bM4291g = b20;
                                j12 = j25;
                            }
                        }
                        if (i32 == 0) {
                            return 0;
                        }
                        int i33 = i32 - 1;
                        if (bM4291g < -32) {
                            if (i33 == 0) {
                                return bM4291g;
                            }
                            i32 -= 2;
                            if (bM4291g >= -62) {
                                long j26 = j12 + j11;
                                if (AbstractC1896la.m4291g(j12, bArr) <= -65) {
                                    j24 = j26;
                                }
                            }
                        } else if (bM4291g < -16) {
                            if (i33 < 2) {
                                return m4312f(j12, bArr, bM4291g, i33);
                            }
                            i32 -= 3;
                            long j27 = j12 + j11;
                            byte bM4291g5 = AbstractC1896la.m4291g(j12, bArr);
                            if (bM4291g5 <= -65 && ((bM4291g != -32 || bM4291g5 >= -96) && (bM4291g != -19 || bM4291g5 < -96))) {
                                j13 = j12 + 2;
                                if (AbstractC1896la.m4291g(j27, bArr) > -65) {
                                }
                                j24 = j13;
                            }
                        } else {
                            if (i33 < 3) {
                                return m4312f(j12, bArr, bM4291g, i33);
                            }
                            i32 -= 4;
                            long j28 = j12 + j11;
                            byte bM4291g6 = AbstractC1896la.m4291g(j12, bArr);
                            if (bM4291g6 <= -65) {
                                if ((((bM4291g6 + 112) + (bM4291g << 28)) >> 30) == 0) {
                                    long j29 = 2 + j12;
                                    if (AbstractC1896la.m4291g(j28, bArr) <= -65) {
                                        j13 = j12 + 3;
                                        if (AbstractC1896la.m4291g(j29, bArr) > -65) {
                                        }
                                        j24 = j13;
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
        }
    }
}
