package p612zf;

import android.view.View;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.ViewTableResultViewDialog;

/* JADX INFO: renamed from: zf.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC13129a implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48331a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewTableResultViewDialog f48332b;

    public /* synthetic */ ViewOnClickListenerC13129a(ViewTableResultViewDialog viewTableResultViewDialog, int i11) {
        this.f48331a = i11;
        this.f48332b = viewTableResultViewDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i11 = this.f48331a;
        ViewTableResultViewDialog viewTableResultViewDialog = this.f48332b;
        switch (i11) {
            case 0:
                ViewTableResultViewDialog.attachFooter$lambda$23(viewTableResultViewDialog, view);
                break;
            case 1:
                ViewTableResultViewDialog.attachFooter$lambda$24(viewTableResultViewDialog, view);
                break;
            case 2:
                viewTableResultViewDialog.dismiss();
                break;
            case 3:
                viewTableResultViewDialog.dismiss();
                break;
            default:
                viewTableResultViewDialog.clearAllSelections();
                break;
        }
    }
}
