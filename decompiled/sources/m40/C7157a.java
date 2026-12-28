package m40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import m30.C7146a;
import m30.C7147b;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;

/* JADX INFO: renamed from: m40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7157a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C7147b f30441a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f30442b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7157a) {
            return AbstractC1064d.m2657r(AbstractC1064d.m2647h(this.f30441a.f30427c), AbstractC1064d.m2647h(((C7157a) obj).f30441a.f30427c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        String strSubstring = ((C7146a) this.f30441a.f220b).f30422a;
        int iIndexOf = strSubstring.indexOf(45);
        if (iIndexOf > 0) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        return AbstractC1071k.m2680h(strSubstring);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f30441a, this.f30442b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return getAlgorithm().hashCode();
    }
}
