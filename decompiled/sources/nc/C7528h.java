package nc;

import p342oc.AbstractC7874v;
import p373pc.C8217b;
import p373pc.InterfaceC8220e;

/* JADX INFO: renamed from: nc.h */
/* JADX INFO: loaded from: classes.dex */
public final class C7528h extends AbstractC7523c {
    public C7528h(C7534n c7534n, C7536p c7536p, C7531k c7531k, C7532l c7532l, AbstractC7874v abstractC7874v) {
        super(c7534n, c7536p, c7531k, c7532l, abstractC7874v);
        if (c7534n.f31444e != 1) {
            throw new IllegalArgumentException("bogus branchingness");
        }
    }

    @Override // nc.AbstractC7526f
    /* JADX INFO: renamed from: c */
    public final void mo16053c(InterfaceC7525e interfaceC7525e) {
        interfaceC7525e.mo2254h(this);
    }

    @Override // nc.AbstractC7526f
    /* JADX INFO: renamed from: d */
    public final InterfaceC8220e mo16054d() {
        return C8217b.f34662c;
    }
}
