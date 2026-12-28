package p003a2;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.jvm.internal.AbstractC6405j;
import p042c2.AbstractC1440j1;
import p042c2.AbstractC1478w0;
import p274l1.C6518c;
import p274l1.C6519d;
import p494v2.C10646g;
import p522w9.AbstractC11247pd;
import p578y9.AbstractC12396fa;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: a2.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0029g0 implements InterfaceC0052r {

    /* JADX INFO: renamed from: a */
    public final AbstractC1478w0 f81a;

    public C0029g0(AbstractC1478w0 abstractC1478w0) {
        this.f81a = abstractC1478w0;
    }

    @Override // p003a2.InterfaceC0052r
    /* JADX INFO: renamed from: G */
    public final InterfaceC0052r mo83G() {
        AbstractC1478w0 abstractC1478w0Mo3078z0;
        if (!mo87q()) {
            AbstractC12687ve.m22203b("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        AbstractC1440j1 abstractC1440j1 = ((AbstractC1440j1) this.f81a.f5963X.f5812X.f5763p2.f387d).f5814Z;
        if (abstractC1440j1 == null || (abstractC1478w0Mo3078z0 = abstractC1440j1.mo3078z0()) == null) {
            return null;
        }
        return abstractC1478w0Mo3078z0.f5962V1;
    }

    /* JADX INFO: renamed from: a */
    public final long m84a(InterfaceC0052r interfaceC0052r, long j11) {
        boolean z9 = interfaceC0052r instanceof C0029g0;
        AbstractC1478w0 abstractC1478w0 = this.f81a;
        if (!z9) {
            AbstractC1478w0 abstractC1478w0M63g = AbstractC0015b1.m63g(abstractC1478w0);
            long jM84a = m84a(abstractC1478w0M63g.f5962V1, j11);
            AbstractC1440j1 abstractC1440j1 = abstractC1478w0M63g.f5963X;
            abstractC1440j1.getClass();
            return C6518c.m14526h(jM84a, abstractC1440j1.m3218J0(interfaceC0052r, 0L));
        }
        AbstractC1478w0 abstractC1478w1 = ((C0029g0) interfaceC0052r).f81a;
        AbstractC1440j1 abstractC1440j2 = abstractC1478w1.f5963X;
        abstractC1440j2.m3220L0();
        AbstractC1478w0 abstractC1478w0Mo3078z0 = abstractC1478w0.f5963X.m3246x0(abstractC1440j2).mo3078z0();
        if (abstractC1478w0Mo3078z0 != null) {
            long jM19972b = C10646g.m19972b(C10646g.m19973c(abstractC1478w1.m3317s0(abstractC1478w0Mo3078z0, false), (((long) Math.round(C6518c.m14523e(j11))) & SeslTokenColorPrimitives.basic_token_gray_white) | (((long) Math.round(C6518c.m14522d(j11))) << 32)), abstractC1478w0.m3317s0(abstractC1478w0Mo3078z0, false));
            return AbstractC11247pd.m20526a((int) (jM19972b >> 32), (int) (jM19972b & SeslTokenColorPrimitives.basic_token_gray_white));
        }
        AbstractC1478w0 abstractC1478w0M63g2 = AbstractC0015b1.m63g(abstractC1478w1);
        long jM19973c = C10646g.m19973c(C10646g.m19973c(abstractC1478w1.m3317s0(abstractC1478w0M63g2, false), abstractC1478w0M63g2.f5964Y), (((long) Math.round(C6518c.m14523e(j11))) & SeslTokenColorPrimitives.basic_token_gray_white) | (((long) Math.round(C6518c.m14522d(j11))) << 32));
        AbstractC1478w0 abstractC1478w0M63g3 = AbstractC0015b1.m63g(abstractC1478w0);
        long jM19972b2 = C10646g.m19972b(jM19973c, C10646g.m19973c(abstractC1478w0.m3317s0(abstractC1478w0M63g3, false), abstractC1478w0M63g3.f5964Y));
        long jM20526a = AbstractC11247pd.m20526a((int) (jM19972b2 >> 32), (int) (jM19972b2 & SeslTokenColorPrimitives.basic_token_gray_white));
        AbstractC1440j1 abstractC1440j3 = abstractC1478w0M63g3.f5963X.f5814Z;
        AbstractC6405j.m14275c(abstractC1440j3);
        AbstractC1440j1 abstractC1440j4 = abstractC1478w0M63g2.f5963X.f5814Z;
        AbstractC6405j.m14275c(abstractC1440j4);
        return abstractC1440j3.m3218J0(abstractC1440j4, jM20526a);
    }

    @Override // p003a2.InterfaceC0052r
    /* JADX INFO: renamed from: e */
    public final long mo85e(long j11) {
        AbstractC1478w0 abstractC1478w0 = this.f81a;
        AbstractC1440j1 abstractC1440j1 = abstractC1478w0.f5963X;
        AbstractC1478w0 abstractC1478w0M63g = AbstractC0015b1.m63g(abstractC1478w0);
        return abstractC1440j1.mo85e(C6518c.m14526h(j11, C6518c.m14525g(m84a(abstractC1478w0M63g.f5962V1, 0L), abstractC1478w0.f5963X.m3218J0(abstractC1478w0M63g.f5963X, 0L))));
    }

    @Override // p003a2.InterfaceC0052r
    /* JADX INFO: renamed from: f */
    public final C6519d mo86f(InterfaceC0052r interfaceC0052r, boolean z9) {
        return this.f81a.f5963X.mo86f(interfaceC0052r, z9);
    }

    @Override // p003a2.InterfaceC0052r
    /* JADX INFO: renamed from: q */
    public final boolean mo87q() {
        return this.f81a.f5963X.mo3073B0().f22173Y;
    }

    @Override // p003a2.InterfaceC0052r
    /* JADX INFO: renamed from: v */
    public final long mo88v() {
        AbstractC1478w0 abstractC1478w0 = this.f81a;
        return AbstractC12396fa.m21909a(abstractC1478w0.f104a, abstractC1478w0.f105b);
    }
}
