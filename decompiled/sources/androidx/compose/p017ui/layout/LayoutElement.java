package androidx.compose.p017ui.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.C0058u;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/ui/layout/LayoutElement;", "Lc2/b1;", "La2/u;", "ui_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final /* data */ class LayoutElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final Function3 f1419a;

    public LayoutElement(Function3 function3) {
        this.f1419a = function3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutElement) && AbstractC6405j.m14274b(this.f1419a, ((LayoutElement) obj).f1419a);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C0058u c0058u = new C0058u();
        c0058u.f114Z = this.f1419a;
        return c0058u;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        ((C0058u) abstractC4518k).f114Z = this.f1419a;
    }

    public final int hashCode() {
        return this.f1419a.hashCode();
    }

    public final String toString() {
        return "LayoutElement(measure=" + this.f1419a + ')';
    }
}
