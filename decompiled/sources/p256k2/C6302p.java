package p256k2;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: k2.p */
/* JADX INFO: loaded from: classes.dex */
public final class C6302p {

    /* JADX INFO: renamed from: a */
    public final C6301o f27815a;

    public C6302p(C6301o c6301o) {
        this.f27815a = c6301o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6302p) {
            return AbstractC6405j.m14274b(this.f27815a, ((C6302p) obj).f27815a);
        }
        return false;
    }

    public final int hashCode() {
        C6301o c6301o = this.f27815a;
        if (c6301o != null) {
            return c6301o.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=null, paragraphSyle=" + this.f27815a + ')';
    }
}
