package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p042c2.AbstractC1414b1;
import p079d0.C3629b0;
import p134f0.C4462i;
import p135f1.AbstractC4518k;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/FocusableElement;", "Lc2/b1;", "Ld0/b0;", "foundation_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class FocusableElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final C4462i f1238a;

    public FocusableElement(C4462i c4462i) {
        this.f1238a = c4462i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FocusableElement) {
            return AbstractC6405j.m14274b(this.f1238a, ((FocusableElement) obj).f1238a);
        }
        return false;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        return new C3629b0(this.f1238a);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        ((C3629b0) abstractC4518k).m10861y0(this.f1238a);
    }

    public final int hashCode() {
        C4462i c4462i = this.f1238a;
        if (c4462i != null) {
            return c4462i.hashCode();
        }
        return 0;
    }
}
