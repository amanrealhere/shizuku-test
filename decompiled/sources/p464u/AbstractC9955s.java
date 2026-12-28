package p464u;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import p545x9.AbstractC11804m6;
import p578y9.AbstractC12540nb;

/* JADX INFO: renamed from: u.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9955s implements InterfaceC9935a0, InterfaceC9959w, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public Rect f40798a;

    /* JADX INFO: renamed from: j */
    public static boolean m19244j() {
        return AbstractC12540nb.m22063d() && AbstractC11804m6.m21105d(PopupWindow.class, "semSetAllowOutsideTaskBounds", Boolean.TYPE) != null;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: a */
    public final boolean mo19219a(C9949m c9949m) {
        return false;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: e */
    public final boolean mo19220e(C9949m c9949m) {
        return false;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: h */
    public final void mo19221h(Context context, MenuC9947k menuC9947k) {
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo19199k(boolean z9);

    /* JADX INFO: renamed from: l */
    public abstract void mo19200l();

    /* JADX INFO: renamed from: m */
    public abstract void mo19201m(View view);

    /* JADX INFO: renamed from: n */
    public abstract void mo19202n(boolean z9);

    /* JADX INFO: renamed from: o */
    public abstract void mo19203o(int i11);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (C9944h) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C9944h) listAdapter).f40723a.m19232q((MenuItem) listAdapter.getItem(i11), this, !(this instanceof AbstractViewOnKeyListenerC9941e) ? 0 : 4);
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo19204p(int i11);

    /* JADX INFO: renamed from: q */
    public abstract void mo19205q(PopupWindow.OnDismissListener onDismissListener);

    /* JADX INFO: renamed from: r */
    public abstract void mo19206r(boolean z9);

    /* JADX INFO: renamed from: s */
    public abstract void mo19207s(int i11);
}
