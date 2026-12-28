package p273l0;

import p494v2.C10644e;
import p494v2.InterfaceC10641b;

/* JADX INFO: renamed from: l0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6470b implements InterfaceC6469a {

    /* JADX INFO: renamed from: a */
    public final float f28275a;

    public C6470b(float f11) {
        this.f28275a = f11;
    }

    @Override // p273l0.InterfaceC6469a
    /* JADX INFO: renamed from: a */
    public final float mo14374a(long j11, InterfaceC10641b interfaceC10641b) {
        return interfaceC10641b.mo118N(this.f28275a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6470b) && C10644e.m19969a(this.f28275a, ((C6470b) obj).f28275a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f28275a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f28275a + ".dp)";
    }
}
