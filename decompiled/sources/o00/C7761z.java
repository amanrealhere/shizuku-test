package o00;

import b50.AbstractC1062b;
import c10.C1347f1;
import c10.C1368m1;
import c10.C1371n1;
import h00.AbstractC5254o;
import h00.InterfaceC5226a;
import h00.InterfaceC5238g;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: o00.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C7761z implements InterfaceC5226a {

    /* JADX INFO: renamed from: d */
    public static final BigInteger f32506d = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a */
    public final C7756u f32507a = new C7756u(4, false);

    /* JADX INFO: renamed from: b */
    public C1368m1 f32508b;

    /* JADX INFO: renamed from: c */
    public SecureRandom f32509c;

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: a */
    public final void mo3107a(boolean z9, InterfaceC5238g interfaceC5238g) {
        SecureRandom secureRandom;
        SecureRandom secureRandomM12722b = null;
        if (interfaceC5238g instanceof C1347f1) {
            C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
            secureRandom = c1347f1.f5521a;
            interfaceC5238g = c1347f1.f5522b;
        } else {
            secureRandom = null;
        }
        this.f32507a.mo11668a(z9, interfaceC5238g);
        C1368m1 c1368m1 = (C1368m1) interfaceC5238g;
        this.f32508b = c1368m1;
        if (c1368m1 instanceof C1371n1) {
            if (secureRandom == null) {
                secureRandomM12722b = AbstractC5254o.m12722b();
            } else {
                ThreadLocal threadLocal = AbstractC5254o.f24432a;
                secureRandomM12722b = secureRandom;
            }
        }
        this.f32509c = secureRandomM12722b;
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: d */
    public final int mo3110d() {
        return this.f32507a.m16438k();
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: e */
    public final byte[] mo3111e(int i11, int i12, byte[] bArr) {
        BigInteger bigIntegerM16440n;
        C1371n1 c1371n1;
        BigInteger bigInteger;
        if (this.f32508b == null) {
            throw new IllegalStateException("RSA engine not initialised");
        }
        C7756u c7756u = this.f32507a;
        BigInteger bigIntegerM16436h = c7756u.m16436h(i11, i12, bArr);
        C1368m1 c1368m1 = this.f32508b;
        if (!(c1368m1 instanceof C1371n1) || (bigInteger = (c1371n1 = (C1371n1) c1368m1).f5580e) == null) {
            bigIntegerM16440n = c7756u.m16440n(bigIntegerM16436h);
        } else {
            BigInteger bigInteger2 = c1371n1.f5571b;
            BigInteger bigInteger3 = f32506d;
            BigInteger bigIntegerM2607e = AbstractC1062b.m2607e(bigInteger3, bigInteger2.subtract(bigInteger3), this.f32509c);
            bigIntegerM16440n = AbstractC1062b.m2611i(bigInteger2, bigIntegerM2607e).multiply(c7756u.m16440n(bigIntegerM2607e.modPow(bigInteger, bigInteger2).multiply(bigIntegerM16436h).mod(bigInteger2))).mod(bigInteger2);
        }
        return c7756u.m16437i(bigIntegerM16440n);
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: f */
    public final int mo3112f() {
        return this.f32507a.m16439l();
    }
}
