package y00;

import android.R;
import c10.C1344e1;
import h00.AbstractC5251m0;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;

/* JADX INFO: renamed from: y00.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C12217p extends AbstractC5251m0 {

    /* JADX INFO: renamed from: H */
    public boolean f46313H;

    /* JADX INFO: renamed from: L */
    public int f46314L;

    /* JADX INFO: renamed from: M */
    public int f46315M;

    /* JADX INFO: renamed from: b */
    public final byte[] f46316b;

    /* JADX INFO: renamed from: c */
    public final byte[] f46317c;

    /* JADX INFO: renamed from: d */
    public final byte[] f46318d;

    /* JADX INFO: renamed from: e */
    public int f46319e;

    /* JADX INFO: renamed from: f */
    public final int f46320f;

    /* JADX INFO: renamed from: s */
    public final InterfaceC5232d f46321s;

    public C12217p(InterfaceC5232d interfaceC5232d) {
        super(interfaceC5232d);
        this.f46313H = true;
        this.f46321s = interfaceC5232d;
        int iMo11673p = interfaceC5232d.mo11673p();
        this.f46320f = iMo11673p;
        if (iMo11673p != 8) {
            throw new IllegalArgumentException("GCTR only for 64 bit block ciphers");
        }
        this.f46316b = new byte[interfaceC5232d.mo11673p()];
        this.f46317c = new byte[interfaceC5232d.mo11673p()];
        this.f46318d = new byte[interfaceC5232d.mo11673p()];
    }

    /* JADX INFO: renamed from: f */
    public static int m21770f(int i11, byte[] bArr) {
        return ((bArr[i11 + 3] << 24) & (-16777216)) + ((bArr[i11 + 2] << 16) & 16711680) + ((bArr[i11 + 1] << 8) & 65280) + (bArr[i11] & 255);
    }

    /* JADX INFO: renamed from: g */
    public static void m21771g(int i11, int i12, byte[] bArr) {
        bArr[i12 + 3] = (byte) (i11 >>> 24);
        bArr[i12 + 2] = (byte) (i11 >>> 16);
        bArr[i12 + 1] = (byte) (i11 >>> 8);
        bArr[i12] = (byte) i11;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        this.f46313H = true;
        this.f46314L = 0;
        this.f46315M = 0;
        boolean z11 = interfaceC5238g instanceof C1344e1;
        InterfaceC5232d interfaceC5232d = this.f46321s;
        if (!z11) {
            reset();
            if (interfaceC5238g != null) {
                interfaceC5232d.mo11668a(true, interfaceC5238g);
                return;
            }
            return;
        }
        C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
        byte[] bArr = c1344e1.f5515a;
        int length = bArr.length;
        byte[] bArr2 = this.f46316b;
        if (length < bArr2.length) {
            System.arraycopy(bArr, 0, bArr2, bArr2.length - bArr.length, bArr.length);
            for (int i11 = 0; i11 < bArr2.length - bArr.length; i11++) {
                bArr2[i11] = 0;
            }
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        }
        reset();
        InterfaceC5238g interfaceC5238g2 = c1344e1.f5516b;
        if (interfaceC5238g2 != null) {
            interfaceC5232d.mo11668a(true, interfaceC5238g2);
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return this.f46321s.mo11669b() + "/GCTR";
    }

    @Override // h00.AbstractC5251m0
    /* JADX INFO: renamed from: e */
    public final byte mo12718e(byte b9) {
        int i11 = this.f46319e;
        byte[] bArr = this.f46318d;
        byte[] bArr2 = this.f46317c;
        if (i11 == 0) {
            boolean z9 = this.f46313H;
            InterfaceC5232d interfaceC5232d = this.f46321s;
            if (z9) {
                this.f46313H = false;
                interfaceC5232d.mo11674q(bArr2, bArr, 0, 0);
                this.f46314L = m21770f(0, bArr);
                this.f46315M = m21770f(4, bArr);
            }
            int i12 = this.f46314L + R.attr.cacheColorHint;
            this.f46314L = i12;
            int i13 = this.f46315M;
            int i14 = i13 + R.attr.hand_minute;
            this.f46315M = i14;
            if (i14 < 16843012 && i14 > 0) {
                this.f46315M = i13 + R.attr.format;
            }
            m21771g(i12, 0, bArr2);
            m21771g(this.f46315M, 4, bArr2);
            interfaceC5232d.mo11674q(bArr2, bArr, 0, 0);
        }
        int i15 = this.f46319e;
        int i16 = i15 + 1;
        this.f46319e = i16;
        byte b11 = (byte) (b9 ^ bArr[i15]);
        int i17 = this.f46320f;
        if (i16 == i17) {
            this.f46319e = 0;
            System.arraycopy(bArr2, i17, bArr2, 0, bArr2.length - i17);
            System.arraycopy(bArr, 0, bArr2, bArr2.length - i17, i17);
        }
        return b11;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return this.f46320f;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        mo12717d(bArr, i11, this.f46320f, bArr2, i12);
        return this.f46320f;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
        this.f46313H = true;
        this.f46314L = 0;
        this.f46315M = 0;
        byte[] bArr = this.f46317c;
        byte[] bArr2 = this.f46316b;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        this.f46319e = 0;
        this.f46321s.reset();
    }
}
