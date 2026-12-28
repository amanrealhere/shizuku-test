package p388q7;

/* JADX INFO: renamed from: q7.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8526d extends AbstractC8527e {

    /* JADX INFO: renamed from: c */
    public boolean f36104c;

    public AbstractC8526d(EnumC8531i enumC8531i) {
        super(enumC8531i);
        this.f36104c = false;
    }

    @Override // p388q7.AbstractC8527e
    public boolean equals(Object obj) {
        if (obj instanceof AbstractC8526d) {
            return super.equals(obj) && this.f36104c == ((AbstractC8526d) obj).f36104c;
        }
        return false;
    }

    @Override // p388q7.AbstractC8527e
    public int hashCode() {
        return Boolean.valueOf(this.f36104c).hashCode() ^ super.hashCode();
    }
}
