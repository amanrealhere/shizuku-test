package com.sec.spac.shaded.google.protobuf;

import java.util.Arrays;
import p115e8.C4206c;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.a2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3429a2 {

    /* JADX INFO: renamed from: f */
    public static final C3429a2 f19158f = new C3429a2(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f19159a;

    /* JADX INFO: renamed from: b */
    public int[] f19160b;

    /* JADX INFO: renamed from: c */
    public Object[] f19161c;

    /* JADX INFO: renamed from: d */
    public int f19162d = -1;

    /* JADX INFO: renamed from: e */
    public boolean f19163e;

    public C3429a2(int i11, int[] iArr, Object[] objArr, boolean z9) {
        this.f19159a = i11;
        this.f19160b = iArr;
        this.f19161c = objArr;
        this.f19163e = z9;
    }

    /* JADX INFO: renamed from: c */
    public static C3429a2 m10435c() {
        return new C3429a2(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: a */
    public final void m10436a(int i11) {
        int[] iArr = this.f19160b;
        if (i11 > iArr.length) {
            int i12 = this.f19159a;
            int i13 = (i12 / 2) + i12;
            if (i13 >= i11) {
                i11 = i13;
            }
            if (i11 < 8) {
                i11 = 8;
            }
            this.f19160b = Arrays.copyOf(iArr, i11);
            this.f19161c = Arrays.copyOf(this.f19161c, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m10437b() {
        int iM10720e;
        int iM10722g;
        int iM10720e2;
        int i11 = this.f19162d;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f19159a; i13++) {
            int i14 = this.f19160b[i13];
            int i15 = i14 >>> 3;
            int i16 = i14 & 7;
            if (i16 != 0) {
                if (i16 == 1) {
                    ((Long) this.f19161c[i13]).getClass();
                    iM10720e2 = AbstractC3490q.m10720e(i15) + 8;
                } else if (i16 == 2) {
                    iM10720e2 = AbstractC3490q.m10717b(i15, (AbstractC3458i) this.f19161c[i13]);
                } else if (i16 == 3) {
                    iM10720e = AbstractC3490q.m10720e(i15) * 2;
                    iM10722g = ((C3429a2) this.f19161c[i13]).m10437b();
                } else {
                    if (i16 != 5) {
                        throw new IllegalStateException(C3499s0.m10733c());
                    }
                    ((Integer) this.f19161c[i13]).getClass();
                    iM10720e2 = AbstractC3490q.m10720e(i15) + 4;
                }
                i12 = iM10720e2 + i12;
            } else {
                long jLongValue = ((Long) this.f19161c[i13]).longValue();
                iM10720e = AbstractC3490q.m10720e(i15);
                iM10722g = AbstractC3490q.m10722g(jLongValue);
            }
            i12 = iM10722g + iM10720e + i12;
        }
        this.f19162d = i12;
        return i12;
    }

    /* JADX INFO: renamed from: d */
    public final void m10438d(int i11, Object obj) {
        if (!this.f19163e) {
            throw new UnsupportedOperationException();
        }
        m10436a(this.f19159a + 1);
        int[] iArr = this.f19160b;
        int i12 = this.f19159a;
        iArr[i12] = i11;
        this.f19161c[i12] = obj;
        this.f19159a = i12 + 1;
    }

    /* JADX INFO: renamed from: e */
    public final void m10439e(C4206c c4206c) {
        AbstractC3490q abstractC3490q = (AbstractC3490q) c4206c.f21320b;
        if (this.f19159a == 0) {
            return;
        }
        for (int i11 = 0; i11 < this.f19159a; i11++) {
            int i12 = this.f19160b[i11];
            Object obj = this.f19161c[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 == 0) {
                abstractC3490q.mo10659A(i13, ((Long) obj).longValue());
            } else if (i14 == 1) {
                abstractC3490q.mo10670p(i13, ((Long) obj).longValue());
            } else if (i14 == 2) {
                abstractC3490q.mo10666l(i13, (AbstractC3458i) obj);
            } else if (i14 == 3) {
                abstractC3490q.mo10678x(i13, 3);
                ((C3429a2) obj).m10439e(c4206c);
                abstractC3490q.mo10678x(i13, 4);
            } else {
                if (i14 != 5) {
                    throw new RuntimeException(C3499s0.m10733c());
                }
                abstractC3490q.mo10668n(i13, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3429a2)) {
            return false;
        }
        C3429a2 c3429a2 = (C3429a2) obj;
        int i11 = this.f19159a;
        if (i11 == c3429a2.f19159a) {
            int[] iArr = this.f19160b;
            int[] iArr2 = c3429a2.f19160b;
            for (int i12 = 0; i12 < i11; i12++) {
                if (iArr[i12] == iArr2[i12]) {
                }
            }
            Object[] objArr = this.f19161c;
            Object[] objArr2 = c3429a2.f19161c;
            int i13 = this.f19159a;
            for (int i14 = 0; i14 < i13; i14++) {
                if (objArr[i14].equals(objArr2[i14])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.f19159a;
        int i12 = (527 + i11) * 31;
        int[] iArr = this.f19160b;
        int iHashCode = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i11; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = (i12 + i13) * 31;
        Object[] objArr = this.f19161c;
        int i16 = this.f19159a;
        for (int i17 = 0; i17 < i16; i17++) {
            iHashCode = (iHashCode * 31) + objArr[i17].hashCode();
        }
        return i15 + iHashCode;
    }
}
