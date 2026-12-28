package p449t;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import com.samsung.android.ocr.AbstractC2834b;
import java.lang.reflect.Constructor;
import p335o3.InterfaceMenuItemC7790a;
import p464u.ActionProviderVisibilityListenerC9950n;
import p464u.C9949m;
import p464u.MenuItemC9954r;

/* JADX INFO: renamed from: t.h */
/* JADX INFO: loaded from: classes.dex */
public final class C9610h {

    /* JADX INFO: renamed from: A */
    public CharSequence f39691A;

    /* JADX INFO: renamed from: B */
    public CharSequence f39692B;

    /* JADX INFO: renamed from: E */
    public CharSequence f39695E;

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ C9611i f39696F;

    /* JADX INFO: renamed from: a */
    public final Menu f39697a;

    /* JADX INFO: renamed from: h */
    public boolean f39704h;

    /* JADX INFO: renamed from: i */
    public int f39705i;

    /* JADX INFO: renamed from: j */
    public int f39706j;

    /* JADX INFO: renamed from: k */
    public CharSequence f39707k;

    /* JADX INFO: renamed from: l */
    public CharSequence f39708l;

    /* JADX INFO: renamed from: m */
    public int f39709m;

    /* JADX INFO: renamed from: n */
    public char f39710n;

    /* JADX INFO: renamed from: o */
    public int f39711o;

    /* JADX INFO: renamed from: p */
    public char f39712p;

    /* JADX INFO: renamed from: q */
    public int f39713q;

    /* JADX INFO: renamed from: r */
    public int f39714r;

    /* JADX INFO: renamed from: s */
    public boolean f39715s;

    /* JADX INFO: renamed from: t */
    public boolean f39716t;

    /* JADX INFO: renamed from: u */
    public boolean f39717u;

    /* JADX INFO: renamed from: v */
    public int f39718v;

    /* JADX INFO: renamed from: w */
    public int f39719w;

    /* JADX INFO: renamed from: x */
    public String f39720x;

    /* JADX INFO: renamed from: y */
    public String f39721y;

    /* JADX INFO: renamed from: z */
    public ActionProviderVisibilityListenerC9950n f39722z;

    /* JADX INFO: renamed from: C */
    public ColorStateList f39693C = null;

    /* JADX INFO: renamed from: D */
    public PorterDuff.Mode f39694D = null;

    /* JADX INFO: renamed from: b */
    public int f39698b = 0;

    /* JADX INFO: renamed from: c */
    public int f39699c = 0;

    /* JADX INFO: renamed from: d */
    public int f39700d = 0;

    /* JADX INFO: renamed from: e */
    public int f39701e = 0;

    /* JADX INFO: renamed from: f */
    public boolean f39702f = true;

    /* JADX INFO: renamed from: g */
    public boolean f39703g = true;

    public C9610h(C9611i c9611i, Menu menu) {
        this.f39696F = c9611i;
        this.f39697a = menu;
    }

