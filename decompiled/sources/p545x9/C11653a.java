package p545x9;

/* JADX INFO: renamed from: x9.a */
/* JADX INFO: loaded from: classes.dex */
public final class C11653a implements InterfaceC11689d {

    /* JADX INFO: renamed from: a */
    public final int f45164a;

    /* JADX INFO: renamed from: b */
    public final EnumC11677c f45165b;

    public C11653a(int i11, EnumC11677c enumC11677c) {
        this.f45164a = i11;
        this.f45165b = enumC11677c;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC11689d.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC11689d)) {
            return false;
        }
        C11653a c11653a = (C11653a) ((InterfaceC11689d) obj);
        return this.f45164a == c11653a.f45164a && this.f45165b.equals(c11653a.f45165b);
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f45164a ^ 14552422) + (this.f45165b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f45164a + "intEncoding=" + this.f45165b + ')';
    }
}
