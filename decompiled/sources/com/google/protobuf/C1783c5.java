package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.c5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1783c5 {

    /* JADX INFO: renamed from: a */
    public final Object f7478a;

    /* JADX INFO: renamed from: b */
    public final int f7479b;

    public C1783c5(int i11, InterfaceC1870j8 interfaceC1870j8) {
        this.f7478a = interfaceC1870j8;
        this.f7479b = i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1783c5)) {
            return false;
        }
        C1783c5 c1783c5 = (C1783c5) obj;
        return this.f7478a == c1783c5.f7478a && this.f7479b == c1783c5.f7479b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f7478a) * 65535) + this.f7479b;
    }
}
