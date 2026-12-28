package u40;

import b50.AbstractC1064d;
import java.io.IOException;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p410qz.C8783q;
import p578y9.AbstractC12503la;
import p578y9.AbstractC12565p0;
import v30.C10663d;
import v30.C10673n;
import v30.C10675p;
import v30.C10678s;

/* JADX INFO: renamed from: u40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10031a implements PrivateKey {

    /* JADX INFO: renamed from: a */
    public transient C8783q f41051a;

    /* JADX INFO: renamed from: b */
    public transient C10675p f41052b;

    /* JADX INFO: renamed from: c */
    public transient AbstractC8804x f41053c;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10031a)) {
            return false;
        }
        C10031a c10031a = (C10031a) obj;
        return AbstractC1064d.m2657r(this.f41052b.m20016a(), c10031a.f41052b.m20016a()) & this.f41051a.m18033x(c10031a.f41051a);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f41052b, this.f41053c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        byte[] bArr;
        C10675p c10675p = this.f41052b;
        C10673n c10673n = c10675p.f42624c;
        byte[] bArrM22010b = AbstractC12503la.m22010b(AbstractC12503la.m22010b(c10675p.f42628s));
        byte[] bArrM22010b2 = AbstractC12503la.m22010b(AbstractC12503la.m22010b(this.f41052b.f42627f));
        C10678s c10678s = c10673n.f42609b;
        String str = c10678s.f42641f;
        int i11 = c10678s.f42642g;
        C10663d c10663d = c10673n.f42608a;
        int i12 = 0;
        int i13 = c10663d != null ? c10663d.f42581a : 0;
        if (bArrM22010b.length != i11) {
            throw new IllegalArgumentException("length of root must be equal to length of digest");
        }
        if (bArrM22010b2.length != i11) {
            throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
        }
        int iM2664y = AbstractC1064d.m2664y(this.f41051a.f36700a);
        int i14 = c10678s.f42642g;
        if (i13 != 0) {
            bArr = new byte[i14 + 4 + i14];
            AbstractC1064d.m2615C(i13, 0, bArr);
            i12 = 4;
        } else {
            bArr = new byte[i14 + i14];
        }
        AbstractC12503la.m22012d(i12, bArr, bArrM22010b);
        AbstractC12503la.m22012d(i12 + i14, bArr, bArrM22010b2);
        return (AbstractC1064d.m2664y(bArr) * 37) + iM2664y;
    }
}
