package p273l0;

import p274l1.C6521f;
import p494v2.InterfaceC10641b;

/* JADX INFO: renamed from: l0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C6471c implements InterfaceC6469a {

    /* JADX INFO: renamed from: a */
    public final float f28276a;

    public C6471c(float f11) {
        this.f28276a = f11;
        if (f11 < 0.0f || f11 > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // p273l0.InterfaceC6469a
    /* JADX INFO: renamed from: a */
    public final float mo14374a(long j11, InterfaceC10641b interfaceC10641b) {
        return (this.f28276a / 100.0f) * C6521f.m14538c(j11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6471c) && Float.compare(this.f28276a, ((C6471c) obj).f28276a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f28276a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f28276a + "%)";
    }
}
