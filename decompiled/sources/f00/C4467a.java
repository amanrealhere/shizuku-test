package f00;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8783q;

/* JADX INFO: renamed from: f00.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4467a extends AbstractC8774n {

    /* JADX INFO: renamed from: c */
    public static final C8783q f21991c;

    /* JADX INFO: renamed from: a */
    public C8783q f21992a;

    /* JADX INFO: renamed from: b */
    public C4500s f21993b;

    static {
        new C8783q("1.3.6.1.5.5.7.48.2");
        f21991c = new C8783q("1.3.6.1.5.5.7.48.1");
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f21992a, this.f21993b);
    }

    public final String toString() {
        return "AccessDescription: Oid(" + this.f21992a.m18019E() + ")";
    }
}
