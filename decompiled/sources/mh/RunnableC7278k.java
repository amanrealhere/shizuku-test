package mh;

import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.util.Log;
import com.arcsoft.libarccommon.parameters.ASVLOFFSCREEN;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScrollInjector;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.core.MP4Recorder;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.gles.FullFrameRect;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.gles.WindowSurface;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.List;

/* JADX INFO: renamed from: mh.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7278k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30791a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f30792b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f30793c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f30794d;

    public /* synthetic */ RunnableC7278k(Object obj, Object obj2, long j11, int i11) {
        this.f30791a = i11;
        this.f30792b = obj;
        this.f30793c = obj2;
        this.f30794d = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f30791a;
        long j11 = this.f30794d;
        Object obj = this.f30793c;
        Object obj2 = this.f30792b;
        switch (i11) {
            case 0:
                ScrollInjector scrollInjector = (ScrollInjector) obj2;
                List list = (List) obj;
                int i12 = ScrollInjector.f11497m;
                try {
                    scrollInjector.m5872e(2, list, j11);
                } catch (Throwable th2) {
                    scrollInjector.f11500c.mo6510b(AbstractC2834b.m8492i("updateMulti failed: ", th2.getMessage()), new Object[0]);
                    return;
                }
                break;
            case 1:
                ScrollInjector scrollInjector2 = (ScrollInjector) obj2;
                List list2 = (List) obj;
                int i13 = ScrollInjector.f11497m;
                try {
                    scrollInjector2.m5872e(262, list2, j11);
                } catch (Throwable th3) {
                    scrollInjector2.f11500c.mo6510b(AbstractC2834b.m8492i("pointerUpMulti failed: ", th3.getMessage()), new Object[0]);
                    return;
                }
                break;
            case 2:
                ScrollInjector scrollInjector3 = (ScrollInjector) obj2;
                List list3 = (List) obj;
                int i14 = ScrollInjector.f11497m;
                try {
                    scrollInjector3.m5872e(3, list3, j11);
                } catch (Throwable th4) {
                    scrollInjector3.f11500c.mo6510b(AbstractC2834b.m8492i("cancelMulti failed: ", th4.getMessage()), new Object[0]);
                    return;
                }
                break;
            case 3:
                ScrollInjector scrollInjector4 = (ScrollInjector) obj2;
                List list4 = (List) obj;
                int i15 = ScrollInjector.f11497m;
                try {
                    scrollInjector4.m5872e(ASVLOFFSCREEN.ASVL_PAF_RGB16_R5G6B5, list4, j11);
                } catch (Throwable th5) {
                    scrollInjector4.f11500c.mo6510b(AbstractC2834b.m8492i("pointerDownMulti failed: ", th5.getMessage()), new Object[0]);
                    return;
                }
                break;
            default:
                MP4Recorder mP4Recorder = (MP4Recorder) obj2;
                float[] fArr = (float[]) obj;
                FullFrameRect fullFrameRect = mP4Recorder.f14332P;
                if (fullFrameRect != null) {
                    try {
                        fullFrameRect.m7161a(mP4Recorder.f14339W, fArr);
                        WindowSurface windowSurface = mP4Recorder.f14334R;
                        EGLExt.eglPresentationTimeANDROID(windowSurface.f14417a.f14414a, windowSurface.f14418b, j11);
                        WindowSurface windowSurface2 = mP4Recorder.f14334R;
                        if (!EGL14.eglSwapBuffers(windowSurface2.f14417a.f14414a, windowSurface2.f14418b)) {
                            Log.d("FlexModeRecordingGLES", "WARNING: swapBuffers() failed");
                        }
                    } catch (Exception e2) {
                        com.samsung.android.app.smartcapture.screenrecorder.util.Log.m7180f("MP4Recorder", "Ignore frame for exception: " + e2);
                    }
                }
                break;
        }
    }
}
