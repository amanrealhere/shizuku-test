package androidx.compose.p017ui.semantics;

import kotlin.Metadata;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p208i2.C5607d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/ui/semantics/EmptySemanticsElement;", "Lc2/b1;", "Li2/d;", "ui_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class EmptySemanticsElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final C5607d f1425a;

    public EmptySemanticsElement(C5607d c5607d) {
        this.f1425a = c5607d;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        return this.f1425a;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ void mo734g(AbstractC4518k abstractC4518k) {
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }
}
