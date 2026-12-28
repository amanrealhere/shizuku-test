package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p042c2.AbstractC1414b1;
import p079d0.C3661o;
import p135f1.AbstractC4518k;
import p230j1.C5978b;
import p299m1.C7056j0;
import p299m1.InterfaceC7052h0;
import p494v2.C10644e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/BorderModifierNodeElement;", "Lc2/b1;", "Ld0/o;", "foundation_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final /* data */ class BorderModifierNodeElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final float f1231a;

    /* JADX INFO: renamed from: b */
    public final C7056j0 f1232b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7052h0 f1233c;

    public BorderModifierNodeElement(float f11, C7056j0 c7056j0, InterfaceC7052h0 interfaceC7052h0) {
        this.f1231a = f11;
        this.f1232b = c7056j0;
        this.f1233c = interfaceC7052h0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return C10644e.m19969a(this.f1231a, borderModifierNodeElement.f1231a) && this.f1232b.equals(borderModifierNodeElement.f1232b) && AbstractC6405j.m14274b(this.f1233c, borderModifierNodeElement.f1233c);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        return new C3661o(this.f1231a, this.f1232b, this.f1233c);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C3661o c3661o = (C3661o) abstractC4518k;
        float f11 = c3661o.f19702i2;
        C5978b c5978b = c3661o.f19705l2;
        float f12 = this.f1231a;
        if (!C10644e.m19969a(f11, f12)) {
            c3661o.f19702i2 = f12;
            c5978b.m13681v0();
        }
        C7056j0 c7056j0 = c3661o.f19703j2;
        C7056j0 c7056j1 = this.f1232b;
        if (!AbstractC6405j.m14274b(c7056j0, c7056j1)) {
            c3661o.f19703j2 = c7056j1;
            c5978b.m13681v0();
        }
        InterfaceC7052h0 interfaceC7052h0 = c3661o.f19704k2;
        InterfaceC7052h0 interfaceC7052h1 = this.f1233c;
        if (AbstractC6405j.m14274b(interfaceC7052h0, interfaceC7052h1)) {
            return;
        }
        c3661o.f19704k2 = interfaceC7052h1;
        c5978b.m13681v0();
    }

    public final int hashCode() {
        return this.f1233c.hashCode() + ((this.f1232b.hashCode() + (Float.hashCode(this.f1231a) * 31)) * 31);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) C10644e.m19970b(this.f1231a)) + ", brush=" + this.f1232b + ", shape=" + this.f1233c + ')';
    }
}
