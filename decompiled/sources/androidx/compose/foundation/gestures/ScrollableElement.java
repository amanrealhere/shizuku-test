package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p042c2.AbstractC1414b1;
import p042c2.AbstractC1426f;
import p079d0.InterfaceC3684z0;
import p108e0.C4104d1;
import p108e0.C4105e;
import p108e0.C4120j;
import p108e0.C4129m;
import p108e0.C4155w0;
import p108e0.EnumC4118i0;
import p108e0.InterfaceC4157x0;
import p134f0.C4462i;
import p135f1.AbstractC4518k;
import p306m8.C7238b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/gestures/ScrollableElement;", "Lc2/b1;", "Le0/w0;", "foundation_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class ScrollableElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4157x0 f1257a;

    /* JADX INFO: renamed from: b */
    public final EnumC4118i0 f1258b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3684z0 f1259c;

    /* JADX INFO: renamed from: d */
    public final boolean f1260d;

    /* JADX INFO: renamed from: e */
    public final boolean f1261e;

    /* JADX INFO: renamed from: f */
    public final C4129m f1262f;

    /* JADX INFO: renamed from: g */
    public final C4462i f1263g;

    public ScrollableElement(InterfaceC3684z0 interfaceC3684z0, C4129m c4129m, EnumC4118i0 enumC4118i0, InterfaceC4157x0 interfaceC4157x0, C4462i c4462i, boolean z9, boolean z11) {
        this.f1257a = interfaceC4157x0;
        this.f1258b = enumC4118i0;
        this.f1259c = interfaceC3684z0;
        this.f1260d = z9;
        this.f1261e = z11;
        this.f1262f = c4129m;
        this.f1263g = c4462i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return AbstractC6405j.m14274b(this.f1257a, scrollableElement.f1257a) && this.f1258b == scrollableElement.f1258b && this.f1259c.equals(scrollableElement.f1259c) && this.f1260d == scrollableElement.f1260d && this.f1261e == scrollableElement.f1261e && AbstractC6405j.m14274b(this.f1262f, scrollableElement.f1262f) && AbstractC6405j.m14274b(this.f1263g, scrollableElement.f1263g);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        boolean z9 = this.f1261e;
        return new C4155w0(this.f1259c, this.f1262f, this.f1258b, this.f1257a, this.f1263g, this.f1260d, z9);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        boolean z9;
        C4155w0 c4155w0 = (C4155w0) abstractC4518k;
        C4104d1 c4104d1 = c4155w0.f21217u2;
        boolean z11 = c4155w0.f21007j2;
        boolean z12 = this.f1260d;
        boolean z13 = true;
        boolean z14 = false;
        if (z11 != z12) {
            c4155w0.f21218v2.f4148b = z12;
            c4155w0.f21215s2.f21140Z = z12;
            z9 = true;
        } else {
            z9 = false;
        }
        C4129m c4129m = this.f1262f;
        C4129m c4129m2 = c4129m == null ? c4155w0.f21216t2 : c4129m;
        C7238b c7238b = c4155w0.f21214r2;
        InterfaceC4157x0 interfaceC4157x0 = c4104d1.f21025a;
        InterfaceC4157x0 interfaceC4157x1 = this.f1257a;
        if (!AbstractC6405j.m14274b(interfaceC4157x0, interfaceC4157x1)) {
            c4104d1.f21025a = interfaceC4157x1;
            z14 = true;
        }
        InterfaceC3684z0 interfaceC3684z0 = this.f1259c;
        c4104d1.f21026b = interfaceC3684z0;
        EnumC4118i0 enumC4118i0 = c4104d1.f21028d;
        EnumC4118i0 enumC4118i1 = this.f1258b;
        if (enumC4118i0 != enumC4118i1) {
            c4104d1.f21028d = enumC4118i1;
            z14 = true;
        }
        boolean z15 = c4104d1.f21029e;
        boolean z16 = this.f1261e;
        if (z15 != z16) {
            c4104d1.f21029e = z16;
        } else {
            z13 = z14;
        }
        c4104d1.f21027c = c4129m2;
        c4104d1.f21030f = c7238b;
        C4120j c4120j = c4155w0.f21219w2;
        c4120j.f21084Z = enumC4118i1;
        c4120j.f21085h2 = z16;
        c4155w0.f21212p2 = interfaceC3684z0;
        c4155w0.f21213q2 = c4129m;
        C4105e c4105e = C4105e.f21037e;
        EnumC4118i0 enumC4118i2 = c4104d1.f21028d;
        EnumC4118i0 enumC4118i3 = EnumC4118i0.Vertical;
        if (enumC4118i2 != enumC4118i3) {
            enumC4118i3 = EnumC4118i0.Horizontal;
        }
        c4155w0.m11541G0(c4105e, z12, this.f1263g, enumC4118i3, z13);
        if (z9) {
            c4155w0.f21221y2 = null;
            c4155w0.f21222z2 = null;
            AbstractC1426f.m3131p(c4155w0);
        }
    }

    public final int hashCode() {
        int iM151c = AbstractC0073a.m151c(AbstractC0073a.m151c((this.f1259c.hashCode() + ((this.f1258b.hashCode() + (this.f1257a.hashCode() * 31)) * 31)) * 31, 31, this.f1260d), 31, this.f1261e);
        C4129m c4129m = this.f1262f;
        int iHashCode = (iM151c + (c4129m != null ? c4129m.hashCode() : 0)) * 31;
        C4462i c4462i = this.f1263g;
        return (iHashCode + (c4462i != null ? c4462i.hashCode() : 0)) * 31;
    }
}
