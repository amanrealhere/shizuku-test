package p491v;

import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: v.e1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10518e1 {

    /* JADX INFO: renamed from: a */
    public static final Rect f42044a = new Rect();

    /* JADX INFO: renamed from: a */
    public static Rect m19805a(Drawable drawable) {
        Insets insetsM19798a = AbstractC10512d1.m19798a(drawable);
        return new Rect(insetsM19798a.left, insetsM19798a.top, insetsM19798a.right, insetsM19798a.bottom);
    }

    /* JADX INFO: renamed from: b */
    public static PorterDuff.Mode m19806b(int i11, PorterDuff.Mode mode) {
        if (i11 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i11 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i11 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i11) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
