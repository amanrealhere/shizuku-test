package f00;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: f00.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4492m0 extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C4490l0 f22068a;

    /* JADX INFO: renamed from: b */
    public final C4490l0 f22069b;

    public C4492m0(AbstractC8801w abstractC8801w) {
        int size = abstractC8801w.size();
        if (size != 2) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(size, "Bad sequence size: "));
        }
        this.f22068a = C4490l0.m11906r(abstractC8801w.mo18042F(0));
        this.f22069b = C4490l0.m11906r(abstractC8801w.mo18042F(1));
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f22068a, this.f22069b);
    }
}
