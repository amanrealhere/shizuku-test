package androidx.compose.foundation.layout;

import kotlin.Metadata;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p163g0.C4962i0;
import p163g0.EnumC4958g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/layout/IntrinsicWidthElement;", "Lc2/b1;", "Lg0/i0;", "foundation-layout_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class IntrinsicWidthElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final EnumC4958g0 f1270a;

    public IntrinsicWidthElement(EnumC4958g0 enumC4958g0) {
        this.f1270a = enumC4958g0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        IntrinsicWidthElement intrinsicWidthElement = obj instanceof IntrinsicWidthElement ? (IntrinsicWidthElement) obj : null;
        return intrinsicWidthElement != null && this.f1270a == intrinsicWidthElement.f1270a;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C4962i0 c4962i0 = new C4962i0();
        c4962i0.f23492Z = this.f1270a;
        c4962i0.f23491V1 = true;
        return c4962i0;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C4962i0 c4962i0 = (C4962i0) abstractC4518k;
        c4962i0.f23492Z = this.f1270a;
        c4962i0.f23491V1 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.f1270a.hashCode() * 31);
    }
}
