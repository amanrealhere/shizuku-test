package a40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;
import w20.C10924a;
import w20.C10925b;
import w20.C10926c;

/* JADX INFO: renamed from: a40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C0105a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C10925b f283a;

    /* JADX INFO: renamed from: b */
    public transient String f284b;

    /* JADX INFO: renamed from: c */
    public transient byte[] f285c;

    /* JADX INFO: renamed from: d */
    public transient AbstractC8804x f286d;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0105a) {
            return AbstractC1064d.m2657r(getEncoded(), ((C0105a) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f284b;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        if (this.f285c == null) {
            C10925b c10925b = this.f283a;
            AbstractC8804x abstractC8804x = this.f286d;
            if (!c10925b.f5474a) {
                throw new IllegalArgumentException("public key found");
            }
            byte[] bArrM18007m = null;
            try {
                bArrM18007m = AbstractC12565p0.m22087a(c10925b, abstractC8804x).m18007m("DER");
            } catch (Exception unused) {
            }
            this.f285c = bArrM18007m;
        }
        return AbstractC1064d.m2647h(this.f285c);
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        C10925b c10925b = this.f283a;
        C10924a c10924a = (C10924a) c10925b.f220b;
        C10926c c10926c = new C10926c(c10924a, c10925b.f43542c, c10925b.f43541L);
        C0106b c0106b = new C0106b();
        c0106b.f287a = c10926c;
        c0106b.f288b = AbstractC1071k.m2680h(c10924a.f43539b);
        return c0106b.hashCode();
    }
}
