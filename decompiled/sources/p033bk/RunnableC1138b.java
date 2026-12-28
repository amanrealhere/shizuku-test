package p033bk;

import android.media.SoundPool;
import android.view.animation.PathInterpolator;
import com.samsung.android.app.smartcapture.baseutil.setting.ScreenshotCaptureSound;
import com.samsung.android.app.smartcapture.screenwriter.capture.GlobalScreenshot;

/* JADX INFO: renamed from: bk.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1138b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5010a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GlobalScreenshot f5011b;

    public /* synthetic */ RunnableC1138b(GlobalScreenshot globalScreenshot, int i11) {
        this.f5010a = i11;
        this.f5011b = globalScreenshot;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SoundPool soundPool;
        int i11 = this.f5010a;
        GlobalScreenshot globalScreenshot = this.f5011b;
        switch (i11) {
            case 0:
                PathInterpolator pathInterpolator = GlobalScreenshot.f15393z;
                globalScreenshot.m7512c(true);
                break;
            case 1:
                PathInterpolator pathInterpolator2 = GlobalScreenshot.f15393z;
                globalScreenshot.m7510a("screen write was not started within 10000 ms");
                break;
            default:
                ScreenshotCaptureSound screenshotCaptureSound = globalScreenshot.f15397d;
                if (screenshotCaptureSound != null && (soundPool = screenshotCaptureSound.f13406a) != null) {
                    soundPool.release();
                    screenshotCaptureSound.f13406a = null;
                    break;
                }
                break;
        }
    }
}
