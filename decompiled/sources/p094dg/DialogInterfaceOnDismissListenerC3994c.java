package p094dg;

import android.content.DialogInterface;
import android.view.View;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleFactory;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.ViewTableResultViewDialog;
import p015ak.RunnableC0272g;

/* JADX INFO: renamed from: dg.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnDismissListenerC3994c implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20759a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20760b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20761c;

    public /* synthetic */ DialogInterfaceOnDismissListenerC3994c(int i11, Object obj, Object obj2) {
        this.f20759a = i11;
        this.f20760b = obj;
        this.f20761c = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f20759a) {
            case 0:
                ((View) this.f20760b).removeCallbacks((RunnableC0272g) this.f20761c);
                break;
            default:
                CapsuleFactory.createViewTableCapsule$lambda$3$lambda$2$lambda$1((CapsuleFactory) this.f20760b, (ViewTableResultViewDialog) this.f20761c, dialogInterface);
                break;
        }
    }
}
