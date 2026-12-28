package p491v;

import androidx.appcompat.widget.AppCompatSpinner;
import p464u.InterfaceC9935a0;

/* JADX INFO: renamed from: v.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10522f0 extends AbstractViewOnTouchListenerC10568o1 {

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C10547k0 f42045M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ AppCompatSpinner f42046Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10522f0(AppCompatSpinner appCompatSpinner, AppCompatSpinner appCompatSpinner2, C10547k0 c10547k0) {
        super(appCompatSpinner2);
        this.f42046Q = appCompatSpinner;
        this.f42045M = c10547k0;
    }

    @Override // p491v.AbstractViewOnTouchListenerC10568o1
    /* JADX INFO: renamed from: b */
    public final InterfaceC9935a0 mo19192b() {
        return this.f42045M;
    }

    @Override // p491v.AbstractViewOnTouchListenerC10568o1
    /* JADX INFO: renamed from: c */
    public final boolean mo19193c() {
        AppCompatSpinner appCompatSpinner = this.f42046Q;
        if (appCompatSpinner.getInternalPopup().isShowing()) {
            return true;
        }
        appCompatSpinner.f1011f.mo19818k(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
        return true;
    }
}
