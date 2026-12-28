package p464u;

import android.view.ActionProvider;
import p334o2.C7783n;

/* JADX INFO: renamed from: u.n */
/* JADX INFO: loaded from: classes.dex */
public final class ActionProviderVisibilityListenerC9950n implements ActionProvider.VisibilityListener {

    /* JADX INFO: renamed from: a */
    public C7783n f40789a;

    /* JADX INFO: renamed from: b */
    public final ActionProvider f40790b;

    public ActionProviderVisibilityListenerC9950n(MenuItemC9954r menuItemC9954r, ActionProvider actionProvider) {
        this.f40790b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z9) {
        C7783n c7783n = this.f40789a;
        if (c7783n != null) {
            MenuC9947k menuC9947k = ((C9949m) c7783n.f32546a).f40776n;
            menuC9947k.f40739h = true;
            menuC9947k.m19231p(true);
        }
    }
}
