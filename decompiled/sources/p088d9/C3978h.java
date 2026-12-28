package p088d9;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u;
import p172g9.AbstractC5116s;

/* JADX INFO: renamed from: d9.h */
/* JADX INFO: loaded from: classes.dex */
public class C3978h extends DialogInterfaceOnCancelListenerC0499u {

    /* JADX INFO: renamed from: a */
    public Dialog f20702a;

    /* JADX INFO: renamed from: b */
    public DialogInterface.OnCancelListener f20703b;

    /* JADX INFO: renamed from: c */
    public AlertDialog f20704c;

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f20703b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f20702a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f20704c == null) {
            Context context = getContext();
            AbstractC5116s.m12595e(context);
            this.f20704c = new AlertDialog.Builder(context).create();
        }
        return this.f20704c;
    }
}
