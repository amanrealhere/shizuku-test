package p012ab;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatSpinner;
import p491v.C10547k0;

/* JADX INFO: renamed from: ab.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0199k implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f578a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f579b;

    public /* synthetic */ C0199k(int i11, Object obj) {
        this.f578a = i11;
        this.f579b = obj;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        int i11 = this.f578a;
        Object obj = this.f579b;
        switch (i11) {
            case 0:
                C0214z c0214z = (C0214z) obj;
                c0214z.f615F2 = null;
                c0214z.f636c.removeCallbacks(c0214z.f632S2);
                break;
            default:
                AppCompatSpinner appCompatSpinner = ((C10547k0) obj).f42097z2;
                ViewTreeObserver viewTreeObserver = appCompatSpinner.getViewTreeObserver();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnGlobalLayoutListener(appCompatSpinner.f1004Q);
                    appCompatSpinner.f1004Q = null;
                    break;
                }
                break;
        }
    }
}
