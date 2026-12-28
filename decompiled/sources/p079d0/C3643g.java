package p079d0;

import android.content.Context;
import android.widget.EdgeEffect;
import androidx.compose.p017ui.input.pointer.SuspendPointerInputElement;
import androidx.lifecycle.C0548l0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p023b0.C0960d;
import p104dv.AbstractC4040a;
import p108e0.C4101c1;
import p108e0.C4104d1;
import p135f1.InterfaceC4519l;
import p274l1.C6518c;
import p274l1.C6521f;
import p299m1.AbstractC7044d0;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p494v2.C10653n;
import p517w1.AbstractC10913r;
import p517w1.C10902g;
import p517w1.C10908m;
import p522w9.AbstractC11247pd;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11304sd;
import p578y9.AbstractC12450ia;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: d0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C3643g implements InterfaceC3684z0 {

    /* JADX INFO: renamed from: H */
    public final InterfaceC4519l f19636H;

    /* JADX INFO: renamed from: a */
    public C6518c f19637a;

    /* JADX INFO: renamed from: b */
    public final C3681y f19638b;

    /* JADX INFO: renamed from: c */
    public final C9619a1 f19639c;

    /* JADX INFO: renamed from: d */
    public final boolean f19640d;

    /* JADX INFO: renamed from: e */
    public boolean f19641e;

    /* JADX INFO: renamed from: f */
    public long f19642f;

    /* JADX INFO: renamed from: s */
    public C10908m f19643s;

    public C3643g(Context context, C3680x0 c3680x0) {
        C3681y c3681y = new C3681y(context, AbstractC7044d0.m15280t(c3680x0.f19766a));
        this.f19638b = c3681y;
        C9664o0 c9664o0 = C9664o0.f39921c;
        Unit unit = Unit.f28134a;
        this.f19639c = C9629d.m18748F(unit, c9664o0);
        this.f19640d = true;
        this.f19642f = 0L;
        C0548l0 c0548l0 = new C0548l0(this, (Continuation) null, 9);
        C10902g c10902g = AbstractC10913r.f43498a;
        this.f19636H = new SuspendPointerInputElement(unit, null, c0548l0, 6).mo11932d(new C3679x(this, c3681y));
    }

    /* JADX INFO: renamed from: a */
    public final void m10870a() {
        boolean zIsFinished;
        C3681y c3681y = this.f19638b;
        EdgeEffect edgeEffect = c3681y.f19771d;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = edgeEffect.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = c3681y.f19772e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished = edgeEffect2.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect3 = c3681y.f19773f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished = edgeEffect3.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect4 = c3681y.f19774g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished = edgeEffect4.isFinished() || zIsFinished;
        }
        if (zIsFinished) {
            m10876g();
        }
    }

    @Override // p079d0.InterfaceC3684z0
    /* JADX INFO: renamed from: b */
    public final InterfaceC4519l mo10871b() {
        return this.f19636H;
    }

    @Override // p079d0.InterfaceC3684z0
    /* JADX INFO: renamed from: c */
    public final boolean mo10872c() {
        C3681y c3681y = this.f19638b;
        EdgeEffect edgeEffect = c3681y.f19771d;
        C3646h c3646h = C3646h.f19652a;
        if (edgeEffect != null && c3646h.m10882b(edgeEffect) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect2 = c3681y.f19772e;
        if (edgeEffect2 != null && c3646h.m10882b(edgeEffect2) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect3 = c3681y.f19773f;
        if (edgeEffect3 != null && c3646h.m10882b(edgeEffect3) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect4 = c3681y.f19774g;
        return (edgeEffect4 == null || c3646h.m10882b(edgeEffect4) == 0.0f) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:64:0x013a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x0146  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    @Override // p079d0.InterfaceC3684z0
    /* JADX INFO: renamed from: d */
    public final long mo10873d(long j11, int i11, C0960d c0960d) {
        float fM10877h;
        float fM10879j;
        boolean z9;
        boolean z11;
        boolean z12;
        boolean z13;
        if (C6521f.m14540e(this.f19642f)) {
            c0960d.getClass();
            C4104d1 c4104d1 = (C4104d1) c0960d.f4035c;
            return new C6518c(C4104d1.m11545a(c4104d1, c4104d1.f21032h, j11, c4104d1.f21031g)).f28596a;
        }
        boolean z14 = this.f19641e;
        boolean z15 = true;
        C3681y c3681y = this.f19638b;
        if (!z14) {
            if (C3681y.m10901g(c3681y.f19773f)) {
                m10878i(0L);
            }
            if (C3681y.m10901g(c3681y.f19774g)) {
                m10879j(0L);
            }
            if (C3681y.m10901g(c3681y.f19771d)) {
                m10880k(0L);
            }
            if (C3681y.m10901g(c3681y.f19772e)) {
                m10877h(0L);
            }
            this.f19641e = true;
        }
        if (C6518c.m14523e(j11) == 0.0f) {
            fM10877h = 0.0f;
        } else if (C3681y.m10901g(c3681y.f19771d)) {
            fM10877h = m10880k(j11);
            if (!C3681y.m10901g(c3681y.f19771d)) {
                c3681y.m10906e().onRelease();
            }
        } else if (C3681y.m10901g(c3681y.f19772e)) {
            fM10877h = m10877h(j11);
            if (!C3681y.m10901g(c3681y.f19772e)) {
                c3681y.m10903b().onRelease();
            }
        } else {
            fM10877h = 0.0f;
        }
        if (C6518c.m14522d(j11) == 0.0f) {
            fM10879j = 0.0f;
        } else if (C3681y.m10901g(c3681y.f19773f)) {
            fM10879j = m10878i(j11);
            if (!C3681y.m10901g(c3681y.f19773f)) {
                c3681y.m10904c().onRelease();
            }
        } else if (C3681y.m10901g(c3681y.f19774g)) {
            fM10879j = m10879j(j11);
            if (!C3681y.m10901g(c3681y.f19774g)) {
                c3681y.m10905d().onRelease();
            }
        } else {
            fM10879j = 0.0f;
        }
        long jM20526a = AbstractC11247pd.m20526a(fM10879j, fM10877h);
        if (!C6518c.m14520b(jM20526a, 0L)) {
            m10876g();
        }
        long jM14525g = C6518c.m14525g(j11, jM20526a);
        c0960d.getClass();
        C4104d1 c4104d2 = (C4104d1) c0960d.f4035c;
        long j12 = new C6518c(C4104d1.m11545a(c4104d2, c4104d2.f21032h, jM14525g, c4104d2.f21031g)).f28596a;
        long jM14525g2 = C6518c.m14525g(jM14525g, j12);
        if (i11 != 1) {
            z9 = false;
        } else {
            if (C6518c.m14522d(jM14525g2) > 0.5f) {
                m10878i(jM14525g2);
            } else {
                if (C6518c.m14522d(jM14525g2) < -0.5f) {
                    m10879j(jM14525g2);
                } else {
                    z12 = false;
                }
                if (C6518c.m14523e(jM14525g2) > 0.5f) {
                    m10880k(jM14525g2);
                } else {
                    if (C6518c.m14523e(jM14525g2) < -0.5f) {
                        m10877h(jM14525g2);
                    } else {
                        z13 = false;
                    }
                    if (!z12 || z13) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                }
                z13 = true;
                if (z12) {
                }
                z9 = true;
            }
            z12 = true;
            if (C6518c.m14523e(jM14525g2) > 0.5f) {
                m10880k(jM14525g2);
            } else {
                if (C6518c.m14523e(jM14525g2) < -0.5f) {
                    m10877h(jM14525g2);
                } else {
                    z13 = false;
                }
                if (z12) {
                }
                z9 = true;
            }
            z13 = true;
            if (z12) {
            }
            z9 = true;
        }
        if (!C3681y.m10900f(c3681y.f19773f) || C6518c.m14522d(j11) >= 0.0f) {
            z11 = false;
        } else {
            EdgeEffect edgeEffectM10904c = c3681y.m10904c();
            C6518c.m14522d(j11);
            edgeEffectM10904c.onRelease();
            z11 = !C3681y.m10900f(c3681y.f19773f);
        }
        if (C3681y.m10900f(c3681y.f19774g) && C6518c.m14522d(j11) > 0.0f) {
            EdgeEffect edgeEffectM10905d = c3681y.m10905d();
            C6518c.m14522d(j11);
            edgeEffectM10905d.onRelease();
            z11 = z11 || !C3681y.m10900f(c3681y.f19774g);
        }
        if (C3681y.m10900f(c3681y.f19771d) && C6518c.m14523e(j11) < 0.0f) {
            EdgeEffect edgeEffectM10906e = c3681y.m10906e();
            C6518c.m14523e(j11);
            edgeEffectM10906e.onRelease();
            z11 = z11 || !C3681y.m10900f(c3681y.f19771d);
        }
        if (C3681y.m10900f(c3681y.f19772e) && C6518c.m14523e(j11) > 0.0f) {
            EdgeEffect edgeEffectM10903b = c3681y.m10903b();
            C6518c.m14523e(j11);
            edgeEffectM10903b.onRelease();
            z11 = z11 || !C3681y.m10900f(c3681y.f19772e);
        }
        if (!z11 && !z9) {
            z15 = false;
        }
        if (z15) {
            m10876g();
        }
        return C6518c.m14526h(jM20526a, j12);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x012d, code lost:
    
        if (r4 == r6) goto L51;
     */
    @Override // p079d0.InterfaceC3684z0
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10874e(long j11, C4101c1 c4101c1, Continuation continuation) {
        C3637e c3637e;
        float fM19985b;
        float fM19986c;
        long jM19987d;
        C3643g c3643g = this;
        if (continuation instanceof C3637e) {
            c3637e = (C3637e) continuation;
            int i11 = c3637e.f19610L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3637e.f19610L = i11 - Integer.MIN_VALUE;
            } else {
                c3637e = new C3637e(c3643g, (AbstractC9529c) continuation);
            }
        } else {
            c3637e = new C3637e(c3643g, (AbstractC9529c) continuation);
        }
        Object objInvokeSuspend = c3637e.f19613s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3637e.f19610L;
        Unit unit = Unit.f28134a;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objInvokeSuspend);
            if (C6521f.m14540e(c3643g.f19642f)) {
                c3637e.f19610L = 1;
                c4101c1.getClass();
                C4101c1 c4101c2 = new C4101c1(c4101c1.f21018H, c3637e);
                c4101c2.f21021s = j11;
                if (c4101c2.invokeSuspend(unit) != enumC9174a) {
                    return unit;
                }
            } else {
                float fM19985b2 = C10653n.m19985b(j11);
                C3681y c3681y = c3643g.f19638b;
                if (fM19985b2 > 0.0f && C3681y.m10901g(c3681y.f19773f)) {
                    c3681y.m10904c().onAbsorb(AbstractC4040a.m11465b(C10653n.m19985b(j11)));
                    fM19985b = C10653n.m19985b(j11);
                } else if (C10653n.m19985b(j11) >= 0.0f || !C3681y.m10901g(c3681y.f19774g)) {
                    fM19985b = 0.0f;
                } else {
                    c3681y.m10905d().onAbsorb(-AbstractC4040a.m11465b(C10653n.m19985b(j11)));
                    fM19985b = C10653n.m19985b(j11);
                }
                if (C10653n.m19986c(j11) > 0.0f && C3681y.m10901g(c3681y.f19771d)) {
                    c3681y.m10906e().onAbsorb(AbstractC4040a.m11465b(C10653n.m19986c(j11)));
                    fM19986c = C10653n.m19986c(j11);
                } else if (C10653n.m19986c(j11) >= 0.0f || !C3681y.m10901g(c3681y.f19772e)) {
                    fM19986c = 0.0f;
                } else {
                    c3681y.m10903b().onAbsorb(-AbstractC4040a.m11465b(C10653n.m19986c(j11)));
                    fM19986c = C10653n.m19986c(j11);
                }
                long jM21957a = AbstractC12450ia.m21957a(fM19985b, fM19986c);
                if (jM21957a != 0) {
                    c3643g.m10876g();
                }
                jM19987d = C10653n.m19987d(j11, jM21957a);
                c3637e.f19611e = c3643g;
                c3637e.f19612f = jM19987d;
                c3637e.f19610L = 2;
                c4101c1.getClass();
                C4101c1 c4101c3 = new C4101c1(c4101c1.f21018H, c3637e);
                c4101c3.f21021s = jM19987d;
                objInvokeSuspend = c4101c3.invokeSuspend(unit);
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            AbstractC11267qe.m20542b(objInvokeSuspend);
            return unit;
        }
        if (i12 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        long j12 = c3637e.f19612f;
        C3643g c3643g2 = c3637e.f19611e;
        AbstractC11267qe.m20542b(objInvokeSuspend);
        c3643g = c3643g2;
        jM19987d = j12;
        long jM19987d2 = C10653n.m19987d(jM19987d, ((C10653n) objInvokeSuspend).f42534a);
        c3643g.f19641e = false;
        C3681y c3681y2 = c3643g.f19638b;
        if (C10653n.m19985b(jM19987d2) > 0.0f) {
            c3681y2.m10904c().onAbsorb(AbstractC4040a.m11465b(C10653n.m19985b(jM19987d2)));
        } else if (C10653n.m19985b(jM19987d2) < 0.0f) {
            c3681y2.m10905d().onAbsorb(-AbstractC4040a.m11465b(C10653n.m19985b(jM19987d2)));
        }
        if (C10653n.m19986c(jM19987d2) > 0.0f) {
            c3681y2.m10906e().onAbsorb(AbstractC4040a.m11465b(C10653n.m19986c(jM19987d2)));
        } else if (C10653n.m19986c(jM19987d2) < 0.0f) {
            c3681y2.m10903b().onAbsorb(-AbstractC4040a.m11465b(C10653n.m19986c(jM19987d2)));
        }
        if (jM19987d2 != 0) {
            c3643g.m10876g();
        }
        c3643g.m10870a();
        return unit;
    }

    /* JADX INFO: renamed from: f */
    public final long m10875f() {
        C6518c c6518c = this.f19637a;
        long jM20562b = c6518c != null ? c6518c.f28596a : AbstractC11304sd.m20562b(this.f19642f);
        return AbstractC11247pd.m20526a(C6518c.m14522d(jM20562b) / C6521f.m14539d(this.f19642f), C6518c.m14523e(jM20562b) / C6521f.m14537b(this.f19642f));
    }

    /* JADX INFO: renamed from: g */
    public final void m10876g() {
        if (this.f19640d) {
            this.f19639c.setValue(Unit.f28134a);
        }
    }

    /* JADX INFO: renamed from: h */
    public final float m10877h(long j11) {
        float fM14522d = C6518c.m14522d(m10875f());
        float fM14523e = C6518c.m14523e(j11) / C6521f.m14537b(this.f19642f);
        EdgeEffect edgeEffectM10903b = this.f19638b.m10903b();
        float f11 = 1 - fM14522d;
        C3646h c3646h = C3646h.f19652a;
        return c3646h.m10882b(edgeEffectM10903b) == 0.0f ? C6521f.m14537b(this.f19642f) * (-c3646h.m10883c(edgeEffectM10903b, -fM14523e, f11)) : C6518c.m14523e(j11);
    }

    /* JADX INFO: renamed from: i */
    public final float m10878i(long j11) {
        float fM14523e = C6518c.m14523e(m10875f());
        float fM14522d = C6518c.m14522d(j11) / C6521f.m14539d(this.f19642f);
        EdgeEffect edgeEffectM10904c = this.f19638b.m10904c();
        float f11 = 1 - fM14523e;
        C3646h c3646h = C3646h.f19652a;
        return c3646h.m10882b(edgeEffectM10904c) == 0.0f ? C6521f.m14539d(this.f19642f) * c3646h.m10883c(edgeEffectM10904c, fM14522d, f11) : C6518c.m14522d(j11);
    }

    /* JADX INFO: renamed from: j */
    public final float m10879j(long j11) {
        float fM14523e = C6518c.m14523e(m10875f());
        float fM14522d = C6518c.m14522d(j11) / C6521f.m14539d(this.f19642f);
        EdgeEffect edgeEffectM10905d = this.f19638b.m10905d();
        C3646h c3646h = C3646h.f19652a;
        return c3646h.m10882b(edgeEffectM10905d) == 0.0f ? C6521f.m14539d(this.f19642f) * (-c3646h.m10883c(edgeEffectM10905d, -fM14522d, fM14523e)) : C6518c.m14522d(j11);
    }

    /* JADX INFO: renamed from: k */
    public final float m10880k(long j11) {
        float fM14522d = C6518c.m14522d(m10875f());
        float fM14523e = C6518c.m14523e(j11) / C6521f.m14537b(this.f19642f);
        EdgeEffect edgeEffectM10906e = this.f19638b.m10906e();
        C3646h c3646h = C3646h.f19652a;
        return c3646h.m10882b(edgeEffectM10906e) == 0.0f ? C6521f.m14537b(this.f19642f) * c3646h.m10883c(edgeEffectM10906e, fM14523e, fM14522d) : C6518c.m14523e(j11);
    }
}
