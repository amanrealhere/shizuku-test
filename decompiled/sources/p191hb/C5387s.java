package p191hb;

import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: renamed from: hb.s */
/* JADX INFO: loaded from: classes.dex */
public final class C5387s extends AbstractC5388t {

    /* JADX INFO: renamed from: b */
    public float f24999b;

    /* JADX INFO: renamed from: c */
    public float f25000c;

    @Override // p191hb.AbstractC5388t
    /* JADX INFO: renamed from: a */
    public final void mo12906a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f25001a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f24999b, this.f25000c);
        path.transform(matrix);
    }
}
