package p526wg;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.Display;
import android.view.GestureDetector;
import android.view.View;
import android.widget.Toast;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$liveScrollCallback$1;
import com.samsung.android.app.smartcapture.aiassist.controller.event.DeferredActionDownHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.SelectGestureHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveGestureRouter;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow$attach$view$1;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScrollGestureHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScrollInjector;
import com.samsung.android.app.smartcapture.aiassist.controller.state.WindowState;
import com.samsung.android.app.smartcapture.aiassist.controller.window.AiSelectWindowManager;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.receiver.LangPackDownloadReceiver;
import com.samsung.android.app.smartcapture.aiassist.util.SaveScreenshotUtil;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.image.FileSaveTask;
import com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.sdk.scs.p071ai.translation.C3058g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: renamed from: wg.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C11449a implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44364a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AiAssistSmartSelectActivity f44365b;

    public /* synthetic */ C11449a(int i11, AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        this.f44364a = i11;
        this.f44365b = aiAssistSmartSelectActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Bitmap bitmapCopy;
        String packageName;
        LiveScrollWindow liveScrollWindow;
        Display display;
        OverlayViewController overlayViewController;
        int i11 = 6;
        boolean z9 = true;
        boolean z11 = true;
        z9 = true;
        switch (this.f44364a) {
            case 0:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity = this.f44365b;
                AiAssistSmartSelectActivity.Companion companion = AiAssistSmartSelectActivity.f10317q4;
                SaveScreenshotUtil saveScreenshotUtil = SaveScreenshotUtil.f12453a;
                Bitmap bitmapM5601S = aiAssistSmartSelectActivity.m5601S();
                C11449a c11449a = new C11449a(8, aiAssistSmartSelectActivity);
                saveScreenshotUtil.getClass();
                if (FileUtils.m6399a()) {
                    Toast.makeText(aiAssistSmartSelectActivity, R.string.ai_assist_image_saved_in_gallery_toast, 1).show();
                    Rect rect = new Rect(0, 0, bitmapM5601S.getWidth(), bitmapM5601S.getHeight());
                    Rect rectM6328n = DeviceUtils.m6328n(aiAssistSmartSelectActivity, bitmapM5601S.getWidth(), bitmapM5601S.getHeight(), true, false);
                    rectM6328n.intersect(rect);
                    if (rectM6328n.isEmpty() || rectM6328n.equals(rect)) {
                        Bitmap.Config config = bitmapM5601S.getConfig();
                        if (config == null) {
                            config = Bitmap.Config.ARGB_8888;
                        }
                        bitmapCopy = bitmapM5601S.copy(config, false);
                        AbstractC6405j.m14277e(bitmapCopy, "copy(...)");
                    } else {
                        bitmapCopy = Bitmap.createBitmap(bitmapM5601S, rectM6328n.left, rectM6328n.top, rectM6328n.width(), rectM6328n.height());
                        AbstractC6405j.m14277e(bitmapCopy, "createBitmap(...)");
                    }
                    String str = ImageUtils.m6478o(aiAssistSmartSelectActivity) ? "png" : "jpg";
                    ComponentName componentNameM6278C = DeviceUtils.m6278C(aiAssistSmartSelectActivity);
                    if (componentNameM6278C == null || (packageName = componentNameM6278C.getPackageName()) == null) {
                        packageName = "";
                    }
                    String strM6402d = FileUtils.m6402d(aiAssistSmartSelectActivity, "Screenshot_%s_%s", System.currentTimeMillis(), DeviceUtils.m6281F(aiAssistSmartSelectActivity, packageName), str);
                    AbstractC6405j.m14277e(strM6402d, "createFilePathNameUnderSaveAsDir(...)");
                    ImageFileManager imageFileManager = new ImageFileManager();
                    imageFileManager.f13143a.add(0, new FileSaveTask(strM6402d, bitmapCopy, null));
                    imageFileManager.m6463a(aiAssistSmartSelectActivity, new C3058g(aiAssistSmartSelectActivity, imageFileManager, c11449a, z9 ? 1 : 0));
                } else {
                    Toast.makeText(aiAssistSmartSelectActivity, R.string.not_enough_storage, 1).show();
                    c11449a.invoke();
                }
                return Unit.f28134a;
            case 1:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity2 = this.f44365b;
                AiAssistSmartSelectActivity.Companion companion2 = AiAssistSmartSelectActivity.f10317q4;
                return new LangPackDownloadReceiver(aiAssistSmartSelectActivity2.m5603U());
            case 2:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity3 = this.f44365b;
                LiveScrollWindow liveScrollWindow2 = aiAssistSmartSelectActivity3.f10335I2;
                if ((liveScrollWindow2 == null || !liveScrollWindow2.m5843m()) && ((liveScrollWindow = aiAssistSmartSelectActivity3.f10335I2) == null || !liveScrollWindow.f11452w)) {
                    z9 = false;
                }
                return Boolean.valueOf(z9);
            case 3:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity4 = this.f44365b;
                AiAssistSmartSelectActivity.Companion companion3 = AiAssistSmartSelectActivity.f10317q4;
                Context baseContext = aiAssistSmartSelectActivity4.getBaseContext();
                SelectGestureHandler selectGestureHandler = aiAssistSmartSelectActivity4.f10374b4;
                if (selectGestureHandler != null) {
                    return new GestureDetector(baseContext, selectGestureHandler);
                }
                AbstractC6405j.m14283k("selectGestureHandler");
                throw null;
            case 4:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity5 = this.f44365b;
                AiAssistSmartSelectActivity.Companion companion4 = AiAssistSmartSelectActivity.f10317q4;
                ScrollInjector scrollInjector = aiAssistSmartSelectActivity5.f10333H2;
                if (scrollInjector == null) {
                    scrollInjector = new ScrollInjector(aiAssistSmartSelectActivity5, new C11449a(10, aiAssistSmartSelectActivity5));
                    aiAssistSmartSelectActivity5.f10333H2 = scrollInjector;
                }
                ScrollInjector scrollInjector2 = scrollInjector;
                C11449a c11449a2 = new C11449a(7, aiAssistSmartSelectActivity5);
                AiAssistSmartSelectActivity$liveScrollCallback$1 aiAssistSmartSelectActivity$liveScrollCallback$1 = aiAssistSmartSelectActivity5.f10353R2;
                Rune.f13043a.getClass();
                return new LiveGestureRouter(AbstractC7333p.m15779i(new ScrollGestureHandler(aiAssistSmartSelectActivity5, 2, scrollInjector2, c11449a2, aiAssistSmartSelectActivity$liveScrollCallback$1, false, ((Boolean) Rune.f13076n0.getValue()).booleanValue())));
            case 5:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity6 = this.f44365b;
                AiAssistSmartSelectActivity.Companion companion5 = AiAssistSmartSelectActivity.f10317q4;
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding = aiAssistSmartSelectActivity6.f10377d3;
                if (aiSelectMainLayoutBinding == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                View view = aiSelectMainLayoutBinding.f25716e;
                AbstractC6405j.m14277e(view, "getRoot(...)");
                return new DeferredActionDownHandler(view, new C11449a(i11, aiAssistSmartSelectActivity6), new C11450b(4, aiAssistSmartSelectActivity6));
            case 6:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity7 = this.f44365b;
                AiAssistSmartSelectActivity.Companion companion6 = AiAssistSmartSelectActivity.f10317q4;
                return Boolean.valueOf(aiAssistSmartSelectActivity7.m5603U().f11890j2 && (display = aiAssistSmartSelectActivity7.f10366X3) != null && DexUtils.m6360i(display));
            case 7:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity8 = this.f44365b;
                LiveScrollWindow liveScrollWindow3 = aiAssistSmartSelectActivity8.f10335I2;
                if (liveScrollWindow3 != null) {
                    LiveScrollWindow$attach$view$1 liveScrollWindow$attach$view$1 = liveScrollWindow3.f11436g;
                    IBinder windowToken = liveScrollWindow$attach$view$1 != null ? liveScrollWindow$attach$view$1.getWindowToken() : null;
                    if (windowToken != null) {
                        return windowToken;
                    }
                }
                return aiAssistSmartSelectActivity8.getWindow().getDecorView().getWindowToken();
            case 8:
                AiAssistSmartSelectActivity.m5583G(this.f44365b, false, null, false, 6);
                return Unit.f28134a;
            case 9:
                AiAssistSmartSelectActivity.m5583G(this.f44365b, false, null, false, 6);
                return Unit.f28134a;
            case 10:
                LiveScrollWindow liveScrollWindow4 = this.f44365b.f10335I2;
                return Boolean.valueOf(liveScrollWindow4 != null ? liveScrollWindow4.m5834c() : true);
            case 11:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity9 = this.f44365b;
                AiAssistSmartSelectActivity.Companion companion7 = AiAssistSmartSelectActivity.f10317q4;
                ScreenBoundaryInfo screenBoundaryInfo = aiAssistSmartSelectActivity9.f10324C3;
                if (screenBoundaryInfo != null) {
                    return screenBoundaryInfo;
                }
                AbstractC6405j.m14283k("screenBoundaryInfo");
                throw null;
            case 12:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity10 = this.f44365b;
                AiAssistSmartSelectActivity.Companion companion8 = AiAssistSmartSelectActivity.f10317q4;
                return Boolean.valueOf(aiAssistSmartSelectActivity10.m5595M().f11327a);
            case 13:
                return this.f44365b.f10391k3;
            case 14:
                AiSelectWindowManager aiSelectWindowManager = this.f44365b.f10342L3;
                if (aiSelectWindowManager != null) {
                    return (WindowState) aiSelectWindowManager.f11930c.getValue();
                }
                AbstractC6405j.m14283k("aiSelectWindowManager");
                throw null;
            case 15:
                return this.f44365b.f10391k3;
            case 16:
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding2 = this.f44365b.f10377d3;
                if (aiSelectMainLayoutBinding2 != null) {
                    aiSelectMainLayoutBinding2.f11951r2.m6160g();
                    return Unit.f28134a;
                }
                AbstractC6405j.m14283k("binding");
                throw null;
            case 17:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity11 = this.f44365b;
                AiAssistSmartSelectActivity.Companion companion9 = AiAssistSmartSelectActivity.f10317q4;
                aiAssistSmartSelectActivity11.m5598P().m5822a();
                return Unit.f28134a;
            case 18:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity12 = this.f44365b;
                AiAssistSmartSelectActivity.Companion companion10 = AiAssistSmartSelectActivity.f10317q4;
                aiAssistSmartSelectActivity12.m5598P().f11347e.removeCallbacksAndMessages(null);
                return Unit.f28134a;
            case 19:
                return this.f44365b.f10391k3;
            case 20:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity13 = this.f44365b;
                AiAssistSmartSelectActivity.Companion companion11 = AiAssistSmartSelectActivity.f10317q4;
                return aiAssistSmartSelectActivity13.m5601S();
            case 21:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity14 = this.f44365b;
                AiAssistSmartSelectActivity.Companion companion12 = AiAssistSmartSelectActivity.f10317q4;
                aiAssistSmartSelectActivity14.m5598P().f11347e.removeCallbacksAndMessages(null);
                return Unit.f28134a;
            case 22:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity15 = this.f44365b;
                if (!aiAssistSmartSelectActivity15.f10332G3 && (overlayViewController = aiAssistSmartSelectActivity15.f10391k3) != null) {
                    overlayViewController.m6151h();
                }
                return Unit.f28134a;
            case 23:
                this.f44365b.f10350P3.invoke(Boolean.FALSE);
                return Unit.f28134a;
            case 24:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity16 = this.f44365b;
                AiAssistSmartSelectActivity.Companion companion13 = AiAssistSmartSelectActivity.f10317q4;
                return aiAssistSmartSelectActivity16.m5601S();
            case 25:
                return Boolean.valueOf(this.f44365b.f10336I3);
            case 26:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity17 = this.f44365b;
                if (aiAssistSmartSelectActivity17.f10391k3 == null) {
                    aiAssistSmartSelectActivity17.f10412x2.m6514d("overlayController is not exist. So, ignore", new Object[0]);
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            case 27:
                return this.f44365b.f10391k3;
            default:
                this.f44365b.f10365X2.run();
                return Unit.f28134a;
        }
    }
}
