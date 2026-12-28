package p331o;

import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3902p;
import p310n.AbstractC7428e;

/* JADX INFO: renamed from: o.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7708a extends AbstractC7428e {

    /* JADX INFO: renamed from: c */
    public final C3902p f32192c;

    /* JADX INFO: renamed from: d */
    public final C3902p f32193d;

    public C7708a(C3902p c3902p) {
        super(c3902p, c3902p);
        this.f32192c = c3902p;
        this.f32193d = c3902p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7708a)) {
            return false;
        }
        C7708a c7708a = (C7708a) obj;
        return AbstractC6405j.m14274b(this.f32192c, c7708a.f32192c) && AbstractC6405j.m14274b(this.f32193d, c7708a.f32193d);
    }

    public final int hashCode() {
        return this.f32193d.hashCode() + (this.f32192c.hashCode() * 31);
    }

    public final String toString() {
        return "ColorCurvePreset(colorCurvePresetLight=" + this.f32192c + ", colorCurvePresetDark=" + this.f32193d + ')';
    }

    public C7708a(C3902p c3902p, C3902p c3902p2) {
        super(c3902p, c3902p2);
        this.f32192c = c3902p;
        this.f32193d = c3902p2;
    }
}
