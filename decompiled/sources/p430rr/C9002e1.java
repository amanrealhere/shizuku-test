package p430rr;

/* JADX INFO: renamed from: rr.e1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9002e1 implements InterfaceC9099s0 {

    /* JADX INFO: renamed from: a */
    public final EnumC9016g1 f37383a;

    public C9002e1(EnumC9016g1 enumC9016g1) {
        if (enumC9016g1 == null) {
            throw new NullPointerException("Http2Error cannot be null for GOAWAY");
        }
        this.f37383a = enumC9016g1;
    }

    @Override // p430rr.InterfaceC9099s0
    /* JADX INFO: renamed from: a */
    public final String mo18306a() {
        return "GOAWAY " + this.f37383a.name();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C9002e1.class == obj.getClass() && this.f37383a == ((C9002e1) obj).f37383a;
    }

    public final int hashCode() {
        return this.f37383a.hashCode();
    }
}
