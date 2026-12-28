package p464u;

import android.R;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.Display;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p012ab.ViewTreeObserverOnGlobalLayoutListenerC0205q;
import p081d2.ViewOnAttachStateChangeListenerC3802u;
import p083d4.AbstractC3898n0;
import p362p.EnumC8074a;
import p449t.C9606d;
import p468u3.AbstractC10017a;
import p491v.C10499b0;
import p491v.C10501b2;
import p491v.C10553l1;
import p545x9.AbstractC11712ea;
import p545x9.AbstractC11804m6;
import p578y9.AbstractC12540nb;

/* JADX INFO: renamed from: u.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC9937b0 extends AbstractC9955s implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: H */
    public final C10501b2 f40688H;

    /* JADX INFO: renamed from: L */
    public final boolean f40689L;

    /* JADX INFO: renamed from: Q */
    public boolean f40691Q;

    /* JADX INFO: renamed from: V1 */
    public PopupWindow.OnDismissListener f40692V1;

    /* JADX INFO: renamed from: b */
    public final Context f40696b;

    /* JADX INFO: renamed from: c */
    public final MenuC9947k f40697c;

    /* JADX INFO: renamed from: d */
    public final C9944h f40698d;

    /* JADX INFO: renamed from: e */
    public final boolean f40699e;

    /* JADX INFO: renamed from: f */
    public final int f40700f;

    /* JADX INFO: renamed from: h2 */
    public View f40701h2;

    /* JADX INFO: renamed from: i2 */
    public View f40702i2;

    /* JADX INFO: renamed from: j2 */
    public InterfaceC9958v f40703j2;

    /* JADX INFO: renamed from: k2 */
    public ViewTreeObserver f40704k2;

    /* JADX INFO: renamed from: l2 */
    public boolean f40705l2;

    /* JADX INFO: renamed from: m2 */
    public boolean f40706m2;

    /* JADX INFO: renamed from: n2 */
    public int f40707n2;

    /* JADX INFO: renamed from: p2 */
    public boolean f40709p2;

    /* JADX INFO: renamed from: q2 */
    public boolean f40710q2;

    /* JADX INFO: renamed from: r2 */
    public int f40711r2;

    /* JADX INFO: renamed from: s */
    public final int f40712s;

    /* JADX INFO: renamed from: M */
    public C10553l1 f40690M = null;

    /* JADX INFO: renamed from: X */
    public boolean f40693X = true;

    /* JADX INFO: renamed from: Y */
    public final ViewTreeObserverOnGlobalLayoutListenerC0205q f40694Y = new ViewTreeObserverOnGlobalLayoutListenerC0205q(1, this);

    /* JADX INFO: renamed from: Z */
    public final ViewOnAttachStateChangeListenerC3802u f40695Z = new ViewOnAttachStateChangeListenerC3802u(7, this);

    /* JADX INFO: renamed from: o2 */
    public int f40708o2 = 0;

    public ViewOnKeyListenerC9937b0(Context context, MenuC9947k menuC9947k, View view, int i11, boolean z9) {
        int i12;
        C10499b0 c10499b0;
        Method methodM21105d;
        this.f40689L = false;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.popupTheme, typedValue, false);
        if (typedValue.data != 0) {
            this.f40696b = new C9606d(context, typedValue.data);
        } else {
            this.f40696b = context;
        }
        this.f40697c = menuC9947k;
        this.f40689L = menuC9947k instanceof SubMenuC9939c0;
        this.f40699e = z9;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int size = menuC9947k.f40737f.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size) {
                this.f40698d = new C9944h(menuC9947k, layoutInflaterFrom, this.f40699e, com.samsung.android.app.smartcapture.R.layout.sesl_popup_menu_item_layout);
                break;
            } else {
                if (((C9949m) this.f40697c.getItem(i13)).m19242g()) {
                    this.f40698d = new C9944h(menuC9947k, layoutInflaterFrom, this.f40699e, com.samsung.android.app.smartcapture.R.layout.sesl_popup_sub_menu_item_layout);
                    break;
                }
                i13++;
            }
        }
        this.f40712s = i11;
        context.getResources();
        int dimensionPixelOffset = this.f40696b.getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.sesl_menu_popup_offset_horizontal);
        if (AbstractC9955s.m19244j()) {
            Display display = view != null ? view.getDisplay() : null;
            if (display == null) {
                i12 = context.getResources().getDisplayMetrics().widthPixels;
            } else {
                Point point = new Point();
                display.getRealSize(point);
                i12 = point.x;
                Insets insetsM20986a = AbstractC11712ea.m20986a(view.getContext());
                if (insetsM20986a != null) {
                    i12 -= insetsM20986a.left + insetsM20986a.right;
                }
            }
        } else {
            i12 = context.getResources().getDisplayMetrics().widthPixels;
        }
        this.f40700f = i12 - (dimensionPixelOffset * 2);
        this.f40701h2 = view;
        C10501b2 c10501b2 = new C10501b2(this.f40696b, null, i11, 0);
        if (AbstractC12540nb.m22063d() && (c10499b0 = c10501b2.f42406r2) != null && (methodM21105d = AbstractC11804m6.m21105d(PopupWindow.class, "semSetAllowOutsideTaskBounds", Boolean.TYPE)) != null) {
            try {
                methodM21105d.invoke(c10499b0, Boolean.TRUE);
                c10499b0.setClippingEnabled(false);
                c10501b2.f42410u2 = true;
            } catch (Exception unused) {
            }
        }
        this.f40688H = c10501b2;
        c10501b2.f42409t2 = this.f40699e;
        this.f40711r2 = c10501b2.f42395f;
        menuC9947k.m19225b(this, context);
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: b */
    public final boolean mo19194b(SubMenuC9939c0 subMenuC9939c0) {
        boolean z9;
        MenuItem item;
        if (!subMenuC9939c0.hasVisibleItems()) {
            return false;
        }
        C9957u c9957u = new C9957u(this.f40696b, subMenuC9939c0, this.f40702i2, this.f40699e, this.f40712s, 0);
        InterfaceC9958v interfaceC9958v = this.f40703j2;
        c9957u.f40807h = interfaceC9958v;
        AbstractC9955s abstractC9955s = c9957u.f40808i;
        if (abstractC9955s != null) {
            abstractC9955s.mo19197f(interfaceC9958v);
        }
        int size = subMenuC9939c0.f40737f.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                z9 = false;
                break;
            }
            MenuItem item2 = subMenuC9939c0.getItem(i11);
            if (item2.isVisible() && item2.getIcon() != null) {
                z9 = true;
                break;
            }
            i11++;
        }
        c9957u.f40806g = z9;
        AbstractC9955s abstractC9955s2 = c9957u.f40808i;
        if (abstractC9955s2 != null) {
            abstractC9955s2.mo19202n(z9);
        }
        AbstractC9955s abstractC9955s3 = c9957u.f40808i;
        if (abstractC9955s3 != null) {
            abstractC9955s3.mo19200l();
        }
        boolean z11 = this.f40710q2;
        c9957u.f40813n = z11;
        AbstractC9955s abstractC9955s4 = c9957u.f40808i;
        if (abstractC9955s4 != null) {
            abstractC9955s4.mo19199k(z11);
        }
        if (this.f40691Q && AbstractC10017a.m19285a()) {
            c9957u.f40810k = true;
        }
        c9957u.f40809j = this.f40692V1;
        View childAt = null;
        this.f40692V1 = null;
        MenuC9947k menuC9947k = this.f40697c;
        int size2 = menuC9947k.f40737f.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                item = null;
                break;
            }
            item = menuC9947k.getItem(i12);
            if (item.hasSubMenu() && subMenuC9939c0 == item.getSubMenu()) {
                break;
            }
            i12++;
        }
        C9944h c9944h = this.f40698d;
        int count = c9944h.getCount();
        int i13 = 0;
        while (true) {
            if (i13 >= count) {
                i13 = -1;
                break;
            }
            if (item == c9944h.getItem(i13)) {
                break;
            }
            i13++;
        }
        C10553l1 c10553l1 = this.f40690M;
        if (c10553l1 != null) {
            int firstVisiblePosition = i13 - c10553l1.getFirstVisiblePosition();
            if (firstVisiblePosition >= 0) {
                this.f40690M.getChildCount();
            }
            childAt = this.f40690M.getChildAt(firstVisiblePosition);
        }
        if (childAt != null) {
            childAt.getMeasuredHeight();
        }
        c9957u.f40805f = this.f40708o2;
        menuC9947k.m19226c(false);
        if (!c9957u.m19246b()) {
            if (c9957u.f40804e == null) {
                return false;
            }
            c9957u.m19248d(0, 0, true, true);
        }
        InterfaceC9958v interfaceC9958v2 = this.f40703j2;
        if (interfaceC9958v2 != null) {
            interfaceC9958v2.mo16A(subMenuC9939c0);
        }
        return true;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: c */
    public final boolean mo19195c() {
        return false;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: d */
    public final void mo19196d(MenuC9947k menuC9947k, boolean z9) {
        if (menuC9947k != this.f40697c) {
            return;
        }
        dismiss();
        InterfaceC9958v interfaceC9958v = this.f40703j2;
        if (interfaceC9958v != null) {
            interfaceC9958v.mo35d(menuC9947k, z9);
        }
    }

    @Override // p464u.InterfaceC9935a0
    public final void dismiss() {
        if (isShowing()) {
            this.f40688H.dismiss();
        }
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: f */
    public final void mo19197f(InterfaceC9958v interfaceC9958v) {
        this.f40703j2 = interfaceC9958v;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: g */
    public final void mo19198g() {
        this.f40706m2 = false;
        C9944h c9944h = this.f40698d;
        if (c9944h != null) {
            c9944h.notifyDataSetChanged();
        }
    }

    @Override // p464u.InterfaceC9935a0
    /* JADX INFO: renamed from: i */
    public final C10553l1 mo19191i() {
        return this.f40688H.f42392c;
    }

    @Override // p464u.InterfaceC9935a0
    public final boolean isShowing() {
        return !this.f40705l2 && this.f40688H.f42406r2.isShowing();
    }

    @Override // p464u.AbstractC9955s
    /* JADX INFO: renamed from: k */
    public final void mo19199k(boolean z9) {
        this.f40710q2 = z9;
    }

    @Override // p464u.AbstractC9955s
    /* JADX INFO: renamed from: l */
    public final void mo19200l() {
        this.f40698d.getClass();
    }

    @Override // p464u.AbstractC9955s
    /* JADX INFO: renamed from: m */
    public final void mo19201m(View view) {
        this.f40701h2 = view;
    }

    @Override // p464u.AbstractC9955s
    /* JADX INFO: renamed from: n */
    public final void mo19202n(boolean z9) {
        this.f40698d.f40727e = z9;
    }

    @Override // p464u.AbstractC9955s
    /* JADX INFO: renamed from: o */
    public final void mo19203o(int i11) {
        this.f40708o2 = i11;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f40705l2 = true;
        this.f40697c.m19226c(true);
        ViewTreeObserver viewTreeObserver = this.f40704k2;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f40704k2 = this.f40702i2.getViewTreeObserver();
            }
            this.f40704k2.removeGlobalOnLayoutListener(this.f40694Y);
            this.f40704k2 = null;
        }
        this.f40702i2.removeOnAttachStateChangeListener(this.f40695Z);
        PopupWindow.OnDismissListener onDismissListener = this.f40692V1;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i11 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p464u.AbstractC9955s
    /* JADX INFO: renamed from: p */
    public final void mo19204p(int i11) {
        this.f40711r2 = i11;
        this.f40688H.f42395f = i11;
    }

    @Override // p464u.AbstractC9955s
    /* JADX INFO: renamed from: q */
    public final void mo19205q(PopupWindow.OnDismissListener onDismissListener) {
        this.f40692V1 = onDismissListener;
    }

    @Override // p464u.AbstractC9955s
    /* JADX INFO: renamed from: r */
    public final void mo19206r(boolean z9) {
        this.f40709p2 = z9;
    }

    @Override // p464u.AbstractC9955s
    /* JADX INFO: renamed from: s */
    public final void mo19207s(int i11) {
        this.f40688H.m19919h(i11);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x012a  */
    @Override // p464u.InterfaceC9935a0
    public final void show() {
        View view;
        boolean z9;
        C10499b0 c10499b0;
        Method methodM21105d;
        if (isShowing()) {
            return;
        }
        if (this.f40705l2 || (view = this.f40701h2) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f40702i2 = view;
        boolean z11 = this.f40691Q;
        C10501b2 c10501b2 = this.f40688H;
        if (z11) {
            c10501b2.f42385Q = true;
            c10501b2.f42384M = false;
        }
        boolean z12 = this.f40693X;
        if (!z12 && (c10499b0 = c10501b2.f42406r2) != null && (methodM21105d = AbstractC11804m6.m21105d(PopupWindow.class, "setAllowScrollingAnchorParent", Boolean.TYPE)) != null) {
            AbstractC11804m6.m21109h(c10499b0, methodM21105d, Boolean.valueOf(z12));
        }
        C10499b0 c10499b1 = c10501b2.f42406r2;
        C10499b0 c10499b2 = c10501b2.f42406r2;
        c10499b1.setOnDismissListener(this);
        c10501b2.f42396h2 = this;
        c10501b2.f42405q2 = true;
        c10499b2.setFocusable(true);
        View view2 = this.f40702i2;
        boolean z13 = this.f40704k2 == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f40704k2 = viewTreeObserver;
        if (z13) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f40694Y);
        }
        view2.addOnAttachStateChangeListener(this.f40695Z);
        c10501b2.f42386V1 = view2;
        c10501b2.f42387X = this.f40708o2;
        boolean z14 = this.f40706m2;
        Context context = this.f40696b;
        C9944h c9944h = this.f40698d;
        if (!z14) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int count = c9944h.getCount();
            int i11 = 0;
            int i12 = 0;
            FrameLayout frameLayout = null;
            View view3 = null;
            for (int i13 = 0; i13 < count; i13++) {
                int itemViewType = c9944h.getItemViewType(i13);
                if (itemViewType != i12) {
                    i12 = itemViewType;
                    view3 = null;
                }
                if (frameLayout == null) {
                    frameLayout = new FrameLayout(context);
                }
                view3 = c9944h.getView(i13, view3, frameLayout);
                view3.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view3.getMeasuredWidth();
                int i14 = this.f40700f;
                if (measuredWidth >= i14) {
                    i11 = i14;
                    break;
                } else {
                    if (measuredWidth > i11) {
                        i11 = measuredWidth;
                    }
                }
            }
            this.f40707n2 = i11;
            this.f40706m2 = true;
        }
        c10501b2.m19923r(this.f40707n2);
        c10499b2.setInputMethodMode(2);
        Rect rect = this.f40798a;
        c10501b2.f42404p2 = rect != null ? new Rect(rect) : null;
        m19208t();
        c10501b2.show();
        C10553l1 c10553l1 = c10501b2.f42392c;
        c10553l1.setOnKeyListener(this);
        boolean z15 = this.f40689L;
        this.f40690M = z15 ? null : c10553l1;
        if (this.f40709p2) {
            MenuC9947k menuC9947k = this.f40697c;
            if (menuC9947k.f40744m != null && !z15) {
                FrameLayout frameLayout2 = (FrameLayout) LayoutInflater.from(context).inflate(com.samsung.android.app.smartcapture.R.layout.sesl_popup_menu_header_item_layout, (ViewGroup) c10553l1, false);
                TextView textView = (TextView) frameLayout2.findViewById(R.id.title);
                if (textView != null) {
                    textView.setText(menuC9947k.f40744m);
                    float fM17162a = EnumC8074a.LARGE.m17162a();
                    float f11 = textView.getResources().getConfiguration().fontScale;
                    if (f11 > fM17162a) {
                        float textSize = (textView.getTextSize() / f11) * fM17162a;
                        z9 = false;
                        textView.setTextSize(0, textSize);
                    } else {
                        z9 = false;
                    }
                } else {
                    z9 = false;
                }
                frameLayout2.setEnabled(z9);
                c10553l1.addHeaderView(frameLayout2, null, z9);
            }
        }
        c10501b2.mo19820n(c9944h);
        c10501b2.show();
    }

    /* JADX INFO: renamed from: t */
    public final boolean m19208t() {
        Display display;
        int i11;
        int width;
        int i12;
        int i13;
        int i14 = 0;
        if (this.f40710q2 && this.f40702i2 != null) {
            C10501b2 c10501b2 = this.f40688H;
            if (c10501b2.f42394e > 0) {
                Rect rect = new Rect();
                View view = this.f40702i2;
                if (AbstractC9955s.m19244j() && (display = view.getDisplay()) != null) {
                    Point point = new Point();
                    display.getRealSize(point);
                    rect.set(0, 0, point.x, point.y);
                    Insets insetsM20986a = AbstractC11712ea.m20986a(view.getContext());
                    if (insetsM20986a != null) {
                        rect.left += insetsM20986a.left;
                        rect.right -= insetsM20986a.right;
                        rect.top += insetsM20986a.top;
                        rect.bottom -= insetsM20986a.bottom;
                    }
                } else {
                    view.getWindowVisibleDisplayFrame(rect);
                }
                int[] iArr = new int[2];
                this.f40702i2.getLocationOnScreen(iArr);
                int dimensionPixelOffset = this.f40696b.getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.sesl_menu_popup_offset_horizontal);
                int i15 = c10501b2.f42394e;
                if (i15 > rect.width() - (dimensionPixelOffset * 2)) {
                    c10501b2.f42395f = this.f40711r2;
                    return true;
                }
                int i16 = this.f40708o2;
                View view2 = this.f40702i2;
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                if ((Gravity.getAbsoluteGravity(i16, view2.getLayoutDirection()) & 7) == 5) {
                    width = this.f40702i2.getWidth() + iArr[0] + this.f40711r2;
                    i11 = width - i15;
                } else {
                    i11 = iArr[0] + this.f40711r2;
                    width = i11 + i15;
                }
                boolean z9 = this.f40702i2.getLayoutDirection() == 1;
                if (z9 && i11 < (i13 = rect.left + dimensionPixelOffset)) {
                    i14 = i13 - i11;
                } else if (!z9 && width > (i12 = rect.right - dimensionPixelOffset)) {
                    i14 = i12 - width;
                }
                c10501b2.f42395f = this.f40711r2 + i14;
                return true;
            }
        }
        return false;
    }
}
