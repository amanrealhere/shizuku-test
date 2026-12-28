package p309mj;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.samsung.android.app.smartcapture.screenrecorder.notification.NotificationActivity;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: mj.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC7283d implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30810a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ NotificationActivity f30811b;

    public /* synthetic */ DialogInterfaceOnClickListenerC7283d(NotificationActivity notificationActivity, int i11) {
        this.f30810a = i11;
        this.f30811b = notificationActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i11) {
        int i12 = this.f30810a;
        NotificationActivity notificationActivity = this.f30811b;
        switch (i12) {
            case 0:
                int i13 = NotificationActivity.f13993f;
                try {
                    Intent intent = new Intent();
                    intent.setData(Uri.parse("samsungapps://ProductDetail/com.sec.android.app.vepreload"));
                    intent.addFlags(268435456);
                    notificationActivity.startActivity(intent);
                } catch (ActivityNotFoundException e2) {
                    Log.m7176b("NotificationActivity", "startSamsungAppStore failed e=" + e2.getMessage());
                    return;
                }
                break;
            default:
                int i14 = NotificationActivity.f13993f;
                Executors.newSingleThreadExecutor().submit(new RunnableC7284e(notificationActivity, dialogInterface, 0));
                break;
        }
    }
}
