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
import com.samsung.scs.vision.DataResponse;
import com.samsung.scs.vision.ScsVisionResponse;

/* JADX INFO: renamed from: ln.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6758e0 extends AbstractC1952q6 {

    /* JADX INFO: renamed from: H */
    public DataResponse f29393H;

    /* JADX INFO: renamed from: L */
    public C1859i9 f29394L;

    /* JADX INFO: renamed from: s */
    public int f29395s;

    public C6758e0() {
        super(null);
        ScsVisionResponse scsVisionResponse = ScsVisionResponse.f18800s;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof ScsVisionResponse) {
            m14897s0((ScsVisionResponse) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m14898t0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m14898t0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof ScsVisionResponse) {
            m14897s0((ScsVisionResponse) abstractC1777c);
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
        return ScsVisionResponse.f18800s;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        return true;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        ScsVisionResponse scsVisionResponseMo3894t = mo3894t();
        if (scsVisionResponseMo3894t.mo3882b()) {
            return scsVisionResponseMo3894t;
        }
        throw AbstractC1752a.m3854N(scsVisionResponseMo3894t);
    }

    @Override // com.google.protobuf.AbstractC1952q6, com.google.protobuf.AbstractC1987t5
    public final Object clone() {
        return (C6758e0) super.clone();
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC6788y.f29523g;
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
        return (C6758e0) super.clone();
    }

    @Override // com.google.protobuf.AbstractC1952q6
    /* JADX INFO: renamed from: m0 */
    public final C1964r6 mo3889V() {
        C1964r6 c1964r6 = AbstractC6788y.f29524h;
        c1964r6.m4560d(ScsVisionResponse.class, C6758e0.class);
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

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public final ScsVisionResponse mo3894t() {
        ScsVisionResponse scsVisionResponse = new ScsVisionResponse(this);
        scsVisionResponse.f18803f = (byte) -1;
        int i11 = this.f29395s;
        if (i11 != 0) {
            int i12 = 1;
            if ((i11 & 1) != 0) {
                C1859i9 c1859i9 = this.f29394L;
                scsVisionResponse.f18802e = c1859i9 == null ? this.f29393H : (DataResponse) c1859i9.m4133b();
            } else {
                i12 = 0;
            }
            scsVisionResponse.f18801d |= i12;
        }
        m4633Y();
        return scsVisionResponse;
    }

    /* JADX INFO: renamed from: r0 */
    public final C1859i9 m14896r0() {
        DataResponse dataResponse;
        C1859i9 c1859i9 = this.f29394L;
        if (c1859i9 == null) {
            if (c1859i9 == null) {
                dataResponse = this.f29393H;
                if (dataResponse == null) {
                    dataResponse = DataResponse.f18778M;
                }
            } else {
                dataResponse = (DataResponse) c1859i9.m4137f();
            }
            this.f29394L = new C1859i9((AbstractC1777c) dataResponse, m4501l0(), this.f8108c);
            this.f29393H = null;
        }
        return this.f29394L;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m14898t0(abstractC1957r, c1795d5);
        return this;
    }

    /* JADX INFO: renamed from: s0 */
    public final void m14897s0(ScsVisionResponse scsVisionResponse) {
        DataResponse dataResponse;
        if (scsVisionResponse == ScsVisionResponse.f18800s) {
            return;
        }
        if ((scsVisionResponse.f18801d & 1) != 0) {
            DataResponse dataResponseM10032R = scsVisionResponse.m10032R();
            C1859i9 c1859i9 = this.f29394L;
            if (c1859i9 == null) {
                int i11 = this.f29395s;
                if ((i11 & 1) == 0 || (dataResponse = this.f29393H) == null || dataResponse == DataResponse.f18778M) {
                    this.f29393H = dataResponseM10032R;
                } else {
                    this.f29395s = i11 | 1;
                    m4634Z();
                    ((C6751b) m14896r0().m4135d()).m14877t0(dataResponseM10032R);
                }
            } else {
                c1859i9.m4139h(dataResponseM10032R);
            }
            if (this.f29393H != null) {
                this.f29395s |= 1;
                m4634Z();
            }
        }
        super.mo3865L(scsVisionResponse.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: t0 */
    public final void m14898t0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 10) {
                            abstractC1957r.mo4385v(m14896r0().m4135d(), c1795d5);
                            this.f29395s |= 1;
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

    @Override // com.google.protobuf.AbstractC1952q6, com.google.protobuf.AbstractC1999u5, com.google.protobuf.AbstractC1987t5, com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: w */
    public final AbstractC1752a mo3873w(C1878k4 c1878k4, Object obj) {
        super.mo3873w(c1878k4, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        ScsVisionResponse scsVisionResponseMo3894t = mo3894t();
        if (scsVisionResponseMo3894t.mo3882b()) {
            return scsVisionResponseMo3894t;
        }
        throw AbstractC1752a.m3854N(scsVisionResponseMo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return ScsVisionResponse.f18800s;
    }
}
