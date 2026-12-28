package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p042c2.AbstractC1414b1;
import p079d0.C3642f1;
import p079d0.C3648h1;
import p135f1.AbstractC4518k;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/ScrollingLayoutElement;", "Lc2/b1;", "Ld0/h1;", "foundation_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class ScrollingLayoutElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final C3642f1 f1243a;

    public ScrollingLayoutElement(C3642f1 c3642f1) {
        this.f1243a = c3642f1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ScrollingLayoutElement) {
            return AbstractC6405j.m14274b(this.f1243a, ((ScrollingLayoutElement) obj).f1243a);
        }
        return false;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C3648h1 c3648h1 = new C3648h1();
        c3648h1.f19657Z = this.f1243a;
        c3648h1.f19656V1 = true;
        return c3648h1;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C3648h1 c3648h1 = (C3648h1) abstractC4518k;
        c3648h1.f19657Z = this.f1243a;
        c3648h1.f19656V1 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC0073a.m151c(this.f1243a.hashCode() * 31, 31, false);
    }
}
