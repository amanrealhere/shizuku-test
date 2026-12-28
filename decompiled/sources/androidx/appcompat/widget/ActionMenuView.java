package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.smartcapture.R;
import java.util.WeakHashMap;
import p027b4.C0998f;
import p083d4.AbstractC3898n0;
import p179h.AbstractC5200a;
import p263kd.C6359a;
import p414r3.InterfaceC8834a;
import p464u.C9949m;
import p464u.InterfaceC9945i;
import p464u.InterfaceC9946j;
import p464u.InterfaceC9958v;
import p464u.InterfaceC9961y;
import p464u.MenuC9947k;
import p474u9.AbstractC10177l0;
import p491v.AbstractC10578q1;
import p491v.C10505c0;
import p491v.C10526g;
import p491v.C10541j;
import p491v.C10551l;
import p491v.C10561n;
import p491v.C10573p1;
import p491v.InterfaceC10556m;
import p491v.InterfaceC10566o;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends AbstractC10578q1 implements InterfaceC9946j, InterfaceC9961y, InterfaceC8834a {

    /* JADX INFO: renamed from: A2 */
    public int f978A2;

    /* JADX INFO: renamed from: B2 */
    public int f979B2;

    /* JADX INFO: renamed from: C2 */
    public final String f980C2;

    /* JADX INFO: renamed from: D2 */
    public int f981D2;

    /* JADX INFO: renamed from: E2 */
    public int f982E2;

    /* JADX INFO: renamed from: k2 */
    public MenuC9947k f983k2;

    /* JADX INFO: renamed from: l2 */
    public Context f984l2;

    /* JADX INFO: renamed from: m2 */
    public int f985m2;

    /* JADX INFO: renamed from: n2 */
    public boolean f986n2;

    /* JADX INFO: renamed from: o2 */
    public C10551l f987o2;

    /* JADX INFO: renamed from: p2 */
    public C0998f f988p2;

    /* JADX INFO: renamed from: q2 */
    public InterfaceC9945i f989q2;

    /* JADX INFO: renamed from: r2 */
    public boolean f990r2;

    /* JADX INFO: renamed from: s2 */
    public int f991s2;

    /* JADX INFO: renamed from: t2 */
    public final int f992t2;

    /* JADX INFO: renamed from: u2 */
    public final int f993u2;

    /* JADX INFO: renamed from: v2 */
    public InterfaceC10566o f994v2;

    /* JADX INFO: renamed from: w2 */
    public int f995w2;

    /* JADX INFO: renamed from: x2 */
    public int f996x2;

    /* JADX INFO: renamed from: y2 */
    public int f997y2;

    /* JADX INFO: renamed from: z2 */
    public int f998z2;

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: n */
    public static C10561n m650n() {
        C10561n c10561n = new C10561n(-2, -2);
        c10561n.f42180a = false;
        ((LinearLayout.LayoutParams) c10561n).gravity = 16;
        return c10561n;
    }

    /* JADX INFO: renamed from: o */
    public static C10561n m651o(ViewGroup.LayoutParams layoutParams) {
        C10561n c10561n;
        if (layoutParams == null) {
            return m650n();
        }
        if (layoutParams instanceof C10561n) {
            C10561n c10561n2 = (C10561n) layoutParams;
            c10561n = new C10561n(c10561n2);
            c10561n.f42180a = c10561n2.f42180a;
        } else {
            c10561n = new C10561n(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c10561n).gravity <= 0) {
            ((LinearLayout.LayoutParams) c10561n).gravity = 16;
        }
        return c10561n;
    }

    @Override // p464u.InterfaceC9961y
    /* JADX INFO: renamed from: a */
    public final void mo629a(MenuC9947k menuC9947k) {
        this.f983k2 = menuC9947k;
    }

    @Override // p464u.InterfaceC9946j
    /* JADX INFO: renamed from: b */
    public final boolean mo630b(C9949m c9949m) {
        MenuC9947k menuC9947k = this.f983k2;
        if (menuC9947k != null) {
            return menuC9947k.m19232q(c9949m, null, 0);
        }
        return false;
    }

    @Override // p414r3.InterfaceC8834a
    /* JADX INFO: renamed from: c */
    public final void mo652c(int i11, int i12, boolean z9, float f11) {
        this.f981D2 = z9 ? i12 : i11;
        this.f982E2 = i12;
        m661r(f11, i11);
    }

    @Override // p491v.AbstractC10578q1, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C10561n;
    }

    @Override // p414r3.InterfaceC8834a
    /* JADX INFO: renamed from: d */
    public final void mo653d(float f11, int i11) {
        m661r(f11, i11);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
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

    @Override // p414r3.InterfaceC8834a
    /* JADX INFO: renamed from: e */
    public final void mo654e(float f11, int i11) {
        m661r(f11, i11);
    }

    @Override // p414r3.InterfaceC8834a
    /* JADX INFO: renamed from: g */
    public final void mo655g() {
        this.f981D2 = 0;
        this.f982E2 = 0;
        setAlpha(1.0f);
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            getChildAt(i11).setTranslationX(0.0f);
        }
    }

    @Override // p491v.AbstractC10578q1, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m650n();
    }

    @Override // p491v.AbstractC10578q1, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m651o(layoutParams);
    }

    public Menu getMenu() {
        if (this.f983k2 == null) {
            Context context = getContext();
            MenuC9947k menuC9947k = new MenuC9947k(context);
            this.f983k2 = menuC9947k;
            C10505c0 c10505c0 = new C10505c0();
            c10505c0.f42025a = this;
            menuC9947k.f40736e = c10505c0;
            C10551l c10551l = new C10551l(context);
            this.f987o2 = c10551l;
            c10551l.f42121X = true;
            c10551l.f42122Y = true;
            InterfaceC9958v c6359a = this.f988p2;
            if (c6359a == null) {
                c6359a = new C6359a(19);
            }
            c10551l.f42128e = c6359a;
            this.f983k2.m19225b(c10551l, this.f984l2);
            C10551l c10551l2 = this.f987o2;
            c10551l2.f42116H = this;
            this.f983k2 = c10551l2.f42126c;
        }
        return this.f983k2;
    }

    public String getOverflowBadgeText() {
        return this.f980C2;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C10551l c10551l = this.f987o2;
        if (c10551l.f42138p2) {
            return null;
        }
        C10541j c10541j = c10551l.f42117L;
        if (c10541j != null) {
            return ((AppCompatImageView) c10541j.f42081c).getDrawable();
        }
        if (c10551l.f42119Q) {
            return c10551l.f42118M;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f985m2;
    }

    public int getSumOfDigitsInBadges() {
        if (this.f983k2 == null) {
            return 0;
        }
        for (int i11 = 0; i11 < this.f983k2.f40737f.size(); i11++) {
            ((C9949m) this.f983k2.getItem(i11)).isVisible();
        }
        return 0;
    }

    @Override // p414r3.InterfaceC8834a
    public View getView() {
        return this;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // p491v.AbstractC10578q1
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ C10573p1 generateDefaultLayoutParams() {
        return m650n();
    }

    @Override // p491v.AbstractC10578q1
    /* JADX INFO: renamed from: k */
    public final C10573p1 generateLayoutParams(AttributeSet attributeSet) {
        return new C10561n(getContext(), attributeSet);
    }

    @Override // p491v.AbstractC10578q1
    /* JADX INFO: renamed from: l */
    public final /* bridge */ /* synthetic */ C10573p1 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m651o(layoutParams);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C10551l c10551l = this.f987o2;
        if (c10551l != null) {
            c10551l.m19828l();
            this.f987o2.mo19198g();
            if (this.f987o2.m19827k()) {
                this.f987o2.m19826j();
                this.f987o2.m19830o();
            }
        }
        m662s();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C10551l c10551l = this.f987o2;
        if (c10551l != null) {
            c10551l.m19826j();
            C10526g c10526g = c10551l.f42134l2;
            if (c10526g == null || !c10526g.m19246b()) {
                return;
            }
            c10526g.f40808i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C10551l c10551l = this.f987o2;
        if (c10551l == null || !c10551l.m19829m()) {
            return super.onHoverEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        C10551l c10551l = this.f987o2;
        if (c10551l == null || !c10551l.m19829m()) {
            return super.onInterceptHoverEvent(motionEvent);
        }
        return true;
    }

    @Override // p491v.AbstractC10578q1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        int width;
        int paddingLeft;
        if (!this.f990r2) {
            super.onLayout(z9, i11, i12, i13, i14);
            return;
        }
        int childCount = getChildCount();
        int i15 = (i14 - i12) / 2;
        int dividerWidth = getDividerWidth();
        int i16 = i13 - i11;
        int paddingRight = (i16 - getPaddingRight()) - getPaddingLeft();
        boolean z11 = getLayoutDirection() == 1;
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt = getChildAt(i19);
            if (childAt.getVisibility() != 8) {
                C10561n c10561n = (C10561n) childAt.getLayoutParams();
                if (c10561n.f42180a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m659p(i19)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z11) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c10561n).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c10561n).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i21 = i15 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i21, width, measuredHeight + i21);
                    paddingRight -= measuredWidth;
                    i17 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c10561n).leftMargin) + ((LinearLayout.LayoutParams) c10561n).rightMargin;
                    m659p(i19);
                    i18++;
                }
            }
        }
        if (childCount == 1 && i17 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i22 = (i16 / 2) - (measuredWidth2 / 2);
            int i23 = i15 - (measuredHeight2 / 2);
            childAt2.layout(i22, i23, measuredWidth2 + i22, measuredHeight2 + i23);
            return;
        }
        int i24 = i18 - (i17 ^ 1);
        int iMax = Math.max(0, i24 > 0 ? paddingRight / i24 : 0);
        if (z11) {
            int width2 = getWidth() - getPaddingRight();
            for (int i25 = 0; i25 < childCount; i25++) {
                View childAt3 = getChildAt(i25);
                C10561n c10561n2 = (C10561n) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c10561n2.f42180a) {
                    int i26 = width2 - ((LinearLayout.LayoutParams) c10561n2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i27 = i15 - (measuredHeight3 / 2);
                    childAt3.layout(i26 - measuredWidth3, i27, i26, measuredHeight3 + i27);
                    width2 = i26 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c10561n2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i28 = 0; i28 < childCount; i28++) {
            View childAt4 = getChildAt(i28);
            C10561n c10561n3 = (C10561n) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c10561n3.f42180a) {
                int i29 = paddingLeft2 + ((LinearLayout.LayoutParams) c10561n3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i31 = i15 - (measuredHeight4 / 2);
                childAt4.layout(i29, i31, i29 + measuredWidth4, measuredHeight4 + i31);
                paddingLeft2 = AbstractC10177l0.m19460z(measuredWidth4, ((LinearLayout.LayoutParams) c10561n3).rightMargin, iMax, i29);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v39 */
    @Override // p491v.AbstractC10578q1, android.view.View
    public final void onMeasure(int i11, int i12) {
        int i13;
        int i14;
        ?? r11;
        int i15;
        int i16;
        MenuC9947k menuC9947k;
        boolean z9 = this.f990r2;
        boolean z11 = View.MeasureSpec.getMode(i11) == 1073741824;
        this.f990r2 = z11;
        if (z9 != z11) {
            this.f991s2 = 0;
        }
        int size = View.MeasureSpec.getSize(i11);
        if (this.f990r2 && (menuC9947k = this.f983k2) != null && size != this.f991s2) {
            this.f991s2 = size;
            menuC9947k.m19231p(true);
        }
        int childCount = getChildCount();
        if (!this.f990r2 || childCount <= 0) {
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt = getChildAt(i17);
                C10561n c10561n = (C10561n) childAt.getLayoutParams();
                ((LinearLayout.LayoutParams) c10561n).rightMargin = 0;
                ((LinearLayout.LayoutParams) c10561n).leftMargin = 0;
                if (childAt instanceof ActionMenuItemView) {
                    ActionMenuItemView actionMenuItemView = (ActionMenuItemView) childAt;
                    int i18 = this.f995w2;
                    int i19 = this.f996x2;
                    int i21 = childCount - 1;
                    if (i17 == i21 && actionMenuItemView.m624d() && !c10561n.f42180a) {
                        i19 = this.f978A2;
                    }
                    WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                    childAt.setPaddingRelative(i18, 0, i19, 0);
                    if (i17 == i21) {
                        if (!actionMenuItemView.m624d()) {
                            actionMenuItemView.setIsLastItem(true);
                        }
                        childAt.setLayoutParams(c10561n);
                    } else if (i17 < i21 && !actionMenuItemView.m624d()) {
                        actionMenuItemView.setIsLastItem(false);
                    }
                } else if (c10561n.f42180a) {
                    if (childAt instanceof C10541j) {
                        ViewGroup viewGroup = (ViewGroup) childAt;
                        viewGroup.getChildAt(0).setPaddingRelative(this.f997y2, 0, this.f998z2, 0);
                        viewGroup.getChildAt(0).setMinimumWidth(this.f979B2);
                    } else {
                        int i22 = this.f997y2;
                        int i23 = this.f998z2;
                        WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
                        childAt.setPaddingRelative(i22, 0, i23, 0);
                        childAt.setMinimumWidth(this.f979B2);
                    }
                }
            }
            super.onMeasure(i11, i12);
            return;
        }
        int mode = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i11);
        int size3 = View.MeasureSpec.getSize(i12);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i12, paddingBottom, -2);
        int i24 = size2 - paddingRight;
        int i25 = this.f992t2;
        int i26 = i24 / i25;
        int i27 = i24 % i25;
        if (i26 == 0) {
            setMeasuredDimension(i24, 0);
            return;
        }
        int i28 = (i27 / i26) + i25;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i29 = 0;
        int iMax2 = 0;
        int i31 = 0;
        boolean z12 = false;
        int i32 = 0;
        long j11 = 0;
        while (true) {
            i13 = this.f993u2;
            if (i31 >= childCount2) {
                break;
            }
            View childAt2 = getChildAt(i31);
            int i33 = size3;
            int i34 = paddingBottom;
            if (childAt2.getVisibility() == 8) {
                i15 = i28;
            } else {
                boolean z13 = childAt2 instanceof ActionMenuItemView;
                i29++;
                if (z13) {
                    childAt2.setPadding(i13, 0, i13, 0);
                }
                C10561n c10561n2 = (C10561n) childAt2.getLayoutParams();
                c10561n2.f42185f = false;
                c10561n2.f42182c = 0;
                c10561n2.f42181b = 0;
                c10561n2.f42183d = false;
                ((LinearLayout.LayoutParams) c10561n2).leftMargin = 0;
                ((LinearLayout.LayoutParams) c10561n2).rightMargin = 0;
                c10561n2.f42184e = z13 && ((ActionMenuItemView) childAt2).m624d();
                int i35 = c10561n2.f42180a ? 1 : i26;
                C10561n c10561n3 = (C10561n) childAt2.getLayoutParams();
                int i36 = i26;
                i15 = i28;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i34, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView2 = z13 ? (ActionMenuItemView) childAt2 : null;
                boolean z14 = actionMenuItemView2 != null && actionMenuItemView2.m624d();
                boolean z15 = z14;
                if (i35 <= 0 || (z14 && i35 < 2)) {
                    i16 = 0;
                } else {
                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i15 * i35, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt2.getMeasuredWidth();
                    i16 = measuredWidth / i15;
                    if (measuredWidth % i15 != 0) {
                        i16++;
                    }
                    if (z15 && i16 < 2) {
                        i16 = 2;
                    }
                }
                c10561n3.f42183d = !c10561n3.f42180a && z15;
                c10561n3.f42181b = i16;
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i16 * i15, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i16);
                if (c10561n2.f42183d) {
                    i32++;
                }
                if (c10561n2.f42180a) {
                    z12 = true;
                }
                i26 = i36 - i16;
                iMax = Math.max(iMax, childAt2.getMeasuredHeight());
                if (i16 == 1) {
                    j11 |= (long) (1 << i31);
                }
            }
            i31++;
            size3 = i33;
            paddingBottom = i34;
            i28 = i15;
        }
        int i37 = size3;
        int i38 = i26;
        int i39 = i28;
        boolean z16 = z12 && i29 == 2;
        int i41 = i38;
        boolean z17 = false;
        while (true) {
            if (i32 <= 0 || i41 <= 0) {
                i14 = iMax;
                break;
            }
            int i42 = EnumC1814f0.EDITION_MAX_VALUE;
            long j12 = 0;
            int i43 = 0;
            int i44 = 0;
            while (i44 < childCount2) {
                int i45 = iMax;
                C10561n c10561n4 = (C10561n) getChildAt(i44).getLayoutParams();
                boolean z18 = z16;
                if (c10561n4.f42183d) {
                    int i46 = c10561n4.f42181b;
                    if (i46 < i42) {
                        j12 = 1 << i44;
                        i42 = i46;
                        i43 = 1;
                    } else if (i46 == i42) {
                        j12 |= 1 << i44;
                        i43++;
                    }
                }
                i44++;
                z16 = z18;
                iMax = i45;
            }
            i14 = iMax;
            boolean z19 = z16;
            j11 |= j12;
            if (i43 > i41) {
                break;
            }
            int i47 = i42 + 1;
            int i48 = 0;
            while (i48 < childCount2) {
                View childAt3 = getChildAt(i48);
                C10561n c10561n5 = (C10561n) childAt3.getLayoutParams();
                boolean z21 = z12;
                long j13 = 1 << i48;
                if ((j12 & j13) != 0) {
                    if (z19 && c10561n5.f42184e) {
                        r11 = 1;
                        r11 = 1;
                        if (i41 == 1) {
                            childAt3.setPadding(i13 + i39, 0, i13, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    c10561n5.f42181b += r11;
                    c10561n5.f42185f = r11;
                    i41--;
                } else if (c10561n5.f42181b == i47) {
                    j11 |= j13;
                }
                i48++;
                z12 = z21;
            }
            z16 = z19;
            iMax = i14;
            z17 = true;
        }
        boolean z22 = !z12 && i29 == 1;
        if (i41 > 0 && j11 != 0 && (i41 < i29 - 1 || z22 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j11);
            if (!z22) {
                if ((j11 & 1) != 0 && !((C10561n) getChildAt(0).getLayoutParams()).f42184e) {
                    fBitCount -= 0.5f;
                }
                int i49 = childCount2 - 1;
                if ((j11 & ((long) (1 << i49))) != 0 && !((C10561n) getChildAt(i49).getLayoutParams()).f42184e) {
                    fBitCount -= 0.5f;
                }
            }
            int i51 = fBitCount > 0.0f ? (int) ((i41 * i39) / fBitCount) : 0;
            boolean z23 = z17;
            for (int i52 = 0; i52 < childCount2; i52++) {
                if ((j11 & ((long) (1 << i52))) != 0) {
                    View childAt4 = getChildAt(i52);
                    C10561n c10561n6 = (C10561n) childAt4.getLayoutParams();
                    if (childAt4 instanceof ActionMenuItemView) {
                        c10561n6.f42182c = i51;
                        c10561n6.f42185f = true;
                        if (i52 == 0 && !c10561n6.f42184e) {
                            ((LinearLayout.LayoutParams) c10561n6).leftMargin = (-i51) / 2;
                        }
                    } else if (c10561n6.f42180a) {
                        c10561n6.f42182c = i51;
                        c10561n6.f42185f = true;
                        ((LinearLayout.LayoutParams) c10561n6).rightMargin = (-i51) / 2;
                    } else {
                        if (i52 != 0) {
                            ((LinearLayout.LayoutParams) c10561n6).leftMargin = i51 / 2;
                        }
                        if (i52 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) c10561n6).rightMargin = i51 / 2;
                        }
                    }
                    z23 = true;
                }
            }
            z17 = z23;
        }
        if (z17) {
            for (int i53 = 0; i53 < childCount2; i53++) {
                View childAt5 = getChildAt(i53);
                C10561n c10561n7 = (C10561n) childAt5.getLayoutParams();
                if (c10561n7.f42185f) {
                    childAt5.measure(View.MeasureSpec.makeMeasureSpec((c10561n7.f42181b * i39) + c10561n7.f42182c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i24, mode != 1073741824 ? i14 : i37);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m659p(int i11) {
        boolean zMo621a = false;
        if (i11 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i11 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i11);
        if (i11 < getChildCount() && (childAt instanceof InterfaceC10556m)) {
            zMo621a = ((InterfaceC10556m) childAt).mo621a();
        }
        return (i11 <= 0 || !(childAt2 instanceof InterfaceC10556m)) ? zMo621a : ((InterfaceC10556m) childAt2).mo622b() | zMo621a;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m660q() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if (((C10561n) getChildAt(i11).getLayoutParams()).f42180a) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public final void m661r(float f11, int i11) {
        int childCount = getChildCount();
        if (childCount <= 0 || this.f981D2 <= 0 || this.f982E2 <= 0) {
            return;
        }
        setAlpha(f11);
        if (childCount == 1) {
            View childAt = getChildAt(0);
            if (childAt != null) {
                childAt.setTranslationX(0.0f);
                return;
            }
            return;
        }
        int i12 = childCount - 1;
        float f12 = (i11 - this.f981D2) / i12;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt2 = getChildAt(i13);
            if (childAt2 != null) {
                childAt2.setTranslationX((i13 - i12) * f12);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m662s() {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC5200a.f24254C, R.attr.actionOverflowButtonStyle, 0);
        this.f979B2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f995w2 = getResources().getDimensionPixelSize(R.dimen.sesl_action_button_side_padding);
        this.f996x2 = getResources().getDimensionPixelSize(R.dimen.sesl_action_button_side_padding);
        this.f997y2 = getResources().getDimensionPixelSize(R.dimen.sesl_action_bar_overflow_padding_start);
        this.f998z2 = getResources().getDimensionPixelSize(R.dimen.sesl_action_bar_overflow_padding_end);
        this.f978A2 = getResources().getDimensionPixelSize(R.dimen.sesl_action_button_last_text_end_padding);
    }

    public void setExpandedActionViewsExclusive(boolean z9) {
        this.f987o2.f42131i2 = z9;
    }

    public void setOnMenuItemClickListener(InterfaceC10566o interfaceC10566o) {
        this.f994v2 = interfaceC10566o;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C10551l c10551l = this.f987o2;
        if (c10551l.f42138p2) {
            return;
        }
        C10541j c10541j = c10551l.f42117L;
        if (c10541j != null) {
            ((AppCompatImageView) c10541j.f42081c).setImageDrawable(drawable);
        } else {
            c10551l.f42119Q = true;
            c10551l.f42118M = drawable;
        }
    }

    public void setOverflowReserved(boolean z9) {
        this.f986n2 = z9;
    }

    public void setPopupTheme(int i11) {
        if (this.f985m2 != i11) {
            this.f985m2 = i11;
            if (i11 == 0) {
                this.f984l2 = getContext();
            } else {
                this.f984l2 = new ContextThemeWrapper(getContext(), i11);
            }
        }
    }

    public void setPresenter(C10551l c10551l) {
        this.f987o2 = c10551l;
        c10551l.f42116H = this;
        this.f983k2 = c10551l.f42126c;
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f11 = context.getResources().getDisplayMetrics().density;
        this.f992t2 = (int) (56.0f * f11);
        this.f993u2 = (int) (f11 * 4.0f);
        this.f984l2 = context;
        this.f985m2 = 0;
        this.f980C2 = context.getResources().getString(R.string.sesl_action_menu_overflow_badge_text_n);
        m662s();
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // p491v.AbstractC10578q1, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C10561n(getContext(), attributeSet);
    }
}
