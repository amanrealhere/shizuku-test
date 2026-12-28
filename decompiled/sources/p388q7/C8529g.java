package p388q7;

/* JADX INFO: renamed from: q7.g */
/* JADX INFO: loaded from: classes.dex */
public final class C8529g extends C8536n {

    /* JADX INFO: renamed from: e */
    public final float f36108e;

    public C8529g(EnumC8537o enumC8537o, float f11) {
        super(enumC8537o);
        this.f36108e = f11;
    }

    @Override // p388q7.C8536n, p388q7.AbstractC8527e
    public final boolean equals(Object obj) {
        if (obj instanceof C8529g) {
            C8529g c8529g = (C8529g) obj;
            if (super.equals(obj) && this.f36108e == c8529g.f36108e) {
                return true;
            }
        }
        return false;
    }

    @Override // p388q7.C8536n, p388q7.AbstractC8527e
    public final int hashCode() {
        return Float.valueOf(this.f36108e).hashCode() ^ super.hashCode();
    }
}
