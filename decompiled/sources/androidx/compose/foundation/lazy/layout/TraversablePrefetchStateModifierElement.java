package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p206i0.C5547b0;
import p206i0.C5575p0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/lazy/layout/TraversablePrefetchStateModifierElement;", "Lc2/b1;", "Li0/p0;", "foundation_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final /* data */ class TraversablePrefetchStateModifierElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final C5547b0 f1300a;

    public TraversablePrefetchStateModifierElement(C5547b0 c5547b0) {
        this.f1300a = c5547b0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TraversablePrefetchStateModifierElement) && AbstractC6405j.m14274b(this.f1300a, ((TraversablePrefetchStateModifierElement) obj).f1300a);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C5575p0 c5575p0 = new C5575p0();
        c5575p0.f25502Z = this.f1300a;
        return c5575p0;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        ((C5575p0) abstractC4518k).f25502Z = this.f1300a;
    }

    public final int hashCode() {
        return this.f1300a.hashCode();
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.f1300a + ')';
    }
}
