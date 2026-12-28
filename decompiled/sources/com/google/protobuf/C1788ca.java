package com.google.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.protobuf.ca */
/* JADX INFO: loaded from: classes.dex */
public final class C1788ca {

    /* JADX INFO: renamed from: f */
    public static final C1788ca f7482f = new C1788ca(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f7483a;

    /* JADX INFO: renamed from: b */
    public int[] f7484b;

    /* JADX INFO: renamed from: c */
    public Object[] f7485c;

    /* JADX INFO: renamed from: d */
    public int f7486d = -1;

    /* JADX INFO: renamed from: e */
    public boolean f7487e;

    public C1788ca(int i11, int[] iArr, Object[] objArr, boolean z9) {
        this.f7483a = i11;
        this.f7484b = iArr;
        this.f7485c = objArr;
        this.f7487e = z9;
    }

    /* JADX INFO: renamed from: c */
    public static C1788ca m3973c() {
        return new C1788ca(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: a */
    public final void m3974a(int i11) {
        int[] iArr = this.f7484b;
        if (i11 > iArr.length) {
            int i12 = this.f7483a;
            int i13 = (i12 / 2) + i12;
            if (i13 >= i11) {
                i11 = i13;
            }
            if (i11 < 8) {
                i11 = 8;
            }
            this.f7484b = Arrays.copyOf(iArr, i11);
            this.f7485c = Arrays.copyOf(this.f7485c, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m3975b() {
        int iM4644l;
        int iM4646n;
        int iM4644l2;
        int i11 = this.f7486d;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f7483a; i13++) {
            int i14 = this.f7484b[i13];
            int i15 = i14 >>> 3;
            int i16 = i14 & 7;
            if (i16 != 0) {
                if (i16 == 1) {
                    ((Long) this.f7485c[i13]).getClass();
                    iM4644l2 = AbstractC1993u.m4644l(i15) + 8;
                } else if (i16 == 2) {
                    iM4644l2 = AbstractC1993u.m4636d(i15, (ByteString) this.f7485c[i13]);
                } else if (i16 == 3) {
                    iM4644l = AbstractC1993u.m4644l(i15) * 2;
                    iM4646n = ((C1788ca) this.f7485c[i13]).m3975b();
                } else {
                    if (i16 != 5) {
                        throw new IllegalStateException(C1760a7.m3914d());
                    }
                    ((Integer) this.f7485c[i13]).getClass();
                    iM4644l2 = AbstractC1993u.m4644l(i15) + 4;
                }
                i12 = iM4644l2 + i12;
            } else {
                long jLongValue = ((Long) this.f7485c[i13]).longValue();
                iM4644l = AbstractC1993u.m4644l(i15);
                iM4646n = AbstractC1993u.m4646n(jLongValue);
            }
            i12 = iM4646n + iM4644l + i12;
        }
        this.f7486d = i12;
        return i12;
    }

    /* JADX INFO: renamed from: d */
    public final void m3976d(int i11, Object obj) {
        if (!this.f7487e) {
            throw new UnsupportedOperationException();
        }
        m3974a(this.f7483a + 1);
        int[] iArr = this.f7484b;
        int i12 = this.f7483a;
        iArr[i12] = i11;
        this.f7485c[i12] = obj;
        this.f7483a = i12 + 1;
    }

    /* JADX INFO: renamed from: e */
    public final void m3977e(C2001u7 c2001u7) {
        if (this.f7483a == 0) {
            return;
        }
        c2001u7.getClass();
        for (int i11 = 0; i11 < this.f7483a; i11++) {
            int i12 = this.f7484b[i11];
            Object obj = this.f7485c[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 == 0) {
                c2001u7.m4676r(i13, ((Long) obj).longValue());
            } else if (i14 == 1) {
                c2001u7.m4673o(i13, ((Long) obj).longValue());
            } else if (i14 == 2) {
                c2001u7.m4671m(i13, (ByteString) obj);
            } else if (i14 == 3) {
                AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
                abstractC1993u.mo4578I(i13, 3);
                ((C1788ca) obj).m3977e(c2001u7);
                abstractC1993u.mo4578I(i13, 4);
            } else {
                if (i14 != 5) {
                    throw new RuntimeException(C1760a7.m3914d());
                }
                c2001u7.m4672n(i13, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1788ca)) {
            return false;
        }
        C1788ca c1788ca = (C1788ca) obj;
        int i11 = this.f7483a;
        if (i11 == c1788ca.f7483a) {
            int[] iArr = this.f7484b;
            int[] iArr2 = c1788ca.f7484b;
            for (int i12 = 0; i12 < i11; i12++) {
                if (iArr[i12] == iArr2[i12]) {
                }
            }
            Object[] objArr = this.f7485c;
            Object[] objArr2 = c1788ca.f7485c;
            int i13 = this.f7483a;
            for (int i14 = 0; i14 < i13; i14++) {
                if (objArr[i14].equals(objArr2[i14])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.f7483a;
        int i12 = (527 + i11) * 31;
        int[] iArr = this.f7484b;
        int iHashCode = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i11; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = (i12 + i13) * 31;
        Object[] objArr = this.f7485c;
        int i16 = this.f7483a;
        for (int i17 = 0; i17 < i16; i17++) {
            iHashCode = (iHashCode * 31) + objArr[i17].hashCode();
        }
        return i15 + iHashCode;
    }
}
