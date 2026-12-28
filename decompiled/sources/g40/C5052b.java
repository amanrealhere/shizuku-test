package g40;

import b50.AbstractC1064d;
import d30.AbstractC3852g;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;

/* JADX INFO: renamed from: g40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5052b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient AbstractC3852g f23781a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5052b)) {
            return false;
        }
        try {
            return Arrays.equals(this.f23781a.getEncoded(), ((C5052b) obj).f23781a.getEncoded());
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "LMS";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f23781a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        try {
            return AbstractC1064d.m2664y(this.f23781a.getEncoded());
        } catch (IOException unused) {
            return -1;
        }
    }
}
