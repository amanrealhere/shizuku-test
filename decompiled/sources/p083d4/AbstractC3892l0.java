package p083d4;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: renamed from: d4.l0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3892l0 {
    /* JADX INFO: renamed from: a */
    public static View.AccessibilityDelegate m11301a(View view) {
        return view.getAccessibilityDelegate();
    }

    /* JADX INFO: renamed from: b */
    public static void m11302b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i11, int i12) {
        view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i11, i12);
    }

    /* JADX INFO: renamed from: c */
    public static void m11303c(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }
}
