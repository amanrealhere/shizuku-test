package p532wv;

import bz.C1234h;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: wv.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C11524b {

    /* JADX INFO: renamed from: a */
    public final Class f44556a;

    /* JADX INFO: renamed from: b */
    public final C1234h f44557b;

    public C11524b(Class cls, C1234h c1234h) {
        this.f44556a = cls;
        this.f44557b = c1234h;
    }

    /* JADX INFO: renamed from: a */
    public final String m20733a() {
        return AbstractC12172v.m21692m(this.f44556a.getName(), '.', '/').concat(".class");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C11524b) {
            return AbstractC6405j.m14274b(this.f44556a, ((C11524b) obj).f44556a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f44556a.hashCode();
    }

    public final String toString() {
        return C11524b.class.getName() + ": " + this.f44556a;
    }
}
