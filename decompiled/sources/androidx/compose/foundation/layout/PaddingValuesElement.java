package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p163g0.C4965k;
import p163g0.C4970m0;
import p163g0.C4972n0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/layout/PaddingValuesElement;", "Lc2/b1;", "Lg0/n0;", "foundation-layout_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class PaddingValuesElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final C4970m0 f1277a;

    public PaddingValuesElement(C4970m0 c4970m0, C4965k c4965k) {
        this.f1277a = c4970m0;
    }

    public final boolean equals(Object obj) {
        PaddingValuesElement paddingValuesElement = obj instanceof PaddingValuesElement ? (PaddingValuesElement) obj : null;
        if (paddingValuesElement == null) {
            return false;
        }
        return AbstractC6405j.m14274b(this.f1277a, paddingValuesElement.f1277a);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C4972n0 c4972n0 = new C4972n0();
        c4972n0.f23523Z = this.f1277a;
        return c4972n0;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        ((C4972n0) abstractC4518k).f23523Z = this.f1277a;
    }

    public final int hashCode() {
        return this.f1277a.hashCode();
    }
}
