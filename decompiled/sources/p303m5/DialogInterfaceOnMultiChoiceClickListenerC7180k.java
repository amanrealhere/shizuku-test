package p303m5;

import android.content.DialogInterface;
import java.util.HashSet;

/* JADX INFO: renamed from: m5.k */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnMultiChoiceClickListenerC7180k implements DialogInterface.OnMultiChoiceClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7181l f30502a;

    public DialogInterfaceOnMultiChoiceClickListenerC7180k(C7181l c7181l) {
        this.f30502a = c7181l;
    }

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public final void onClick(DialogInterface dialogInterface, int i11, boolean z9) {
        C7181l c7181l = this.f30502a;
        HashSet hashSet = c7181l.f30503L;
        if (z9) {
            c7181l.f30504M = hashSet.add(c7181l.f30506X[i11].toString()) | c7181l.f30504M;
        } else {
            c7181l.f30504M = hashSet.remove(c7181l.f30506X[i11].toString()) | c7181l.f30504M;
        }
    }
}
