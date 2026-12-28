package p183h3;

import android.graphics.Matrix;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: h3.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5305i {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f24571a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal f24572b = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public static void m12760a(CoordinatorLayout coordinatorLayout, View view, Matrix matrix) {
        Object parent = view.getParent();
        if ((parent instanceof View) && parent != coordinatorLayout) {
            View view2 = (View) parent;
            m12760a(coordinatorLayout, view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (view.getMatrix().isIdentity()) {
            return;
        }
        matrix.preConcat(view.getMatrix());
    }
}
