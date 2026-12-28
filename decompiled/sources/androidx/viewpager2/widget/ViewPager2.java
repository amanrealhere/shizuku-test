package androidx.viewpager2.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.OverScroller;
import android.widget.Scroller;
import androidx.recyclerview.widget.AbstractC0585b0;
import androidx.recyclerview.widget.AbstractC0589d0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import p005a4.RunnableC0090b;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p233j4.C6078q0;
import p257k3.AbstractC6317a;
import p334o2.C7783n;
import p367p5.C8154p0;
import p367p5.C8165v;
import p387q6.AbstractC8522a;
import p416r6.C8896b;
import p416r6.C8897c;
import p416r6.C8898d;
import p416r6.C8900f;
import p416r6.C8901g;
import p416r6.C8902h;
import p416r6.C8906l;
import p416r6.C8908n;
import p416r6.C8910p;
import p416r6.C8911q;
import p416r6.C8912r;
import p416r6.InterfaceC8909o;
import p453t3.EnumC9711a;
import p526wg.C11453e;
import p545x9.AbstractC11807m9;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: v2 */
    public static final PathInterpolator f3388v2 = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: H */
    public int f3389H;

    /* JADX INFO: renamed from: L */
    public Parcelable f3390L;

    /* JADX INFO: renamed from: M */
    public C8911q f3391M;

    /* JADX INFO: renamed from: Q */
    public C8910p f3392Q;

    /* JADX INFO: renamed from: V1 */
    public C8898d f3393V1;

    /* JADX INFO: renamed from: a */
    public final Rect f3394a;

    /* JADX INFO: renamed from: b */
    public final Rect f3395b;

    /* JADX INFO: renamed from: c */
    public final C8901g f3396c;

    /* JADX INFO: renamed from: d */
    public int f3397d;

    /* JADX INFO: renamed from: e */
    public boolean f3398e;

    /* JADX INFO: renamed from: f */
    public final C8900f f3399f;

    /* JADX INFO: renamed from: h2 */
    public C8901g f3400h2;

    /* JADX INFO: renamed from: i2 */
    public C7783n f3401i2;

    /* JADX INFO: renamed from: j2 */
    public C8896b f3402j2;

    /* JADX INFO: renamed from: k2 */
    public AbstractC0585b0 f3403k2;

    /* JADX INFO: renamed from: l2 */
    public boolean f3404l2;

    /* JADX INFO: renamed from: m2 */
    public boolean f3405m2;

    /* JADX INFO: renamed from: n2 */
    public int f3406n2;

    /* JADX INFO: renamed from: o2 */
    public C8908n f3407o2;

    /* JADX INFO: renamed from: p2 */
    public ValueAnimator f3408p2;

    /* JADX INFO: renamed from: q2 */
    public ValueAnimator f3409q2;

    /* JADX INFO: renamed from: r2 */
    public float f3410r2;

    /* JADX INFO: renamed from: s */
    public C8906l f3411s;

    /* JADX INFO: renamed from: s2 */
    public boolean f3412s2;

    /* JADX INFO: renamed from: t2 */
    public int f3413t2;

    /* JADX INFO: renamed from: u2 */
    public C8165v f3414u2;

    public ViewPager2(Context context) {
        super(context);
        this.f3394a = new Rect();
        this.f3395b = new Rect();
        this.f3396c = new C8901g();
        this.f3398e = false;
        this.f3399f = new C8900f(0, this);
        this.f3389H = -1;
        this.f3403k2 = null;
        this.f3404l2 = false;
        this.f3405m2 = true;
        this.f3406n2 = -1;
        this.f3410r2 = 1.0f;
        this.f3412s2 = false;
        this.f3413t2 = 0;
        m2125b(context, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m2124a(ViewPager2 viewPager2) {
        View viewMo2014b;
        C8910p c8910p = viewPager2.f3392Q;
        if (c8910p == null || (viewMo2014b = c8910p.mo2014b(viewPager2.f3411s)) == null) {
            return;
        }
        int iIndexOfChild = viewPager2.f3391M.indexOfChild(viewMo2014b);
        C8906l c8906l = viewPager2.f3411s;
        C8165v c8165v = viewPager2.f3414u2;
        if (c8165v == null || ((AbstractC0589d0) c8165v.f24413b) != c8906l) {
            viewPager2.f3414u2 = new C8165v(c8906l, 0);
        }
        C8165v c8165v2 = viewPager2.f3414u2;
        viewPager2.f3414u2 = c8165v2;
        int iMo12693j = c8165v2.mo12693j(viewMo2014b);
        View childAt = viewPager2.f3391M.getChildAt(iMo12693j < 0 ? iIndexOfChild + 1 : iIndexOfChild - 1);
        int i11 = iMo12693j < 0 ? iMo12693j * (-1) : iMo12693j;
        float width = ((((viewMo2014b.getWidth() - i11) / viewMo2014b.getWidth()) * 0.1f) + 0.9f) * viewPager2.f3410r2;
        float f11 = i11;
        float width2 = (((f11 / viewMo2014b.getWidth()) * 0.1f) + 0.9f) * viewPager2.f3410r2;
        float f12 = iMo12693j > 0 ? -4 : 4;
        float width3 = (f11 / viewMo2014b.getWidth()) * f12;
        float width4 = ((viewMo2014b.getWidth() - i11) / viewMo2014b.getWidth()) * f12;
        viewMo2014b.setScaleX(width);
        viewMo2014b.setScaleY(width);
        viewMo2014b.setRotationY(width3);
        if (childAt != null) {
            childAt.setScaleX(width2);
            childAt.setScaleY(width2);
            childAt.setRotationY(-width4);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2125b(Context context, AttributeSet attributeSet) {
        this.f3407o2 = new C8908n(this);
        C8911q c8911q = new C8911q(this, context);
        this.f3391M = c8911q;
        c8911q.setId(View.generateViewId());
        this.f3391M.setDescendantFocusability(SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH);
        C8906l c8906l = new C8906l(this);
        this.f3411s = c8906l;
        this.f3391M.setLayoutManager(c8906l);
        int i11 = 1;
        this.f3391M.setScrollingTouchSlop(1);
        int[] iArr = AbstractC8522a.f36101a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3892l0.m11302b(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        int i12 = 0;
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.f3391M.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            C8911q c8911q2 = this.f3391M;
            C8902h c8902h = new C8902h();
            if (c8911q2.f2854y2 == null) {
                c8911q2.f2854y2 = new ArrayList();
            }
            c8911q2.f2854y2.add(c8902h);
            C8898d c8898d = new C8898d(this);
            this.f3393V1 = c8898d;
            this.f3401i2 = new C7783n(c8898d);
            C8910p c8910p = new C8910p(this);
            this.f3392Q = c8910p;
            C8911q c8911q3 = this.f3391M;
            C8911q c8911q4 = c8910p.f3024a;
            if (c8911q4 != c8911q3) {
                C8154p0 c8154p0 = c8910p.f3025b;
                if (c8911q4 != null) {
                    ArrayList arrayList = c8911q4.f2768c3;
                    if (arrayList != null) {
                        arrayList.remove(c8154p0);
                    }
                    c8910p.f3024a.setOnFlingListener(null);
                }
                c8910p.f3024a = c8911q3;
                if (c8911q3 != null) {
                    if (c8911q3.getOnFlingListener() != null) {
                        throw new IllegalStateException("An instance of OnFlingListener already set.");
                    }
                    c8910p.f3024a.m1817i(c8154p0);
                    c8910p.f3024a.setOnFlingListener(c8910p);
                    new Scroller(c8910p.f3024a.getContext(), new DecelerateInterpolator());
                    new OverScroller(c8910p.f3024a.getContext());
                    c8910p.m2015c();
                }
            }
            this.f3391M.m1817i(this.f3393V1);
            this.f3391M.setOverScrollMode(getOverScrollMode());
            C8901g c8901g = new C8901g();
            this.f3400h2 = c8901g;
            this.f3393V1.f37068a = c8901g;
            C8901g c8901g2 = new C8901g(this, i12);
            C8901g c8901g3 = new C8901g(this, i11);
            ((ArrayList) c8901g.f37088b).add(c8901g2);
            ((ArrayList) this.f3400h2.f37088b).add(c8901g3);
            C8908n c8908n = this.f3407o2;
            C8911q c8911q5 = this.f3391M;
            c8908n.getClass();
            c8911q5.setImportantForAccessibility(2);
            c8908n.f37094c = new C8900f(i11, c8908n);
            ViewPager2 viewPager2 = c8908n.f37095d;
            if (viewPager2.getImportantForAccessibility() == 0) {
                viewPager2.setImportantForAccessibility(1);
            }
            ((ArrayList) this.f3400h2.f37088b).add(this.f3396c);
            C8896b c8896b = new C8896b(this.f3411s);
            this.f3402j2 = c8896b;
            ((ArrayList) this.f3400h2.f37088b).add(c8896b);
            C8911q c8911q6 = this.f3391M;
            attachViewToParent(c8911q6, 0, c8911q6.getLayoutParams());
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2126c() {
        if (this.f3402j2.f37064b == null) {
            return;
        }
        C8898d c8898d = this.f3393V1;
        c8898d.m18180f();
        C8897c c8897c = c8898d.f37074g;
        double d11 = ((double) c8897c.f37065a) + ((double) c8897c.f37066b);
        int i11 = (int) d11;
        float f11 = (float) (d11 - ((double) i11));
        this.f3402j2.mo14210b(i11, f11, Math.round(getPageSize() * f11));
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i11) {
        return this.f3391M.canScrollHorizontally(i11);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i11) {
        return this.f3391M.canScrollVertically(i11);
    }

    /* JADX INFO: renamed from: d */
    public final void m2127d() {
        RecyclerView.Adapter adapter;
        if (this.f3389H == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        if (this.f3390L != null) {
            this.f3390L = null;
        }
        int iMax = Math.max(0, Math.min(this.f3389H, adapter.getItemCount() - 1));
        this.f3397d = iMax;
        this.f3389H = -1;
        this.f3391M.m1775D0(iMax);
        this.f3407o2.m18181a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof C8912r) {
            int i11 = ((C8912r) parcelable).f37103a;
            sparseArray.put(this.f3391M.getId(), (Parcelable) sparseArray.get(i11));
            sparseArray.remove(i11);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m2127d();
    }

    /* JADX INFO: renamed from: e */
    public final String m2128e() {
        int iM1953N;
        View childAt = this.f3391M.getChildCount() > 0 ? this.f3391M.getChildAt(0) : null;
        StringBuilder sb2 = new StringBuilder("cur=");
        sb2.append(this.f3397d);
        sb2.append(" scrollState=");
        sb2.append(getScrollState());
        sb2.append(" vpW=");
        sb2.append(getWidth());
        sb2.append(" rvW=");
        sb2.append(this.f3391M.getWidth());
        sb2.append(" rvChildren=");
        sb2.append(this.f3391M.getChildCount());
        sb2.append(" first(pos=");
        if (childAt == null) {
            iM1953N = -1;
        } else {
            this.f3411s.getClass();
            iM1953N = AbstractC0589d0.m1953N(childAt);
        }
        sb2.append(iM1953N);
        sb2.append(",left=");
        sb2.append(childAt == null ? 0 : childAt.getLeft());
        sb2.append(",w=");
        return AbstractC6317a.m14169m(sb2, childAt != null ? childAt.getWidth() : 0, ")");
    }

    /* JADX INFO: renamed from: f */
    public final void m2129f(int i11, boolean z9) {
        Object obj = this.f3401i2.f32546a;
        m2130g(i11, z9);
    }

    /* JADX INFO: renamed from: g */
    public final void m2130g(int i11, boolean z9) {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            if (this.f3389H != -1) {
                this.f3389H = Math.max(i11, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i11, 0), adapter.getItemCount() - 1);
        int i12 = this.f3397d;
        if (iMin == i12 && this.f3393V1.f37073f == 0) {
            return;
        }
        if (iMin == i12 && z9) {
            return;
        }
        double d11 = i12;
        this.f3397d = iMin;
        this.f3407o2.m18181a();
        C8898d c8898d = this.f3393V1;
        if (c8898d.f37073f != 0) {
            c8898d.m18180f();
            C8897c c8897c = c8898d.f37074g;
            d11 = ((double) c8897c.f37065a) + ((double) c8897c.f37066b);
        }
        C8898d c8898d2 = this.f3393V1;
        c8898d2.getClass();
        c8898d2.f37072e = z9 ? 2 : 3;
        boolean z11 = c8898d2.f37076i != iMin;
        c8898d2.f37076i = iMin;
        c8898d2.m18178d(2);
        if (z11) {
            c8898d2.m18177c(iMin);
        }
        if (!z9) {
            this.f3391M.m1775D0(iMin);
            return;
        }
        double d12 = iMin;
        if (Math.abs(d12 - d11) <= 3.0d) {
            this.f3391M.m1790L0(iMin);
            return;
        }
        this.f3391M.m1775D0(d12 > d11 ? iMin - 3 : iMin + 3);
        C8911q c8911q = this.f3391M;
        c8911q.post(new RunnableC0090b(iMin, c8911q));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.f3407o2.getClass();
        this.f3407o2.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public RecyclerView.Adapter getAdapter() {
        return this.f3391M.getAdapter();
    }

    public int getCurrentItem() {
        return this.f3397d;
    }

    public int getItemDecorationCount() {
        return this.f3391M.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f3406n2;
    }

    public int getOrientation() {
        return this.f3411s.f2655p == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        C8911q c8911q = this.f3391M;
        if (getOrientation() == 0) {
            height = c8911q.getWidth() - c8911q.getPaddingLeft();
            paddingBottom = c8911q.getPaddingRight();
        } else {
            height = c8911q.getHeight() - c8911q.getPaddingTop();
            paddingBottom = c8911q.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f3393V1.f37073f;
    }

    /* JADX INFO: renamed from: h */
    public final void m2131h() {
        C8910p c8910p = this.f3392Q;
        if (c8910p == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewMo2014b = c8910p.mo2014b(this.f3411s);
        if (viewMo2014b == null) {
            return;
        }
        this.f3411s.getClass();
        int iM1953N = AbstractC0589d0.m1953N(viewMo2014b);
        if (iM1953N != this.f3397d && getScrollState() == 0) {
            AbstractC11807m9.m21114b("ViewPager2", EnumC9711a.VIEWPAGER2_SELECTION, new C11453e(this, iM1953N, 2));
            this.f3400h2.mo5073c(iM1953N);
        }
        this.f3398e = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC11807m9.m21115c();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int itemCount;
        int itemCount2;
        int itemCount3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = this.f3407o2.f37095d;
        if (viewPager2.getAdapter() == null) {
            itemCount = 0;
            itemCount2 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            itemCount = viewPager2.getAdapter().getItemCount();
            itemCount2 = 1;
        } else {
            itemCount2 = viewPager2.getAdapter().getItemCount();
            itemCount = 1;
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(itemCount, itemCount2, false, 0));
        RecyclerView.Adapter adapter = viewPager2.getAdapter();
        if (adapter == null || (itemCount3 = adapter.getItemCount()) == 0 || !viewPager2.f3405m2) {
            return;
        }
        if (viewPager2.f3397d > 0) {
            accessibilityNodeInfo.addAction(SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
        }
        if (viewPager2.f3397d < itemCount3 - 1) {
            accessibilityNodeInfo.addAction(SpenSettingSelectionInfo.FIND_TYPE_WEB);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        int measuredWidth = this.f3391M.getMeasuredWidth();
        int measuredHeight = this.f3391M.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f3394a;
        rect.left = paddingLeft;
        rect.right = (i13 - i11) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i14 - i12) - getPaddingBottom();
        Rect rect2 = this.f3395b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f3391M.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        EnumC9711a enumC9711a = EnumC9711a.VIEWPAGER2_LAYOUT;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            AbstractC11807m9.m21114b("ViewPager2", enumC9711a, new C6078q0(12, this));
        }
        if (this.f3398e) {
            m2131h();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        measureChild(this.f3391M, i11, i12);
        int measuredWidth = this.f3391M.getMeasuredWidth();
        int measuredHeight = this.f3391M.getMeasuredHeight();
        int measuredState = this.f3391M.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i11, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i12, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C8912r)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C8912r c8912r = (C8912r) parcelable;
        super.onRestoreInstanceState(c8912r.getSuperState());
        this.f3389H = c8912r.f37104b;
        this.f3390L = c8912r.f37105c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C8912r c8912r = new C8912r(super.onSaveInstanceState());
        c8912r.f37103a = this.f3391M.getId();
        int i11 = this.f3389H;
        if (i11 == -1) {
            i11 = this.f3397d;
        }
        c8912r.f37104b = i11;
        Parcelable parcelable = this.f3390L;
        if (parcelable != null) {
            c8912r.f37105c = parcelable;
            return c8912r;
        }
        this.f3391M.getAdapter();
        return c8912r;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        final ViewPager2 viewPager2;
        final int i15;
        final int i16;
        final int i17;
        final int i18;
        int measuredHeight;
        int paddingBottom;
        super.onSizeChanged(i11, i12, i13, i14);
        EnumC9711a enumC9711a = EnumC9711a.VIEWPAGER2_LAYOUT;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            viewPager2 = this;
            i15 = i11;
            i16 = i12;
            i17 = i13;
            i18 = i14;
            AbstractC11807m9.m21114b("ViewPager2", enumC9711a, new Function0() { // from class: r6.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    PathInterpolator pathInterpolator = ViewPager2.f3388v2;
                    ViewPager2 viewPager3 = this.f37080a;
                    viewPager3.getClass();
                    return "onSizeChanged " + i17 + "x" + i18 + " -> " + i15 + "x" + i16 + " " + viewPager3.m2128e();
                }
            });
        } else {
            viewPager2 = this;
            i15 = i11;
            i16 = i12;
            i17 = i13;
            i18 = i14;
        }
        if (viewPager2.getOrientation() == 0) {
            if (i15 == i17) {
                return;
            }
        } else if (i16 == i18) {
            return;
        }
        if (viewPager2.getScrollState() == 0) {
            viewPager2.f3411s.m1744m1(viewPager2.f3397d, 0);
            return;
        }
        C8898d c8898d = viewPager2.f3393V1;
        c8898d.m18180f();
        C8897c c8897c = c8898d.f37074g;
        double d11 = ((double) c8897c.f37065a) + ((double) c8897c.f37066b);
        if (d11 < 0.0d) {
            viewPager2.f3411s.mo1753z0(viewPager2.f3397d);
            return;
        }
        int i19 = (int) d11;
        double d12 = d11 - ((double) i19);
        C8911q c8911q = viewPager2.f3391M;
        if (viewPager2.getOrientation() == 0) {
            measuredHeight = c8911q.getMeasuredWidth() - c8911q.getPaddingLeft();
            paddingBottom = c8911q.getPaddingRight();
        } else {
            measuredHeight = c8911q.getMeasuredHeight() - c8911q.getPaddingTop();
            paddingBottom = c8911q.getPaddingBottom();
        }
        viewPager2.f3411s.m1744m1(i19, -((int) Math.round(d12 * ((double) (measuredHeight - paddingBottom)))));
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i11, Bundle bundle) {
        this.f3407o2.getClass();
        if (i11 != 8192 && i11 != 4096) {
            return super.performAccessibilityAction(i11, bundle);
        }
        C8908n c8908n = this.f3407o2;
        ViewPager2 viewPager2 = c8908n.f37095d;
        if (i11 != 8192 && i11 != 4096) {
            throw new IllegalStateException();
        }
        int currentItem = i11 == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        ViewPager2 viewPager3 = c8908n.f37095d;
        if (viewPager3.f3405m2) {
            viewPager3.m2130g(currentItem, true);
        }
        return true;
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.f3391M.getAdapter();
        C8908n c8908n = this.f3407o2;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(c8908n.f37094c);
        } else {
            c8908n.getClass();
        }
        C8900f c8900f = this.f3399f;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(c8900f);
        }
        this.f3391M.setAdapter(adapter);
        this.f3397d = 0;
        m2127d();
        C8908n c8908n2 = this.f3407o2;
        c8908n2.m18181a();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(c8908n2.f37094c);
        }
        if (adapter != null) {
            adapter.registerAdapterDataObserver(c8900f);
        }
    }

    public void setCurrentItem(int i11) {
        m2129f(i11, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i11) {
        super.setLayoutDirection(i11);
        this.f3407o2.m18181a();
    }

    public void setOffscreenPageLimit(int i11) {
        if (i11 < 1 && i11 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f3406n2 = i11;
        this.f3391M.requestLayout();
    }

    public void setOrientation(int i11) {
        this.f3411s.m1747n1(i11);
        this.f3407o2.m18181a();
    }

    @Override // android.view.View
    public void setOverScrollMode(int i11) {
        C8911q c8911q = this.f3391M;
        if (c8911q != null) {
            c8911q.setOverScrollMode(i11);
        }
        super.setOverScrollMode(i11);
    }

    public void setPageTransformer(InterfaceC8909o interfaceC8909o) {
        if (interfaceC8909o != null) {
            if (!this.f3404l2) {
                this.f3403k2 = this.f3391M.getItemAnimator();
                this.f3404l2 = true;
            }
            this.f3391M.setItemAnimator(null);
        } else if (this.f3404l2) {
            this.f3391M.setItemAnimator(this.f3403k2);
            this.f3403k2 = null;
            this.f3404l2 = false;
        }
        C8896b c8896b = this.f3402j2;
        if (interfaceC8909o == c8896b.f37064b) {
            return;
        }
        c8896b.f37064b = interfaceC8909o;
        m2126c();
    }

    public void setUserInputEnabled(boolean z9) {
        this.f3405m2 = z9;
        this.f3407o2.m18181a();
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3394a = new Rect();
        this.f3395b = new Rect();
        this.f3396c = new C8901g();
        this.f3398e = false;
        this.f3399f = new C8900f(0, this);
        this.f3389H = -1;
        this.f3403k2 = null;
        this.f3404l2 = false;
        this.f3405m2 = true;
        this.f3406n2 = -1;
        this.f3410r2 = 1.0f;
        this.f3412s2 = false;
        this.f3413t2 = 0;
        m2125b(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f3394a = new Rect();
        this.f3395b = new Rect();
        this.f3396c = new C8901g();
        this.f3398e = false;
        this.f3399f = new C8900f(0, this);
        this.f3389H = -1;
        this.f3403k2 = null;
        this.f3404l2 = false;
        this.f3405m2 = true;
        this.f3406n2 = -1;
        this.f3410r2 = 1.0f;
        this.f3412s2 = false;
        this.f3413t2 = 0;
        m2125b(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f3394a = new Rect();
        this.f3395b = new Rect();
        this.f3396c = new C8901g();
        this.f3398e = false;
        this.f3399f = new C8900f(0, this);
        this.f3389H = -1;
        this.f3403k2 = null;
        this.f3404l2 = false;
        this.f3405m2 = true;
        this.f3406n2 = -1;
        this.f3410r2 = 1.0f;
        this.f3412s2 = false;
        this.f3413t2 = 0;
        m2125b(context, attributeSet);
    }
}
