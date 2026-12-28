package androidx.compose.p017ui.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.C0054s;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/ui/layout/LayoutIdElement;", "Lc2/b1;", "La2/s;", "ui_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final /* data */ class LayoutIdElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final Object f1420a;

    public LayoutIdElement(Object obj) {
        this.f1420a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutIdElement) && AbstractC6405j.m14274b(this.f1420a, ((LayoutIdElement) obj).f1420a);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C0054s c0054s = new C0054s();
        c0054s.f103Z = this.f1420a;
        return c0054s;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        ((C0054s) abstractC4518k).f103Z = this.f1420a;
    }

    public final int hashCode() {
        return this.f1420a.hashCode();
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.f1420a + ')';
    }
}
