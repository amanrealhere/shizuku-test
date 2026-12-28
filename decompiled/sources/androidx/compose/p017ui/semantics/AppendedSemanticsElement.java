package androidx.compose.p017ui.semantics;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p135f1.InterfaceC4517j;
import p208i2.C5606c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/ui/semantics/AppendedSemanticsElement;", "Lc2/b1;", "Li2/c;", "ui_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final /* data */ class AppendedSemanticsElement extends AbstractC1414b1 implements InterfaceC4517j {

    /* JADX INFO: renamed from: a */
    public final boolean f1423a;

    /* JADX INFO: renamed from: b */
    public final Function1 f1424b;

    public AppendedSemanticsElement(Function1 function1, boolean z9) {
        this.f1423a = z9;
        this.f1424b = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.f1423a == appendedSemanticsElement.f1423a && AbstractC6405j.m14274b(this.f1424b, appendedSemanticsElement.f1424b);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        return new C5606c(this.f1423a, false, this.f1424b);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C5606c c5606c = (C5606c) abstractC4518k;
        c5606c.f25581Z = this.f1423a;
        c5606c.f25582h2 = this.f1424b;
    }

    public final int hashCode() {
        return this.f1424b.hashCode() + (Boolean.hashCode(this.f1423a) * 31);
    }

    public final String toString() {
        return "AppendedSemanticsElement(mergeDescendants=" + this.f1423a + ", properties=" + this.f1424b + ')';
    }
}
