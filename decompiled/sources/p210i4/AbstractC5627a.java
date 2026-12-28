package p210i4;

/* JADX INFO: renamed from: i4.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5627a {

    /* JADX INFO: renamed from: a */
    public transient C5633g f25690a;

    /* JADX INFO: renamed from: c */
    public final void m13147c(int i11) throws Throwable {
        synchronized (this) {
            try {
                C5633g c5633g = this.f25690a;
                if (c5633g == null) {
                    return;
                }
                c5633g.m13153b(this, i11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
