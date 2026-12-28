package q00;

import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1358j0;
import c10.C1364l0;
import c10.C1395v1;
import h00.AbstractC5254o;
import h00.C5236f;
import h00.C5248l;
import h00.C5250m;
import h00.InterfaceC5228b;
import java.security.SecureRandom;
import l00.C6489h0;
import u30.C10022e;
import v00.C10632a;

/* JADX INFO: renamed from: q00.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C8489s implements InterfaceC5228b {

    /* JADX INFO: renamed from: a */
    public SecureRandom f35993a;

    public C8489s(SecureRandom secureRandom) {
        if (secureRandom == null) {
            secureRandom = AbstractC5254o.m12722b();
        } else {
            ThreadLocal threadLocal = AbstractC5254o.f24432a;
        }
        this.f35993a = secureRandom;
    }

    @Override // h00.InterfaceC5228b
    /* JADX INFO: renamed from: K */
    public void mo2525K(C5236f c5236f) {
        this.f35993a = c5236f.f24422a;
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    /* JADX INFO: renamed from: a */
    public C10022e m17605a(AbstractC1333b abstractC1333b) {
        C1364l0 c1364l0 = (C1364l0) abstractC1333b;
        C10632a c10632aM19945b = C10632a.m19945b((C1358j0) c1364l0.f220b);
        int i11 = c10632aM19945b.f42476f;
        byte[] bArr = new byte[i11];
        byte[] bArr2 = new byte[c10632aM19945b.f42483m];
        byte[] bArrM2647h = AbstractC1064d.m2647h(c1364l0.f5564c);
        SecureRandom secureRandom = this.f35993a;
        int i12 = c10632aM19945b.f42475e;
        byte[] bArrM2659t = AbstractC1064d.m2659t(16, i12, bArrM2647h);
        int i13 = c10632aM19945b.f42478h;
        int i14 = c10632aM19945b.f42484n;
        int i15 = i13 + i14;
        byte[] bArr3 = new byte[i15];
        secureRandom.nextBytes(bArr3);
        byte[] bArrM2659t2 = AbstractC1064d.m2659t(0, i13, bArr3);
        byte[] bArrM2659t3 = AbstractC1064d.m2659t(i13, i15, bArr3);
        int i16 = c10632aM19945b.f42482l;
        byte[] bArr4 = new byte[i16];
        C6489h0 c6489h0 = c10632aM19945b.f42485o;
        c6489h0.m14448k(0, i12, bArrM2647h);
        c6489h0.mo12729h(0, i16, bArr4);
        int i17 = c10632aM19945b.f42479i;
        int i18 = c10632aM19945b.f42481k;
        int i19 = i17 + i18;
        byte[] bArr5 = new byte[i19];
        c6489h0.m14448k(0, i16, bArr4);
        c6489h0.m14448k(0, i13, bArrM2659t2);
        c6489h0.m14448k(0, i14, bArrM2659t3);
        c6489h0.mo12729h(0, i19, bArr5);
        byte[] bArrM2659t4 = AbstractC1064d.m2659t(0, i17, bArr5);
        byte[] bArrM2659t5 = AbstractC1064d.m2659t(i17, i19, bArr5);
        int i21 = c10632aM19945b.f42472b;
        int i22 = i21 * 16;
        int i23 = (i22 + 64) * 2;
        byte[] bArr6 = new byte[i23];
        c6489h0.mo11226d((byte) -106);
        c6489h0.m14448k(0, bArrM2659t4.length, bArrM2659t4);
        c6489h0.mo12729h(0, i23, bArr6);
        short[] sArrM2628P = AbstractC1064d.m2628P(i23 / 2, bArr6);
        short[] sArrM19951g = c10632aM19945b.m19951g(sArrM2628P, 0, 8, i21);
        short[] sArrM19951g2 = c10632aM19945b.m19951g(sArrM2628P, i21 * 8, 8, i21);
        short[] sArrMo336c = c10632aM19945b.f42486p.mo336c(0, bArrM2647h);
        int i24 = c10632aM19945b.f42472b;
        byte[] bArrM19950f = c10632aM19945b.m19950f(c10632aM19945b.m19948c(c10632aM19945b.m19949d(sArrM19951g, 8, i24, sArrMo336c, i24), sArrM19951g2, 8, i21));
        byte[] bArrM19950f2 = c10632aM19945b.m19950f(c10632aM19945b.m19948c(c10632aM19945b.m19948c(c10632aM19945b.m19949d(sArrM19951g, 8, c10632aM19945b.f42472b, c10632aM19945b.m19952h(i21, 8, bArrM2659t), 8), c10632aM19945b.m19951g(sArrM2628P, i22, 8, 8), 8, 8), c10632aM19945b.m19947a(bArrM2659t2), 8, 8));
        System.arraycopy(bArrM19950f, 0, bArr, 0, bArrM19950f.length);
        System.arraycopy(bArrM19950f2, 0, bArr, bArrM19950f.length, bArrM19950f2.length);
        System.arraycopy(bArrM2659t3, 0, bArr, bArrM19950f.length + bArrM19950f2.length, i14);
        c6489h0.m14448k(0, i11, bArr);
        c6489h0.m14448k(0, i18, bArrM2659t5);
        c6489h0.mo12729h(0, c10632aM19945b.f42480j, bArr2);
        return new C10022e(bArr2, bArr);
    }

    @Override // h00.InterfaceC5228b
    /* JADX INFO: renamed from: u */
    public C5250m mo2526u() {
        C1395v1 c1395v1 = new C1395v1(this.f35993a);
        return new C5250m(c1395v1.m3061a(), c1395v1);
    }
}
