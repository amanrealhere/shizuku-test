package j00;

import a20.C0072c;
import b50.AbstractC1064d;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import g00.C4999c;
import h00.C5231c0;
import h00.InterfaceC5261t;
import h00.InterfaceC5262u;
import java.io.IOException;
import l00.C6515z;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8783q;
import p410qz.C8805x0;

/* JADX INFO: renamed from: j00.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5976b implements InterfaceC5261t {

    /* JADX INFO: renamed from: a */
    public final C6515z f26813a;

    /* JADX INFO: renamed from: b */
    public C8783q f26814b;

    /* JADX INFO: renamed from: c */
    public int f26815c;

    /* JADX INFO: renamed from: d */
    public byte[] f26816d;

    /* JADX INFO: renamed from: e */
    public byte[] f26817e;

    public C5976b(C6515z c6515z) {
        this.f26813a = c6515z;
    }

    @Override // h00.InterfaceC5261t
    /* JADX INFO: renamed from: f */
    public final void mo535f(InterfaceC5262u interfaceC5262u) {
        C5975a c5975a = (C5975a) interfaceC5262u;
        this.f26814b = c5975a.f26809a;
        this.f26815c = c5975a.f26810b;
        this.f26816d = c5975a.f26811c;
        this.f26817e = c5975a.f26812d;
    }

    @Override // h00.InterfaceC5261t
    /* JADX INFO: renamed from: h */
    public final int mo537h(int i11, byte[] bArr) {
        C5976b c5976b = this;
        if (bArr.length - i11 < 0) {
            throw new C5231c0("output buffer too small");
        }
        C6515z c6515z = c5976b.f26813a;
        c6515z.reset();
        if (i11 > ((long) 20) * SeslTokenColorPrimitives.basic_token_gray_white) {
            throw new IllegalArgumentException("Output length too large");
        }
        byte[] bArr2 = new byte[4];
        C4999c c4999c = new C4999c(c5976b.f26814b, C8805x0.m18054C(bArr2));
        byte[] bArr3 = c5976b.f26817e;
        C8805x0 c8805x0M18054C = bArr3 == null ? null : C8805x0.m18054C(bArr3);
        C8805x0 c8805x0M18054C2 = C8805x0.m18054C(AbstractC1064d.m2617E(c5976b.f26815c));
        if (c8805x0M18054C2 == null) {
            throw new NullPointerException("'suppPubInfo' cannot be null");
        }
        C0072c c0072c = new C0072c(c6515z, 4, false);
        int i12 = 0;
        int i13 = i11;
        int i14 = 0;
        int i15 = 0;
        while (i13 > 0) {
            byte[] bArr4 = c5976b.f26816d;
            c6515z.mo11227e(i12, bArr4.length, bArr4);
            i14++;
            try {
                AbstractC1064d.m2616D(i14, bArr2);
                C8756h c8756h = new C8756h(3);
                c8756h.m17969a(c4999c);
                if (c8805x0M18054C != null) {
                    c8756h.m17969a(new C8746d1(true, 0, c8805x0M18054C));
                }
                c8756h.m17969a(new C8746d1(true, 2, c8805x0M18054C2));
                C8737a1 c8737a1 = new C8737a1(c8756h);
                c8737a1.f36616c = -1;
                c8737a1.m18031t(c0072c, "DER");
                if (i13 < 20) {
                    byte[] bArr5 = new byte[20];
                    c6515z.mo11225c(0, bArr5);
                    System.arraycopy(bArr5, 0, bArr, i15, i13);
                    return i11;
                }
                c6515z.mo11225c(i15, bArr);
                i15 += 20;
                i13 -= 20;
                i12 = 0;
                c5976b = this;
            } catch (IOException e2) {
                throw AbstractC1064d.m2613A(e2, "unable to encode parameter info");
            }
        }
        return i11;
    }
}
