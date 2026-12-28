package c10;

import a30.AbstractC0084a;
import b50.AbstractC1064d;
import h10.AbstractC5273b;
import h10.C5272a;
import p115e8.C4206c;
import p115e8.C4208e;

/* JADX INFO: renamed from: c10.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1400x0 extends AbstractC0084a {

    /* JADX INFO: renamed from: H */
    public final byte[] f5674H;

    /* JADX INFO: renamed from: L */
    public final byte[] f5675L;

    /* JADX INFO: renamed from: M */
    public final byte[] f5676M;

    /* JADX INFO: renamed from: Q */
    public final int f5677Q;

    /* JADX INFO: renamed from: c */
    public final byte[] f5678c;

    /* JADX INFO: renamed from: d */
    public final byte[] f5679d;

    /* JADX INFO: renamed from: e */
    public final byte[] f5680e;

    /* JADX INFO: renamed from: f */
    public final byte[] f5681f;

    /* JADX INFO: renamed from: s */
    public final byte[] f5682s;

    public C1400x0(C1397w0 c1397w0, byte[] bArr, C1403y0 c1403y0) {
        super((Object) c1397w0, true);
        C5272a c5272aM12745d = C5272a.m12745d(c1397w0, null);
        int i11 = c5272aM12745d.f24471e;
        int i12 = c5272aM12745d.f24473g;
        int i13 = c5272aM12745d.f24472f;
        if (bArr.length == 32) {
            byte[][] bArrM12747b = c5272aM12745d.m12747b(bArr);
            this.f5678c = bArrM12747b[0];
            this.f5679d = bArrM12747b[1];
            this.f5680e = bArrM12747b[2];
            this.f5681f = bArrM12747b[3];
            this.f5682s = bArrM12747b[4];
            this.f5674H = bArrM12747b[5];
            this.f5675L = bArrM12747b[6];
            this.f5676M = bArrM12747b[7];
        } else {
            byte[] bArrM2659t = AbstractC1064d.m2659t(0, 32, bArr);
            this.f5678c = bArrM2659t;
            this.f5679d = AbstractC1064d.m2659t(32, 64, bArr);
            this.f5680e = AbstractC1064d.m2659t(64, 128, bArr);
            int i14 = (i12 * i11) + 128;
            byte[] bArrM2659t2 = AbstractC1064d.m2659t(128, i14, bArr);
            this.f5681f = bArrM2659t2;
            int i15 = (i11 * i13) + i14;
            byte[] bArrM2659t3 = AbstractC1064d.m2659t(i14, i15, bArr);
            this.f5682s = bArrM2659t3;
            byte[] bArrM2659t4 = AbstractC1064d.m2659t(i15, (i13 * 416) + i15, bArr);
            this.f5674H = bArrM2659t4;
            C4208e c4208e = new C4208e(c5272aM12745d);
            C4206c c4206c = new C4206c(c5272aM12745d, i12);
            C4206c c4206c2 = new C4206c(c5272aM12745d, i13);
            C4206c c4206c3 = new C4206c(c5272aM12745d, i13);
            C4206c c4206c4 = new C4206c(c5272aM12745d, i13);
            AbstractC5273b.m12753d(c4206c4, c4206c, c4206c2, bArrM2659t4, bArrM2659t2, bArrM2659t3, c5272aM12745d);
            c4208e.m11661R(bArrM2659t);
            C4206c c4206c5 = new C4206c(c5272aM12745d, i12);
            c4206c.m11607N(c4206c5);
            c4206c5.m11617Y();
            c4208e.m11665X(c4206c3, c4206c5);
            c4206c3.m11619a0();
            c4206c3.m11611S();
            c4206c3.m11599E(c4206c2);
            c4206c3.m11606M();
            c4206c3.m11618Z(c4206c4);
            this.f5675L = AbstractC5273b.m12752c(c4206c3, c5272aM12745d);
            this.f5676M = null;
        }
        if (c1403y0 != null && !AbstractC1064d.m2657r(this.f5675L, AbstractC1064d.m2647h(c1403y0.f5686d))) {
            throw new IllegalArgumentException("passed in public key does not match private values");
        }
        this.f5677Q = this.f5676M != null ? 0 : 2;
    }

    /* JADX INFO: renamed from: a */
    public final C1400x0 m3062a(int i11) {
        if (this.f5677Q == i11) {
            return this;
        }
        if (i11 == 0 || i11 == 1) {
            if (this.f5676M == null) {
                throw new IllegalStateException("no seed available");
            }
        } else if (i11 != 2) {
            throw new IllegalArgumentException("unknown format");
        }
        return new C1400x0(this, i11);
    }

    public final byte[] getEncoded() {
        return AbstractC1064d.m2655p(new byte[][]{this.f5678c, this.f5679d, this.f5680e, this.f5681f, this.f5682s, this.f5674H});
    }

    public C1400x0(C1397w0 c1397w0, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, byte[] bArr8) {
        super((Object) c1397w0, true);
        this.f5678c = AbstractC1064d.m2647h(bArr);
        this.f5679d = AbstractC1064d.m2647h(bArr2);
        this.f5680e = AbstractC1064d.m2647h(bArr3);
        this.f5681f = AbstractC1064d.m2647h(bArr4);
        this.f5682s = AbstractC1064d.m2647h(bArr5);
        this.f5674H = AbstractC1064d.m2647h(bArr6);
        this.f5675L = AbstractC1064d.m2647h(bArr7);
        this.f5676M = AbstractC1064d.m2647h(bArr8);
        this.f5677Q = bArr8 != null ? 0 : 2;
    }

    public C1400x0(C1400x0 c1400x0, int i11) {
        super(c1400x0.f220b, true);
        this.f5678c = c1400x0.f5678c;
        this.f5679d = c1400x0.f5679d;
        this.f5680e = c1400x0.f5680e;
        this.f5681f = c1400x0.f5681f;
        this.f5682s = c1400x0.f5682s;
        this.f5674H = c1400x0.f5674H;
        this.f5675L = c1400x0.f5675L;
        this.f5676M = c1400x0.f5676M;
        this.f5677Q = i11;
    }
}
