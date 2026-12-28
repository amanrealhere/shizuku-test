package p291ln;

import com.google.protobuf.AbstractC1752a;
import com.google.protobuf.AbstractC1777c;
import com.google.protobuf.AbstractC1789d;
import com.google.protobuf.AbstractC1952q6;
import com.google.protobuf.AbstractC1957r;
import com.google.protobuf.C1757a4;
import com.google.protobuf.C1760a7;
import com.google.protobuf.C1776ba;
import com.google.protobuf.C1795d5;
import com.google.protobuf.C1859i9;
import com.google.protobuf.C1878k4;
import com.google.protobuf.C1964r6;
import com.google.protobuf.InterfaceC1858i8;
import com.google.protobuf.InterfaceC1870j8;
import com.samsung.scs.vision.ScsVisionRequest;
import java.io.Serializable;

/* JADX INFO: renamed from: ln.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6752b0 extends AbstractC1952q6 {

    /* JADX INFO: renamed from: H */
    public Serializable f29376H;

    /* JADX INFO: renamed from: L */
    public C1859i9 f29377L;

    /* JADX INFO: renamed from: M */
    public C1859i9 f29378M;

    /* JADX INFO: renamed from: Q */
    public C1859i9 f29379Q;

    /* JADX INFO: renamed from: V1 */
    public C1859i9 f29380V1;

    /* JADX INFO: renamed from: X */
    public C1859i9 f29381X;

    /* JADX INFO: renamed from: Y */
    public C1859i9 f29382Y;

    /* JADX INFO: renamed from: Z */
    public C1859i9 f29383Z;

    /* JADX INFO: renamed from: s */
    public int f29384s;

    public C6752b0() {
        super(null);
        this.f29384s = 0;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m14879A0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 10) {
                            abstractC1957r.mo4385v(m14883t0().m4135d(), c1795d5);
                            this.f29384s = 1;
                        } else if (iMo4358D == 18) {
                            abstractC1957r.mo4385v(m14888y0().m4135d(), c1795d5);
                            this.f29384s = 2;
                        } else if (iMo4358D == 24) {
                            this.f29376H = Boolean.valueOf(abstractC1957r.mo4374k());
                            this.f29384s = 3;
                        } else if (iMo4358D == 34) {
                            abstractC1957r.mo4385v(m14885v0().m4135d(), c1795d5);
                            this.f29384s = 4;
                        } else if (iMo4358D == 42) {
                            abstractC1957r.mo4385v(m14884u0().m4135d(), c1795d5);
                            this.f29384s = 5;
                        } else if (iMo4358D == 50) {
                            abstractC1957r.mo4385v(m14882s0().m4135d(), c1795d5);
                            this.f29384s = 6;
                        } else if (iMo4358D == 82) {
                            abstractC1957r.mo4385v(m14886w0().m4135d(), c1795d5);
                            this.f29384s = 10;
                        } else if (iMo4358D == 90) {
                            abstractC1957r.mo4385v(m14887x0().m4135d(), c1795d5);
                            this.f29384s = 11;
                        } else if (!m4667g0(abstractC1957r, c1795d5, iMo4358D)) {
                        }
                    }
                    z9 = true;
                } catch (C1760a7 e2) {
                    throw e2.m3919i();
                }
            } catch (Throwable th2) {
                m4634Z();
                throw th2;
            }
        }
        m4634Z();
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof ScsVisionRequest) {
            m14889z0((ScsVisionRequest) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m14879A0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m14879A0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof ScsVisionRequest) {
            m14889z0((ScsVisionRequest) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5, com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: L */
    public final AbstractC1752a mo3865L(C1776ba c1776ba) {
        super.mo3865L(c1776ba);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1952q6, com.google.protobuf.AbstractC1999u5, com.google.protobuf.AbstractC1987t5, com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: O */
    public final AbstractC1752a mo4498h0(C1878k4 c1878k4, Object obj) {
        super.mo3867O(c1878k4, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5, com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3869Q(C1776ba c1776ba) {
        this.f8109d = c1776ba;
        m4634Z();
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return ScsVisionRequest.f18795s;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        return true;
    }

    @Override // com.google.protobuf.AbstractC1952q6, com.google.protobuf.AbstractC1987t5
    public final Object clone() {
        return (C6752b0) super.clone();
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC6788y.f29517a;
    }

    @Override // com.google.protobuf.AbstractC1952q6
    /* JADX INFO: renamed from: j0 */
    public final AbstractC1952q6 mo3873w(C1878k4 c1878k4, Object obj) {
        super.mo3873w(c1878k4, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1952q6
    /* JADX INFO: renamed from: k0 */
    public final AbstractC1952q6 clone() {
        return (C6752b0) super.clone();
    }

    @Override // com.google.protobuf.AbstractC1952q6
    /* JADX INFO: renamed from: m0 */
    public final C1964r6 mo3889V() {
        C1964r6 c1964r6 = AbstractC6788y.f29518b;
        c1964r6.m4560d(ScsVisionRequest.class, C6752b0.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.AbstractC1952q6
    /* JADX INFO: renamed from: n0 */
    public final AbstractC1952q6 mo3865L(C1776ba c1776ba) {
        super.mo3865L(c1776ba);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1952q6
    /* JADX INFO: renamed from: o0 */
    public final AbstractC1952q6 mo3867O(C1878k4 c1878k4, Object obj) {
        super.mo3867O(c1878k4, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1952q6
    /* JADX INFO: renamed from: p0 */
    public final AbstractC1952q6 mo3869Q(C1776ba c1776ba) {
        this.f8109d = c1776ba;
        m4634Z();
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public final ScsVisionRequest mo3874z() {
        ScsVisionRequest scsVisionRequestMo3894t = mo3894t();
        if (scsVisionRequestMo3894t.mo3882b()) {
            return scsVisionRequestMo3894t;
        }
        throw AbstractC1752a.m3854N(scsVisionRequestMo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public final ScsVisionRequest mo3894t() {
        C1859i9 c1859i9;
        C1859i9 c1859i10;
        C1859i9 c1859i11;
        C1859i9 c1859i12;
        C1859i9 c1859i13;
        C1859i9 c1859i14;
        C1859i9 c1859i15;
        ScsVisionRequest scsVisionRequest = new ScsVisionRequest(this);
        scsVisionRequest.f18798f = (byte) -1;
        int i11 = this.f29384s;
        scsVisionRequest.f18796d = i11;
        scsVisionRequest.f18797e = this.f29376H;
        if (i11 == 1 && (c1859i15 = this.f29377L) != null) {
            scsVisionRequest.f18797e = c1859i15.m4133b();
        }
        if (this.f29384s == 2 && (c1859i14 = this.f29378M) != null) {
            scsVisionRequest.f18797e = c1859i14.m4133b();
        }
        if (this.f29384s == 4 && (c1859i13 = this.f29379Q) != null) {
            scsVisionRequest.f18797e = c1859i13.m4133b();
        }
        if (this.f29384s == 5 && (c1859i12 = this.f29381X) != null) {
            scsVisionRequest.f18797e = c1859i12.m4133b();
        }
        if (this.f29384s == 6 && (c1859i11 = this.f29382Y) != null) {
            scsVisionRequest.f18797e = c1859i11.m4133b();
        }
        if (this.f29384s == 10 && (c1859i10 = this.f29383Z) != null) {
            scsVisionRequest.f18797e = c1859i10.m4133b();
        }
        if (this.f29384s == 11 && (c1859i9 = this.f29380V1) != null) {
            scsVisionRequest.f18797e = c1859i9.m4133b();
        }
        m4633Y();
        return scsVisionRequest;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m14879A0(abstractC1957r, c1795d5);
        return this;
    }

    /* JADX INFO: renamed from: s0 */
    public final C1859i9 m14882s0() {
        if (this.f29382Y == null) {
            if (this.f29384s != 6) {
                this.f29376H = C6759f.f29396Q;
            }
            this.f29382Y = new C1859i9((AbstractC1777c) this.f29376H, m4501l0(), this.f8108c);
            this.f29376H = null;
        }
        this.f29384s = 6;
        m4634Z();
        return this.f29382Y;
    }

    /* JADX INFO: renamed from: t0 */
    public final C1859i9 m14883t0() {
        if (this.f29377L == null) {
            if (this.f29384s != 1) {
                this.f29376H = C6765i.f29436M;
            }
            this.f29377L = new C1859i9((AbstractC1777c) this.f29376H, m4501l0(), this.f8108c);
            this.f29376H = null;
        }
        this.f29384s = 1;
        m4634Z();
        return this.f29377L;
    }

    /* JADX INFO: renamed from: u0 */
    public final C1859i9 m14884u0() {
        if (this.f29381X == null) {
            if (this.f29384s != 5) {
                this.f29376H = C6777o.f29480H;
            }
            this.f29381X = new C1859i9((AbstractC1777c) this.f29376H, m4501l0(), this.f8108c);
            this.f29376H = null;
        }
        this.f29384s = 5;
        m4634Z();
        return this.f29381X;
    }

    /* JADX INFO: renamed from: v0 */
    public final C1859i9 m14885v0() {
        if (this.f29379Q == null) {
            if (this.f29384s != 4) {
                this.f29376H = C6786w.f29506Q;
            }
            this.f29379Q = new C1859i9((AbstractC1777c) this.f29376H, m4501l0(), this.f8108c);
            this.f29376H = null;
        }
        this.f29384s = 4;
        m4634Z();
        return this.f29379Q;
    }

    @Override // com.google.protobuf.AbstractC1952q6, com.google.protobuf.AbstractC1999u5, com.google.protobuf.AbstractC1987t5, com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: w */
    public final AbstractC1752a mo3873w(C1878k4 c1878k4, Object obj) {
        super.mo3873w(c1878k4, obj);
        return this;
    }

    /* JADX INFO: renamed from: w0 */
    public final C1859i9 m14886w0() {
        if (this.f29383Z == null) {
            if (this.f29384s != 10) {
                this.f29376H = C6764h0.f29425Y;
            }
            this.f29383Z = new C1859i9((AbstractC1777c) this.f29376H, m4501l0(), this.f8108c);
            this.f29376H = null;
        }
        this.f29384s = 10;
        m4634Z();
        return this.f29383Z;
    }

    /* JADX INFO: renamed from: x0 */
    public final C1859i9 m14887x0() {
        if (this.f29380V1 == null) {
            if (this.f29384s != 11) {
                this.f29376H = C6772l0.f29461X;
            }
            this.f29380V1 = new C1859i9((AbstractC1777c) this.f29376H, m4501l0(), this.f8108c);
            this.f29376H = null;
        }
        this.f29384s = 11;
        m4634Z();
        return this.f29380V1;
    }

    /* JADX INFO: renamed from: y0 */
    public final C1859i9 m14888y0() {
        if (this.f29378M == null) {
            if (this.f29384s != 2) {
                this.f29376H = C6778o0.f29486L;
            }
            this.f29378M = new C1859i9((AbstractC1777c) this.f29376H, m4501l0(), this.f8108c);
            this.f29376H = null;
        }
        this.f29384s = 2;
        m4634Z();
        return this.f29378M;
    }

    /* JADX INFO: renamed from: z0 */
    public final void m14889z0(ScsVisionRequest scsVisionRequest) {
        Serializable serializable;
        C6765i c6765i;
        Serializable serializable2;
        C6778o0 c6778o0;
        Serializable serializable3;
        C6786w c6786w;
        Serializable serializable4;
        C6777o c6777o;
        Serializable serializable5;
        C6759f c6759f;
        Serializable serializable6;
        C6764h0 c6764h0;
        Serializable serializable7;
        C6772l0 c6772l0;
        if (scsVisionRequest == ScsVisionRequest.f18795s) {
            return;
        }
        switch (AbstractC6750a0.f29368a[scsVisionRequest.m10029Y().ordinal()]) {
            case 1:
                C6765i c6765iM10024T = scsVisionRequest.m10024T();
                C1859i9 c1859i9 = this.f29377L;
                if (c1859i9 == null) {
                    if (this.f29384s != 1 || (serializable = this.f29376H) == (c6765i = C6765i.f29436M)) {
                        this.f29376H = c6765iM10024T;
                    } else {
                        C6763h c6763hMo3883d = c6765i.mo3883d();
                        c6763hMo3883d.m14917t0((C6765i) serializable);
                        c6763hMo3883d.m14917t0(c6765iM10024T);
                        this.f29376H = c6763hMo3883d.mo3894t();
                    }
                    m4634Z();
                } else if (this.f29384s == 1) {
                    c1859i9.m4139h(c6765iM10024T);
                } else {
                    c1859i9.m4142k(c6765iM10024T);
                }
                this.f29384s = 1;
                break;
            case 2:
                C6778o0 c6778o0M10030Z = scsVisionRequest.m10030Z();
                C1859i9 c1859i10 = this.f29378M;
                if (c1859i10 == null) {
                    if (this.f29384s != 2 || (serializable2 = this.f29376H) == (c6778o0 = C6778o0.f29486L)) {
                        this.f29376H = c6778o0M10030Z;
                    } else {
                        C6776n0 c6776n0Mo3883d = c6778o0.mo3883d();
                        c6776n0Mo3883d.m14957s0((C6778o0) serializable2);
                        c6776n0Mo3883d.m14957s0(c6778o0M10030Z);
                        this.f29376H = c6776n0Mo3883d.mo3894t();
                    }
                    m4634Z();
                } else if (this.f29384s == 2) {
                    c1859i10.m4139h(c6778o0M10030Z);
                } else {
                    c1859i10.m4142k(c6778o0M10030Z);
                }
                this.f29384s = 2;
                break;
            case 3:
                C6786w c6786wM10026V = scsVisionRequest.m10026V();
                C1859i9 c1859i11 = this.f29379Q;
                if (c1859i11 == null) {
                    if (this.f29384s != 4 || (serializable3 = this.f29376H) == (c6786w = C6786w.f29506Q)) {
                        this.f29376H = c6786wM10026V;
                    } else {
                        C6785v c6785vMo3883d = c6786w.mo3883d();
                        c6785vMo3883d.m14972s0((C6786w) serializable3);
                        c6785vMo3883d.m14972s0(c6786wM10026V);
                        this.f29376H = c6785vMo3883d.mo3894t();
                    }
                    m4634Z();
                } else if (this.f29384s == 4) {
                    c1859i11.m4139h(c6786wM10026V);
                } else {
                    c1859i11.m4142k(c6786wM10026V);
                }
                this.f29384s = 4;
                break;
            case 4:
                C6777o c6777oM10025U = scsVisionRequest.m10025U();
                C1859i9 c1859i12 = this.f29381X;
                if (c1859i12 == null) {
                    if (this.f29384s != 5 || (serializable4 = this.f29376H) == (c6777o = C6777o.f29480H)) {
                        this.f29376H = c6777oM10025U;
                    } else {
                        C6775n c6775nMo3883d = c6777o.mo3883d();
                        c6775nMo3883d.m14953s0((C6777o) serializable4);
                        c6775nMo3883d.m14953s0(c6777oM10025U);
                        this.f29376H = c6775nMo3883d.mo3894t();
                    }
                    m4634Z();
                } else if (this.f29384s == 5) {
                    c1859i12.m4139h(c6777oM10025U);
                } else {
                    c1859i12.m4142k(c6777oM10025U);
                }
                this.f29384s = 5;
                break;
            case 5:
                C6759f c6759fM10023S = scsVisionRequest.m10023S();
                C1859i9 c1859i13 = this.f29382Y;
                if (c1859i13 == null) {
                    if (this.f29384s != 6 || (serializable5 = this.f29376H) == (c6759f = C6759f.f29396Q)) {
                        this.f29376H = c6759fM10023S;
                    } else {
                        C6757e c6757eMo3883d = c6759f.mo3883d();
                        c6757eMo3883d.m14893t0((C6759f) serializable5);
                        c6757eMo3883d.m14893t0(c6759fM10023S);
                        this.f29376H = c6757eMo3883d.mo3894t();
                    }
                    m4634Z();
                } else if (this.f29384s == 6) {
                    c1859i13.m4139h(c6759fM10023S);
                } else {
                    c1859i13.m4142k(c6759fM10023S);
                }
                this.f29384s = 6;
                break;
            case 6:
                C6764h0 c6764h0M10027W = scsVisionRequest.m10027W();
                C1859i9 c1859i14 = this.f29383Z;
                if (c1859i14 == null) {
                    if (this.f29384s != 10 || (serializable6 = this.f29376H) == (c6764h0 = C6764h0.f29425Y)) {
                        this.f29376H = c6764h0M10027W;
                    } else {
                        C6762g0 c6762g0Mo3883d = c6764h0.mo3883d();
                        c6762g0Mo3883d.m14912w0((C6764h0) serializable6);
                        c6762g0Mo3883d.m14912w0(c6764h0M10027W);
                        this.f29376H = c6762g0Mo3883d.mo3894t();
                    }
                    m4634Z();
                } else if (this.f29384s == 10) {
                    c1859i14.m4139h(c6764h0M10027W);
                } else {
                    c1859i14.m4142k(c6764h0M10027W);
                }
                this.f29384s = 10;
                break;
            case 7:
                C6772l0 c6772l0M10028X = scsVisionRequest.m10028X();
                C1859i9 c1859i15 = this.f29380V1;
                if (c1859i15 == null) {
                    if (this.f29384s != 11 || (serializable7 = this.f29376H) == (c6772l0 = C6772l0.f29461X)) {
                        this.f29376H = c6772l0M10028X;
                    } else {
                        C6770k0 c6770k0Mo3883d = c6772l0.mo3883d();
                        c6770k0Mo3883d.m14941t0((C6772l0) serializable7);
                        c6770k0Mo3883d.m14941t0(c6772l0M10028X);
                        this.f29376H = c6770k0Mo3883d.mo3894t();
                    }
                    m4634Z();
                } else if (this.f29384s == 11) {
                    c1859i15.m4139h(c6772l0M10028X);
                } else {
                    c1859i15.m4142k(c6772l0M10028X);
                }
                this.f29384s = 11;
                break;
            case 8:
                boolean zM10022R = scsVisionRequest.m10022R();
                this.f29384s = 3;
                this.f29376H = Boolean.valueOf(zM10022R);
                m4634Z();
                break;
        }
        super.mo3865L(scsVisionRequest.f7740b);
        m4634Z();
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return ScsVisionRequest.f18795s;
    }
}
