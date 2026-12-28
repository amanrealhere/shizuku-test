package p388q7;

/* JADX INFO: renamed from: q7.q */
/* JADX INFO: loaded from: classes.dex */
public final class C8539q extends AbstractC8526d {

    /* JADX INFO: renamed from: d */
    public final String f36121d;

    public C8539q(String str) {
        super(EnumC8531i.UNICODE_STRING);
        this.f36121d = str;
    }

    @Override // p388q7.AbstractC8526d, p388q7.AbstractC8527e
    public final boolean equals(Object obj) {
        if (!(obj instanceof C8539q) || !super.equals(obj)) {
            return false;
        }
        String str = ((C8539q) obj).f36121d;
        String str2 = this.f36121d;
        if (str2 == null) {
            return str == null;
        }
        return str2.equals(str);
    }

    @Override // p388q7.AbstractC8526d, p388q7.AbstractC8527e
    public final int hashCode() {
        String str = this.f36121d;
        if (str == null) {
            return 0;
        }
        return str.hashCode() + super.hashCode();
    }

    public final String toString() {
        String str = this.f36121d;
        return str == null ? "null" : str;
    }
}
