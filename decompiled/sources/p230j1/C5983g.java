package p230j1;

import a10.C0009b;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import mu.C7340w;
import p003a2.AbstractC0015b1;
import p003a2.AbstractC0055s0;
import p003a2.C0047o0;
import p003a2.C0061v0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p042c2.AbstractC1475v0;
import p042c2.C1439j0;
import p042c2.InterfaceC1453o;
import p042c2.InterfaceC1483y;
import p135f1.AbstractC4518k;
import p135f1.C4511d;
import p274l1.C6521f;
import p299m1.C7057k;
import p333o1.C7763b;
import p383q1.C8490a;
import p494v2.C10640a;
import p522w9.AbstractC11304sd;
import p578y9.AbstractC12324ba;
import p578y9.AbstractC12396fa;

/* JADX INFO: renamed from: j1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C5983g extends AbstractC4518k implements InterfaceC1483y, InterfaceC1453o {

    /* JADX INFO: renamed from: V1 */
    public boolean f26827V1;

    /* JADX INFO: renamed from: Z */
    public C8490a f26828Z;

    /* JADX INFO: renamed from: h2 */
    public C4511d f26829h2;

    /* JADX INFO: renamed from: i2 */
    public C0047o0 f26830i2;

    /* JADX INFO: renamed from: j2 */
    public float f26831j2;

    /* JADX INFO: renamed from: k2 */
    public C7057k f26832k2;

    /* JADX INFO: renamed from: w0 */
    public static boolean m13683w0(long j11) {
        if (C6521f.m14536a(j11, 9205357640488583168L)) {
            return false;
        }
        float fM14537b = C6521f.m14537b(j11);
        return (Float.isInfinite(fM14537b) || Float.isNaN(fM14537b)) ? false : true;
    }

    /* JADX INFO: renamed from: x0 */
    public static boolean m13684x0(long j11) {
        if (C6521f.m14536a(j11, 9205357640488583168L)) {
            return false;
        }
        float fM14539d = C6521f.m14539d(j11);
        return (Float.isInfinite(fM14539d) || Float.isNaN(fM14539d)) ? false : true;
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: G */
    public final int mo3083G(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        if (!m13685v0()) {
            return interfaceC0032h0.mo92w(i11);
        }
        long jM13686y0 = m13686y0(AbstractC12324ba.m21847b(0, i11, 7));
        return Math.max(C10640a.m19967j(jM13686y0), interfaceC0032h0.mo92w(i11));
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: P */
    public final int mo3085P(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        if (!m13685v0()) {
            return interfaceC0032h0.mo91d(i11);
        }
        long jM13686y0 = m13686y0(AbstractC12324ba.m21847b(i11, 0, 13));
        return Math.max(C10640a.m19966i(jM13686y0), interfaceC0032h0.mo91d(i11));
    }

    @Override // p042c2.InterfaceC1453o
    /* JADX INFO: renamed from: a */
    public final void mo3088a(C1439j0 c1439j0) {
        C7763b c7763b = c1439j0.f5805a;
        long jM17607b = this.f26828Z.m17607b();
        long jM20561a = AbstractC11304sd.m20561a(m13684x0(jM17607b) ? C6521f.m14539d(jM17607b) : C6521f.m14539d(c7763b.mo3204c()), m13683w0(jM17607b) ? C6521f.m14537b(jM17607b) : C6521f.m14537b(c7763b.mo3204c()));
        long jM64h = (C6521f.m14539d(c7763b.mo3204c()) == 0.0f || C6521f.m14537b(c7763b.mo3204c()) == 0.0f) ? 0L : AbstractC0015b1.m64h(jM20561a, this.f26830i2.m112a(jM20561a, c7763b.mo3204c()));
        long jM11929a = this.f26829h2.m11929a(AbstractC12396fa.m21909a(Math.round(C6521f.m14539d(jM64h)), Math.round(C6521f.m14537b(jM64h))), AbstractC12396fa.m21909a(Math.round(C6521f.m14539d(c7763b.mo3204c())), Math.round(C6521f.m14537b(c7763b.mo3204c()))), c1439j0.getLayoutDirection());
        float f11 = (int) (jM11929a >> 32);
        float f12 = (int) (jM11929a & SeslTokenColorPrimitives.basic_token_gray_white);
        ((C0009b) c7763b.f32515b.f30697b).m31P(f11, f12);
        try {
            this.f26828Z.m17606a(c1439j0, jM64h, this.f26831j2, this.f26832k2);
            ((C0009b) c7763b.f32515b.f30697b).m31P(-f11, -f12);
            c1439j0.m3203a();
        } catch (Throwable th2) {
            ((C0009b) c7763b.f32515b.f30697b).m31P(-f11, -f12);
            throw th2;
        }
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: e */
    public final InterfaceC0037j0 mo136e(InterfaceC0039k0 interfaceC0039k0, InterfaceC0032h0 interfaceC0032h0, long j11) {
        AbstractC0055s0 abstractC0055s0Mo94z = interfaceC0032h0.mo94z(m13686y0(j11));
        return interfaceC0039k0.mo109U(abstractC0055s0Mo94z.f104a, abstractC0055s0Mo94z.f105b, C7340w.f30922a, new C0061v0(abstractC0055s0Mo94z, 5));
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: f0 */
    public final int mo3093f0(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        if (!m13685v0()) {
            return interfaceC0032h0.mo90R(i11);
        }
        long jM13686y0 = m13686y0(AbstractC12324ba.m21847b(i11, 0, 13));
        return Math.max(C10640a.m19966i(jM13686y0), interfaceC0032h0.mo90R(i11));
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: k0 */
    public final boolean mo114k0() {
        return false;
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.f26828Z + ", sizeToIntrinsics=" + this.f26827V1 + ", alignment=" + this.f26829h2 + ", alpha=" + this.f26831j2 + ", colorFilter=" + this.f26832k2 + ')';
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: v */
    public final int mo3100v(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        if (!m13685v0()) {
            return interfaceC0032h0.mo93x(i11);
        }
        long jM13686y0 = m13686y0(AbstractC12324ba.m21847b(0, i11, 7));
        return Math.max(C10640a.m19967j(jM13686y0), interfaceC0032h0.mo93x(i11));
    }

    /* JADX INFO: renamed from: v0 */
    public final boolean m13685v0() {
        return this.f26827V1 && this.f26828Z.m17607b() != 9205357640488583168L;
    }

    /* JADX INFO: renamed from: y0 */
    public final long m13686y0(long j11) {
        boolean z9 = false;
        boolean z11 = C10640a.m19961d(j11) && C10640a.m19960c(j11);
        if (C10640a.m19963f(j11) && C10640a.m19962e(j11)) {
            z9 = true;
        }
        if ((!m13685v0() && z11) || z9) {
            return C10640a.m19958a(j11, C10640a.m19965h(j11), 0, C10640a.m19964g(j11), 0, 10);
        }
        long jM17607b = this.f26828Z.m17607b();
        long jM20561a = AbstractC11304sd.m20561a(AbstractC12324ba.m21853h(m13684x0(jM17607b) ? Math.round(C6521f.m14539d(jM17607b)) : C10640a.m19967j(j11), j11), AbstractC12324ba.m21852g(m13683w0(jM17607b) ? Math.round(C6521f.m14537b(jM17607b)) : C10640a.m19966i(j11), j11));
        if (m13685v0()) {
            long jM20561a2 = AbstractC11304sd.m20561a(!m13684x0(this.f26828Z.m17607b()) ? C6521f.m14539d(jM20561a) : C6521f.m14539d(this.f26828Z.m17607b()), !m13683w0(this.f26828Z.m17607b()) ? C6521f.m14537b(jM20561a) : C6521f.m14537b(this.f26828Z.m17607b()));
            jM20561a = (C6521f.m14539d(jM20561a) == 0.0f || C6521f.m14537b(jM20561a) == 0.0f) ? 0L : AbstractC0015b1.m64h(jM20561a2, this.f26830i2.m112a(jM20561a2, jM20561a));
        }
        return C10640a.m19958a(j11, AbstractC12324ba.m21853h(Math.round(C6521f.m14539d(jM20561a)), j11), 0, AbstractC12324ba.m21852g(Math.round(C6521f.m14537b(jM20561a)), j11), 0, 10);
    }
}
