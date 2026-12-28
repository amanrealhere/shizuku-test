package p335o3;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;
import p464u.ActionProviderVisibilityListenerC9950n;

/* JADX INFO: renamed from: o3.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceMenuItemC7790a extends MenuItem {
    /* JADX INFO: renamed from: a */
    default void mo16524a() {
    }

    /* JADX INFO: renamed from: b */
    InterfaceMenuItemC7790a mo16525b(ActionProviderVisibilityListenerC9950n actionProviderVisibilityListenerC9950n);

    /* JADX INFO: renamed from: c */
    ActionProviderVisibilityListenerC9950n mo16526c();

    @Override // android.view.MenuItem
    int getAlphabeticModifiers();

    @Override // android.view.MenuItem
    CharSequence getContentDescription();

    @Override // android.view.MenuItem
    ColorStateList getIconTintList();

    @Override // android.view.MenuItem
    PorterDuff.Mode getIconTintMode();

    @Override // android.view.MenuItem
    int getNumericModifiers();

    @Override // android.view.MenuItem
    CharSequence getTooltipText();

    @Override // android.view.MenuItem
    MenuItem setAlphabeticShortcut(char c11, int i11);

    @Override // android.view.MenuItem
    InterfaceMenuItemC7790a setContentDescription(CharSequence charSequence);

    @Override // android.view.MenuItem
    MenuItem setIconTintList(ColorStateList colorStateList);

    @Override // android.view.MenuItem
    MenuItem setIconTintMode(PorterDuff.Mode mode);

    @Override // android.view.MenuItem
    MenuItem setNumericShortcut(char c11, int i11);

    @Override // android.view.MenuItem
    MenuItem setShortcut(char c11, char c12, int i11, int i12);

    @Override // android.view.MenuItem
    InterfaceMenuItemC7790a setTooltipText(CharSequence charSequence);
}
