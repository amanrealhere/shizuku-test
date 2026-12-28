package p013ah;

import android.content.DialogInterface;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotDeleteActivity;
import com.samsung.android.app.smartcapture.screenrecorder.notification.NotificationActivity;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.screenwriter.utils.SamsungAnalyticsUtils;

/* JADX INFO: renamed from: ah.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0256a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f756a;

    public /* synthetic */ DialogInterfaceOnClickListenerC0256a(int i11) {
        this.f756a = i11;
    }

    /* JADX INFO: renamed from: a */
    private final void m576a(DialogInterface dialogInterface, int i11) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i11) {
        switch (this.f756a) {
            case 0:
                dialogInterface.dismiss();
                break;
            case 1:
                boolean z9 = ScreenWriterActivity.f15264M3;
                SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
                SmartCaptureSamsungAnalyticsUtils.m6195a("360", "3615");
                break;
            case 2:
                int i12 = NotificationActivity.f13993f;
                dialogInterface.dismiss();
                break;
            case 3:
                int i13 = NotificationActivity.f13993f;
                dialogInterface.dismiss();
                break;
            case 4:
                int i14 = NotificationActivity.f13993f;
                dialogInterface.dismiss();
                break;
            case 5:
                int i15 = NotificationActivity.f13993f;
                dialogInterface.dismiss();
                break;
            case 6:
                int i16 = EditEventDialog.f10268o;
                break;
            case 7:
                break;
            default:
                int i17 = ScreenshotDeleteActivity.f13296H;
                dialogInterface.dismiss();
                break;
        }
    }
}
