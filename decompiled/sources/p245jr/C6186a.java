package p245jr;

import android.graphics.PointF;
import kotlin.jvm.internal.AbstractC6405j;
import p281l8.C6660c;

/* JADX INFO: renamed from: jr.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6186a {

    /* JADX INFO: renamed from: a */
    public final C6660c f27524a;

    /* JADX INFO: renamed from: b */
    public final C6660c f27525b;

    public C6186a(C6660c c6660c, C6660c c6660c2) {
        this.f27524a = c6660c;
        this.f27525b = c6660c2;
    }

    /* JADX INFO: renamed from: a */
    public final void m14001a(PointF point) {
        AbstractC6405j.m14278f(point, "point");
        this.f27524a.m14745b(point.x);
        this.f27525b.m14745b(point.y);
    }

    /* JADX INFO: renamed from: b */
    public final void m14002b(PointF point) {
        AbstractC6405j.m14278f(point, "point");
        this.f27524a.m14746c(point.x);
        this.f27525b.m14746c(point.y);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6186a)) {
            return false;
        }
        C6186a c6186a = (C6186a) obj;
        return AbstractC6405j.m14274b(this.f27524a, c6186a.f27524a) && AbstractC6405j.m14274b(this.f27525b, c6186a.f27525b);
    }

    public final int hashCode() {
        return this.f27525b.hashCode() + (this.f27524a.hashCode() * 31);
    }

    public final String toString() {
        return "PointSpring(x=" + this.f27524a + ", y=" + this.f27525b + ")";
    }
}
