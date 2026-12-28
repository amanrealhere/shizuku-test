package androidx.compose.p017ui.input.key;

import kotlin.Metadata;
import p042c2.AbstractC1414b1;
import p081d2.C3766l;
import p135f1.AbstractC4518k;
import p466u1.C9998d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/ui/input/key/KeyInputElement;", "Lc2/b1;", "Lu1/d;", "ui_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final /* data */ class KeyInputElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final C3766l f1415a;

    public KeyInputElement(C3766l c3766l) {
        this.f1415a = c3766l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KeyInputElement) && this.f1415a.equals(((KeyInputElement) obj).f1415a);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C9998d c9998d = new C9998d();
        c9998d.f40906Z = this.f1415a;
        return c9998d;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        ((C9998d) abstractC4518k).f40906Z = this.f1415a;
    }

    public final int hashCode() {
        return this.f1415a.hashCode() * 31;
    }

    public final String toString() {
        return "KeyInputElement(onKeyEvent=" + this.f1415a + ", onPreKeyEvent=null)";
    }
}
