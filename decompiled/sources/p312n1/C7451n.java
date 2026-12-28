package p312n1;

import p522w9.AbstractC11346v1;

/* JADX INFO: renamed from: n1.n */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7451n implements InterfaceC7447j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31181a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7455r f31182b;

    public /* synthetic */ C7451n(C7455r c7455r, int i11) {
        this.f31181a = i11;
        this.f31182b = c7455r;
    }

    @Override // p312n1.InterfaceC7447j
    /* JADX INFO: renamed from: g */
    public final double mo15314g(double d11) {
        switch (this.f31181a) {
            case 0:
                C7455r c7455r = this.f31182b;
                return AbstractC11346v1.m20594a(c7455r.f31197k.mo15314g(d11), c7455r.f31191e, c7455r.f31192f);
            default:
                C7455r c7455r2 = this.f31182b;
                return c7455r2.f31200n.mo15314g(AbstractC11346v1.m20594a(d11, c7455r2.f31191e, c7455r2.f31192f));
        }
    }
}
