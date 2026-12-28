package p288lj;

import android.content.DialogInterface;
import com.samsung.android.app.smartcapture.baseutil.pkg.PermissionAlertDialog;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController;

/* JADX INFO: renamed from: lj.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnCancelListenerC6745f implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29354a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f29355b;

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i11 = this.f29354a;
        Object obj = this.f29355b;
        switch (i11) {
            case 0:
                ((ScreenRecorderController) obj).f13920b.stopSelf();
                break;
            default:
                ((PermissionAlertDialog.ButtonListener) obj).mo6560b();
                break;
        }
    }
}
