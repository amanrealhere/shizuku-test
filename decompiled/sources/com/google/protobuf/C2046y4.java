package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.y4 */
/* JADX INFO: loaded from: classes.dex */
public final class C2046y4 {

    /* JADX INFO: renamed from: a */
    public final C1757a4 f8315a;

    /* JADX INFO: renamed from: b */
    public final int f8316b;

    public C2046y4(C1757a4 c1757a4, int i11) {
        this.f8315a = c1757a4;
        this.f8316b = i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2046y4)) {
            return false;
        }
        C2046y4 c2046y4 = (C2046y4) obj;
        return this.f8315a == c2046y4.f8315a && this.f8316b == c2046y4.f8316b;
    }

    public final int hashCode() {
        return (this.f8315a.hashCode() * 65535) + this.f8316b;
    }
}
