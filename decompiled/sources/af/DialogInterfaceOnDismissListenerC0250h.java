package af;

import android.content.DialogInterface;
import android.provider.Settings;
import android.view.animation.PathInterpolator;
import com.samsung.android.aidrawing.settings.AiDrawingFtuDialog;
import com.samsung.android.app.settings.ScreenshotToolbarSettings;
import com.samsung.android.app.settings.SettingsFragment;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.MultiAddEventActivity;
import com.samsung.android.app.smartcapture.aiassist.setting.FirstTimeUseAiSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.setting.FirstTimeUseAiSelectByPalmSwipeActivity;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotDeleteActivity;
import com.samsung.android.app.smartcapture.screenshot.ScreenshotUiService;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.screenwriter.capture.GlobalScreenshot;
import p033bk.RunnableC1138b;

/* JADX INFO: renamed from: af.h */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnDismissListenerC0250h implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f745a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f746b;

    public /* synthetic */ DialogInterfaceOnDismissListenerC0250h(int i11, Object obj) {
        this.f745a = i11;
        this.f746b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i11 = this.f745a;
        Object obj = this.f746b;
        switch (i11) {
            case 0:
                try {
                    ((AiDrawingFtuDialog) obj).f9455a.finish();
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                ScreenWriterActivity screenWriterActivity = (ScreenWriterActivity) obj;
                boolean z9 = ScreenWriterActivity.f15264M3;
                screenWriterActivity.m7470H(false);
                screenWriterActivity.m7491m(false, null);
                break;
            case 2:
                int i12 = FirstTimeUseAiSelectActivity.f12232u2;
                ((FirstTimeUseAiSelectActivity) obj).finish();
                break;
            case 3:
                LoggerBase loggerBase = FirstTimeUseAiSelectByPalmSwipeActivity.f12235w2;
                ((FirstTimeUseAiSelectByPalmSwipeActivity) obj).finish();
                break;
            case 4:
                PathInterpolator pathInterpolator = GlobalScreenshot.f15393z;
                ((RunnableC1138b) obj).run();
                break;
            case 5:
                ScreenshotToolbarSettings screenshotToolbarSettings = (ScreenshotToolbarSettings) obj;
                screenshotToolbarSettings.f9992r2.setChecked(Settings.System.getInt(screenshotToolbarSettings.f9994t2.getContentResolver(), "enable_smart_capture", 0) == 1);
                break;
            case 6:
                SettingsFragment settingsFragment = (SettingsFragment) obj;
                settingsFragment.f10033t2.m1666G(Settings.System.getInt(settingsFragment.f10030q2.getContentResolver(), "enable_smart_capture", 0) == 1);
                break;
            case 7:
                ScreenshotUiService screenshotUiService = ScreenshotUiService.f14762X;
                ((ScreenshotUiService) obj).m7328c();
                break;
            case 8:
                MultiAddEventActivity multiAddEventActivity = (MultiAddEventActivity) obj;
                if (!multiAddEventActivity.f10300x2 && !multiAddEventActivity.f10301y2) {
                    multiAddEventActivity.finish();
                    break;
                }
                break;
            default:
                int i13 = ScreenshotDeleteActivity.f13296H;
                ((ScreenshotDeleteActivity) obj).finish();
                break;
        }
    }
}
