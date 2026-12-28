package p464u;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import p081d2.AbstractC3726b;
import p335o3.InterfaceMenuItemC7790a;
import p600z.C12938f0;

/* JADX INFO: renamed from: u.z */
/* JADX INFO: loaded from: classes.dex */
public class MenuC9962z extends AbstractC3726b implements Menu {

    /* JADX INFO: renamed from: d */
    public final MenuC9947k f40817d;

    public MenuC9962z(Context context, MenuC9947k menuC9947k) {
        super(context);
        if (menuC9947k == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f40817d = menuC9947k;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m11023n(this.f40817d.m19224a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i11, int i12, int i13, ComponentName componentName, Intent[] intentArr, Intent intent, int i14, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f40817d.addIntentOptions(i11, i12, i13, componentName, intentArr, intent, i14, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i15 = 0; i15 < length; i15++) {
                menuItemArr[i15] = m11023n(menuItemArr2[i15]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f40817d.addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        C12938f0 c12938f0 = (C12938f0) this.f19915c;
        if (c12938f0 != null) {
            c12938f0.clear();
        }
        this.f40817d.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f40817d.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i11) {
        return m11023n(this.f40817d.findItem(i11));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i11) {
        return m11023n(this.f40817d.getItem(i11));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f40817d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i11, KeyEvent keyEvent) {
        return this.f40817d.isShortcutKey(i11, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i11, int i12) {
        return this.f40817d.performIdentifierAction(i11, i12);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i11, KeyEvent keyEvent, int i12) {
        return this.f40817d.performShortcut(i11, keyEvent, i12);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i11) {
        if (((C12938f0) this.f19915c) != null) {
            int i12 = 0;
            while (true) {
                C12938f0 c12938f0 = (C12938f0) this.f19915c;
                if (i12 >= c12938f0.f47858c) {
                    break;
                }
                if (((InterfaceMenuItemC7790a) c12938f0.m22432f(i12)).getGroupId() == i11) {
                    ((C12938f0) this.f19915c).m22433g(i12);
                    i12--;
                }
                i12++;
            }
        }
        this.f40817d.removeGroup(i11);
    }

    @Override // android.view.Menu
    public final void removeItem(int i11) {
        if (((C12938f0) this.f19915c) != null) {
            int i12 = 0;
            while (true) {
                C12938f0 c12938f0 = (C12938f0) this.f19915c;
                if (i12 >= c12938f0.f47858c) {
                    break;
                }
                if (((InterfaceMenuItemC7790a) c12938f0.m22432f(i12)).getItemId() == i11) {
                    ((C12938f0) this.f19915c).m22433g(i12);
                    break;
                }
                i12++;
            }
        }
        this.f40817d.removeItem(i11);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i11, boolean z9, boolean z11) {
        this.f40817d.setGroupCheckable(i11, z9, z11);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i11, boolean z9) {
        this.f40817d.setGroupEnabled(i11, z9);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i11, boolean z9) {
        this.f40817d.setGroupVisible(i11, z9);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z9) {
        this.f40817d.setQwertyMode(z9);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f40817d.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i11) {
        return this.f40817d.addSubMenu(i11);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i11) {
        return m11023n(this.f40817d.add(i11));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i11, int i12, int i13, CharSequence charSequence) {
        return this.f40817d.addSubMenu(i11, i12, i13, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i11, int i12, int i13, CharSequence charSequence) {
        return m11023n(this.f40817d.m19224a(i11, i12, i13, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i11, int i12, int i13, int i14) {
        return this.f40817d.addSubMenu(i11, i12, i13, i14);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i11, int i12, int i13, int i14) {
        return m11023n(this.f40817d.add(i11, i12, i13, i14));
    }
}