    /* JADX INFO: renamed from: a */
    public final Object m18727a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f39696F.f39727c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e2) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m18728b(MenuItem menuItem) {
        C9611i c9611i = this.f39696F;
        Context context = c9611i.f39727c;
        boolean z9 = true;
        menuItem.setChecked(this.f39715s).setVisible(this.f39716t).setEnabled(this.f39717u).setCheckable(this.f39714r >= 1).setTitleCondensed(this.f39708l).setIcon(this.f39709m);
        int i11 = this.f39718v;
        if (i11 >= 0) {
            menuItem.setShowAsAction(i11);
        }
        if (this.f39721y != null) {
            if (context.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (c9611i.f39728d == null) {
                c9611i.f39728d = C9611i.m18729a(context);
            }
            Object obj = c9611i.f39728d;
            String str = this.f39721y;
            MenuItemOnMenuItemClickListenerC9609g menuItemOnMenuItemClickListenerC9609g = new MenuItemOnMenuItemClickListenerC9609g();
            menuItemOnMenuItemClickListenerC9609g.f39689a = obj;
            Class<?> cls = obj.getClass();
            try {
                menuItemOnMenuItemClickListenerC9609g.f39690b = cls.getMethod(str, MenuItemOnMenuItemClickListenerC9609g.f39688c);
                menuItem.setOnMenuItemClickListener(menuItemOnMenuItemClickListenerC9609g);
            } catch (Exception e2) {
                StringBuilder sbM8501r = AbstractC2834b.m8501r("Couldn't resolve menu item onClick handler ", str, " in class ");
                sbM8501r.append(cls.getName());
                InflateException inflateException = new InflateException(sbM8501r.toString());
                inflateException.initCause(e2);
                throw inflateException;
            }
        }
        if (this.f39714r >= 2) {
            if (menuItem instanceof C9949m) {
                C9949m c9949m = (C9949m) menuItem;
                c9949m.f40786x = (c9949m.f40786x & (-5)) | 4;
            } else if (menuItem instanceof MenuItemC9954r) {
                MenuItemC9954r menuItemC9954r = (MenuItemC9954r) menuItem;
                InterfaceMenuItemC7790a interfaceMenuItemC7790a = menuItemC9954r.f40796d;
                try {
                    if (menuItemC9954r.f40797e == null) {
                        menuItemC9954r.f40797e = interfaceMenuItemC7790a.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    menuItemC9954r.f40797e.invoke(interfaceMenuItemC7790a, Boolean.TRUE);
                } catch (Exception e11) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e11);
                }
            }
        }
        String str2 = this.f39720x;
        if (str2 != null) {
            menuItem.setActionView((View) m18727a(str2, C9611i.f39723e, c9611i.f39725a));
        } else {
            z9 = false;
        }
        int i12 = this.f39719w;
        if (i12 > 0) {
            if (z9) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i12);
            }
        }
        ActionProviderVisibilityListenerC9950n actionProviderVisibilityListenerC9950n = this.f39722z;
        if (actionProviderVisibilityListenerC9950n != null) {
            if (menuItem instanceof InterfaceMenuItemC7790a) {
                ((InterfaceMenuItemC7790a) menuItem).mo16525b(actionProviderVisibilityListenerC9950n);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.f39691A;
        boolean z11 = menuItem instanceof InterfaceMenuItemC7790a;
        if (z11) {
            ((InterfaceMenuItemC7790a) menuItem).setContentDescription(charSequence);
        } else {
            menuItem.setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f39692B;
        if (z11) {
            ((InterfaceMenuItemC7790a) menuItem).setTooltipText(charSequence2);
        } else {
            menuItem.setTooltipText(charSequence2);
        }
        char c11 = this.f39710n;
        int i13 = this.f39711o;
        if (z11) {
            ((InterfaceMenuItemC7790a) menuItem).setAlphabeticShortcut(c11, i13);
        } else {
            menuItem.setAlphabeticShortcut(c11, i13);
        }
        char c12 = this.f39712p;
        int i14 = this.f39713q;
        if (z11) {
            ((InterfaceMenuItemC7790a) menuItem).setNumericShortcut(c12, i14);
        } else {
            menuItem.setNumericShortcut(c12, i14);
        }
        PorterDuff.Mode mode = this.f39694D;
        if (mode != null) {
            if (z11) {
                ((InterfaceMenuItemC7790a) menuItem).setIconTintMode(mode);
            } else {
                menuItem.setIconTintMode(mode);
            }
        }
        ColorStateList colorStateList = this.f39693C;
        if (colorStateList != null) {
            if (z11) {
                ((InterfaceMenuItemC7790a) menuItem).setIconTintList(colorStateList);
            } else {
                menuItem.setIconTintList(colorStateList);
            }
        }
        if (z11) {
            ((InterfaceMenuItemC7790a) menuItem).mo16524a();
        }
        if (menuItem instanceof C9949m) {
            C9949m c9949m2 = (C9949m) menuItem;
            CharSequence charSequence3 = this.f39695E;
            if (TextUtils.equals(c9949m2.f40762D, charSequence3)) {
                return;
            }
            c9949m2.f40762D = charSequence3;
            c9949m2.f40776n.m19231p(false);
        }
    }
}
