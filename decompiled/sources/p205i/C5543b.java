package p205i;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.widget.C0332s;
import com.samsung.android.app.smartcapture.R;
import p144fa.C4716w;

/* JADX INFO: renamed from: i.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5543b {

    /* JADX INFO: renamed from: f */
    public static Interpolator f25416f;

    /* JADX INFO: renamed from: g */
    public static Interpolator f25417g;

    /* JADX INFO: renamed from: a */
    public View f25418a;

    /* JADX INFO: renamed from: b */
    public boolean f25419b;

    /* JADX INFO: renamed from: c */
    public final ValueAnimator f25420c;

    /* JADX INFO: renamed from: d */
    public boolean f25421d = false;

    /* JADX INFO: renamed from: e */
    public final Matrix f25422e = new Matrix();

    public C5543b(View view, Context context) {
        this.f25419b = false;
        this.f25418a = view;
        int i11 = 1;
        if (view instanceof ViewGroup) {
            this.f25419b = true;
        } else {
            this.f25419b = false;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f);
        this.f25420c = valueAnimatorOfFloat;
        if (f25416f == null) {
            f25416f = AnimationUtils.loadInterpolator(context, R.anim.sesl_recoil_pressed);
        }
        if (f25417g == null) {
            f25417g = AnimationUtils.loadInterpolator(context, R.anim.sesl_recoil_released);
        }
        valueAnimatorOfFloat.addUpdateListener(new C0332s(10, this));
        valueAnimatorOfFloat.addListener(new C4716w(i11, this));
    }

    /* JADX INFO: renamed from: a */
    public final void m13087a(float f11) {
        if (this.f25419b) {
            View view = this.f25418a;
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    Matrix matrix = this.f25422e;
                    matrix.reset();
                    float width = (this.f25418a.getWidth() / 2.0f) - childAt.getLeft();
                    float height = (this.f25418a.getHeight() / 2.0f) - childAt.getTop();
                    matrix.setTranslate(-width, -height);
                    matrix.postScale(f11, f11);
                    matrix.postTranslate(width, height);
                    childAt.setAnimationMatrix(matrix);
                }
                return;
            }
        }
        this.f25418a.setScaleX(f11);
        this.f25418a.setScaleY(f11);
    }
}
