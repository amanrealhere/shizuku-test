package p004a3;

import java.util.ArrayList;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: a3.c */
/* JADX INFO: loaded from: classes.dex */
public class C0075c {

    /* JADX INFO: renamed from: d */
    public final C0074b f174d;

    /* JADX INFO: renamed from: a */
    public C0083k f171a = null;

    /* JADX INFO: renamed from: b */
    public float f172b = 0.0f;

    /* JADX INFO: renamed from: c */
    public final ArrayList f173c = new ArrayList();

    /* JADX INFO: renamed from: e */
    public boolean f175e = false;

    public C0075c(C0076d c0076d) {
        this.f174d = new C0074b(this, c0076d);
    }

    /* JADX INFO: renamed from: a */
    public final void m183a(C0077e c0077e, int i11) {
        this.f174d.m181g(c0077e.m242j(i11), 1.0f);
        this.f174d.m181g(c0077e.m242j(i11), -1.0f);
    }

    /* JADX INFO: renamed from: b */
    public final void m184b(C0083k c0083k, C0083k c0083k2, C0083k c0083k3, int i11) {
        boolean z9 = false;
        if (i11 != 0) {
            if (i11 < 0) {
                i11 *= -1;
                z9 = true;
            }
            this.f172b = i11;
        }
        if (z9) {
            this.f174d.m181g(c0083k, 1.0f);
            this.f174d.m181g(c0083k2, -1.0f);
            this.f174d.m181g(c0083k3, -1.0f);
        } else {
            this.f174d.m181g(c0083k, -1.0f);
            this.f174d.m181g(c0083k2, 1.0f);
            this.f174d.m181g(c0083k3, 1.0f);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m185c(C0083k c0083k, C0083k c0083k2, C0083k c0083k3, int i11) {
        boolean z9 = false;
        if (i11 != 0) {
            if (i11 < 0) {
                i11 *= -1;
                z9 = true;
            }
            this.f172b = i11;
        }
        if (z9) {
            this.f174d.m181g(c0083k, 1.0f);
            this.f174d.m181g(c0083k2, -1.0f);
            this.f174d.m181g(c0083k3, 1.0f);
        } else {
            this.f174d.m181g(c0083k, -1.0f);
            this.f174d.m181g(c0083k2, 1.0f);
            this.f174d.m181g(c0083k3, -1.0f);
        }
    }

    /* JADX INFO: renamed from: d */
    public C0083k mo186d(boolean[] zArr) {
        return m188f(zArr, null);
    }

    /* JADX INFO: renamed from: e */
    public boolean mo187e() {
        return this.f171a == null && this.f172b == 0.0f && this.f174d.m178d() == 0;
    }

    /* JADX INFO: renamed from: f */
    public final C0083k m188f(boolean[] zArr, C0083k c0083k) {
        EnumC0082j enumC0082j;
        int iM178d = this.f174d.m178d();
        C0083k c0083k2 = null;
        float f11 = 0.0f;
        for (int i11 = 0; i11 < iM178d; i11++) {
            float fM180f = this.f174d.m180f(i11);
            if (fM180f < 0.0f) {
                C0083k c0083kM179e = this.f174d.m179e(i11);
                if ((zArr == null || !zArr[c0083kM179e.f214b]) && c0083kM179e != c0083k && (((enumC0082j = c0083kM179e.f209L) == EnumC0082j.SLACK || enumC0082j == EnumC0082j.ERROR) && fM180f < f11)) {
                    f11 = fM180f;
                    c0083k2 = c0083kM179e;
                }
            }
        }
        return c0083k2;
    }

    /* JADX INFO: renamed from: g */
    public final void m189g(C0083k c0083k) {
        C0083k c0083k2 = this.f171a;
        if (c0083k2 != null) {
            this.f174d.m181g(c0083k2, -1.0f);
            this.f171a.f215c = -1;
            this.f171a = null;
        }
        float fM182h = this.f174d.m182h(c0083k, true) * (-1.0f);
        this.f171a = c0083k;
        if (fM182h == 1.0f) {
            return;
        }
        this.f172b /= fM182h;
        C0074b c0074b = this.f174d;
        int i11 = c0074b.f168h;
        for (int i12 = 0; i11 != -1 && i12 < c0074b.f161a; i12++) {
            float[] fArr = c0074b.f167g;
            fArr[i11] = fArr[i11] / fM182h;
            i11 = c0074b.f166f[i11];
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m190h(C0077e c0077e, C0083k c0083k, boolean z9) {
        if (c0083k.f218f) {
            float fM177c = this.f174d.m177c(c0083k);
            this.f172b = (c0083k.f217e * fM177c) + this.f172b;
            this.f174d.m182h(c0083k, z9);
            if (z9) {
                c0083k.m293b(this);
            }
            if (this.f174d.m178d() == 0) {
                this.f175e = true;
                c0077e.f183a = true;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void mo191i(C0077e c0077e, C0075c c0075c, boolean z9) {
        C0074b c0074b = this.f174d;
        c0074b.getClass();
        float fM177c = c0074b.m177c(c0075c.f171a);
        c0074b.m182h(c0075c.f171a, z9);
        C0074b c0074b2 = c0075c.f174d;
        int iM178d = c0074b2.m178d();
        for (int i11 = 0; i11 < iM178d; i11++) {
            C0083k c0083kM179e = c0074b2.m179e(i11);
            c0074b.m175a(c0083kM179e, c0074b2.m177c(c0083kM179e) * fM177c, z9);
        }
        this.f172b = (c0075c.f172b * fM177c) + this.f172b;
        if (z9) {
            c0075c.f171a.m293b(this);
        }
        if (this.f171a == null || this.f174d.m178d() != 0) {
            return;
        }
        this.f175e = true;
        c0077e.f183a = true;
    }

    public String toString() {
        boolean z9;
        String strM19441g = AbstractC10177l0.m19441g(this.f171a == null ? "0" : "" + this.f171a, " = ");
        if (this.f172b != 0.0f) {
            StringBuilder sbM170v = AbstractC0073a.m170v(strM19441g);
            sbM170v.append(this.f172b);
            strM19441g = sbM170v.toString();
            z9 = true;
        } else {
            z9 = false;
        }
        int iM178d = this.f174d.m178d();
        for (int i11 = 0; i11 < iM178d; i11++) {
            C0083k c0083kM179e = this.f174d.m179e(i11);
            if (c0083kM179e != null) {
                float fM180f = this.f174d.m180f(i11);
                if (fM180f != 0.0f) {
                    String string = c0083kM179e.toString();
                    if (z9) {
                        if (fM180f > 0.0f) {
                            strM19441g = AbstractC10177l0.m19441g(strM19441g, " + ");
                        } else {
                            strM19441g = AbstractC10177l0.m19441g(strM19441g, " - ");
                            fM180f *= -1.0f;
                        }
                    } else if (fM180f < 0.0f) {
                        strM19441g = AbstractC10177l0.m19441g(strM19441g, "- ");
                        fM180f *= -1.0f;
                    }
                    strM19441g = fM180f == 1.0f ? AbstractC10177l0.m19441g(strM19441g, string) : strM19441g + fM180f + " " + string;
                    z9 = true;
                }
            }
        }
        return !z9 ? AbstractC10177l0.m19441g(strM19441g, "0.0") : strM19441g;
    }
}
