package androidx.picker.eyeDropper;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.KeyguardManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Insets;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.widget.C0333t;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.WeakHashMap;
import p012ab.ViewOnTouchListenerC0203o;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p228j.AbstractActivityC5956p;
import p234j5.C6099a;

/* JADX INFO: loaded from: classes.dex */
public class SeslEyeDropperActivity extends AbstractActivityC5956p {

    /* JADX INFO: renamed from: A2 */
    public static final /* synthetic */ int f2291A2 = 0;

    /* JADX INFO: renamed from: s2 */
    public Bitmap f2292s2;

    /* JADX INFO: renamed from: t2 */
    public ImageView f2293t2;

    /* JADX INFO: renamed from: u2 */
    public final RectF f2294u2 = new RectF();

    /* JADX INFO: renamed from: v2 */
    public SeslMagnifyingView f2295v2;

    /* JADX INFO: renamed from: w2 */
    public View f2296w2;

    /* JADX INFO: renamed from: x2 */
    public int f2297x2;

    /* JADX INFO: renamed from: y2 */
    public FrameLayout f2298y2;

    /* JADX INFO: renamed from: z2 */
    public Insets f2299z2;

    /* JADX INFO: renamed from: D */
    public final void m1551D(int i11, int i12, int i13) {
        SeslMagnifyingView seslMagnifyingView = this.f2295v2;
        float f11 = i11;
        float f12 = i12;
        seslMagnifyingView.f2305b = f11;
        seslMagnifyingView.f2306c = f12;
        seslMagnifyingView.f2307d = i13;
        seslMagnifyingView.invalidate();
        RectF rectF = this.f2294u2;
        float f13 = rectF.top;
        if (f12 <= AbstractC2834b.m8484a(rectF.bottom, f13, 0.2f, f13)) {
            this.f2295v2.setY((this.f2296w2.getHeight() / 2.0f) + this.f2299z2.top + i12 + getResources().getDimensionPixelSize(R.dimen.sesl_eyedropper_y_offset));
        } else {
            this.f2295v2.setY((this.f2299z2.top + i12) - (((this.f2296w2.getHeight() / 2.0f) + this.f2295v2.getHeight()) + getResources().getDimensionPixelSize(R.dimen.sesl_eyedropper_y_offset)));
        }
        SeslMagnifyingView seslMagnifyingView2 = this.f2295v2;
        seslMagnifyingView2.setX(f11 - (seslMagnifyingView2.getWidth() / 2.0f));
        View view = this.f2296w2;
        view.setX(f11 - (view.getWidth() / 2.0f));
        View view2 = this.f2296w2;
        view2.setY((i12 + this.f2299z2.top) - (view2.getHeight() / 2.0f));
    }

    @Override // android.app.Activity
    public final void finishAfterTransition() {
        super.finishAfterTransition();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        finishAfterTransition();
    }

    @Override // p228j.AbstractActivityC5956p, p039c.AbstractActivityC1250l, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        finishAfterTransition();
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        KeyguardManager keyguardManager = (KeyguardManager) getSystemService("keyguard");
        if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
            keyguardManager.requestDismissKeyguard(this, null);
        }
        getWindow().setFlags(512, 512);
        setContentView(R.layout.activity_eye_dropper);
        this.f2293t2 = (ImageView) findViewById(R.id.screenshotView);
        this.f2298y2 = (FrameLayout) findViewById(R.id.eyedropperFrame);
        this.f2293t2.setImportantForAccessibility(2);
        this.f2295v2 = (SeslMagnifyingView) findViewById(R.id.magnifierView);
        this.f2296w2 = findViewById(R.id.pointerView);
        View decorView = getWindow().getDecorView();
        C6099a c6099a = new C6099a(0, this);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3880h0.m11279i(decorView, c6099a);
        this.f2293t2.setClickable(false);
        this.f2293t2.setEnabled(false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sesl_eyedropper_y_animation_offset);
        PathInterpolator pathInterpolator = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f2296w2, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f2296w2, "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f2295v2, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f2295v2, "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f2296w2, "translationY", 0.0f, dimensionPixelSize);
        objectAnimatorOfFloat3.setDuration(400L).setInterpolator(pathInterpolator);
        objectAnimatorOfFloat4.setDuration(400L).setInterpolator(pathInterpolator);
        objectAnimatorOfFloat.setDuration(400L).setInterpolator(pathInterpolator);
        objectAnimatorOfFloat2.setDuration(400L).setInterpolator(pathInterpolator);
        objectAnimatorOfFloat5.setDuration(400L).setInterpolator(pathInterpolator);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat5);
        this.f2296w2.setVisibility(0);
        this.f2295v2.setVisibility(0);
        animatorSet.addListener(new C0333t(3, this));
        animatorSet.start();
        this.f2293t2.setOnTouchListener(new ViewOnTouchListenerC0203o(6, this));
    }
}
