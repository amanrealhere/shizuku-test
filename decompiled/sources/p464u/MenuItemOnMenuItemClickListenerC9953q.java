package p464u;

import android.view.MenuItem;

/* JADX INFO: renamed from: u.q */
/* JADX INFO: loaded from: classes.dex */
public final class MenuItemOnMenuItemClickListenerC9953q implements MenuItem.OnMenuItemClickListener {

    /* JADX INFO: renamed from: a */
    public final MenuItem.OnMenuItemClickListener f40794a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MenuItemC9954r f40795b;

    public MenuItemOnMenuItemClickListenerC9953q(MenuItemC9954r menuItemC9954r, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f40795b = menuItemC9954r;
        this.f40794a = onMenuItemClickListener;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f40794a.onMenuItemClick(this.f40795b.m11023n(menuItem));
    }
}
