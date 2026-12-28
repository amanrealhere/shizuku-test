package com.sec.spac.shaded.google.protobuf;

import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.j2 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3465j2 {

    /* JADX INFO: renamed from: a */
    public static final C3453g2 f19225a;

    static {
        C3453g2 c3457h2;
        if (AbstractC3434c.m10446a()) {
            c3457h2 = new C3453g2(0);
        } else {
            c3457h2 = C3457h2.f19209c != null ? new C3457h2(1) : new C3453g2(1);
        }
        f19225a = c3457h2;
    }

    /* JADX INFO: renamed from: a */
    public static int m10623a(int i11, String str) throws C3461i2 {
        int length = str.length();
        int i12 = 0;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 2048) {
                i12 += (127 - cCharAt) >>> 31;
            } else {
                i12 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(str, i11) < 65536) {
                        throw new C3461i2(AbstractC6317a.m14163g(i11, length, "Unpaired surrogate at index ", " of "));
                    }
                    i11++;
                }
            }
            i11++;
        }
        return i12;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m10624b(int i11, int i12, byte[] bArr) {
        while (i11 < i12 && bArr[i11] >= 0) {
            i11++;
        }
        if (i11 >= i12) {
            return true;
        }
        while (i11 < i12) {
            int i13 = i11 + 1;
            byte b9 = bArr[i11];
            if (b9 >= 0) {
                i11 = i13;
            } else if (b9 < -32) {
                if (i13 >= i12 || b9 < -62) {
                    return false;
                }
                i11 += 2;
                if (bArr[i13] > -65) {
                    return false;
                }
            } else if (b9 < -16) {
                if (i13 >= i12 - 1) {
                    return false;
                }
                int i14 = i11 + 2;
                byte b11 = bArr[i13];
                if (b11 > -65) {
                    return false;
                }
                if (b9 == -32 && b11 < -96) {
                    return false;
                }
                if (b9 == -19 && b11 >= -96) {
                    return false;
                }
                i11 += 3;
                if (bArr[i14] > -65) {
                    return false;
                }
            } else {
                if (i13 >= i12 - 2) {
                    return false;
                }
                int i15 = i11 + 2;
                byte b12 = bArr[i13];
                if (b12 > -65) {
                    return false;
                }
                if ((((b12 + 112) + (b9 << 28)) >> 30) != 0) {
                    return false;
                }
                int i16 = i11 + 3;
                if (bArr[i15] > -65) {
                    return false;
                }
                i11 += 4;
                if (bArr[i16] > -65) {
                    return false;
                }
            }
        }
        return true;
    }
}
