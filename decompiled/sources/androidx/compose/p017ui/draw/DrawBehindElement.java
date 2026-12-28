package androidx.compose.p017ui.draw;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p230j1.C5980d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/ui/draw/DrawBehindElement;", "Lc2/b1;", "Lj1/d;", "ui_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final /* data */ class DrawBehindElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final Function1 f1391a;

    public DrawBehindElement(Function1 function1) {
        this.f1391a = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawBehindElement) && AbstractC6405j.m14274b(this.f1391a, ((DrawBehindElement) obj).f1391a);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C5980d c5980d = new C5980d();
        c5980d.f26823Z = this.f1391a;
        return c5980d;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        ((C5980d) abstractC4518k).f26823Z = this.f1391a;
    }

    public final int hashCode() {
        return this.f1391a.hashCode();
    }

    public final String toString() {
        return "DrawBehindElement(onDraw=" + this.f1391a + ')';
    }
}
