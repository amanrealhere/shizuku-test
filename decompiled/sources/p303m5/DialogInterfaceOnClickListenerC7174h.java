package p303m5;

import android.content.DialogInterface;

/* JADX INFO: renamed from: m5.h */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC7174h implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7176i f30491a;

    public DialogInterfaceOnClickListenerC7174h(C7176i c7176i) {
        this.f30491a = c7176i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i11) {
        C7176i c7176i = this.f30491a;
        c7176i.f30495L = i11;
        c7176i.f30508H = -1;
        dialogInterface.dismiss();
    }
}
