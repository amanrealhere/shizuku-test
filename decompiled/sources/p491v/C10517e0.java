package p491v;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import com.samsung.android.app.smartcapture.R;
import p306m8.C7238b;

/* JADX INFO: renamed from: v.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10517e0 extends RatingBar {

    /* JADX INFO: renamed from: a */
    public final C10505c0 f42043a;

    public C10517e0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.ratingBarStyle);
        AbstractC10570o3.m19855a(getContext(), this);
        C10505c0 c10505c0 = new C10505c0();
        this.f42043a = c10505c0;
        C7238b c7238bM15540C = C7238b.m15540C(getContext(), attributeSet, C10505c0.f42024b, R.attr.ratingBarStyle);
        Drawable drawableM15567t = c7238bM15540C.m15567t(0);
        if (drawableM15567t != null) {
            if (drawableM15567t instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawableM15567t;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i11 = 0; i11 < numberOfFrames; i11++) {
                    Drawable drawableM19797c = c10505c0.m19797c(animationDrawable.getFrame(i11), true);
                    drawableM19797c.setLevel(10000);
                    animationDrawable2.addFrame(drawableM19797c, animationDrawable.getDuration(i11));
                }
                animationDrawable2.setLevel(10000);
                drawableM15567t = animationDrawable2;
            }
            setIndeterminateDrawable(drawableM15567t);
        }
        Drawable drawableM15567t2 = c7238bM15540C.m15567t(1);
        if (drawableM15567t2 != null) {
            setProgressDrawable(c10505c0.m19797c(drawableM15567t2, false));
        }
        c7238bM15540C.m15545F();
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        Bitmap bitmap = (Bitmap) this.f42043a.f42025a;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i11, 0), getMeasuredHeight());
        }
    }
}
