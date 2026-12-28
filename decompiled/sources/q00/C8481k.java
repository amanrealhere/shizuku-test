package q00;

import c10.AbstractC1333b;
import c10.C1332a1;
import c10.C1338c1;
import c10.C1401x1;
import c10.C1405z;
import h00.AbstractC5254o;
import h00.C5236f;
import h00.C5248l;
import h00.C5250m;
import h00.InterfaceC5228b;
import java.security.SecureRandom;
import u30.C10022e;
import w00.C10894a;

/* JADX INFO: renamed from: q00.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C8481k implements InterfaceC5228b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35969a;

    /* JADX INFO: renamed from: b */
    public SecureRandom f35970b;

    @Override // h00.InterfaceC5228b
    /* JADX INFO: renamed from: K */
    public void mo2525K(C5236f c5236f) {
        switch (this.f35969a) {
            case 0:
                this.f35970b = c5236f.f24422a;
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                break;
            default:
                this.f35970b = c5236f.f24422a;
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public C10022e m17594a(AbstractC1333b abstractC1333b) {
        byte[] bArr = new byte[32];
        this.f35970b.nextBytes(bArr);
        C1338c1 c1338c1 = (C1338c1) abstractC1333b;
        C10894a c10894aM20284c = C10894a.m20284c((C1332a1) c1338c1.f220b);
        c10894aM20284c.getClass();
        byte[] encoded = c1338c1.getEncoded();
        byte[] bArr2 = new byte[64];
        byte[] bArr3 = new byte[64];
        System.arraycopy(bArr, 0, bArr2, 0, 32);
        C10894a.m20286e(encoded, 0, encoded.length, bArr2, 32);
        C10894a.m20285d(bArr2, bArr3);
        byte[] bArrM18152b = c10894aM20284c.f43432a.m18152b(0, encoded, bArr2, bArr3);
        byte[] bArr4 = new byte[32];
        System.arraycopy(bArr3, 0, bArr4, 0, 32);
        byte[][] bArr5 = {bArr4, bArrM18152b};
        return new C10022e(bArr5[0], bArr5[1]);
    }

    @Override // h00.InterfaceC5228b
    /* JADX INFO: renamed from: u */
    public C5250m mo2526u() {
        switch (this.f35969a) {
            case 0:
                C1405z c1405z = new C1405z(this.f35970b);
                return new C5250m(c1405z.m3064a(), c1405z);
            default:
                C1401x1 c1401x1 = new C1401x1(this.f35970b);
                return new C5250m(c1401x1.m3063a(), c1401x1);
        }
    }

    public C8481k(SecureRandom secureRandom) {
        this.f35969a = 2;
        if (secureRandom == null) {
            secureRandom = AbstractC5254o.m12722b();
        } else {
            ThreadLocal threadLocal = AbstractC5254o.f24432a;
        }
        this.f35970b = secureRandom;
    }
}
