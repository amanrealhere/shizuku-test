package androidx.coordinatorlayout.widget;

import a10.C0009b;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import aq.C0726b0;
import com.google.android.material.appbar.AppBarLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.motionphoto.utils.p066ex.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import p004a3.C0079g;
import p044c4.C1532c;
import p083d4.AbstractC3874f0;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p083d4.C3891l;
import p083d4.C3896m1;
import p083d4.InterfaceC3879h;
import p083d4.InterfaceC3885j;
import p083d4.InterfaceC3888k;
import p166g3.AbstractC5042a;
import p183h3.AbstractC5299c;
import p183h3.AbstractC5305i;
import p183h3.C5302f;
import p183h3.C5304h;
import p183h3.InterfaceC5297a;
import p183h3.InterfaceC5298b;
import p183h3.InterfaceC5300d;
import p183h3.ViewGroupOnHierarchyChangeListenerC5301e;
import p183h3.ViewTreeObserverOnPreDrawListenerC5303g;
import p600z.C12938f0;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC3885j, InterfaceC3888k {

    /* JADX INFO: renamed from: p2 */
    public static final String f1445p2;

    /* JADX INFO: renamed from: q2 */
    public static final Class[] f1446q2;

    /* JADX INFO: renamed from: r2 */
    public static final ThreadLocal f1447r2;

    /* JADX INFO: renamed from: s2 */
    public static final C0079g f1448s2;

    /* JADX INFO: renamed from: t2 */
    public static final C1532c f1449t2;

    /* JADX INFO: renamed from: H */
    public final int[] f1450H;

    /* JADX INFO: renamed from: L */
    public View f1451L;

    /* JADX INFO: renamed from: M */
    public View f1452M;

    /* JADX INFO: renamed from: Q */
    public View f1453Q;

    /* JADX INFO: renamed from: V1 */
    public boolean f1454V1;

    /* JADX INFO: renamed from: a */
    public final ArrayList f1455a;

    /* JADX INFO: renamed from: b */
    public final C0726b0 f1456b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f1457c;

    /* JADX INFO: renamed from: d */
    public final int[] f1458d;

    /* JADX INFO: renamed from: e */
    public final int[] f1459e;

    /* JADX INFO: renamed from: f */
    public boolean f1460f;

    /* JADX INFO: renamed from: h2 */
    public ViewTreeObserverOnPreDrawListenerC5303g f1461h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f1462i2;

    /* JADX INFO: renamed from: j2 */
    public C3896m1 f1463j2;

    /* JADX INFO: renamed from: k2 */
    public boolean f1464k2;

    /* JADX INFO: renamed from: l2 */
    public Drawable f1465l2;

    /* JADX INFO: renamed from: m2 */
    public ViewGroup.OnHierarchyChangeListener f1466m2;

    /* JADX INFO: renamed from: n2 */
    public C0009b f1467n2;

    /* JADX INFO: renamed from: o2 */
    public final C3891l f1468o2;

    /* JADX INFO: renamed from: s */
    public boolean f1469s;

    static {
        Package r1 = CoordinatorLayout.class.getPackage();
        f1445p2 = r1 != null ? r1.getName() : null;
        f1448s2 = new C0079g(9);
        f1446q2 = new Class[]{Context.class, AttributeSet.class};
        f1447r2 = new ThreadLocal();
        f1449t2 = new C1532c(12);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public static Rect m792a() {
        Rect rect = (Rect) f1449t2.mo252a();
        return rect == null ? new Rect() : rect;
    }

    /* JADX INFO: renamed from: f */
    public static void m793f(int i11, Rect rect, Rect rect2, C5302f c5302f, int i12, int i13) {
        int iWidth;
        int iHeight;
        int i14 = c5302f.f24554c;
        if (i14 == 0) {
            i14 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i14, i11);
        int i15 = c5302f.f24555d;
        if ((i15 & 7) == 0) {
            i15 |= 8388611;
        }
        if ((i15 & 112) == 0) {
            i15 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i15, i11);
        int i16 = absoluteGravity & 7;
        int i17 = absoluteGravity & 112;
        int i18 = absoluteGravity2 & 7;
        int i19 = absoluteGravity2 & 112;
        if (i18 != 1) {
            iWidth = i18 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i19 != 16) {
            iHeight = i19 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i16 == 1) {
            iWidth -= i12 / 2;
        } else if (i16 != 5) {
            iWidth -= i12;
        }
        if (i17 == 16) {
            iHeight -= i13 / 2;
        } else if (i17 != 80) {
            iHeight -= i13;
        }
        rect2.set(iWidth, iHeight, i12 + iWidth, i13 + iHeight);
    }

    private int getFullContentHeight() {
        int height = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            C5302f c5302f = (C5302f) childAt.getLayoutParams();
            height += childAt.getHeight() + ((ViewGroup.MarginLayoutParams) c5302f).topMargin + ((ViewGroup.MarginLayoutParams) c5302f).bottomMargin;
        }
        return height;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static C5302f m794h(View view) {
        C5302f c5302f = (C5302f) view.getLayoutParams();
        if (!c5302f.f24553b) {
            if (view instanceof InterfaceC5298b) {
                AbstractC5299c behavior = ((InterfaceC5298b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                c5302f.m12759b(behavior);
                c5302f.f24553b = true;
                return c5302f;
            }
            InterfaceC5300d interfaceC5300d = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                interfaceC5300d = (InterfaceC5300d) superclass.getAnnotation(InterfaceC5300d.class);
                if (interfaceC5300d != null) {
                    break;
                }
            }
            if (interfaceC5300d != null) {
                try {
                    c5302f.m12759b((AbstractC5299c) interfaceC5300d.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e2) {
                    Log.e("CoordinatorLayout", "Default behavior class " + interfaceC5300d.value().getName() + " could not be instantiated. Did you forget a default constructor?", e2);
                }
            }
            c5302f.f24553b = true;
        }
        return c5302f;
    }

    /* JADX INFO: renamed from: q */
    public static View m795q(ViewGroup viewGroup, float f11, float f12) {
        View viewM795q;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt.getVisibility() == 0) {
                float scrollX = (viewGroup.getScrollX() + f11) - childAt.getX();
                float scrollY = (viewGroup.getScrollY() + f12) - childAt.getY();
                if (scrollX >= 0.0f && scrollY >= 0.0f && scrollX < childAt.getWidth() && scrollY < childAt.getHeight()) {
                    if ((childAt instanceof ViewGroup) && (viewM795q = m795q((ViewGroup) childAt, scrollX, scrollY)) != null) {
                        return viewM795q;
                    }
                    if ((childAt instanceof InterfaceC3879h) && childAt.isNestedScrollingEnabled() && (childAt.canScrollVertically(-1) || childAt.canScrollVertically(1))) {
                        return childAt;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static void m796r(View view, int i11) {
        C5302f c5302f = (C5302f) view.getLayoutParams();
        int i12 = c5302f.f24560i;
        if (i12 != i11) {
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            view.offsetLeftAndRight(i11 - i12);
            c5302f.f24560i = i11;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m797s(View view, int i11) {
        C5302f c5302f = (C5302f) view.getLayoutParams();
        int i12 = c5302f.f24561j;
        if (i12 != i11) {
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            view.offsetTopAndBottom(i11 - i12);
            c5302f.f24561j = i11;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m798b(C5302f c5302f, Rect rect, int i11, int i12) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c5302f).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i11) - ((ViewGroup.MarginLayoutParams) c5302f).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c5302f).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i12) - ((ViewGroup.MarginLayoutParams) c5302f).bottomMargin));
        rect.set(iMax, iMax2, i11 + iMax, i12 + iMax2);
    }

    /* JADX INFO: renamed from: c */
    public final void m799c(View view, Rect rect, boolean z9) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z9) {
            m801e(rect, view);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C5302f) && super.checkLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: d */
    public final List m800d(View view) {
        C12938f0 c12938f0 = (C12938f0) this.f1456b.f3520c;
        int i11 = c12938f0.f47858c;
        ArrayList arrayList = null;
        for (int i12 = 0; i12 < i11; i12++) {
            ArrayList arrayList2 = (ArrayList) c12938f0.m22435i(i12);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c12938f0.m22432f(i12));
            }
        }
        return arrayList == null ? Collections.EMPTY_LIST : arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0087  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean z9;
        View viewM795q;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            AbstractC5299c abstractC5299c = ((C5302f) childAt.getLayoutParams()).f24552a;
            if (childAt instanceof InterfaceC5297a) {
                InterfaceC5297a interfaceC5297a = (InterfaceC5297a) childAt;
                boolean z11 = motionEvent.getToolType(0) == 3;
                if (this.f1454V1 != z11) {
                    this.f1454V1 = z11;
                    ((AppBarLayout) interfaceC5297a).f6870P2 = z11;
                }
                if (motionEvent.getAction() != 8) {
                    break;
                }
                if (this.f1453Q != null) {
                    float x2 = motionEvent.getX();
                    float y6 = motionEvent.getY();
                    View view = this.f1453Q;
                    if (!view.isAttachedToWindow() || !view.isShown()) {
                        z9 = false;
                        break;
                    }
                    ViewParent parent = view.getParent();
                    while (true) {
                        if (parent == null) {
                            z9 = false;
                            break;
                        }
                        if (parent == this) {
                            z9 = true;
                            break;
                        }
                        parent = parent.getParent();
                    }
                    if (z9) {
                        Rect rectM792a = m792a();
                        m801e(rectM792a, this.f1453Q);
                        boolean zContains = rectM792a.contains((int) x2, (int) y6);
                        rectM792a.setEmpty();
                        f1449t2.mo254c(rectM792a);
                        if (!zContains) {
                            viewM795q = m795q(this, x2, y6);
                            if (viewM795q == null || !z9) {
                                this.f1453Q = viewM795q;
                            }
                        }
                    } else {
                        viewM795q = m795q(this, x2, y6);
                        if (viewM795q == null) {
                            this.f1453Q = viewM795q;
                        } else {
                            this.f1453Q = viewM795q;
                        }
                    }
                }
                if (this.f1453Q == null) {
                    if (motionEvent.getAxisValue(9) >= 0.0f) {
                        if (motionEvent.getAxisValue(9) <= 0.0f) {
                            break;
                        }
                        AppBarLayout appBarLayout = (AppBarLayout) interfaceC5297a;
                        appBarLayout.setExpanded(!appBarLayout.m3621l());
                        break;
                    }
                    AppBarLayout appBarLayout2 = (AppBarLayout) interfaceC5297a;
                    if (!appBarLayout2.f6873R2) {
                        appBarLayout2.setExpanded(false);
                        break;
                    }
                    WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                    appBarLayout2.m3624o(appBarLayout2.isLaidOut());
                    break;
                }
                if (motionEvent.getAxisValue(9) >= 0.0f) {
                    if (motionEvent.getAxisValue(9) <= 0.0f || this.f1453Q.canScrollVertically(-1)) {
                        break;
                        break;
                    }
                    AppBarLayout appBarLayout3 = (AppBarLayout) interfaceC5297a;
                    if (appBarLayout3.m3621l()) {
                        appBarLayout3.setExpanded(false);
                        return true;
                    }
                    appBarLayout3.setExpanded(true);
                    return true;
                }
                AppBarLayout appBarLayout4 = (AppBarLayout) interfaceC5297a;
                if (!appBarLayout4.f6873R2) {
                    appBarLayout4.setExpanded(false);
                    break;
                }
                int i11 = appBarLayout4.f6872Q2.f22831b;
                if ((i11 & 1) == 0) {
                    if ((i11 & 2) == 0 || !appBarLayout4.m3617h()) {
                        break;
                        break;
                    }
                    WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
                    appBarLayout4.m3624o(appBarLayout4.isLaidOut());
                    return true;
                }
                appBarLayout4.setExpanded(false);
                return true;
            }
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j11) {
        AbstractC5299c abstractC5299c = ((C5302f) view.getLayoutParams()).f24552a;
        if (abstractC5299c != null) {
            abstractC5299c.getClass();
        }
        return super.drawChild(canvas, view, j11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1465l2;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m801e(Rect rect, View view) {
        ThreadLocal threadLocal = AbstractC5305i.f24571a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = AbstractC5305i.f24571a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        AbstractC5305i.m12760a(this, view, matrix);
        ThreadLocal threadLocal3 = AbstractC5305i.f24572b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    /* JADX INFO: renamed from: g */
    public final int m802g(int i11) {
        int[] iArr = this.f1450H;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i11);
            return 0;
        }
        if (i11 >= 0 && i11 < iArr.length) {
            return iArr[i11];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i11 + " out of range for " + this);
        return 0;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C5302f();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C5302f(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        m809o();
        return Collections.unmodifiableList(this.f1455a);
    }

    public final C3896m1 getLastWindowInsets() {
        return this.f1463j2;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C3891l c3891l = this.f1468o2;
        return c3891l.f20456b | c3891l.f20455a;
    }

    public Drawable getStatusBarBackground() {
        return this.f1465l2;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    /* JADX INFO: renamed from: i */
    public final boolean m803i(View view, int i11, int i12) {
        C1532c c1532c = f1449t2;
        Rect rectM792a = m792a();
        m801e(rectM792a, view);
        try {
            return rectM792a.contains(i11, i12);
        } finally {
            rectM792a.setEmpty();
            c1532c.mo254c(rectM792a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e4  */
    /* JADX INFO: renamed from: j */
    public final void m804j(int i11) {
        int i12;
        Rect rect;
        int i13;
        ArrayList arrayList;
        boolean zMo3659d;
        boolean z9;
        boolean z11;
        int width;
        int i14;
        int i15;
        int i16;
        int height;
        int i17;
        int i18;
        int i19;
        int i21;
        View view;
        C5302f c5302f;
        AbstractC5299c abstractC5299c;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList2 = this.f1455a;
        int size = arrayList2.size();
        Rect rectM792a = m792a();
        Rect rectM792a2 = m792a();
        Rect rectM792a3 = m792a();
        int i22 = 0;
        while (true) {
            C1532c c1532c = f1449t2;
            if (i22 >= size) {
                Rect rect2 = rectM792a3;
                rectM792a.setEmpty();
                c1532c.mo254c(rectM792a);
                rectM792a2.setEmpty();
                c1532c.mo254c(rectM792a2);
                rect2.setEmpty();
                c1532c.mo254c(rect2);
                return;
            }
            View view2 = (View) arrayList2.get(i22);
            C5302f c5302f2 = (C5302f) view2.getLayoutParams();
            if (i11 != 0 || view2.getVisibility() != 8) {
                int i23 = 0;
                while (i23 < i22) {
                    if (c5302f2.f24563l == ((View) arrayList2.get(i23))) {
                        C5302f c5302f3 = (C5302f) view2.getLayoutParams();
                        if (c5302f3.f24562k != null) {
                            Rect rectM792a4 = m792a();
                            Rect rectM792a5 = m792a();
                            C5302f c5302f4 = c5302f2;
                            Rect rectM792a6 = m792a();
                            m801e(rectM792a4, c5302f3.f24562k);
                            m799c(view2, rectM792a5, false);
                            int measuredWidth = view2.getMeasuredWidth();
                            View view3 = view2;
                            int measuredHeight = view3.getMeasuredHeight();
                            i21 = i23;
                            layoutDirection = layoutDirection;
                            c5302f = c5302f4;
                            view = view3;
                            m793f(layoutDirection, rectM792a4, rectM792a6, c5302f3, measuredWidth, measuredHeight);
                            boolean z12 = (rectM792a6.left == rectM792a5.left && rectM792a6.top == rectM792a5.top) ? false : true;
                            m798b(c5302f3, rectM792a6, measuredWidth, measuredHeight);
                            int i24 = rectM792a6.left - rectM792a5.left;
                            int i25 = rectM792a6.top - rectM792a5.top;
                            boolean zIsEmpty = rectM792a5.isEmpty();
                            if (!zIsEmpty && i24 != 0) {
                                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                                view.offsetLeftAndRight(i24);
                            }
                            if (!zIsEmpty && i25 != 0) {
                                WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
                                view.offsetTopAndBottom(i25);
                            }
                            if (z12 && (abstractC5299c = c5302f3.f24552a) != null) {
                                abstractC5299c.mo3659d(this, view, c5302f3.f24562k);
                            }
                            rectM792a4.setEmpty();
                            c1532c.mo254c(rectM792a4);
                            rectM792a5.setEmpty();
                            c1532c.mo254c(rectM792a5);
                            rectM792a6.setEmpty();
                            c1532c.mo254c(rectM792a6);
                        } else {
                            i21 = i23;
                            view = view2;
                            c5302f = c5302f2;
                        }
                    } else {
                        i21 = i23;
                        view = view2;
                        c5302f = c5302f2;
                    }
                    i23 = i21 + 1;
                    c5302f2 = c5302f;
                    view2 = view;
                    arrayList2 = arrayList2;
                    size = size;
                    i22 = i22;
                    rectM792a3 = rectM792a3;
                }
                ArrayList arrayList3 = arrayList2;
                int i26 = size;
                Rect rect3 = rectM792a3;
                i12 = i22;
                View view4 = view2;
                C5302f c5302f5 = c5302f2;
                m799c(view4, rectM792a2, true);
                if (c5302f5.f24558g != 0 && !rectM792a2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(c5302f5.f24558g, layoutDirection);
                    int i27 = absoluteGravity & 112;
                    if (i27 == 48) {
                        rectM792a.top = Math.max(rectM792a.top, rectM792a2.bottom);
                    } else if (i27 == 80) {
                        rectM792a.bottom = Math.max(rectM792a.bottom, getHeight() - rectM792a2.top);
                    }
                    int i28 = absoluteGravity & 7;
                    if (i28 == 3) {
                        rectM792a.left = Math.max(rectM792a.left, rectM792a2.right);
                    } else if (i28 == 5) {
                        rectM792a.right = Math.max(rectM792a.right, getWidth() - rectM792a2.left);
                    }
                }
                if (c5302f5.f24559h != 0 && view4.getVisibility() == 0 && view4.isLaidOut() && view4.getWidth() > 0 && view4.getHeight() > 0) {
                    C5302f c5302f6 = (C5302f) view4.getLayoutParams();
                    AbstractC5299c abstractC5299c2 = c5302f6.f24552a;
                    Rect rectM792a7 = m792a();
                    Rect rectM792a8 = m792a();
                    rectM792a8.set(view4.getLeft(), view4.getTop(), view4.getRight(), view4.getBottom());
                    if (abstractC5299c2 == null || !abstractC5299c2.mo3704a(view4)) {
                        rectM792a7.set(rectM792a8);
                    } else if (!rectM792a8.contains(rectM792a7)) {
                        throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectM792a7.toShortString() + " | Bounds:" + rectM792a8.toShortString());
                    }
                    rectM792a8.setEmpty();
                    c1532c.mo254c(rectM792a8);
                    if (rectM792a7.isEmpty()) {
                        rectM792a7.setEmpty();
                        c1532c.mo254c(rectM792a7);
                    } else {
                        int absoluteGravity2 = Gravity.getAbsoluteGravity(c5302f6.f24559h, layoutDirection);
                        if ((absoluteGravity2 & 48) != 48 || (i18 = (rectM792a7.top - ((ViewGroup.MarginLayoutParams) c5302f6).topMargin) - c5302f6.f24561j) >= (i19 = rectM792a.top)) {
                            z9 = false;
                        } else {
                            m797s(view4, i19 - i18);
                            z9 = true;
                        }
                        if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectM792a7.bottom) - ((ViewGroup.MarginLayoutParams) c5302f6).bottomMargin) + c5302f6.f24561j) < (i17 = rectM792a.bottom)) {
                            m797s(view4, height - i17);
                            z9 = true;
                        }
                        if (!z9) {
                            m797s(view4, 0);
                        }
                        if ((absoluteGravity2 & 3) != 3 || (i15 = (rectM792a7.left - ((ViewGroup.MarginLayoutParams) c5302f6).leftMargin) - c5302f6.f24560i) >= (i16 = rectM792a.left)) {
                            z11 = false;
                        } else {
                            m796r(view4, i16 - i15);
                            z11 = true;
                        }
                        if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - rectM792a7.right) - ((ViewGroup.MarginLayoutParams) c5302f6).rightMargin) + c5302f6.f24560i) < (i14 = rectM792a.right)) {
                            m796r(view4, width - i14);
                            z11 = true;
                        }
                        if (!z11) {
                            m796r(view4, 0);
                        }
                        rectM792a7.setEmpty();
                        c1532c.mo254c(rectM792a7);
                    }
                }
                if (i11 != 2) {
                    rect = rect3;
                    rect.set(((C5302f) view4.getLayoutParams()).f24567p);
                    if (rect.equals(rectM792a2)) {
                        arrayList = arrayList3;
                        i13 = i26;
                    } else {
                        ((C5302f) view4.getLayoutParams()).f24567p.set(rectM792a2);
                    }
                } else {
                    rect = rect3;
                }
                int i29 = i12 + 1;
                i13 = i26;
                while (true) {
                    arrayList = arrayList3;
                    if (i29 >= i13) {
                        break;
                    }
                    View view5 = (View) arrayList.get(i29);
                    C5302f c5302f7 = (C5302f) view5.getLayoutParams();
                    AbstractC5299c abstractC5299c3 = c5302f7.f24552a;
                    if (abstractC5299c3 != null && abstractC5299c3.mo3658b(this, view5, view4)) {
                        if (i11 == 0 && c5302f7.f24566o) {
                            c5302f7.f24566o = false;
                        } else {
                            if (i11 != 2) {
                                zMo3659d = abstractC5299c3.mo3659d(this, view5, view4);
                            } else {
                                abstractC5299c3.mo3660e(this, view4);
                                zMo3659d = true;
                            }
                            if (i11 == 1) {
                                c5302f7.f24566o = zMo3659d;
                            }
                        }
                    }
                    i29++;
                    arrayList3 = arrayList;
                }
            } else {
                arrayList = arrayList2;
                i13 = size;
                rect = rectM792a3;
                i12 = i22;
            }
            i22 = i12 + 1;
            rectM792a3 = rect;
            size = i13;
            arrayList2 = arrayList;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m805k(View view, int i11) {
        int i12;
        C5302f c5302f = (C5302f) view.getLayoutParams();
        View view2 = c5302f.f24562k;
        if (view2 == null && c5302f.f24557f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        C1532c c1532c = f1449t2;
        if (view2 != null) {
            Rect rectM792a = m792a();
            Rect rectM792a2 = m792a();
            try {
                m801e(rectM792a, view2);
                C5302f c5302f2 = (C5302f) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                m793f(i11, rectM792a, rectM792a2, c5302f2, measuredWidth, measuredHeight);
                m798b(c5302f2, rectM792a2, measuredWidth, measuredHeight);
                view.layout(rectM792a2.left, rectM792a2.top, rectM792a2.right, rectM792a2.bottom);
                return;
            } finally {
                rectM792a.setEmpty();
                c1532c.mo254c(rectM792a);
                rectM792a2.setEmpty();
                c1532c.mo254c(rectM792a2);
            }
        }
        int i13 = c5302f.f24556e;
        if (i13 < 0) {
            C5302f c5302f3 = (C5302f) view.getLayoutParams();
            Rect rectM792a3 = m792a();
            rectM792a3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c5302f3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c5302f3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c5302f3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c5302f3).bottomMargin);
            if (this.f1463j2 != null) {
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rectM792a3.left = this.f1463j2.m11310b() + rectM792a3.left;
                    rectM792a3.top = this.f1463j2.m11312d() + rectM792a3.top;
                    rectM792a3.right -= this.f1463j2.m11311c();
                    rectM792a3.bottom -= this.f1463j2.m11309a();
                }
            }
            Rect rectM792a4 = m792a();
            int i14 = c5302f3.f24554c;
            if ((i14 & 7) == 0) {
                i14 |= 8388611;
            }
            if ((i14 & 112) == 0) {
                i14 |= 48;
            }
            Gravity.apply(i14, view.getMeasuredWidth(), view.getMeasuredHeight(), rectM792a3, rectM792a4, i11);
            view.layout(rectM792a4.left, rectM792a4.top, rectM792a4.right, rectM792a4.bottom);
            rectM792a3.setEmpty();
            c1532c.mo254c(rectM792a3);
            rectM792a4.setEmpty();
            c1532c.mo254c(rectM792a4);
            return;
        }
        C5302f c5302f4 = (C5302f) view.getLayoutParams();
        int i15 = c5302f4.f24554c;
        if (i15 == 0) {
            i15 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i15, i11);
        int i16 = absoluteGravity & 7;
        int i17 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i11 == 1) {
            i13 = width - i13;
        }
        int iM802g = m802g(i13) - measuredWidth2;
        if (i16 == 1) {
            iM802g += measuredWidth2 / 2;
        } else if (i16 == 5) {
            iM802g += measuredWidth2;
        }
        if (i17 != 16) {
            i12 = i17 != 80 ? 0 : measuredHeight2;
        } else {
            i12 = measuredHeight2 / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c5302f4).leftMargin, Math.min(iM802g, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) c5302f4).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c5302f4).topMargin, Math.min(i12, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) c5302f4).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
    }

    /* JADX INFO: renamed from: l */
    public final void m806l(int i11, int i12, int i13, View view) {
        measureChildWithMargins(view, i11, i12, i13, 0);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m807m(AbstractC5299c abstractC5299c, View view, MotionEvent motionEvent, int i11) {
        if (i11 == 0) {
            return abstractC5299c.mo3678g(this, view, motionEvent);
        }
        if (i11 == 1) {
            return abstractC5299c.mo3654s(this, view, motionEvent);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: n */
    public final boolean m808n(MotionEvent motionEvent, int i11) {
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f1457c;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i12 = childCount - 1; i12 >= 0; i12--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i12) : i12));
        }
        C0079g c0079g = f1448s2;
        if (c0079g != null) {
            Collections.sort(arrayList, c0079g);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        boolean zM807m = false;
        for (int i13 = 0; i13 < size; i13++) {
            View view = (View) arrayList.get(i13);
            AbstractC5299c abstractC5299c = ((C5302f) view.getLayoutParams()).f24552a;
            if (zM807m && actionMasked != 0) {
                if (abstractC5299c != null) {
                    if (motionEventObtain == null) {
                        motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction(3);
                    }
                    m807m(abstractC5299c, view, motionEventObtain, i11);
                }
            } else if (!zM807m && abstractC5299c != null && (zM807m = m807m(abstractC5299c, view, motionEvent, i11))) {
                this.f1451L = view;
                if (actionMasked != 3 && actionMasked != 1) {
                    for (int i14 = 0; i14 < i13; i14++) {
                        View view2 = (View) arrayList.get(i14);
                        AbstractC5299c abstractC5299c2 = ((C5302f) view2.getLayoutParams()).f24552a;
                        if (abstractC5299c2 != null) {
                            if (motionEventObtain == null) {
                                motionEventObtain = MotionEvent.obtain(motionEvent);
                                motionEventObtain.setAction(3);
                            }
                            m807m(abstractC5299c2, view2, motionEventObtain, i11);
                        }
                    }
                }
            }
        }
        arrayList.clear();
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        return zM807m;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:38:0x0095
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: o */
    public final void m809o() {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.m809o():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m810p();
        if (this.f1462i2) {
            if (this.f1461h2 == null) {
                this.f1461h2 = new ViewTreeObserverOnPreDrawListenerC5303g(this, 0);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1461h2);
        }
        if (this.f1463j2 == null) {
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            if (getFitsSystemWindows()) {
                AbstractC3874f0.m11267b(this);
            }
        }
        this.f1469s = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m810p();
        if (this.f1462i2 && this.f1461h2 != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1461h2);
        }
        View view = this.f1452M;
        if (view != null) {
            this.f1453Q = view;
            onStopNestedScroll(view, 0);
        }
        this.f1469s = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f1464k2 || this.f1465l2 == null) {
            return;
        }
        C3896m1 c3896m1 = this.f1463j2;
        int iM11312d = c3896m1 != null ? c3896m1.m11312d() : 0;
        if (iM11312d > 0) {
            this.f1465l2.setBounds(0, 0, getWidth(), iM11312d);
            this.f1465l2.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                KeyEvent.Callback childAt = getChildAt(childCount);
                if (childAt instanceof InterfaceC5297a) {
                    InterfaceC5297a interfaceC5297a = (InterfaceC5297a) childAt;
                    boolean z9 = motionEvent.getToolType(0) == 3;
                    if (this.f1454V1 != z9) {
                        this.f1454V1 = z9;
                        ((AppBarLayout) interfaceC5297a).f6870P2 = z9;
                    }
                }
            }
            m810p();
        }
        boolean zM808n = m808n(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zM808n;
        }
        this.f1451L = null;
        m810p();
        return zM808n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        AbstractC5299c abstractC5299c;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.f1455a;
        int size = arrayList.size();
        for (int i15 = 0; i15 < size; i15++) {
            View view = (View) arrayList.get(i15);
            if (view.getVisibility() != 8 && ((abstractC5299c = ((C5302f) view.getLayoutParams()).f24552a) == null || !abstractC5299c.mo3645h(this, view, layoutDirection))) {
                m805k(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x012e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0136  */
    /* JADX WARN: Code duplicated, block: B:73:0x0161  */
    /* JADX WARN: Code duplicated, block: B:76:0x016b  */
    /* JADX WARN: Code duplicated, block: B:79:0x018a  */
    /* JADX WARN: Code duplicated, block: B:80:0x018d  */
    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        boolean z9;
        boolean z11;
        int i13;
        int i14;
        int i15;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        AbstractC5299c abstractC5299c;
        int i16;
        int i17;
        boolean z12;
        int i18;
        int i19;
        ArrayList arrayList;
        int i21;
        View view;
        int i22;
        boolean zMo3646i;
        int iMax;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.m809o();
        int childCount = coordinatorLayout.getChildCount();
        int i23 = 0;
        int i24 = 0;
        loop0: while (true) {
            if (i24 >= childCount) {
                z9 = false;
                break;
            }
            View childAt = coordinatorLayout.getChildAt(i24);
            C12938f0 c12938f0 = (C12938f0) coordinatorLayout.f1456b.f3520c;
            int i25 = c12938f0.f47858c;
            for (int i26 = 0; i26 < i25; i26++) {
                ArrayList arrayList2 = (ArrayList) c12938f0.m22435i(i26);
                if (arrayList2 != null && arrayList2.contains(childAt)) {
                    z9 = true;
                    break loop0;
                }
            }
            i24++;
        }
        if (z9 != coordinatorLayout.f1462i2) {
            if (z9) {
                if (coordinatorLayout.f1469s) {
                    if (coordinatorLayout.f1461h2 == null) {
                        coordinatorLayout.f1461h2 = new ViewTreeObserverOnPreDrawListenerC5303g(coordinatorLayout, i23);
                    }
                    coordinatorLayout.getViewTreeObserver().addOnPreDrawListener(coordinatorLayout.f1461h2);
                }
                coordinatorLayout.f1462i2 = true;
            } else {
                if (coordinatorLayout.f1469s && coordinatorLayout.f1461h2 != null) {
                    coordinatorLayout.getViewTreeObserver().removeOnPreDrawListener(coordinatorLayout.f1461h2);
                }
                coordinatorLayout.f1462i2 = false;
            }
        }
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        int layoutDirection = coordinatorLayout.getLayoutDirection();
        boolean z13 = layoutDirection == 1;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int i27 = paddingLeft + paddingRight;
        int i28 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        if (coordinatorLayout.f1463j2 != null) {
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            if (coordinatorLayout.getFitsSystemWindows()) {
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        ArrayList arrayList3 = coordinatorLayout.f1455a;
        int size3 = arrayList3.size();
        int i29 = 0;
        int iCombineMeasuredStates = 0;
        while (i29 < size3) {
            View view2 = (View) arrayList3.get(i29);
            int i31 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                arrayList = arrayList3;
                i14 = size3;
                i22 = i29;
                i16 = paddingLeft;
                suggestedMinimumWidth = i31;
                z12 = false;
                i18 = paddingRight;
            } else {
                C5302f c5302f = (C5302f) view2.getLayoutParams();
                int i32 = c5302f.f24556e;
                if (i32 < 0 || mode == 0) {
                    i13 = suggestedMinimumHeight;
                } else {
                    int iM802g = coordinatorLayout.m802g(i32);
                    int i33 = c5302f.f24554c;
                    if (i33 == 0) {
                        i33 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i33, layoutDirection) & 7;
                    i13 = suggestedMinimumHeight;
                    if ((absoluteGravity != 3 || z13) && !(absoluteGravity == 5 && z13)) {
                        if ((absoluteGravity == 5 && !z13) || (absoluteGravity == 3 && z13)) {
                            iMax = Math.max(0, iM802g - paddingLeft);
                        }
                        if (z11) {
                            WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
                            if (view2.getFitsSystemWindows()) {
                                iMakeMeasureSpec = i11;
                                iMakeMeasureSpec2 = i12;
                            } else {
                                int iM11311c = coordinatorLayout.f1463j2.m11311c() + coordinatorLayout.f1463j2.m11310b();
                                int iM11309a = coordinatorLayout.f1463j2.m11309a() + coordinatorLayout.f1463j2.m11312d();
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iM11311c, mode);
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iM11309a, mode2);
                            }
                        } else {
                            iMakeMeasureSpec = i11;
                            iMakeMeasureSpec2 = i12;
                        }
                        abstractC5299c = c5302f.f24552a;
                        if (abstractC5299c != null) {
                            z12 = false;
                            i16 = paddingLeft;
                            i17 = i31;
                            i18 = paddingRight;
                            i19 = i13;
                            arrayList = arrayList3;
                            int i34 = iMakeMeasureSpec;
                            i22 = i29;
                            int i35 = iMakeMeasureSpec2;
                            zMo3646i = abstractC5299c.mo3646i(this, view2, i34, i15, i35);
                            view = view2;
                            iMakeMeasureSpec = i34;
                            i21 = i35;
                            if (zMo3646i) {
                                coordinatorLayout = this;
                            }
                            int iMax2 = Math.max(i17, view.getMeasuredWidth() + i27 + ((ViewGroup.MarginLayoutParams) c5302f).leftMargin + ((ViewGroup.MarginLayoutParams) c5302f).rightMargin);
                            int iMax3 = Math.max(i19, view.getMeasuredHeight() + i28 + ((ViewGroup.MarginLayoutParams) c5302f).topMargin + ((ViewGroup.MarginLayoutParams) c5302f).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                            suggestedMinimumWidth = iMax2;
                            suggestedMinimumHeight = iMax3;
                        } else {
                            i16 = paddingLeft;
                            i17 = i31;
                            z12 = false;
                            i18 = paddingRight;
                            i19 = i13;
                            arrayList = arrayList3;
                            i21 = iMakeMeasureSpec2;
                            view = view2;
                            i22 = i29;
                        }
                        coordinatorLayout = this;
                        coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i15, i21, 0);
                        int iMax4 = Math.max(i17, view.getMeasuredWidth() + i27 + ((ViewGroup.MarginLayoutParams) c5302f).leftMargin + ((ViewGroup.MarginLayoutParams) c5302f).rightMargin);
                        int iMax5 = Math.max(i19, view.getMeasuredHeight() + i28 + ((ViewGroup.MarginLayoutParams) c5302f).topMargin + ((ViewGroup.MarginLayoutParams) c5302f).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax4;
                        suggestedMinimumHeight = iMax5;
                    } else {
                        iMax = Math.max(0, (size - paddingRight) - iM802g);
                    }
                    int i36 = size3;
                    i15 = iMax;
                    i14 = i36;
                    if (z11) {
                        WeakHashMap weakHashMap3 = AbstractC3898n0.f20462a;
                        if (view2.getFitsSystemWindows()) {
                            int iM11311c2 = coordinatorLayout.f1463j2.m11311c() + coordinatorLayout.f1463j2.m11310b();
                            int iM11309a2 = coordinatorLayout.f1463j2.m11309a() + coordinatorLayout.f1463j2.m11312d();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iM11311c2, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iM11309a2, mode2);
                        } else {
                            iMakeMeasureSpec = i11;
                            iMakeMeasureSpec2 = i12;
                        }
                    } else {
                        iMakeMeasureSpec = i11;
                        iMakeMeasureSpec2 = i12;
                    }
                    abstractC5299c = c5302f.f24552a;
                    if (abstractC5299c != null) {
                        z12 = false;
                        i16 = paddingLeft;
                        i17 = i31;
                        i18 = paddingRight;
                        i19 = i13;
                        arrayList = arrayList3;
                        int i37 = iMakeMeasureSpec;
                        i22 = i29;
                        int i38 = iMakeMeasureSpec2;
                        zMo3646i = abstractC5299c.mo3646i(this, view2, i37, i15, i38);
                        view = view2;
                        iMakeMeasureSpec = i37;
                        i21 = i38;
                        if (zMo3646i) {
                            coordinatorLayout = this;
                        }
                        int iMax6 = Math.max(i17, view.getMeasuredWidth() + i27 + ((ViewGroup.MarginLayoutParams) c5302f).leftMargin + ((ViewGroup.MarginLayoutParams) c5302f).rightMargin);
                        int iMax7 = Math.max(i19, view.getMeasuredHeight() + i28 + ((ViewGroup.MarginLayoutParams) c5302f).topMargin + ((ViewGroup.MarginLayoutParams) c5302f).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax6;
                        suggestedMinimumHeight = iMax7;
                    } else {
                        i16 = paddingLeft;
                        i17 = i31;
                        z12 = false;
                        i18 = paddingRight;
                        i19 = i13;
                        arrayList = arrayList3;
                        i21 = iMakeMeasureSpec2;
                        view = view2;
                        i22 = i29;
                    }
                    coordinatorLayout = this;
                    coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i15, i21, 0);
                    int iMax8 = Math.max(i17, view.getMeasuredWidth() + i27 + ((ViewGroup.MarginLayoutParams) c5302f).leftMargin + ((ViewGroup.MarginLayoutParams) c5302f).rightMargin);
                    int iMax9 = Math.max(i19, view.getMeasuredHeight() + i28 + ((ViewGroup.MarginLayoutParams) c5302f).topMargin + ((ViewGroup.MarginLayoutParams) c5302f).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax8;
                    suggestedMinimumHeight = iMax9;
                }
                i14 = size3;
                i15 = 0;
                if (z11) {
                    WeakHashMap weakHashMap4 = AbstractC3898n0.f20462a;
                    if (view2.getFitsSystemWindows()) {
                        int iM11311c3 = coordinatorLayout.f1463j2.m11311c() + coordinatorLayout.f1463j2.m11310b();
                        int iM11309a3 = coordinatorLayout.f1463j2.m11309a() + coordinatorLayout.f1463j2.m11312d();
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iM11311c3, mode);
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iM11309a3, mode2);
                    } else {
                        iMakeMeasureSpec = i11;
                        iMakeMeasureSpec2 = i12;
                    }
                } else {
                    iMakeMeasureSpec = i11;
                    iMakeMeasureSpec2 = i12;
                }
                abstractC5299c = c5302f.f24552a;
                if (abstractC5299c != null) {
                    z12 = false;
                    i16 = paddingLeft;
                    i17 = i31;
                    i18 = paddingRight;
                    i19 = i13;
                    arrayList = arrayList3;
                    int i39 = iMakeMeasureSpec;
                    i22 = i29;
                    int i310 = iMakeMeasureSpec2;
                    zMo3646i = abstractC5299c.mo3646i(this, view2, i39, i15, i310);
                    view = view2;
                    iMakeMeasureSpec = i39;
                    i21 = i310;
                    if (zMo3646i) {
                        coordinatorLayout = this;
                    }
                    int iMax10 = Math.max(i17, view.getMeasuredWidth() + i27 + ((ViewGroup.MarginLayoutParams) c5302f).leftMargin + ((ViewGroup.MarginLayoutParams) c5302f).rightMargin);
                    int iMax11 = Math.max(i19, view.getMeasuredHeight() + i28 + ((ViewGroup.MarginLayoutParams) c5302f).topMargin + ((ViewGroup.MarginLayoutParams) c5302f).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax10;
                    suggestedMinimumHeight = iMax11;
                } else {
                    i16 = paddingLeft;
                    i17 = i31;
                    z12 = false;
                    i18 = paddingRight;
                    i19 = i13;
                    arrayList = arrayList3;
                    i21 = iMakeMeasureSpec2;
                    view = view2;
                    i22 = i29;
                }
                coordinatorLayout = this;
                coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i15, i21, 0);
                int iMax12 = Math.max(i17, view.getMeasuredWidth() + i27 + ((ViewGroup.MarginLayoutParams) c5302f).leftMargin + ((ViewGroup.MarginLayoutParams) c5302f).rightMargin);
                int iMax13 = Math.max(i19, view.getMeasuredHeight() + i28 + ((ViewGroup.MarginLayoutParams) c5302f).topMargin + ((ViewGroup.MarginLayoutParams) c5302f).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                suggestedMinimumWidth = iMax12;
                suggestedMinimumHeight = iMax13;
            }
            i29 = i22 + 1;
            paddingLeft = i16;
            paddingRight = i18;
            size3 = i14;
            arrayList3 = arrayList;
        }
        int i41 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i11, (-16777216) & i41), View.resolveSizeAndState(suggestedMinimumHeight, i12, i41 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f11, float f12, boolean z9) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C5302f c5302f = (C5302f) childAt.getLayoutParams();
                if (c5302f.m12758a(0)) {
                    AbstractC5299c abstractC5299c = c5302f.f24552a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f11, float f12) {
        AbstractC5299c abstractC5299c;
        int childCount = getChildCount();
        boolean zMo3647j = false;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C5302f c5302f = (C5302f) childAt.getLayoutParams();
                if (c5302f.m12758a(0) && (abstractC5299c = c5302f.f24552a) != null) {
                    zMo3647j |= abstractC5299c.mo3647j(childAt, view, f11, f12);
                }
            }
        }
        return zMo3647j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i11, int i12, int[] iArr) {
        onNestedPreScroll(view, i11, i12, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i11, int i12, int i13, int i14) {
        onNestedScroll(view, i11, i12, i13, i14, 0);
    }

    @Override // p083d4.InterfaceC3885j
    public final void onNestedScrollAccepted(View view, View view2, int i11, int i12) {
        C3891l c3891l = this.f1468o2;
        if (i12 == 1) {
            c3891l.f20456b = i11;
        } else {
            c3891l.f20455a = i11;
        }
        this.f1452M = view2;
        this.f1453Q = view2;
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            ((C5302f) getChildAt(i13).getLayoutParams()).getClass();
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C5304h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C5304h c5304h = (C5304h) parcelable;
        super.onRestoreInstanceState(c5304h.f23778a);
        SparseArray sparseArray = c5304h.f24570c;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            int id2 = childAt.getId();
            AbstractC5299c abstractC5299c = m794h(childAt).f24552a;
            if (id2 != -1 && abstractC5299c != null && (parcelable2 = (Parcelable) sparseArray.get(id2)) != null) {
                abstractC5299c.mo3650o(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableMo3651p;
        C5304h c5304h = new C5304h(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            int id2 = childAt.getId();
            AbstractC5299c abstractC5299c = ((C5302f) childAt.getLayoutParams()).f24552a;
            if (id2 != -1 && abstractC5299c != null && (parcelableMo3651p = abstractC5299c.mo3651p(childAt)) != null) {
                sparseArray.append(id2, parcelableMo3651p);
            }
        }
        c5304h.f24570c = sparseArray;
        return c5304h;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i11) {
        return onStartNestedScroll(view, view2, i11, 0);
    }

    @Override // p083d4.InterfaceC3885j
    public final void onStopNestedScroll(View view, int i11) {
        C3891l c3891l = this.f1468o2;
        if (i11 == 1) {
            c3891l.f20456b = 0;
        } else {
            c3891l.f20455a = 0;
        }
        this.f1453Q = view;
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            C5302f c5302f = (C5302f) childAt.getLayoutParams();
            if (c5302f.m12758a(i11)) {
                AbstractC5299c abstractC5299c = c5302f.f24552a;
                if (abstractC5299c != null) {
                    abstractC5299c.mo3653r(this, childAt, view, i11);
                }
                if (i11 == 0) {
                    c5302f.f24564m = false;
                } else if (i11 == 1) {
                    c5302f.f24565n = false;
                }
                c5302f.f24566o = false;
            }
        }
        this.f1452M = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM808n;
        int actionMasked = motionEvent.getActionMasked();
        View view = this.f1451L;
        boolean z9 = false;
        if (view != null) {
            AbstractC5299c abstractC5299c = ((C5302f) view.getLayoutParams()).f24552a;
            zM808n = abstractC5299c != null ? abstractC5299c.mo3654s(this, this.f1451L, motionEvent) : false;
        } else {
            zM808n = m808n(motionEvent, 1);
            if (actionMasked != 0 && zM808n) {
                z9 = true;
            }
        }
        if (this.f1451L == null || actionMasked == 3) {
            zM808n |= super.onTouchEvent(motionEvent);
        } else if (z9) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            super.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return zM808n;
        }
        this.f1451L = null;
        m810p();
        return zM808n;
    }

    /* JADX INFO: renamed from: p */
    public final void m810p() {
        View view = this.f1451L;
        if (view != null) {
            AbstractC5299c abstractC5299c = ((C5302f) view.getLayoutParams()).f24552a;
            if (abstractC5299c != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                abstractC5299c.mo3654s(this, this.f1451L, motionEventObtain);
                motionEventObtain.recycle();
            }
            this.f1451L = null;
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            ((C5302f) getChildAt(i11).getLayoutParams()).getClass();
        }
        this.f1460f = false;
    }

    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z9, int i11) {
        if (i11 == 3) {
            return false;
        }
        return requestChildRectangleOnScreen(view, rect, z9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z9) {
        super.requestDisallowInterceptTouchEvent(z9);
        if (!z9 || this.f1460f) {
            return;
        }
        if (this.f1451L == null) {
            int childCount = getChildCount();
            MotionEvent motionEventObtain = null;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                AbstractC5299c abstractC5299c = ((C5302f) childAt.getLayoutParams()).f24552a;
                if (abstractC5299c != null) {
                    if (motionEventObtain == null) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    abstractC5299c.mo3678g(this, childAt, motionEventObtain);
                }
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
        }
        m810p();
        this.f1460f = true;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z9) {
        super.setFitsSystemWindows(z9);
        m811t();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f1466m2 = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f1465l2;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f1465l2 = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f1465l2.setState(getDrawableState());
                }
                this.f1465l2.setLayoutDirection(getLayoutDirection());
                this.f1465l2.setVisible(getVisibility() == 0, false);
                this.f1465l2.setCallback(this);
            }
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i11) {
        setStatusBarBackground(new ColorDrawable(i11));
    }

    public void setStatusBarBackgroundResource(int i11) {
        setStatusBarBackground(i11 != 0 ? getContext().getDrawable(i11) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        boolean z9 = i11 == 0;
        Drawable drawable = this.f1465l2;
        if (drawable == null || drawable.isVisible() == z9) {
            return;
        }
        this.f1465l2.setVisible(z9, false);
    }

    /* JADX INFO: renamed from: t */
    public final void m811t() {
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        if (!getFitsSystemWindows()) {
            AbstractC3880h0.m11279i(this, null);
            return;
        }
        if (this.f1467n2 == null) {
            this.f1467n2 = new C0009b(15, this);
        }
        AbstractC3880h0.m11279i(this, this.f1467n2);
        setSystemUiVisibility(Constants.XMP_RESERVED_SIZE);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1465l2;
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.coordinatorLayoutStyle);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C5302f) {
            return new C5302f((C5302f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C5302f((ViewGroup.MarginLayoutParams) layoutParams) : new C5302f(layoutParams);
    }

    @Override // p083d4.InterfaceC3885j
    public final void onNestedPreScroll(View view, int i11, int i12, int[] iArr, int i13) {
        AbstractC5299c abstractC5299c;
        int childCount = getChildCount();
        boolean z9 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                C5302f c5302f = (C5302f) childAt.getLayoutParams();
                if (c5302f.m12758a(i13) && (abstractC5299c = c5302f.f24552a) != null) {
                    int[] iArr2 = this.f1458d;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC5299c.mo3648k(this, childAt, view, i11, i12, iArr2, i13);
                    iMax = i11 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i12 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z9 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z9) {
            m804j(1);
        }
    }

    @Override // p083d4.InterfaceC3885j
    public final void onNestedScroll(View view, int i11, int i12, int i13, int i14, int i15) {
        onNestedScroll(view, i11, i12, i13, i14, 0, this.f1459e);
    }

    @Override // p083d4.InterfaceC3885j
    public final boolean onStartNestedScroll(View view, View view2, int i11, int i12) {
        int childCount = getChildCount();
        boolean z9 = false;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                C5302f c5302f = (C5302f) childAt.getLayoutParams();
                AbstractC5299c abstractC5299c = c5302f.f24552a;
                if (abstractC5299c != null) {
                    boolean zMo3652q = abstractC5299c.mo3652q(this, childAt, view, view2, i11, i12);
                    z9 |= zMo3652q;
                    if (i12 == 0) {
                        c5302f.f24564m = zMo3652q;
                    } else if (i12 == 1) {
                        c5302f.f24565n = zMo3652q;
                    }
                } else if (i12 == 0) {
                    c5302f.f24564m = false;
                } else if (i12 == 1) {
                    c5302f.f24565n = false;
                }
            }
        }
        return z9;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z9) {
        AbstractC5299c abstractC5299c = ((C5302f) view.getLayoutParams()).f24552a;
        if (abstractC5299c == null || !abstractC5299c.mo3661n(this, view, rect, z9)) {
            return super.requestChildRectangleOnScreen(view, rect, z9);
        }
        return true;
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes;
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i11);
        this.f1455a = new ArrayList();
        this.f1456b = new C0726b0(7);
        this.f1457c = new ArrayList();
        this.f1458d = new int[2];
        this.f1459e = new int[2];
        this.f1468o2 = new C3891l();
        int[] iArr = AbstractC5042a.f23753a;
        if (i11 == 0) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, R.style.Widget_Support_CoordinatorLayout);
        } else {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i11, 0);
        }
        TypedArray typedArray = typedArrayObtainStyledAttributes;
        if (i11 == 0) {
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            coordinatorLayout = this;
            context2 = context;
            AbstractC3892l0.m11302b(coordinatorLayout, context2, iArr, attributeSet, typedArray, 0, R.style.Widget_Support_CoordinatorLayout);
        } else {
            coordinatorLayout = this;
            context2 = context;
            WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
            AbstractC3892l0.m11302b(coordinatorLayout, context2, iArr, attributeSet, typedArray, i11, 0);
        }
        int resourceId = typedArray.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            coordinatorLayout.f1450H = intArray;
            float f11 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i12 = 0; i12 < length; i12++) {
                int[] iArr2 = coordinatorLayout.f1450H;
                iArr2[i12] = (int) (iArr2[i12] * f11);
            }
        }
        coordinatorLayout.f1465l2 = typedArray.getDrawable(1);
        typedArray.recycle();
        coordinatorLayout.m811t();
        super.setOnHierarchyChangeListener(new ViewGroupOnHierarchyChangeListenerC5301e(coordinatorLayout));
        if (coordinatorLayout.getImportantForAccessibility() == 0) {
            coordinatorLayout.setImportantForAccessibility(1);
        }
    }

    @Override // p083d4.InterfaceC3888k
    public final void onNestedScroll(View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
        AbstractC5299c abstractC5299c;
        int iMin;
        int iMin2;
        int childCount = getChildCount();
        boolean z9 = false;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                C5302f c5302f = (C5302f) childAt.getLayoutParams();
                if (c5302f.m12758a(i15) && (abstractC5299c = c5302f.f24552a) != null) {
                    int[] iArr2 = this.f1458d;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC5299c.mo3649m(this, childAt, view, i11, i12, i13, i14, i15, iArr2);
                    if (i13 > 0) {
                        iMin = Math.max(i16, iArr2[0]);
                    } else {
                        iMin = Math.min(i16, iArr2[0]);
                    }
                    i16 = iMin;
                    if (i14 > 0) {
                        iMin2 = Math.max(i17, iArr2[1]);
                    } else {
                        iMin2 = Math.min(i17, iArr2[1]);
                    }
                    i17 = iMin2;
                    z9 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i16;
        iArr[1] = iArr[1] + i17;
        if (z9) {
            m804j(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i11) {
        onNestedScrollAccepted(view, view2, i11, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }
}
