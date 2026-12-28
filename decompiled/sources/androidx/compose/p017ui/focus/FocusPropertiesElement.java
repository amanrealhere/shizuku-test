package androidx.compose.p017ui.focus;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p255k1.C6263j;
import p255k1.C6266m;
import p255k1.C6268o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/ui/focus/FocusPropertiesElement;", "Lc2/b1;", "Lk1/o;", "ui_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final /* data */ class FocusPropertiesElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final C6266m f1398a;

    public FocusPropertiesElement(C6266m c6266m) {
        this.f1398a = c6266m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusPropertiesElement) && AbstractC6405j.m14274b(this.f1398a, ((FocusPropertiesElement) obj).f1398a);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C6268o c6268o = new C6268o();
        c6268o.f27731Z = this.f1398a;
        return c6268o;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        ((C6268o) abstractC4518k).f27731Z = this.f1398a;
    }

    public final int hashCode() {
        return C6263j.f27715c.hashCode();
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.f1398a + ')';
    }
}
