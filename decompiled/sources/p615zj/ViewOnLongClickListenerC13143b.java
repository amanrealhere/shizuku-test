package p615zj;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.samsung.android.app.smartcapture.baseutil.view.RevealImageView;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForScreenWrite;
import com.samsung.android.app.smartcapture.screenshot.toolbar.controller.ScreenshotToolbarContainerController;
import com.samsung.android.view.animation.SineInOut60;
import p012ab.C0201m;
import p527wj.RunnableC11458c;

/* JADX INFO: renamed from: zj.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnLongClickListenerC13143b implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48367a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f48368b;

    public /* synthetic */ ViewOnLongClickListenerC13143b(int i11, Object obj) {
        this.f48367a = i11;
        this.f48368b = obj;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int i11 = this.f48367a;
        Object obj = this.f48368b;
        switch (i11) {
            case 0:
                ScreenshotToolbarContainerController screenshotToolbarContainerController = (ScreenshotToolbarContainerController) obj;
                SineInOut60 sineInOut60 = new SineInOut60();
                Handler handler = new Handler(Looper.getMainLooper());
                if (!(view instanceof RevealImageView)) {
                    view.animate().scaleX(0.85f).scaleY(0.85f).setDuration(300L).setInterpolator(sineInOut60).start();
                    handler.postDelayed(new RunnableC11458c(11, screenshotToolbarContainerController, view), 300L);
                } else {
                    RevealImageView revealImageView = (RevealImageView) view;
                    revealImageView.setAnimationInterpolator(sineInOut60);
                    RectF rectF = revealImageView.f13485a;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(revealImageView.f13469E2, 0.85f);
                    valueAnimatorOfFloat.setDuration(300);
                    valueAnimatorOfFloat.setStartDelay(0);
                    valueAnimatorOfFloat.setInterpolator(null);
                    valueAnimatorOfFloat.addUpdateListener(new C0201m(4, revealImageView, new RectF(rectF)));
                    valueAnimatorOfFloat.start();
                    handler.postDelayed(new RunnableC11458c(10, screenshotToolbarContainerController, revealImageView), 300L);
                }
                break;
            case 1:
                ScreenshotToolbarContainerController screenshotToolbarContainerController2 = (ScreenshotToolbarContainerController) obj;
                screenshotToolbarContainerController2.m7457g(true, screenshotToolbarContainerController2.f15252p);
                screenshotToolbarContainerController2.m7455e();
                screenshotToolbarContainerController2.f15251o.mo7312b();
                break;
            default:
                int i12 = MainUiViewForScreenWrite.f14706P2;
                ((MainUiViewForScreenWrite) obj).m7284E(true);
                break;
        }
        return true;
    }
}
