package p081d2;

import android.graphics.Outline;
import android.graphics.Path;
import kotlin.jvm.internal.AbstractC6405j;
import p274l1.AbstractC6516a;
import p274l1.C6518c;
import p274l1.C6519d;
import p274l1.C6520e;
import p274l1.C6521f;
import p299m1.AbstractC7038a0;
import p299m1.AbstractC7044d0;
import p299m1.C7051h;
import p299m1.C7072x;
import p299m1.C7073y;
import p299m1.C7074z;
import p299m1.InterfaceC7042c0;
import p299m1.InterfaceC7062n;
import p522w9.AbstractC11209nd;
import p522w9.AbstractC11247pd;
import p522w9.AbstractC11285rd;
import p522w9.AbstractC11304sd;

/* JADX INFO: renamed from: d2.o1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3780o1 {

    /* JADX INFO: renamed from: a */
    public final Outline f20131a;

    /* JADX INFO: renamed from: b */
    public AbstractC7038a0 f20132b;

    /* JADX INFO: renamed from: c */
    public C7051h f20133c;

    /* JADX INFO: renamed from: d */
    public InterfaceC7042c0 f20134d;

    /* JADX INFO: renamed from: e */
    public boolean f20135e;

    /* JADX INFO: renamed from: f */
    public boolean f20136f;

    /* JADX INFO: renamed from: g */
    public InterfaceC7042c0 f20137g;

    /* JADX INFO: renamed from: h */
    public C6520e f20138h;

    /* JADX INFO: renamed from: i */
    public float f20139i;

    /* JADX INFO: renamed from: j */
    public long f20140j;

    /* JADX INFO: renamed from: k */
    public long f20141k;

    /* JADX INFO: renamed from: l */
    public boolean f20142l;

    public C3780o1() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.f20131a = outline;
        this.f20140j = 0L;
        this.f20141k = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
    /* JADX INFO: renamed from: a */
    public final void m11111a(InterfaceC7062n interfaceC7062n) {
        m11114d();
        InterfaceC7042c0 interfaceC7042c0 = this.f20134d;
        if (interfaceC7042c0 != null) {
            interfaceC7062n.mo15245c(interfaceC7042c0);
            return;
        }
        float f11 = this.f20139i;
        if (f11 <= 0.0f) {
            interfaceC7062n.mo15254l(C6518c.m14522d(this.f20140j), C6518c.m14523e(this.f20140j), C6521f.m14539d(this.f20141k) + C6518c.m14522d(this.f20140j), C6518c.m14523e(this.f20140j) + C6521f.m14537b(this.f20141k), 1);
            return;
        }
        InterfaceC7042c0 interfaceC7042c0M15267f = this.f20137g;
        C6520e c6520e = this.f20138h;
        if (interfaceC7042c0M15267f != null) {
            long j11 = this.f20140j;
            long j12 = this.f20141k;
            if (c6520e != null && AbstractC11285rd.m20547a(c6520e) && c6520e.f28602a == C6518c.m14522d(j11) && c6520e.f28603b == C6518c.m14523e(j11)) {
                if (c6520e.f28604c == C6521f.m14539d(j12) + C6518c.m14522d(j11)) {
                    if (c6520e.f28605d != C6521f.m14537b(j12) + C6518c.m14523e(j11) || AbstractC6516a.m14514b(c6520e.f28606e) != f11) {
                        float fM14522d = C6518c.m14522d(this.f20140j);
                        float fM14523e = C6518c.m14523e(this.f20140j);
                        float fM14539d = C6521f.m14539d(this.f20141k) + C6518c.m14522d(this.f20140j);
                        float fM14537b = C6521f.m14537b(this.f20141k) + C6518c.m14523e(this.f20140j);
                        float f12 = this.f20139i;
                        long jM20504a = AbstractC11209nd.m20504a(f12, f12);
                        long jM20504a2 = AbstractC11209nd.m20504a(AbstractC6516a.m14514b(jM20504a), AbstractC6516a.m14515c(jM20504a));
                        C6520e c6520e2 = new C6520e(fM14522d, fM14523e, fM14539d, fM14537b, jM20504a2, jM20504a2, jM20504a2, jM20504a2);
                        if (interfaceC7042c0M15267f == null) {
                            interfaceC7042c0M15267f = AbstractC7044d0.m15267f();
                        } else {
                            ((C7051h) interfaceC7042c0M15267f).m15293d();
                        }
                        InterfaceC7042c0.m15260b(interfaceC7042c0M15267f, c6520e2);
                        this.f20138h = c6520e2;
                        this.f20137g = interfaceC7042c0M15267f;
                    }
                } else {
                    float fM14522d2 = C6518c.m14522d(this.f20140j);
                    float fM14523e2 = C6518c.m14523e(this.f20140j);
                    float fM14539d2 = C6521f.m14539d(this.f20141k) + C6518c.m14522d(this.f20140j);
                    float fM14537b2 = C6521f.m14537b(this.f20141k) + C6518c.m14523e(this.f20140j);
                    float f13 = this.f20139i;
                    long jM20504a3 = AbstractC11209nd.m20504a(f13, f13);
                    long jM20504a4 = AbstractC11209nd.m20504a(AbstractC6516a.m14514b(jM20504a3), AbstractC6516a.m14515c(jM20504a3));
                    C6520e c6520e3 = new C6520e(fM14522d2, fM14523e2, fM14539d2, fM14537b2, jM20504a4, jM20504a4, jM20504a4, jM20504a4);
                    if (interfaceC7042c0M15267f == null) {
                        interfaceC7042c0M15267f = AbstractC7044d0.m15267f();
                    } else {
                        ((C7051h) interfaceC7042c0M15267f).m15293d();
                    }
                    InterfaceC7042c0.m15260b(interfaceC7042c0M15267f, c6520e3);
                    this.f20138h = c6520e3;
                    this.f20137g = interfaceC7042c0M15267f;
                }
            } else {
                float fM14522d3 = C6518c.m14522d(this.f20140j);
                float fM14523e3 = C6518c.m14523e(this.f20140j);
                float fM14539d3 = C6521f.m14539d(this.f20141k) + C6518c.m14522d(this.f20140j);
                float fM14537b3 = C6521f.m14537b(this.f20141k) + C6518c.m14523e(this.f20140j);
                float f14 = this.f20139i;
                long jM20504a5 = AbstractC11209nd.m20504a(f14, f14);
                long jM20504a6 = AbstractC11209nd.m20504a(AbstractC6516a.m14514b(jM20504a5), AbstractC6516a.m14515c(jM20504a5));
                C6520e c6520e4 = new C6520e(fM14522d3, fM14523e3, fM14539d3, fM14537b3, jM20504a6, jM20504a6, jM20504a6, jM20504a6);
                if (interfaceC7042c0M15267f == null) {
                    interfaceC7042c0M15267f = AbstractC7044d0.m15267f();
                } else {
                    ((C7051h) interfaceC7042c0M15267f).m15293d();
                }
                InterfaceC7042c0.m15260b(interfaceC7042c0M15267f, c6520e4);
                this.f20138h = c6520e4;
                this.f20137g = interfaceC7042c0M15267f;
            }
        } else {
            float fM14522d4 = C6518c.m14522d(this.f20140j);
            float fM14523e4 = C6518c.m14523e(this.f20140j);
            float fM14539d4 = C6521f.m14539d(this.f20141k) + C6518c.m14522d(this.f20140j);
            float fM14537b4 = C6521f.m14537b(this.f20141k) + C6518c.m14523e(this.f20140j);
            float f15 = this.f20139i;
            long jM20504a7 = AbstractC11209nd.m20504a(f15, f15);
            long jM20504a8 = AbstractC11209nd.m20504a(AbstractC6516a.m14514b(jM20504a7), AbstractC6516a.m14515c(jM20504a7));
            C6520e c6520e5 = new C6520e(fM14522d4, fM14523e4, fM14539d4, fM14537b4, jM20504a8, jM20504a8, jM20504a8, jM20504a8);
            if (interfaceC7042c0M15267f == null) {
                interfaceC7042c0M15267f = AbstractC7044d0.m15267f();
            } else {
                ((C7051h) interfaceC7042c0M15267f).m15293d();
            }
            InterfaceC7042c0.m15260b(interfaceC7042c0M15267f, c6520e5);
            this.f20138h = c6520e5;
            this.f20137g = interfaceC7042c0M15267f;
        }
        interfaceC7062n.mo15245c(interfaceC7042c0M15267f);
    }

    /* JADX INFO: renamed from: b */
    public final Outline m11112b() {
        m11114d();
        if (this.f20142l) {
            return this.f20131a;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m11113c(AbstractC7038a0 abstractC7038a0, float f11, boolean z9, float f12, long j11) {
        this.f20131a.setAlpha(f11);
        boolean zM14274b = AbstractC6405j.m14274b(this.f20132b, abstractC7038a0);
        boolean z11 = !zM14274b;
        if (!zM14274b) {
            this.f20132b = abstractC7038a0;
            this.f20135e = true;
        }
        this.f20141k = j11;
        boolean z12 = abstractC7038a0 != null && (z9 || f12 > 0.0f);
        if (this.f20142l != z12) {
            this.f20142l = z12;
            this.f20135e = true;
        }
        return z11;
    }

    /* JADX INFO: renamed from: d */
    public final void m11114d() {
        if (this.f20135e) {
            this.f20140j = 0L;
            this.f20139i = 0.0f;
            this.f20134d = null;
            this.f20135e = false;
            this.f20136f = false;
            AbstractC7038a0 abstractC7038a0 = this.f20132b;
            Outline outline = this.f20131a;
            if (abstractC7038a0 == null || !this.f20142l || C6521f.m14539d(this.f20141k) <= 0.0f || C6521f.m14537b(this.f20141k) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            if (abstractC7038a0 instanceof C7073y) {
                C6519d c6519d = ((C7073y) abstractC7038a0).f30221a;
                float f11 = c6519d.f28598a;
                float f12 = c6519d.f28599b;
                this.f20140j = AbstractC11247pd.m20526a(f11, f12);
                this.f20141k = AbstractC11304sd.m20561a(c6519d.m14531c(), c6519d.m14530b());
                outline.setRect(Math.round(f11), Math.round(f12), Math.round(c6519d.f28600c), Math.round(c6519d.f28601d));
                return;
            }
            if (!(abstractC7038a0 instanceof C7074z)) {
                if (abstractC7038a0 instanceof C7072x) {
                    m11115e(((C7072x) abstractC7038a0).f30220a);
                    return;
                }
                return;
            }
            C6520e c6520e = ((C7074z) abstractC7038a0).f30222a;
            float fM14514b = AbstractC6516a.m14514b(c6520e.f28606e);
            float f13 = c6520e.f28602a;
            float f14 = c6520e.f28603b;
            this.f20140j = AbstractC11247pd.m20526a(f13, f14);
            this.f20141k = AbstractC11304sd.m20561a(c6520e.m14535b(), c6520e.m14534a());
            if (AbstractC11285rd.m20547a(c6520e)) {
                this.f20131a.setRoundRect(Math.round(f13), Math.round(f14), Math.round(c6520e.f28604c), Math.round(c6520e.f28605d), fM14514b);
                this.f20139i = fM14514b;
                return;
            }
            C7051h c7051hM15267f = this.f20133c;
            if (c7051hM15267f == null) {
                c7051hM15267f = AbstractC7044d0.m15267f();
                this.f20133c = c7051hM15267f;
            }
            c7051hM15267f.m15293d();
            InterfaceC7042c0.m15260b(c7051hM15267f, c6520e);
            m11115e(c7051hM15267f);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m11115e(InterfaceC7042c0 interfaceC7042c0) {
        if (!(interfaceC7042c0 instanceof C7051h)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C7051h) interfaceC7042c0).f30180a;
        Outline outline = this.f20131a;
        outline.setConvexPath(path);
        this.f20136f = !outline.canClip();
        this.f20134d = interfaceC7042c0;
    }
}
