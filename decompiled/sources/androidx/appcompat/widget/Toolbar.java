package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.graphics.drawable.SeslRecoilDrawable;
import androidx.fragment.app.C0509x0;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.ViewTreeObserverOnGlobalLayoutListenerC3093a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.C0076d;
import p027b4.C0998f;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p083d4.InterfaceC3876g;
import p179h.AbstractC5200a;
import p306m8.C7238b;
import p449t.C9611i;
import p464u.AbstractC9955s;
import p464u.C9949m;
import p464u.MenuC9947k;
import p491v.AbstractC10497a4;
import p491v.AbstractC10595t3;
import p491v.C10524f2;
import p491v.C10526g;
import p491v.C10551l;
import p491v.C10590s3;
import p491v.C10600u3;
import p491v.C10605v3;
import p491v.C10615x3;
import p491v.C10616y;
import p491v.C10625z3;
import p491v.InterfaceC10506c1;
import p491v.InterfaceC10610w3;
import p491v.RunnableC10548k1;
import p491v.RunnableC10585r3;
import p491v.ViewOnClickListenerC10498b;
import p522w9.AbstractC11227oc;
import p545x9.AbstractC11770j8;
import p573y3.C12263a;
import p578y9.AbstractC12522mb;
import p578y9.AbstractC12685vc;
import tm.C9809a;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC3876g {

    /* JADX INFO: renamed from: X2 */
    public static final /* synthetic */ int f1168X2 = 0;

    /* JADX INFO: renamed from: A2 */
    public final int[] f1169A2;

    /* JADX INFO: renamed from: B2 */
    public final C0076d f1170B2;

    /* JADX INFO: renamed from: C2 */
    public ArrayList f1171C2;

    /* JADX INFO: renamed from: D2 */
    public InterfaceC10610w3 f1172D2;

    /* JADX INFO: renamed from: E2 */
    public final C10590s3 f1173E2;

    /* JADX INFO: renamed from: F2 */
    public C10625z3 f1174F2;

    /* JADX INFO: renamed from: G2 */
    public C10551l f1175G2;

    /* JADX INFO: renamed from: H */
    public C10616y f1176H;

    /* JADX INFO: renamed from: H2 */
    public C10600u3 f1177H2;

    /* JADX INFO: renamed from: I2 */
    public C0998f f1178I2;

    /* JADX INFO: renamed from: J2 */
    public C9809a f1179J2;

    /* JADX INFO: renamed from: K2 */
    public boolean f1180K2;

    /* JADX INFO: renamed from: L */
    public View f1181L;

    /* JADX INFO: renamed from: L2 */
    public OnBackInvokedCallback f1182L2;

    /* JADX INFO: renamed from: M */
    public Context f1183M;

    /* JADX INFO: renamed from: M2 */
    public OnBackInvokedDispatcher f1184M2;

    /* JADX INFO: renamed from: N2 */
    public boolean f1185N2;

    /* JADX INFO: renamed from: O2 */
    public final RunnableC10548k1 f1186O2;

    /* JADX INFO: renamed from: P2 */
    public final CharSequence f1187P2;

    /* JADX INFO: renamed from: Q */
    public int f1188Q;

    /* JADX INFO: renamed from: Q2 */
    public Drawable f1189Q2;

    /* JADX INFO: renamed from: R2 */
    public int f1190R2;

    /* JADX INFO: renamed from: S2 */
    public int f1191S2;

    /* JADX INFO: renamed from: T2 */
    public ViewTreeObserverOnGlobalLayoutListenerC3093a f1192T2;

    /* JADX INFO: renamed from: U2 */
    public float f1193U2;

    /* JADX INFO: renamed from: V1 */
    public int f1194V1;

    /* JADX INFO: renamed from: V2 */
    public View.OnClickListener f1195V2;

    /* JADX INFO: renamed from: W2 */
    public boolean f1196W2;

    /* JADX INFO: renamed from: a */
    public ActionMenuView f1197a;

    /* JADX INFO: renamed from: b */
    public AppCompatTextView f1198b;

    /* JADX INFO: renamed from: c */
    public AppCompatTextView f1199c;

    /* JADX INFO: renamed from: d */
    public C10616y f1200d;

    /* JADX INFO: renamed from: e */
    public AppCompatImageView f1201e;

    /* JADX INFO: renamed from: f */
    public final Drawable f1202f;

    /* JADX INFO: renamed from: h2 */
    public int f1203h2;

    /* JADX INFO: renamed from: i2 */
    public final int f1204i2;

    /* JADX INFO: renamed from: j2 */
    public int f1205j2;

    /* JADX INFO: renamed from: k2 */
    public int f1206k2;

    /* JADX INFO: renamed from: l2 */
    public int f1207l2;

    /* JADX INFO: renamed from: m2 */
    public int f1208m2;

    /* JADX INFO: renamed from: n2 */
    public int f1209n2;

    /* JADX INFO: renamed from: o2 */
    public C10524f2 f1210o2;

    /* JADX INFO: renamed from: p2 */
    public int f1211p2;

    /* JADX INFO: renamed from: q2 */
    public int f1212q2;

    /* JADX INFO: renamed from: r2 */
    public final int f1213r2;

    /* JADX INFO: renamed from: s */
    public CharSequence f1214s;

    /* JADX INFO: renamed from: s2 */
    public CharSequence f1215s2;

    /* JADX INFO: renamed from: t2 */
    public CharSequence f1216t2;

    /* JADX INFO: renamed from: u2 */
    public ColorStateList f1217u2;

    /* JADX INFO: renamed from: v2 */
    public ColorStateList f1218v2;

    /* JADX INFO: renamed from: w2 */
    public boolean f1219w2;

    /* JADX INFO: renamed from: x2 */
    public boolean f1220x2;

    /* JADX INFO: renamed from: y2 */
    public final ArrayList f1221y2;

    /* JADX INFO: renamed from: z2 */
    public final ArrayList f1222z2;

    public Toolbar(Context context) {
        this(context, null);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i11 = 0; i11 < menu.size(); i11++) {
            arrayList.add(menu.getItem(i11));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C9611i(getContext());
    }

    /* JADX INFO: renamed from: j */
    public static C10605v3 m705j() {
        C10605v3 c10605v3 = new C10605v3(-2, -2);
        c10605v3.f42354b = 0;
        c10605v3.f42353a = 8388627;
        return c10605v3;
    }

    /* JADX INFO: renamed from: k */
    public static C10605v3 m706k(ViewGroup.LayoutParams layoutParams) {
        boolean z9 = layoutParams instanceof C10605v3;
        if (z9) {
            C10605v3 c10605v3 = (C10605v3) layoutParams;
            C10605v3 c10605v4 = new C10605v3(c10605v3);
            c10605v4.f42354b = 0;
            c10605v4.f42354b = c10605v3.f42354b;
            return c10605v4;
        }
        if (z9) {
            C10605v3 c10605v5 = new C10605v3((C10605v3) layoutParams);
            c10605v5.f42354b = 0;
            return c10605v5;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            C10605v3 c10605v6 = new C10605v3(layoutParams);
            c10605v6.f42354b = 0;
            return c10605v6;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        C10605v3 c10605v7 = new C10605v3(marginLayoutParams);
        c10605v7.f42354b = 0;
        ((ViewGroup.MarginLayoutParams) c10605v7).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) c10605v7).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) c10605v7).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) c10605v7).bottomMargin = marginLayoutParams.bottomMargin;
        return c10605v7;
    }

    /* JADX INFO: renamed from: n */
    public static int m707n(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    /* JADX INFO: renamed from: o */
    public static int m708o(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: A */
    public final void m709A() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedDispatcher onBackInvokedDispatcherM19898a = AbstractC10595t3.m19898a(this);
        C10600u3 c10600u3 = this.f1177H2;
        boolean z9 = (c10600u3 == null || c10600u3.f42347b == null || onBackInvokedDispatcherM19898a == null || !isAttachedToWindow() || !this.f1185N2) ? false : true;
        if (z9 && this.f1184M2 == null) {
            if (this.f1182L2 == null) {
                this.f1182L2 = AbstractC10595t3.m19899b(new RunnableC10585r3(this, 0));
            }
            AbstractC10595t3.m19900c(onBackInvokedDispatcherM19898a, this.f1182L2);
            this.f1184M2 = onBackInvokedDispatcherM19898a;
            return;
        }
        if (z9 || (onBackInvokedDispatcher = this.f1184M2) == null) {
            return;
        }
        AbstractC10595t3.m19901d(onBackInvokedDispatcher, this.f1182L2);
        this.f1184M2 = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m710a() {
        ArrayList arrayList = this.f1222z2;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            super.addView((View) arrayList.get(size));
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: b */
    public final void m711b(int i11, ArrayList arrayList) {
        boolean z9 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i11, getLayoutDirection());
        arrayList.clear();
        if (!z9) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                C10605v3 c10605v3 = (C10605v3) childAt.getLayoutParams();
                if (c10605v3.f42354b == 0 && m730y(childAt)) {
                    int i13 = c10605v3.f42353a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i13, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i14 = childCount - 1; i14 >= 0; i14--) {
            View childAt2 = getChildAt(i14);
            C10605v3 c10605v4 = (C10605v3) childAt2.getLayoutParams();
            if (c10605v4.f42354b == 0 && m730y(childAt2)) {
                int i15 = c10605v4.f42353a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i15, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m712c(View view, boolean z9) {
        C10605v3 c10605v3M706k;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                c10605v3M706k = m705j();
            } else {
                c10605v3M706k = !checkLayoutParams(layoutParams) ? m706k(layoutParams) : (C10605v3) layoutParams;
            }
            c10605v3M706k.f42354b = 1;
            if (z9 && this.f1181L != null) {
                view.setLayoutParams(c10605v3M706k);
                this.f1222z2.add(view);
            } else if (view.getParent() == null) {
                super.addView(view, c10605v3M706k);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C10605v3);
    }

    /* JADX INFO: renamed from: d */
    public final void m713d() {
        if (this.f1176H == null) {
            C10616y c10616y = new C10616y(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f1176H = c10616y;
            c10616y.setImageDrawable(this.f1202f);
            this.f1176H.setContentDescription(this.f1214s);
            C10605v3 c10605v3M705j = m705j();
            c10605v3M705j.f42353a = (this.f1204i2 & 112) | 8388611;
            c10605v3M705j.f42354b = 2;
            this.f1176H.setLayoutParams(c10605v3M705j);
            this.f1176H.setOnClickListener(new ViewOnClickListenerC10498b(2, this));
            AbstractC12522mb.m22035f(this.f1176H, AbstractC12685vc.m22200a());
            if (!TextUtils.isEmpty(this.f1214s)) {
                AbstractC10497a4.m19792a(this.f1176H, this.f1214s);
            }
            if (!(this.f1176H.getBackground() instanceof SeslRecoilDrawable)) {
                C12263a.m21801g(this.f1176H);
                return;
            }
            C10616y view = this.f1176H;
            float dimension = getResources().getDimension(R.dimen.sesl_action_menu_item_text_ripple_radius);
            AbstractC6405j.m14278f(view, "view");
            C12263a.m21797c(view, dimension, 0, 0, 0, 0);
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 7) {
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j11) {
        if (view.getWidth() == view.getMeasuredWidth() && view.getHeight() == view.getMeasuredHeight()) {
            return super.drawChild(canvas, view, j11);
        }
        int iSave = canvas.save();
        canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        try {
            return super.drawChild(canvas, view, j11);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m714e() {
        if (this.f1210o2 == null) {
            C10524f2 c10524f2 = new C10524f2();
            c10524f2.f42049a = 0;
            c10524f2.f42050b = 0;
            c10524f2.f42051c = Integer.MIN_VALUE;
            c10524f2.f42052d = Integer.MIN_VALUE;
            c10524f2.f42053e = 0;
            c10524f2.f42054f = 0;
            c10524f2.f42055g = false;
            c10524f2.f42056h = false;
            this.f1210o2 = c10524f2;
        }
    }

    @Override // p083d4.InterfaceC3876g
    /* JADX INFO: renamed from: f */
    public final void mo715f(C0509x0 c0509x0) {
        C0076d c0076d = this.f1170B2;
        ((CopyOnWriteArrayList) c0076d.f179c).add(c0509x0);
        ((Runnable) c0076d.f178b).run();
    }

    /* JADX INFO: renamed from: g */
    public final void m716g() {
        C10551l c10551l;
        C10526g c10526g;
        AbstractC9955s abstractC9955s;
        m717h();
        ActionMenuView actionMenuView = this.f1197a;
        if (actionMenuView.f983k2 == null) {
            MenuC9947k menuC9947k = (MenuC9947k) actionMenuView.getMenu();
            ActionMenuView actionMenuView2 = this.f1197a;
            if (actionMenuView2 != null && (c10551l = actionMenuView2.f987o2) != null && (c10526g = c10551l.f42133k2) != null && (abstractC9955s = c10526g.f40808i) != null) {
                abstractC9955s.mo19200l();
            }
            ActionMenuView actionMenuView3 = this.f1197a;
            if (actionMenuView3 != null) {
                C10551l c10551l2 = actionMenuView3.f987o2;
            }
            if (actionMenuView3 != null) {
                C10551l c10551l3 = actionMenuView3.f987o2;
            }
            if (this.f1177H2 == null) {
                this.f1177H2 = new C10600u3(this);
            }
            actionMenuView3.setExpandedActionViewsExclusive(true);
            menuC9947k.m19225b(this.f1177H2, this.f1183M);
            m709A();
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m705j();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m706k(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C10616y c10616y = this.f1176H;
        if (c10616y != null) {
            return c10616y.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C10616y c10616y = this.f1176H;
        if (c10616y != null) {
            return c10616y.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C10524f2 c10524f2 = this.f1210o2;
        if (c10524f2 != null) {
            return c10524f2.f42055g ? c10524f2.f42049a : c10524f2.f42050b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i11 = this.f1212q2;
        return i11 != Integer.MIN_VALUE ? i11 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C10524f2 c10524f2 = this.f1210o2;
        if (c10524f2 != null) {
            return c10524f2.f42049a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C10524f2 c10524f2 = this.f1210o2;
        if (c10524f2 != null) {
            return c10524f2.f42050b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C10524f2 c10524f2 = this.f1210o2;
        if (c10524f2 != null) {
            return c10524f2.f42055g ? c10524f2.f42050b : c10524f2.f42049a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i11 = this.f1211p2;
        return i11 != Integer.MIN_VALUE ? i11 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuC9947k menuC9947k;
        ActionMenuView actionMenuView = this.f1197a;
        return (actionMenuView == null || (menuC9947k = actionMenuView.f983k2) == null || !menuC9947k.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f1212q2, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f1211p2, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        AppCompatImageView appCompatImageView = this.f1201e;
        if (appCompatImageView != null) {
            return appCompatImageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        AppCompatImageView appCompatImageView = this.f1201e;
        if (appCompatImageView != null) {
            return appCompatImageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m716g();
        return this.f1197a.getMenu();
    }

    public View getNavButtonView() {
        return this.f1200d;
    }

    public CharSequence getNavigationContentDescription() {
        C10616y c10616y = this.f1200d;
        if (c10616y != null) {
            return c10616y.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C10616y c10616y = this.f1200d;
        if (c10616y != null) {
            return c10616y.getDrawable();
        }
        return null;
    }

    public C10551l getOuterActionMenuPresenter() {
        return this.f1175G2;
    }

    public Drawable getOverflowIcon() {
        m716g();
        return this.f1197a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f1183M;
    }

    public int getPopupTheme() {
        return this.f1188Q;
    }

    public final TextView getSubTitleTextView() {
        return this.f1199c;
    }

    public CharSequence getSubtitle() {
        return this.f1216t2;
    }

    public final TextView getSubtitleTextView() {
        return this.f1199c;
    }

    public CharSequence getTitle() {
        return this.f1215s2;
    }

    public int getTitleMarginBottom() {
        return this.f1209n2;
    }

    public int getTitleMarginEnd() {
        return this.f1207l2;
    }

    public int getTitleMarginStart() {
        return this.f1206k2;
    }

    public int getTitleMarginTop() {
        return this.f1208m2;
    }

    public final TextView getTitleTextView() {
        return this.f1198b;
    }

    public InterfaceC10506c1 getWrapper() {
        if (this.f1174F2 == null) {
            this.f1174F2 = new C10625z3(this, true);
        }
        return this.f1174F2;
    }

    /* JADX INFO: renamed from: h */
    public final void m717h() {
        if (this.f1197a == null) {
            this.f1197a = new ActionMenuView(getContext());
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sesl_action_menu_view_padding_end);
            this.f1197a.setPaddingRelative(getResources().getDimensionPixelSize(R.dimen.sesl_action_menu_view_padding_start), 0, dimensionPixelSize, 0);
            this.f1197a.setPopupTheme(this.f1188Q);
            this.f1197a.setOnMenuItemClickListener(this.f1173E2);
            ActionMenuView actionMenuView = this.f1197a;
            C0998f c0998f = this.f1178I2;
            C10590s3 c10590s3 = new C10590s3(this);
            actionMenuView.f988p2 = c0998f;
            actionMenuView.f989q2 = c10590s3;
            C10605v3 c10605v3M705j = m705j();
            c10605v3M705j.f42353a = (this.f1204i2 & 112) | 8388613;
            this.f1197a.setLayoutParams(c10605v3M705j);
            m712c(this.f1197a, false);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m718i() {
        C10616y c10616y = this.f1200d;
        if (c10616y != null) {
            if (c10616y.getLayoutDirection() != 1 || this.f1200d.getPaddingLeft() == 0) {
                return;
            }
            C10616y c10616y2 = this.f1200d;
            c10616y2.setPadding(0, 0, c10616y2.getPaddingLeft(), 0);
            return;
        }
        this.f1200d = new C10616y(getContext(), null, R.attr.toolbarNavigationButtonStyle);
        C10605v3 c10605v3M705j = m705j();
        c10605v3M705j.f42353a = (this.f1204i2 & 112) | 8388611;
        this.f1200d.setLayoutParams(c10605v3M705j);
        AbstractC12522mb.m22035f(this.f1200d, AbstractC12685vc.m22200a());
        CharSequence charSequence = this.f1187P2;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        AbstractC10497a4.m19792a(this.f1200d, charSequence);
    }

    /* JADX INFO: renamed from: l */
    public final int m719l(View view, int i11) {
        C10605v3 c10605v3 = (C10605v3) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i12 = i11 > 0 ? (measuredHeight - i11) / 2 : 0;
        int i13 = c10605v3.f42353a & 112;
        if (i13 != 16 && i13 != 48 && i13 != 80) {
            i13 = this.f1213r2 & 112;
        }
        if (i13 == 48) {
            return getPaddingTop();
        }
        if (i13 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c10605v3).bottomMargin) - i12;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i14 = ((ViewGroup.MarginLayoutParams) c10605v3).topMargin;
        if (iMax < i14) {
            iMax = i14;
        } else {
            int i15 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i16 = ((ViewGroup.MarginLayoutParams) c10605v3).bottomMargin;
            if (i15 < i16) {
                iMax = Math.max(0, iMax - (i16 - i15));
            }
        }
        return paddingTop + iMax;
    }

    @Override // p083d4.InterfaceC3876g
    /* JADX INFO: renamed from: m */
    public final void mo720m(C0509x0 c0509x0) {
        C0076d c0076d = this.f1170B2;
        ((CopyOnWriteArrayList) c0076d.f179c).remove(c0509x0);
        if (((HashMap) c0076d.f180d).remove(c0509x0) != null) {
            throw new ClassCastException();
        }
        ((Runnable) c0076d.f178b).run();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m709A();
        m728w();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        C10551l c10551l;
        C10551l c10551l2;
        super.onConfigurationChanged(configuration);
        C10616y c10616y = this.f1200d;
        int[] iArr = AbstractC5200a.f24254C;
        if (c10616y != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, iArr, R.attr.actionOverflowButtonStyle, 0);
            this.f1200d.setMinimumHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
        m728w();
        int i11 = this.f1191S2;
        int i12 = configuration.densityDpi;
        if (i11 != i12) {
            this.f1191S2 = i12;
            if (getNavigationIcon() != null) {
                setNavigationIcon((getContext().getResources().getConfiguration().uiMode & 48) == 32 ? getContext().getDrawable(R.drawable.sesl_ic_ab_back_dark) : getContext().getDrawable(R.drawable.sesl_ic_ab_back_light));
            }
            m718i();
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(null, new int[]{android.R.attr.paddingStart}, R.attr.toolbarNavigationButtonStyle, 0);
            this.f1200d.setPaddingRelative(typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, 0), 0, 0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            TypedArray typedArrayObtainStyledAttributes3 = getContext().obtainStyledAttributes(null, iArr, R.attr.toolbarNavigationButtonStyle, 0);
            int dimensionPixelSize = typedArrayObtainStyledAttributes3.getDimensionPixelSize(3, 0);
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes3.getDimensionPixelSize(4, 0);
            this.f1200d.setMinimumWidth(dimensionPixelSize);
            this.f1200d.setMinimumHeight(dimensionPixelSize2);
            typedArrayObtainStyledAttributes3.recycle();
            if (this.f1197a != null) {
                this.f1197a.setPaddingRelative(getResources().getDimensionPixelSize(R.dimen.sesl_action_menu_view_padding_start), 0, getResources().getDimensionPixelSize(R.dimen.sesl_action_menu_view_padding_end), 0);
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = getContext().obtainStyledAttributes(null, AbstractC5200a.f24253B, android.R.attr.toolbarStyle, 0);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(14, -1);
        if (dimensionPixelSize3 >= -1) {
            this.f1205j2 = dimensionPixelSize3;
        }
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize4 >= -1) {
            setMinimumHeight(dimensionPixelSize4);
        }
        typedArrayObtainStyledAttributes4.recycle();
        ActionMenuView actionMenuView = this.f1197a;
        if (actionMenuView == null || (c10551l = actionMenuView.f987o2) == null || !c10551l.m19827k() || (c10551l2 = this.f1197a.f987o2) == null) {
            return;
        }
        c10551l2.m19826j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1186O2);
        m709A();
        if (this.f1192T2 != null) {
            getViewTreeObserver().removeOnGlobalLayoutListener(this.f1192T2);
            this.f1192T2 = null;
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        ActionMenuView actionMenuView;
        C10551l c10551l;
        if (this.f1220x2 && ((actionMenuView = this.f1197a) == null || (c10551l = actionMenuView.f987o2) == null || !c10551l.m19829m())) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1219w2 = false;
        }
        if (!this.f1219w2) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f1219w2 = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f1219w2 = false;
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        C10551l c10551l;
        ActionMenuView actionMenuView = this.f1197a;
        if (actionMenuView == null || (c10551l = actionMenuView.f987o2) == null || !c10551l.m19829m()) {
            return super.onInterceptHoverEvent(motionEvent);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0276  */
    /* JADX WARN: Code duplicated, block: B:102:0x0279  */
    /* JADX WARN: Code duplicated, block: B:103:0x029b  */
    /* JADX WARN: Code duplicated, block: B:105:0x029e  */
    /* JADX WARN: Code duplicated, block: B:108:0x02b0 A[LOOP:0: B:107:0x02ae->B:108:0x02b0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x02c8 A[LOOP:1: B:110:0x02c6->B:111:0x02c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x02e8 A[LOOP:2: B:113:0x02e6->B:114:0x02e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x032e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0330  */
    /* JADX WARN: Code duplicated, block: B:120:0x0334  */
    /* JADX WARN: Code duplicated, block: B:123:0x033b A[LOOP:3: B:122:0x0339->B:123:0x033b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x007d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0122  */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x0140  */
    /* JADX WARN: Code duplicated, block: B:51:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0148  */
    /* JADX WARN: Code duplicated, block: B:53:0x014b  */
    /* JADX WARN: Code duplicated, block: B:55:0x014f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0152  */
    /* JADX WARN: Code duplicated, block: B:59:0x0164  */
    /* JADX WARN: Code duplicated, block: B:61:0x016c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x0185  */
    /* JADX WARN: Code duplicated, block: B:70:0x0189  */
    /* JADX WARN: Code duplicated, block: B:72:0x019a  */
    /* JADX WARN: Code duplicated, block: B:73:0x019c  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01be  */
    /* JADX WARN: Code duplicated, block: B:80:0x01cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:86:0x0207  */
    /* JADX WARN: Code duplicated, block: B:88:0x020a  */
    /* JADX WARN: Code duplicated, block: B:89:0x022e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0231  */
    /* JADX WARN: Code duplicated, block: B:93:0x0239 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x023b  */
    /* JADX WARN: Code duplicated, block: B:96:0x023f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0253  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        int iM724s;
        int iM725t;
        int iMax;
        int iMin;
        boolean zM730y;
        boolean zM730y2;
        int measuredHeight;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        C10605v3 c10605v3;
        C10605v3 c10605v4;
        int i15;
        boolean z11;
        int i16;
        int i17;
        int paddingTop;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        int i24;
        int iMax2;
        int i25;
        int i26;
        int i27;
        int i28;
        ArrayList arrayList;
        int size;
        int iM724s2;
        int i29;
        int size2;
        int i31;
        int i32;
        int size3;
        int i33;
        int i34;
        int measuredWidth;
        int i35;
        int i36;
        int i37;
        int size4;
        boolean z12 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i38 = width - paddingRight;
        int[] iArr = this.f1169A2;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        int minimumHeight = getMinimumHeight();
        int iMax3 = minimumHeight >= 0 ? Math.max(minimumHeight, i14 - i12) : 0;
        if (m730y(this.f1200d)) {
            if (this.f1200d.getLayoutDirection() != this.f1189Q2.getLayoutDirection()) {
                this.f1189Q2.setLayoutDirection(this.f1200d.getLayoutDirection());
            }
            if (z12) {
                iM725t = m725t(this.f1200d, i38, iMax3, iArr);
                iM724s = paddingLeft;
            } else {
                iM724s = m724s(this.f1200d, paddingLeft, iMax3, iArr);
            }
            if (m730y(this.f1176H)) {
                if (z12) {
                    iM725t = m725t(this.f1176H, iM725t, iMax3, iArr);
                } else {
                    iM724s = m724s(this.f1176H, iM724s, iMax3, iArr);
                }
            }
            if (m730y(this.f1197a) && this.f1197a.getChildCount() > 0) {
                if (z12) {
                    iM724s = m724s(this.f1197a, iM724s, iMax3, iArr);
                } else {
                    iM725t = m725t(this.f1197a, iM725t, iMax3, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iM724s);
            iArr[1] = Math.max(0, currentContentInsetRight - (i38 - iM725t));
            iMax = Math.max(iM724s, currentContentInsetLeft);
            iMin = Math.min(iM725t, i38 - currentContentInsetRight);
            if (m730y(this.f1181L)) {
                if (z12) {
                    iMin = m725t(this.f1181L, iMin, iMax3, iArr);
                } else {
                    iMax = m724s(this.f1181L, iMax, iMax3, iArr);
                }
            }
            if (m730y(this.f1201e)) {
                if (z12) {
                    iMin = m725t(this.f1201e, iMin, iMax3, iArr);
                } else {
                    iMax = m724s(this.f1201e, iMax, iMax3, iArr);
                }
            }
            zM730y = m730y(this.f1198b);
            zM730y2 = m730y(this.f1199c);
            if (zM730y) {
                C10605v3 c10605v5 = (C10605v3) this.f1198b.getLayoutParams();
                measuredHeight = this.f1198b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c10605v5).topMargin + ((ViewGroup.MarginLayoutParams) c10605v5).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zM730y2) {
                C10605v3 c10605v6 = (C10605v3) this.f1199c.getLayoutParams();
                measuredHeight = this.f1199c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c10605v6).topMargin + ((ViewGroup.MarginLayoutParams) c10605v6).bottomMargin + measuredHeight;
            }
            if (zM730y || zM730y2) {
                if (zM730y) {
                    appCompatTextView = this.f1198b;
                } else {
                    appCompatTextView = this.f1199c;
                }
                if (zM730y2) {
                    appCompatTextView2 = this.f1199c;
                } else {
                    appCompatTextView2 = this.f1198b;
                }
                c10605v3 = (C10605v3) appCompatTextView.getLayoutParams();
                c10605v4 = (C10605v3) appCompatTextView2.getLayoutParams();
                i15 = measuredHeight;
                z11 = (!zM730y && this.f1198b.getMeasuredWidth() > 0) || (zM730y2 && this.f1199c.getMeasuredWidth() > 0);
                i16 = this.f1213r2 & 112;
                i17 = iMax;
                if (i16 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c10605v3).topMargin + this.f1208m2;
                } else if (i16 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i15) / 2;
                    i25 = ((ViewGroup.MarginLayoutParams) c10605v3).topMargin + this.f1208m2;
                    if (iMax2 < i25) {
                        iMax2 = i25;
                    } else {
                        i26 = (((height - paddingBottom) - i15) - iMax2) - paddingTop2;
                        i27 = ((ViewGroup.MarginLayoutParams) c10605v3).bottomMargin;
                        i28 = this.f1209n2;
                        if (i26 < i27 + i28) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c10605v4).bottomMargin + i28) - i26));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c10605v4).bottomMargin) - this.f1209n2) - i15;
                }
                if (z12) {
                    if (z11) {
                        i22 = this.f1206k2;
                    } else {
                        i22 = 0;
                    }
                    int i39 = i22 - iArr[1];
                    iMin -= Math.max(0, i39);
                    iArr[1] = Math.max(0, -i39);
                    if (zM730y) {
                        C10605v3 c10605v7 = (C10605v3) this.f1198b.getLayoutParams();
                        int measuredWidth2 = iMin - this.f1198b.getMeasuredWidth();
                        int measuredHeight2 = this.f1198b.getMeasuredHeight() + paddingTop;
                        this.f1198b.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i23 = measuredWidth2 - this.f1207l2;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) c10605v7).bottomMargin;
                    } else {
                        i23 = iMin;
                    }
                    if (zM730y2) {
                        int i41 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C10605v3) this.f1199c.getLayoutParams())).topMargin;
                        this.f1199c.layout(iMin - this.f1199c.getMeasuredWidth(), i41, iMin, this.f1199c.getMeasuredHeight() + i41);
                        i24 = iMin - this.f1207l2;
                    } else {
                        i24 = iMin;
                    }
                    if (z11) {
                        iMin = Math.min(i23, i24);
                    }
                    iMax = i17;
                } else {
                    if (z11) {
                        i18 = this.f1206k2;
                    } else {
                        i18 = 0;
                    }
                    int i42 = i18 - iArr[0];
                    iMax = Math.max(0, i42) + i17;
                    iArr[0] = Math.max(0, -i42);
                    if (zM730y) {
                        C10605v3 c10605v8 = (C10605v3) this.f1198b.getLayoutParams();
                        int measuredWidth3 = this.f1198b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f1198b.getMeasuredHeight() + paddingTop;
                        this.f1198b.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i19 = measuredWidth3 + this.f1207l2;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) c10605v8).bottomMargin;
                    } else {
                        i19 = iMax;
                    }
                    if (zM730y2) {
                        int i43 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C10605v3) this.f1199c.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.f1199c.getMeasuredWidth() + iMax;
                        this.f1199c.layout(iMax, i43, measuredWidth4, this.f1199c.getMeasuredHeight() + i43);
                        i21 = measuredWidth4 + this.f1207l2;
                    } else {
                        i21 = iMax;
                    }
                    if (z11) {
                        iMax = Math.max(i19, i21);
                    }
                }
            }
            arrayList = this.f1221y2;
            m711b(3, arrayList);
            size = arrayList.size();
            iM724s2 = iMax;
            for (i29 = 0; i29 < size; i29++) {
                iM724s2 = m724s((View) arrayList.get(i29), iM724s2, iMax3, iArr);
            }
            m711b(5, arrayList);
            size2 = arrayList.size();
            for (i31 = 0; i31 < size2; i31++) {
                iMin = m725t((View) arrayList.get(i31), iMin, iMax3, iArr);
            }
            m711b(1, arrayList);
            int i44 = iArr[0];
            i32 = iArr[1];
            size3 = arrayList.size();
            i33 = i44;
            i34 = 0;
            measuredWidth = 0;
            while (i34 < size3) {
                View view = (View) arrayList.get(i34);
                C10605v3 c10605v9 = (C10605v3) view.getLayoutParams();
                int i45 = i32;
                int i46 = ((ViewGroup.MarginLayoutParams) c10605v9).leftMargin - i33;
                int i47 = ((ViewGroup.MarginLayoutParams) c10605v9).rightMargin - i45;
                int iMax4 = Math.max(0, i46);
                int iMax5 = Math.max(0, i47);
                int iMax6 = Math.max(0, -i46);
                int iMax7 = Math.max(0, -i47);
                measuredWidth += view.getMeasuredWidth() + iMax4 + iMax5;
                i34++;
                i33 = iMax6;
                i32 = iMax7;
            }
            i36 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i37 = measuredWidth + i36;
            if (i36 >= iM724s2) {
                if (i37 > iMin) {
                    iM724s2 = i36 - (i37 - iMin);
                } else {
                    iM724s2 = i36;
                }
            }
            size4 = arrayList.size();
            for (i35 = 0; i35 < size4; i35++) {
                iM724s2 = m724s((View) arrayList.get(i35), iM724s2, iMax3, iArr);
            }
            arrayList.clear();
        }
        iM724s = paddingLeft;
        iM725t = i38;
        if (m730y(this.f1176H)) {
            if (z12) {
                iM725t = m725t(this.f1176H, iM725t, iMax3, iArr);
            } else {
                iM724s = m724s(this.f1176H, iM724s, iMax3, iArr);
            }
        }
        if (m730y(this.f1197a)) {
            if (z12) {
                iM724s = m724s(this.f1197a, iM724s, iMax3, iArr);
            } else {
                iM725t = m725t(this.f1197a, iM725t, iMax3, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iM724s);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i38 - iM725t));
        iMax = Math.max(iM724s, currentContentInsetLeft2);
        iMin = Math.min(iM725t, i38 - currentContentInsetRight2);
        if (m730y(this.f1181L)) {
            if (z12) {
                iMin = m725t(this.f1181L, iMin, iMax3, iArr);
            } else {
                iMax = m724s(this.f1181L, iMax, iMax3, iArr);
            }
        }
        if (m730y(this.f1201e)) {
            if (z12) {
                iMin = m725t(this.f1201e, iMin, iMax3, iArr);
            } else {
                iMax = m724s(this.f1201e, iMax, iMax3, iArr);
            }
        }
        zM730y = m730y(this.f1198b);
        zM730y2 = m730y(this.f1199c);
        if (zM730y) {
            C10605v3 c10605v10 = (C10605v3) this.f1198b.getLayoutParams();
            measuredHeight = this.f1198b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c10605v10).topMargin + ((ViewGroup.MarginLayoutParams) c10605v10).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zM730y2) {
            C10605v3 c10605v11 = (C10605v3) this.f1199c.getLayoutParams();
            measuredHeight = this.f1199c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c10605v11).topMargin + ((ViewGroup.MarginLayoutParams) c10605v11).bottomMargin + measuredHeight;
        }
        if (zM730y) {
            if (zM730y) {
                appCompatTextView = this.f1198b;
            } else {
                appCompatTextView = this.f1199c;
            }
            if (zM730y2) {
                appCompatTextView2 = this.f1199c;
            } else {
                appCompatTextView2 = this.f1198b;
            }
            c10605v3 = (C10605v3) appCompatTextView.getLayoutParams();
            c10605v4 = (C10605v3) appCompatTextView2.getLayoutParams();
            i15 = measuredHeight;
            if (zM730y) {
            }
            i16 = this.f1213r2 & 112;
            i17 = iMax;
            if (i16 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c10605v3).topMargin + this.f1208m2;
            } else if (i16 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i15) / 2;
                i25 = ((ViewGroup.MarginLayoutParams) c10605v3).topMargin + this.f1208m2;
                if (iMax2 < i25) {
                    iMax2 = i25;
                } else {
                    i26 = (((height - paddingBottom) - i15) - iMax2) - paddingTop2;
                    i27 = ((ViewGroup.MarginLayoutParams) c10605v3).bottomMargin;
                    i28 = this.f1209n2;
                    if (i26 < i27 + i28) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c10605v4).bottomMargin + i28) - i26));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c10605v4).bottomMargin) - this.f1209n2) - i15;
            }
            if (z12) {
                if (z11) {
                    i22 = this.f1206k2;
                } else {
                    i22 = 0;
                }
                int i310 = i22 - iArr[1];
                iMin -= Math.max(0, i310);
                iArr[1] = Math.max(0, -i310);
                if (zM730y) {
                    C10605v3 c10605v12 = (C10605v3) this.f1198b.getLayoutParams();
                    int measuredWidth5 = iMin - this.f1198b.getMeasuredWidth();
                    int measuredHeight4 = this.f1198b.getMeasuredHeight() + paddingTop;
                    this.f1198b.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i23 = measuredWidth5 - this.f1207l2;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) c10605v12).bottomMargin;
                } else {
                    i23 = iMin;
                }
                if (zM730y2) {
                    int i48 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C10605v3) this.f1199c.getLayoutParams())).topMargin;
                    this.f1199c.layout(iMin - this.f1199c.getMeasuredWidth(), i48, iMin, this.f1199c.getMeasuredHeight() + i48);
                    i24 = iMin - this.f1207l2;
                } else {
                    i24 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i23, i24);
                }
                iMax = i17;
            } else {
                if (z11) {
                    i18 = this.f1206k2;
                } else {
                    i18 = 0;
                }
                int i49 = i18 - iArr[0];
                iMax = Math.max(0, i49) + i17;
                iArr[0] = Math.max(0, -i49);
                if (zM730y) {
                    C10605v3 c10605v13 = (C10605v3) this.f1198b.getLayoutParams();
                    int measuredWidth6 = this.f1198b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f1198b.getMeasuredHeight() + paddingTop;
                    this.f1198b.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i19 = measuredWidth6 + this.f1207l2;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) c10605v13).bottomMargin;
                } else {
                    i19 = iMax;
                }
                if (zM730y2) {
                    int i410 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C10605v3) this.f1199c.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.f1199c.getMeasuredWidth() + iMax;
                    this.f1199c.layout(iMax, i410, measuredWidth7, this.f1199c.getMeasuredHeight() + i410);
                    i21 = measuredWidth7 + this.f1207l2;
                } else {
                    i21 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i19, i21);
                }
            }
        } else {
            if (zM730y) {
                appCompatTextView = this.f1198b;
            } else {
                appCompatTextView = this.f1199c;
            }
            if (zM730y2) {
                appCompatTextView2 = this.f1199c;
            } else {
                appCompatTextView2 = this.f1198b;
            }
            c10605v3 = (C10605v3) appCompatTextView.getLayoutParams();
            c10605v4 = (C10605v3) appCompatTextView2.getLayoutParams();
            i15 = measuredHeight;
            if (zM730y) {
            }
            i16 = this.f1213r2 & 112;
            i17 = iMax;
            if (i16 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c10605v3).topMargin + this.f1208m2;
            } else if (i16 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i15) / 2;
                i25 = ((ViewGroup.MarginLayoutParams) c10605v3).topMargin + this.f1208m2;
                if (iMax2 < i25) {
                    iMax2 = i25;
                } else {
                    i26 = (((height - paddingBottom) - i15) - iMax2) - paddingTop2;
                    i27 = ((ViewGroup.MarginLayoutParams) c10605v3).bottomMargin;
                    i28 = this.f1209n2;
                    if (i26 < i27 + i28) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c10605v4).bottomMargin + i28) - i26));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c10605v4).bottomMargin) - this.f1209n2) - i15;
            }
            if (z12) {
                if (z11) {
                    i22 = this.f1206k2;
                } else {
                    i22 = 0;
                }
                int i311 = i22 - iArr[1];
                iMin -= Math.max(0, i311);
                iArr[1] = Math.max(0, -i311);
                if (zM730y) {
                    C10605v3 c10605v14 = (C10605v3) this.f1198b.getLayoutParams();
                    int measuredWidth8 = iMin - this.f1198b.getMeasuredWidth();
                    int measuredHeight6 = this.f1198b.getMeasuredHeight() + paddingTop;
                    this.f1198b.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i23 = measuredWidth8 - this.f1207l2;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) c10605v14).bottomMargin;
                } else {
                    i23 = iMin;
                }
                if (zM730y2) {
                    int i411 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C10605v3) this.f1199c.getLayoutParams())).topMargin;
                    this.f1199c.layout(iMin - this.f1199c.getMeasuredWidth(), i411, iMin, this.f1199c.getMeasuredHeight() + i411);
                    i24 = iMin - this.f1207l2;
                } else {
                    i24 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i23, i24);
                }
                iMax = i17;
            } else {
                if (z11) {
                    i18 = this.f1206k2;
                } else {
                    i18 = 0;
                }
                int i412 = i18 - iArr[0];
                iMax = Math.max(0, i412) + i17;
                iArr[0] = Math.max(0, -i412);
                if (zM730y) {
                    C10605v3 c10605v15 = (C10605v3) this.f1198b.getLayoutParams();
                    int measuredWidth9 = this.f1198b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f1198b.getMeasuredHeight() + paddingTop;
                    this.f1198b.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i19 = measuredWidth9 + this.f1207l2;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) c10605v15).bottomMargin;
                } else {
                    i19 = iMax;
                }
                if (zM730y2) {
                    int i413 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C10605v3) this.f1199c.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.f1199c.getMeasuredWidth() + iMax;
                    this.f1199c.layout(iMax, i413, measuredWidth10, this.f1199c.getMeasuredHeight() + i413);
                    i21 = measuredWidth10 + this.f1207l2;
                } else {
                    i21 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i19, i21);
                }
            }
        }
        arrayList = this.f1221y2;
        m711b(3, arrayList);
        size = arrayList.size();
        iM724s2 = iMax;
        while (i29 < size) {
            iM724s2 = m724s((View) arrayList.get(i29), iM724s2, iMax3, iArr);
        }
        m711b(5, arrayList);
        size2 = arrayList.size();
        while (i31 < size2) {
            iMin = m725t((View) arrayList.get(i31), iMin, iMax3, iArr);
        }
        m711b(1, arrayList);
        int i414 = iArr[0];
        i32 = iArr[1];
        size3 = arrayList.size();
        i33 = i414;
        i34 = 0;
        measuredWidth = 0;
        while (i34 < size3) {
            View view2 = (View) arrayList.get(i34);
            C10605v3 c10605v16 = (C10605v3) view2.getLayoutParams();
            int i415 = i32;
            int i416 = ((ViewGroup.MarginLayoutParams) c10605v16).leftMargin - i33;
            int i417 = ((ViewGroup.MarginLayoutParams) c10605v16).rightMargin - i415;
            int iMax8 = Math.max(0, i416);
            int iMax9 = Math.max(0, i417);
            int iMax10 = Math.max(0, -i416);
            int iMax11 = Math.max(0, -i417);
            measuredWidth += view2.getMeasuredWidth() + iMax8 + iMax9;
            i34++;
            i33 = iMax10;
            i32 = iMax11;
        }
        i36 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i37 = measuredWidth + i36;
        if (i36 >= iM724s2) {
            if (i37 > iMin) {
                iM724s2 = i36 - (i37 - iMin);
            } else {
                iM724s2 = i36;
            }
        }
        size4 = arrayList.size();
        while (i35 < size4) {
            iM724s2 = m724s((View) arrayList.get(i35), iM724s2, iMax3, iArr);
        }
        arrayList.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        Object[] objArr;
        char c11;
        int iM707n;
        int iMax;
        int iCombineMeasuredStates;
        int iM707n2;
        int iMax2;
        int iCombineMeasuredStates2;
        int iM708o;
        int i13 = 0;
        if (getLayoutDirection() == 1) {
            c11 = 0;
            objArr = true;
        } else {
            objArr = false;
            c11 = 1;
        }
        if (m730y(this.f1200d)) {
            if (this.f1200d.getLayoutDirection() == 1 && this.f1200d.getPaddingLeft() != 0) {
                C10616y c10616y = this.f1200d;
                c10616y.setPadding(0, 0, c10616y.getPaddingLeft(), 0);
            }
            m727v(this.f1200d, i11, 0, i12, this.f1205j2);
            iM707n = m707n(this.f1200d) + this.f1200d.getMeasuredWidth();
            int iMax3 = Math.max(0, m708o(this.f1200d) + this.f1200d.getMeasuredHeight());
            int iCombineMeasuredStates3 = View.combineMeasuredStates(0, this.f1200d.getMeasuredState());
            Drawable drawable = this.f1200d.getDrawable();
            Drawable background = this.f1200d.getBackground();
            if (drawable != null && background != null) {
                int paddingLeft = this.f1200d.getPaddingLeft() - this.f1200d.getPaddingRight();
                int i14 = paddingLeft / 2;
                this.f1200d.setPivotX(((iM707n - paddingLeft) / 2.0f) + paddingLeft);
                this.f1200d.setPivotY(iMax3 / 2.0f);
                background.setHotspotBounds(i14, 0, i14 + iM707n, iMax3);
                C12263a.m21801g(this.f1200d);
                if (background instanceof SeslRecoilDrawable) {
                    C12263a.m21796b(this.f1200d, getResources().getDimension(R.dimen.sesl_action_menu_item_text_ripple_radius), iM707n, iMax3, i14);
                }
            }
            iMax = iMax3;
            iCombineMeasuredStates = iCombineMeasuredStates3;
        } else {
            iM707n = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (m730y(this.f1176H)) {
            m727v(this.f1176H, i11, 0, i12, this.f1205j2);
            iM707n = m707n(this.f1176H) + this.f1176H.getMeasuredWidth();
            iMax = Math.max(iMax, m708o(this.f1176H) + this.f1176H.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1176H.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax4 = Math.max(currentContentInsetStart, iM707n);
        int iMax5 = Math.max(0, currentContentInsetStart - iM707n);
        Object[] objArr2 = objArr;
        int[] iArr = this.f1169A2;
        iArr[objArr2 == true ? 1 : 0] = iMax5;
        if (!m730y(this.f1197a) || this.f1197a.getChildCount() <= 0) {
            iM707n2 = 0;
        } else {
            m727v(this.f1197a, i11, iMax4, i12, this.f1205j2);
            iM707n2 = m707n(this.f1197a) + this.f1197a.getMeasuredWidth();
            iMax = Math.max(iMax, m708o(this.f1197a) + this.f1197a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1197a.getMeasuredState());
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax6 = iMax4 + Math.max(currentContentInsetEnd, iM707n2);
        iArr[c11] = Math.max(0, currentContentInsetEnd - iM707n2);
        if (m730y(this.f1181L)) {
            iMax6 += m726u(this.f1181L, i11, iMax6, i12, 0, iArr);
            iMax = Math.max(iMax, m708o(this.f1181L) + this.f1181L.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1181L.getMeasuredState());
        }
        if (m730y(this.f1201e)) {
            iMax6 += m726u(this.f1201e, i11, iMax6, i12, 0, iArr);
            iMax = Math.max(iMax, m708o(this.f1201e) + this.f1201e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1201e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (((C10605v3) childAt.getLayoutParams()).f42354b == 0 && m730y(childAt)) {
                iMax6 += m726u(childAt, i11, iMax6, i12, 0, iArr);
                int iMax7 = Math.max(iMax, m708o(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax7;
            } else {
                iMax6 = iMax6;
            }
        }
        int i16 = iMax6;
        int i17 = this.f1208m2 + this.f1209n2;
        int i18 = this.f1206k2 + this.f1207l2;
        if (m730y(this.f1198b)) {
            Context context = getContext();
            int i19 = this.f1194V1;
            int[] iArr2 = AbstractC5200a.f24252A;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i19, iArr2);
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(0);
            float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sesl_toolbar_title_text_size);
            if (!TextUtils.isEmpty(this.f1216t2)) {
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sesl_toolbar_title_text_size_with_subtitle);
            }
            if (typedValuePeekValue != null && TextUtils.isEmpty(this.f1216t2)) {
                dimensionPixelSize = TypedValue.complexToFloat(typedValuePeekValue.data);
            }
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(this.f1203h2, iArr2);
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes2.peekValue(0);
            typedArrayObtainStyledAttributes2.recycle();
            float dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.sesl_toolbar_subtitle_text_size);
            if (typedValuePeekValue2 != null) {
                dimensionPixelSize2 = TypedValue.complexToFloat(typedValuePeekValue2.data);
            }
            float f11 = getContext().getResources().getConfiguration().fontScale;
            if (f11 > 1.2f) {
                f11 = 1.2f;
            }
            if (dimensionPixelSize == -1.0f || !TextUtils.isEmpty(this.f1216t2)) {
                this.f1198b.setTextSize(0, dimensionPixelSize * f11);
                this.f1199c.setTextSize(1, dimensionPixelSize2 * f11);
            } else {
                this.f1198b.setTextSize(1, dimensionPixelSize * f11);
            }
            m726u(this.f1198b, i11, i16 + i18, i12, i17, iArr);
            int iM707n3 = m707n(this.f1198b) + this.f1198b.getMeasuredWidth();
            int iM708o2 = m708o(this.f1198b) + this.f1198b.getMeasuredHeight();
            iMax2 = iM707n3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1198b.getMeasuredState());
            iM708o = iM708o2;
        } else {
            iMax2 = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iM708o = 0;
        }
        if (m730y(this.f1199c)) {
            iMax2 = Math.max(iMax2, m726u(this.f1199c, i11, i16 + i18, i12, i17 + iM708o, iArr));
            iM708o += m708o(this.f1199c) + this.f1199c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f1199c.getMeasuredState());
        }
        int iMax8 = Math.max(iMax, iM708o);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i16 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax8;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i11, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i12, iCombineMeasuredStates2 << 16);
        if (!this.f1180K2) {
            i13 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i21 = 0; i21 < childCount2; i21++) {
            View childAt2 = getChildAt(i21);
            if (m730y(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i13 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i13);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof C10615x3)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C10615x3 c10615x3 = (C10615x3) parcelable;
        super.onRestoreInstanceState(c10615x3.f23778a);
        ActionMenuView actionMenuView = this.f1197a;
        MenuC9947k menuC9947k = actionMenuView != null ? actionMenuView.f983k2 : null;
        int i11 = c10615x3.f42367c;
        if (i11 != 0 && this.f1177H2 != null && menuC9947k != null && (menuItemFindItem = menuC9947k.findItem(i11)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (c10615x3.f42368d) {
            RunnableC10548k1 runnableC10548k1 = this.f1186O2;
            removeCallbacks(runnableC10548k1);
            post(runnableC10548k1);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i11) {
        super.onRtlPropertiesChanged(i11);
        m714e();
        C10524f2 c10524f2 = this.f1210o2;
        boolean z9 = i11 == 1;
        if (z9 == c10524f2.f42055g) {
            return;
        }
        c10524f2.f42055g = z9;
        if (!c10524f2.f42056h) {
            c10524f2.f42049a = c10524f2.f42053e;
            c10524f2.f42050b = c10524f2.f42054f;
            return;
        }
        if (z9) {
            int i12 = c10524f2.f42052d;
            if (i12 == Integer.MIN_VALUE) {
                i12 = c10524f2.f42053e;
            }
            c10524f2.f42049a = i12;
            int i13 = c10524f2.f42051c;
            if (i13 == Integer.MIN_VALUE) {
                i13 = c10524f2.f42054f;
            }
            c10524f2.f42050b = i13;
            return;
        }
        int i14 = c10524f2.f42051c;
        if (i14 == Integer.MIN_VALUE) {
            i14 = c10524f2.f42053e;
        }
        c10524f2.f42049a = i14;
        int i15 = c10524f2.f42052d;
        if (i15 == Integer.MIN_VALUE) {
            i15 = c10524f2.f42054f;
        }
        c10524f2.f42050b = i15;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C9949m c9949m;
        C10615x3 c10615x3 = new C10615x3(super.onSaveInstanceState());
        C10600u3 c10600u3 = this.f1177H2;
        if (c10600u3 != null && (c9949m = c10600u3.f42347b) != null) {
            c10615x3.f42367c = c9949m.f40763a;
        }
        c10615x3.f42368d = m723r();
        return c10615x3;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z9 = this.f1196W2;
        return !z9 ? super.onTouchEvent(motionEvent) : z9;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
        if (i11 != 0) {
            if (this.f1192T2 != null) {
                getViewTreeObserver().removeOnGlobalLayoutListener(this.f1192T2);
                this.f1192T2 = null;
                return;
            }
            return;
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver == null || this.f1192T2 != null) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC3093a viewTreeObserverOnGlobalLayoutListenerC3093a = new ViewTreeObserverOnGlobalLayoutListenerC3093a(7, this);
        this.f1192T2 = viewTreeObserverOnGlobalLayoutListenerC3093a;
        viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC3093a);
    }

    /* JADX INFO: renamed from: p */
    public final void m721p() {
        Iterator it = this.f1171C2.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        MenuInflater menuInflater = getMenuInflater();
        C0076d c0076d = this.f1170B2;
        Iterator it2 = ((CopyOnWriteArrayList) c0076d.f179c).iterator();
        while (it2.hasNext()) {
            ((C0509x0) it2.next()).f2091a.m1316k(menu, menuInflater);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f1171C2 = currentMenuItems2;
        c0076d.m229x(menu);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m722q(View view) {
        return view.getParent() == this || this.f1222z2.contains(view);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m723r() {
        C10551l c10551l;
        ActionMenuView actionMenuView = this.f1197a;
        return (actionMenuView == null || (c10551l = actionMenuView.f987o2) == null || !c10551l.m19827k()) ? false : true;
    }

    /* JADX INFO: renamed from: s */
    public final int m724s(View view, int i11, int i12, int[] iArr) {
        C10605v3 c10605v3 = (C10605v3) view.getLayoutParams();
        int i13 = ((ViewGroup.MarginLayoutParams) c10605v3).leftMargin - iArr[0];
        int iMax = Math.max(0, i13) + i11;
        iArr[0] = Math.max(0, -i13);
        int iM719l = m719l(view, i12);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iM719l, iMax + measuredWidth, view.getMeasuredHeight() + iM719l);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) c10605v3).rightMargin + iMax;
    }

    public void setBackInvokedCallbackEnabled(boolean z9) {
        if (this.f1185N2 != z9) {
            this.f1185N2 = z9;
            m709A();
        }
    }

    public void setCollapseContentDescription(int i11) {
        setCollapseContentDescription(i11 != 0 ? getContext().getText(i11) : null);
    }

    public void setCollapseIcon(int i11) {
        setCollapseIcon(AbstractC11227oc.m20516a(getContext(), i11));
    }

    public void setCollapsible(boolean z9) {
        this.f1180K2 = z9;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i11) {
        if (i11 < 0) {
            i11 = Integer.MIN_VALUE;
        }
        if (i11 != this.f1212q2) {
            this.f1212q2 = i11;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i11) {
        if (i11 < 0) {
            i11 = Integer.MIN_VALUE;
        }
        if (i11 != this.f1211p2) {
            this.f1211p2 = i11;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i11) {
        setLogo(AbstractC11227oc.m20516a(getContext(), i11));
    }

    public void setLogoDescription(int i11) {
        setLogoDescription(getContext().getText(i11));
    }

    public void setNavigationContentDescription(int i11) {
        setNavigationContentDescription(i11 != 0 ? getContext().getText(i11) : null);
    }

    public void setNavigationIcon(int i11) {
        setNavigationIcon(AbstractC11227oc.m20516a(getContext(), i11));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m718i();
        this.f1195V2 = onClickListener;
        this.f1200d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(InterfaceC10610w3 interfaceC10610w3) {
        this.f1172D2 = interfaceC10610w3;
    }

    public void setOverflowIcon(Drawable drawable) {
        m716g();
        this.f1197a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i11) {
        if (this.f1188Q != i11) {
            this.f1188Q = i11;
            if (i11 == 0) {
                this.f1183M = getContext();
            } else {
                this.f1183M = new ContextThemeWrapper(getContext(), i11);
            }
        }
    }

    public void setSubtitle(int i11) {
        setSubtitle(getContext().getText(i11));
    }

    public void setSubtitleTextColor(int i11) {
        setSubtitleTextColor(ColorStateList.valueOf(i11));
    }

    public void setTitle(int i11) {
        setTitle(getContext().getText(i11));
    }

    public void setTitleAccessibilityEnabled(boolean z9) {
        if (z9) {
            AppCompatTextView appCompatTextView = this.f1198b;
            if (appCompatTextView != null) {
                appCompatTextView.setImportantForAccessibility(1);
            }
            AppCompatTextView appCompatTextView2 = this.f1199c;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setImportantForAccessibility(1);
                return;
            }
            return;
        }
        AppCompatTextView appCompatTextView3 = this.f1198b;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setImportantForAccessibility(2);
        }
        AppCompatTextView appCompatTextView4 = this.f1199c;
        if (appCompatTextView4 != null) {
            appCompatTextView4.setImportantForAccessibility(2);
        }
    }

    public void setTitleMarginBottom(int i11) {
        this.f1209n2 = i11;
        requestLayout();
    }

    public void setTitleMarginEnd(int i11) {
        this.f1207l2 = i11;
        requestLayout();
    }

    public void setTitleMarginStart(int i11) {
        this.f1206k2 = i11;
        requestLayout();
    }

    public void setTitleMarginTop(int i11) {
        this.f1208m2 = i11;
        requestLayout();
    }

    public void setTitleTextColor(int i11) {
        setTitleTextColor(ColorStateList.valueOf(i11));
    }

    /* JADX INFO: renamed from: t */
    public final int m725t(View view, int i11, int i12, int[] iArr) {
        C10605v3 c10605v3 = (C10605v3) view.getLayoutParams();
        int i13 = ((ViewGroup.MarginLayoutParams) c10605v3).rightMargin - iArr[1];
        int iMax = i11 - Math.max(0, i13);
        iArr[1] = Math.max(0, -i13);
        int iM719l = m719l(view, i12);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iM719l, iMax, view.getMeasuredHeight() + iM719l);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) c10605v3).leftMargin);
    }

    /* JADX INFO: renamed from: u */
    public final int m726u(View view, int i11, int i12, int i13, int i14, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i15 = marginLayoutParams.leftMargin - iArr[0];
        int i16 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i16) + Math.max(0, i15);
        iArr[0] = Math.max(0, -i15);
        iArr[1] = Math.max(0, -i16);
        view.measure(ViewGroup.getChildMeasureSpec(i11, getPaddingRight() + getPaddingLeft() + iMax + i12, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i13, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i14, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    /* JADX INFO: renamed from: v */
    public final void m727v(View view, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i12, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i13, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i14 >= 0) {
            if (mode != 0) {
                i14 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i14);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* JADX INFO: renamed from: w */
    public final void m728w() {
        int iM21080b = this.f1190R2;
        if (iM21080b == -1) {
            iM21080b = AbstractC11770j8.m21080b(getContext());
        }
        setPadding(0, iM21080b, 0, 0);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(AbstractC5200a.f24266j);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, 0);
        typedArrayObtainStyledAttributes.recycle();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = dimensionPixelSize + iM21080b;
        setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: x */
    public final void m729x(boolean z9) {
        if (this.f1196W2 == z9) {
            return;
        }
        this.f1196W2 = z9;
        C10616y c10616y = this.f1200d;
        if (c10616y != null) {
            if (!z9) {
                c10616y.setOnClickListener(null);
                this.f1200d.setClickable(false);
                if (this.f1192T2 != null) {
                    getViewTreeObserver().removeOnGlobalLayoutListener(this.f1192T2);
                    this.f1192T2 = null;
                    return;
                }
                return;
            }
            c10616y.setOnClickListener(this.f1195V2);
            this.f1200d.setClickable(true);
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver == null || this.f1192T2 != null) {
                return;
            }
            ViewTreeObserverOnGlobalLayoutListenerC3093a viewTreeObserverOnGlobalLayoutListenerC3093a = new ViewTreeObserverOnGlobalLayoutListenerC3093a(7, this);
            this.f1192T2 = viewTreeObserverOnGlobalLayoutListenerC3093a;
            viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC3093a);
        }
    }

    /* JADX INFO: renamed from: y */
    public final boolean m730y(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m731z() {
        C10551l c10551l;
        ActionMenuView actionMenuView = this.f1197a;
        return (actionMenuView == null || (c10551l = actionMenuView.f987o2) == null || !c10551l.m19830o()) ? false : true;
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C10605v3 c10605v3 = new C10605v3(context, attributeSet);
        c10605v3.f42353a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5200a.f24258b);
        c10605v3.f42353a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        c10605v3.f42354b = 0;
        return c10605v3;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m713d();
        }
        C10616y c10616y = this.f1176H;
        if (c10616y != null) {
            c10616y.setContentDescription(charSequence);
            AbstractC10497a4.m19792a(this.f1176H, charSequence);
            this.f1214s = charSequence;
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m713d();
            this.f1176H.setImageDrawable(drawable);
        } else {
            C10616y c10616y = this.f1176H;
            if (c10616y != null) {
                c10616y.setImageDrawable(this.f1202f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f1201e == null) {
                this.f1201e = new AppCompatImageView(getContext());
            }
            if (!m722q(this.f1201e)) {
                m712c(this.f1201e, true);
            }
        } else {
            AppCompatImageView appCompatImageView = this.f1201e;
            if (appCompatImageView != null && m722q(appCompatImageView)) {
                super.removeView(this.f1201e);
                this.f1222z2.remove(this.f1201e);
            }
        }
        AppCompatImageView appCompatImageView2 = this.f1201e;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f1201e == null) {
            this.f1201e = new AppCompatImageView(getContext());
        }
        AppCompatImageView appCompatImageView = this.f1201e;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m718i();
        }
        C10616y c10616y = this.f1200d;
        if (c10616y != null) {
            c10616y.setContentDescription(charSequence);
            AbstractC10497a4.m19792a(this.f1200d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m718i();
            if (!m722q(this.f1200d)) {
                m712c(this.f1200d, true);
            }
        } else {
            C10616y c10616y = this.f1200d;
            if (c10616y != null && m722q(c10616y)) {
                super.removeView(this.f1200d);
                this.f1222z2.remove(this.f1200d);
            }
        }
        C10616y c10616y2 = this.f1200d;
        if (c10616y2 != null) {
            c10616y2.setImageDrawable(drawable);
            this.f1189Q2 = drawable;
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            AppCompatTextView appCompatTextView = this.f1199c;
            if (appCompatTextView != null && m722q(appCompatTextView)) {
                super.removeView(this.f1199c);
                this.f1222z2.remove(this.f1199c);
            }
        } else {
            if (this.f1199c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context);
                this.f1199c = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.f1199c.setEllipsize(TextUtils.TruncateAt.END);
                this.f1199c.setTextDirection(5);
                int i11 = this.f1203h2;
                if (i11 != 0) {
                    this.f1199c.setTextAppearance(context, i11);
                }
                ColorStateList colorStateList = this.f1218v2;
                if (colorStateList != null) {
                    this.f1199c.setTextColor(colorStateList);
                }
                AppCompatTextView appCompatTextView3 = this.f1198b;
                if (appCompatTextView3 != null) {
                    this.f1199c.setAlpha(appCompatTextView3.getAlpha());
                }
            }
            if (!m722q(this.f1199c)) {
                m712c(this.f1199c, true);
            }
        }
        AppCompatTextView appCompatTextView4 = this.f1199c;
        if (appCompatTextView4 != null) {
            appCompatTextView4.setText(charSequence);
        }
        this.f1216t2 = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f1218v2 = colorStateList;
        AppCompatTextView appCompatTextView = this.f1199c;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            AppCompatTextView appCompatTextView = this.f1198b;
            if (appCompatTextView != null && m722q(appCompatTextView)) {
                super.removeView(this.f1198b);
                this.f1222z2.remove(this.f1198b);
            }
        } else {
            if (this.f1198b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context);
                this.f1198b = appCompatTextView2;
                appCompatTextView2.setTextDirection(5);
                this.f1198b.setSingleLine();
                this.f1198b.setEllipsize(TextUtils.TruncateAt.END);
                int i11 = this.f1194V1;
                if (i11 != 0) {
                    this.f1198b.setTextAppearance(context, i11);
                }
                ColorStateList colorStateList = this.f1217u2;
                if (colorStateList != null) {
                    this.f1198b.setTextColor(colorStateList);
                }
                this.f1198b.setAlpha(this.f1193U2);
            }
            if (!m722q(this.f1198b)) {
                m712c(this.f1198b, true);
            }
        }
        AppCompatTextView appCompatTextView3 = this.f1198b;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.f1215s2 = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f1217u2 = colorStateList;
        AppCompatTextView appCompatTextView = this.f1198b;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f1213r2 = 8388627;
        this.f1221y2 = new ArrayList();
        this.f1222z2 = new ArrayList();
        this.f1169A2 = new int[2];
        this.f1170B2 = new C0076d(new RunnableC10585r3(this, 1));
        this.f1171C2 = new ArrayList();
        this.f1173E2 = new C10590s3(this);
        this.f1186O2 = new RunnableC10548k1(3, this);
        this.f1190R2 = -1;
        this.f1191S2 = -1;
        this.f1193U2 = 1.0f;
        this.f1195V2 = null;
        this.f1196W2 = true;
        Context context2 = getContext();
        int[] iArr = AbstractC5200a.f24253B;
        C7238b c7238bM15540C = C7238b.m15540C(context2, attributeSet, iArr, i11);
        TypedArray typedArray = (TypedArray) c7238bM15540C.f30698c;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3892l0.m11302b(this, context, iArr, attributeSet, typedArray, i11, 0);
        TypedArray typedArray2 = (TypedArray) c7238bM15540C.f30698c;
        this.f1194V1 = typedArray2.getResourceId(29, 0);
        this.f1203h2 = typedArray2.getResourceId(20, 0);
        this.f1213r2 = typedArray2.getInteger(0, 8388627);
        this.f1204i2 = typedArray2.getInteger(3, 48);
        Drawable drawableM15566s = c7238bM15540C.m15566s(2);
        this.f1187P2 = typedArray2.getText(31);
        setBackground(drawableM15566s);
        this.f1191S2 = getResources().getConfiguration().densityDpi;
        setImportantForAccessibility(2);
        setClipChildren(false);
        setClipToPadding(false);
        int dimensionPixelOffset = typedArray2.getDimensionPixelOffset(23, 0);
        this.f1209n2 = dimensionPixelOffset;
        this.f1208m2 = dimensionPixelOffset;
        this.f1207l2 = dimensionPixelOffset;
        this.f1206k2 = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray2.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f1206k2 = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray2.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f1207l2 = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray2.getDimensionPixelOffset(27, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f1208m2 = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray2.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f1209n2 = dimensionPixelOffset5;
        }
        this.f1205j2 = typedArray2.getDimensionPixelSize(14, -1);
        int dimensionPixelOffset6 = typedArray2.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray2.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray2.getDimensionPixelSize(8, 0);
        int dimensionPixelSize2 = typedArray2.getDimensionPixelSize(9, 0);
        m714e();
        C10524f2 c10524f2 = this.f1210o2;
        c10524f2.f42056h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            c10524f2.f42053e = dimensionPixelSize;
            c10524f2.f42049a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            c10524f2.f42054f = dimensionPixelSize2;
            c10524f2.f42050b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            c10524f2.m19807a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f1211p2 = typedArray2.getDimensionPixelOffset(11, Integer.MIN_VALUE);
        this.f1212q2 = typedArray2.getDimensionPixelOffset(7, Integer.MIN_VALUE);
        this.f1202f = c7238bM15540C.m15566s(5);
        this.f1214s = typedArray2.getText(4);
        CharSequence text = typedArray2.getText(22);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray2.getText(19);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f1183M = getContext();
        setPopupTheme(typedArray2.getResourceId(18, 0));
        Drawable drawableM15566s2 = c7238bM15540C.m15566s(17);
        if (drawableM15566s2 != null) {
            setNavigationIcon(drawableM15566s2);
        }
        CharSequence text3 = typedArray2.getText(16);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableM15566s3 = c7238bM15540C.m15566s(12);
        if (drawableM15566s3 != null) {
            setLogo(drawableM15566s3);
        }
        CharSequence text4 = typedArray2.getText(13);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray2.hasValue(30)) {
            setTitleTextColor(c7238bM15540C.m15565r(30));
        }
        if (typedArray2.hasValue(21)) {
            setSubtitleTextColor(c7238bM15540C.m15565r(21));
        }
        if (typedArray2.hasValue(15)) {
            getMenuInflater().inflate(typedArray2.getResourceId(15, 0), getMenu());
        }
        c7238bM15540C.m15545F();
    }
}
