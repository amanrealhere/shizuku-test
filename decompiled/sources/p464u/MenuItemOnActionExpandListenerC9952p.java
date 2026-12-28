package p464u;

import android.view.MenuItem;

/* JADX INFO: renamed from: u.p */
/* JADX INFO: loaded from: classes.dex */
public final class MenuItemOnActionExpandListenerC9952p implements MenuItem.OnActionExpandListener {

    /* JADX INFO: renamed from: a */
    public final MenuItem.OnActionExpandListener f40792a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MenuItemC9954r f40793b;

    public MenuItemOnActionExpandListenerC9952p(MenuItemC9954r menuItemC9954r, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f40793b = menuItemC9954r;
        this.f40792a = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f40792a.onMenuItemActionCollapse(this.f40793b.m11023n(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f40792a.onMenuItemActionExpand(this.f40793b.m11023n(menuItem));
    }
}
