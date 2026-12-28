package p511vw;

/* JADX INFO: renamed from: vw.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C10821f {

    /* JADX INFO: renamed from: a */
    public final Object f43143a;

    /* JADX INFO: renamed from: b */
    public final int f43144b;

    public C10821f(int i11, Object obj) {
        this.f43143a = obj;
        this.f43144b = i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10821f)) {
            return false;
        }
        C10821f c10821f = (C10821f) obj;
        return this.f43143a == c10821f.f43143a && this.f43144b == c10821f.f43144b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f43143a) * 65535) + this.f43144b;
    }
}
