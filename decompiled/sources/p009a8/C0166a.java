package p009a8;

import android.graphics.PointF;

/* JADX INFO: renamed from: a8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0166a {

    /* JADX INFO: renamed from: a */
    public final PointF f471a;

    /* JADX INFO: renamed from: b */
    public final PointF f472b;

    /* JADX INFO: renamed from: c */
    public final PointF f473c;

    public C0166a() {
        this.f471a = new PointF();
        this.f472b = new PointF();
        this.f473c = new PointF();
    }

    public final String toString() {
        PointF pointF = this.f473c;
        Float fValueOf = Float.valueOf(pointF.x);
        Float fValueOf2 = Float.valueOf(pointF.y);
        PointF pointF2 = this.f471a;
        Float fValueOf3 = Float.valueOf(pointF2.x);
        Float fValueOf4 = Float.valueOf(pointF2.y);
        PointF pointF3 = this.f472b;
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", fValueOf, fValueOf2, fValueOf3, fValueOf4, Float.valueOf(pointF3.x), Float.valueOf(pointF3.y));
    }

    public C0166a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f471a = pointF;
        this.f472b = pointF2;
        this.f473c = pointF3;
    }
}
