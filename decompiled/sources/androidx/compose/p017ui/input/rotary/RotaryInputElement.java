package androidx.compose.p017ui.input.rotary;

import kotlin.Metadata;
import p042c2.AbstractC1414b1;
import p081d2.C3770m;
import p135f1.AbstractC4518k;
import p571y1.C12226a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/ui/input/rotary/RotaryInputElement;", "Lc2/b1;", "Ly1/a;", "ui_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final /* data */ class RotaryInputElement extends AbstractC1414b1 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RotaryInputElement)) {
            return false;
        }
        Object obj2 = C3770m.f20110e;
        return obj2.equals(obj2);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C3770m c3770m = C3770m.f20110e;
        C12226a c12226a = new C12226a();
        c12226a.f46403Z = c3770m;
        return c12226a;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        ((C12226a) abstractC4518k).f46403Z = C3770m.f20110e;
    }

    public final int hashCode() {
        return C3770m.f20110e.hashCode() * 31;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + C3770m.f20110e + ", onPreRotaryScrollEvent=null)";
    }
}
