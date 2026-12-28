package androidx.fragment.app;

import android.content.DialogInterface;

/* JADX INFO: renamed from: androidx.fragment.app.s */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnDismissListenerC0491s implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0499u f2064a;

    public DialogInterfaceOnDismissListenerC0491s(DialogInterfaceOnCancelListenerC0499u dialogInterfaceOnCancelListenerC0499u) {
        this.f2064a = dialogInterfaceOnCancelListenerC0499u;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC0499u dialogInterfaceOnCancelListenerC0499u = this.f2064a;
        if (dialogInterfaceOnCancelListenerC0499u.mDialog != null) {
            dialogInterfaceOnCancelListenerC0499u.onDismiss(dialogInterfaceOnCancelListenerC0499u.mDialog);
        }
    }
}
