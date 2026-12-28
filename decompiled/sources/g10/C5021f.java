package g10;

import b50.AbstractC1064d;
import c10.C1341d1;
import c10.C1347f1;
import c10.C1397w0;
import c10.C1400x0;
import c10.C1403y0;
import h00.InterfaceC5238g;
import h00.InterfaceC5249l0;
import h10.C5272a;
import java.io.IOException;
import java.security.SecureRandom;
import l00.C6485f0;
import l00.C6489h0;
import t20.AbstractC9710a;

/* JADX INFO: renamed from: g10.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5021f implements InterfaceC5249l0 {

    /* JADX INFO: renamed from: Y */
    public static final byte[] f23663Y = new byte[0];

    /* JADX INFO: renamed from: H */
    public byte[] f23664H;

    /* JADX INFO: renamed from: L */
    public byte[] f23665L;

    /* JADX INFO: renamed from: M */
    public byte[] f23666M;

    /* JADX INFO: renamed from: Q */
    public byte[] f23667Q;

    /* JADX INFO: renamed from: X */
    public byte[] f23668X;

    /* JADX INFO: renamed from: a */
    public C1403y0 f23669a;

    /* JADX INFO: renamed from: b */
    public C1400x0 f23670b;

    /* JADX INFO: renamed from: c */
    public SecureRandom f23671c;

    /* JADX INFO: renamed from: d */
    public C5272a f23672d;

    /* JADX INFO: renamed from: e */
    public C6485f0 f23673e;

    /* JADX INFO: renamed from: f */
    public byte[] f23674f;

    /* JADX INFO: renamed from: s */
    public byte[] f23675s;

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: a */
    public final void mo1363a(boolean z9, InterfaceC5238g interfaceC5238g) {
        byte[] bArrM2647h;
        C1397w0 c1397w0;
        this.f23668X = null;
        this.f23667Q = null;
        this.f23666M = null;
        this.f23665L = null;
        this.f23664H = null;
        this.f23675s = null;
        if (interfaceC5238g instanceof C1341d1) {
            C1341d1 c1341d1 = (C1341d1) interfaceC5238g;
            bArrM2647h = AbstractC1064d.m2647h(c1341d1.f5512b);
            interfaceC5238g = c1341d1.f5511a;
            if (bArrM2647h.length > 255) {
                throw new IllegalArgumentException("context too long");
            }
        } else {
            bArrM2647h = f23663Y;
        }
        if (z9) {
            this.f23669a = null;
            if (interfaceC5238g instanceof C1347f1) {
                C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
                this.f23670b = (C1400x0) c1347f1.f5522b;
                this.f23671c = c1347f1.f5521a;
            } else {
                this.f23670b = (C1400x0) interfaceC5238g;
                this.f23671c = null;
            }
            c1397w0 = (C1397w0) this.f23670b.f220b;
            this.f23672d = C5272a.m12745d(c1397w0, this.f23671c);
            this.f23675s = AbstractC1064d.m2647h(this.f23670b.f5678c);
            this.f23665L = AbstractC1064d.m2647h(this.f23670b.f5674H);
            this.f23664H = AbstractC1064d.m2647h(this.f23670b.f5679d);
            this.f23667Q = AbstractC1064d.m2647h(this.f23670b.f5681f);
            this.f23668X = AbstractC1064d.m2647h(this.f23670b.f5682s);
            C5272a c5272a = this.f23672d;
            byte[] bArrM2647h2 = AbstractC1064d.m2647h(this.f23670b.f5680e);
            C6489h0 c6489h0 = c5272a.f24468b;
            c6489h0.m14448k(0, 64, bArrM2647h2);
            c6489h0.mo11226d((byte) 1);
            c6489h0.mo11226d((byte) bArrM2647h.length);
            c6489h0.m14448k(0, bArrM2647h.length, bArrM2647h);
        } else {
            C1403y0 c1403y0 = (C1403y0) interfaceC5238g;
            this.f23669a = c1403y0;
            this.f23670b = null;
            this.f23671c = null;
            c1397w0 = (C1397w0) c1403y0.f220b;
            this.f23672d = C5272a.m12745d(c1397w0, null);
            this.f23675s = AbstractC1064d.m2647h(this.f23669a.f5685c);
            byte[] bArrM2647h3 = AbstractC1064d.m2647h(this.f23669a.f5686d);
            this.f23666M = bArrM2647h3;
            C5272a c5272a2 = this.f23672d;
            byte[] bArr = this.f23675s;
            byte[] bArr2 = new byte[64];
            C6489h0 c6489h1 = c5272a2.f24468b;
            c6489h1.m14448k(0, bArr.length, bArr);
            c6489h1.m14448k(0, bArrM2647h3.length, bArrM2647h3);
            c6489h1.mo12729h(0, 64, bArr2);
            c6489h1.m14448k(0, 64, bArr2);
            c6489h1.mo11226d((byte) 1);
            c6489h1.mo11226d((byte) bArrM2647h.length);
            c6489h1.m14448k(0, bArrM2647h.length, bArrM2647h);
        }
        int i11 = c1397w0.f5671c;
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("unknown parameters type");
        }
        this.f23673e = new C6485f0();
        try {
            this.f23674f = AbstractC9710a.m18992a("SHA-512").m18007m("DER");
        } catch (IOException e2) {
            throw AbstractC1064d.m2614B(e2, "oid encoding failed");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12461b(byte[] bArr) {
        this.f23673e.getClass();
        if (bArr.length == 64) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("hash length wrong for SHA-512: expected 64 bytes, got ");
        this.f23673e.getClass();
        sb2.append(bArr.length);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m12462c(byte[] bArr) {
        if (this.f23670b == null) {
            throw new IllegalStateException("HashMLDSASigner not initialised for signing");
        }
        if (bArr == null) {
            throw new NullPointerException("hash must not be null");
        }
        m12461b(bArr);
        byte[] bArr2 = this.f23674f;
        C6489h0 c6489h0 = new C6489h0(this.f23672d.f24468b);
        c6489h0.m14448k(0, bArr2.length, bArr2);
        c6489h0.m14448k(0, bArr.length, bArr);
        return m12463f(c6489h0);
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: d */
    public final void mo1366d(byte b9) {
        this.f23673e.mo11226d(b9);
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: e */
    public final void mo1367e(int i11, int i12, byte[] bArr) {
        this.f23673e.mo11227e(i11, i12, bArr);
    }

    /* JADX INFO: renamed from: f */
    public final byte[] m12463f(C6489h0 c6489h0) {
        byte[] bArr = new byte[32];
        SecureRandom secureRandom = this.f23671c;
        if (secureRandom != null) {
            secureRandom.nextBytes(bArr);
        }
        this.f23672d.getClass();
        byte[] bArr2 = new byte[64];
        c6489h0.mo12729h(0, 64, bArr2);
        return this.f23672d.m12748c(bArr2, c6489h0, this.f23675s, this.f23664H, this.f23665L, this.f23667Q, this.f23668X, bArr);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m12464g(byte[] bArr, byte[] bArr2) {
        if (this.f23669a == null) {
            throw new IllegalStateException("HashMLDSASigner not initialised for verification");
        }
        if (bArr == null || bArr2 == null) {
            throw new NullPointerException("hash and signature must not be null");
        }
        m12461b(bArr);
        byte[] bArr3 = this.f23674f;
        C6489h0 c6489h0 = new C6489h0(this.f23672d.f24468b);
        c6489h0.m14448k(0, bArr3.length, bArr3);
        c6489h0.m14448k(0, bArr.length, bArr);
        return this.f23672d.m12749e(bArr2, bArr2.length, c6489h0, this.f23675s, this.f23666M);
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: i */
    public final boolean mo1371i(byte[] bArr) {
        this.f23673e.getClass();
        byte[] bArr2 = new byte[64];
        this.f23673e.mo11225c(0, bArr2);
        byte[] bArr3 = this.f23674f;
        C6489h0 c6489h0 = new C6489h0(this.f23672d.f24468b);
        c6489h0.m14448k(0, bArr3.length, bArr3);
        c6489h0.m14448k(0, 64, bArr2);
        return this.f23672d.m12749e(bArr, bArr.length, c6489h0, this.f23675s, this.f23666M);
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: k */
    public final byte[] mo1373k() {
        this.f23673e.getClass();
        byte[] bArr = new byte[64];
        this.f23673e.mo11225c(0, bArr);
        byte[] bArr2 = this.f23674f;
        C6489h0 c6489h0 = new C6489h0(this.f23672d.f24468b);
        c6489h0.m14448k(0, bArr2.length, bArr2);
        c6489h0.m14448k(0, 64, bArr);
        return m12463f(c6489h0);
    }
}
