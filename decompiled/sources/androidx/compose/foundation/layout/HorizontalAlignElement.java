package androidx.compose.foundation.layout;

import kotlin.Metadata;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p135f1.C4509b;
import p163g0.C4941a0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/layout/HorizontalAlignElement;", "Lc2/b1;", "Lg0/a0;", "foundation-layout_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class HorizontalAlignElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final C4509b f1268a;

    public HorizontalAlignElement(C4509b c4509b) {
        this.f1268a = c4509b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        HorizontalAlignElement horizontalAlignElement = obj instanceof HorizontalAlignElement ? (HorizontalAlignElement) obj : null;
        if (horizontalAlignElement == null) {
            return false;
        }
        return this.f1268a.equals(horizontalAlignElement.f1268a);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C4941a0 c4941a0 = new C4941a0();
        c4941a0.f23431Z = this.f1268a;
        return c4941a0;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        ((C4941a0) abstractC4518k).f23431Z = this.f1268a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1268a.f22158a);
    }
}
