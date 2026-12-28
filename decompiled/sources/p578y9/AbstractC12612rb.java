package p578y9;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: y9.rb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12612rb {
    /* JADX INFO: renamed from: a */
    public static int m22138a(Object obj, Object obj2, int i11, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iM22156a = AbstractC12630sb.m22156a(obj);
        int i12 = iM22156a & i11;
        int iM22139b = m22139b(i12, obj3);
        if (iM22139b != 0) {
            int i13 = ~i11;
            int i14 = iM22156a & i13;
            int i15 = -1;
            while (true) {
                int i16 = iM22139b - 1;
                int i17 = iArr[i16];
                int i18 = i17 & i11;
                if ((i17 & i13) != i14 || !AbstractC12558ob.m22080a(obj, objArr[i16]) || (objArr2 != null && !AbstractC12558ob.m22080a(obj2, objArr2[i16]))) {
                    if (i18 == 0) {
                        break;
                    }
                    i15 = i16;
                    iM22139b = i18;
                } else {
                    if (i15 == -1) {
                        m22141d(i12, i18, obj3);
                        return i16;
                    }
                    iArr[i15] = (iArr[i15] & i13) | (i18 & i11);
                    return i16;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static int m22139b(int i11, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i11] & 255;
        }
        return obj instanceof short[] ? (char) ((short[]) obj)[i11] : ((int[]) obj)[i11];
    }

    /* JADX INFO: renamed from: c */
    public static Object m22140c(int i11) {
        if (i11 < 2 || i11 > 1073741824 || Integer.highestOneBit(i11) != i11) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "must be power of 2 between 2^1 and 2^30: "));
        }
        if (i11 <= 256) {
            return new byte[i11];
        }
        return i11 <= 65536 ? new short[i11] : new int[i11];
    }

    /* JADX INFO: renamed from: d */
    public static void m22141d(int i11, int i12, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i11] = (byte) i12;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i11] = (short) i12;
        } else {
            ((int[]) obj)[i11] = i12;
        }
    }
}
