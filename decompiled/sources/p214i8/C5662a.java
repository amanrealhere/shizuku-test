package p214i8;

import android.graphics.PointF;
import android.view.animation.BaseInterpolator;
import android.view.animation.Interpolator;
import p048c8.C1579c;
import p498v7.C10703i;

/* JADX INFO: renamed from: i8.a */
/* JADX INFO: loaded from: classes.dex */
public class C5662a {

    /* JADX INFO: renamed from: a */
    public final C10703i f25769a;

    /* JADX INFO: renamed from: b */
    public final Object f25770b;

    /* JADX INFO: renamed from: c */
    public Object f25771c;

    /* JADX INFO: renamed from: d */
    public final Interpolator f25772d;

    /* JADX INFO: renamed from: e */
    public final Interpolator f25773e;

    /* JADX INFO: renamed from: f */
    public final Interpolator f25774f;

    /* JADX INFO: renamed from: g */
    public final float f25775g;

    /* JADX INFO: renamed from: h */
    public Float f25776h;

    /* JADX INFO: renamed from: i */
    public float f25777i;

    /* JADX INFO: renamed from: j */
    public float f25778j;

    /* JADX INFO: renamed from: k */
    public int f25779k;

    /* JADX INFO: renamed from: l */
    public int f25780l;

    /* JADX INFO: renamed from: m */
    public float f25781m;

    /* JADX INFO: renamed from: n */
    public float f25782n;

    /* JADX INFO: renamed from: o */
    public PointF f25783o;

    /* JADX INFO: renamed from: p */
    public PointF f25784p;

    public C5662a(C10703i c10703i, Object obj, Object obj2, BaseInterpolator baseInterpolator, float f11, Float f12) {
        this.f25777i = -3987645.8f;
        this.f25778j = -3987645.8f;
        this.f25779k = 784923401;
        this.f25780l = 784923401;
        this.f25781m = Float.MIN_VALUE;
        this.f25782n = Float.MIN_VALUE;
        this.f25783o = null;
        this.f25784p = null;
        this.f25769a = c10703i;
        this.f25770b = obj;
        this.f25771c = obj2;
        this.f25772d = baseInterpolator;
        this.f25773e = null;
        this.f25774f = null;
        this.f25775g = f11;
        this.f25776h = f12;
    }

    /* JADX INFO: renamed from: a */
    public final float m13186a() {
        C10703i c10703i = this.f25769a;
        if (c10703i == null) {
            return 1.0f;
        }
        if (this.f25782n == Float.MIN_VALUE) {
            if (this.f25776h == null) {
                this.f25782n = 1.0f;
            } else {
                this.f25782n = ((this.f25776h.floatValue() - this.f25775g) / (c10703i.f42709m - c10703i.f42708l)) + m13187b();
            }
        }
        return this.f25782n;
    }

    /* JADX INFO: renamed from: b */
    public final float m13187b() {
        C10703i c10703i = this.f25769a;
        if (c10703i == null) {
            return 0.0f;
        }
        if (this.f25781m == Float.MIN_VALUE) {
            float f11 = c10703i.f42708l;
            this.f25781m = (this.f25775g - f11) / (c10703i.f42709m - f11);
        }
        return this.f25781m;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m13188c() {
        return this.f25772d == null && this.f25773e == null && this.f25774f == null;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.f25770b + ", endValue=" + this.f25771c + ", startFrame=" + this.f25775g + ", endFrame=" + this.f25776h + ", interpolator=" + this.f25772d + '}';
    }

    public C5662a(C10703i c10703i, Object obj, Object obj2, BaseInterpolator baseInterpolator, BaseInterpolator baseInterpolator2, float f11) {
        this.f25777i = -3987645.8f;
        this.f25778j = -3987645.8f;
        this.f25779k = 784923401;
        this.f25780l = 784923401;
        this.f25781m = Float.MIN_VALUE;
        this.f25782n = Float.MIN_VALUE;
        this.f25783o = null;
        this.f25784p = null;
        this.f25769a = c10703i;
        this.f25770b = obj;
        this.f25771c = obj2;
        this.f25772d = null;
        this.f25773e = baseInterpolator;
        this.f25774f = baseInterpolator2;
        this.f25775g = f11;
        this.f25776h = null;
    }

    public C5662a(C10703i c10703i, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f11, Float f12) {
        this.f25777i = -3987645.8f;
        this.f25778j = -3987645.8f;
        this.f25779k = 784923401;
        this.f25780l = 784923401;
        this.f25781m = Float.MIN_VALUE;
        this.f25782n = Float.MIN_VALUE;
        this.f25783o = null;
        this.f25784p = null;
        this.f25769a = c10703i;
        this.f25770b = obj;
        this.f25771c = obj2;
        this.f25772d = interpolator;
        this.f25773e = interpolator2;
        this.f25774f = interpolator3;
        this.f25775g = f11;
        this.f25776h = f12;
    }

    public C5662a(Object obj) {
        this.f25777i = -3987645.8f;
        this.f25778j = -3987645.8f;
        this.f25779k = 784923401;
        this.f25780l = 784923401;
        this.f25781m = Float.MIN_VALUE;
        this.f25782n = Float.MIN_VALUE;
        this.f25783o = null;
        this.f25784p = null;
        this.f25769a = null;
        this.f25770b = obj;
        this.f25771c = obj;
        this.f25772d = null;
        this.f25773e = null;
        this.f25774f = null;
        this.f25775g = Float.MIN_VALUE;
        this.f25776h = Float.valueOf(Float.MAX_VALUE);
    }

    public C5662a(C1579c c1579c, C1579c c1579c2) {
        this.f25777i = -3987645.8f;
        this.f25778j = -3987645.8f;
        this.f25779k = 784923401;
        this.f25780l = 784923401;
        this.f25781m = Float.MIN_VALUE;
        this.f25782n = Float.MIN_VALUE;
        this.f25783o = null;
        this.f25784p = null;
        this.f25769a = null;
        this.f25770b = c1579c;
        this.f25771c = c1579c2;
        this.f25772d = null;
        this.f25773e = null;
        this.f25774f = null;
        this.f25775g = Float.MIN_VALUE;
        this.f25776h = Float.valueOf(Float.MAX_VALUE);
    }
}
