package p309mj;

import android.content.DialogInterface;
import com.samsung.android.app.smartcapture.screenrecorder.notification.NotificationActivity;

/* JADX INFO: renamed from: mj.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnDismissListenerC7281b implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30805a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ NotificationActivity f30806b;

    public /* synthetic */ DialogInterfaceOnDismissListenerC7281b(NotificationActivity notificationActivity, int i11) {
        this.f30805a = i11;
        this.f30806b = notificationActivity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i11 = this.f30805a;
        NotificationActivity notificationActivity = this.f30806b;
        switch (i11) {
            case 0:
                int i12 = NotificationActivity.f13993f;
                notificationActivity.finish();
                break;
            case 1:
                int i13 = NotificationActivity.f13993f;
                notificationActivity.finish();
                break;
            case 2:
                int i14 = NotificationActivity.f13993f;
                notificationActivity.finish();
                break;
            default:
                int i15 = NotificationActivity.f13993f;
                notificationActivity.finish();
                break;
        }
    }
}
