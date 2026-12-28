package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p042c2.AbstractC1414b1;
import p079d0.C3650i0;
import p134f0.C4462i;
import p135f1.AbstractC4518k;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/HoverableElement;", "Lc2/b1;", "Ld0/i0;", "foundation_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class HoverableElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final C4462i f1239a;

    public HoverableElement(C4462i c4462i) {
        this.f1239a = c4462i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HoverableElement) && AbstractC6405j.m14274b(((HoverableElement) obj).f1239a, this.f1239a);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C3650i0 c3650i0 = new C3650i0();
        c3650i0.f19665Z = this.f1239a;
        return c3650i0;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C3650i0 c3650i0 = (C3650i0) abstractC4518k;
        C4462i c4462i = c3650i0.f19665Z;
        C4462i c4462i2 = this.f1239a;
        if (AbstractC6405j.m14274b(c4462i, c4462i2)) {
            return;
        }
        c3650i0.m10886x0();
        c3650i0.f19665Z = c4462i2;
    }

    public final int hashCode() {
        return this.f1239a.hashCode() * 31;
    }
}
