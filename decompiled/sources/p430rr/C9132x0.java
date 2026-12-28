package p430rr;

import io.grpc.Metadata;
import p040c0.C1308v0;
import p403qr.AbstractC8630h;
import p403qr.C8668t1;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9132x0 extends C9046k3 {

    /* JADX INFO: renamed from: b */
    public boolean f37961b;

    /* JADX INFO: renamed from: c */
    public final C8668t1 f37962c;

    /* JADX INFO: renamed from: d */
    public final EnumC9131x f37963d;

    /* JADX INFO: renamed from: e */
    public final AbstractC8630h[] f37964e;

    public C9132x0(C8668t1 c8668t1, EnumC9131x enumC9131x, AbstractC8630h[] abstractC8630hArr) {
        AbstractC12580pf.m22108e(!c8668t1.m17839f(), "error must not be OK");
        this.f37962c = c8668t1;
        this.f37963d = enumC9131x;
        this.f37964e = abstractC8630hArr;
    }

    @Override // p430rr.C9046k3, p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: k */
    public final void mo18279k(InterfaceC9137y interfaceC9137y) {
        AbstractC12580pf.m22117n("already started", !this.f37961b);
        this.f37961b = true;
        AbstractC8630h[] abstractC8630hArr = this.f37964e;
        int length = abstractC8630hArr.length;
        int i11 = 0;
        while (true) {
            C8668t1 c8668t1 = this.f37962c;
            if (i11 >= length) {
                interfaceC9137y.mo15556g(c8668t1, this.f37963d, new Metadata());
                return;
            } else {
                abstractC8630hArr[i11].mo17764q(c8668t1);
                i11++;
            }
        }
    }

    @Override // p430rr.C9046k3, p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: l */
    public final void mo18280l(C1308v0 c1308v0) {
        c1308v0.m3029b(this.f37962c, "error");
        c1308v0.m3029b(this.f37963d, "progress");
    }
}
