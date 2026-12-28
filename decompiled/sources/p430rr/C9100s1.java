package p430rr;

import androidx.fragment.app.C0468m0;
import aq.C0726b0;
import java.io.InputStream;
import p040c0.C1308v0;
import p403qr.C8660r;
import p403qr.C8666t;
import p403qr.C8668t1;
import p403qr.InterfaceC8636j;
import p578y9.AbstractC12544nf;
import q00.C8473c;

/* JADX INFO: renamed from: rr.s1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9100s1 implements InterfaceC9125w {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC9125w f37719a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9107t1 f37720b;

    public C9100s1(C9107t1 c9107t1, InterfaceC9125w interfaceC9125w) {
        this.f37720b = c9107t1;
        this.f37719a = interfaceC9125w;
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: a */
    public final void mo18302a(int i11) {
        this.f37719a.mo18302a(i11);
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: b */
    public final void mo18303b(InterfaceC8636j interfaceC8636j) {
        this.f37719a.mo18303b(interfaceC8636j);
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: c */
    public final boolean mo18273c() {
        return this.f37719a.mo18273c();
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: d */
    public final void mo18304d(InputStream inputStream) {
        this.f37719a.mo18304d(inputStream);
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: e */
    public final void mo18305e() {
        this.f37719a.mo18305e();
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: f */
    public final void mo18274f(int i11) {
        this.f37719a.mo18274f(i11);
    }

    @Override // p430rr.InterfaceC9069n5
    public final void flush() {
        this.f37719a.flush();
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: g */
    public final void mo18275g(C8668t1 c8668t1) {
        this.f37719a.mo18275g(c8668t1);
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: h */
    public final void mo18276h() {
        this.f37719a.mo18276h();
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: i */
    public final void mo18277i(int i11) {
        this.f37719a.mo18277i(i11);
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: j */
    public final void mo18278j(C8660r c8660r) {
        this.f37719a.mo18278j(c8660r);
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: k */
    public final void mo18279k(InterfaceC9137y interfaceC9137y) {
        C0726b0 c0726b0 = this.f37720b.f37730b;
        ((InterfaceC9010f2) c0726b0.f3520c).mo17193i();
        ((InterfaceC9083p5) c0726b0.f3519b).mo18358c();
        this.f37719a.mo18279k(new C8473c(19, this, interfaceC9137y, false));
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: l */
    public final void mo18280l(C1308v0 c1308v0) {
        this.f37719a.mo18280l(c1308v0);
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: m */
    public final void mo18281m(C8666t c8666t) {
        this.f37719a.mo18281m(c8666t);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f37719a, "delegate");
        return c0468m0M22073b.toString();
    }
}
