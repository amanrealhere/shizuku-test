package g10;

import b50.AbstractC1064d;
import c10.C1341d1;
import c10.C1347f1;
import c10.C1397w0;
import c10.C1400x0;
import c10.C1403y0;
import h00.C5258q;
import h00.InterfaceC5238g;
import h00.InterfaceC5249l0;
import h10.C5272a;
import java.security.SecureRandom;
import l00.C6489h0;

/* JADX INFO: renamed from: g10.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C5025j implements InterfaceC5249l0 {

    /* JADX INFO: renamed from: X */
    public static final byte[] f23695X = new byte[0];

    /* JADX INFO: renamed from: H */
    public byte[] f23696H;

    /* JADX INFO: renamed from: L */
    public byte[] f23697L;

    /* JADX INFO: renamed from: M */
    public byte[] f23698M;

    /* JADX INFO: renamed from: Q */
    public byte[] f23699Q;

    /* JADX INFO: renamed from: a */
    public C1403y0 f23700a;

    /* JADX INFO: renamed from: b */
    public C1400x0 f23701b;

    /* JADX INFO: renamed from: c */
    public SecureRandom f23702c;

    /* JADX INFO: renamed from: d */
    public C5272a f23703d;

    /* JADX INFO: renamed from: e */
    public C6489h0 f23704e;

    /* JADX INFO: renamed from: f */
    public byte[] f23705f;

    /* JADX INFO: renamed from: s */
    public byte[] f23706s;

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: a */
    public final void mo1363a(boolean z9, InterfaceC5238g interfaceC5238g) {
        byte[] bArrM2647h;
        C1397w0 c1397w0;
        this.f23699Q = null;
        this.f23698M = null;
        this.f23697L = null;
        this.f23696H = null;
        this.f23706s = null;
        this.f23705f = null;
        if (interfaceC5238g instanceof C1341d1) {
            C1341d1 c1341d1 = (C1341d1) interfaceC5238g;
            bArrM2647h = AbstractC1064d.m2647h(c1341d1.f5512b);
            interfaceC5238g = c1341d1.f5511a;
            if (bArrM2647h.length > 255) {
                throw new IllegalArgumentException("context too long");
            }
        } else {
            bArrM2647h = f23695X;
        }
        if (z9) {
            this.f23700a = null;
            if (interfaceC5238g instanceof C1347f1) {
                C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
                this.f23701b = (C1400x0) c1347f1.f5522b;
                this.f23702c = c1347f1.f5521a;
            } else {
                this.f23701b = (C1400x0) interfaceC5238g;
                this.f23702c = null;
            }
            c1397w0 = (C1397w0) this.f23701b.f220b;
            this.f23703d = C5272a.m12745d(c1397w0, this.f23702c);
            this.f23705f = AbstractC1064d.m2647h(this.f23701b.f5678c);
            this.f23696H = AbstractC1064d.m2647h(this.f23701b.f5674H);
            this.f23706s = AbstractC1064d.m2647h(this.f23701b.f5679d);
            this.f23698M = AbstractC1064d.m2647h(this.f23701b.f5681f);
            this.f23699Q = AbstractC1064d.m2647h(this.f23701b.f5682s);
            C5272a c5272a = this.f23703d;
            byte[] bArrM2647h2 = AbstractC1064d.m2647h(this.f23701b.f5680e);
            C6489h0 c6489h0 = c5272a.f24468b;
            c6489h0.m14448k(0, 64, bArrM2647h2);
            c6489h0.mo11226d((byte) 0);
            c6489h0.mo11226d((byte) bArrM2647h.length);
            c6489h0.m14448k(0, bArrM2647h.length, bArrM2647h);
        } else {
            C1403y0 c1403y0 = (C1403y0) interfaceC5238g;
            this.f23700a = c1403y0;
            this.f23701b = null;
            this.f23702c = null;
            c1397w0 = (C1397w0) c1403y0.f220b;
            this.f23703d = C5272a.m12745d(c1397w0, null);
            this.f23697L = AbstractC1064d.m2647h(this.f23700a.f5686d);
            byte[] bArrM2647h3 = AbstractC1064d.m2647h(this.f23700a.f5685c);
            this.f23705f = bArrM2647h3;
            C5272a c5272a2 = this.f23703d;
            byte[] bArr = this.f23697L;
            byte[] bArr2 = new byte[64];
            C6489h0 c6489h1 = c5272a2.f24468b;
            c6489h1.m14448k(0, bArrM2647h3.length, bArrM2647h3);
            c6489h1.m14448k(0, bArr.length, bArr);
            c6489h1.mo12729h(0, 64, bArr2);
            c6489h1.m14448k(0, 64, bArr2);
            c6489h1.mo11226d((byte) 0);
            c6489h1.mo11226d((byte) bArrM2647h.length);
            c6489h1.m14448k(0, bArrM2647h.length, bArrM2647h);
        }
        if (c1397w0.f5671c != 0) {
            throw new IllegalArgumentException("\"pure\" ml-dsa must use non pre-hash parameters");
        }
        m12468c();
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m12467b(byte[] bArr) {
        if (bArr.length != 64) {
            throw new C5258q("mu value must be 64 bytes");
        }
        byte[] bArr2 = new byte[32];
        SecureRandom secureRandom = this.f23702c;
        if (secureRandom != null) {
            secureRandom.nextBytes(bArr2);
        }
        this.f23704e.reset();
        byte[] bArrM12748c = this.f23703d.m12748c(bArr, this.f23704e, this.f23705f, this.f23706s, this.f23696H, this.f23698M, this.f23699Q, bArr2);
        m12468c();
        return bArrM12748c;
    }

    /* JADX INFO: renamed from: c */
    public final void m12468c() {
        this.f23704e = new C6489h0(this.f23703d.f24468b);
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: d */
    public final void mo1366d(byte b9) {
        this.f23704e.mo11226d(b9);
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: e */
    public final void mo1367e(int i11, int i12, byte[] bArr) {
        this.f23704e.m14448k(i11, i12, bArr);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m12469f(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 64) {
            throw new C5258q("mu value must be 64 bytes");
        }
        this.f23704e.reset();
        C5272a c5272a = this.f23703d;
        int length = bArr2.length;
        C6489h0 c6489h0 = this.f23704e;
        byte[] bArr3 = this.f23705f;
        byte[] bArr4 = this.f23697L;
        byte[] bArr5 = new byte[Math.max((c5272a.f24472f * c5272a.f24470d) + 64, c5272a.f24480n)];
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        boolean zM12746a = c5272a.m12746a(bArr5, bArr2, length, c6489h0, bArr3, bArr4);
        m12468c();
        return zM12746a;
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: i */
    public final boolean mo1371i(byte[] bArr) {
        boolean zM12749e = this.f23703d.m12749e(bArr, bArr.length, this.f23704e, this.f23705f, this.f23697L);
        m12468c();
        return zM12749e;
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: k */
    public final byte[] mo1373k() {
        byte[] bArr = new byte[32];
        SecureRandom secureRandom = this.f23702c;
        if (secureRandom != null) {
            secureRandom.nextBytes(bArr);
        }
        C5272a c5272a = this.f23703d;
        C6489h0 c6489h0 = this.f23704e;
        c5272a.getClass();
        byte[] bArr2 = new byte[64];
        c6489h0.mo12729h(0, 64, bArr2);
        byte[] bArrM12748c = this.f23703d.m12748c(bArr2, this.f23704e, this.f23705f, this.f23706s, this.f23696H, this.f23698M, this.f23699Q, bArr);
        m12468c();
        return bArrM12748c;
    }
}
