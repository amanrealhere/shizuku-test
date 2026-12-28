package p004a3;

import java.util.Arrays;

/* JADX INFO: renamed from: a3.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0081i extends C0075c {

    /* JADX INFO: renamed from: f */
    public C0083k[] f204f;

    /* JADX INFO: renamed from: g */
    public C0083k[] f205g;

    /* JADX INFO: renamed from: h */
    public int f206h;

    /* JADX INFO: renamed from: i */
    public C0080h f207i;

    @Override // p004a3.C0075c
    /* JADX INFO: renamed from: d */
    public final C0083k mo186d(boolean[] zArr) {
        int i11 = -1;
        for (int i12 = 0; i12 < this.f206h; i12++) {
            C0083k[] c0083kArr = this.f204f;
            C0083k c0083k = c0083kArr[i12];
            if (!zArr[c0083k.f214b]) {
                C0080h c0080h = this.f207i;
                c0080h.f202b = c0083k;
                int i13 = 8;
                if (i11 != -1) {
                    C0083k c0083k2 = c0083kArr[i11];
                    while (i13 >= 0) {
                        float f11 = c0083k2.f208H[i13];
                        float f12 = ((C0083k) c0080h.f202b).f208H[i13];
                        if (f12 != f11) {
                            if (f12 >= f11) {
                                break;
                            }
                            i11 = i12;
                            break;
                            break;
                        }
                        i13--;
                    }
                } else {
                    while (i13 >= 0) {
                        float f13 = ((C0083k) c0080h.f202b).f208H[i13];
                        if (f13 > 0.0f) {
                            break;
                        }
                        if (f13 < 0.0f) {
                            i11 = i12;
                            break;
                        }
                        i13--;
                    }
                }
            }
        }
        if (i11 == -1) {
            return null;
        }
        return this.f204f[i11];
    }

    @Override // p004a3.C0075c
    /* JADX INFO: renamed from: e */
    public final boolean mo187e() {
        return this.f206h == 0;
    }

    @Override // p004a3.C0075c
    /* JADX INFO: renamed from: i */
    public final void mo191i(C0077e c0077e, C0075c c0075c, boolean z9) {
        C0083k c0083k = c0075c.f171a;
        if (c0083k == null) {
            return;
        }
        float[] fArr = c0083k.f208H;
        C0074b c0074b = c0075c.f174d;
        int iM178d = c0074b.m178d();
        for (int i11 = 0; i11 < iM178d; i11++) {
            C0083k c0083kM179e = c0074b.m179e(i11);
            float fM180f = c0074b.m180f(i11);
            C0080h c0080h = this.f207i;
            c0080h.f202b = c0083kM179e;
            if (c0083kM179e.f213a) {
                boolean z11 = true;
                for (int i12 = 0; i12 < 9; i12++) {
                    float[] fArr2 = ((C0083k) c0080h.f202b).f208H;
                    float f11 = (fArr[i12] * fM180f) + fArr2[i12];
                    fArr2[i12] = f11;
                    if (Math.abs(f11) < 1.0E-4f) {
                        ((C0083k) c0080h.f202b).f208H[i12] = 0.0f;
                    } else {
                        z11 = false;
                    }
                }
                if (z11) {
                    ((C0081i) c0080h.f203c).m291k((C0083k) c0080h.f202b);
                }
            } else {
                for (int i13 = 0; i13 < 9; i13++) {
                    float f12 = fArr[i13];
                    if (f12 != 0.0f) {
                        float f13 = f12 * fM180f;
                        if (Math.abs(f13) < 1.0E-4f) {
                            f13 = 0.0f;
                        }
                        ((C0083k) c0080h.f202b).f208H[i13] = f13;
                    } else {
                        ((C0083k) c0080h.f202b).f208H[i13] = 0.0f;
                    }
                }
                m290j(c0083kM179e);
            }
            this.f172b = (c0075c.f172b * fM180f) + this.f172b;
        }
        m291k(c0083k);
    }

    /* JADX INFO: renamed from: j */
    public final void m290j(C0083k c0083k) {
        int i11;
        int i12 = this.f206h + 1;
        C0083k[] c0083kArr = this.f204f;
        if (i12 > c0083kArr.length) {
            C0083k[] c0083kArr2 = (C0083k[]) Arrays.copyOf(c0083kArr, c0083kArr.length * 2);
            this.f204f = c0083kArr2;
            this.f205g = (C0083k[]) Arrays.copyOf(c0083kArr2, c0083kArr2.length * 2);
        }
        C0083k[] c0083kArr3 = this.f204f;
        int i13 = this.f206h;
        c0083kArr3[i13] = c0083k;
        int i14 = i13 + 1;
        this.f206h = i14;
        if (i14 > 1 && c0083kArr3[i13].f214b > c0083k.f214b) {
            int i15 = 0;
            while (true) {
                i11 = this.f206h;
                if (i15 >= i11) {
                    break;
                }
                this.f205g[i15] = this.f204f[i15];
                i15++;
            }
            Arrays.sort(this.f205g, 0, i11, new C0079g(0));
            for (int i16 = 0; i16 < this.f206h; i16++) {
                this.f204f[i16] = this.f205g[i16];
            }
        }
        c0083k.f213a = true;
        c0083k.m292a(this);
    }

    /* JADX INFO: renamed from: k */
    public final void m291k(C0083k c0083k) {
        int i11 = 0;
        while (i11 < this.f206h) {
            if (this.f204f[i11] == c0083k) {
                while (true) {
                    int i12 = this.f206h;
                    if (i11 >= i12 - 1) {
                        this.f206h = i12 - 1;
                        c0083k.f213a = false;
                        return;
                    } else {
                        C0083k[] c0083kArr = this.f204f;
                        int i13 = i11 + 1;
                        c0083kArr[i11] = c0083kArr[i13];
                        i11 = i13;
                    }
                }
            } else {
                i11++;
            }
        }
    }

    @Override // p004a3.C0075c
    public final String toString() {
        C0080h c0080h = this.f207i;
        String str = " goal -> (" + this.f172b + ") : ";
        for (int i11 = 0; i11 < this.f206h; i11++) {
            c0080h.f202b = this.f204f[i11];
            str = str + c0080h + " ";
        }
        return str;
    }
}
