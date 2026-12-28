package sz;

import f00.C4483i;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p599yz.C12907f;

/* JADX INFO: renamed from: sz.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C9591c extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C12907f f39635a;

    /* JADX INFO: renamed from: b */
    public final C4483i[] f39636b;

    public C9591c(AbstractC8801w abstractC8801w) {
        int i11 = 0;
        this.f39635a = C12907f.m22400q(abstractC8801w.mo18042F(0));
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8801w.mo18042F(1));
        this.f39636b = new C4483i[abstractC8801wM18046D.size()];
        while (true) {
            C4483i[] c4483iArr = this.f39636b;
            if (i11 == c4483iArr.length) {
                return;
            }
            c4483iArr[i11] = C4483i.m11900q(abstractC8801wM18046D.mo18042F(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: q */
    public static C9591c m18722q(Object obj) {
        if (obj instanceof C9591c) {
            return (C9591c) obj;
        }
        if (obj != null) {
            return new C9591c(AbstractC8801w.m18046D(obj));
        }
        return null;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8737a1 c8737a1 = new C8737a1(this.f39635a, new C8737a1(this.f39636b));
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
