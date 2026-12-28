package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0365i {

    /* JADX INFO: renamed from: a */
    public int f1666a;

    /* JADX INFO: renamed from: b */
    public Object f1667b;

    /* JADX INFO: renamed from: a */
    public abstract void mo970a(int i11);

    /* JADX INFO: renamed from: b */
    public abstract int mo971b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo972c();

    /* JADX INFO: renamed from: d */
    public abstract void mo973d(int i11);

    /* JADX INFO: renamed from: e */
    public abstract int mo974e(int i11);

    /* JADX INFO: renamed from: f */
    public abstract boolean mo975f();

    /* JADX INFO: renamed from: g */
    public abstract C0356f mo976g();

    /* JADX INFO: renamed from: h */
    public abstract double mo977h();

    /* JADX INFO: renamed from: i */
    public abstract int mo978i();

    /* JADX INFO: renamed from: j */
    public abstract int mo979j();

    /* JADX INFO: renamed from: k */
    public abstract long mo980k();

    /* JADX INFO: renamed from: l */
    public abstract float mo981l();

    /* JADX INFO: renamed from: m */
    public abstract int mo982m();

    /* JADX INFO: renamed from: n */
    public abstract long mo983n();

    /* JADX INFO: renamed from: o */
    public abstract int mo984o();

    /* JADX INFO: renamed from: p */
    public abstract long mo985p();

    /* JADX INFO: renamed from: q */
    public abstract int mo986q();

    /* JADX INFO: renamed from: r */
    public abstract long mo987r();

    /* JADX INFO: renamed from: s */
    public abstract String mo988s();

    /* JADX INFO: renamed from: t */
    public abstract String mo989t();

    /* JADX INFO: renamed from: u */
    public abstract int mo990u();

    /* JADX INFO: renamed from: v */
    public abstract int mo991v();

    /* JADX INFO: renamed from: w */
    public abstract long mo992w();

    /* JADX INFO: renamed from: x */
    public abstract boolean mo993x(int i11);

    /* JADX INFO: renamed from: y */
    public void m1010y() {
        boolean zMo993x;
        do {
            int iMo990u = mo990u();
            if (iMo990u == 0) {
                return;
            }
            int i11 = this.f1666a;
            if (i11 >= 100) {
                throw new C0354e0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f1666a = i11 + 1;
            zMo993x = mo993x(iMo990u);
            this.f1666a--;
        } while (zMo993x);
    }
}
