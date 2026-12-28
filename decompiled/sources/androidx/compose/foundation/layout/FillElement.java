package androidx.compose.foundation.layout;

import kotlin.Metadata;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p163g0.C4993y;
import p163g0.EnumC4989w;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/layout/FillElement;", "Lc2/b1;", "Lg0/y;", "foundation-layout_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class FillElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final EnumC4989w f1267a;

    public FillElement(EnumC4989w enumC4989w) {
        this.f1267a = enumC4989w;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FillElement) {
            return this.f1267a == ((FillElement) obj).f1267a;
        }
        return false;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C4993y c4993y = new C4993y();
        c4993y.f23567Z = this.f1267a;
        c4993y.f23566V1 = 1.0f;
        return c4993y;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C4993y c4993y = (C4993y) abstractC4518k;
        c4993y.f23567Z = this.f1267a;
        c4993y.f23566V1 = 1.0f;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + (this.f1267a.hashCode() * 31);
    }
}
