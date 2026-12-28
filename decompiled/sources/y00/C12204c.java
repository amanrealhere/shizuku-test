package y00;

import c10.C1344e1;
import h00.AbstractC5260s;
import h00.C5258q;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.util.Arrays;

/* JADX INFO: renamed from: y00.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12204c extends AbstractC5260s {

    /* JADX INFO: renamed from: a */
    public final byte[] f46187a;

    /* JADX INFO: renamed from: b */
    public byte[] f46188b;

    /* JADX INFO: renamed from: c */
    public byte[] f46189c;

    /* JADX INFO: renamed from: d */
    public final int f46190d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC5232d f46191e;

    /* JADX INFO: renamed from: f */
    public boolean f46192f;

    public C12204c(InterfaceC5232d interfaceC5232d) {
        this.f46191e = interfaceC5232d;
        int iMo11673p = interfaceC5232d.mo11673p();
        this.f46190d = iMo11673p;
        this.f46187a = new byte[iMo11673p];
        this.f46188b = new byte[iMo11673p];
        this.f46189c = new byte[iMo11673p];
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        boolean z11 = this.f46192f;
        this.f46192f = z9;
        boolean z12 = interfaceC5238g instanceof C1344e1;
        byte[] bArr = this.f46187a;
        if (z12) {
            C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
            byte[] bArr2 = c1344e1.f5515a;
            if (bArr2.length != this.f46190d) {
                throw new IllegalArgumentException("initialisation vector must be the same length as block size");
            }
            System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
            interfaceC5238g = c1344e1.f5516b;
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        reset();
        if (interfaceC5238g != null) {
            this.f46191e.mo11668a(z9, interfaceC5238g);
        } else if (z11 != z9) {
            throw new IllegalArgumentException("cannot change encrypting state without providing key.");
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return this.f46191e.mo11669b() + "/CBC";
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return this.f46191e.mo11673p();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        boolean z9 = this.f46192f;
        InterfaceC5232d interfaceC5232d = this.f46191e;
        int i13 = this.f46190d;
        if (z9) {
            if (i11 + i13 > bArr.length) {
                throw new C5258q("input buffer too short");
            }
            for (int i14 = 0; i14 < i13; i14++) {
                byte[] bArr3 = this.f46188b;
                bArr3[i14] = (byte) (bArr3[i14] ^ bArr[i11 + i14]);
            }
            int iMo11674q = interfaceC5232d.mo11674q(this.f46188b, bArr2, 0, i12);
            byte[] bArr4 = this.f46188b;
            System.arraycopy(bArr2, i12, bArr4, 0, bArr4.length);
            return iMo11674q;
        }
        if (i11 + i13 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        System.arraycopy(bArr, i11, this.f46189c, 0, i13);
        int iMo11674q2 = interfaceC5232d.mo11674q(bArr, bArr2, i11, i12);
        for (int i15 = 0; i15 < i13; i15++) {
            int i16 = i12 + i15;
            bArr2[i16] = (byte) (bArr2[i16] ^ this.f46188b[i15]);
        }
        byte[] bArr5 = this.f46188b;
        this.f46188b = this.f46189c;
        this.f46189c = bArr5;
        return iMo11674q2;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
        byte[] bArr = this.f46188b;
        byte[] bArr2 = this.f46187a;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        Arrays.fill(this.f46189c, (byte) 0);
        this.f46191e.reset();
    }
}
