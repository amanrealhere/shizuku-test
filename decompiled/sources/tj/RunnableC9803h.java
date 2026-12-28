package tj;

import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureBaseServiceFragment;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: renamed from: tj.h */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC9803h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40222a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MainUiViewForStandAlone f40223b;

    public /* synthetic */ RunnableC9803h(MainUiViewForStandAlone mainUiViewForStandAlone, int i11) {
        this.f40222a = i11;
        this.f40223b = mainUiViewForStandAlone;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f40222a;
        MainUiViewForStandAlone mainUiViewForStandAlone = this.f40223b;
        switch (i11) {
            case 0:
                MainUiViewForStandAlone.m7297z(mainUiViewForStandAlone);
                break;
            case 1:
                int i12 = MainUiViewForStandAlone.f14724b3;
                File file = new File(mainUiViewForStandAlone.f14794i2.f13393g);
                if (!file.delete()) {
                    Log.m6501a("MainUiViewForStandAlone", "Failed to delete thumbnail file: " + file.getAbsolutePath());
                }
                break;
            case 2:
                int i13 = MainUiViewForStandAlone.f14724b3;
                Log.m6504d("MainUiViewForStandAlone", "TextExtraction icon clicked and wait to complete text extraction.");
                Log.m6504d("MainUiViewForStandAlone", "TextExtraction icon clicked after text extraction is completed.");
                Log.m6504d("MainUiViewForStandAlone", "cancelUiAutoCloseTimer");
                mainUiViewForStandAlone.f14790d.removeCallbacks(mainUiViewForStandAlone.f14741X2);
                mainUiViewForStandAlone.mo7287d();
                mainUiViewForStandAlone.setProgressVisibilityForTextExtraction(true);
                mainUiViewForStandAlone.f14738U2 = true;
                break;
            case 3:
                int i14 = MainUiViewForStandAlone.f14724b3;
                if (!mainUiViewForStandAlone.f14806t2) {
                    FileUtils.m6406h(new File(ScrollCaptureAbstractMainUiView.f14775F2));
                    ScrollCaptureBaseServiceFragment scrollCaptureBaseServiceFragment = mainUiViewForStandAlone.f14787a;
                    if (scrollCaptureBaseServiceFragment.m7366c()) {
                        scrollCaptureBaseServiceFragment.m7367e(mainUiViewForStandAlone, "SmartCapture");
                    }
                } else {
                    mainUiViewForStandAlone.m7303F(new RunnableC9803h(mainUiViewForStandAlone, 5));
                }
                break;
            case 4:
                int i15 = MainUiViewForStandAlone.f14724b3;
                mainUiViewForStandAlone.getClass();
                Log.m6504d("MainUiViewForStandAlone", "showUi");
                mainUiViewForStandAlone.setEnabled(true);
                mainUiViewForStandAlone.m7338s(mainUiViewForStandAlone.findViewById(R.id.scroll_capture_action_button_stand_alone_container));
                break;
            case 5:
                int i16 = MainUiViewForStandAlone.f14724b3;
                FileUtils.m6406h(new File(ScrollCaptureAbstractMainUiView.f14775F2));
                ScrollCaptureBaseServiceFragment scrollCaptureBaseServiceFragment2 = mainUiViewForStandAlone.f14787a;
                if (scrollCaptureBaseServiceFragment2.m7366c()) {
                    scrollCaptureBaseServiceFragment2.m7367e(mainUiViewForStandAlone, "SmartCapture");
                }
                break;
            case 6:
                int i17 = MainUiViewForStandAlone.f14724b3;
                mainUiViewForStandAlone.setAnimationRunning(false);
                mainUiViewForStandAlone.m7330c(false);
                break;
            case 7:
                int i18 = MainUiViewForStandAlone.f14724b3;
                if (mainUiViewForStandAlone.m7330c(true)) {
                    HashMap map = SamsungAnalyticsUtils.f13370a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("340", "3408", "Auto close");
                }
                break;
            default:
                int i19 = MainUiViewForStandAlone.f14724b3;
                try {
                    if (!new File(mainUiViewForStandAlone.f14739V2).delete()) {
                        Log.m6501a("MainUiViewForStandAlone", "Thumb del fail");
                    }
                } catch (Exception unused) {
                    Log.m6501a("MainUiViewForStandAlone", "Thumb del fail by exception");
                }
                break;
        }
    }
}
