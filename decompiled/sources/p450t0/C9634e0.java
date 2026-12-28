package p450t0;

/* JADX INFO: renamed from: t0.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9634e0 implements InterfaceC9628c2 {

    /* JADX INFO: renamed from: a */
    public final C9619a1 f39772a;

    public C9634e0(C9619a1 c9619a1) {
        this.f39772a = c9619a1;
    }

    @Override // p450t0.InterfaceC9628c2
    /* JADX INFO: renamed from: a */
    public final Object mo18740a(InterfaceC9631d1 interfaceC9631d1) {
        return this.f39772a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9634e0) && this.f39772a.equals(((C9634e0) obj).f39772a);
    }

    public final int hashCode() {
        return this.f39772a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f39772a + ')';
    }
}
