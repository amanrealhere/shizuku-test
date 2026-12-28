package c10;

/* JADX INFO: renamed from: c10.e0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1343e0 extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final C1346f0 f5514b;

    public AbstractC1343e0(boolean z9, C1346f0 c1346f0) {
        super(z9);
        this.f5514b = c1346f0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AbstractC1343e0)) {
            return false;
        }
        C1346f0 c1346f0 = ((AbstractC1343e0) obj).f5514b;
        C1346f0 c1346f1 = this.f5514b;
        if (c1346f1 == null) {
            return c1346f0 == null;
        }
        return c1346f1.equals(c1346f0);
    }

    public int hashCode() {
        C1346f0 c1346f0 = this.f5514b;
        if (c1346f0 != null) {
            return c1346f0.hashCode();
        }
        return 0;
    }
}
