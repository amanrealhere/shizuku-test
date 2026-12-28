package p595ys;

import kotlin.jvm.internal.AbstractC6405j;
import ws.C11477h;

/* JADX INFO: renamed from: ys.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12878c {

    /* JADX INFO: renamed from: a */
    public final EnumC12877b f47643a;

    /* JADX INFO: renamed from: b */
    public final EnumC12885j f47644b;

    /* JADX INFO: renamed from: c */
    public final C11477h f47645c;

    /* JADX INFO: renamed from: d */
    public final String f47646d;

    public C12878c(EnumC12877b hash, EnumC12885j sign, C11477h c11477h) {
        AbstractC6405j.m14278f(hash, "hash");
        AbstractC6405j.m14278f(sign, "sign");
        this.f47643a = hash;
        this.f47644b = sign;
        this.f47645c = c11477h;
        this.f47646d = hash.name() + "with" + sign.name();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12878c)) {
            return false;
        }
        C12878c c12878c = (C12878c) obj;
        return this.f47643a == c12878c.f47643a && this.f47644b == c12878c.f47644b && AbstractC6405j.m14274b(this.f47645c, c12878c.f47645c);
    }

    public final int hashCode() {
        int iHashCode = (this.f47644b.hashCode() + (this.f47643a.hashCode() * 31)) * 31;
        C11477h c11477h = this.f47645c;
        return iHashCode + (c11477h == null ? 0 : c11477h.f44452a.hashCode());
    }

    public final String toString() {
        return "HashAndSign(hash=" + this.f47643a + ", sign=" + this.f47644b + ", oid=" + this.f47645c + ')';
    }
}
