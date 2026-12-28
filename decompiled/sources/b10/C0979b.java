package b10;

import c10.C1334b0;
import h00.AbstractC5254o;
import h00.C5236f;
import h00.C5248l;
import h00.C5250m;
import h00.C5265x;
import h00.InterfaceC5228b;
import java.security.SecureRandom;

/* JADX INFO: renamed from: b10.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C0979b implements InterfaceC0978a, InterfaceC5228b {

    /* JADX INFO: renamed from: a */
    public SecureRandom f4113a;

    @Override // h00.InterfaceC5228b
    /* JADX INFO: renamed from: K */
    public void mo2525K(C5236f c5236f) {
        this.f4113a = c5236f.f24422a;
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: l */
    public int mo2522l(int i11, byte[] bArr) {
        byte length = (byte) (bArr.length - i11);
        while (i11 < bArr.length - 1) {
            bArr[i11] = (byte) this.f4113a.nextInt();
            i11++;
        }
        bArr[i11] = length;
        return length;
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: n */
    public int mo2523n(byte[] bArr) throws C5265x {
        int i11 = bArr[bArr.length - 1] & 255;
        if ((((bArr.length - i11) | (i11 - 1)) >> 31) == 0) {
            return i11;
        }
        throw new C5265x("pad block corrupted");
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: s */
    public void mo2524s(SecureRandom secureRandom) {
        if (secureRandom == null) {
            secureRandom = AbstractC5254o.m12722b();
        } else {
            ThreadLocal threadLocal = AbstractC5254o.f24432a;
        }
        this.f4113a = secureRandom;
    }

    @Override // h00.InterfaceC5228b
    /* JADX INFO: renamed from: u */
    public C5250m mo2526u() {
        C1334b0 c1334b0 = new C1334b0(this.f4113a);
        return new C5250m(c1334b0.m3044a(), c1334b0);
    }
}
