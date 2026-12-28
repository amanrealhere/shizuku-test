package aw;

/* JADX INFO: renamed from: aw.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C0860y extends AbstractC0815e0 {

    /* JADX INFO: renamed from: a */
    public final char f3879a;

    public C0860y(char c11) {
        this.f3879a = c11;
    }

    @Override // aw.AbstractC0815e0
    /* JADX INFO: renamed from: a */
    public final Object mo2316a() {
        return Character.valueOf(this.f3879a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0860y) && this.f3879a == ((C0860y) obj).f3879a;
    }

    public final int hashCode() {
        return Character.hashCode(this.f3879a);
    }
}
