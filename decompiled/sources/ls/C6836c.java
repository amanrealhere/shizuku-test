package ls;

import ht.C5470a;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ls.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6836c {

    /* JADX INFO: renamed from: a */
    public final C5470a f29773a;

    /* JADX INFO: renamed from: b */
    public final Object f29774b;

    public C6836c(C5470a expectedType, Object response) {
        AbstractC6405j.m14278f(expectedType, "expectedType");
        AbstractC6405j.m14278f(response, "response");
        this.f29773a = expectedType;
        this.f29774b = response;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6836c)) {
            return false;
        }
        C6836c c6836c = (C6836c) obj;
        return AbstractC6405j.m14274b(this.f29773a, c6836c.f29773a) && AbstractC6405j.m14274b(this.f29774b, c6836c.f29774b);
    }

    public final int hashCode() {
        return this.f29774b.hashCode() + (this.f29773a.hashCode() * 31);
    }

    public final String toString() {
        return "HttpResponseContainer(expectedType=" + this.f29773a + ", response=" + this.f29774b + ')';
    }
}
