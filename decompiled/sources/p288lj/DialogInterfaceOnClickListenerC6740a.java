package p288lj;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController;

/* JADX INFO: renamed from: lj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC6740a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29345a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ScreenRecorderController f29346b;

    public /* synthetic */ DialogInterfaceOnClickListenerC6740a(ScreenRecorderController screenRecorderController, int i11) {
        this.f29345a = i11;
        this.f29346b = screenRecorderController;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i11) {
        switch (this.f29345a) {
            case 0:
                this.f29346b.f13920b.stopSelf();
                break;
            case 1:
                StringBuilder sb2 = new StringBuilder("package:");
                ScreenRecorderController screenRecorderController = this.f29346b;
                sb2.append(screenRecorderController.f13918a.getPackageName());
                Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse(sb2.toString()));
                intent.setFlags(268468224);
                screenRecorderController.f13918a.startActivity(intent);
                screenRecorderController.f13920b.stopSelf();
                break;
            default:
                ScreenRecorderController screenRecorderController2 = this.f29346b;
                screenRecorderController2.f13886C2.dismiss();
                screenRecorderController2.f13920b.stopSelf();
                break;
        }
    }
}
