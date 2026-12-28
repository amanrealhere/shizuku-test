package i00;

import c10.C1384s;
import c10.C1399x;
import c10.C1402y;
import h00.AbstractC5254o;
import h00.InterfaceC5238g;
import h00.InterfaceC5243i0;
import j20.AbstractC5996a0;
import j20.AbstractC6013p;
import java.math.BigInteger;
import p115e8.C4208e;
import p522w9.AbstractC11085h2;

/* JADX INFO: renamed from: i00.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5587b implements InterfaceC5243i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25539a;

    /* JADX INFO: renamed from: b */
    public C1399x f25540b;

    @Override // h00.InterfaceC5243i0
    /* JADX INFO: renamed from: a */
    public final void mo12714a(InterfaceC5238g interfaceC5238g) {
        switch (this.f25539a) {
            case 0:
                C1399x c1399x = (C1399x) interfaceC5238g;
                this.f25540b = c1399x;
                AbstractC11085h2.m20396a("ECCDH", c1399x);
                AbstractC5254o.m12721a();
                break;
            default:
                C1399x c1399x2 = (C1399x) interfaceC5238g;
                this.f25540b = c1399x2;
                AbstractC11085h2.m20396a("ECDH", c1399x2);
                AbstractC5254o.m12721a();
                break;
        }
    }

    @Override // h00.InterfaceC5243i0
    /* JADX INFO: renamed from: b */
    public final void mo12715b(InterfaceC5238g interfaceC5238g, byte[] bArr, int i11) {
        switch (this.f25539a) {
            case 0:
                C1399x c1399x = this.f25540b;
                C1402y c1402y = (C1402y) interfaceC5238g;
                C1384s c1384s = c1399x.f5659b;
                if (!c1384s.equals(c1402y.f5659b)) {
                    throw new IllegalStateException("ECDHC public key has wrong domain parameters");
                }
                BigInteger bigIntegerMod = c1384s.f5644e.multiply(c1399x.f5673c).mod(c1384s.f5643d);
                AbstractC6013p abstractC6013pM13712d = AbstractC5996a0.m13712d(c1384s.f5640a, c1402y.f5684c);
                if (abstractC6013pM13712d.m13813l()) {
                    throw new IllegalStateException("Infinity is not a valid public key for ECDHC");
                }
                AbstractC6013p abstractC6013pM13816p = abstractC6013pM13712d.m13815n(bigIntegerMod).m13816p();
                if (abstractC6013pM13816p.m13813l()) {
                    throw new IllegalStateException("Infinity is not a valid agreement value for ECDHC");
                }
                abstractC6013pM13816p.m13806b();
                abstractC6013pM13816p.f26912b.mo13734g(i11, bArr);
                return;
            default:
                C4208e.m11643L(this.f25540b, (C1402y) interfaceC5238g).mo13734g(i11, bArr);
                return;
        }
    }

    @Override // h00.InterfaceC5243i0
    /* JADX INFO: renamed from: c */
    public final int mo12716c() {
        int i11 = this.f25539a;
        C1399x c1399x = this.f25540b;
        switch (i11) {
            case 0:
                break;
        }
        return c1399x.f5659b.f5640a.mo13767k();
    }
}
