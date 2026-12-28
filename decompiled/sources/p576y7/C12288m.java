package p576y7;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.ArrayList;
import p143f9.C4679l;
import p214i8.C5662a;

/* JADX INFO: renamed from: y7.m */
/* JADX INFO: loaded from: classes.dex */
public final class C12288m extends AbstractC12286k {

    /* JADX INFO: renamed from: i */
    public final PointF f46562i;

    /* JADX INFO: renamed from: j */
    public final float[] f46563j;

    /* JADX INFO: renamed from: k */
    public final float[] f46564k;

    /* JADX INFO: renamed from: l */
    public final PathMeasure f46565l;

    /* JADX INFO: renamed from: m */
    public C12287l f46566m;

    public C12288m(ArrayList arrayList) {
        super(arrayList);
        this.f46562i = new PointF();
        this.f46563j = new float[2];
        this.f46564k = new float[2];
        this.f46565l = new PathMeasure();
    }

    @Override // p576y7.AbstractC12280e
    /* JADX INFO: renamed from: g */
    public final Object mo21815g(C5662a c5662a, float f11) {
        float f12;
        C12287l c12287l = (C12287l) c5662a;
        Path path = c12287l.f46560q;
        if (path == null) {
            return (PointF) c5662a.f25770b;
        }
        C4679l c4679l = this.f46545e;
        if (c4679l != null) {
            f12 = f11;
            PointF pointF = (PointF) c4679l.m12135G(c12287l.f25775g, c12287l.f25776h.floatValue(), (PointF) c12287l.f25770b, (PointF) c12287l.f25771c, m21813e(), f12, this.f46544d);
            if (pointF != null) {
                return pointF;
            }
        } else {
            f12 = f11;
        }
        C12287l c12287l2 = this.f46566m;
        PathMeasure pathMeasure = this.f46565l;
        if (c12287l2 != c12287l) {
            pathMeasure.setPath(path, false);
            this.f46566m = c12287l;
        }
        float length = pathMeasure.getLength();
        float f13 = f12 * length;
        float[] fArr = this.f46563j;
        float[] fArr2 = this.f46564k;
        pathMeasure.getPosTan(f13, fArr, fArr2);
        float f14 = fArr[0];
        float f15 = fArr[1];
        PointF pointF2 = this.f46562i;
        pointF2.set(f14, f15);
        if (f13 < 0.0f) {
            pointF2.offset(fArr2[0] * f13, fArr2[1] * f13);
            return pointF2;
        }
        if (f13 > length) {
            float f16 = f13 - length;
            pointF2.offset(fArr2[0] * f16, fArr2[1] * f16);
        }
        return pointF2;
    }
}
