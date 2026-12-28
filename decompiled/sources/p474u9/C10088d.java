package p474u9;

/* JADX INFO: renamed from: u9.d */
/* JADX INFO: loaded from: classes.dex */
public final class C10088d implements InterfaceC10132h {

    /* JADX INFO: renamed from: a */
    public final int f41142a;

    /* JADX INFO: renamed from: b */
    public final EnumC10121g f41143b;

    public C10088d(int i11, EnumC10121g enumC10121g) {
        this.f41142a = i11;
        this.f41143b = enumC10121g;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC10132h.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC10132h)) {
            return false;
        }
        C10088d c10088d = (C10088d) ((InterfaceC10132h) obj);
        return this.f41142a == c10088d.f41142a && this.f41143b.equals(c10088d.f41143b);
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f41142a ^ 14552422) + (this.f41143b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f41142a + "intEncoding=" + this.f41143b + ')';
    }
}
