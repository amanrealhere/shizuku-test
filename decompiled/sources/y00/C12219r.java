package y00;

import c10.C1344e1;
import h00.AbstractC5251m0;
import h00.C5231c0;
import h00.C5258q;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.util.Arrays;

/* JADX INFO: renamed from: y00.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C12219r extends AbstractC5251m0 {

    /* JADX INFO: renamed from: b */
    public final byte[] f46337b;

    /* JADX INFO: renamed from: c */
    public final byte[] f46338c;

    /* JADX INFO: renamed from: d */
    public final byte[] f46339d;

    /* JADX INFO: renamed from: e */
    public int f46340e;

    /* JADX INFO: renamed from: f */
    public boolean f46341f;

    /* JADX INFO: renamed from: s */
    public final InterfaceC5232d f46342s;

    public C12219r(InterfaceC5232d interfaceC5232d) {
        super(interfaceC5232d);
        this.f46342s = interfaceC5232d;
        this.f46337b = new byte[interfaceC5232d.mo11673p()];
        this.f46338c = new byte[interfaceC5232d.mo11673p()];
        this.f46339d = new byte[interfaceC5232d.mo11673p()];
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        this.f46341f = true;
        if (!(interfaceC5238g instanceof C1344e1)) {
            throw new IllegalArgumentException("invalid parameter passed");
        }
        C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
        byte[] bArr = c1344e1.f5515a;
        byte[] bArr2 = this.f46337b;
        int length = bArr2.length - bArr.length;
        Arrays.fill(bArr2, (byte) 0);
        System.arraycopy(bArr, 0, bArr2, length, bArr.length);
        InterfaceC5238g interfaceC5238g2 = c1344e1.f5516b;
        if (interfaceC5238g2 != null) {
            this.f46342s.mo11668a(true, interfaceC5238g2);
        }
        reset();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return this.f46342s.mo11669b() + "/KCTR";
    }

    @Override // h00.AbstractC5251m0
    /* JADX INFO: renamed from: e */
    public final byte mo12718e(byte b9) {
        int i11 = this.f46340e;
        byte[] bArr = this.f46338c;
        byte[] bArr2 = this.f46339d;
        if (i11 != 0) {
            int i12 = i11 + 1;
            this.f46340e = i12;
            byte b11 = (byte) (b9 ^ bArr2[i11]);
            if (i12 == bArr.length) {
                this.f46340e = 0;
            }
            return b11;
        }
        int i13 = 0;
        while (i13 < bArr.length) {
            int i14 = i13 + 1;
            byte b12 = (byte) (bArr[i13] + 1);
            bArr[i13] = b12;
            if (b12 != 0) {
                break;
            }
            i13 = i14;
        }
        this.f46342s.mo11674q(bArr, bArr2, 0, 0);
        int i15 = this.f46340e;
        this.f46340e = i15 + 1;
        return (byte) (bArr2[i15] ^ b9);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return this.f46342s.mo11673p();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        int length = bArr.length - i11;
        InterfaceC5232d interfaceC5232d = this.f46342s;
        if (length < interfaceC5232d.mo11673p()) {
            throw new C5258q("input buffer too short");
        }
        if (bArr2.length - i12 < interfaceC5232d.mo11673p()) {
            throw new C5231c0("output buffer too short");
        }
        mo12717d(bArr, i11, interfaceC5232d.mo11673p(), bArr2, i12);
        return interfaceC5232d.mo11673p();
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
        boolean z9 = this.f46341f;
        InterfaceC5232d interfaceC5232d = this.f46342s;
        if (z9) {
            interfaceC5232d.mo11674q(this.f46337b, this.f46338c, 0, 0);
        }
        interfaceC5232d.reset();
        this.f46340e = 0;
    }
}
