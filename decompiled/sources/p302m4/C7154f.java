package p302m4;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: m4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C7154f {

    /* JADX INFO: renamed from: a */
    public final String f30439a;

    public C7154f(String name) {
        AbstractC6405j.m14278f(name, "name");
        this.f30439a = name;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7154f)) {
            return false;
        }
        return AbstractC6405j.m14274b(this.f30439a, ((C7154f) obj).f30439a);
    }

    public final int hashCode() {
        return this.f30439a.hashCode();
    }

    public final String toString() {
        return this.f30439a;
    }
}
