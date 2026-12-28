package nc;

import p373pc.C8217b;
import p373pc.InterfaceC8220e;

/* JADX INFO: renamed from: nc.i */
/* JADX INFO: loaded from: classes.dex */
public final class C7529i extends AbstractC7526f {
    public C7529i(C7534n c7534n, C7536p c7536p, C7531k c7531k, C7532l c7532l) {
        super(c7534n, c7536p, c7531k, c7532l);
        int i11 = c7534n.f31444e;
        if (i11 == 5 || i11 == 6) {
            throw new IllegalArgumentException("bogus branchingness");
        }
        if (c7531k != null && i11 != 1) {
            throw new IllegalArgumentException("can't mix branchingness with result");
        }
    }

    @Override // nc.AbstractC7526f
    /* JADX INFO: renamed from: c */
    public final void mo16053c(InterfaceC7525e interfaceC7525e) {
        interfaceC7525e.mo2247d(this);
    }

    @Override // nc.AbstractC7526f
    /* JADX INFO: renamed from: d */
    public final InterfaceC8220e mo16054d() {
        return C8217b.f34662c;
    }
}
