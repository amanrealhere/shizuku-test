package p464u;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: u.k */
/* JADX INFO: loaded from: classes.dex */
public class MenuC9947k implements Menu {

    /* JADX INFO: renamed from: y */
    public static final int[] f40731y = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a */
    public final Context f40732a;

    /* JADX INFO: renamed from: b */
    public final Resources f40733b;

    /* JADX INFO: renamed from: c */
    public boolean f40734c;

    /* JADX INFO: renamed from: d */
    public final boolean f40735d;

    /* JADX INFO: renamed from: e */
    public InterfaceC9945i f40736e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f40737f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f40738g;

    /* JADX INFO: renamed from: h */
    public boolean f40739h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f40740i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f40741j;

    /* JADX INFO: renamed from: k */
    public boolean f40742k;

    /* JADX INFO: renamed from: m */
    public CharSequence f40744m;

    /* JADX INFO: renamed from: n */
    public Drawable f40745n;

    /* JADX INFO: renamed from: o */
    public View f40746o;

    /* JADX INFO: renamed from: v */
    public C9949m f40753v;

    /* JADX INFO: renamed from: x */
    public boolean f40755x;

    /* JADX INFO: renamed from: l */
    public int f40743l = 0;

    /* JADX INFO: renamed from: p */
    public boolean f40747p = false;

    /* JADX INFO: renamed from: q */
    public boolean f40748q = false;

    /* JADX INFO: renamed from: r */
    public boolean f40749r = false;

    /* JADX INFO: renamed from: s */
    public boolean f40750s = false;

    /* JADX INFO: renamed from: t */
    public final ArrayList f40751t = new ArrayList();

    /* JADX INFO: renamed from: u */
    public final CopyOnWriteArrayList f40752u = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: w */
    public boolean f40754w = false;

    public MenuC9947k(Context context) {
        boolean z9 = false;
        this.f40732a = context;
        Resources resources = context.getResources();
        this.f40733b = resources;
        this.f40737f = new ArrayList();
        this.f40738g = new ArrayList();
        this.f40739h = true;
        this.f40740i = new ArrayList();
        this.f40741j = new ArrayList();
        this.f40742k = true;
        if (resources.getConfiguration().keyboard != 1 && ViewConfiguration.get(context).shouldShowMenuShortcutsWhenKeyboardPresent()) {
            z9 = true;
        }
        this.f40735d = z9;
    }

