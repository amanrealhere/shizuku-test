package p450t0;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: t0.b2 */
/* JADX INFO: loaded from: classes.dex */
public final class C9624b2 implements InterfaceC9628c2 {

    /* JADX INFO: renamed from: a */
    public final Object f39756a;

    public C9624b2(Object obj) {
        this.f39756a = obj;
    }

    @Override // p450t0.InterfaceC9628c2
    /* JADX INFO: renamed from: a */
    public final Object mo18740a(InterfaceC9631d1 interfaceC9631d1) {
        return this.f39756a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9624b2) && AbstractC6405j.m14274b(this.f39756a, ((C9624b2) obj).f39756a);
    }

    public final int hashCode() {
        Object obj = this.f39756a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f39756a + ')';
    }
}
