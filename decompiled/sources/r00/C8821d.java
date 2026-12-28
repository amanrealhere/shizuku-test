package r00;

import aq.C0726b0;
import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.AbstractC1333b;
import c10.C1384s;
import c10.C1398w1;
import c10.C1402y;
import c10.C1404y1;
import h00.C5250m;
import h00.InterfaceC5243i0;
import java.util.Arrays;

/* JADX INFO: renamed from: r00.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C8821d {

    /* JADX INFO: renamed from: a */
    public final short f36782a;

    /* JADX INFO: renamed from: b */
    public final C8819b f36783b;

    /* JADX INFO: renamed from: c */
    public final C8820c f36784c = new C8820c(1);

    /* JADX INFO: renamed from: d */
    public final short f36785d = 16;

    public C8821d(short s5) {
        this.f36782a = s5;
        this.f36783b = new C8819b(s5);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC1333b m18069a(byte[] bArr) {
        C8819b c8819b = this.f36783b;
        C1384s c1384s = c8819b.f36778g;
        if (bArr == null) {
            throw new NullPointerException("'pkEncoded' cannot be null");
        }
        if (bArr.length != c8819b.f36777f) {
            throw new IllegalArgumentException("'pkEncoded' has invalid length");
        }
        short s5 = c8819b.f36774c;
        if (s5 == 32) {
            return new C1398w1(bArr);
        }
        if (s5 == 33) {
            return new C1404y1(bArr);
        }
        if (s5 != 16) {
            throw new IllegalStateException("invalid kem id");
        }
        if (bArr[0] == 4) {
            return new C1402y(c1384s.f5640a.m13765g(bArr), c1384s);
        }
        throw new IllegalArgumentException("'pkEncoded' has invalid format");
    }

    /* JADX INFO: renamed from: b */
    public final C8822e m18070b(AbstractC1333b abstractC1333b, byte[] bArr) {
        C8819b c8819b = this.f36783b;
        C5250m c5250mMo2526u = c8819b.f36772a.mo2526u();
        InterfaceC5243i0 interfaceC5243i0 = c8819b.f36773b;
        interfaceC5243i0.mo12714a((AbstractC1333b) c5250mMo2526u.f24429b);
        byte[] bArr2 = new byte[interfaceC5243i0.mo12716c()];
        interfaceC5243i0.mo12715b(abstractC1333b, bArr2, 0);
        byte[] bArrM18066a = c8819b.m18066a((AbstractC1333b) c5250mMo2526u.f24428a);
        byte[] bArrM2652m = AbstractC1064d.m2652m(bArrM18066a, c8819b.m18066a(abstractC1333b));
        byte[] bArrM2676d = AbstractC1071k.m2676d("KEM");
        byte[] bArr3 = new byte[2];
        AbstractC1064d.m2634V(c8819b.f36774c, bArr3, 0);
        byte[] bArrM2652m2 = AbstractC1064d.m2652m(bArrM2676d, bArr3);
        byte[][] bArr4 = {c8819b.f36775d.m18067a(c8819b.f36776e, "shared_secret", c8819b.f36775d.m18068b(null, bArrM2652m2, "eae_prk", bArr2), bArrM2652m2, bArrM2652m), bArrM18066a};
        byte[] bArr5 = bArr4[0];
        boolean zEquals = Arrays.equals((byte[]) null, (byte[]) null);
        if ((!zEquals) != (!Arrays.equals((byte[]) null, (byte[]) null))) {
            throw new IllegalArgumentException("Inconsistent PSK inputs");
        }
        if (!zEquals) {
            throw new IllegalArgumentException("PSK input provided when not needed");
        }
        byte[] bArrM2676d2 = AbstractC1071k.m2676d("HPKE");
        byte[] bArr6 = new byte[2];
        AbstractC1064d.m2634V(this.f36782a, bArr6, 0);
        byte[] bArr7 = new byte[2];
        AbstractC1064d.m2634V((short) 1, bArr7, 0);
        byte[] bArr8 = new byte[2];
        AbstractC1064d.m2634V((short) 1, bArr8, 0);
        byte[] bArrM2654o = AbstractC1064d.m2654o(bArrM2676d2, bArr6, bArr7, bArr8);
        C8820c c8820c = this.f36784c;
        byte[] bArrM2653n = AbstractC1064d.m2653n(new byte[]{0}, c8820c.m18068b(null, bArrM2654o, "psk_id_hash", null), c8820c.m18068b(null, bArrM2654o, "info_hash", bArr));
        byte[] bArrM18068b = c8820c.m18068b(bArr5, bArrM2654o, "secret", null);
        return new C8822e(new C0726b0(new C8818a(this.f36784c.m18067a(this.f36785d, "key", bArrM18068b, bArrM2654o, bArrM2653n), this.f36784c.m18067a(12, "base_nonce", bArrM18068b, bArrM2654o, bArrM2653n)), c8820c, c8820c.m18067a(c8820c.f36781b, "exp", bArrM18068b, bArrM2654o, bArrM2653n), bArrM2654o, 24), bArr4[1]);
    }
}
