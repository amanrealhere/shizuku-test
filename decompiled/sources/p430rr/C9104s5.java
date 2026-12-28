package p430rr;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0218d;
import ac.C0231q;
import io.grpc.internal.DnsNameResolverProvider;
import p403qr.AbstractC8641k1;
import p403qr.C8617c2;
import p403qr.C8632h1;
import p578y9.AbstractC12580pf;
import p609zb.C13083j;

/* JADX INFO: renamed from: rr.s5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9104s5 implements InterfaceC9118u5 {

    /* JADX INFO: renamed from: a */
    public final C8617c2 f37725a;

    public C9104s5(C8617c2 c8617c2) {
        c8617c2.getClass();
        this.f37725a = c8617c2;
    }

    @Override // p430rr.InterfaceC9118u5
    /* JADX INFO: renamed from: a */
    public final C9120v0 mo18407a(AbstractC8641k1 abstractC8641k1, C8632h1 c8632h1) {
        ((DnsNameResolverProvider) abstractC8641k1).getClass();
        C8617c2 c8617c2 = this.f37725a;
        String string = null;
        if (!"dns".equals(c8617c2.f36328a)) {
            return null;
        }
        C0216b c0216b = AbstractC0220f.f671b;
        C0218d c0218d = new C0218d(0);
        C8617c2.m17692d(c8617c2.f36332e, c0218d);
        c0218d.f667c = true;
        C0231q c0231qM520q = AbstractC0220f.m520q(c0218d.f666b, c0218d.f665a);
        AbstractC12580pf.m22110g(true ^ c0231qM520q.isEmpty(), "expected 1 path segment in target %s but found %s", c8617c2, c0231qM520q);
        String str = (String) c0231qM520q.get(0);
        if (c8617c2.f36330c != null) {
            StringBuilder sb2 = new StringBuilder();
            c8617c2.m17695b(sb2);
            string = sb2.toString();
        }
        C8617c2.m17694f(string);
        return new C9120v0(str, c8632h1, AbstractC9023h1.f37440p, new C13083j(), DnsNameResolverProvider.f25850a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9104s5)) {
            return false;
        }
        return this.f37725a.equals(((C9104s5) obj).f37725a);
    }

    public final int hashCode() {
        return this.f37725a.hashCode();
    }

    public final String toString() {
        return this.f37725a.toString();
    }
}
