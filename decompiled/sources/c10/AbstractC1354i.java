package c10;

/* JADX INFO: renamed from: c10.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1354i extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final C1357j f5531b;

    public AbstractC1354i(boolean z9, C1357j c1357j) {
        super(z9);
        this.f5531b = c1357j;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AbstractC1354i)) {
            return false;
        }
        C1357j c1357j = ((AbstractC1354i) obj).f5531b;
        C1357j c1357j2 = this.f5531b;
        if (c1357j2 == null) {
            return c1357j == null;
        }
        return c1357j2.equals(c1357j);
    }

    public int hashCode() {
        int i11 = !this.f5474a ? 1 : 0;
        C1357j c1357j = this.f5531b;
        return c1357j != null ? c1357j.hashCode() ^ i11 : i11;
    }
}
