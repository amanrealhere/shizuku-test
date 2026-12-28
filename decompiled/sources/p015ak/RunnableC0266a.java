package p015ak;

import af.C0244b;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.util.Property;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterAnimator;
import com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity;
import kotlin.jvm.internal.AbstractC6405j;
import p015ak.C0270e;

/* JADX INFO: renamed from: ak.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0266a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f784a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f785b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Activity f786c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f787d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f788e;

    public /* synthetic */ RunnableC0266a(Activity activity, boolean z9, Object obj, Object obj2, int i11) {
        this.f784a = i11;
        this.f786c = activity;
        this.f785b = z9;
        this.f787d = obj;
        this.f788e = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = 0;
        switch (this.f784a) {
            case 0:
                ScreenWriterActivity screenWriterActivity = (ScreenWriterActivity) this.f786c;
                boolean z9 = this.f785b;
                View view = (View) this.f787d;
                Runnable runnable = (Runnable) this.f788e;
                boolean z11 = ScreenWriterActivity.f15264M3;
                new Thread(new RunnableC0268c(screenWriterActivity, 5)).start();
                if (!z9) {
                    screenWriterActivity.finish();
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    view.findViewById(R.id.flash_annotate_blur_background).setVisibility(8);
                    screenWriterActivity.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                    screenWriterActivity.setTranslucent(true);
                    final C0244b c0244b = new C0244b(1);
                    final C0270e c0270e = new C0270e(i11, screenWriterActivity, runnable);
                    PathInterpolator pathInterpolator = ScreenWriterAnimator.f15384a;
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
                    AbstractC6405j.m14277e(objectAnimatorOfFloat, "ofFloat(...)");
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 0.55f);
                    AbstractC6405j.m14277e(objectAnimatorOfFloat2, "ofFloat(...)");
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.55f);
                    AbstractC6405j.m14277e(objectAnimatorOfFloat3, "ofFloat(...)");
                    animatorSet.setDuration(300L);
                    animatorSet.setInterpolator(ScreenWriterAnimator.f15384a);
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                    animatorSet.addListener(new AnimatorListenerAdapter(c0244b, c0270e) { // from class: com.samsung.android.app.smartcapture.screenwriter.ScreenWriterAnimator$finish$1$1

                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ C0270e f15385a;

                        {
                            this.f15385a = c0270e;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            AbstractC6405j.m14278f(animation, "animation");
                            super.onAnimationEnd(animation);
                            this.f15385a.invoke();
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            AbstractC6405j.m14278f(animation, "animation");
                            super.onAnimationStart(animation);
                            boolean z12 = ScreenWriterActivity.f15264M3;
                        }
                    });
                    animatorSet.start();
                }
                break;
            default:
                GifPreviewActivity gifPreviewActivity = (GifPreviewActivity) this.f786c;
                boolean z12 = this.f785b;
                String str = (String) this.f787d;
                String str2 = (String) this.f788e;
                if (z12) {
                    gifPreviewActivity.f15864B3.sendEmptyMessage(1);
                } else {
                    int i12 = GifPreviewActivity.f15862C3;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                FileUtils.m6400b(str, str2);
                Log.m6501a("GifPreviewActivity", "copyFileToPinFolder() file copied = " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                if (!gifPreviewActivity.isDestroyed() && str2.equals(gifPreviewActivity.f15876p3)) {
                    gifPreviewActivity.f15875o3 = true;
                    if (!z12) {
                        gifPreviewActivity.f15864B3.sendEmptyMessage(0);
                    } else {
                        gifPreviewActivity.f15864B3.sendEmptyMessage(2);
                    }
                } else {
                    FileUtils.m6404f(str2);
                }
                break;
        }
    }
}
