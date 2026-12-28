package q00;

import c10.AbstractC1348g;
import h00.AbstractC5254o;
import h00.C5236f;
import h00.C5248l;

/* JADX INFO: renamed from: q00.d */
/* JADX INFO: loaded from: classes2.dex */
public class C8474d extends C5236f {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f35953c;

    @Override // h00.C5236f
    /* JADX INFO: renamed from: a */
    public byte[] mo12712a() {
        switch (this.f35953c) {
            case 0:
                byte[] bArr = new byte[8];
                do {
                    this.f24422a.nextBytes(bArr);
                    AbstractC1348g.m3050c(bArr);
                } while (AbstractC1348g.m3049b(0, bArr));
                return bArr;
            default:
                byte[] bArrMo12712a = super.mo12712a();
                if (bArrMo12712a.length != 32) {
                    throw new IllegalArgumentException("Poly1305 key must be 256 bits.");
                }
                bArrMo12712a[3] = (byte) (bArrMo12712a[3] & 15);
                bArrMo12712a[7] = (byte) (bArrMo12712a[7] & 15);
                bArrMo12712a[11] = (byte) (bArrMo12712a[11] & 15);
                bArrMo12712a[15] = (byte) (bArrMo12712a[15] & 15);
                bArrMo12712a[4] = (byte) (bArrMo12712a[4] & (-4));
                bArrMo12712a[8] = (byte) (bArrMo12712a[8] & (-4));
                bArrMo12712a[12] = (byte) (bArrMo12712a[12] & (-4));
                return bArrMo12712a;
        }
    }

    @Override // h00.C5236f
    /* JADX INFO: renamed from: b */
    public void mo12713b(C5236f c5236f) {
        switch (this.f35953c) {
            case 0:
                super.mo12713b(c5236f);
                int i11 = this.f24423b;
                if (i11 == 0 || i11 == 7) {
                    this.f24423b = 8;
                } else if (i11 != 8) {
                    throw new IllegalArgumentException("DES key must be 64 bits long.");
                }
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                return;
            default:
                super.mo12713b(new C5236f(256, c5236f.f24422a));
                return;
        }
    }
}
