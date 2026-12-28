package p004a3;

import java.util.ArrayList;
import java.util.Arrays;
import p043c3.C1519e;

/* JADX INFO: renamed from: a3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0077e {

    /* JADX INFO: renamed from: p */
    public static boolean f181p = false;

    /* JADX INFO: renamed from: q */
    public static int f182q = 1000;

    /* JADX INFO: renamed from: c */
    public final C0081i f185c;

    /* JADX INFO: renamed from: f */
    public C0075c[] f188f;

    /* JADX INFO: renamed from: l */
    public final C0076d f194l;

    /* JADX INFO: renamed from: o */
    public C0075c f197o;

    /* JADX INFO: renamed from: a */
    public boolean f183a = false;

    /* JADX INFO: renamed from: b */
    public int f184b = 0;

    /* JADX INFO: renamed from: d */
    public int f186d = 32;

    /* JADX INFO: renamed from: e */
    public int f187e = 32;

    /* JADX INFO: renamed from: g */
    public boolean f189g = false;

    /* JADX INFO: renamed from: h */
    public boolean[] f190h = new boolean[32];

    /* JADX INFO: renamed from: i */
    public int f191i = 1;

    /* JADX INFO: renamed from: j */
    public int f192j = 0;

    /* JADX INFO: renamed from: k */
    public int f193k = 32;

    /* JADX INFO: renamed from: m */
    public C0083k[] f195m = new C0083k[f182q];

    /* JADX INFO: renamed from: n */
    public int f196n = 0;

    public C0077e() {
        this.f188f = null;
        this.f188f = new C0075c[32];
        m250s();
        C0076d c0076d = new C0076d(0, false);
        c0076d.f178b = new C0078f();
        c0076d.f179c = new C0078f();
        c0076d.f180d = new C0083k[32];
        this.f194l = c0076d;
        C0081i c0081i = new C0081i(c0076d);
        c0081i.f204f = new C0083k[128];
        c0081i.f205g = new C0083k[128];
        c0081i.f206h = 0;
        c0081i.f207i = new C0080h(c0081i);
        this.f185c = c0081i;
        this.f197o = new C0075c(c0076d);
    }

    /* JADX INFO: renamed from: n */
    public static int m232n(Object obj) {
        C0083k c0083k = ((C1519e) obj).f6123i;
        if (c0083k != null) {
            return (int) (c0083k.f217e + 0.5f);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final C0083k m233a(EnumC0082j enumC0082j) {
        C0078f c0078f = (C0078f) this.f194l.f179c;
        int i11 = c0078f.f199b;
        Object obj = null;
        if (i11 > 0) {
            int i12 = i11 - 1;
            Object[] objArr = c0078f.f198a;
            Object obj2 = objArr[i12];
            objArr[i12] = null;
            c0078f.f199b = i12;
            obj = obj2;
        }
        C0083k c0083k = (C0083k) obj;
        if (c0083k == null) {
            c0083k = new C0083k(enumC0082j);
            c0083k.f209L = enumC0082j;
        } else {
            c0083k.m294c();
            c0083k.f209L = enumC0082j;
        }
        int i13 = this.f196n;
        int i14 = f182q;
        if (i13 >= i14) {
            int i15 = i14 * 2;
            f182q = i15;
            this.f195m = (C0083k[]) Arrays.copyOf(this.f195m, i15);
        }
        C0083k[] c0083kArr = this.f195m;
        int i16 = this.f196n;
        this.f196n = i16 + 1;
        c0083kArr[i16] = c0083k;
        return c0083k;
    }

    /* JADX INFO: renamed from: b */
    public final void m234b(C0083k c0083k, C0083k c0083k2, int i11, float f11, C0083k c0083k3, C0083k c0083k4, int i12, int i13) {
        C0075c c0075cM244l = m244l();
        if (c0083k2 == c0083k3) {
            c0075cM244l.f174d.m181g(c0083k, 1.0f);
            c0075cM244l.f174d.m181g(c0083k4, 1.0f);
            c0075cM244l.f174d.m181g(c0083k2, -2.0f);
        } else if (f11 == 0.5f) {
            c0075cM244l.f174d.m181g(c0083k, 1.0f);
            c0075cM244l.f174d.m181g(c0083k2, -1.0f);
            c0075cM244l.f174d.m181g(c0083k3, -1.0f);
            c0075cM244l.f174d.m181g(c0083k4, 1.0f);
            if (i11 > 0 || i12 > 0) {
                c0075cM244l.f172b = (-i11) + i12;
            }
        } else if (f11 <= 0.0f) {
            c0075cM244l.f174d.m181g(c0083k, -1.0f);
            c0075cM244l.f174d.m181g(c0083k2, 1.0f);
            c0075cM244l.f172b = i11;
        } else if (f11 >= 1.0f) {
            c0075cM244l.f174d.m181g(c0083k4, -1.0f);
            c0075cM244l.f174d.m181g(c0083k3, 1.0f);
            c0075cM244l.f172b = -i12;
        } else {
            float f12 = 1.0f - f11;
            c0075cM244l.f174d.m181g(c0083k, f12 * 1.0f);
            c0075cM244l.f174d.m181g(c0083k2, f12 * (-1.0f));
            c0075cM244l.f174d.m181g(c0083k3, (-1.0f) * f11);
            c0075cM244l.f174d.m181g(c0083k4, 1.0f * f11);
            if (i11 > 0 || i12 > 0) {
                c0075cM244l.f172b = (i12 * f11) + ((-i11) * f12);
            }
        }
        if (i13 != 8) {
            c0075cM244l.m183a(this, i13);
        }
        m235c(c0075cM244l);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fa  */
    /* JADX INFO: renamed from: c */
    public final void m235c(C0075c c0075c) {
        boolean z9;
        boolean z11;
        C0083k c0083kM188f;
        boolean z12 = true;
        if (this.f192j + 1 >= this.f193k || this.f191i + 1 >= this.f187e) {
            m246o();
        }
        if (c0075c.f175e) {
            z9 = false;
        } else {
            ArrayList arrayList = c0075c.f173c;
            if (this.f188f.length != 0) {
                boolean z13 = false;
                while (!z13) {
                    int iM178d = c0075c.f174d.m178d();
                    for (int i11 = 0; i11 < iM178d; i11++) {
                        C0083k c0083kM179e = c0075c.f174d.m179e(i11);
                        if (c0083kM179e.f215c != -1 || c0083kM179e.f218f) {
                            arrayList.add(c0083kM179e);
                        }
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i12 = 0; i12 < size; i12++) {
                            C0083k c0083k = (C0083k) arrayList.get(i12);
                            if (c0083k.f218f) {
                                c0075c.m190h(this, c0083k, true);
                            } else {
                                c0075c.mo191i(this, this.f188f[c0083k.f215c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z13 = true;
                    }
                }
                if (c0075c.f171a != null && c0075c.f174d.m178d() == 0) {
                    c0075c.f175e = true;
                    this.f183a = true;
                }
            }
            if (c0075c.mo187e()) {
                return;
            }
            float f11 = c0075c.f172b;
            float f12 = 0.0f;
            if (f11 < 0.0f) {
                c0075c.f172b = f11 * (-1.0f);
                C0074b c0074b = c0075c.f174d;
                int i13 = c0074b.f168h;
                for (int i14 = 0; i13 != -1 && i14 < c0074b.f161a; i14++) {
                    float[] fArr = c0074b.f167g;
                    fArr[i13] = fArr[i13] * (-1.0f);
                    i13 = c0074b.f166f[i13];
                }
            }
            int iM178d2 = c0075c.f174d.m178d();
            float f13 = 0.0f;
            float f14 = 0.0f;
            C0083k c0083k2 = null;
            C0083k c0083k3 = null;
            int i15 = 0;
            boolean z14 = false;
            boolean z15 = false;
            while (i15 < iM178d2) {
                float fM180f = c0075c.f174d.m180f(i15);
                C0083k c0083kM179e2 = c0075c.f174d.m179e(i15);
                float f15 = f12;
                if (c0083kM179e2.f209L == EnumC0082j.UNRESTRICTED) {
                    if (c0083k2 == null) {
                        if (c0083kM179e2.f212X <= 1) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        c0083k2 = c0083kM179e2;
                        f13 = fM180f;
                    } else {
                        if (f13 > fM180f) {
                            if (c0083kM179e2.f212X > 1) {
                                z14 = false;
                            }
                            c0083k2 = c0083kM179e2;
                            f13 = fM180f;
                        } else if (z14 || c0083kM179e2.f212X > 1) {
                        }
                        z14 = true;
                        c0083k2 = c0083kM179e2;
                        f13 = fM180f;
                    }
                } else if (c0083k2 == null && fM180f < f15) {
                    if (c0083k3 == null) {
                        if (c0083kM179e2.f212X <= 1) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        c0083k3 = c0083kM179e2;
                        f14 = fM180f;
                    } else {
                        if (f14 > fM180f) {
                            if (c0083kM179e2.f212X > 1) {
                                z15 = false;
                            }
                            c0083k3 = c0083kM179e2;
                            f14 = fM180f;
                        } else if (z15 || c0083kM179e2.f212X > 1) {
                        }
                        z15 = true;
                        c0083k3 = c0083kM179e2;
                        f14 = fM180f;
                    }
                }
                i15++;
                f12 = f15;
            }
            float f16 = f12;
            if (c0083k2 == null) {
                c0083k2 = c0083k3;
            }
            if (c0083k2 == null) {
                z11 = true;
            } else {
                c0075c.m189g(c0083k2);
                z11 = false;
            }
            if (c0075c.f174d.m178d() == 0) {
                c0075c.f175e = true;
            }
            if (z11) {
                if (this.f191i + 1 >= this.f187e) {
                    m246o();
                }
                C0083k c0083kM233a = m233a(EnumC0082j.SLACK);
                int i16 = this.f184b + 1;
                this.f184b = i16;
                this.f191i++;
                c0083kM233a.f214b = i16;
                C0076d c0076d = this.f194l;
                ((C0083k[]) c0076d.f180d)[i16] = c0083kM233a;
                c0075c.f171a = c0083kM233a;
                int i17 = this.f192j;
                m240h(c0075c);
                if (this.f192j == i17 + 1) {
                    C0075c c0075c2 = this.f197o;
                    c0075c2.f171a = null;
                    c0075c2.f174d.m176b();
                    for (int i18 = 0; i18 < c0075c.f174d.m178d(); i18++) {
                        c0075c2.f174d.m175a(c0075c.f174d.m179e(i18), c0075c.f174d.m180f(i18), true);
                    }
                    m249r(this.f197o);
                    if (c0083kM233a.f215c == -1) {
                        if (c0075c.f171a == c0083kM233a && (c0083kM188f = c0075c.m188f(null, c0083kM233a)) != null) {
                            c0075c.m189g(c0083kM188f);
                        }
                        if (!c0075c.f175e) {
                            c0075c.f171a.m296e(this, c0075c);
                        }
                        ((C0078f) c0076d.f178b).m253b(c0075c);
                        this.f192j--;
                    }
                } else {
                    z12 = false;
                }
            } else {
                z12 = false;
            }
            C0083k c0083k4 = c0075c.f171a;
            if (c0083k4 == null) {
                return;
            }
            if (c0083k4.f209L != EnumC0082j.UNRESTRICTED && c0075c.f172b < f16) {
                return;
            } else {
                z9 = z12;
            }
        }
        if (z9) {
            return;
        }
        m240h(c0075c);
    }

    /* JADX INFO: renamed from: d */
    public final void m236d(C0083k c0083k, int i11) {
        int i12 = c0083k.f215c;
        if (i12 == -1) {
            c0083k.m295d(this, i11);
            for (int i13 = 0; i13 < this.f184b + 1; i13++) {
                C0083k c0083k2 = ((C0083k[]) this.f194l.f180d)[i13];
            }
            return;
        }
        if (i12 == -1) {
            C0075c c0075cM244l = m244l();
            c0075cM244l.f171a = c0083k;
            float f11 = i11;
            c0083k.f217e = f11;
            c0075cM244l.f172b = f11;
            c0075cM244l.f175e = true;
            m235c(c0075cM244l);
            return;
        }
        C0075c c0075c = this.f188f[i12];
        if (c0075c.f175e) {
            c0075c.f172b = i11;
            return;
        }
        if (c0075c.f174d.m178d() == 0) {
            c0075c.f175e = true;
            c0075c.f172b = i11;
            return;
        }
        C0075c c0075cM244l2 = m244l();
        if (i11 < 0) {
            c0075cM244l2.f172b = i11 * (-1);
            c0075cM244l2.f174d.m181g(c0083k, 1.0f);
        } else {
            c0075cM244l2.f172b = i11;
            c0075cM244l2.f174d.m181g(c0083k, -1.0f);
        }
        m235c(c0075cM244l2);
    }

    /* JADX INFO: renamed from: e */
    public final void m237e(C0083k c0083k, C0083k c0083k2, int i11, int i12) {
        if (i12 == 8 && c0083k2.f218f && c0083k.f215c == -1) {
            c0083k.m295d(this, c0083k2.f217e + i11);
            return;
        }
        C0075c c0075cM244l = m244l();
        boolean z9 = false;
        if (i11 != 0) {
            if (i11 < 0) {
                i11 *= -1;
                z9 = true;
            }
            c0075cM244l.f172b = i11;
        }
        if (z9) {
            c0075cM244l.f174d.m181g(c0083k, 1.0f);
            c0075cM244l.f174d.m181g(c0083k2, -1.0f);
        } else {
            c0075cM244l.f174d.m181g(c0083k, -1.0f);
            c0075cM244l.f174d.m181g(c0083k2, 1.0f);
        }
        if (i12 != 8) {
            c0075cM244l.m183a(this, i12);
        }
        m235c(c0075cM244l);
    }

    /* JADX INFO: renamed from: f */
    public final void m238f(C0083k c0083k, C0083k c0083k2, int i11, int i12) {
        C0075c c0075cM244l = m244l();
        C0083k c0083kM245m = m245m();
        c0083kM245m.f216d = 0;
        c0075cM244l.m184b(c0083k, c0083k2, c0083kM245m, i11);
        if (i12 != 8) {
            c0075cM244l.f174d.m181g(m242j(i12), (int) (c0075cM244l.f174d.m177c(c0083kM245m) * (-1.0f)));
        }
        m235c(c0075cM244l);
    }

    /* JADX INFO: renamed from: g */
    public final void m239g(C0083k c0083k, C0083k c0083k2, int i11, int i12) {
        C0075c c0075cM244l = m244l();
        C0083k c0083kM245m = m245m();
        c0083kM245m.f216d = 0;
        c0075cM244l.m185c(c0083k, c0083k2, c0083kM245m, i11);
        if (i12 != 8) {
            c0075cM244l.f174d.m181g(m242j(i12), (int) (c0075cM244l.f174d.m177c(c0083kM245m) * (-1.0f)));
        }
        m235c(c0075cM244l);
    }

    /* JADX INFO: renamed from: h */
    public final void m240h(C0075c c0075c) {
        int i11;
        if (c0075c.f175e) {
            c0075c.f171a.m295d(this, c0075c.f172b);
        } else {
            C0075c[] c0075cArr = this.f188f;
            int i12 = this.f192j;
            c0075cArr[i12] = c0075c;
            C0083k c0083k = c0075c.f171a;
            c0083k.f215c = i12;
            this.f192j = i12 + 1;
            c0083k.m296e(this, c0075c);
        }
        if (this.f183a) {
            int i13 = 0;
            while (i13 < this.f192j) {
                if (this.f188f[i13] == null) {
                    System.out.println("WTF");
                }
                C0075c c0075c2 = this.f188f[i13];
                if (c0075c2 != null && c0075c2.f175e) {
                    c0075c2.f171a.m295d(this, c0075c2.f172b);
                    ((C0078f) this.f194l.f178b).m253b(c0075c2);
                    this.f188f[i13] = null;
                    int i14 = i13 + 1;
                    int i15 = i14;
                    while (true) {
                        i11 = this.f192j;
                        if (i14 >= i11) {
                            break;
                        }
                        C0075c[] c0075cArr2 = this.f188f;
                        int i16 = i14 - 1;
                        C0075c c0075c3 = c0075cArr2[i14];
                        c0075cArr2[i16] = c0075c3;
                        C0083k c0083k2 = c0075c3.f171a;
                        if (c0083k2.f215c == i14) {
                            c0083k2.f215c = i16;
                        }
                        i15 = i14;
                        i14++;
                    }
                    if (i15 < i11) {
                        this.f188f[i15] = null;
                    }
                    this.f192j = i11 - 1;
                    i13--;
                }
                i13++;
            }
            this.f183a = false;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m241i() {
        for (int i11 = 0; i11 < this.f192j; i11++) {
            C0075c c0075c = this.f188f[i11];
            c0075c.f171a.f217e = c0075c.f172b;
        }
    }

    /* JADX INFO: renamed from: j */
    public final C0083k m242j(int i11) {
        if (this.f191i + 1 >= this.f187e) {
            m246o();
        }
        C0083k c0083kM233a = m233a(EnumC0082j.ERROR);
        float[] fArr = c0083kM233a.f208H;
        int i12 = this.f184b + 1;
        this.f184b = i12;
        this.f191i++;
        c0083kM233a.f214b = i12;
        c0083kM233a.f216d = i11;
        ((C0083k[]) this.f194l.f180d)[i12] = c0083kM233a;
        C0081i c0081i = this.f185c;
        c0081i.f207i.f202b = c0083kM233a;
        Arrays.fill(fArr, 0.0f);
        fArr[c0083kM233a.f216d] = 1.0f;
        c0081i.m290j(c0083kM233a);
        return c0083kM233a;
    }

    /* JADX INFO: renamed from: k */
    public final C0083k m243k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f191i + 1 >= this.f187e) {
            m246o();
        }
        if (!(obj instanceof C1519e)) {
            return null;
        }
        C1519e c1519e = (C1519e) obj;
        C0083k c0083k = c1519e.f6123i;
        if (c0083k == null) {
            c1519e.m3363h();
            c0083k = c1519e.f6123i;
        }
        int i11 = c0083k.f214b;
        C0076d c0076d = this.f194l;
        if (i11 != -1 && i11 <= this.f184b && ((C0083k[]) c0076d.f180d)[i11] != null) {
            return c0083k;
        }
        if (i11 != -1) {
            c0083k.m294c();
        }
        int i12 = this.f184b + 1;
        this.f184b = i12;
        this.f191i++;
        c0083k.f214b = i12;
        c0083k.f209L = EnumC0082j.UNRESTRICTED;
        ((C0083k[]) c0076d.f180d)[i12] = c0083k;
        return c0083k;
    }

    /* JADX INFO: renamed from: l */
    public final C0075c m244l() {
        Object obj;
        C0076d c0076d = this.f194l;
        C0078f c0078f = (C0078f) c0076d.f178b;
        int i11 = c0078f.f199b;
        if (i11 > 0) {
            int i12 = i11 - 1;
            Object[] objArr = c0078f.f198a;
            obj = objArr[i12];
            objArr[i12] = null;
            c0078f.f199b = i12;
        } else {
            obj = null;
        }
        C0075c c0075c = (C0075c) obj;
        if (c0075c == null) {
            return new C0075c(c0076d);
        }
        c0075c.f171a = null;
        c0075c.f174d.m176b();
        c0075c.f172b = 0.0f;
        c0075c.f175e = false;
        return c0075c;
    }

    /* JADX INFO: renamed from: m */
    public final C0083k m245m() {
        if (this.f191i + 1 >= this.f187e) {
            m246o();
        }
        C0083k c0083kM233a = m233a(EnumC0082j.SLACK);
        int i11 = this.f184b + 1;
        this.f184b = i11;
        this.f191i++;
        c0083kM233a.f214b = i11;
        ((C0083k[]) this.f194l.f180d)[i11] = c0083kM233a;
        return c0083kM233a;
    }

    /* JADX INFO: renamed from: o */
    public final void m246o() {
        int i11 = this.f186d * 2;
        this.f186d = i11;
        this.f188f = (C0075c[]) Arrays.copyOf(this.f188f, i11);
        C0076d c0076d = this.f194l;
        c0076d.f180d = (C0083k[]) Arrays.copyOf((C0083k[]) c0076d.f180d, this.f186d);
        int i12 = this.f186d;
        this.f190h = new boolean[i12];
        this.f187e = i12;
        this.f193k = i12;
    }

    /* JADX INFO: renamed from: p */
    public final void m247p() {
        C0081i c0081i = this.f185c;
        if (c0081i.mo187e()) {
            m241i();
            return;
        }
        if (!this.f189g) {
            m248q(c0081i);
            return;
        }
        for (int i11 = 0; i11 < this.f192j; i11++) {
            if (!this.f188f[i11].f175e) {
                m248q(c0081i);
                return;
            }
        }
        m241i();
    }

    /* JADX INFO: renamed from: q */
    public final void m248q(C0081i c0081i) {
        for (int i11 = 0; i11 < this.f192j; i11++) {
            C0075c c0075c = this.f188f[i11];
            if (c0075c.f171a.f209L != EnumC0082j.UNRESTRICTED) {
                float f11 = 0.0f;
                if (c0075c.f172b < 0.0f) {
                    boolean z9 = false;
                    int i12 = 0;
                    while (!z9) {
                        i12++;
                        float f12 = Float.MAX_VALUE;
                        int i13 = -1;
                        int i14 = -1;
                        int i15 = 0;
                        int i16 = 0;
                        while (i15 < this.f192j) {
                            C0075c c0075c2 = this.f188f[i15];
                            if (c0075c2.f171a.f209L != EnumC0082j.UNRESTRICTED && !c0075c2.f175e && c0075c2.f172b < f11) {
                                int iM178d = c0075c2.f174d.m178d();
                                int i17 = 0;
                                while (i17 < iM178d) {
                                    C0083k c0083kM179e = c0075c2.f174d.m179e(i17);
                                    float fM177c = c0075c2.f174d.m177c(c0083kM179e);
                                    if (fM177c > f11) {
                                        for (int i18 = 0; i18 < 9; i18++) {
                                            float f13 = c0083kM179e.f219s[i18] / fM177c;
                                            if ((f13 < f12 && i18 == i16) || i18 > i16) {
                                                i16 = i18;
                                                i14 = c0083kM179e.f214b;
                                                i13 = i15;
                                                f12 = f13;
                                            }
                                        }
                                    }
                                    i17++;
                                    f11 = 0.0f;
                                }
                            }
                            i15++;
                            f11 = 0.0f;
                        }
                        if (i13 != -1) {
                            C0075c c0075c3 = this.f188f[i13];
                            c0075c3.f171a.f215c = -1;
                            c0075c3.m189g(((C0083k[]) this.f194l.f180d)[i14]);
                            C0083k c0083k = c0075c3.f171a;
                            c0083k.f215c = i13;
                            c0083k.m296e(this, c0075c3);
                        } else {
                            z9 = true;
                        }
                        if (i12 > this.f191i / 2) {
                            z9 = true;
                        }
                        f11 = 0.0f;
                    }
                    break;
                }
            }
        }
        m249r(c0081i);
        m241i();
    }

    /* JADX INFO: renamed from: r */
    public final void m249r(C0075c c0075c) {
        boolean z9;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f191i; i12++) {
            this.f190h[i12] = false;
        }
        boolean z11 = false;
        int i13 = 0;
        while (!z11) {
            i13++;
            if (i13 >= this.f191i * 2) {
                return;
            }
            C0083k c0083k = c0075c.f171a;
            if (c0083k != null) {
                this.f190h[c0083k.f214b] = true;
            }
            C0083k c0083kMo186d = c0075c.mo186d(this.f190h);
            if (c0083kMo186d != null) {
                boolean[] zArr = this.f190h;
                int i14 = c0083kMo186d.f214b;
                if (zArr[i14]) {
                    return;
                } else {
                    zArr[i14] = true;
                }
            }
            if (c0083kMo186d != null) {
                float f11 = Float.MAX_VALUE;
                int i15 = -1;
                for (int i16 = i11; i16 < this.f192j; i16++) {
                    C0075c c0075c2 = this.f188f[i16];
                    if (c0075c2.f171a.f209L != EnumC0082j.UNRESTRICTED && !c0075c2.f175e) {
                        C0074b c0074b = c0075c2.f174d;
                        int i17 = c0074b.f168h;
                        if (i17 == -1) {
                            z9 = false;
                            break;
                        }
                        int i18 = 0;
                        while (true) {
                            if (i17 == -1 || i18 >= c0074b.f161a) {
                                z9 = false;
                                break;
                            } else if (c0074b.f165e[i17] == c0083kMo186d.f214b) {
                                z9 = true;
                                break;
                            } else {
                                i17 = c0074b.f166f[i17];
                                i18++;
                            }
                        }
                        if (z9) {
                            float fM177c = c0075c2.f174d.m177c(c0083kMo186d);
                            if (fM177c < 0.0f) {
                                float f12 = (-c0075c2.f172b) / fM177c;
                                if (f12 < f11) {
                                    i15 = i16;
                                    f11 = f12;
                                }
                            }
                        }
                    }
                }
                if (i15 > -1) {
                    C0075c c0075c3 = this.f188f[i15];
                    c0075c3.f171a.f215c = -1;
                    c0075c3.m189g(c0083kMo186d);
                    C0083k c0083k2 = c0075c3.f171a;
                    c0083k2.f215c = i15;
                    c0083k2.m296e(this, c0075c3);
                }
            } else {
                z11 = true;
            }
            i11 = 0;
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m250s() {
        for (int i11 = 0; i11 < this.f192j; i11++) {
            C0075c c0075c = this.f188f[i11];
            if (c0075c != null) {
                ((C0078f) this.f194l.f178b).m253b(c0075c);
            }
            this.f188f[i11] = null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m251t() {
        C0076d c0076d;
        int i11 = 0;
        while (true) {
            c0076d = this.f194l;
            C0083k[] c0083kArr = (C0083k[]) c0076d.f180d;
            if (i11 >= c0083kArr.length) {
                break;
            }
            C0083k c0083k = c0083kArr[i11];
            if (c0083k != null) {
                c0083k.m294c();
            }
            i11++;
        }
        C0078f c0078f = (C0078f) c0076d.f179c;
        C0083k[] c0083kArr2 = this.f195m;
        int length = this.f196n;
        c0078f.getClass();
        if (length > c0083kArr2.length) {
            length = c0083kArr2.length;
        }
        for (int i12 = 0; i12 < length; i12++) {
            C0083k c0083k2 = c0083kArr2[i12];
            int i13 = c0078f.f199b;
            Object[] objArr = c0078f.f198a;
            if (i13 < objArr.length) {
                objArr[i13] = c0083k2;
                c0078f.f199b = i13 + 1;
            }
        }
        this.f196n = 0;
        Arrays.fill((C0083k[]) c0076d.f180d, (Object) null);
        this.f184b = 0;
        C0081i c0081i = this.f185c;
        c0081i.f206h = 0;
        c0081i.f172b = 0.0f;
        this.f191i = 1;
        for (int i14 = 0; i14 < this.f192j; i14++) {
            C0075c c0075c = this.f188f[i14];
        }
        m250s();
        this.f192j = 0;
        this.f197o = new C0075c(c0076d);
    }
}
