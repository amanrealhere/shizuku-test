package p522w9;

/* JADX INFO: renamed from: w9.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11158l0 implements InterfaceC11215o0 {

    /* JADX INFO: renamed from: a */
    public final int f43986a;

    /* JADX INFO: renamed from: b */
    public final EnumC11196n0 f43987b;

    public C11158l0(int i11, EnumC11196n0 enumC11196n0) {
        this.f43986a = i11;
        this.f43987b = enumC11196n0;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC11215o0.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC11215o0)) {
            return false;
        }
        C11158l0 c11158l0 = (C11158l0) ((InterfaceC11215o0) obj);
        return this.f43986a == c11158l0.f43986a && this.f43987b.equals(c11158l0.f43987b);
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f43986a ^ 14552422) + (this.f43987b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f43986a + "intEncoding=" + this.f43987b + ')';
    }
}
