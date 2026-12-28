package y00;

import b50.AbstractC1064d;
import c10.C1344e1;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import o00.C7748q;

/* JADX INFO: renamed from: y00.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C12210i implements InterfaceC5232d {

    /* JADX INFO: renamed from: a */
    public int f46239a;

    /* JADX INFO: renamed from: b */
    public int f46240b;

    /* JADX INFO: renamed from: c */
    public byte[] f46241c;

    /* JADX INFO: renamed from: d */
    public byte[] f46242d;

    /* JADX INFO: renamed from: e */
    public C7748q f46243e;

    /* JADX INFO: renamed from: f */
    public boolean f46244f;

    /* JADX INFO: renamed from: s */
    public boolean f46245s;

    /* JADX WARN: Code duplicated, block: B:13:0x0046 A[PHI: r7
      0x0046: PHI (r7v1 h00.g) = (r7v0 h00.g), (r7v3 h00.g) binds: [B:12:0x0044, B:7:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        C7748q c7748q = this.f46243e;
        int i11 = this.f46240b;
        this.f46245s = z9;
        if (interfaceC5238g instanceof C1344e1) {
            C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
            byte[] bArr = c1344e1.f5515a;
            if (bArr.length < i11) {
                throw new IllegalArgumentException("Parameter m must blockSize <= m");
            }
            int length = bArr.length;
            this.f46239a = length;
            this.f46241c = new byte[length];
            this.f46242d = new byte[length];
            byte[] bArrM2647h = AbstractC1064d.m2647h(bArr);
            this.f46242d = bArrM2647h;
            System.arraycopy(bArrM2647h, 0, this.f46241c, 0, bArrM2647h.length);
            interfaceC5238g = c1344e1.f5516b;
            if (interfaceC5238g != null) {
                c7748q.mo11668a(z9, interfaceC5238g);
            }
        } else {
            this.f46239a = i11;
            byte[] bArr2 = new byte[i11];
            this.f46241c = bArr2;
            byte[] bArr3 = new byte[i11];
            this.f46242d = bArr3;
            System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
            if (interfaceC5238g != null) {
                c7748q.mo11668a(z9, interfaceC5238g);
            }
        }
        this.f46244f = true;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return "GOST3412_2015/CBC";
    }

    /* JADX INFO: renamed from: c */
    public final void m21754c(byte[] bArr) {
        byte[] bArr2 = this.f46241c;
        int i11 = this.f46239a - this.f46240b;
        byte[] bArr3 = new byte[i11];
        System.arraycopy(bArr2, bArr2.length - i11, bArr3, 0, i11);
        System.arraycopy(bArr3, 0, this.f46241c, 0, i11);
        System.arraycopy(bArr, 0, this.f46241c, i11, this.f46239a - i11);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return this.f46240b;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        C7748q c7748q = this.f46243e;
        int length = this.f46240b;
        if (this.f46245s) {
            byte[] bArrM2658s = AbstractC1064d.m2658s(length, this.f46241c);
            if (bArr.length < length + i11) {
                length = bArr.length - i11;
            }
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, i11, bArr3, 0, length);
            byte[] bArr4 = new byte[length];
            for (int i13 = 0; i13 < length; i13++) {
                bArr4[i13] = (byte) (bArr3[i13] ^ bArrM2658s[i13]);
            }
            byte[] bArr5 = new byte[length];
            c7748q.mo11674q(bArr4, bArr5, 0, 0);
            System.arraycopy(bArr5, 0, bArr2, i12, length);
            if (bArr2.length > i12 + length) {
                m21754c(bArr5);
            }
            return length;
        }
        byte[] bArrM2658s2 = AbstractC1064d.m2658s(length, this.f46241c);
        if (bArr.length < length + i11) {
            length = bArr.length - i11;
        }
        byte[] bArr6 = new byte[length];
        System.arraycopy(bArr, i11, bArr6, 0, length);
        byte[] bArr7 = new byte[length];
        c7748q.mo11674q(bArr6, bArr7, 0, 0);
        byte[] bArr8 = new byte[length];
        for (int i14 = 0; i14 < length; i14++) {
            bArr8[i14] = (byte) (bArr7[i14] ^ bArrM2658s2[i14]);
        }
        System.arraycopy(bArr8, 0, bArr2, i12, length);
        if (bArr2.length > i12 + length) {
            m21754c(bArr6);
        }
        return length;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
        if (this.f46244f) {
            byte[] bArr = this.f46242d;
            System.arraycopy(bArr, 0, this.f46241c, 0, bArr.length);
        }
    }
}
