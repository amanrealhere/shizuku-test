package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0373k1 {

    /* JADX INFO: renamed from: f */
    public static final C0373k1 f1680f = new C0373k1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f1681a;

    /* JADX INFO: renamed from: b */
    public int[] f1682b;

    /* JADX INFO: renamed from: c */
    public Object[] f1683c;

    /* JADX INFO: renamed from: d */
    public int f1684d = -1;

    /* JADX INFO: renamed from: e */
    public boolean f1685e;

    public C0373k1(int i11, int[] iArr, Object[] objArr, boolean z9) {
        this.f1681a = i11;
        this.f1682b = iArr;
        this.f1683c = objArr;
        this.f1685e = z9;
    }

    /* JADX INFO: renamed from: a */
    public final void m1108a(int i11) {
        int[] iArr = this.f1682b;
        if (i11 > iArr.length) {
            int i12 = this.f1681a;
            int i13 = (i12 / 2) + i12;
            if (i13 >= i11) {
                i11 = i13;
            }
            if (i11 < 8) {
                i11 = 8;
            }
            this.f1682b = Arrays.copyOf(iArr, i11);
            this.f1683c = Arrays.copyOf(this.f1683c, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m1109b() {
        int iM1118j;
        int iM1120l;
        int iM1118j2;
        int i11 = this.f1684d;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f1681a; i13++) {
            int i14 = this.f1682b[i13];
            int i15 = i14 >>> 3;
            int i16 = i14 & 7;
            if (i16 != 0) {
                if (i16 == 1) {
                    ((Long) this.f1683c[i13]).getClass();
                    iM1118j2 = C0377m.m1118j(i15) + 8;
                } else if (i16 == 2) {
                    iM1118j2 = C0377m.m1116h(i15, (C0356f) this.f1683c[i13]);
                } else if (i16 == 3) {
                    iM1118j = C0377m.m1118j(i15) * 2;
                    iM1120l = ((C0373k1) this.f1683c[i13]).m1109b();
                } else {
                    if (i16 != 5) {
                        throw new IllegalStateException(C0354e0.m919b());
                    }
                    ((Integer) this.f1683c[i13]).getClass();
                    iM1118j2 = C0377m.m1118j(i15) + 4;
                }
                i12 = iM1118j2 + i12;
            } else {
                long jLongValue = ((Long) this.f1683c[i13]).longValue();
                iM1118j = C0377m.m1118j(i15);
                iM1120l = C0377m.m1120l(jLongValue);
            }
            i12 = iM1120l + iM1118j + i12;
        }
        this.f1684d = i12;
        return i12;
    }

    /* JADX INFO: renamed from: c */
    public final void m1110c(int i11, Object obj) {
        if (!this.f1685e) {
            throw new UnsupportedOperationException();
        }
        m1108a(this.f1681a + 1);
        int[] iArr = this.f1682b;
        int i12 = this.f1681a;
        iArr[i12] = i11;
        this.f1683c[i12] = obj;
        this.f1681a = i12 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m1111d(C0375l0 c0375l0) throws IOException {
        if (this.f1681a == 0) {
            return;
        }
        c0375l0.getClass();
        C0377m c0377m = (C0377m) c0375l0.f1688a;
        for (int i11 = 0; i11 < this.f1681a; i11++) {
            int i12 = this.f1682b[i11];
            Object obj = this.f1683c[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 == 0) {
                c0377m.m1126F(i13, ((Long) obj).longValue());
            } else if (i14 == 1) {
                c0377m.m1143v(i13, ((Long) obj).longValue());
            } else if (i14 == 2) {
                c0375l0.m1112a(i13, (C0356f) obj);
            } else if (i14 == 3) {
                c0377m.m1123C(i13, 3);
                ((C0373k1) obj).m1111d(c0375l0);
                c0377m.m1123C(i13, 4);
            } else {
                if (i14 != 5) {
                    throw new RuntimeException(C0354e0.m919b());
                }
                c0377m.m1141t(i13, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0373k1)) {
            return false;
        }
        C0373k1 c0373k1 = (C0373k1) obj;
        int i11 = this.f1681a;
        if (i11 == c0373k1.f1681a) {
            int[] iArr = this.f1682b;
            int[] iArr2 = c0373k1.f1682b;
            for (int i12 = 0; i12 < i11; i12++) {
                if (iArr[i12] == iArr2[i12]) {
                }
            }
            Object[] objArr = this.f1683c;
            Object[] objArr2 = c0373k1.f1683c;
            int i13 = this.f1681a;
            for (int i14 = 0; i14 < i13; i14++) {
                if (objArr[i14].equals(objArr2[i14])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.f1681a;
        int i12 = (527 + i11) * 31;
        int[] iArr = this.f1682b;
        int iHashCode = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i11; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = (i12 + i13) * 31;
        Object[] objArr = this.f1683c;
        int i16 = this.f1681a;
        for (int i17 = 0; i17 < i16; i17++) {
            iHashCode = (iHashCode * 31) + objArr[i17].hashCode();
        }
        return i15 + iHashCode;
    }
}
