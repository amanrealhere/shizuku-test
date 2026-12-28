package nc;

import p373pc.InterfaceC8219d;

/* JADX INFO: renamed from: nc.j */
/* JADX INFO: loaded from: classes.dex */
public final class C7530j {

    /* JADX INFO: renamed from: a */
    public int f31431a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8219d f31432b;

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7531k)) {
            return false;
        }
        C7531k c7531k = (C7531k) obj;
        return c7531k.f31435a == this.f31431a && c7531k.f31436b.equals(this.f31432b);
    }

    public final int hashCode() {
        return (this.f31432b.hashCode() * 31) + this.f31431a;
    }
}
