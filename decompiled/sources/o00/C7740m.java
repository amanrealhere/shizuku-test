package o00;

import c10.C1388t0;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: o00.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C7740m extends AbstractC7736k implements InterfaceC5232d {

    /* JADX INFO: renamed from: i2 */
    public boolean f32387i2;

    /* JADX INFO: renamed from: Z */
    public int[] f32385Z = null;

    /* JADX INFO: renamed from: V1 */
    public int[] f32384V1 = null;

    /* JADX INFO: renamed from: h2 */
    public int[] f32386h2 = null;

    public C7740m() {
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameter passed to DESede init - "));
        }
        byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
        if (bArr.length != 24 && bArr.length != 16) {
            throw new IllegalArgumentException("key size must be 16 or 24 bytes.");
        }
        this.f32387i2 = z9;
        byte[] bArr2 = new byte[8];
        System.arraycopy(bArr, 0, bArr2, 0, 8);
        this.f32385Z = mo16361d(bArr2, z9);
        byte[] bArr3 = new byte[8];
        System.arraycopy(bArr, 8, bArr3, 0, 8);
        this.f32384V1 = mo16361d(bArr3, !z9);
        if (bArr.length == 24) {
            byte[] bArr4 = new byte[8];
            System.arraycopy(bArr, 16, bArr4, 0, 8);
            this.f32386h2 = mo16361d(bArr4, z9);
        } else {
            this.f32386h2 = this.f32385Z;
        }
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return "DESede";
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return 8;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        int[] iArr = this.f32385Z;
        if (iArr == null) {
            throw new IllegalStateException("DESede engine not initialised");
        }
        if (i11 + 8 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        if (i12 + 8 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        byte[] bArr3 = new byte[8];
        if (this.f32387i2) {
            mo16360c(iArr, bArr, i11, bArr3, 0);
            mo16360c(this.f32384V1, bArr3, 0, bArr3, 0);
            mo16360c(this.f32386h2, bArr3, 0, bArr2, i12);
            return 8;
        }
        mo16360c(this.f32386h2, bArr, i11, bArr3, 0);
        mo16360c(this.f32384V1, bArr3, 0, bArr3, 0);
        mo16360c(this.f32385Z, bArr3, 0, bArr2, i12);
        return 8;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
    }
}