    /* JADX INFO: renamed from: a */
    public final C9949m m19224a(int i11, int i12, int i13, CharSequence charSequence) {
        int i14;
        int i15 = ((-65536) & i13) >> 16;
        if (i15 < 0 || i15 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i16 = (f40731y[i15] << 16) | (65535 & i13);
        C9949m c9949m = new C9949m(this, i11, i12, i13, i16, charSequence, this.f40743l);
        ArrayList arrayList = this.f40737f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((C9949m) arrayList.get(size)).f40766d <= i16) {
                i14 = size + 1;
                arrayList.add(i14, c9949m);
                m19231p(true);
                return c9949m;
            }
        }
        i14 = 0;
        arrayList.add(i14, c9949m);
        m19231p(true);
        return c9949m;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m19224a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i11, int i12, int i13, ComponentName componentName, Intent[] intentArr, Intent intent, int i14, MenuItem[] menuItemArr) {
        int i15;
        PackageManager packageManager = this.f40732a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i14 & 1) == 0) {
            removeGroup(i11);
        }
        for (int i16 = 0; i16 < size; i16++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i16);
            int i17 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i17 < 0 ? intent : intentArr[i17]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            C9949m c9949mM19224a = m19224a(i11, i12, i13, resolveInfo.loadLabel(packageManager));
            c9949mM19224a.setIcon(resolveInfo.loadIcon(packageManager));
            c9949mM19224a.f40769g = intent2;
            if (menuItemArr != null && (i15 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i15] = c9949mM19224a;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* JADX INFO: renamed from: b */
    public final void m19225b(InterfaceC9959w interfaceC9959w, Context context) {
        this.f40752u.add(new WeakReference(interfaceC9959w));
        interfaceC9959w.mo19221h(context, this);
        this.f40742k = true;
    }

    /* JADX INFO: renamed from: c */
    public final void m19226c(boolean z9) {
        if (this.f40750s) {
            return;
        }
        this.f40750s = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f40752u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC9959w interfaceC9959w = (InterfaceC9959w) weakReference.get();
            if (interfaceC9959w == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC9959w.mo19196d(this, z9);
            }
        }
        this.f40750s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        C9949m c9949m = this.f40753v;
        if (c9949m != null) {
            mo19209d(c9949m);
        }
        this.f40737f.clear();
        m19231p(true);
    }

    public final void clearHeader() {
        this.f40745n = null;
        this.f40744m = null;
        this.f40746o = null;
        m19231p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        m19226c(true);
    }

    /* JADX INFO: renamed from: d */
    public boolean mo19209d(C9949m c9949m) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f40752u;
        boolean zMo19219a = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f40753v == c9949m) {
            m19238w();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                InterfaceC9959w interfaceC9959w = (InterfaceC9959w) weakReference.get();
                if (interfaceC9959w != null) {
                    zMo19219a = interfaceC9959w.mo19219a(c9949m);
                    if (zMo19219a) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            m19237v();
            if (zMo19219a) {
                this.f40753v = null;
            }
        }
        return zMo19219a;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo19210e(MenuC9947k menuC9947k, MenuItem menuItem) {
        InterfaceC9945i interfaceC9945i = this.f40736e;
        return interfaceC9945i != null && interfaceC9945i.mo13588b(menuC9947k, menuItem);
    }

    /* JADX INFO: renamed from: f */
    public boolean mo19211f(C9949m c9949m) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f40752u;
        boolean zMo19220e = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        m19238w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC9959w interfaceC9959w = (InterfaceC9959w) weakReference.get();
            if (interfaceC9959w != null) {
                zMo19220e = interfaceC9959w.mo19220e(c9949m);
                if (zMo19220e) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        m19237v();
        if (zMo19220e) {
            this.f40753v = c9949m;
        }
        return zMo19220e;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i11) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f40737f;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            C9949m c9949m = (C9949m) arrayList.get(i12);
            if (c9949m.f40763a == i11) {
                return c9949m;
            }
            if (c9949m.hasSubMenu() && (menuItemFindItem = c9949m.f40777o.findItem(i11)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final C9949m m19227g(int i11, KeyEvent keyEvent) {
        ArrayList arrayList = this.f40751t;
        arrayList.clear();
        m19228h(arrayList, i11, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (C9949m) arrayList.get(0);
        }
        boolean zMo19215n = mo19215n();
        for (int i12 = 0; i12 < size; i12++) {
            C9949m c9949m = (C9949m) arrayList.get(i12);
            char c11 = zMo19215n ? c9949m.f40772j : c9949m.f40770h;
            char[] cArr = keyData.meta;
            if ((c11 == cArr[0] && (metaState & 2) == 0) || ((c11 == cArr[2] && (metaState & 2) != 0) || (zMo19215n && c11 == '\b' && i11 == 67))) {
                return c9949m;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i11) {
        return (MenuItem) this.f40737f.get(i11);
    }

    /* JADX INFO: renamed from: h */
    public final void m19228h(List list, int i11, KeyEvent keyEvent) {
        boolean zMo19215n = mo19215n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i11 == 67) {
            ArrayList arrayList = this.f40737f;
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                C9949m c9949m = (C9949m) arrayList.get(i12);
                if (c9949m.hasSubMenu()) {
                    c9949m.f40777o.m19228h(list, i11, keyEvent);
                }
                char c11 = zMo19215n ? c9949m.f40772j : c9949m.f40770h;
                if ((modifiers & 69647) == ((zMo19215n ? c9949m.f40773k : c9949m.f40771i) & 69647) && c11 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c11 == cArr[0] || c11 == cArr[2] || (zMo19215n && c11 == '\b' && i11 == 67)) && c9949m.isEnabled()) {
                        list.add(c9949m);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f40755x) {
            return true;
        }
        ArrayList arrayList = this.f40737f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((C9949m) arrayList.get(i11)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m19229i() {
        ArrayList arrayListM19230l = m19230l();
        if (this.f40742k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f40752u;
            boolean zMo19195c = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                InterfaceC9959w interfaceC9959w = (InterfaceC9959w) weakReference.get();
                if (interfaceC9959w == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zMo19195c |= interfaceC9959w.mo19195c();
                }
            }
            ArrayList arrayList = this.f40740i;
            ArrayList arrayList2 = this.f40741j;
            if (zMo19195c) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListM19230l.size();
                for (int i11 = 0; i11 < size; i11++) {
                    C9949m c9949m = (C9949m) arrayListM19230l.get(i11);
                    if ((c9949m.f40786x & 32) == 32) {
                        arrayList.add(c9949m);
                    } else {
                        arrayList2.add(c9949m);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(m19230l());
            }
            this.f40742k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i11, KeyEvent keyEvent) {
        return m19227g(i11, keyEvent) != null;
    }

    /* JADX INFO: renamed from: j */
    public String mo19212j() {
        return "android:menu:actionviewstates";
    }

    /* JADX INFO: renamed from: k */
    public MenuC9947k mo19213k() {
        return this;
    }

    /* JADX INFO: renamed from: l */
    public final ArrayList m19230l() {
        boolean z9 = this.f40739h;
        ArrayList arrayList = this.f40738g;
        if (!z9) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f40737f;
        int size = arrayList2.size();
        for (int i11 = 0; i11 < size; i11++) {
            C9949m c9949m = (C9949m) arrayList2.get(i11);
            if (c9949m.isVisible()) {
                arrayList.add(c9949m);
            }
        }
        this.f40739h = false;
        this.f40742k = true;
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo19214m() {
        return this.f40754w;
    }

    /* JADX INFO: renamed from: n */
    public boolean mo19215n() {
        return this.f40734c;
    }

    /* JADX INFO: renamed from: o */
    public boolean mo19216o() {
        return this.f40735d;
    }

    /* JADX INFO: renamed from: p */
    public final void m19231p(boolean z9) {
        if (this.f40747p) {
            this.f40748q = true;
            if (z9) {
                this.f40749r = true;
                return;
            }
            return;
        }
        if (z9) {
            this.f40739h = true;
            this.f40742k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f40752u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        m19238w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC9959w interfaceC9959w = (InterfaceC9959w) weakReference.get();
            if (interfaceC9959w == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC9959w.mo19198g();
            }
        }
        m19237v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i11, int i12) {
        return m19232q(findItem(i11), null, i12);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i11, KeyEvent keyEvent, int i12) {
        C9949m c9949mM19227g = m19227g(i11, keyEvent);
        boolean zM19232q = c9949mM19227g != null ? m19232q(c9949mM19227g, null, i12) : false;
        if ((i12 & 2) != 0) {
            m19226c(true);
        }
        return zM19232q;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ac A[SYNTHETIC] */
    /* JADX INFO: renamed from: q */
    public final boolean m19232q(MenuItem menuItem, InterfaceC9959w interfaceC9959w, int i11) {
        ActionProviderVisibilityListenerC9950n actionProviderVisibilityListenerC9950n;
        boolean zExpandActionView;
        ActionProviderVisibilityListenerC9950n actionProviderVisibilityListenerC9950n2;
        boolean z9;
        SubMenuC9939c0 subMenuC9939c0;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList;
        InterfaceC9959w interfaceC9959w2;
        C9949m c9949m = (C9949m) menuItem;
        boolean zMo19194b = false;
        if (c9949m == null || !c9949m.isEnabled()) {
            return false;
        }
        MenuC9947k menuC9947k = c9949m.f40776n;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = c9949m.f40778p;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(c9949m)) && !menuC9947k.mo19210e(menuC9947k, c9949m)) {
            Intent intent = c9949m.f40769g;
            if (intent != null) {
                try {
                    menuC9947k.f40732a.startActivity(intent);
                } catch (ActivityNotFoundException e2) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e2);
                    actionProviderVisibilityListenerC9950n = c9949m.f40759A;
                    if (actionProviderVisibilityListenerC9950n == null) {
                    }
                    zExpandActionView = false;
                    actionProviderVisibilityListenerC9950n2 = c9949m.f40759A;
                    if (actionProviderVisibilityListenerC9950n2 == null) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    if (c9949m.m19241f()) {
                        zExpandActionView |= c9949m.expandActionView();
                        if (zExpandActionView) {
                            m19226c(true);
                        }
                    } else if (c9949m.hasSubMenu()) {
                        if ((i11 & 4) == 0) {
                            m19226c(false);
                        }
                        if (!c9949m.hasSubMenu()) {
                            SubMenuC9939c0 subMenuC9939c1 = new SubMenuC9939c0(this.f40732a, this, c9949m);
                            c9949m.f40777o = subMenuC9939c1;
                            subMenuC9939c1.setHeaderTitle(c9949m.f40767e);
                        }
                        subMenuC9939c0 = c9949m.f40777o;
                        if (z9) {
                            actionProviderVisibilityListenerC9950n2.f40790b.onPrepareSubMenu(subMenuC9939c0);
                        }
                        copyOnWriteArrayList = this.f40752u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            if (interfaceC9959w != null) {
                            }
                            for (WeakReference weakReference : copyOnWriteArrayList) {
                                interfaceC9959w2 = (InterfaceC9959w) weakReference.get();
                                if (interfaceC9959w2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zMo19194b) {
                                    zMo19194b = interfaceC9959w2.mo19194b(subMenuC9939c0);
                                }
                            }
                        }
                        zExpandActionView |= zMo19194b;
                        if (!zExpandActionView) {
                            m19226c(true);
                        }
                    } else {
                        if ((i11 & 4) == 0) {
                            m19226c(false);
                        }
                        if (!c9949m.hasSubMenu()) {
                            SubMenuC9939c0 subMenuC9939c2 = new SubMenuC9939c0(this.f40732a, this, c9949m);
                            c9949m.f40777o = subMenuC9939c2;
                            subMenuC9939c2.setHeaderTitle(c9949m.f40767e);
                        }
                        subMenuC9939c0 = c9949m.f40777o;
                        if (z9) {
                            actionProviderVisibilityListenerC9950n2.f40790b.onPrepareSubMenu(subMenuC9939c0);
                        }
                        copyOnWriteArrayList = this.f40752u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            zMo19194b = interfaceC9959w != null ? interfaceC9959w.mo19194b(subMenuC9939c0) : false;
                            while (r8.hasNext()) {
                                interfaceC9959w2 = (InterfaceC9959w) weakReference.get();
                                if (interfaceC9959w2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zMo19194b) {
                                    zMo19194b = interfaceC9959w2.mo19194b(subMenuC9939c0);
                                }
                            }
                        }
                        zExpandActionView |= zMo19194b;
                        if (!zExpandActionView) {
                            m19226c(true);
                        }
                    }
                    return zExpandActionView;
                }
                zExpandActionView = true;
            } else {
                actionProviderVisibilityListenerC9950n = c9949m.f40759A;
                if (actionProviderVisibilityListenerC9950n == null && actionProviderVisibilityListenerC9950n.f40790b.onPerformDefaultAction()) {
                    zExpandActionView = true;
                } else {
                    zExpandActionView = false;
                }
            }
        } else {
            zExpandActionView = true;
        }
        actionProviderVisibilityListenerC9950n2 = c9949m.f40759A;
        if (actionProviderVisibilityListenerC9950n2 == null && actionProviderVisibilityListenerC9950n2.f40790b.hasSubMenu()) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (c9949m.m19241f()) {
            zExpandActionView |= c9949m.expandActionView();
            if (zExpandActionView) {
                m19226c(true);
            }
        } else if (c9949m.hasSubMenu() || z9) {
            if ((i11 & 4) == 0) {
                m19226c(false);
            }
            if (!c9949m.hasSubMenu()) {
                SubMenuC9939c0 subMenuC9939c3 = new SubMenuC9939c0(this.f40732a, this, c9949m);
                c9949m.f40777o = subMenuC9939c3;
                subMenuC9939c3.setHeaderTitle(c9949m.f40767e);
            }
            subMenuC9939c0 = c9949m.f40777o;
            if (z9) {
                actionProviderVisibilityListenerC9950n2.f40790b.onPrepareSubMenu(subMenuC9939c0);
            }
            copyOnWriteArrayList = this.f40752u;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (interfaceC9959w != null) {
                }
                while (r8.hasNext()) {
                    interfaceC9959w2 = (InterfaceC9959w) weakReference.get();
                    if (interfaceC9959w2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zMo19194b) {
                        zMo19194b = interfaceC9959w2.mo19194b(subMenuC9939c0);
                    }
                }
            }
            zExpandActionView |= zMo19194b;
            if (!zExpandActionView) {
                m19226c(true);
            }
        } else if ((i11 & 1) == 0) {
            m19226c(true);
        }
        return zExpandActionView;
    }

    /* JADX INFO: renamed from: r */
    public final void m19233r(InterfaceC9959w interfaceC9959w) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f40752u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC9959w interfaceC9959w2 = (InterfaceC9959w) weakReference.get();
            if (interfaceC9959w2 == null || interfaceC9959w2 == interfaceC9959w) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i11) {
        ArrayList arrayList = this.f40737f;
        int size = arrayList.size();
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i13 >= size) {
                i13 = -1;
                break;
            } else if (((C9949m) arrayList.get(i13)).f40764b == i11) {
                break;
            } else {
                i13++;
            }
        }
        if (i13 >= 0) {
            int size2 = arrayList.size() - i13;
            while (true) {
                int i14 = i12 + 1;
                if (i12 >= size2 || ((C9949m) arrayList.get(i13)).f40764b != i11) {
                    break;
                }
                if (i13 >= 0 && i13 < arrayList.size()) {
                    arrayList.remove(i13);
                }
                i12 = i14;
            }
            m19231p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i11) {
        ArrayList arrayList = this.f40737f;
        int size = arrayList.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                i12 = -1;
                break;
            } else if (((C9949m) arrayList.get(i12)).f40763a == i11) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 < 0 || i12 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i12);
        m19231p(true);
    }

    /* JADX INFO: renamed from: s */
    public final void m19234s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo19212j());
        int size = this.f40737f.size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = getItem(i11);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC9939c0) item.getSubMenu()).m19234s(bundle);
            }
        }
        int i12 = bundle.getInt("android:menu:expandedactionview");
        if (i12 <= 0 || (menuItemFindItem = findItem(i12)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i11, boolean z9, boolean z11) {
        ArrayList arrayList = this.f40737f;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            C9949m c9949m = (C9949m) arrayList.get(i12);
            if (c9949m.f40764b == i11) {
                c9949m.f40786x = (c9949m.f40786x & (-5)) | (z11 ? 4 : 0);
                c9949m.setCheckable(z9);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z9) {
        this.f40754w = z9;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i11, boolean z9) {
        ArrayList arrayList = this.f40737f;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            C9949m c9949m = (C9949m) arrayList.get(i12);
            if (c9949m.f40764b == i11) {
                c9949m.setEnabled(z9);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i11, boolean z9) {
        ArrayList arrayList = this.f40737f;
        int size = arrayList.size();
        boolean z11 = false;
        for (int i12 = 0; i12 < size; i12++) {
            C9949m c9949m = (C9949m) arrayList.get(i12);
            if (c9949m.f40764b == i11) {
                int i13 = c9949m.f40786x;
                int i14 = (i13 & (-9)) | (z9 ? 0 : 8);
                c9949m.f40786x = i14;
                if (i13 != i14) {
                    z11 = true;
                }
            }
        }
        if (z11) {
            m19231p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z9) {
        this.f40734c = z9;
        m19231p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f40737f.size();
    }

    /* JADX INFO: renamed from: t */
    public final void m19235t(Bundle bundle) {
        int size = this.f40737f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = getItem(i11);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC9939c0) item.getSubMenu()).m19235t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo19212j(), sparseArray);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m19236u(int i11, CharSequence charSequence, int i12, Drawable drawable, View view) {
        if (view != null) {
            this.f40746o = view;
            this.f40744m = null;
            this.f40745n = null;
        } else {
            if (i11 > 0) {
                this.f40744m = this.f40733b.getText(i11);
            } else if (charSequence != null) {
                this.f40744m = charSequence;
            }
            if (i12 > 0) {
                this.f40745n = this.f40732a.getDrawable(i12);
            } else if (drawable != null) {
                this.f40745n = drawable;
            }
            this.f40746o = null;
        }
        m19231p(false);
    }

    /* JADX INFO: renamed from: v */
    public final void m19237v() {
        this.f40747p = false;
        if (this.f40748q) {
            this.f40748q = false;
            m19231p(this.f40749r);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m19238w() {
        if (this.f40747p) {
            return;
        }
        this.f40747p = true;
        this.f40748q = false;
        this.f40749r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i11) {
        return m19224a(0, 0, 0, this.f40733b.getString(i11));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i11) {
        return addSubMenu(0, 0, 0, this.f40733b.getString(i11));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i11, int i12, int i13, CharSequence charSequence) {
        return m19224a(i11, i12, i13, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i11, int i12, int i13, CharSequence charSequence) {
        C9949m c9949mM19224a = m19224a(i11, i12, i13, charSequence);
        SubMenuC9939c0 subMenuC9939c0 = new SubMenuC9939c0(this.f40732a, this, c9949mM19224a);
        c9949mM19224a.f40777o = subMenuC9939c0;
        subMenuC9939c0.setHeaderTitle(c9949mM19224a.f40767e);
        return subMenuC9939c0;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i11, int i12, int i13, int i14) {
        return m19224a(i11, i12, i13, this.f40733b.getString(i14));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i11, int i12, int i13, int i14) {
        return addSubMenu(i11, i12, i13, this.f40733b.getString(i14));
    }
}
