package p088d9;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import p172g9.AbstractC5116s;

/* JADX INFO: renamed from: d9.b */
/* JADX INFO: loaded from: classes.dex */
public class DialogFragmentC3972b extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public Dialog f20684a;

    /* JADX INFO: renamed from: b */
    public DialogInterface.OnCancelListener f20685b;

    /* JADX INFO: renamed from: c */
    public AlertDialog f20686c;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f20685b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f20684a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f20686c == null) {
            Activity activity = getActivity();
            AbstractC5116s.m12595e(activity);
            this.f20686c = new AlertDialog.Builder(activity).create();
        }
        return this.f20686c;
    }
}
