package x30;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;
import u20.C10014a;
import u20.C10016c;

/* JADX INFO: renamed from: x30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C11610c implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C10016c f44979a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C11610c) {
            return Arrays.equals(AbstractC1064d.m2647h(this.f44979a.f40964c), AbstractC1064d.m2647h(((C11610c) obj).f44979a.f40964c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(((C10014a) this.f44979a.f220b).f40962a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f44979a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f44979a.f40964c));
    }
}
