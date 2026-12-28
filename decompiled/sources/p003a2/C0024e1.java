package p003a2;

/* JADX INFO: renamed from: a2.e1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0024e1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0033h1 f72a;

    /* JADX INFO: renamed from: b */
    public C0023e0 f73b;

    /* JADX INFO: renamed from: c */
    public final C0021d1 f74c = new C0021d1(this, 2);

    /* JADX INFO: renamed from: d */
    public final C0021d1 f75d = new C0021d1(this, 0);

    /* JADX INFO: renamed from: e */
    public final C0021d1 f76e = new C0021d1(this, 1);

    public C0024e1(InterfaceC0033h1 interfaceC0033h1) {
        this.f72a = interfaceC0033h1;
    }

    /* JADX INFO: renamed from: a */
    public final C0023e0 m79a() {
        C0023e0 c0023e0 = this.f73b;
        if (c0023e0 != null) {
            return c0023e0;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }
}
