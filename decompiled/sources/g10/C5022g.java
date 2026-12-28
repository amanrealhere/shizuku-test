package g10;

import b50.AbstractC1064d;
import c10.C1341d1;
import c10.C1347f1;
import c10.C1380q1;
import c10.C1386s1;
import c10.C1389t1;
import h00.InterfaceC5238g;
import h00.InterfaceC5249l0;
import h00.InterfaceC5263v;
import i10.AbstractC5603e;
import java.io.IOException;
import java.security.SecureRandom;
import l00.C6479c0;
import l00.C6485f0;
import l00.C6489h0;
import t20.AbstractC9710a;

/* JADX INFO: renamed from: g10.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5022g implements InterfaceC5249l0 {

    /* JADX INFO: renamed from: H */
    public byte[] f23676H;

    /* JADX INFO: renamed from: L */
    public byte[] f23677L;

    /* JADX INFO: renamed from: M */
    public byte[] f23678M;

    /* JADX INFO: renamed from: a */
    public byte[] f23679a;

    /* JADX INFO: renamed from: b */
    public byte[] f23680b;

    /* JADX INFO: renamed from: c */
    public C1389t1 f23681c;

    /* JADX INFO: renamed from: d */
    public C1386s1 f23682d;

    /* JADX INFO: renamed from: e */
    public SecureRandom f23683e;

    /* JADX INFO: renamed from: f */
    public Object f23684f;

    /* JADX INFO: renamed from: s */
    public byte[] f23685s;

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: a */
    public final void mo1363a(boolean z9, InterfaceC5238g interfaceC5238g) {
        C1341d1 c1341d1;
        C1380q1 c1380q1;
        InterfaceC5263v c6489h0;
        if (interfaceC5238g instanceof C1341d1) {
            C1341d1 c1341d2 = (C1341d1) interfaceC5238g;
            InterfaceC5238g interfaceC5238g2 = c1341d2.f5511a;
            if (c1341d2.f5512b.length > 255) {
                throw new IllegalArgumentException("context too long");
            }
            c1341d1 = c1341d2;
            interfaceC5238g = interfaceC5238g2;
        } else {
            c1341d1 = null;
        }
        if (z9) {
            this.f23681c = null;
            if (interfaceC5238g instanceof C1347f1) {
                C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
                this.f23682d = (C1386s1) c1347f1.f5522b;
                this.f23683e = c1347f1.f5521a;
            } else {
                this.f23682d = (C1386s1) interfaceC5238g;
                this.f23683e = null;
            }
            C1386s1 c1386s1 = this.f23682d;
            c1380q1 = (C1380q1) c1386s1.f220b;
            this.f23677L = AbstractC1064d.m2647h(c1386s1.f5648c.f5638b);
            this.f23678M = AbstractC1064d.m2647h(this.f23682d.f5648c.f5639c);
            this.f23685s = AbstractC1064d.m2647h(this.f23682d.f5649d.f5638b);
            this.f23676H = AbstractC1064d.m2647h(this.f23682d.f5649d.f5639c);
            this.f23680b = new byte[c1380q1.f5629b.m3053c()];
        } else {
            C1389t1 c1389t1 = (C1389t1) interfaceC5238g;
            this.f23681c = c1389t1;
            this.f23682d = null;
            this.f23683e = null;
            this.f23677L = null;
            this.f23678M = null;
            this.f23685s = AbstractC1064d.m2647h(c1389t1.f5654c);
            this.f23676H = AbstractC1064d.m2647h(this.f23681c.f5655d);
            c1380q1 = (C1380q1) this.f23681c.f220b;
        }
        int i11 = c1380q1.f5630c;
        if (i11 != 0) {
            if (i11 == 1) {
                c6489h0 = new C6479c0();
            } else if (i11 == 2) {
                c6489h0 = new C6485f0();
            } else if (i11 == 3) {
                c6489h0 = new C6489h0(128);
            } else {
                if (i11 != 4) {
                    throw new IllegalArgumentException("unknown parameters type");
                }
                c6489h0 = new C6489h0(256);
            }
        } else if (c1380q1.f5628a.startsWith("sha2")) {
            c6489h0 = (C1380q1.f5605d == c1380q1 || C1380q1.f5606e == c1380q1) ? new C6479c0() : new C6485f0();
        } else {
            c6489h0 = (C1380q1.f5611j == c1380q1 || C1380q1.f5612k == c1380q1) ? new C6489h0(128) : new C6489h0(256);
        }
        this.f23684f = c6489h0;
        try {
            byte[] bArrM18007m = AbstractC9710a.m18992a(c6489h0.mo11224b()).m18007m("DER");
            int length = c1341d1 == null ? 0 : c1341d1.f5512b.length;
            int i12 = length + 2;
            byte[] bArr = new byte[bArrM18007m.length + i12];
            this.f23679a = bArr;
            bArr[0] = 1;
            bArr[1] = (byte) length;
            if (c1341d1 != null) {
                byte[] bArr2 = c1341d1.f5512b;
                if (bArr2.length != length) {
                    throw new IllegalArgumentException("len");
                }
                System.arraycopy(bArr2, 0, bArr, 2, length);
            }
            System.arraycopy(bArrM18007m, 0, this.f23679a, i12, bArrM18007m.length);
        } catch (IOException e2) {
            throw AbstractC1064d.m2614B(e2, "oid encoding failed");
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [h00.v, java.lang.Object] */
    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: d */
    public final void mo1366d(byte b9) {
        this.f23684f.mo11226d(b9);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [h00.v, java.lang.Object] */
    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: e */
    public final void mo1367e(int i11, int i12, byte[] bArr) {
        this.f23684f.mo11227e(i11, i12, bArr);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [h00.v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [h00.v, java.lang.Object] */
    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: i */
    public final boolean mo1371i(byte[] bArr) {
        byte[] bArr2 = new byte[this.f23684f.mo11228i()];
        this.f23684f.mo11225c(0, bArr2);
        return AbstractC5603e.m13119i((C1380q1) this.f23681c.f220b, this.f23685s, this.f23676H, this.f23679a, bArr2, bArr);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [h00.v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [h00.v, java.lang.Object] */
    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: k */
    public final byte[] mo1373k() {
        byte[] bArr = new byte[this.f23684f.mo11228i()];
        this.f23684f.mo11225c(0, bArr);
        SecureRandom secureRandom = this.f23683e;
        if (secureRandom != null) {
            secureRandom.nextBytes(this.f23680b);
        } else {
            byte[] bArrM2647h = AbstractC1064d.m2647h(this.f23682d.f5649d.f5638b);
            byte[] bArr2 = this.f23680b;
            System.arraycopy(bArrM2647h, 0, bArr2, 0, bArr2.length);
        }
        return AbstractC5603e.m13118h((C1380q1) this.f23682d.f220b, this.f23677L, this.f23678M, this.f23685s, this.f23676H, this.f23679a, bArr, this.f23680b);
    }
}
