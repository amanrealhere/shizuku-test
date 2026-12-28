package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p042c2.AbstractC1414b1;
import p042c2.InterfaceC1447m;
import p079d0.C3666q0;
import p079d0.InterfaceC3668r0;
import p134f0.C4462i;
import p135f1.AbstractC4518k;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/IndicationModifierElement;", "Lc2/b1;", "Ld0/q0;", "foundation_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class IndicationModifierElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final C4462i f1240a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3668r0 f1241b;

    public IndicationModifierElement(C4462i c4462i, InterfaceC3668r0 interfaceC3668r0) {
        this.f1240a = c4462i;
        this.f1241b = interfaceC3668r0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndicationModifierElement)) {
            return false;
        }
        IndicationModifierElement indicationModifierElement = (IndicationModifierElement) obj;
        return AbstractC6405j.m14274b(this.f1240a, indicationModifierElement.f1240a) && AbstractC6405j.m14274b(this.f1241b, indicationModifierElement.f1241b);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        InterfaceC1447m interfaceC1447mMo10890a = this.f1241b.mo10890a(this.f1240a);
        C3666q0 c3666q0 = new C3666q0();
        c3666q0.f19714h2 = interfaceC1447mMo10890a;
        c3666q0.m3264v0(interfaceC1447mMo10890a);
        return c3666q0;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C3666q0 c3666q0 = (C3666q0) abstractC4518k;
        InterfaceC1447m interfaceC1447mMo10890a = this.f1241b.mo10890a(this.f1240a);
        c3666q0.m3265w0(c3666q0.f19714h2);
        c3666q0.f19714h2 = interfaceC1447mMo10890a;
        c3666q0.m3264v0(interfaceC1447mMo10890a);
    }

    public final int hashCode() {
        return this.f1241b.hashCode() + (this.f1240a.hashCode() * 31);
    }
}
