package androidx.fragment.app;

import android.content.DialogInterface;

/* JADX INFO: renamed from: androidx.fragment.app.r */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnCancelListenerC0487r implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0499u f2058a;

    public DialogInterfaceOnCancelListenerC0487r(DialogInterfaceOnCancelListenerC0499u dialogInterfaceOnCancelListenerC0499u) {
        this.f2058a = dialogInterfaceOnCancelListenerC0499u;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC0499u dialogInterfaceOnCancelListenerC0499u = this.f2058a;
        if (dialogInterfaceOnCancelListenerC0499u.mDialog != null) {
            dialogInterfaceOnCancelListenerC0499u.onCancel(dialogInterfaceOnCancelListenerC0499u.mDialog);
        }
    }
}
