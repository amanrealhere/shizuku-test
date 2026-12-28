package af;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.provider.Settings;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.base.p054sa.SaEvent;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.saccount.AiFeatureController;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsFragment;
import com.samsung.android.app.settings.ScreenshotToolbarSettings;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import java.util.HashMap;
import kotlin.jvm.internal.AbstractC6405j;
import p303m5.AbstractC7191v;
import p491v.InterfaceC10540i3;

/* JADX INFO: renamed from: af.j */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0252j implements InterfaceC10540i3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f749a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC7191v f750b;

    public /* synthetic */ C0252j(AbstractC7191v abstractC7191v, int i11) {
        this.f749a = i11;
        this.f750b = abstractC7191v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p491v.InterfaceC10540i3
    /* JADX INFO: renamed from: a */
    public final void mo569a(boolean z9) {
        int i11 = this.f749a;
        AbstractC7191v abstractC7191v = this.f750b;
        final int i12 = 1;
        switch (i11) {
            case 0:
                AiDrawingSettingsFragment aiDrawingSettingsFragment = (AiDrawingSettingsFragment) abstractC7191v;
                int i13 = AiDrawingSettingsFragment.f9466D2;
                long j11 = z9 ? 1L : 0L;
                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                Event.f8423a.getClass();
                SaEvent saEvent = Event.f8416N;
                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4791a(j11, saEvent.f8449a, saEvent.f8450b));
                AiFeatureController aiFeatureController = AiFeatureController.f9390a;
                Context contextRequireContext = aiDrawingSettingsFragment.requireContext();
                AbstractC6405j.m14277e(contextRequireContext, "requireContext(...)");
                aiFeatureController.getClass();
                if (AiFeatureController.m4996d(contextRequireContext)) {
                    aiDrawingSettingsFragment.m5031l().m5038d(z9);
                } else if (!z9 || !aiDrawingSettingsFragment.m5031l().f9482c.getBoolean("PREF_KEY_NEED_FTU_DIALOG", true)) {
                    if (!z9) {
                        FlowFactory.f8474a.getClass();
                        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.FinishDrawingPad.f8488a, "");
                    }
                    aiDrawingSettingsFragment.m5031l().m5038d(z9);
                } else if (aiDrawingSettingsFragment.getContext() != null) {
                    AiDrawingSamsungAnalyticsUtils.m4798h("Settings");
                    Intent intent = new Intent().setPackage("com.samsung.android.app.smartcapture");
                    AbstractC6405j.m14277e(intent, "setPackage(...)");
                    intent.addCategory("android.intent.category.DEFAULT");
                    intent.setAction("com.samsung.android.drawing.START_FTU_DIALOG");
                    aiDrawingSettingsFragment.startActivity(intent);
                }
                break;
            default:
                final ScreenshotToolbarSettings screenshotToolbarSettings = (ScreenshotToolbarSettings) abstractC7191v;
                final int i14 = 0;
                Object[] objArr = Settings.System.getInt(screenshotToolbarSettings.f9994t2.getContentResolver(), "enable_smart_capture", 1) != 0;
                Object[] objArr2 = screenshotToolbarSettings.f9994t2.getPackageManager().hasSystemFeature("com.sec.feature.overlaymagnifier") && Settings.System.getInt(screenshotToolbarSettings.f9994t2.getContentResolver(), "finger_magnifier", 0) != 0;
                if (z9 && objArr != true && objArr2 == true) {
                    AlertDialog alertDialog = screenshotToolbarSettings.f9995u2;
                    if (alertDialog != null) {
                        alertDialog.dismiss();
                        screenshotToolbarSettings.f9995u2 = null;
                    }
                    String str = String.format(screenshotToolbarSettings.getString(R.string.turn_off_ps), screenshotToolbarSettings.getString(R.string.magnifier_window));
                    String str2 = String.format(screenshotToolbarSettings.getString(R.string.to_use_ps_needs_to_be_turned_off), screenshotToolbarSettings.getString(R.string.samsung_capture), screenshotToolbarSettings.getString(R.string.magnifier_window));
                    if (screenshotToolbarSettings.getActivity() != null) {
                        screenshotToolbarSettings.f9995u2 = new AlertDialog.Builder(screenshotToolbarSettings.getActivity()).setTitle(str).setMessage(str2).setPositiveButton(screenshotToolbarSettings.getActivity().getString(R.string.turn_off), new DialogInterface.OnClickListener() { // from class: pg.c
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i15) {
                                switch (i14) {
                                    case 0:
                                        ScreenshotToolbarSettings screenshotToolbarSettings2 = screenshotToolbarSettings;
                                        screenshotToolbarSettings2.getClass();
                                        if (!Rune.f12995C) {
                                            Settings.System.putInt(screenshotToolbarSettings2.f9994t2.getContentResolver(), "finger_magnifier", 0);
                                        }
                                        Settings.System.putInt(screenshotToolbarSettings2.f9994t2.getContentResolver(), "enable_smart_capture", 1);
                                        screenshotToolbarSettings2.f9992r2.setChecked(true);
                                        break;
                                    default:
                                        ScreenshotToolbarSettings screenshotToolbarSettings3 = screenshotToolbarSettings;
                                        Settings.System.putInt(screenshotToolbarSettings3.f9994t2.getContentResolver(), "enable_smart_capture", 0);
                                        screenshotToolbarSettings3.f9992r2.setChecked(false);
                                        break;
                                }
                            }
                        }).setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() { // from class: pg.c
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i15) {
                                switch (i12) {
                                    case 0:
                                        ScreenshotToolbarSettings screenshotToolbarSettings2 = screenshotToolbarSettings;
                                        screenshotToolbarSettings2.getClass();
                                        if (!Rune.f12995C) {
                                            Settings.System.putInt(screenshotToolbarSettings2.f9994t2.getContentResolver(), "finger_magnifier", 0);
                                        }
                                        Settings.System.putInt(screenshotToolbarSettings2.f9994t2.getContentResolver(), "enable_smart_capture", 1);
                                        screenshotToolbarSettings2.f9992r2.setChecked(true);
                                        break;
                                    default:
                                        ScreenshotToolbarSettings screenshotToolbarSettings3 = screenshotToolbarSettings;
                                        Settings.System.putInt(screenshotToolbarSettings3.f9994t2.getContentResolver(), "enable_smart_capture", 0);
                                        screenshotToolbarSettings3.f9992r2.setChecked(false);
                                        break;
                                }
                            }
                        }).setOnDismissListener(new DialogInterfaceOnDismissListenerC0250h(5, screenshotToolbarSettings)).show();
                    }
                } else {
                    Settings.System.putInt(screenshotToolbarSettings.f9994t2.getContentResolver(), "enable_smart_capture", z9 ? 1 : 0);
                    if (!z9) {
                        Settings.System.putInt(screenshotToolbarSettings.f9994t2.getContentResolver(), "delete_shared_screenshots", 0);
                    }
                }
                Context context = screenshotToolbarSettings.f9994t2;
                HashMap map = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6199e(context, "4092", z9);
                break;
        }
    }
}
