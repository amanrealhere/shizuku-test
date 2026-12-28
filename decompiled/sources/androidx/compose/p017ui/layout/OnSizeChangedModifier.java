package androidx.compose.p017ui.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p003a2.C0049p0;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p578y9.AbstractC12396fa;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/ui/layout/OnSizeChangedModifier;", "Lc2/b1;", "La2/p0;", "ui_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class OnSizeChangedModifier extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final Function1 f1421a;

    public OnSizeChangedModifier(Function1 function1) {
        this.f1421a = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnSizeChangedModifier) {
            return this.f1421a == ((OnSizeChangedModifier) obj).f1421a;
        }
        return false;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C0049p0 c0049p0 = new C0049p0();
        c0049p0.f98Z = this.f1421a;
        c0049p0.f97V1 = AbstractC12396fa.m21909a(Integer.MIN_VALUE, Integer.MIN_VALUE);
        return c0049p0;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C0049p0 c0049p0 = (C0049p0) abstractC4518k;
        c0049p0.f98Z = this.f1421a;
        c0049p0.f97V1 = AbstractC12396fa.m21909a(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final int hashCode() {
        return this.f1421a.hashCode();
    }
}
