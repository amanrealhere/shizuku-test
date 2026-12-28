package p228j;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import aq.C0726b0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p012ab.C0201m;
import p083d4.AbstractC3874f0;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p083d4.C3909s0;
import p115e8.C4208e;
import p143f9.C4679l;
import p179h.AbstractC5200a;
import p449t.AbstractC9604b;
import p449t.C9612j;
import p449t.C9613k;
import p464u.C9949m;
import p464u.MenuC9947k;
import p491v.C10600u3;
import p491v.C10625z3;
import p491v.InterfaceC10506c1;
import p491v.InterfaceC10510d;
import p522w9.AbstractC11094hb;

/* JADX INFO: renamed from: j.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5961r0 extends AbstractC11094hb implements InterfaceC10510d {

    /* JADX INFO: renamed from: y */
    public static final AccelerateInterpolator f26753y = new AccelerateInterpolator();

    /* JADX INFO: renamed from: z */
    public static final DecelerateInterpolator f26754z = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a */
    public Context f26755a;

    /* JADX INFO: renamed from: b */
    public Context f26756b;

    /* JADX INFO: renamed from: c */
    public ActionBarOverlayLayout f26757c;

    /* JADX INFO: renamed from: d */
    public ActionBarContainer f26758d;

    /* JADX INFO: renamed from: e */
    public InterfaceC10506c1 f26759e;

    /* JADX INFO: renamed from: f */
    public ActionBarContextView f26760f;

    /* JADX INFO: renamed from: g */
    public final View f26761g;

    /* JADX INFO: renamed from: h */
    public boolean f26762h;

    /* JADX INFO: renamed from: i */
    public C5959q0 f26763i;

    /* JADX INFO: renamed from: j */
    public C5959q0 f26764j;

    /* JADX INFO: renamed from: k */
    public C4679l f26765k;

    /* JADX INFO: renamed from: l */
    public boolean f26766l;

    /* JADX INFO: renamed from: m */
    public final ArrayList f26767m;

    /* JADX INFO: renamed from: n */
    public int f26768n;

    /* JADX INFO: renamed from: o */
    public boolean f26769o;

    /* JADX INFO: renamed from: p */
    public boolean f26770p;

    /* JADX INFO: renamed from: q */
    public boolean f26771q;

    /* JADX INFO: renamed from: r */
    public boolean f26772r;

    /* JADX INFO: renamed from: s */
    public C9613k f26773s;

    /* JADX INFO: renamed from: t */
    public boolean f26774t;

    /* JADX INFO: renamed from: u */
    public boolean f26775u;

    /* JADX INFO: renamed from: v */
    public final C5957p0 f26776v;

    /* JADX INFO: renamed from: w */
    public final C5957p0 f26777w;

    /* JADX INFO: renamed from: x */
    public final C4208e f26778x;

    public C5961r0(Activity activity, boolean z9) {
        new ArrayList();
        this.f26767m = new ArrayList();
        this.f26768n = 0;
        this.f26769o = true;
        this.f26772r = true;
        this.f26776v = new C5957p0(this, 0);
        this.f26777w = new C5957p0(this, 1);
        this.f26778x = new C4208e(20, this);
        View decorView = activity.getWindow().getDecorView();
        m13665t(decorView);
        if (z9) {
            return;
        }
        this.f26761g = decorView.findViewById(R.id.content);
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: b */
    public final boolean mo13623b() {
        C10600u3 c10600u3;
        InterfaceC10506c1 interfaceC10506c1 = this.f26759e;
        if (interfaceC10506c1 == null || (c10600u3 = ((C10625z3) interfaceC10506c1).f42434a.f1177H2) == null || c10600u3.f42347b == null) {
            return false;
        }
        C10600u3 c10600u4 = ((C10625z3) interfaceC10506c1).f42434a.f1177H2;
        C9949m c9949m = c10600u4 == null ? null : c10600u4.f42347b;
        if (c9949m == null) {
            return true;
        }
        c9949m.collapseActionView();
        return true;
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: c */
    public final void mo13624c(boolean z9) {
        if (z9 == this.f26766l) {
            return;
        }
        this.f26766l = z9;
        ArrayList arrayList = this.f26767m;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: d */
    public final int mo13625d() {
        return ((C10625z3) this.f26759e).f42435b;
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: e */
    public final Context mo13626e() {
        if (this.f26756b == null) {
            TypedValue typedValue = new TypedValue();
            this.f26755a.getTheme().resolveAttribute(com.samsung.android.app.smartcapture.R.attr.actionBarWidgetTheme, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                this.f26756b = new ContextThemeWrapper(this.f26755a, i11);
            } else {
                this.f26756b = this.f26755a;
            }
        }
        return this.f26756b;
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: g */
    public final void mo13628g() {
        m13666u();
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: i */
    public final boolean mo13630i(int i11, KeyEvent keyEvent) {
        MenuC9947k menuC9947k;
        C5959q0 c5959q0 = this.f26763i;
        if (c5959q0 == null || (menuC9947k = c5959q0.f26749d) == null) {
            return false;
        }
        menuC9947k.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return menuC9947k.performShortcut(i11, keyEvent, 0);
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: l */
    public final void mo13633l(boolean z9) {
        if (this.f26762h) {
            return;
        }
        mo13634m(z9);
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: m */
    public final void mo13634m(boolean z9) {
        int i11 = z9 ? 4 : 0;
        C10625z3 c10625z3 = (C10625z3) this.f26759e;
        int i12 = c10625z3.f42435b;
        this.f26762h = true;
        c10625z3.m19926a((i11 & 4) | (i12 & (-5)));
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: n */
    public final void mo13635n(boolean z9) {
        C9613k c9613k;
        this.f26774t = z9;
        if (z9 || (c9613k = this.f26773s) == null) {
            return;
        }
        c9613k.m18731a();
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: o */
    public final void mo13636o() {
        mo13637p(this.f26755a.getString(com.samsung.android.app.smartcapture.R.string.ai_select));
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: p */
    public final void mo13637p(String str) {
        C10625z3 c10625z3 = (C10625z3) this.f26759e;
        c10625z3.f42440g = true;
        Toolbar toolbar = c10625z3.f42434a;
        c10625z3.f42441h = str;
        if ((c10625z3.f42435b & 8) != 0) {
            toolbar.setTitle(str);
            if (c10625z3.f42440g) {
                AbstractC3898n0.m11323i(toolbar.getRootView(), str);
            }
        }
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: q */
    public final void mo13638q(CharSequence charSequence) {
        C10625z3 c10625z3 = (C10625z3) this.f26759e;
        if (c10625z3.f42440g) {
            return;
        }
        Toolbar toolbar = c10625z3.f42434a;
        c10625z3.f42441h = charSequence;
        if ((c10625z3.f42435b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (c10625z3.f42440g) {
                AbstractC3898n0.m11323i(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: r */
    public final AbstractC9604b mo13663r(C4679l c4679l) {
        C5959q0 c5959q0 = this.f26763i;
        if (c5959q0 != null) {
            c5959q0.mo13648c();
        }
        this.f26757c.setHideOnContentScrollEnabled(false);
        this.f26760f.m637e();
        C5959q0 c5959q1 = new C5959q0(this, this.f26760f.getContext(), c4679l);
        MenuC9947k menuC9947k = c5959q1.f26749d;
        menuC9947k.m19238w();
        try {
            boolean zM2246c0 = ((C0726b0) c5959q1.f26750e.f22897b).m2246c0(c5959q1, menuC9947k);
            menuC9947k.m19237v();
            if (!zM2246c0) {
                return null;
            }
            this.f26763i = c5959q1;
            c5959q1.mo13654i();
            this.f26760f.m635c(c5959q1);
            m13664s(true);
            return c5959q1;
        } catch (Throwable th2) {
            menuC9947k.m19237v();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m13664s(boolean z9) {
        C3909s0 c3909s0M642l;
        C3909s0 c3909s0M642l2;
        if (z9) {
            if (!this.f26771q) {
                this.f26771q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f26757c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                m13667v(false);
            }
        } else if (this.f26771q) {
            this.f26771q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f26757c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            m13667v(false);
        }
        if (!this.f26758d.isLaidOut()) {
            if (z9) {
                ((C10625z3) this.f26759e).f42434a.setVisibility(4);
                this.f26760f.setVisibility(0);
                return;
            } else {
                ((C10625z3) this.f26759e).f42434a.setVisibility(0);
                this.f26760f.setVisibility(8);
                return;
            }
        }
        if (z9) {
            C10625z3 c10625z3 = (C10625z3) this.f26759e;
            c3909s0M642l = AbstractC3898n0.m11315a(c10625z3.f42434a);
            c3909s0M642l.m11330a(0.0f);
            c3909s0M642l.m11332c(100L);
            c3909s0M642l.m11333d(new C9612j(c10625z3, 4));
            c3909s0M642l2 = this.f26760f.m642l(0, 200L);
        } else {
            C10625z3 c10625z4 = (C10625z3) this.f26759e;
            C3909s0 c3909s0M11315a = AbstractC3898n0.m11315a(c10625z4.f42434a);
            c3909s0M11315a.m11330a(1.0f);
            c3909s0M11315a.m11332c(200L);
            c3909s0M11315a.m11333d(new C9612j(c10625z4, 0));
            c3909s0M642l = this.f26760f.m642l(8, 100L);
            c3909s0M642l2 = c3909s0M11315a;
        }
        C9613k c9613k = new C9613k();
        ArrayList arrayList = c9613k.f39733a;
        arrayList.add(c3909s0M642l);
        View view = (View) c3909s0M642l.f20487a.get();
        c3909s0M642l2.m11334e(view != null ? view.animate().getDuration() : 0L);
        arrayList.add(c3909s0M642l2);
        c9613k.m18732b();
    }

    /* JADX INFO: renamed from: t */
    public final void m13665t(View view) {
        InterfaceC10506c1 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.samsung.android.app.smartcapture.R.id.decor_content_parent);
        this.f26757c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.samsung.android.app.smartcapture.R.id.action_bar);
        if (callbackFindViewById instanceof InterfaceC10506c1) {
            wrapper = (InterfaceC10506c1) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f26759e = wrapper;
        this.f26760f = (ActionBarContextView) view.findViewById(com.samsung.android.app.smartcapture.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.samsung.android.app.smartcapture.R.id.action_bar_container);
        this.f26758d = actionBarContainer;
        InterfaceC10506c1 interfaceC10506c1 = this.f26759e;
        if (interfaceC10506c1 == null || this.f26760f == null || actionBarContainer == null) {
            throw new IllegalStateException(C5961r0.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        this.f26755a = ((C10625z3) interfaceC10506c1).f42434a.getContext();
        InterfaceC10506c1 interfaceC10506c2 = this.f26759e;
        if ((((C10625z3) interfaceC10506c2).f42435b & 4) != 0) {
            this.f26762h = true;
        }
        interfaceC10506c2.getClass();
        m13666u();
        TypedArray typedArrayObtainStyledAttributes = this.f26755a.obtainStyledAttributes(null, AbstractC5200a.f24257a, com.samsung.android.app.smartcapture.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f26757c;
            if (!actionBarOverlayLayout2.f969s) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f26775u = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f26758d;
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            AbstractC3880h0.m11278h(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: u */
    public final void m13666u() {
        ((C10625z3) this.f26759e).getClass();
        this.f26758d.setTabContainer(null);
        this.f26759e.getClass();
        ((C10625z3) this.f26759e).f42434a.setCollapsible(false);
        this.f26757c.setHasNonEmbeddedTabs(false);
    }

    /* JADX INFO: renamed from: v */
    public final void m13667v(boolean z9) {
        boolean z11 = this.f26770p;
        boolean z12 = this.f26771q;
        C4208e c4208e = this.f26778x;
        View view = this.f26761g;
        if (!z12 && z11) {
            if (this.f26772r) {
                this.f26772r = false;
                C9613k c9613k = this.f26773s;
                if (c9613k != null) {
                    c9613k.m18731a();
                }
                int i11 = this.f26768n;
                C5957p0 c5957p0 = this.f26776v;
                if (i11 != 0 || (!this.f26774t && !z9)) {
                    c5957p0.onAnimationEnd();
                    return;
                }
                this.f26758d.setAlpha(1.0f);
                this.f26758d.setTransitioning(true);
                C9613k c9613k2 = new C9613k();
                float f11 = -this.f26758d.getHeight();
                if (z9) {
                    int[] iArr = {0, 0};
                    this.f26758d.getLocationInWindow(iArr);
                    f11 -= iArr[1];
                }
                C3909s0 c3909s0M11315a = AbstractC3898n0.m11315a(this.f26758d);
                c3909s0M11315a.m11335f(f11);
                View view2 = (View) c3909s0M11315a.f20487a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(c4208e != null ? new C0201m(2, c4208e, view2) : null);
                }
                boolean z13 = c9613k2.f39737e;
                ArrayList arrayList = c9613k2.f39733a;
                if (!z13) {
                    arrayList.add(c3909s0M11315a);
                }
                if (this.f26769o && view != null) {
                    C3909s0 c3909s0M11315a2 = AbstractC3898n0.m11315a(view);
                    c3909s0M11315a2.m11335f(f11);
                    if (!c9613k2.f39737e) {
                        arrayList.add(c3909s0M11315a2);
                    }
                }
                boolean z14 = c9613k2.f39737e;
                if (!z14) {
                    c9613k2.f39735c = f26753y;
                }
                if (!z14) {
                    c9613k2.f39734b = 250L;
                }
                if (!z14) {
                    c9613k2.f39736d = c5957p0;
                }
                this.f26773s = c9613k2;
                c9613k2.m18732b();
                return;
            }
            return;
        }
        if (this.f26772r) {
            return;
        }
        this.f26772r = true;
        C9613k c9613k3 = this.f26773s;
        if (c9613k3 != null) {
            c9613k3.m18731a();
        }
        this.f26758d.setVisibility(0);
        int i12 = this.f26768n;
        C5957p0 c5957p1 = this.f26777w;
        if (i12 == 0 && (this.f26774t || z9)) {
            this.f26758d.setTranslationY(0.0f);
            float f12 = -this.f26758d.getHeight();
            if (z9) {
                int[] iArr2 = {0, 0};
                this.f26758d.getLocationInWindow(iArr2);
                f12 -= iArr2[1];
            }
            this.f26758d.setTranslationY(f12);
            C9613k c9613k4 = new C9613k();
            C3909s0 c3909s0M11315a3 = AbstractC3898n0.m11315a(this.f26758d);
            c3909s0M11315a3.m11335f(0.0f);
            View view3 = (View) c3909s0M11315a3.f20487a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(c4208e != null ? new C0201m(2, c4208e, view3) : null);
            }
            boolean z15 = c9613k4.f39737e;
            ArrayList arrayList2 = c9613k4.f39733a;
            if (!z15) {
                arrayList2.add(c3909s0M11315a3);
            }
            if (this.f26769o && view != null) {
                view.setTranslationY(f12);
                C3909s0 c3909s0M11315a4 = AbstractC3898n0.m11315a(view);
                c3909s0M11315a4.m11335f(0.0f);
                if (!c9613k4.f39737e) {
                    arrayList2.add(c3909s0M11315a4);
                }
            }
            boolean z16 = c9613k4.f39737e;
            if (!z16) {
                c9613k4.f39735c = f26754z;
            }
            if (!z16) {
                c9613k4.f39734b = 250L;
            }
            if (!z16) {
                c9613k4.f39736d = c5957p1;
            }
            this.f26773s = c9613k4;
            c9613k4.m18732b();
        } else {
            this.f26758d.setAlpha(1.0f);
            this.f26758d.setTranslationY(0.0f);
            if (this.f26769o && view != null) {
                view.setTranslationY(0.0f);
            }
            c5957p1.onAnimationEnd();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f26757c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            AbstractC3874f0.m11267b(actionBarOverlayLayout);
        }
    }

    public C5961r0(Dialog dialog) {
        new ArrayList();
        this.f26767m = new ArrayList();
        this.f26768n = 0;
        this.f26769o = true;
        this.f26772r = true;
        this.f26776v = new C5957p0(this, 0);
        this.f26777w = new C5957p0(this, 1);
        this.f26778x = new C4208e(20, this);
        m13665t(dialog.getWindow().getDecorView());
    }
}
