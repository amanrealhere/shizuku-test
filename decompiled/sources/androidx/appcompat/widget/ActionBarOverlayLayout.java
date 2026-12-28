package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.core.widget.C0333t;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.lvmmanager.utils.LvmCommonValues;
import java.util.WeakHashMap;
import p083d4.AbstractC3874f0;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p083d4.C3863b1;
import p083d4.C3890k1;
import p083d4.C3891l;
import p083d4.C3896m1;
import p083d4.InterfaceC3885j;
import p083d4.InterfaceC3888k;
import p228j.C5961r0;
import p301m3.C7141d;
import p449t.C9613k;
import p464u.AbstractC9955s;
import p464u.InterfaceC9958v;
import p464u.MenuC9947k;
import p491v.C10516e;
import p491v.C10521f;
import p491v.C10526g;
import p491v.C10551l;
import p491v.C10600u3;
import p491v.C10625z3;
import p491v.InterfaceC10500b1;
import p491v.InterfaceC10506c1;
import p491v.InterfaceC10510d;
import p491v.RunnableC10504c;
import p522w9.AbstractC11227oc;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC10500b1, InterfaceC3885j, InterfaceC3888k {

    /* JADX INFO: renamed from: A2 */
    public static final Rect f943A2 = new Rect();

    /* JADX INFO: renamed from: B2 */
    public static final int[] f944B2 = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: C2 */
    public static final C3896m1 f945C2;

    /* JADX INFO: renamed from: D2 */
    public static final Rect f946D2;

    /* JADX INFO: renamed from: H */
    public boolean f947H;

    /* JADX INFO: renamed from: L */
    public boolean f948L;

    /* JADX INFO: renamed from: M */
    public boolean f949M;

    /* JADX INFO: renamed from: Q */
    public int f950Q;

    /* JADX INFO: renamed from: V1 */
    public int f951V1;

    /* JADX INFO: renamed from: a */
    public int f952a;

    /* JADX INFO: renamed from: b */
    public int f953b;

    /* JADX INFO: renamed from: c */
    public ContentFrameLayout f954c;

    /* JADX INFO: renamed from: d */
    public ActionBarContainer f955d;

    /* JADX INFO: renamed from: e */
    public InterfaceC10506c1 f956e;

    /* JADX INFO: renamed from: f */
    public Drawable f957f;

    /* JADX INFO: renamed from: h2 */
    public final Rect f958h2;

    /* JADX INFO: renamed from: i2 */
    public final Rect f959i2;

    /* JADX INFO: renamed from: j2 */
    public final Rect f960j2;

    /* JADX INFO: renamed from: k2 */
    public final Rect f961k2;

    /* JADX INFO: renamed from: l2 */
    public final Rect f962l2;

    /* JADX INFO: renamed from: m2 */
    public boolean f963m2;

    /* JADX INFO: renamed from: n2 */
    public boolean f964n2;

    /* JADX INFO: renamed from: o2 */
    public C3896m1 f965o2;

    /* JADX INFO: renamed from: p2 */
    public C3896m1 f966p2;

    /* JADX INFO: renamed from: q2 */
    public C3896m1 f967q2;

    /* JADX INFO: renamed from: r2 */
    public C3896m1 f968r2;

    /* JADX INFO: renamed from: s */
    public boolean f969s;

    /* JADX INFO: renamed from: s2 */
    public InterfaceC10510d f970s2;

    /* JADX INFO: renamed from: t2 */
    public OverScroller f971t2;

    /* JADX INFO: renamed from: u2 */
    public ViewPropertyAnimator f972u2;

    /* JADX INFO: renamed from: v2 */
    public final C0333t f973v2;

    /* JADX INFO: renamed from: w2 */
    public final RunnableC10504c f974w2;

    /* JADX INFO: renamed from: x2 */
    public final RunnableC10504c f975x2;

    /* JADX INFO: renamed from: y2 */
    public final C3891l f976y2;

    /* JADX INFO: renamed from: z2 */
    public final C10521f f977z2;

    static {
        C3863b1 c3863b1 = new C3863b1();
        c3863b1.mo11250e(C7141d.m15477b(0, 1, 0, 1));
        f945C2 = c3863b1.mo11247b();
        f946D2 = new Rect();
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m643e(View view, Rect rect, boolean z9) {
        boolean z11;
        C10516e c10516e = (C10516e) view.getLayoutParams();
        int i11 = ((ViewGroup.MarginLayoutParams) c10516e).leftMargin;
        int i12 = rect.left;
        if (i11 != i12) {
            ((ViewGroup.MarginLayoutParams) c10516e).leftMargin = i12;
            z11 = true;
        } else {
            z11 = false;
        }
        int i13 = ((ViewGroup.MarginLayoutParams) c10516e).topMargin;
        int i14 = rect.top;
        if (i13 != i14) {
            ((ViewGroup.MarginLayoutParams) c10516e).topMargin = i14;
            z11 = true;
        }
        int i15 = ((ViewGroup.MarginLayoutParams) c10516e).rightMargin;
        int i16 = rect.right;
        if (i15 != i16) {
            ((ViewGroup.MarginLayoutParams) c10516e).rightMargin = i16;
            z11 = true;
        }
        if (z9) {
            int i17 = ((ViewGroup.MarginLayoutParams) c10516e).bottomMargin;
            int i18 = rect.bottom;
            if (i17 != i18) {
                ((ViewGroup.MarginLayoutParams) c10516e).bottomMargin = i18;
                return true;
            }
        }
        return z11;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m644g(Rect rect, View view) {
        if (view.getPaddingLeft() == rect.left && view.getPaddingTop() == rect.top && view.getPaddingRight() == rect.right) {
            return false;
        }
        view.setPadding(rect.left, rect.top, rect.right, view.getPaddingBottom());
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m645a() {
        removeCallbacks(this.f974w2);
        removeCallbacks(this.f975x2);
        ViewPropertyAnimator viewPropertyAnimator = this.f972u2;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m646b(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f944B2);
        this.f952a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f957f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f971t2 = new OverScroller(context);
    }

    /* JADX INFO: renamed from: c */
    public final void m647c(int i11) {
        m648d();
        if (i11 == 2) {
            ((C10625z3) this.f956e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i11 == 5) {
            ((C10625z3) this.f956e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i11 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C10516e;
    }

    /* JADX INFO: renamed from: d */
    public final void m648d() {
        InterfaceC10506c1 wrapper;
        if (this.f954c == null) {
            this.f954c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f955d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof InterfaceC10506c1) {
                wrapper = (InterfaceC10506c1) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f956e = wrapper;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f957f != null) {
            if (this.f955d.getVisibility() == 0) {
                translationY = (int) (this.f955d.getTranslationY() + this.f955d.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.f957f.setBounds(0, translationY, getWidth(), this.f957f.getIntrinsicHeight() + translationY);
            this.f957f.draw(canvas);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m649f(Menu menu, InterfaceC9958v interfaceC9958v) {
        AbstractC9955s abstractC9955s;
        m648d();
        C10625z3 c10625z3 = (C10625z3) this.f956e;
        Toolbar toolbar = c10625z3.f42434a;
        if (c10625z3.f42446m == null) {
            c10625z3.f42446m = new C10551l(toolbar.getContext());
        }
        C10551l c10551l = c10625z3.f42446m;
        c10551l.f42128e = interfaceC9958v;
        MenuC9947k menuC9947k = (MenuC9947k) menu;
        if (menuC9947k == null && toolbar.f1197a == null) {
            return;
        }
        toolbar.m717h();
        MenuC9947k menuC9947k2 = toolbar.f1197a.f983k2;
        if (menuC9947k2 == menuC9947k) {
            return;
        }
        if (menuC9947k2 != null) {
            menuC9947k2.m19233r(toolbar.f1175G2);
            menuC9947k2.m19233r(toolbar.f1177H2);
        }
        if (toolbar.f1177H2 == null) {
            toolbar.f1177H2 = new C10600u3(toolbar);
        }
        c10551l.f42131i2 = true;
        if (menuC9947k != null) {
            menuC9947k.m19225b(c10551l, toolbar.f1183M);
            menuC9947k.m19225b(toolbar.f1177H2, toolbar.f1183M);
        } else {
            c10551l.mo19221h(toolbar.f1183M, null);
            toolbar.f1177H2.mo19221h(toolbar.f1183M, null);
            c10551l.mo19198g();
            toolbar.f1177H2.mo19198g();
        }
        toolbar.f1197a.setPopupTheme(toolbar.f1188Q);
        toolbar.f1197a.setPresenter(c10551l);
        toolbar.f1175G2 = c10551l;
        C10526g c10526g = c10551l.f42133k2;
        if (c10526g != null && (abstractC9955s = c10526g.f40808i) != null) {
            abstractC9955s.mo19200l();
        }
        toolbar.m709A();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C10516e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C10516e(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f955d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C3891l c3891l = this.f976y2;
        return c3891l.f20456b | c3891l.f20455a;
    }

    public CharSequence getTitle() {
        m648d();
        return ((C10625z3) this.f956e).f42434a.getTitle();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        boolean zM643e;
        m648d();
        int windowSystemUiVisibility = getWindowSystemUiVisibility();
        boolean z9 = true;
        boolean z11 = (windowSystemUiVisibility & 256) != 0;
        boolean z12 = (windowSystemUiVisibility & LvmCommonValues.INPUT_MAJOR_LENGTH) != 0;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        C10521f c10521f = this.f977z2;
        C3896m1 c3896m1 = f945C2;
        Rect rect = this.f962l2;
        AbstractC3880h0.m11271a(c10521f, c3896m1, rect);
        boolean zEquals = rect.equals(f946D2);
        this.f963m2 = !zEquals;
        boolean z13 = zEquals || (z11 && z12);
        this.f964n2 = z13;
        InterfaceC10510d interfaceC10510d = this.f970s2;
        if (interfaceC10510d != null) {
            ((C5961r0) interfaceC10510d).f26769o = (z11 || z13) ? false : true;
        }
        C3896m1 c3896m1M11308f = C3896m1.m11308f(this, windowInsets);
        C3890k1 c3890k1 = c3896m1M11308f.f20458a;
        int iM11310b = c3896m1M11308f.m11310b();
        int iM11312d = c3896m1M11308f.m11312d();
        int iM11311c = c3896m1M11308f.m11311c();
        int iM11309a = c3896m1M11308f.m11309a();
        Rect rect2 = this.f961k2;
        rect2.set(iM11310b, iM11312d, iM11311c, iM11309a);
        ActionBarContainer actionBarContainer = this.f955d;
        boolean z14 = this.f964n2;
        Rect rect3 = f943A2;
        if (z14) {
            zM643e = m644g(rect2, actionBarContainer) | m643e(actionBarContainer, rect3, false);
        } else {
            zM643e = m643e(actionBarContainer, rect2, false) | m644g(rect3, actionBarContainer);
        }
        Rect rect4 = this.f958h2;
        AbstractC3880h0.m11271a(this, c3896m1M11308f, rect4);
        C3896m1 c3896m1Mo11270j = c3890k1.mo11270j(rect4.left, rect4.top, rect4.right, rect4.bottom);
        this.f965o2 = c3896m1Mo11270j;
        if (!this.f966p2.equals(c3896m1Mo11270j)) {
            this.f966p2 = this.f965o2;
            zM643e = true;
        }
        Rect rect5 = this.f959i2;
        if (rect5.equals(rect4)) {
            z9 = zM643e;
        } else {
            rect5.set(rect4);
        }
        if (z9) {
            requestLayout();
        }
        return c3890k1.mo11268a().f20458a.mo11263c().f20458a.mo11262b().m11313e();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m646b(getContext());
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3874f0.m11267b(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m645a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                C10516e c10516e = (C10516e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i16 = ((ViewGroup.MarginLayoutParams) c10516e).leftMargin + paddingLeft;
                int i17 = ((ViewGroup.MarginLayoutParams) c10516e).topMargin + paddingTop;
                childAt.layout(i16, i17, measuredWidth + i16, measuredHeight + i17);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        int measuredHeight;
        m648d();
        measureChildWithMargins(this.f955d, i11, 0, i12, 0);
        C10516e c10516e = (C10516e) this.f955d.getLayoutParams();
        int iMax = Math.max(0, this.f955d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c10516e).leftMargin + ((ViewGroup.MarginLayoutParams) c10516e).rightMargin);
        int iMax2 = Math.max(0, this.f955d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c10516e).topMargin + ((ViewGroup.MarginLayoutParams) c10516e).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f955d.getMeasuredState());
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        boolean z9 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z9) {
            measuredHeight = this.f952a;
            if (this.f964n2) {
                measuredHeight += this.f961k2.top;
            }
            if (this.f947H && this.f955d.getTabContainer() != null) {
                measuredHeight += this.f952a;
            }
        } else {
            measuredHeight = this.f955d.getVisibility() != 8 ? this.f955d.getMeasuredHeight() : 0;
        }
        Rect rect = this.f958h2;
        Rect rect2 = this.f960j2;
        rect2.set(rect);
        C3896m1 c3896m1 = this.f965o2;
        this.f967q2 = c3896m1;
        if (this.f969s || z9 || !this.f963m2) {
            C7141d c7141dM15477b = this.f964n2 ? C7141d.m15477b(c3896m1.m11310b(), Math.max(this.f967q2.m11312d(), measuredHeight), this.f967q2.m11311c(), Math.max(this.f967q2.m11309a(), 0)) : C7141d.m15477b(c3896m1.m11310b(), this.f967q2.m11312d() + measuredHeight, this.f967q2.m11311c(), this.f967q2.m11309a());
            C3863b1 c3863b1 = new C3863b1(this.f967q2);
            c3863b1.mo11250e(c7141dM15477b);
            this.f967q2 = c3863b1.mo11247b();
        } else {
            if (this.f964n2) {
                rect2.top = Math.max(rect2.top, measuredHeight);
                rect2.bottom = Math.max(rect2.bottom, 0);
            } else {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
            }
            this.f967q2 = this.f967q2.f20458a.mo11270j(0, measuredHeight, 0, 0);
        }
        m643e(this.f954c, rect2, true);
        if (!this.f968r2.equals(this.f967q2)) {
            C3896m1 c3896m2 = this.f967q2;
            this.f968r2 = c3896m2;
            AbstractC3898n0.m11316b(this.f954c, c3896m2);
        }
        measureChildWithMargins(this.f954c, i11, 0, i12, 0);
        C10516e c10516e2 = (C10516e) this.f954c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f954c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c10516e2).leftMargin + ((ViewGroup.MarginLayoutParams) c10516e2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f954c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c10516e2).topMargin + ((ViewGroup.MarginLayoutParams) c10516e2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f954c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i11, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i12, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f11, float f12, boolean z9) {
        if (!this.f948L || !z9) {
            return false;
        }
        this.f971t2.fling(0, 0, 0, (int) f12, 0, 0, Integer.MIN_VALUE, EnumC1814f0.EDITION_MAX_VALUE);
        if (this.f971t2.getFinalY() > this.f955d.getHeight()) {
            m645a();
            this.f975x2.run();
        } else {
            m645a();
            this.f974w2.run();
        }
        this.f949M = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f11, float f12) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i11, int i12, int[] iArr) {
    }

    @Override // p083d4.InterfaceC3888k
    public final void onNestedScroll(View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
        onNestedScroll(view, i11, i12, i13, i14, i15);
    }

    @Override // p083d4.InterfaceC3885j
    public final void onNestedScrollAccepted(View view, View view2, int i11, int i12) {
        if (i12 == 0) {
            onNestedScrollAccepted(view, view2, i11);
        }
    }

    @Override // p083d4.InterfaceC3885j
    public final boolean onStartNestedScroll(View view, View view2, int i11, int i12) {
        return i12 == 0 && onStartNestedScroll(view, view2, i11);
    }

    @Override // p083d4.InterfaceC3885j
    public final void onStopNestedScroll(View view, int i11) {
        if (i11 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i11) {
        super.onWindowSystemUiVisibilityChanged(i11);
        m648d();
        int i12 = this.f951V1 ^ i11;
        this.f951V1 = i11;
        boolean z9 = (i11 & 4) == 0;
        boolean z11 = (i11 & 256) != 0;
        InterfaceC10510d interfaceC10510d = this.f970s2;
        if (interfaceC10510d != null) {
            C5961r0 c5961r0 = (C5961r0) interfaceC10510d;
            c5961r0.f26769o = (z11 || this.f964n2) ? false : true;
            if (z9 || !z11) {
                if (c5961r0.f26770p) {
                    c5961r0.f26770p = false;
                    c5961r0.m13667v(true);
                }
            } else if (!c5961r0.f26770p) {
                c5961r0.f26770p = true;
                c5961r0.m13667v(true);
            }
        }
        if ((i12 & 256) == 0 || this.f970s2 == null) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3874f0.m11267b(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
        this.f953b = i11;
        InterfaceC10510d interfaceC10510d = this.f970s2;
        if (interfaceC10510d != null) {
            ((C5961r0) interfaceC10510d).f26768n = i11;
        }
    }

    public void setActionBarHideOffset(int i11) {
        m645a();
        this.f955d.setTranslationY(-Math.max(0, Math.min(i11, this.f955d.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC10510d interfaceC10510d) {
        this.f970s2 = interfaceC10510d;
        if (getWindowToken() != null) {
            ((C5961r0) this.f970s2).f26768n = this.f953b;
            int i11 = this.f951V1;
            if (i11 != 0) {
                onWindowSystemUiVisibilityChanged(i11);
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                AbstractC3874f0.m11267b(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z9) {
        this.f947H = z9;
    }

    public void setHideOnContentScrollEnabled(boolean z9) {
        if (z9 != this.f948L) {
            this.f948L = z9;
            if (z9) {
                return;
            }
            m645a();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i11) {
        m648d();
        C10625z3 c10625z3 = (C10625z3) this.f956e;
        c10625z3.f42437d = i11 != 0 ? AbstractC11227oc.m20516a(c10625z3.f42434a.getContext(), i11) : null;
        c10625z3.m19928c();
    }

    public void setLogo(int i11) {
        m648d();
        C10625z3 c10625z3 = (C10625z3) this.f956e;
        c10625z3.f42438e = i11 != 0 ? AbstractC11227oc.m20516a(c10625z3.f42434a.getContext(), i11) : null;
        c10625z3.m19928c();
    }

    public void setOverlayMode(boolean z9) {
        this.f969s = z9;
    }

    public void setShowingForActionMode(boolean z9) {
    }

    public void setUiOptions(int i11) {
    }

    @Override // p491v.InterfaceC10500b1
    public void setWindowCallback(Window.Callback callback) {
        m648d();
        ((C10625z3) this.f956e).f42444k = callback;
    }

    @Override // p491v.InterfaceC10500b1
    public void setWindowTitle(CharSequence charSequence) {
        m648d();
        C10625z3 c10625z3 = (C10625z3) this.f956e;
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

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f953b = 0;
        this.f958h2 = new Rect();
        this.f959i2 = new Rect();
        this.f960j2 = new Rect();
        this.f961k2 = new Rect();
        this.f962l2 = new Rect();
        this.f963m2 = true;
        this.f964n2 = false;
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        C3896m1 c3896m1 = C3896m1.f20457b;
        this.f965o2 = c3896m1;
        this.f966p2 = c3896m1;
        this.f967q2 = c3896m1;
        this.f968r2 = c3896m1;
        this.f973v2 = new C0333t(7, this);
        this.f974w2 = new RunnableC10504c(this, 0);
        this.f975x2 = new RunnableC10504c(this, 1);
        m646b(context);
        this.f976y2 = new C3891l();
        C10521f c10521f = new C10521f(context);
        c10521f.setWillNotDraw(true);
        this.f977z2 = c10521f;
        addView(c10521f);
    }

    @Override // p083d4.InterfaceC3885j
    public final void onNestedPreScroll(View view, int i11, int i12, int[] iArr, int i13) {
    }

    @Override // p083d4.InterfaceC3885j
    public final void onNestedScroll(View view, int i11, int i12, int i13, int i14, int i15) {
        if (i15 == 0) {
            onNestedScroll(view, i11, i12, i13, i14);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i11) {
        C5961r0 c5961r0;
        C9613k c9613k;
        this.f976y2.f20455a = i11;
        this.f950Q = getActionBarHideOffset();
        m645a();
        InterfaceC10510d interfaceC10510d = this.f970s2;
        if (interfaceC10510d == null || (c9613k = (c5961r0 = (C5961r0) interfaceC10510d).f26773s) == null) {
            return;
        }
        c9613k.m18731a();
        c5961r0.f26773s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i11) {
        if ((i11 & 2) == 0 || this.f955d.getVisibility() != 0) {
            return false;
        }
        return this.f948L;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f948L || this.f949M) {
            return;
        }
        if (this.f950Q <= this.f955d.getHeight()) {
            m645a();
            postDelayed(this.f974w2, 600L);
        } else {
            m645a();
            postDelayed(this.f975x2, 600L);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C10516e(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i11, int i12, int i13, int i14) {
        int i15 = this.f950Q + i12;
        this.f950Q = i15;
        setActionBarHideOffset(i15);
    }

    public void setIcon(Drawable drawable) {
        m648d();
        C10625z3 c10625z3 = (C10625z3) this.f956e;
        c10625z3.f42437d = drawable;
        c10625z3.m19928c();
    }
}
