package p464u;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p335o3.InterfaceMenuItemC7790a;

/* JADX INFO: renamed from: u.a */
/* JADX INFO: loaded from: classes.dex */
public final class C9934a implements InterfaceMenuItemC7790a {

    /* JADX INFO: renamed from: a */
    public CharSequence f40671a;

    /* JADX INFO: renamed from: b */
    public CharSequence f40672b;

    /* JADX INFO: renamed from: c */
    public Intent f40673c;

    /* JADX INFO: renamed from: d */
    public char f40674d;

    /* JADX INFO: renamed from: e */
    public int f40675e;

    /* JADX INFO: renamed from: f */
    public char f40676f;

    /* JADX INFO: renamed from: g */
    public int f40677g;

    /* JADX INFO: renamed from: h */
    public Drawable f40678h;

    /* JADX INFO: renamed from: i */
    public Context f40679i;

    /* JADX INFO: renamed from: j */
    public CharSequence f40680j;

    /* JADX INFO: renamed from: k */
    public CharSequence f40681k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f40682l;

    /* JADX INFO: renamed from: m */
    public PorterDuff.Mode f40683m;

    /* JADX INFO: renamed from: n */
    public boolean f40684n;

    /* JADX INFO: renamed from: o */
    public boolean f40685o;

    /* JADX INFO: renamed from: p */
    public int f40686p;

    @Override // p335o3.InterfaceMenuItemC7790a
    /* JADX INFO: renamed from: b */
    public final InterfaceMenuItemC7790a mo16525b(ActionProviderVisibilityListenerC9950n actionProviderVisibilityListenerC9950n) {
        throw new UnsupportedOperationException();
    }

    @Override // p335o3.InterfaceMenuItemC7790a
    /* JADX INFO: renamed from: c */
    public final ActionProviderVisibilityListenerC9950n mo16526c() {
        return null;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m19190d() {
        Drawable drawable = this.f40678h;
        if (drawable != null) {
            if (this.f40684n || this.f40685o) {
                this.f40678h = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.f40678h = drawableMutate;
                if (this.f40684n) {
                    drawableMutate.setTintList(this.f40682l);
                }
                if (this.f40685o) {
                    this.f40678h.setTintMode(this.f40683m);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f40677g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f40676f;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f40680j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f40678h;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f40682l;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f40683m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f40673c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f40675e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f40674d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f40671a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f40672b;
        return charSequence != null ? charSequence : this.f40671a;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f40681k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f40686p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f40686p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f40686p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f40686p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c11) {
        this.f40676f = Character.toLowerCase(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z9) {
        this.f40686p = (z9 ? 1 : 0) | (this.f40686p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z9) {
        this.f40686p = (z9 ? 2 : 0) | (this.f40686p & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f40680j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z9) {
        this.f40686p = (z9 ? 16 : 0) | (this.f40686p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f40678h = drawable;
        m19190d();
        return this;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f40682l = colorStateList;
        this.f40684n = true;
        m19190d();
        return this;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f40683m = mode;
        this.f40685o = true;
        m19190d();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f40673c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c11) {
        this.f40674d = c11;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c11, char c12) {
        this.f40674d = c11;
        this.f40676f = Character.toLowerCase(c12);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i11) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i11) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f40671a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f40672b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f40681k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z9) {
        this.f40686p = (this.f40686p & 8) | (z9 ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c11, int i11) {
        this.f40676f = Character.toLowerCase(c11);
        this.f40677g = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final InterfaceMenuItemC7790a setContentDescription(CharSequence charSequence) {
        this.f40680j = charSequence;
        return this;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c11, int i11) {
        this.f40674d = c11;
        this.f40675e = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i11) {
        this.f40671a = this.f40679i.getResources().getString(i11);
        return this;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final InterfaceMenuItemC7790a setTooltipText(CharSequence charSequence) {
        this.f40681k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i11) {
        this.f40678h = this.f40679i.getDrawable(i11);
        m19190d();
        return this;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final MenuItem setShortcut(char c11, char c12, int i11, int i12) {
        this.f40674d = c11;
        this.f40675e = KeyEvent.normalizeMetaState(i11);
        this.f40676f = Character.toLowerCase(c12);
        this.f40677g = KeyEvent.normalizeMetaState(i12);
        return this;
    }
}
