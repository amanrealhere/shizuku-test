package p464u;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import p228j.DialogInterfaceC5952n;

/* JADX INFO: renamed from: u.l */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnKeyListenerC9948l implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, InterfaceC9958v {

    /* JADX INFO: renamed from: a */
    public SubMenuC9939c0 f40756a;

    /* JADX INFO: renamed from: b */
    public DialogInterfaceC5952n f40757b;

    /* JADX INFO: renamed from: c */
    public C9943g f40758c;

    @Override // p464u.InterfaceC9958v
    /* JADX INFO: renamed from: A */
    public final boolean mo16A(MenuC9947k menuC9947k) {
        return false;
    }

    @Override // p464u.InterfaceC9958v
    /* JADX INFO: renamed from: d */
    public final void mo35d(MenuC9947k menuC9947k, boolean z9) {
        DialogInterfaceC5952n dialogInterfaceC5952n;
        if ((z9 || menuC9947k == this.f40756a) && (dialogInterfaceC5952n = this.f40757b) != null) {
            dialogInterfaceC5952n.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i11) {
        SubMenuC9939c0 subMenuC9939c0 = this.f40756a;
        C9943g c9943g = this.f40758c;
        if (c9943g.f40722f == null) {
            c9943g.f40722f = new C9942f(c9943g);
        }
        subMenuC9939c0.m19232q(c9943g.f40722f.getItem(i11), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f40758c.mo19196d(this.f40756a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        SubMenuC9939c0 subMenuC9939c0 = this.f40756a;
        if (i11 == 82 || i11 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f40757b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f40757b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                subMenuC9939c0.m19226c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return subMenuC9939c0.performShortcut(i11, keyEvent, 0);
    }
}
