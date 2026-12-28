package p309mj;

import android.content.DialogInterface;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.screenrecorder.notification.NotificationActivity;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.MediaUtil;

/* JADX INFO: renamed from: mj.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7284e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30812a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ NotificationActivity f30813b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ DialogInterface f30814c;

    public /* synthetic */ RunnableC7284e(NotificationActivity notificationActivity, DialogInterface dialogInterface, int i11) {
        this.f30812a = i11;
        this.f30813b = notificationActivity;
        this.f30814c = dialogInterface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f30812a;
        DialogInterface dialogInterface = this.f30814c;
        NotificationActivity notificationActivity = this.f30813b;
        switch (i11) {
            case 0:
                int i12 = NotificationActivity.f13993f;
                if (MediaUtils.m6437g(notificationActivity.getApplicationContext(), notificationActivity.f13995b) > 0) {
                    Log.m7178d("NotificationActivity", "Move to bin!");
                    if (MediaUtil.m7181a(notificationActivity.getApplicationContext(), notificationActivity.f13995b) > 0) {
                        Log.m7178d("NotificationActivity", "deleted!");
                    }
                } else {
                    Log.m7176b("NotificationActivity", "there is no file : " + notificationActivity.f13995b);
                }
                notificationActivity.runOnUiThread(new RunnableC7284e(notificationActivity, dialogInterface, 1));
                break;
            default:
                int i13 = NotificationActivity.f13993f;
                notificationActivity.m7047a();
                dialogInterface.dismiss();
                notificationActivity.finish();
                break;
        }
    }
}
