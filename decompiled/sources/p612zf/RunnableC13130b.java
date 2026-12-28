package p612zf;

import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.ViewTableResultViewDialog;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.ViewTableResultViewDialog$configCallbacks$1;

/* JADX INFO: renamed from: zf.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC13130b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48333a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewTableResultViewDialog f48334b;

    public /* synthetic */ RunnableC13130b(ViewTableResultViewDialog viewTableResultViewDialog, int i11) {
        this.f48333a = i11;
        this.f48334b = viewTableResultViewDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f48333a;
        ViewTableResultViewDialog viewTableResultViewDialog = this.f48334b;
        switch (i11) {
            case 0:
                ViewTableResultViewDialog.dismiss$lambda$16(viewTableResultViewDialog);
                break;
            default:
                ViewTableResultViewDialog$configCallbacks$1.onConfigurationChanged$lambda$0(viewTableResultViewDialog);
                break;
        }
    }
}
