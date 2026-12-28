package p545x9;

import ac.C0222h;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: x9.p8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11842p8 {
    /* JADX INFO: renamed from: a */
    public static C0222h m21161a(C0222h c0222h) {
        if (!"UTF-8".equals(c0222h.m541n())) {
            return c0222h;
        }
        byte[] bArr = new byte[8];
        int i11 = (c0222h.f676b * 4) / 3;
        C0222h c0222h2 = new C0222h((char) 0, 13);
        c0222h2.f678d = null;
        c0222h2.f677c = new byte[i11];
        c0222h2.f676b = 0;
        int i12 = 0;
        char c11 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int i15 = c0222h.f676b;
            if (i12 >= i15) {
                if (c11 == 11) {
                    for (int i16 = 0; i16 < i14; i16++) {
                        byte[] bArrM21162b = m21162b(bArr[i16]);
                        int length = bArrM21162b.length;
                        c0222h2.m539l(c0222h2.f676b + length);
                        System.arraycopy(bArrM21162b, 0, (byte[]) c0222h2.f677c, c0222h2.f676b, length);
                        c0222h2.f676b += length;
                    }
                }
                return c0222h2;
            }
            if (i12 >= i15) {
                throw new IndexOutOfBoundsException("The index exceeds the valid buffer area");
            }
            byte b9 = ((byte[]) c0222h.f677c)[i12];
            int i17 = b9 & 255;
            if (c11 == 11) {
                if (i13 <= 0 || (b9 & 192) != 128) {
                    byte[] bArrM21162b2 = m21162b(bArr[0]);
                    int length2 = bArrM21162b2.length;
                    c0222h2.m539l(c0222h2.f676b + length2);
                    System.arraycopy(bArrM21162b2, 0, (byte[]) c0222h2.f677c, c0222h2.f676b, length2);
                    c0222h2.f676b += length2;
                    i12 -= i14;
                } else {
                    int i18 = i14 + 1;
                    bArr[i14] = (byte) i17;
                    i13--;
                    if (i13 == 0) {
                        c0222h2.m539l(c0222h2.f676b + i18);
                        System.arraycopy(bArr, 0, (byte[]) c0222h2.f677c, c0222h2.f676b, i18);
                        c0222h2.f676b += i18;
                    } else {
                        i14 = i18;
                    }
                }
                c11 = 0;
                i14 = 0;
            } else if (i17 < 127) {
                byte b11 = (byte) i17;
                c0222h2.m539l(c0222h2.f676b + 1);
                byte[] bArr2 = (byte[]) c0222h2.f677c;
                int i19 = c0222h2.f676b;
                c0222h2.f676b = i19 + 1;
                bArr2[i19] = b11;
            } else if (i17 >= 192) {
                i13 = -1;
                for (int i21 = i17; i13 < 8 && (i21 & 128) == 128; i21 <<= 1) {
                    i13++;
                }
                bArr[i14] = (byte) i17;
                i14++;
                c11 = 11;
            } else {
                byte[] bArrM21162b3 = m21162b((byte) i17);
                int length3 = bArrM21162b3.length;
                c0222h2.m539l(c0222h2.f676b + length3);
                System.arraycopy(bArrM21162b3, 0, (byte[]) c0222h2.f677c, c0222h2.f676b, length3);
                c0222h2.f676b += length3;
            }
            i12++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m21162b(byte b9) {
        int i11 = b9 & 255;
        if (i11 >= 128) {
            try {
                return (i11 == 129 || i11 == 141 || i11 == 143 || i11 == 144 || i11 == 157) ? new byte[]{32} : new String(new byte[]{b9}, "cp1252").getBytes("UTF-8");
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return new byte[]{b9};
    }
}
