package u40;

import b50.AbstractC1064d;
import java.io.IOException;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p410qz.C8783q;
import p578y9.AbstractC12503la;
import p578y9.AbstractC12565p0;
import v30.C10664e;
import v30.C10678s;
import v30.C10680u;

/* JADX INFO: renamed from: u40.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C10033c implements PrivateKey {

    /* JADX INFO: renamed from: a */
    public transient C10680u f41056a;

    /* JADX INFO: renamed from: b */
    public transient C8783q f41057b;

    /* JADX INFO: renamed from: c */
    public transient AbstractC8804x f41058c;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10033c)) {
            return false;
        }
        C10033c c10033c = (C10033c) obj;
        return AbstractC1064d.m2657r(this.f41056a.m20019a(), c10033c.f41056a.m20019a()) & this.f41057b.m18033x(c10033c.f41057b);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f41056a, this.f41058c).getEncoded();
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
        C10680u c10680u = this.f41056a;
        C10678s c10678s = c10680u.f42654c;
        byte[] bArrM22010b = AbstractC12503la.m22010b(AbstractC12503la.m22010b(c10680u.f42658s));
        byte[] bArrM22010b2 = AbstractC12503la.m22010b(AbstractC12503la.m22010b(this.f41056a.f42657f));
        int i11 = c10678s.f42642g;
        C10664e c10664e = c10678s.f42636a;
        int i12 = 0;
        int i13 = c10664e != null ? c10664e.f42584a : 0;
        if (bArrM22010b.length != i11) {
            throw new IllegalArgumentException("length of root must be equal to length of digest");
        }
        if (bArrM22010b2.length != i11) {
            throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
        }
        C8783q c8783q = this.f41057b;
        try {
            int iM2664y = AbstractC1064d.m2664y(c8783q.f36700a);
            if (i13 != 0) {
                bArr = new byte[i11 + 4 + i11];
                AbstractC1064d.m2615C(i13, 0, bArr);
                i12 = 4;
            } else {
                bArr = new byte[i11 + i11];
            }
            AbstractC12503la.m22012d(i12, bArr, bArrM22010b);
            AbstractC12503la.m22012d(i12 + i11, bArr, bArrM22010b2);
            return (AbstractC1064d.m2664y(bArr) * 37) + iM2664y;
        } catch (IOException unused) {
            return AbstractC1064d.m2664y(c8783q.f36700a);
        }
    }
}
