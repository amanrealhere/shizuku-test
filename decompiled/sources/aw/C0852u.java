package aw;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: aw.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C0852u extends AbstractC0837m0 {

    /* JADX INFO: renamed from: a */
    public final String f3851a;

    /* JADX INFO: renamed from: b */
    public final int f3852b;

    /* JADX INFO: renamed from: c */
    public final String f3853c;

    public C0852u(String className, int i11) {
        AbstractC6405j.m14278f(className, "className");
        this.f3851a = className;
        this.f3852b = i11;
        if (i11 <= 0) {
            throw new IllegalArgumentException("ArrayKClassValue must have at least one dimension. For regular X::class argument, use KClassValue.");
        }
        StringBuilder sb2 = new StringBuilder("ArrayKClassValue(");
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append("kotlin/Array<");
        }
        sb2.append(this.f3851a);
        int i13 = this.f3852b;
        for (int i14 = 0; i14 < i13; i14++) {
            sb2.append(">");
        }
        sb2.append(")");
        this.f3853c = sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0852u)) {
            return false;
        }
        C0852u c0852u = (C0852u) obj;
        return AbstractC6405j.m14274b(this.f3851a, c0852u.f3851a) && this.f3852b == c0852u.f3852b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3852b) + (this.f3851a.hashCode() * 31);
    }

    public final String toString() {
        return this.f3853c;
    }
}
