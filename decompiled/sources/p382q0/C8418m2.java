package p382q0;

import kotlin.jvm.functions.Function1;
import p003a2.C0069z0;
import p079d0.C3676v0;
import p200hv.C5475d;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p450t0.C9688w0;
import p450t0.C9691x0;
import p522w9.AbstractC11346v1;
import p578y9.AbstractC12667uc;

/* JADX INFO: renamed from: q0.m2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8418m2 {

    /* JADX INFO: renamed from: a */
    public final C5475d f35697a;

    /* JADX INFO: renamed from: b */
    public final C9688w0 f35698b;

    /* JADX INFO: renamed from: c */
    public Function1 f35699c;

    /* JADX INFO: renamed from: f */
    public boolean f35702f;

    /* JADX INFO: renamed from: k */
    public final C9688w0 f35707k;

    /* JADX INFO: renamed from: l */
    public final C9688w0 f35708l;

    /* JADX INFO: renamed from: m */
    public final C8414l2 f35709m;

    /* JADX INFO: renamed from: n */
    public final C3676v0 f35710n;

    /* JADX INFO: renamed from: d */
    public final float[] f35700d = new float[0];

    /* JADX INFO: renamed from: e */
    public final C9691x0 f35701e = C9629d.m18747E(0);

    /* JADX INFO: renamed from: g */
    public final C9688w0 f35703g = C9629d.m18746D(0.0f);

    /* JADX INFO: renamed from: h */
    public final C9688w0 f35704h = C9629d.m18746D(0.0f);

    /* JADX INFO: renamed from: i */
    public final C9619a1 f35705i = C9629d.m18748F(Boolean.FALSE, C9664o0.f39924f);

    /* JADX INFO: renamed from: j */
    public final C0069z0 f35706j = new C0069z0(21, this);

    public C8418m2(float f11, C5475d c5475d) {
        this.f35697a = c5475d;
        this.f35698b = C9629d.m18746D(f11);
        float f12 = c5475d.f25220a;
        float f13 = c5475d.f25221b - f12;
        this.f35707k = C9629d.m18746D(AbstractC12667uc.m22182b(0.0f, 0.0f, AbstractC11346v1.m20595b(f13 == 0.0f ? 0.0f : (f11 - f12) / f13, 0.0f, 1.0f)));
        this.f35708l = C9629d.m18746D(0.0f);
        this.f35709m = new C8414l2(this);
        this.f35710n = new C3676v0();
    }

    /* JADX INFO: renamed from: a */
    public final void m17511a(float f11) {
        float fM18965d = this.f35701e.m18965d();
        C9688w0 c9688w0 = this.f35704h;
        float f12 = 2;
        float fMax = Math.max(fM18965d - (c9688w0.m18963d() / f12), 0.0f);
        float fMin = Math.min(c9688w0.m18963d() / f12, fMax);
        C9688w0 c9688w1 = this.f35707k;
        float fM18963d = c9688w1.m18963d() + f11;
        C9688w0 c9688w2 = this.f35708l;
        c9688w1.m18964g(c9688w2.m18963d() + fM18963d);
        c9688w2.m18964g(0.0f);
        float fM17510e = AbstractC8410k2.m17510e(c9688w1.m18963d(), this.f35700d, fMin, fMax);
        C5475d c5475d = this.f35697a;
        float f13 = fMax - fMin;
        float fM22182b = AbstractC12667uc.m22182b(c5475d.f25220a, c5475d.f25221b, AbstractC11346v1.m20595b(f13 == 0.0f ? 0.0f : (fM17510e - fMin) / f13, 0.0f, 1.0f));
        if (fM22182b == this.f35698b.m18963d()) {
            return;
        }
        Function1 function1 = this.f35699c;
        if (function1 != null) {
            function1.invoke(Float.valueOf(fM22182b));
        } else {
            m17513c(fM22182b);
        }
    }

    /* JADX INFO: renamed from: b */
    public final float m17512b() {
        C5475d c5475d = this.f35697a;
        float f11 = c5475d.f25220a;
        float f12 = c5475d.f25221b;
        float fM20595b = AbstractC11346v1.m20595b(this.f35698b.m18963d(), f11, f12);
        float f13 = f12 - f11;
        return AbstractC11346v1.m20595b(f13 == 0.0f ? 0.0f : (fM20595b - f11) / f13, 0.0f, 1.0f);
    }

    /* JADX INFO: renamed from: c */
    public final void m17513c(float f11) {
        C5475d c5475d = this.f35697a;
        float f12 = c5475d.f25220a;
        float f13 = c5475d.f25221b;
        this.f35698b.m18964g(AbstractC8410k2.m17510e(AbstractC11346v1.m20595b(f11, f12, f13), this.f35700d, f12, f13));
    }
}
