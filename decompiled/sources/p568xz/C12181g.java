package p568xz;

import d00.C3688d;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.C8746d1;
import p410qz.InterfaceC8750f;

/* JADX INFO: renamed from: xz.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C12181g extends AbstractC8774n implements InterfaceC8750f {

    /* JADX INFO: renamed from: a */
    public final AbstractC8774n f46136a;

    public C12181g(C3688d c3688d) {
        this.f46136a = c3688d;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        AbstractC8774n abstractC8774n = this.f46136a;
        return abstractC8774n instanceof AbstractC8786r ? new C8746d1(true, 2, abstractC8774n) : new C8746d1(true, 1, abstractC8774n);
    }

    public C12181g(AbstractC8786r abstractC8786r) {
        this.f46136a = abstractC8786r;
    }
}
