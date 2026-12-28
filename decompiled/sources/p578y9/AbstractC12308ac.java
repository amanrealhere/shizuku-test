package p578y9;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: y9.ac */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12308ac {
    /* JADX INFO: renamed from: a */
    public static final void m21837a(Rect outBounds, View view) {
        AbstractC6405j.m14278f(view, "<this>");
        AbstractC6405j.m14278f(outBounds, "outBounds");
        outBounds.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        outBounds.offset((int) view.getTranslationX(), (int) view.getTranslationY());
    }

    /* JADX INFO: renamed from: b */
    public static final void m21838b(Rect rect, View view) {
        AbstractC6405j.m14278f(view, "<this>");
        AbstractC6405j.m14278f(rect, "rect");
        view.setLeft(rect.left);
        view.setTop(rect.top);
        view.setRight(rect.right);
        view.setBottom(rect.bottom);
    }

    /* JADX INFO: renamed from: c */
    public static final void m21839c(Rect targetBounds, View view) {
        AbstractC6405j.m14278f(view, "<this>");
        AbstractC6405j.m14278f(targetBounds, "targetBounds");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.width = targetBounds.width();
            marginLayoutParams.height = targetBounds.height();
            marginLayoutParams.leftMargin = targetBounds.left;
            marginLayoutParams.topMargin = targetBounds.top;
            view.setLayoutParams(marginLayoutParams);
            view.invalidate();
        }
    }
}
