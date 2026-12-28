package p464u;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import p334o2.C7783n;
import p335o3.InterfaceMenuItemC7790a;
import p522w9.AbstractC11227oc;

/* JADX INFO: renamed from: u.m */
/* JADX INFO: loaded from: classes.dex */
public final class C9949m implements InterfaceMenuItemC7790a {

    /* JADX INFO: renamed from: A */
    public ActionProviderVisibilityListenerC9950n f40759A;

    /* JADX INFO: renamed from: B */
    public MenuItem.OnActionExpandListener f40760B;

    /* JADX INFO: renamed from: D */
    public CharSequence f40762D;

    /* JADX INFO: renamed from: a */
    public final int f40763a;

    /* JADX INFO: renamed from: b */
    public final int f40764b;

    /* JADX INFO: renamed from: c */
    public final int f40765c;

    /* JADX INFO: renamed from: d */
    public final int f40766d;

    /* JADX INFO: renamed from: e */
    public CharSequence f40767e;

    /* JADX INFO: renamed from: f */
    public CharSequence f40768f;

    /* JADX INFO: renamed from: g */
    public Intent f40769g;

    /* JADX INFO: renamed from: h */
    public char f40770h;

    /* JADX INFO: renamed from: j */
    public char f40772j;

    /* JADX INFO: renamed from: l */
    public Drawable f40774l;

    /* JADX INFO: renamed from: n */
    public final MenuC9947k f40776n;

    /* JADX INFO: renamed from: o */
    public SubMenuC9939c0 f40777o;

    /* JADX INFO: renamed from: p */
    public MenuItem.OnMenuItemClickListener f40778p;

    /* JADX INFO: renamed from: q */
    public CharSequence f40779q;

    /* JADX INFO: renamed from: r */
    public CharSequence f40780r;

    /* JADX INFO: renamed from: y */
    public int f40787y;

    /* JADX INFO: renamed from: z */
    public View f40788z;

    /* JADX INFO: renamed from: i */
    public int f40771i = SpenSettingSelectionInfo.FIND_TYPE_WEB;

    /* JADX INFO: renamed from: k */
    public int f40773k = SpenSettingSelectionInfo.FIND_TYPE_WEB;

    /* JADX INFO: renamed from: m */
    public int f40775m = 0;

    /* JADX INFO: renamed from: s */
    public ColorStateList f40781s = null;

    /* JADX INFO: renamed from: t */
    public PorterDuff.Mode f40782t = null;

    /* JADX INFO: renamed from: u */
    public boolean f40783u = false;

    /* JADX INFO: renamed from: v */
    public boolean f40784v = false;

    /* JADX INFO: renamed from: w */
    public boolean f40785w = false;

    /* JADX INFO: renamed from: x */
    public int f40786x = 16;

    /* JADX INFO: renamed from: C */
    public boolean f40761C = false;

    public C9949m(MenuC9947k menuC9947k, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15) {
        this.f40776n = menuC9947k;
        this.f40763a = i12;
        this.f40764b = i11;
        this.f40765c = i13;
        this.f40766d = i14;
        this.f40767e = charSequence;
        this.f40787y = i15;
    }

    /* JADX INFO: renamed from: d */
    public static void m19239d(int i11, int i12, String str, StringBuilder sb2) {
        if ((i11 & i12) == i12) {
            sb2.append(str);
        }
    }

    @Override // p335o3.InterfaceMenuItemC7790a
    /* JADX INFO: renamed from: a */
    public final void mo16524a() {
        this.f40776n.m19231p(false);
    }

    @Override // p335o3.InterfaceMenuItemC7790a
    /* JADX INFO: renamed from: b */
    public final InterfaceMenuItemC7790a mo16525b(ActionProviderVisibilityListenerC9950n actionProviderVisibilityListenerC9950n) {
        this.f40788z = null;
        this.f40759A = actionProviderVisibilityListenerC9950n;
        this.f40776n.m19231p(true);
        ActionProviderVisibilityListenerC9950n actionProviderVisibilityListenerC9950n2 = this.f40759A;
        if (actionProviderVisibilityListenerC9950n2 != null) {
            actionProviderVisibilityListenerC9950n2.f40789a = new C7783n(this);
            actionProviderVisibilityListenerC9950n2.f40790b.setVisibilityListener(actionProviderVisibilityListenerC9950n2);
        }
        return this;
    }

