package p081d2;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;
import p299m1.AbstractC7044d0;

/* JADX INFO: renamed from: d2.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3819z0 {

    /* JADX INFO: renamed from: a */
    public final Matrix f20309a = new Matrix();

    /* JADX INFO: renamed from: b */
    public final int[] f20310b = new int[2];

    /* JADX INFO: renamed from: a */
    public void m11169a(View view, float[] fArr) {
        Matrix matrix = this.f20309a;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        int[] iArr = this.f20310b;
        view.getLocationOnScreen(iArr);
        int i11 = iArr[0];
        int i12 = iArr[1];
        view.getLocationInWindow(iArr);
        matrix.postTranslate(iArr[0] - i11, iArr[1] - i12);
        AbstractC7044d0.m15275o(fArr, matrix);
    }
}
