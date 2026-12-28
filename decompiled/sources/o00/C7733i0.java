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

/* JADX INFO: renamed from: o00.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7733i0 implements InterfaceC5232d {

    /* JADX INFO: renamed from: a */
    public int f32329a;

    /* JADX INFO: renamed from: b */
    public int f32330b;

    /* JADX INFO: renamed from: c */
    public int f32331c;

    /* JADX INFO: renamed from: d */
    public int f32332d;

    /* JADX INFO: renamed from: e */
    public boolean f32333e;

    /* JADX INFO: renamed from: f */
    public boolean f32334f;

    /* JADX INFO: renamed from: c */
    public static int m16358c(int i11, byte[] bArr) {
        int i12 = ((bArr[i11 + 1] & 255) << 16) | (bArr[i11] << 24);
        return (bArr[i11 + 3] & 255) | i12 | ((bArr[i11 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: d */
    public static void m16359d(int i11, int i12, byte[] bArr) {
        bArr[i12] = (byte) (i11 >>> 24);
        bArr[i12 + 1] = (byte) (i11 >>> 16);
        bArr[i12 + 2] = (byte) (i11 >>> 8);
        bArr[i12 + 3] = (byte) i11;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameter passed to TEA init - "));
        }
        this.f32334f = z9;
        this.f32333e = true;
        byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
        if (bArr.length != 16) {
            throw new IllegalArgumentException("Key size must be 128 bits.");
        }
        this.f32329a = m16358c(0, bArr);
        this.f32330b = m16358c(4, bArr);
        this.f32331c = m16358c(8, bArr);
        this.f32332d = m16358c(12, bArr);
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return "TEA";
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return 8;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        if (!this.f32333e) {
            throw new IllegalStateException("TEA not initialised");
        }
        if (i11 + 8 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        if (i12 + 8 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        int i13 = 0;
        if (this.f32334f) {
            int iM16358c = m16358c(i11, bArr);
            int iM16358c2 = m16358c(i11 + 4, bArr);
            int i14 = 0;
            while (i13 != 32) {
                i14 -= 1640531527;
                iM16358c += (((iM16358c2 << 4) + this.f32329a) ^ (iM16358c2 + i14)) ^ ((iM16358c2 >>> 5) + this.f32330b);
                iM16358c2 += (((iM16358c << 4) + this.f32331c) ^ (iM16358c + i14)) ^ ((iM16358c >>> 5) + this.f32332d);
                i13++;
            }
            m16359d(iM16358c, i12, bArr2);
            m16359d(iM16358c2, i12 + 4, bArr2);
            return 8;
        }
        int iM16358c3 = m16358c(i11, bArr);
        int iM16358c4 = m16358c(i11 + 4, bArr);
        int i15 = -957401312;
        while (i13 != 32) {
            iM16358c4 -= (((iM16358c3 << 4) + this.f32331c) ^ (iM16358c3 + i15)) ^ ((iM16358c3 >>> 5) + this.f32332d);
            iM16358c3 -= (((iM16358c4 << 4) + this.f32329a) ^ (iM16358c4 + i15)) ^ ((iM16358c4 >>> 5) + this.f32330b);
            i15 += 1640531527;
            i13++;
        }
        m16359d(iM16358c3, i12, bArr2);
        m16359d(iM16358c4, i12 + 4, bArr2);
        return 8;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
    }
}
