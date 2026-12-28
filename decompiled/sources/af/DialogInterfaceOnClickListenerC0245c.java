package af;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.base.p054sa.SaEvent;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.databinding.AiDrawingSettingsLayoutBinding;
import com.samsung.android.aidrawing.settings.AiDrawingFtuDialog;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsDialog;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.aidrawing.settings.utils.SettingUtils;
import com.samsung.android.aidrawing.widget.AiDrawingDialog;
import com.samsung.android.app.smartcapture.screenrecorder.notification.NotificationActivity;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: af.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0245c implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f733a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f734b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f735c;

    public /* synthetic */ DialogInterfaceOnClickListenerC0245c(int i11, Object obj, Object obj2) {
        this.f733a = i11;
        this.f734b = obj;
        this.f735c = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i11) {
        int i12 = this.f733a;
        Object obj = this.f735c;
        Object obj2 = this.f734b;
        switch (i12) {
            case 0:
                new AiDrawingSettingsProvider(((AiDrawingFtuDialog) obj2).f9455a).m5038d(false);
                ((Function0) obj).invoke();
                AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils = AiDrawingSamsungAnalyticsUtils.f8400a;
                aiDrawingSamsungAnalyticsUtils.getClass();
                Event.f8423a.getClass();
                SaEvent saEvent = Event.f8419Q;
                String str = saEvent.f8449a;
                String str2 = saEvent.f8450b;
                long j11 = AiDrawingSamsungAnalyticsUtils.f8402c;
                aiDrawingSamsungAnalyticsUtils.getClass();
                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4791a(j11, str, str2));
                break;
            case 1:
                AiDrawingSettingsLayoutBinding aiDrawingSettingsLayoutBinding = (AiDrawingSettingsLayoutBinding) obj;
                AbstractC6405j.m14275c(aiDrawingSettingsLayoutBinding);
                SharedPreferences sharedPreferences = ((AiDrawingSettingsDialog) obj2).f9464a;
                sharedPreferences.edit().putInt("IMAGE_STYLE_KEY", aiDrawingSettingsLayoutBinding.f8830k2.getSelectedItemPosition()).apply();
                sharedPreferences.edit().putInt("GUIDANCE_SCALE_ARRAY", aiDrawingSettingsLayoutBinding.f8829j2.getSelectedItemPosition()).apply();
                sharedPreferences.edit().putInt("ORIGINAL_IMAGE_WEIGHT_ARRAY", aiDrawingSettingsLayoutBinding.f8832m2.getSelectedItemPosition()).apply();
                sharedPreferences.edit().putInt("IMAGEN_006_EDIT_MODE", aiDrawingSettingsLayoutBinding.f8828i2.getSelectedItemPosition()).apply();
                sharedPreferences.edit().putInt("ENABLE_IMAGEN2_KEY", aiDrawingSettingsLayoutBinding.f8831l2.getSelectedItemPosition()).apply();
                break;
            case 2:
                AiDrawingDialog.Companion companion = AiDrawingDialog.f9872h;
                SettingUtils.f9484a.getClass();
                Intent intent = new Intent();
                intent.addFlags(268468224);
                intent.setAction("com.samsung.android.settings.action.INTELLIGENCE_SERVICE_GLOBAL_SETTINGS");
                Bundle bundle = new Bundle();
                bundle.putString(":settings:fragment_args_key", "prevent_online_processing");
                intent.putExtra(":settings:show_fragment_args", bundle);
                ((DrawingActivity) obj2).startActivity(intent);
                ((AiDrawingDialog) obj).f9877d = null;
                break;
            case 3:
                AiDrawingDialog.Companion companion2 = AiDrawingDialog.f9872h;
                ((Activity) ((Context) obj2)).finish();
                ((AiDrawingDialog) obj).f9879f = null;
                FlowFactory.f8474a.getClass();
                SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
                sharedFlowDelegate.f8552d.m4809a(FlowEvent.FinishDrawingPad.f8488a, "");
                sharedFlowDelegate.f8552d.m4809a(FlowEvent.KillProcess.f8498a, "");
                break;
            case 4:
                AiDrawingDialog.Companion companion3 = AiDrawingDialog.f9872h;
                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                Event.f8423a.getClass();
                SaEvent saEvent2 = Event.f8407E;
                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent2.f8449a, saEvent2.f8450b));
                ((Function0) obj).invoke();
                ((AiDrawingDialog) obj2).f9877d = null;
                break;
            case 5:
                NotificationActivity notificationActivity = (NotificationActivity) obj2;
                Intent intent2 = (Intent) obj;
                int i13 = NotificationActivity.f13993f;
                try {
                    notificationActivity.startActivity(intent2);
                } catch (ActivityNotFoundException e2) {
                    Log.m7176b("NotificationActivity", "can not launch app store : " + e2);
                    return;
                }
                break;
            default:
                NotificationActivity notificationActivity2 = (NotificationActivity) obj2;
                String str3 = (String) obj;
                int i14 = NotificationActivity.f13993f;
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.addFlags(268435456);
                    intent3.setData(Uri.fromParts("package", str3, null));
                    notificationActivity2.startActivity(intent3);
                } catch (ActivityNotFoundException e11) {
                    Log.m7176b("NotificationActivity", "can not launch setting: " + e11);
                }
                break;
        }
    }

    public /* synthetic */ DialogInterfaceOnClickListenerC0245c(Function0 function0, AiDrawingDialog aiDrawingDialog) {
        this.f733a = 4;
        this.f735c = function0;
        this.f734b = aiDrawingDialog;
    }
}
