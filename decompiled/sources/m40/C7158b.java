package m40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import m30.C7146a;
import m30.C7148c;
import p578y9.AbstractC12583q0;

/* JADX INFO: renamed from: m40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7158b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C7148c f30443a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7158b) {
            return Arrays.equals(AbstractC1064d.m2647h(this.f30443a.f30428c), AbstractC1064d.m2647h(((C7158b) obj).f30443a.f30428c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        String strSubstring = ((C7146a) this.f30443a.f220b).f30422a;
        int iIndexOf = strSubstring.indexOf(45);
        if (iIndexOf > 0) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        return AbstractC1071k.m2680h(strSubstring);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f30443a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f30443a.f30428c));
    }
}
