package p042c2;

import android.graphics.Paint;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.AbstractC0055s0;
import p003a2.C0040l;
import p081d2.C3790r;
import p135f1.AbstractC4518k;
import p299m1.AbstractC7044d0;
import p299m1.C7064p;
import p299m1.InterfaceC7062n;
import p364p1.C8100b;
import p403qr.C8626f1;

/* JADX INFO: renamed from: c2.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1409a0 extends AbstractC1440j1 {

    /* JADX INFO: renamed from: C2 */
    public static final C8626f1 f5691C2;

    /* JADX INFO: renamed from: A2 */
    public InterfaceC1483y f5692A2;

    /* JADX INFO: renamed from: B2 */
    public C1486z f5693B2;

    static {
        C8626f1 c8626f1M15266e = AbstractC7044d0.m15266e();
        c8626f1M15266e.m17736u(C7064p.f30208e);
        ((Paint) c8626f1M15266e.f36354b).setStrokeWidth(1.0f);
        c8626f1M15266e.m17741z(1);
        f5691C2 = c8626f1M15266e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1409a0(C1433h0 c1433h0, InterfaceC1483y interfaceC1483y) {
        super(c1433h0);
        this.f5692A2 = interfaceC1483y;
        this.f5693B2 = c1433h0.f5751c != null ? new C1486z(this) : null;
        if ((((AbstractC4518k) interfaceC1483y).f22174a.f22176c & 512) != 0) {
            throw new ClassCastException();
        }
    }

    @Override // p042c2.AbstractC1440j1
    /* JADX INFO: renamed from: B0 */
    public final AbstractC4518k mo3073B0() {
        return ((AbstractC4518k) this.f5692A2).f22174a;
    }

    @Override // p042c2.AbstractC1440j1
    /* JADX INFO: renamed from: O0 */
    public final void mo3074O0(InterfaceC7062n interfaceC7062n, C8100b c8100b) {
        AbstractC1440j1 abstractC1440j1 = this.f5813Y;
        AbstractC6405j.m14275c(abstractC1440j1);
        abstractC1440j1.m3243t0(interfaceC7062n, c8100b);
        if (((C3790r) AbstractC1442k0.m3248a(this.f5812X)).getShowLayoutBounds()) {
            m3244u0(interfaceC7062n, f5691C2);
        }
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: R */
    public final int mo90R(int i11) {
        InterfaceC1483y interfaceC1483y = this.f5692A2;
        AbstractC1440j1 abstractC1440j1 = this.f5813Y;
        AbstractC6405j.m14275c(abstractC1440j1);
        return interfaceC1483y.mo3093f0(this, abstractC1440j1, i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: X0 */
    public final void m3075X0(InterfaceC1483y interfaceC1483y) {
        if (!interfaceC1483y.equals(this.f5692A2) && (((AbstractC4518k) interfaceC1483y).f22174a.f22176c & 512) != 0) {
            throw new ClassCastException();
        }
        this.f5692A2 = interfaceC1483y;
    }

    @Override // p003a2.AbstractC0055s0
    /* JADX INFO: renamed from: a0 */
    public final void mo108a0(long j11, float f11, Function1 function1) {
        m3223P0(j11, f11, function1);
        if (this.f5954s) {
            return;
        }
        m3222N0();
        mo3235k0().mo102b();
        AbstractC6405j.m14275c(this.f5813Y);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: d */
    public final int mo91d(int i11) {
        InterfaceC1483y interfaceC1483y = this.f5692A2;
        AbstractC1440j1 abstractC1440j1 = this.f5813Y;
        AbstractC6405j.m14275c(abstractC1440j1);
        return interfaceC1483y.mo3085P(this, abstractC1440j1, i11);
    }

    @Override // p042c2.AbstractC1475v0
    /* JADX INFO: renamed from: d0 */
    public final int mo3076d0(C0040l c0040l) {
        C1486z c1486z = this.f5693B2;
        if (c1486z == null) {
            return AbstractC1426f.m3118c(this, c0040l);
        }
        Integer num = (Integer) c1486z.f5967i2.get(c0040l);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: w */
    public final int mo92w(int i11) {
        InterfaceC1483y interfaceC1483y = this.f5692A2;
        AbstractC1440j1 abstractC1440j1 = this.f5813Y;
        AbstractC6405j.m14275c(abstractC1440j1);
        return interfaceC1483y.mo3083G(this, abstractC1440j1, i11);
    }

    @Override // p042c2.AbstractC1440j1
    /* JADX INFO: renamed from: w0 */
    public final void mo3077w0() {
        if (this.f5693B2 == null) {
            this.f5693B2 = new C1486z(this);
        }
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: x */
    public final int mo93x(int i11) {
        InterfaceC1483y interfaceC1483y = this.f5692A2;
        AbstractC1440j1 abstractC1440j1 = this.f5813Y;
        AbstractC6405j.m14275c(abstractC1440j1);
        return interfaceC1483y.mo3100v(this, abstractC1440j1, i11);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: z */
    public final AbstractC0055s0 mo94z(long j11) {
        m135c0(j11);
        InterfaceC1483y interfaceC1483y = this.f5692A2;
        AbstractC1440j1 abstractC1440j1 = this.f5813Y;
        AbstractC6405j.m14275c(abstractC1440j1);
        m3225R0(interfaceC1483y.mo136e(this, abstractC1440j1, j11));
        m3221M0();
        return this;
    }

    @Override // p042c2.AbstractC1440j1
    /* JADX INFO: renamed from: z0 */
    public final AbstractC1478w0 mo3078z0() {
        return this.f5693B2;
    }
}
