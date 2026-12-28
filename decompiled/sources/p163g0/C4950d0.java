package p163g0;

import kotlin.jvm.internal.AbstractC6405j;
import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p025b2.C0988h;
import p025b2.InterfaceC0983c;
import p025b2.InterfaceC0986f;
import p025b2.InterfaceC0987g;
import p135f1.InterfaceC4517j;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: g0.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4950d0 implements InterfaceC0983c, InterfaceC0986f, InterfaceC4517j {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4996z0 f23467a;

    /* JADX INFO: renamed from: b */
    public final C9619a1 f23468b;

    /* JADX INFO: renamed from: c */
    public final C9619a1 f23469c;

    public C4950d0(InterfaceC4996z0 interfaceC4996z0) {
        this.f23467a = interfaceC4996z0;
        C9664o0 c9664o0 = C9664o0.f39924f;
        this.f23468b = C9629d.m18748F(interfaceC4996z0, c9664o0);
        this.f23469c = C9629d.m18748F(interfaceC4996z0, c9664o0);
    }

    @Override // p025b2.InterfaceC0983c
    /* JADX INFO: renamed from: e */
    public final void mo2534e(InterfaceC0987g interfaceC0987g) {
        InterfaceC4996z0 interfaceC4996z0 = (InterfaceC4996z0) interfaceC0987g.mo2538d(AbstractC4948c1.f23465a);
        InterfaceC4996z0 interfaceC4996z1 = this.f23467a;
        this.f23468b.setValue(new C4991x(interfaceC4996z1, interfaceC4996z0));
        this.f23469c.setValue(new C4990w0(interfaceC4996z0, interfaceC4996z1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4950d0) {
            return AbstractC6405j.m14274b(((C4950d0) obj).f23467a, this.f23467a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC0037j0 m12386f(InterfaceC0039k0 interfaceC0039k0, InterfaceC0032h0 interfaceC0032h0, long j11) {
        C9619a1 c9619a1 = this.f23468b;
        int iMo12374a = ((InterfaceC4996z0) c9619a1.getValue()).mo12374a(interfaceC0039k0, interfaceC0039k0.getLayoutDirection());
        int iMo12376c = ((InterfaceC4996z0) c9619a1.getValue()).mo12376c(interfaceC0039k0);
        int iMo12375b = ((InterfaceC4996z0) c9619a1.getValue()).mo12375b(interfaceC0039k0, interfaceC0039k0.getLayoutDirection()) + iMo12374a;
        int iMo12377d = ((InterfaceC4996z0) c9619a1.getValue()).mo12377d(interfaceC0039k0) + iMo12376c;
        AbstractC0055s0 abstractC0055s0Mo94z = interfaceC0032h0.mo94z(AbstractC12324ba.m21855j(-iMo12375b, j11, -iMo12377d));
        return interfaceC0039k0.mo109U(AbstractC12324ba.m21853h(abstractC0055s0Mo94z.f104a + iMo12375b, j11), AbstractC12324ba.m21852g(abstractC0055s0Mo94z.f105b + iMo12377d, j11), C7340w.f30922a, new C4947c0(abstractC0055s0Mo94z, iMo12374a, iMo12376c));
    }

    @Override // p025b2.InterfaceC0986f
    public final C0988h getKey() {
        return AbstractC4948c1.f23465a;
    }

    @Override // p025b2.InterfaceC0986f
    public final Object getValue() {
        return (InterfaceC4996z0) this.f23469c.getValue();
    }

    public final int hashCode() {
        return this.f23467a.hashCode();
    }
}
