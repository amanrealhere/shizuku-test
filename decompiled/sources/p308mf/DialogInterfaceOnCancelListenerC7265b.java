package p308mf;

import android.content.DialogInterface;
import com.samsung.android.aidrawing.widget.AiDrawingDialog;

/* JADX INFO: renamed from: mf.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnCancelListenerC7265b implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30751a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AiDrawingDialog f30752b;

    public /* synthetic */ DialogInterfaceOnCancelListenerC7265b(AiDrawingDialog aiDrawingDialog, int i11) {
        this.f30751a = i11;
        this.f30752b = aiDrawingDialog;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i11 = this.f30751a;
        AiDrawingDialog aiDrawingDialog = this.f30752b;
        switch (i11) {
            case 0:
                aiDrawingDialog.f9876c = null;
                break;
            case 1:
                aiDrawingDialog.f9877d = null;
                break;
            case 2:
                aiDrawingDialog.f9875b = null;
                break;
            case 3:
                aiDrawingDialog.f9879f = null;
                break;
            default:
                aiDrawingDialog.f9877d = null;
                break;
        }
    }
}
