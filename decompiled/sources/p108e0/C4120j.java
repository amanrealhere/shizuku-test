package p108e0;

import a10.C0009b;
import androidx.fragment.app.C0436e0;
import androidx.lifecycle.C0550m0;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineStart;
import p003a2.InterfaceC0052r;
import p021ay.AbstractC0878d0;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p042c2.InterfaceC1444l;
import p042c2.InterfaceC1480x;
import p135f1.AbstractC4518k;
import p274l1.C6518c;
import p274l1.C6519d;
import p274l1.C6521f;
import p492v0.C10629d;
import p494v2.C10648i;
import p522w9.AbstractC11247pd;
import p522w9.AbstractC11304sd;
import p578y9.AbstractC12396fa;

/* JADX INFO: renamed from: e0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C4120j extends AbstractC4518k implements InterfaceC1480x, InterfaceC1444l {

    /* JADX INFO: renamed from: V1 */
    public final C4104d1 f21083V1;

    /* JADX INFO: renamed from: Z */
    public EnumC4118i0 f21084Z;

    /* JADX INFO: renamed from: h2 */
    public boolean f21085h2;

    /* JADX INFO: renamed from: j2 */
    public InterfaceC0052r f21087j2;

    /* JADX INFO: renamed from: k2 */
    public C6519d f21088k2;

    /* JADX INFO: renamed from: l2 */
    public boolean f21089l2;

    /* JADX INFO: renamed from: n2 */
    public boolean f21091n2;

    /* JADX INFO: renamed from: i2 */
    public final C0009b f21086i2 = new C0009b(10);

    /* JADX INFO: renamed from: m2 */
    public long f21090m2 = 0;

    public C4120j(EnumC4118i0 enumC4118i0, C4104d1 c4104d1, boolean z9) {
        this.f21084Z = enumC4118i0;
        this.f21083V1 = c4104d1;
        this.f21085h2 = z9;
    }

    /* JADX INFO: renamed from: v0 */
    public static final float m11552v0(C4120j c4120j, InterfaceC4102d interfaceC4102d) {
        C6519d c6519d;
        int iCompare;
        if (C10648i.m19975a(c4120j.f21090m2, 0L)) {
            return 0.0f;
        }
        C10629d c10629d = (C10629d) c4120j.f21086i2.f33b;
        int i11 = c10629d.f42457c;
        if (i11 > 0) {
            int i12 = i11 - 1;
            Object[] objArr = c10629d.f42455a;
            c6519d = null;
            do {
                C6519d c6519d2 = (C6519d) ((C4114h) objArr[i12]).f21067a.invoke();
                if (c6519d2 != null) {
                    long jM20561a = AbstractC11304sd.m20561a(c6519d2.m14531c(), c6519d2.m14530b());
                    long jM21910b = AbstractC12396fa.m21910b(c4120j.f21090m2);
                    int i13 = AbstractC4117i.f21075a[c4120j.f21084Z.ordinal()];
                    if (i13 == 1) {
                        iCompare = Float.compare(C6521f.m14537b(jM20561a), C6521f.m14537b(jM21910b));
                    } else {
                        if (i13 != 2) {
                            throw new C0436e0(7);
                        }
                        iCompare = Float.compare(C6521f.m14539d(jM20561a), C6521f.m14539d(jM21910b));
                    }
                    if (iCompare > 0) {
                        if (c6519d != null) {
                            break;
                        }
                        c6519d = c6519d2;
                        break;
                    }
                    c6519d = c6519d2;
                    i12--;
                } else {
                    i12--;
                }
            } while (i12 >= 0);
        } else {
            c6519d = null;
        }
        if (c6519d == null) {
            C6519d c6519dM11553w0 = c4120j.f21089l2 ? c4120j.m11553w0() : null;
            if (c6519dM11553w0 == null) {
                return 0.0f;
            }
            c6519d = c6519dM11553w0;
        }
        long jM21910b2 = AbstractC12396fa.m21910b(c4120j.f21090m2);
        int i14 = AbstractC4117i.f21075a[c4120j.f21084Z.ordinal()];
        if (i14 == 1) {
            float f11 = c6519d.f28599b;
            return interfaceC4102d.mo11542a(f11, c6519d.f28601d - f11, C6521f.m14537b(jM21910b2));
        }
        if (i14 != 2) {
            throw new C0436e0(7);
        }
        float f12 = c6519d.f28598a;
        return interfaceC4102d.mo11542a(f12, c6519d.f28600c - f12, C6521f.m14539d(jM21910b2));
    }

    @Override // p042c2.InterfaceC1480x
    /* JADX INFO: renamed from: i */
    public final void mo113i(long j11) {
        int iM14279g;
        C6519d c6519dM11553w0;
        long j12 = this.f21090m2;
        this.f21090m2 = j11;
        int i11 = AbstractC4117i.f21075a[this.f21084Z.ordinal()];
        if (i11 == 1) {
            iM14279g = AbstractC6405j.m14279g((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white), (int) (SeslTokenColorPrimitives.basic_token_gray_white & j12));
        } else {
            if (i11 != 2) {
                throw new C0436e0(7);
            }
            iM14279g = AbstractC6405j.m14279g((int) (j11 >> 32), (int) (j12 >> 32));
        }
        if (iM14279g < 0 && (c6519dM11553w0 = m11553w0()) != null) {
            C6519d c6519d = this.f21088k2;
            if (c6519d == null) {
                c6519d = c6519dM11553w0;
            }
            if (!this.f21091n2 && !this.f21089l2 && m11554x0(c6519d, j12) && !m11554x0(c6519dM11553w0, j11)) {
                this.f21089l2 = true;
                m11555y0();
            }
            this.f21088k2 = c6519dM11553w0;
        }
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: k0 */
    public final boolean mo114k0() {
        return false;
    }

    /* JADX INFO: renamed from: w0 */
    public final C6519d m11553w0() {
        if (this.f22173Y) {
            AbstractC1440j1 abstractC1440j1M3136u = AbstractC1426f.m3136u(this);
            InterfaceC0052r interfaceC0052r = this.f21087j2;
            if (interfaceC0052r != null) {
                if (!interfaceC0052r.mo87q()) {
                    interfaceC0052r = null;
                }
                if (interfaceC0052r != null) {
                    return abstractC1440j1M3136u.mo86f(interfaceC0052r, false);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m11554x0(C6519d c6519d, long j11) {
        long jM11556z0 = m11556z0(c6519d, j11);
        return Math.abs(C6518c.m14522d(jM11556z0)) <= 0.5f && Math.abs(C6518c.m14523e(jM11556z0)) <= 0.5f;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m11555y0() {
        InterfaceC4102d interfaceC4102d = (InterfaceC4102d) AbstractC1426f.m3124i(this, AbstractC4111g.f21059a);
        if (this.f21091n2) {
            throw new IllegalStateException("launchAnimation called when previous animation was running");
        }
        AbstractC0878d0.m2345C(m11933j0(), null, CoroutineStart.UNDISPATCHED, new C0550m0(this, new C4143q1(interfaceC4102d.mo11543b()), interfaceC4102d, (Continuation) null, 6), 1);
    }

    /* JADX INFO: renamed from: z0 */
    public final long m11556z0(C6519d c6519d, long j11) {
        long jM21910b = AbstractC12396fa.m21910b(j11);
        int i11 = AbstractC4117i.f21075a[this.f21084Z.ordinal()];
        if (i11 == 1) {
            InterfaceC4102d interfaceC4102d = (InterfaceC4102d) AbstractC1426f.m3124i(this, AbstractC4111g.f21059a);
            float f11 = c6519d.f28599b;
            return AbstractC11247pd.m20526a(0.0f, interfaceC4102d.mo11542a(f11, c6519d.f28601d - f11, C6521f.m14537b(jM21910b)));
        }
        if (i11 != 2) {
            throw new C0436e0(7);
        }
        InterfaceC4102d interfaceC4102d2 = (InterfaceC4102d) AbstractC1426f.m3124i(this, AbstractC4111g.f21059a);
        float f12 = c6519d.f28598a;
        return AbstractC11247pd.m20526a(interfaceC4102d2.mo11542a(f12, c6519d.f28600c - f12, C6521f.m14539d(jM21910b)), 0.0f);
    }
}
