package p191hb;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: hb.r */
/* JADX INFO: loaded from: classes.dex */
public final class C5386r extends AbstractC5388t {

    /* JADX INFO: renamed from: h */
    public static final RectF f24992h = new RectF();

    /* JADX INFO: renamed from: b */
    public final float f24993b;

    /* JADX INFO: renamed from: c */
    public final float f24994c;

    /* JADX INFO: renamed from: d */
    public final float f24995d;

    /* JADX INFO: renamed from: e */
    public final float f24996e;

    /* JADX INFO: renamed from: f */
    public float f24997f;

    /* JADX INFO: renamed from: g */
    public float f24998g;

    public C5386r(float f11, float f12, float f13, float f14) {
        this.f24993b = f11;
        this.f24994c = f12;
        this.f24995d = f13;
        this.f24996e = f14;
    }

    @Override // p191hb.AbstractC5388t
    /* JADX INFO: renamed from: a */
    public final void mo12906a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f25001a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        float f11 = this.f24995d;
        float f12 = this.f24996e;
        RectF rectF = f24992h;
        rectF.set(this.f24993b, this.f24994c, f11, f12);
        path.arcTo(rectF, this.f24997f, this.f24998g, false);
        path.transform(matrix);
    }
}
