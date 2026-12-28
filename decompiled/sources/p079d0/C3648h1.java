package p079d0;

import com.google.protobuf.EnumC1814f0;
import kotlin.jvm.functions.Function1;
import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p042c2.AbstractC1475v0;
import p042c2.InterfaceC1483y;
import p080d1.AbstractC3702h;
import p080d1.AbstractC3715u;
import p108e0.EnumC4118i0;
import p135f1.AbstractC4518k;
import p450t0.C9691x0;
import p474u9.AbstractC10095d6;
import p494v2.C10640a;

/* JADX INFO: renamed from: d0.h1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3648h1 extends AbstractC4518k implements InterfaceC1483y {

    /* JADX INFO: renamed from: V1 */
    public boolean f19656V1;

    /* JADX INFO: renamed from: Z */
    public C3642f1 f19657Z;

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: G */
    public final int mo3083G(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return this.f19656V1 ? interfaceC0032h0.mo92w(EnumC1814f0.EDITION_MAX_VALUE) : interfaceC0032h0.mo92w(i11);
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: P */
    public final int mo3085P(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return this.f19656V1 ? interfaceC0032h0.mo91d(i11) : interfaceC0032h0.mo91d(EnumC1814f0.EDITION_MAX_VALUE);
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: e */
    public final InterfaceC0037j0 mo136e(InterfaceC0039k0 interfaceC0039k0, InterfaceC0032h0 interfaceC0032h0, long j11) {
        AbstractC10095d6.m19343a(j11, this.f19656V1 ? EnumC4118i0.Vertical : EnumC4118i0.Horizontal);
        boolean z9 = this.f19656V1;
        int iM19965h = EnumC1814f0.EDITION_MAX_VALUE;
        int iM19964g = z9 ? Integer.MAX_VALUE : C10640a.m19964g(j11);
        if (this.f19656V1) {
            iM19965h = C10640a.m19965h(j11);
        }
        AbstractC0055s0 abstractC0055s0Mo94z = interfaceC0032h0.mo94z(C10640a.m19958a(j11, 0, iM19965h, 0, iM19964g, 5));
        int i11 = abstractC0055s0Mo94z.f104a;
        int iM19965h2 = C10640a.m19965h(j11);
        if (i11 > iM19965h2) {
            i11 = iM19965h2;
        }
        int i12 = abstractC0055s0Mo94z.f105b;
        int iM19964g2 = C10640a.m19964g(j11);
        if (i12 > iM19964g2) {
            i12 = iM19964g2;
        }
        int i13 = abstractC0055s0Mo94z.f105b - i12;
        int i14 = abstractC0055s0Mo94z.f104a - i11;
        if (!this.f19656V1) {
            i13 = i14;
        }
        C3642f1 c3642f1 = this.f19657Z;
        C9691x0 c9691x0 = c3642f1.f19632d;
        C9691x0 c9691x1 = c3642f1.f19629a;
        c9691x0.m18966g(i13);
        AbstractC3702h abstractC3702hM10991c = AbstractC3715u.m10991c();
        Function1 function1Mo10929f = abstractC3702hM10991c != null ? abstractC3702hM10991c.mo10929f() : null;
        AbstractC3702h abstractC3702hM10992d = AbstractC3715u.m10992d(abstractC3702hM10991c);
        try {
            if (c9691x1.m18965d() > i13) {
                c9691x1.m18966g(i13);
            }
            AbstractC3715u.m10994f(abstractC3702hM10991c, abstractC3702hM10992d, function1Mo10929f);
            this.f19657Z.f19630b.m18966g(this.f19656V1 ? i12 : i11);
            return interfaceC0039k0.mo109U(i11, i12, C7340w.f30922a, new C3645g1(this, i13, abstractC0055s0Mo94z, 0));
        } catch (Throwable th2) {
            AbstractC3715u.m10994f(abstractC3702hM10991c, abstractC3702hM10992d, function1Mo10929f);
            throw th2;
        }
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: f0 */
    public final int mo3093f0(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return this.f19656V1 ? interfaceC0032h0.mo90R(i11) : interfaceC0032h0.mo90R(EnumC1814f0.EDITION_MAX_VALUE);
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: v */
    public final int mo3100v(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return this.f19656V1 ? interfaceC0032h0.mo93x(EnumC1814f0.EDITION_MAX_VALUE) : interfaceC0032h0.mo93x(i11);
    }
}
