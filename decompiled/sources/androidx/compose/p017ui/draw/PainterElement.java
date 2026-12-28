package androidx.compose.p017ui.draw;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.C0047o0;
import p004a3.AbstractC0073a;
import p042c2.AbstractC1414b1;
import p042c2.AbstractC1426f;
import p135f1.AbstractC4518k;
import p135f1.C4511d;
import p230j1.C5983g;
import p274l1.C6521f;
import p299m1.C7057k;
import p383q1.C8490a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/ui/draw/PainterElement;", "Lc2/b1;", "Lj1/g;", "ui_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final /* data */ class PainterElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final C8490a f1392a;

    /* JADX INFO: renamed from: b */
    public final C4511d f1393b;

    /* JADX INFO: renamed from: c */
    public final C0047o0 f1394c;

    /* JADX INFO: renamed from: d */
    public final float f1395d;

    /* JADX INFO: renamed from: e */
    public final C7057k f1396e;

    public PainterElement(C8490a c8490a, C4511d c4511d, C0047o0 c0047o0, float f11, C7057k c7057k) {
        this.f1392a = c8490a;
        this.f1393b = c4511d;
        this.f1394c = c0047o0;
        this.f1395d = f11;
        this.f1396e = c7057k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        return AbstractC6405j.m14274b(this.f1392a, painterElement.f1392a) && AbstractC6405j.m14274b(this.f1393b, painterElement.f1393b) && AbstractC6405j.m14274b(this.f1394c, painterElement.f1394c) && Float.compare(this.f1395d, painterElement.f1395d) == 0 && AbstractC6405j.m14274b(this.f1396e, painterElement.f1396e);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C5983g c5983g = new C5983g();
        c5983g.f26828Z = this.f1392a;
        c5983g.f26827V1 = true;
        c5983g.f26829h2 = this.f1393b;
        c5983g.f26830i2 = this.f1394c;
        c5983g.f26831j2 = this.f1395d;
        c5983g.f26832k2 = this.f1396e;
        return c5983g;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C5983g c5983g = (C5983g) abstractC4518k;
        boolean z9 = c5983g.f26827V1;
        C8490a c8490a = this.f1392a;
        boolean z11 = (z9 && C6521f.m14536a(c5983g.f26828Z.m17607b(), c8490a.m17607b())) ? false : true;
        c5983g.f26828Z = c8490a;
        c5983g.f26827V1 = true;
        c5983g.f26829h2 = this.f1393b;
        c5983g.f26830i2 = this.f1394c;
        c5983g.f26831j2 = this.f1395d;
        c5983g.f26832k2 = this.f1396e;
        if (z11) {
            AbstractC1426f.m3130o(c5983g);
        }
        AbstractC1426f.m3129n(c5983g);
    }

    public final int hashCode() {
        int iM149a = AbstractC0073a.m149a(this.f1395d, (this.f1394c.hashCode() + ((this.f1393b.hashCode() + AbstractC0073a.m151c(this.f1392a.hashCode() * 31, 31, true)) * 31)) * 31, 31);
        C7057k c7057k = this.f1396e;
        return iM149a + (c7057k == null ? 0 : c7057k.hashCode());
    }

    public final String toString() {
        return "PainterElement(painter=" + this.f1392a + ", sizeToIntrinsics=true, alignment=" + this.f1393b + ", contentScale=" + this.f1394c + ", alpha=" + this.f1395d + ", colorFilter=" + this.f1396e + ')';
    }
}
