package p256k2;

import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: k2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C6293g extends AbstractC6294h {

    /* JADX INFO: renamed from: a */
    public final String f27790a;

    /* JADX INFO: renamed from: b */
    public final C6282a0 f27791b;

    public C6293g(String str, C6282a0 c6282a0) {
        this.f27790a = str;
        this.f27791b = c6282a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6293g)) {
            return false;
        }
        C6293g c6293g = (C6293g) obj;
        return AbstractC6405j.m14274b(this.f27790a, c6293g.f27790a) && AbstractC6405j.m14274b(this.f27791b, c6293g.f27791b);
    }

    public final int hashCode() {
        int iHashCode = this.f27790a.hashCode() * 31;
        C6282a0 c6282a0 = this.f27791b;
        return (iHashCode + (c6282a0 != null ? c6282a0.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("LinkAnnotation.Url(url="), this.f27790a, ')');
    }
}
