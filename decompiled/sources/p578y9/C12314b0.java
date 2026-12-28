package p578y9;

/* JADX INFO: renamed from: y9.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12314b0 implements InterfaceC12368e0 {

    /* JADX INFO: renamed from: a */
    public final int f46622a;

    /* JADX INFO: renamed from: b */
    public final EnumC12350d0 f46623b;

    public C12314b0(int i11, EnumC12350d0 enumC12350d0) {
        this.f46622a = i11;
        this.f46623b = enumC12350d0;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC12368e0.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC12368e0)) {
            return false;
        }
        C12314b0 c12314b0 = (C12314b0) ((InterfaceC12368e0) obj);
        return this.f46622a == c12314b0.f46622a && this.f46623b.equals(c12314b0.f46623b);
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f46622a ^ 14552422) + (this.f46623b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f46622a + "intEncoding=" + this.f46623b + ')';
    }
}
