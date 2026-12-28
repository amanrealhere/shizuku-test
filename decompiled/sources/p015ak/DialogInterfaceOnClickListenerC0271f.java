package p015ak;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.notification.BaseNotification;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.screenwriter.utils.SamsungAnalyticsUtils;

/* JADX INFO: renamed from: ak.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0271f implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f798a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ScreenWriterActivity f799b;

    public /* synthetic */ DialogInterfaceOnClickListenerC0271f(ScreenWriterActivity screenWriterActivity, int i11) {
        this.f798a = i11;
        this.f799b = screenWriterActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i11) {
        int i12 = this.f798a;
        ScreenWriterActivity screenWriterActivity = this.f799b;
        switch (i12) {
            case 0:
                boolean z9 = ScreenWriterActivity.f15264M3;
                SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
                SmartCaptureSamsungAnalyticsUtils.m6195a("360", "3617");
                Log.m6504d("ScreenWriterActivity", "onSavedPressed()");
                screenWriterActivity.m7490l(false);
                break;
            case 1:
                boolean z11 = ScreenWriterActivity.f15264M3;
                Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", Uri.parse("package:" + screenWriterActivity.getApplicationContext().getPackageName()));
                intent.setFlags(268468224);
                screenWriterActivity.getApplicationContext().startActivity(intent);
                screenWriterActivity.m7470H(false);
                screenWriterActivity.m7491m(false, null);
                break;
            default:
                boolean z12 = ScreenWriterActivity.f15264M3;
                SamsungAnalyticsUtils samsungAnalyticsUtils2 = SamsungAnalyticsUtils.f15652a;
                SmartCaptureSamsungAnalyticsUtils.m6195a("360", "3616");
                BaseNotification.m6546b(screenWriterActivity.f15316b);
                screenWriterActivity.setResult(-1);
                screenWriterActivity.m7470H(false);
                screenWriterActivity.m7491m(true, null);
                break;
        }
    }
}
