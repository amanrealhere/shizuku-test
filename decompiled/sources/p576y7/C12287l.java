package p576y7;

import android.graphics.Path;
import android.graphics.PointF;
import az.C0948c;
import p188h8.AbstractC5364g;
import p214i8.C5662a;
import p498v7.C10703i;

/* JADX INFO: renamed from: y7.l */
/* JADX INFO: loaded from: classes.dex */
public final class C12287l extends C5662a {

    /* JADX INFO: renamed from: q */
    public Path f46560q;

    /* JADX INFO: renamed from: r */
    public final C5662a f46561r;

    public C12287l(C10703i c10703i, C5662a c5662a) {
        super(c10703i, (PointF) c5662a.f25770b, (PointF) c5662a.f25771c, c5662a.f25772d, c5662a.f25773e, c5662a.f25774f, c5662a.f25775g, c5662a.f25776h);
        this.f46561r = c5662a;
        m21826d();
    }

    /* JADX INFO: renamed from: d */
    public final void m21826d() {
        Object obj;
        Object obj2 = this.f25771c;
        Object obj3 = this.f25770b;
        boolean z9 = (obj2 == null || obj3 == null || !((PointF) obj3).equals(((PointF) obj2).x, ((PointF) obj2).y)) ? false : true;
        if (obj3 == null || (obj = this.f25771c) == null || z9) {
            return;
        }
        PointF pointF = (PointF) obj3;
        PointF pointF2 = (PointF) obj;
        C5662a c5662a = this.f46561r;
        PointF pointF3 = c5662a.f25783o;
        PointF pointF4 = c5662a.f25784p;
        C0948c c0948c = AbstractC5364g.f24836a;
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f11 = pointF3.x + pointF.x;
            float f12 = pointF.y + pointF3.y;
            float f13 = pointF2.x;
            float f14 = f13 + pointF4.x;
            float f15 = pointF2.y;
            path.cubicTo(f11, f12, f14, f15 + pointF4.y, f13, f15);
        }
        this.f46560q = path;
    }
}
