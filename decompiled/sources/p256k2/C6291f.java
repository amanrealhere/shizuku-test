package p256k2;

import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: k2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C6291f extends AbstractC6294h {

    /* JADX INFO: renamed from: a */
    public final String f27787a;

    /* JADX INFO: renamed from: b */
    public final C6282a0 f27788b;

    public C6291f(String str, C6282a0 c6282a0) {
        this.f27787a = str;
        this.f27788b = c6282a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6291f)) {
            return false;
        }
        C6291f c6291f = (C6291f) obj;
        return AbstractC6405j.m14274b(this.f27787a, c6291f.f27787a) && AbstractC6405j.m14274b(this.f27788b, c6291f.f27788b);
    }

    public final int hashCode() {
        int iHashCode = this.f27787a.hashCode() * 31;
        C6282a0 c6282a0 = this.f27788b;
        return (iHashCode + (c6282a0 != null ? c6282a0.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("LinkAnnotation.Clickable(tag="), this.f27787a, ')');
    }
}
