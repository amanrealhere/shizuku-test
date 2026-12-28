package p491v;

/* JADX INFO: renamed from: v.f2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10524f2 {

    /* JADX INFO: renamed from: a */
    public int f42049a;

    /* JADX INFO: renamed from: b */
    public int f42050b;

    /* JADX INFO: renamed from: c */
    public int f42051c;

    /* JADX INFO: renamed from: d */
    public int f42052d;

    /* JADX INFO: renamed from: e */
    public int f42053e;

    /* JADX INFO: renamed from: f */
    public int f42054f;

    /* JADX INFO: renamed from: g */
    public boolean f42055g;

    /* JADX INFO: renamed from: h */
    public boolean f42056h;

    /* JADX INFO: renamed from: a */
    public final void m19807a(int i11, int i12) {
        this.f42051c = i11;
        this.f42052d = i12;
        this.f42056h = true;
        if (this.f42055g) {
            if (i12 != Integer.MIN_VALUE) {
                this.f42049a = i12;
            }
            if (i11 != Integer.MIN_VALUE) {
                this.f42050b = i11;
                return;
            }
            return;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f42049a = i11;
        }
        if (i12 != Integer.MIN_VALUE) {
            this.f42050b = i12;
        }
    }
}
