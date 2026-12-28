package q00;

import c10.AbstractC1348g;
import h00.AbstractC5254o;
import h00.C5236f;
import h00.C5248l;

/* JADX INFO: renamed from: q00.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C8475e extends C8474d {
    @Override // q00.C8474d, h00.C5236f
    /* JADX INFO: renamed from: a */
    public final byte[] mo12712a() {
        int i11 = this.f24423b;
        byte[] bArr = new byte[i11];
        int i12 = 0;
        while (true) {
            this.f24422a.nextBytes(bArr);
            AbstractC1348g.m3050c(bArr);
            i12++;
            if (i12 >= 20) {
                break;
            }
            int i13 = 0;
            while (true) {
                if (i13 >= i11) {
                    if (!AbstractC1348g.m3048a(bArr)) {
                        break;
                    }
                    break;
                }
                if (AbstractC1348g.m3049b(i13, bArr)) {
                    break;
                }
                i13 += 8;
            }
        }
        for (int i14 = 0; i14 < i11; i14 += 8) {
            if (AbstractC1348g.m3049b(i14, bArr)) {
                throw new IllegalStateException("Unable to generate DES-EDE key");
            }
        }
        if (AbstractC1348g.m3048a(bArr)) {
            return bArr;
        }
        throw new IllegalStateException("Unable to generate DES-EDE key");
    }

    @Override // q00.C8474d, h00.C5236f
    /* JADX INFO: renamed from: b */
    public final void mo12713b(C5236f c5236f) {
        this.f24422a = c5236f.f24422a;
        int i11 = (c5236f.f24423b + 7) / 8;
        this.f24423b = i11;
        if (i11 == 0 || i11 == 21) {
            this.f24423b = 24;
        } else if (i11 == 14) {
            this.f24423b = 16;
        } else if (i11 != 24 && i11 != 16) {
            throw new IllegalArgumentException("DESede key must be 192 or 128 bits long.");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }
}
