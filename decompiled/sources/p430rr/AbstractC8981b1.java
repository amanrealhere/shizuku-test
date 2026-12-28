package p430rr;

import androidx.fragment.app.C0468m0;
import p403qr.C8606a;
import p403qr.C8628g0;
import p403qr.C8668t1;
import p578y9.AbstractC12544nf;

/* JADX INFO: renamed from: rr.b1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8981b1 implements InterfaceC9001e0 {
    @Override // p430rr.InterfaceC8997d3
    /* JADX INFO: renamed from: a */
    public void mo18266a(C8668t1 c8668t1) {
        mo18269f().mo18266a(c8668t1);
    }

    @Override // p430rr.InterfaceC8997d3
    /* JADX INFO: renamed from: b */
    public void mo18267b(C8668t1 c8668t1) {
        mo18269f().mo18267b(c8668t1);
    }

    @Override // p430rr.InterfaceC8997d3
    /* JADX INFO: renamed from: d */
    public final Runnable mo18268d(InterfaceC8990c3 interfaceC8990c3) {
        return mo18269f().mo18268d(interfaceC8990c3);
    }

    @Override // p403qr.InterfaceC8625f0
    /* JADX INFO: renamed from: e */
    public final C8628g0 mo17721e() {
        return mo18269f().mo17721e();
    }

    /* JADX INFO: renamed from: f */
    public abstract InterfaceC9001e0 mo18269f();

    @Override // p430rr.InterfaceC9001e0
    public final C8606a getAttributes() {
        return mo18269f().getAttributes();
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(mo18269f(), "delegate");
        return c0468m0M22073b.toString();
    }
}
