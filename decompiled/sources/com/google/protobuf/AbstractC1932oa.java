package com.google.protobuf;

import java.nio.ByteBuffer;
import p474u9.AbstractC10160j5;

/* JADX INFO: renamed from: com.google.protobuf.oa */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1932oa {

    /* JADX INFO: renamed from: a */
    public static final C1908ma f7904a;

    static {
        f7904a = (AbstractC1896la.f7808e && AbstractC1896la.f7807d && !AbstractC1837h.m4065a()) ? new C1908ma(1) : new C1908ma(0);
    }

    /* JADX INFO: renamed from: a */
    public static int m4400a(int i11, int i12, byte[] bArr) {
        byte b9 = bArr[i11 - 1];
        int i13 = i12 - i11;
        if (i13 == 0) {
            if (b9 > -12) {
                return -1;
            }
            return b9;
        }
        if (i13 == 1) {
            return m4403d(b9, bArr[i11]);
        }
        if (i13 == 2) {
            return m4404e(b9, bArr[i11], bArr[i11 + 1]);
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: b */
    public static String m4401b(ByteBuffer byteBuffer, int i11, int i12) throws C1760a7 {
        long j11;
        byte bMo4145e;
        byte bMo4145e2;
        C1908ma c1908ma = f7904a;
        c1908ma.getClass();
        if (byteBuffer.hasArray()) {
            return c1908ma.m4313a(byteBuffer.arrayOffset() + i11, i12, byteBuffer.array());
        }
        if (!byteBuffer.isDirect()) {
            return C1908ma.m4311b(byteBuffer, i11, i12);
        }
        switch (c1908ma.f7822a) {
            case 0:
                return C1908ma.m4311b(byteBuffer, i11, i12);
            default:
                if ((i11 | i12 | ((byteBuffer.limit() - i11) - i12)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i11), Integer.valueOf(i12)));
                }
                long jM4234j = AbstractC1896la.f7806c.m4234j(AbstractC1896la.f7810g, byteBuffer) + ((long) i11);
                long j12 = ((long) i12) + jM4234j;
                char[] cArr = new char[i12];
                int i13 = 0;
                while (true) {
                    j11 = 1;
                    if (jM4234j < j12 && (bMo4145e2 = AbstractC1896la.f7806c.mo4145e(jM4234j)) >= 0) {
                        jM4234j++;
                        cArr[i13] = (char) bMo4145e2;
                        i13++;
                    }
                }
                int i14 = i13;
                while (jM4234j < j12) {
                    long j13 = jM4234j + j11;
                    AbstractC1884ka abstractC1884ka = AbstractC1896la.f7806c;
                    byte bMo4145e3 = abstractC1884ka.mo4145e(jM4234j);
                    if (bMo4145e3 >= 0) {
                        int i15 = i14 + 1;
                        cArr[i14] = (char) bMo4145e3;
                        while (j13 < j12 && (bMo4145e = AbstractC1896la.f7806c.mo4145e(j13)) >= 0) {
                            j13 += j11;
                            cArr[i15] = (char) bMo4145e;
                            i15++;
                        }
                        i14 = i15;
                        jM4234j = j13;
                    } else if (bMo4145e3 < -32) {
                        if (j13 >= j12) {
                            throw C1760a7.m3913c();
                        }
                        jM4234j += 2;
                        AbstractC10160j5.m19410b(bMo4145e3, abstractC1884ka.mo4145e(j13), cArr, i14);
                        i14++;
                    } else if (bMo4145e3 < -16) {
                        if (j13 >= j12 - j11) {
                            throw C1760a7.m3913c();
                        }
                        long j14 = 2 + jM4234j;
                        jM4234j += 3;
                        AbstractC10160j5.m19411c(bMo4145e3, abstractC1884ka.mo4145e(j13), abstractC1884ka.mo4145e(j14), cArr, i14);
                        i14++;
                    } else {
                        if (j13 >= j12 - 2) {
                            throw C1760a7.m3913c();
                        }
                        byte bMo4145e4 = abstractC1884ka.mo4145e(j13);
                        long j15 = jM4234j + 3;
                        byte bMo4145e5 = abstractC1884ka.mo4145e(2 + jM4234j);
                        jM4234j += 4;
                        AbstractC10160j5.m19409a(bMo4145e3, bMo4145e4, bMo4145e5, abstractC1884ka.mo4145e(j15), cArr, i14);
                        i14 += 2;
                    }
                    j11 = 1;
                }
                return new String(cArr, 0, i14);
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m4402c(String str) {
        int length = str.length();
        int i11 = 0;
        int i12 = 0;
        while (i12 < length && str.charAt(i12) < 128) {
            i12++;
        }
        int i13 = length;
        while (i12 < length) {
            char cCharAt = str.charAt(i12);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                while (i12 < length2) {
                    char cCharAt2 = str.charAt(i12);
                    if (cCharAt2 < 2048) {
                        i11 += (127 - cCharAt2) >>> 31;
                    } else {
                        i11 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i12) < 65536) {
                                throw new C1920na(i12, length2);
                            }
                            i12++;
                        }
                    }
                    i12++;
                }
                i13 += i11;
                break;
            }
            i13 += (127 - cCharAt) >>> 31;
            i12++;
        }
        if (i13 >= length) {
            return i13;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i13) + 4294967296L));
    }

    /* JADX INFO: renamed from: d */
    public static int m4403d(int i11, int i12) {
        if (i11 > -12 || i12 > -65) {
            return -1;
        }
        return i11 ^ (i12 << 8);
    }

    /* JADX INFO: renamed from: e */
    public static int m4404e(int i11, int i12, int i13) {
        if (i11 > -12 || i12 > -65 || i13 > -65) {
            return -1;
        }
        return (i11 ^ (i12 << 8)) ^ (i13 << 16);
    }
}
