package p406qv;

import kotlin.jvm.internal.AbstractC6405j;
import p489uw.C10469b;

/* JADX INFO: renamed from: qv.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8707c {

    /* JADX INFO: renamed from: a */
    public final C10469b f36535a;

    /* JADX INFO: renamed from: b */
    public final C10469b f36536b;

    /* JADX INFO: renamed from: c */
    public final C10469b f36537c;

    public C8707c(C10469b c10469b, C10469b c10469b2, C10469b c10469b3) {
        this.f36535a = c10469b;
        this.f36536b = c10469b2;
        this.f36537c = c10469b3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8707c)) {
            return false;
        }
        C8707c c8707c = (C8707c) obj;
        return AbstractC6405j.m14274b(this.f36535a, c8707c.f36535a) && AbstractC6405j.m14274b(this.f36536b, c8707c.f36536b) && AbstractC6405j.m14274b(this.f36537c, c8707c.f36537c);
    }

    public final int hashCode() {
        return this.f36537c.hashCode() + ((this.f36536b.hashCode() + (this.f36535a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformMutabilityMapping(javaClass=" + this.f36535a + ", kotlinReadOnly=" + this.f36536b + ", kotlinMutable=" + this.f36537c + ')';
    }
}
