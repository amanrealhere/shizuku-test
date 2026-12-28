package c40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;
import y20.C12260b;
import y20.C12261c;
import y20.C12262d;

/* JADX INFO: renamed from: c40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C1546a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C12261c f6308a;

    /* JADX INFO: renamed from: b */
    public transient String f6309b;

    /* JADX INFO: renamed from: c */
    public transient byte[] f6310c;

    /* JADX INFO: renamed from: d */
    public transient AbstractC8804x f6311d;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1546a) {
            return AbstractC1064d.m2657r(getEncoded(), ((C1546a) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f6309b;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        if (this.f6310c == null) {
            C12261c c12261c = this.f6308a;
            AbstractC8804x abstractC8804x = this.f6311d;
            if (!c12261c.f5474a) {
                throw new IllegalArgumentException("public key found");
            }
            byte[] bArrM18007m = null;
            try {
                bArrM18007m = AbstractC12565p0.m22087a(c12261c, abstractC8804x).m18007m("DER");
            } catch (Exception unused) {
            }
            this.f6310c = bArrM18007m;
        }
        return AbstractC1064d.m2647h(this.f6310c);
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        C12261c c12261c = this.f6308a;
        C12260b c12260b = (C12260b) c12261c.f220b;
        C12262d c12262d = new C12262d(c12260b, c12261c.m21794a());
        C1547b c1547b = new C1547b();
        c1547b.f6312a = c12262d;
        c1547b.f6313b = AbstractC1071k.m2680h(c12260b.f46477a);
        return c1547b.hashCode();
    }
}
