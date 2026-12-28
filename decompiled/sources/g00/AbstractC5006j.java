package g00;

import j20.AbstractC6005h;

/* JADX INFO: renamed from: g00.j */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5006j {

    /* JADX INFO: renamed from: a */
    public AbstractC6005h f23595a;

    /* JADX INFO: renamed from: b */
    public C5005i f23596b;

    /* JADX INFO: renamed from: a */
    public abstract AbstractC6005h mo9a();

    /* JADX INFO: renamed from: b */
    public abstract C5005i mo10b();

    /* JADX INFO: renamed from: c */
    public final synchronized AbstractC6005h m12421c() {
        try {
            if (this.f23595a == null) {
                this.f23595a = mo9a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f23595a;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized C5005i m12422d() {
        try {
            if (this.f23596b == null) {
                this.f23596b = mo10b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f23596b;
    }
}
