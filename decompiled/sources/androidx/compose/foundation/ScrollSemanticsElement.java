package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p042c2.AbstractC1414b1;
import p079d0.C3633c1;
import p079d0.C3642f1;
import p135f1.AbstractC4518k;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/ScrollSemanticsElement;", "Lc2/b1;", "Ld0/c1;", "foundation_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final /* data */ class ScrollSemanticsElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final C3642f1 f1242a;

    public ScrollSemanticsElement(C3642f1 c3642f1) {
        this.f1242a = c3642f1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ScrollSemanticsElement) && AbstractC6405j.m14274b(this.f1242a, ((ScrollSemanticsElement) obj).f1242a);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C3633c1 c3633c1 = new C3633c1();
        c3633c1.f19602Z = this.f1242a;
        c3633c1.f19601V1 = true;
        return c3633c1;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C3633c1 c3633c1 = (C3633c1) abstractC4518k;
        c3633c1.f19602Z = this.f1242a;
        c3633c1.f19601V1 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC0073a.m151c(AbstractC0073a.m151c(this.f1242a.hashCode() * 31, 961, false), 31, true);
    }

    public final String toString() {
        return "ScrollSemanticsElement(state=" + this.f1242a + ", reverseScrolling=false, flingBehavior=null, isScrollable=true, isVertical=true)";
    }
}
