package p228j;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import aq.C0726b0;
import com.samsung.android.app.smartcapture.R;
import java.util.List;
import java.util.WeakHashMap;
import p083d4.AbstractC3874f0;
import p083d4.AbstractC3898n0;
import p083d4.C3909s0;
import p115e8.C4206c;
import p143f9.C4679l;
import p449t.AbstractC9604b;
import p449t.AbstractC9614l;
import p449t.AbstractC9615m;
import p449t.AbstractC9616n;
import p449t.C9606d;
import p449t.C9607e;
import p464u.MenuC9947k;
import p522w9.AbstractC11094hb;

/* JADX INFO: renamed from: j.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class WindowCallbackC5929b0 implements Window.Callback {

    /* JADX INFO: renamed from: a */
    public final Window.Callback f26561a;

    /* JADX INFO: renamed from: b */
    public C4206c f26562b;

    /* JADX INFO: renamed from: c */
    public boolean f26563c;

    /* JADX INFO: renamed from: d */
    public boolean f26564d;

    /* JADX INFO: renamed from: e */
    public boolean f26565e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ LayoutInflaterFactory2C5937f0 f26566f;

    public WindowCallbackC5929b0(LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0, Window.Callback callback) {
        this.f26566f = layoutInflaterFactory2C5937f0;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f26561a = callback;
    }

    /* JADX INFO: renamed from: a */
    public final void m13573a(Window.Callback callback) {
        try {
            this.f26563c = true;
            callback.onContentChanged();
        } finally {
            this.f26563c = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m13574b(int i11, Menu menu) {
        return this.f26561a.onMenuOpened(i11, menu);
    }

    /* JADX INFO: renamed from: c */
    public final void m13575c(int i11, Menu menu) {
        this.f26561a.onPanelClosed(i11, menu);
    }

    /* JADX INFO: renamed from: d */
    public final void m13576d(List list, Menu menu, int i11) {
        AbstractC9615m.m18735a(this.f26561a, list, menu, i11);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f26561a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z9 = this.f26564d;
        Window.Callback callback = this.f26561a;
        if (z9) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.f26566f.m13604u(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (!this.f26561a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = this.f26566f;
            layoutInflaterFactory2C5937f0.m13578A();
            AbstractC11094hb abstractC11094hb = layoutInflaterFactory2C5937f0.f26651Y;
            if (abstractC11094hb == null || !abstractC11094hb.mo13630i(keyCode, keyEvent)) {
                C5935e0 c5935e0 = layoutInflaterFactory2C5937f0.f26623C2;
                if (c5935e0 == null || !layoutInflaterFactory2C5937f0.m13583F(c5935e0, keyEvent.getKeyCode(), keyEvent)) {
                    if (layoutInflaterFactory2C5937f0.f26623C2 == null) {
                        C5935e0 c5935e0M13609z = layoutInflaterFactory2C5937f0.m13609z(0);
                        layoutInflaterFactory2C5937f0.m13584G(c5935e0M13609z, keyEvent);
                        boolean zM13583F = layoutInflaterFactory2C5937f0.m13583F(c5935e0M13609z, keyEvent.getKeyCode(), keyEvent);
                        c5935e0M13609z.f26588k = false;
                        if (zM13583F) {
                        }
                    }
                    return false;
                }
                C5935e0 c5935e1 = layoutInflaterFactory2C5937f0.f26623C2;
                if (c5935e1 != null) {
                    c5935e1.f26589l = true;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f26561a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f26561a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f26561a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f26561a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f26561a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f26561a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f26563c) {
            this.f26561a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i11, Menu menu) {
        if (i11 != 0 || (menu instanceof MenuC9947k)) {
            return this.f26561a.onCreatePanelMenu(i11, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i11) {
        C4206c c4206c = this.f26562b;
        if (c4206c != null) {
            View view = i11 == 0 ? new View(((C5951m0) c4206c.f21320b).f26724a.f42434a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.f26561a.onCreatePanelView(i11);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f26561a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i11, MenuItem menuItem) {
        return this.f26561a.onMenuItemSelected(i11, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i11, Menu menu) {
        m13574b(i11, menu);
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = this.f26566f;
        if (i11 == 108) {
            layoutInflaterFactory2C5937f0.m13578A();
            AbstractC11094hb abstractC11094hb = layoutInflaterFactory2C5937f0.f26651Y;
            if (abstractC11094hb != null) {
                abstractC11094hb.mo13624c(true);
            }
        } else {
            layoutInflaterFactory2C5937f0.getClass();
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i11, Menu menu) {
        if (this.f26565e) {
            this.f26561a.onPanelClosed(i11, menu);
            return;
        }
        m13575c(i11, menu);
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = this.f26566f;
        if (i11 == 108) {
            layoutInflaterFactory2C5937f0.m13578A();
            AbstractC11094hb abstractC11094hb = layoutInflaterFactory2C5937f0.f26651Y;
            if (abstractC11094hb != null) {
                abstractC11094hb.mo13624c(false);
                return;
            }
            return;
        }
        if (i11 == 0) {
            C5935e0 c5935e0M13609z = layoutInflaterFactory2C5937f0.m13609z(i11);
            if (c5935e0M13609z.f26590m) {
                layoutInflaterFactory2C5937f0.m13603s(c5935e0M13609z, false);
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z9) {
        AbstractC9616n.m18736a(this.f26561a, z9);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i11, View view, Menu menu) {
        MenuC9947k menuC9947k = menu instanceof MenuC9947k ? (MenuC9947k) menu : null;
        if (i11 == 0 && menuC9947k == null) {
            return false;
        }
        if (menuC9947k != null) {
            menuC9947k.f40755x = true;
        }
        C4206c c4206c = this.f26562b;
        if (c4206c != null && i11 == 0) {
            C5951m0 c5951m0 = (C5951m0) c4206c.f21320b;
            if (!c5951m0.f26727d) {
                c5951m0.f26724a.f42445l = true;
                c5951m0.f26727d = true;
            }
        }
        boolean zOnPreparePanel = this.f26561a.onPreparePanel(i11, view, menu);
        if (menuC9947k != null) {
            menuC9947k.f40755x = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i11) {
        MenuC9947k menuC9947k = this.f26566f.m13609z(0).f26585h;
        if (menuC9947k != null) {
            m13576d(list, menuC9947k, i11);
        } else {
            m13576d(list, menu, i11);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return AbstractC9614l.m18733a(this.f26561a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f26561a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z9) {
        this.f26561a.onWindowFocusChanged(z9);
    }

    /* JADX WARN: Code duplicated, block: B:77:0x021d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0231  */
    /* JADX WARN: Type inference failed for: r11v1, types: [j.q, java.lang.Object] */
    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i11) {
        AbstractC9604b abstractC9604bOnWindowStartingSupportActionMode;
        ViewGroup viewGroup;
        if (i11 != 0) {
            return AbstractC9614l.m18734b(this.f26561a, callback, i11);
        }
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = this.f26566f;
        Context context = layoutInflaterFactory2C5937f0.f26633L;
        C0726b0 c0726b0 = new C0726b0(context, callback);
        ?? r11 = layoutInflaterFactory2C5937f0.f26649X;
        AbstractC9604b abstractC9604b = layoutInflaterFactory2C5937f0.f26656k2;
        if (abstractC9604b != null) {
            abstractC9604b.mo13648c();
        }
        C4679l c4679l = new C4679l(21, layoutInflaterFactory2C5937f0, c0726b0);
        layoutInflaterFactory2C5937f0.m13578A();
        AbstractC11094hb abstractC11094hb = layoutInflaterFactory2C5937f0.f26651Y;
        if (abstractC11094hb != null) {
            AbstractC9604b abstractC9604bMo13663r = abstractC11094hb.mo13663r(c4679l);
            layoutInflaterFactory2C5937f0.f26656k2 = abstractC9604bMo13663r;
            if (abstractC9604bMo13663r != null) {
                r11.onSupportActionModeStarted(abstractC9604bMo13663r);
            }
        }
        if (layoutInflaterFactory2C5937f0.f26656k2 == null) {
            C3909s0 c3909s0 = layoutInflaterFactory2C5937f0.f26660o2;
            if (c3909s0 != null) {
                c3909s0.m11331b();
            }
            AbstractC9604b abstractC9604b2 = layoutInflaterFactory2C5937f0.f26656k2;
            if (abstractC9604b2 != null) {
                abstractC9604b2.mo13648c();
            }
            if (layoutInflaterFactory2C5937f0.f26627G2) {
                abstractC9604bOnWindowStartingSupportActionMode = null;
            } else {
                try {
                    abstractC9604bOnWindowStartingSupportActionMode = r11.onWindowStartingSupportActionMode(c4679l);
                } catch (AbstractMethodError unused) {
                    abstractC9604bOnWindowStartingSupportActionMode = null;
                }
            }
            if (abstractC9604bOnWindowStartingSupportActionMode != null) {
                layoutInflaterFactory2C5937f0.f26656k2 = abstractC9604bOnWindowStartingSupportActionMode;
            } else {
                int i12 = 1;
                if (layoutInflaterFactory2C5937f0.f26657l2 == null) {
                    if (layoutInflaterFactory2C5937f0.f26670y2) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            C9606d c9606d = new C9606d(context, 0);
                            c9606d.getTheme().setTo(themeNewTheme);
                            context = c9606d;
                        }
                        layoutInflaterFactory2C5937f0.f26657l2 = new ActionBarContextView(context);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                        layoutInflaterFactory2C5937f0.f26658m2 = popupWindow;
                        popupWindow.setWindowLayoutType(2);
                        layoutInflaterFactory2C5937f0.f26658m2.setContentView(layoutInflaterFactory2C5937f0.f26657l2);
                        layoutInflaterFactory2C5937f0.f26658m2.setWidth(-1);
                        context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                        layoutInflaterFactory2C5937f0.f26657l2.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        layoutInflaterFactory2C5937f0.f26658m2.setHeight(-2);
                        layoutInflaterFactory2C5937f0.f26659n2 = new RunnableC5965v(layoutInflaterFactory2C5937f0, i12);
                    } else {
                        Context context2 = layoutInflaterFactory2C5937f0.f26662q2.getContext();
                        View viewFindViewById = layoutInflaterFactory2C5937f0.f26662q2.findViewById(context2.getResources().getIdentifier("sesl_floating_toolbar_layout", "id", context2.getPackageName()));
                        if (viewFindViewById == null) {
                            viewFindViewById = layoutInflaterFactory2C5937f0.f26662q2.findViewById(context2.getResources().getIdentifier("collapsing_toolbar", "id", context2.getPackageName()));
                        }
                        if (viewFindViewById == null) {
                            viewFindViewById = layoutInflaterFactory2C5937f0.f26662q2.findViewById(context2.getResources().getIdentifier("sesl_toolbar_container", "id", context2.getPackageName()));
                        }
                        ViewStubCompat viewStubCompat = (viewFindViewById == null || layoutInflaterFactory2C5937f0.f26669x2) ? (ViewStubCompat) layoutInflaterFactory2C5937f0.f26662q2.findViewById(R.id.action_mode_bar_stub) : (ViewStubCompat) viewFindViewById.findViewById(R.id.action_mode_bar_stub);
                        if (viewStubCompat != null) {
                            layoutInflaterFactory2C5937f0.m13578A();
                            AbstractC11094hb abstractC11094hb2 = layoutInflaterFactory2C5937f0.f26651Y;
                            Context contextMo13626e = abstractC11094hb2 != null ? abstractC11094hb2.mo13626e() : null;
                            if (contextMo13626e != null) {
                                context = contextMo13626e;
                            }
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                            layoutInflaterFactory2C5937f0.f26657l2 = (ActionBarContextView) viewStubCompat.m732a();
                        } else {
                            layoutInflaterFactory2C5937f0.f26657l2 = (ActionBarContextView) viewFindViewById.findViewById(R.id.action_mode_bar);
                        }
                    }
                }
                if (layoutInflaterFactory2C5937f0.f26657l2 != null) {
                    C3909s0 c3909s1 = layoutInflaterFactory2C5937f0.f26660o2;
                    if (c3909s1 != null) {
                        c3909s1.m11331b();
                    }
                    layoutInflaterFactory2C5937f0.f26657l2.m637e();
                    Context context3 = layoutInflaterFactory2C5937f0.f26657l2.getContext();
                    ActionBarContextView actionBarContextView = layoutInflaterFactory2C5937f0.f26657l2;
                    C9607e c9607e = new C9607e();
                    c9607e.f39681c = context3;
                    c9607e.f39682d = actionBarContextView;
                    c9607e.f39683e = c4679l;
                    MenuC9947k menuC9947k = new MenuC9947k(actionBarContextView.getContext());
                    menuC9947k.f40743l = 1;
                    c9607e.f39680H = menuC9947k;
                    menuC9947k.f40736e = c9607e;
                    if (((C0726b0) c4679l.f22897b).m2246c0(c9607e, menuC9947k)) {
                        c9607e.mo13654i();
                        layoutInflaterFactory2C5937f0.f26657l2.m635c(c9607e);
                        layoutInflaterFactory2C5937f0.f26656k2 = c9607e;
                        layoutInflaterFactory2C5937f0.f26657l2.m640j(true);
                        if (layoutInflaterFactory2C5937f0.f26661p2 && (viewGroup = layoutInflaterFactory2C5937f0.f26662q2) != null && viewGroup.isLaidOut()) {
                            ActionBarContextView actionBarContextView2 = layoutInflaterFactory2C5937f0.f26657l2;
                            if (actionBarContextView2.f942s2) {
                                layoutInflaterFactory2C5937f0.f26657l2.setAlpha(1.0f);
                                layoutInflaterFactory2C5937f0.f26657l2.setVisibility(0);
                                if (layoutInflaterFactory2C5937f0.f26657l2.getParent() instanceof View) {
                                    View view = (View) layoutInflaterFactory2C5937f0.f26657l2.getParent();
                                    WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                                    AbstractC3874f0.m11267b(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                layoutInflaterFactory2C5937f0.f26657l2.setVisibility(0);
                                if (layoutInflaterFactory2C5937f0.f26657l2.getParent() instanceof View) {
                                    View view2 = (View) layoutInflaterFactory2C5937f0.f26657l2.getParent();
                                    WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
                                    AbstractC3874f0.m11267b(view2);
                                }
                                C3909s0 c3909s0M11315a = AbstractC3898n0.m11315a(layoutInflaterFactory2C5937f0.f26657l2);
                                c3909s0M11315a.m11330a(1.0f);
                                c3909s0M11315a.m11334e(LayoutInflaterFactory2C5937f0.f26618b3.longValue());
                                c3909s0M11315a.m11332c(LayoutInflaterFactory2C5937f0.f26619c3.longValue());
                                layoutInflaterFactory2C5937f0.f26660o2 = c3909s0M11315a;
                                c3909s0M11315a.m11333d(new C5966w(i12, layoutInflaterFactory2C5937f0));
                            }
                        } else {
                            layoutInflaterFactory2C5937f0.f26657l2.setAlpha(1.0f);
                            layoutInflaterFactory2C5937f0.f26657l2.setVisibility(0);
                            if (layoutInflaterFactory2C5937f0.f26657l2.getParent() instanceof View) {
                                View view3 = (View) layoutInflaterFactory2C5937f0.f26657l2.getParent();
                                WeakHashMap weakHashMap3 = AbstractC3898n0.f20462a;
                                AbstractC3874f0.m11267b(view3);
                            }
                        }
                        if (layoutInflaterFactory2C5937f0.f26658m2 != null) {
                            layoutInflaterFactory2C5937f0.f26635M.getDecorView().post(layoutInflaterFactory2C5937f0.f26659n2);
                        }
                    } else {
                        layoutInflaterFactory2C5937f0.f26656k2 = null;
                    }
                }
            }
            AbstractC9604b abstractC9604b3 = layoutInflaterFactory2C5937f0.f26656k2;
            if (abstractC9604b3 != null) {
                r11.onSupportActionModeStarted(abstractC9604b3);
            }
            layoutInflaterFactory2C5937f0.m13586I();
            layoutInflaterFactory2C5937f0.f26656k2 = layoutInflaterFactory2C5937f0.f26656k2;
        }
        layoutInflaterFactory2C5937f0.m13586I();
        AbstractC9604b abstractC9604b4 = layoutInflaterFactory2C5937f0.f26656k2;
        if (abstractC9604b4 != null) {
            return c0726b0.m2234T(abstractC9604b4);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f26561a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
