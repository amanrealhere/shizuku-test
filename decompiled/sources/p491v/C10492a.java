package p491v;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* JADX INFO: renamed from: v.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10492a extends Drawable {

    /* JADX INFO: renamed from: a */
    public final ActionBarContainer f41974a;

    public C10492a(ActionBarContainer actionBarContainer) {
        this.f41974a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f41974a;
        if (actionBarContainer.f918s) {
            Drawable drawable = actionBarContainer.f917f;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f915d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Drawable drawable3 = actionBarContainer.f916e;
        if (drawable3 == null || !actionBarContainer.f910H) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f41974a;
        if (actionBarContainer.f918s) {
            if (actionBarContainer.f917f != null) {
                actionBarContainer.f915d.getOutline(outline);
            }
        } else {
            Drawable drawable = actionBarContainer.f915d;
            if (drawable != null) {
                drawable.getOutline(outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
