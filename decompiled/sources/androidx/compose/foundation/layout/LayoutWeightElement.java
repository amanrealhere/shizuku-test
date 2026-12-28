package androidx.compose.foundation.layout;

import kotlin.Metadata;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p163g0.C4964j0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/layout/LayoutWeightElement;", "Lc2/b1;", "Lg0/j0;", "foundation-layout_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class LayoutWeightElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final float f1271a;

    /* JADX INFO: renamed from: b */
    public final boolean f1272b;

    public LayoutWeightElement(float f11, boolean z9) {
        this.f1271a = f11;
        this.f1272b = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        LayoutWeightElement layoutWeightElement = obj instanceof LayoutWeightElement ? (LayoutWeightElement) obj : null;
        return layoutWeightElement != null && this.f1271a == layoutWeightElement.f1271a && this.f1272b == layoutWeightElement.f1272b;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C4964j0 c4964j0 = new C4964j0();
        c4964j0.f23495Z = this.f1271a;
        c4964j0.f23494V1 = this.f1272b;
        return c4964j0;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C4964j0 c4964j0 = (C4964j0) abstractC4518k;
        c4964j0.f23495Z = this.f1271a;
        c4964j0.f23494V1 = this.f1272b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f1272b) + (Float.hashCode(this.f1271a) * 31);
    }
}