    @Override // p335o3.InterfaceMenuItemC7790a
    /* JADX INFO: renamed from: c */
    public final ActionProviderVisibilityListenerC9950n mo16526c() {
        return this.f40759A;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f40787y & 8) == 0) {
            return false;
        }
        if (this.f40788z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f40760B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f40776n.mo19209d(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final Drawable m19240e(Drawable drawable) {
        if (drawable != null && this.f40785w && (this.f40783u || this.f40784v)) {
            drawable = drawable.mutate();
            if (this.f40783u) {
                drawable.setTintList(this.f40781s);
            }
            if (this.f40784v) {
                drawable.setTintMode(this.f40782t);
            }
            this.f40785w = false;
        }
        return drawable;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!m19241f()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f40760B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f40776n.mo19211f(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m19241f() {
        ActionProviderVisibilityListenerC9950n actionProviderVisibilityListenerC9950n;
        if ((this.f40787y & 8) != 0) {
            if (this.f40788z == null && (actionProviderVisibilityListenerC9950n = this.f40759A) != null) {
                this.f40788z = actionProviderVisibilityListenerC9950n.f40790b.onCreateActionView(this);
            }
            if (this.f40788z != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m19242g() {
        return (this.f40786x & 4) != 0;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f40788z;
        if (view != null) {
            return view;
        }
        ActionProviderVisibilityListenerC9950n actionProviderVisibilityListenerC9950n = this.f40759A;
        if (actionProviderVisibilityListenerC9950n == null) {
            return null;
        }
        View viewOnCreateActionView = actionProviderVisibilityListenerC9950n.f40790b.onCreateActionView(this);
        this.f40788z = viewOnCreateActionView;
        return viewOnCreateActionView;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f40773k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f40772j;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f40779q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f40764b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f40774l;
        if (drawable != null) {
            return m19240e(drawable);
        }
        int i11 = this.f40775m;
        if (i11 == 0) {
            return null;
        }
        Drawable drawableM20516a = AbstractC11227oc.m20516a(this.f40776n.f40732a, i11);
        this.f40775m = 0;
        this.f40774l = drawableM20516a;
        return m19240e(drawableM20516a);
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f40781s;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f40782t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f40769g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f40763a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f40771i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f40770h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f40765c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f40777o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f40767e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f40768f;
        return charSequence != null ? charSequence : this.f40767e;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f40780r;
    }

    /* JADX INFO: renamed from: h */
    public final void m19243h(boolean z9) {
        if (z9) {
            this.f40786x |= 32;
        } else {
            this.f40786x &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f40777o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f40761C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f40786x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f40786x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f40786x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        ActionProviderVisibilityListenerC9950n actionProviderVisibilityListenerC9950n = this.f40759A;
        if (actionProviderVisibilityListenerC9950n == null || !actionProviderVisibilityListenerC9950n.f40790b.overridesItemVisibility()) {
            return (this.f40786x & 8) == 0;
        }
        return (this.f40786x & 8) == 0 && this.f40759A.f40790b.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i11;
        this.f40788z = view;
        this.f40759A = null;
        if (view != null && view.getId() == -1 && (i11 = this.f40763a) > 0) {
            view.setId(i11);
        }
        MenuC9947k menuC9947k = this.f40776n;
        menuC9947k.f40742k = true;
        menuC9947k.m19231p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c11) {
        if (this.f40772j == c11) {
            return this;
        }
        this.f40772j = Character.toLowerCase(c11);
        this.f40776n.m19231p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z9) {
        int i11 = this.f40786x;
        int i12 = (z9 ? 1 : 0) | (i11 & (-2));
        this.f40786x = i12;
        if (i11 != i12) {
            this.f40776n.m19231p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z9) {
        int i11 = this.f40786x;
        int i12 = i11 & 4;
        MenuC9947k menuC9947k = this.f40776n;
        if (i12 == 0) {
            int i13 = (i11 & (-3)) | (z9 ? 2 : 0);
            this.f40786x = i13;
            if (i11 != i13) {
                menuC9947k.m19231p(false);
            }
            return this;
        }
        ArrayList arrayList = menuC9947k.f40737f;
        int size = arrayList.size();
        menuC9947k.m19238w();
        for (int i14 = 0; i14 < size; i14++) {
            C9949m c9949m = (C9949m) arrayList.get(i14);
            if (c9949m.f40764b == this.f40764b && c9949m.m19242g() && c9949m.isCheckable()) {
                boolean z11 = c9949m == this;
                int i15 = c9949m.f40786x;
                int i16 = (z11 ? 2 : 0) | (i15 & (-3));
                c9949m.f40786x = i16;
                if (i15 != i16) {
                    c9949m.f40776n.m19231p(false);
                }
            }
        }
        menuC9947k.m19237v();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z9) {
        if (z9) {
            this.f40786x |= 16;
        } else {
            this.f40786x &= -17;
        }
        this.f40776n.m19231p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f40775m = 0;
        this.f40774l = drawable;
        this.f40785w = true;
        this.f40776n.m19231p(false);
        return this;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f40781s = colorStateList;
        this.f40783u = true;
        this.f40785w = true;
        this.f40776n.m19231p(false);
        return this;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f40782t = mode;
        this.f40784v = true;
        this.f40785w = true;
        this.f40776n.m19231p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f40769g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c11) {
        if (this.f40770h == c11) {
            return this;
        }
        this.f40770h = c11;
        this.f40776n.m19231p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f40760B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f40778p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c11, char c12) {
        this.f40770h = c11;
        this.f40772j = Character.toLowerCase(c12);
        this.f40776n.m19231p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i11) {
        int i12 = i11 & 3;
        if (i12 != 0 && i12 != 1 && i12 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f40787y = i11;
        MenuC9947k menuC9947k = this.f40776n;
        menuC9947k.f40742k = true;
        menuC9947k.m19231p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i11) {
        setShowAsAction(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f40767e = charSequence;
        this.f40776n.m19231p(false);
        SubMenuC9939c0 subMenuC9939c0 = this.f40777o;
        if (subMenuC9939c0 != null) {
            subMenuC9939c0.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f40768f = charSequence;
        this.f40776n.m19231p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z9) {
        int i11 = this.f40786x;
        int i12 = (z9 ? 0 : 8) | (i11 & (-9));
        this.f40786x = i12;
        if (i11 != i12) {
            MenuC9947k menuC9947k = this.f40776n;
            menuC9947k.f40739h = true;
            menuC9947k.m19231p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f40767e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final InterfaceMenuItemC7790a setContentDescription(CharSequence charSequence) {
        this.f40779q = charSequence;
        this.f40776n.m19231p(false);
        return this;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final InterfaceMenuItemC7790a setTooltipText(CharSequence charSequence) {
        this.f40780r = charSequence;
        this.f40776n.m19231p(false);
        return this;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c11, int i11) {
        if (this.f40772j == c11 && this.f40773k == i11) {
            return this;
        }
        this.f40772j = Character.toLowerCase(c11);
        this.f40773k = KeyEvent.normalizeMetaState(i11);
        this.f40776n.m19231p(false);
        return this;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c11, int i11) {
        if (this.f40770h == c11 && this.f40771i == i11) {
            return this;
        }
        this.f40770h = c11;
        this.f40771i = KeyEvent.normalizeMetaState(i11);
        this.f40776n.m19231p(false);
        return this;
    }

    @Override // p335o3.InterfaceMenuItemC7790a, android.view.MenuItem
    public final MenuItem setShortcut(char c11, char c12, int i11, int i12) {
        this.f40770h = c11;
        this.f40771i = KeyEvent.normalizeMetaState(i11);
        this.f40772j = Character.toLowerCase(c12);
        this.f40773k = KeyEvent.normalizeMetaState(i12);
        this.f40776n.m19231p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i11) {
        this.f40774l = null;
        this.f40775m = i11;
        this.f40785w = true;
        this.f40776n.m19231p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i11) {
        setTitle(this.f40776n.f40732a.getString(i11));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i11) {
        int i12;
        MenuC9947k menuC9947k = this.f40776n;
        Context context = menuC9947k.f40732a;
        View viewInflate = LayoutInflater.from(context).inflate(i11, (ViewGroup) new LinearLayout(context), false);
        this.f40788z = viewInflate;
        this.f40759A = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i12 = this.f40763a) > 0) {
            viewInflate.setId(i12);
        }
        menuC9947k.f40742k = true;
        menuC9947k.m19231p(true);
        return this;
    }
}
