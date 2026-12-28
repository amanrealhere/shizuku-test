package p464u;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: u.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class SubMenuC9939c0 extends MenuC9947k implements SubMenu {

    /* JADX INFO: renamed from: A */
    public final C9949m f40713A;

    /* JADX INFO: renamed from: z */
    public final MenuC9947k f40714z;

    public SubMenuC9939c0(Context context, MenuC9947k menuC9947k, C9949m c9949m) {
        super(context);
        this.f40714z = menuC9947k;
        this.f40713A = c9949m;
    }

    @Override // p464u.MenuC9947k
    /* JADX INFO: renamed from: d */
    public final boolean mo19209d(C9949m c9949m) {
        return this.f40714z.mo19209d(c9949m);
    }

    @Override // p464u.MenuC9947k
    /* JADX INFO: renamed from: e */
    public final boolean mo19210e(MenuC9947k menuC9947k, MenuItem menuItem) {
        return super.mo19210e(menuC9947k, menuItem) || this.f40714z.mo19210e(menuC9947k, menuItem);
    }

    @Override // p464u.MenuC9947k
    /* JADX INFO: renamed from: f */
    public final boolean mo19211f(C9949m c9949m) {
        return this.f40714z.mo19211f(c9949m);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f40713A;
    }

    @Override // p464u.MenuC9947k
    /* JADX INFO: renamed from: j */
    public final String mo19212j() {
        C9949m c9949m = this.f40713A;
        int i11 = c9949m != null ? c9949m.f40763a : 0;
        if (i11 == 0) {
            return null;
        }
        return AbstractC8471a.m17545f(i11, "android:menu:actionviewstates:");
    }

    @Override // p464u.MenuC9947k
    /* JADX INFO: renamed from: k */
    public final MenuC9947k mo19213k() {
        return this.f40714z.mo19213k();
    }

    @Override // p464u.MenuC9947k
    /* JADX INFO: renamed from: m */
    public final boolean mo19214m() {
        return this.f40714z.mo19214m();
    }

    @Override // p464u.MenuC9947k
    /* JADX INFO: renamed from: n */
    public final boolean mo19215n() {
        return this.f40714z.mo19215n();
    }

    @Override // p464u.MenuC9947k
    /* JADX INFO: renamed from: o */
    public final boolean mo19216o() {
        return this.f40714z.mo19216o();
    }

    @Override // p464u.MenuC9947k, android.view.Menu
    public final void setGroupDividerEnabled(boolean z9) {
        this.f40714z.setGroupDividerEnabled(z9);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        m19236u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        m19236u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        m19236u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f40713A.setIcon(drawable);
        return this;
    }

    @Override // p464u.MenuC9947k, android.view.Menu
    public final void setQwertyMode(boolean z9) {
        this.f40714z.setQwertyMode(z9);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i11) {
        m19236u(0, null, i11, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i11) {
        m19236u(i11, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i11) {
        this.f40713A.setIcon(i11);
        return this;
    }
}
