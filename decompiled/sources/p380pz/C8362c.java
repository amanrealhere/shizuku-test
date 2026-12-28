package p380pz;

/* JADX INFO: renamed from: pz.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8362c {

    /* JADX INFO: renamed from: a */
    public final Object f35414a;

    /* JADX INFO: renamed from: b */
    public final int f35415b;

    public C8362c(Object obj) {
        this.f35415b = System.identityHashCode(obj);
        this.f35414a = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8362c)) {
            return false;
        }
        C8362c c8362c = (C8362c) obj;
        return this.f35415b == c8362c.f35415b && this.f35414a == c8362c.f35414a;
    }

    public final int hashCode() {
        return this.f35415b;
    }
}
