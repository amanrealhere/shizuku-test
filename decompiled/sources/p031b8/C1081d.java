package p031b8;

import java.util.List;
import p576y7.AbstractC12280e;
import p576y7.C12284i;
import p576y7.C12290o;

/* JADX INFO: renamed from: b8.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1081d implements InterfaceC1083f {

    /* JADX INFO: renamed from: a */
    public final C1079b f4838a;

    /* JADX INFO: renamed from: b */
    public final C1079b f4839b;

    public C1081d(C1079b c1079b, C1079b c1079b2) {
        this.f4838a = c1079b;
        this.f4839b = c1079b2;
    }

    @Override // p031b8.InterfaceC1083f
    /* JADX INFO: renamed from: A0 */
    public final List mo2685A0() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // p031b8.InterfaceC1083f
    /* JADX INFO: renamed from: C0 */
    public final boolean mo2686C0() {
        return this.f4838a.mo2686C0() && this.f4839b.mo2686C0();
    }

    @Override // p031b8.InterfaceC1083f
    /* JADX INFO: renamed from: u0 */
    public final AbstractC12280e mo2684u0() {
        return new C12290o((C12284i) this.f4838a.mo2684u0(), (C12284i) this.f4839b.mo2684u0());
    }
}
