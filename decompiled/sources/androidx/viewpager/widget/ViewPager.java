package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.picker.widget.SeslDatePicker;
import com.google.android.material.tabs.TabLayout;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.token.SeslTokenTypography;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.WeakHashMap;
import p004a3.C0079g;
import p050cb.C1617b;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p125eo.AbstractC4283f;
import p184h4.InterpolatorC5311c;
import p257k3.AbstractC6317a;
import p261kb.C6344d;
import p261kb.C6347g;
import p271kx.C6455o;
import p278l5.C6586e;
import p278l5.C6595i0;
import p367p5.RunnableC8139i;
import p368p6.AbstractC8175a;
import p368p6.C8177c;
import p368p6.C8178d;
import p368p6.C8180f;
import p368p6.InterfaceC8176b;
import p368p6.InterfaceC8179e;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11660a6;
import p545x9.AbstractC11806m8;

/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* JADX INFO: renamed from: V2 */
    public static final int[] f3333V2 = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: W2 */
    public static final C0079g f3334W2 = new C0079g(20);

    /* JADX INFO: renamed from: X2 */
    public static final InterpolatorC5311c f3335X2 = new InterpolatorC5311c(2);

    /* JADX INFO: renamed from: A2 */
    public int f3336A2;

    /* JADX INFO: renamed from: B2 */
    public VelocityTracker f3337B2;

    /* JADX INFO: renamed from: C2 */
    public int f3338C2;

    /* JADX INFO: renamed from: D2 */
    public int f3339D2;

    /* JADX INFO: renamed from: E2 */
    public int f3340E2;

    /* JADX INFO: renamed from: F2 */
    public int f3341F2;

    /* JADX INFO: renamed from: G2 */
    public EdgeEffect f3342G2;

    /* JADX INFO: renamed from: H */
    public Parcelable f3343H;

    /* JADX INFO: renamed from: H2 */
    public EdgeEffect f3344H2;

    /* JADX INFO: renamed from: I2 */
    public boolean f3345I2;

    /* JADX INFO: renamed from: J2 */
    public boolean f3346J2;

    /* JADX INFO: renamed from: K2 */
    public int f3347K2;

    /* JADX INFO: renamed from: L */
    public Scroller f3348L;

    /* JADX INFO: renamed from: L2 */
    public ArrayList f3349L2;

    /* JADX INFO: renamed from: M */
    public boolean f3350M;

    /* JADX INFO: renamed from: M2 */
    public InterfaceC8179e f3351M2;

    /* JADX INFO: renamed from: N2 */
    public ArrayList f3352N2;

    /* JADX INFO: renamed from: O2 */
    public final RunnableC8139i f3353O2;

    /* JADX INFO: renamed from: P2 */
    public int f3354P2;

    /* JADX INFO: renamed from: Q */
    public C6347g f3355Q;

    /* JADX INFO: renamed from: Q2 */
    public boolean f3356Q2;

    /* JADX INFO: renamed from: R2 */
    public boolean f3357R2;

    /* JADX INFO: renamed from: S2 */
    public final float f3358S2;

    /* JADX INFO: renamed from: T2 */
    public int f3359T2;

    /* JADX INFO: renamed from: U2 */
    public boolean f3360U2;

    /* JADX INFO: renamed from: V1 */
    public int f3361V1;

    /* JADX INFO: renamed from: a */
    public int f3362a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f3363b;

    /* JADX INFO: renamed from: c */
    public final C8177c f3364c;

    /* JADX INFO: renamed from: d */
    public final Rect f3365d;

    /* JADX INFO: renamed from: e */
    public AbstractC8175a f3366e;

    /* JADX INFO: renamed from: f */
    public int f3367f;

    /* JADX INFO: renamed from: h2 */
    public Drawable f3368h2;

    /* JADX INFO: renamed from: i2 */
    public int f3369i2;

    /* JADX INFO: renamed from: j2 */
    public int f3370j2;

    /* JADX INFO: renamed from: k2 */
    public float f3371k2;

    /* JADX INFO: renamed from: l2 */
    public float f3372l2;

    /* JADX INFO: renamed from: m2 */
    public boolean f3373m2;

    /* JADX INFO: renamed from: n2 */
    public boolean f3374n2;

    /* JADX INFO: renamed from: o2 */
    public boolean f3375o2;

    /* JADX INFO: renamed from: p2 */
    public int f3376p2;

    /* JADX INFO: renamed from: q2 */
    public boolean f3377q2;

    /* JADX INFO: renamed from: r2 */
    public boolean f3378r2;

    /* JADX INFO: renamed from: s */
    public int f3379s;

    /* JADX INFO: renamed from: s2 */
    public int f3380s2;

    /* JADX INFO: renamed from: t2 */
    public int f3381t2;

    /* JADX INFO: renamed from: u2 */
    public int f3382u2;

    /* JADX INFO: renamed from: v2 */
    public boolean f3383v2;

    /* JADX INFO: renamed from: w2 */
    public float f3384w2;

    /* JADX INFO: renamed from: x2 */
    public float f3385x2;

    /* JADX INFO: renamed from: y2 */
    public float f3386y2;

    /* JADX INFO: renamed from: z2 */
    public float f3387z2;

    public ViewPager(Context context) {
        super(context);
        this.f3363b = new ArrayList();
        this.f3364c = new C8177c();
        this.f3365d = new Rect();
        this.f3379s = -1;
        this.f3343H = null;
        this.f3371k2 = -3.4028235E38f;
        this.f3372l2 = Float.MAX_VALUE;
        this.f3376p2 = 1;
        this.f3383v2 = true;
        this.f3336A2 = -1;
        this.f3345I2 = true;
        this.f3353O2 = new RunnableC8139i(2, this);
        this.f3354P2 = 0;
        this.f3356Q2 = false;
        this.f3357R2 = false;
        this.f3358S2 = 0.5f;
        this.f3359T2 = -1;
        this.f3360U2 = false;
        m2110k(context);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2100c(int i11, int i12, int i13, View view, boolean z9) {
        int i14;
        if (!(view instanceof ViewGroup)) {
            return z9 ? false : false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int scrollX = view.getScrollX();
        int scrollY = view.getScrollY();
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            int i15 = i12 + scrollX;
            if (i15 < childAt.getLeft() || i15 >= childAt.getRight() || (i14 = i13 + scrollY) < childAt.getTop() || i14 >= childAt.getBottom() || !m2100c(i11, i15 - childAt.getLeft(), i14 - childAt.getTop(), childAt, true)) {
            }
        }
        if (z9 || !view.canScrollHorizontally(-i11)) {
        }
        return true;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private int getScrollStart() {
        return m2121v() ? SpenWritingView.CAPTURE_BACKGROUND - getScrollX() : getScrollX();
    }

    private void setScrollingCacheEnabled(boolean z9) {
        if (this.f3374n2 != z9) {
            this.f3374n2 = z9;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C8177c m2101a(int i11, int i12) {
        int i13;
        int i14;
        C8177c c8177c = new C8177c();
        c8177c.f34549b = i11;
        AbstractC8175a abstractC8175a = this.f3366e;
        abstractC8175a.getClass();
        C6586e c6586e = (C6586e) abstractC8175a;
        SeslDatePicker seslDatePicker = c6586e.f28768f;
        Context context = seslDatePicker.f2345b;
        Calendar calendar = seslDatePicker.f2358i2;
        Calendar calendar2 = seslDatePicker.f2356h2;
        C6595i0 c6595i0 = new C6595i0(context);
        c6595i0.setClickable(true);
        c6595i0.f28817T2 = seslDatePicker;
        c6595i0.f28820V2 = seslDatePicker;
        String strM21112a = seslDatePicker.f2321I2;
        if (strM21112a == null) {
            strM21112a = AbstractC11806m8.m21112a();
        }
        for (int i15 = 0; i15 < 7; i15++) {
            char cCharAt = strM21112a.charAt(i15);
            int i16 = (i15 + 2) % 7;
            int[] iArr = c6595i0.f28850u2;
            if (cCharAt == 'R') {
                iArr[i16] = c6595i0.f28845q2;
            } else if (cCharAt == 'B') {
                iArr[i16] = c6595i0.f28846r2;
            } else {
                iArr[i16] = c6595i0.f28844p2;
            }
        }
        int minMonth = seslDatePicker.getMinMonth() + i11;
        int minYear = seslDatePicker.getMinYear() + (minMonth / 12);
        int i17 = minMonth % 12;
        int i18 = (seslDatePicker.f2337V1.get(1) == minYear && seslDatePicker.f2337V1.get(2) == i17) ? seslDatePicker.f2337V1.get(5) : -1;
        int i19 = calendar2.get(1);
        int i21 = calendar2.get(2);
        int i22 = calendar2.get(5);
        int i23 = i18;
        int i24 = calendar.get(1);
        int i25 = calendar.get(2);
        int i26 = calendar.get(5);
        Calendar calendar3 = Calendar.getInstance();
        Calendar calendar4 = Calendar.getInstance();
        calendar3.clear();
        calendar4.clear();
        Calendar calendar5 = Calendar.getInstance();
        calendar5.set(minYear, i17, 1);
        int i27 = ((calendar5.get(7) - seslDatePicker.f2371s2) + 7) % 7;
        if (i27 > 0) {
            Calendar calendar6 = Calendar.getInstance();
            calendar6.clear();
            calendar6.set(minYear, i17, 1);
            calendar6.add(5, -i27);
            calendar3.setTimeInMillis(calendar6.getTimeInMillis());
        } else {
            calendar3.set(minYear, i17, 1);
        }
        int iM14652e = 42 - (C6595i0.m14652e(i17, minYear) + i27);
        int i28 = i17 + 1;
        if (i28 > 11) {
            i14 = minYear + 1;
            i13 = 0;
        } else {
            i13 = i28;
            i14 = minYear;
        }
        calendar4.set(i14, i13, iM14652e);
        calendar3.set(11, 0);
        calendar3.set(12, 0);
        calendar4.set(11, 23);
        calendar4.set(12, 59);
        Pair pair = new Pair(calendar3, calendar4);
        Calendar calendar7 = c6586e.f28766d;
        if (calendar7 == null || ((Calendar) pair.first).before(calendar7)) {
            c6586e.f28766d = (Calendar) pair.first;
        }
        Calendar calendar8 = c6586e.f28767e;
        if (calendar8 == null || ((Calendar) pair.second).after(calendar8)) {
            c6586e.f28767e = (Calendar) pair.second;
        }
        c6595i0.m14665n(i23, i17, minYear, seslDatePicker.getFirstDayOfWeek(), 1, 31, seslDatePicker.f2362k2, seslDatePicker.f2363l2, i19, i21, i22, 0, i24, i25, i26, 0, seslDatePicker.f2318G2);
        if (i11 == 0) {
            c6595i0.f28821W2 = true;
        }
        if (i11 == seslDatePicker.f2317F2 - 1) {
            c6595i0.f28822X2 = true;
        }
        seslDatePicker.f2369r2 = 7;
        seslDatePicker.f2371s2 = c6595i0.f28855z2;
        addView(c6595i0, 0);
        c6586e.f28765c.put(i11, c6595i0);
        c8177c.f34548a = c6595i0;
        this.f3366e.getClass();
        c8177c.f34551d = 1.0f;
        ArrayList arrayList = this.f3363b;
        if (i12 < 0 || i12 >= arrayList.size()) {
            arrayList.add(c8177c);
            return c8177c;
        }
        arrayList.add(i12, c8177c);
        return c8177c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i11, int i12) {
        C8177c c8177cM2107h;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i13 = 0; i13 < getChildCount(); i13++) {
                View childAt = getChildAt(i13);
                if (childAt.getVisibility() == 0 && (c8177cM2107h = m2107h(childAt)) != null && c8177cM2107h.f34549b == this.f3367f) {
                    childAt.addFocusables(arrayList, i11, i12);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i12 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList arrayList) {
        C8177c c8177cM2107h;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (c8177cM2107h = m2107h(childAt)) != null && c8177cM2107h.f34549b == this.f3367f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateDefaultLayoutParams();
        }
        C8178d c8178d = (C8178d) layoutParams;
        if (c8178d != null) {
            boolean z9 = c8178d.f34553a | (view.getClass().getAnnotation(InterfaceC8176b.class) != null);
            c8178d.f34553a = z9;
            if (!this.f3373m2) {
                super.addView(view, i11, layoutParams);
            } else {
                if (z9) {
                    throw new IllegalStateException("Cannot add pager decor view during layout");
                }
                c8178d.f34556d = true;
                addViewInLayout(view, i11, layoutParams);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
    /* JADX INFO: renamed from: b */
    public final boolean m2102b(int i11) {
        boolean zRequestFocus;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb2.append(" => ");
                        sb2.append(parent2.getClass().getSimpleName());
                    }
                    Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb2.toString());
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i11);
        boolean z9 = true;
        boolean zM2113n = false;
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            Rect rect = this.f3365d;
            if (i11 == 17) {
                int i12 = m2106g(rect, viewFindNextFocus).left;
                int i13 = m2106g(rect, viewFindFocus).left;
                if (viewFindFocus == null || i12 < i13) {
                    zRequestFocus = viewFindNextFocus.requestFocus();
                } else {
                    int i14 = this.f3367f;
                    if (i14 > 0) {
                        m2122w(i14 + this.f3359T2, true);
                    } else {
                        z9 = false;
                    }
                    zM2113n = z9;
                }
            } else if (i11 == 66) {
                zRequestFocus = (viewFindFocus == null || m2106g(rect, viewFindNextFocus).left > m2106g(rect, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : m2113n();
            }
            zM2113n = zRequestFocus;
        } else if (i11 == 17 || i11 == 1) {
            int i15 = this.f3367f;
            if (i15 > 0) {
                m2122w(i15 + this.f3359T2, true);
            } else {
                z9 = false;
            }
            zM2113n = z9;
        } else if (i11 == 66 || i11 == 2) {
            zM2113n = m2113n();
        }
        if (zM2113n) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i11));
        }
        return zM2113n;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i11) {
        if (this.f3366e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i11 < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.f3371k2));
        }
        return i11 > 0 && scrollX < ((int) (((float) clientWidth) * this.f3372l2));
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C8178d) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.f3350M = true;
        if (this.f3348L.isFinished() || !this.f3348L.computeScrollOffset()) {
            m2103d(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f3348L.getCurrX();
        int currY = this.f3348L.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!m2114o(currX)) {
                this.f3348L.abortAnimation();
                scrollTo(0, currY);
            }
        }
        postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: d */
    public final void m2103d(boolean z9) {
        boolean z11 = this.f3354P2 == 2;
        if (z11) {
            setScrollingCacheEnabled(false);
            if (!this.f3348L.isFinished()) {
                this.f3348L.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f3348L.getCurrX();
                int currY = this.f3348L.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m2114o(currX);
                    }
                }
            }
        }
        this.f3375o2 = false;
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f3363b;
            if (i11 >= arrayList.size()) {
                break;
            }
            C8177c c8177c = (C8177c) arrayList.get(i11);
            if (c8177c.f34550c) {
                c8177c.f34550c = false;
                z11 = true;
            }
            i11++;
        }
        if (z11) {
            RunnableC8139i runnableC8139i = this.f3353O2;
            if (!z9) {
                runnableC8139i.run();
            } else {
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                postOnAnimation(runnableC8139i);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zM2102b;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() != 0) {
                zM2102b = false;
            } else {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode == 22) {
                        zM2102b = keyEvent.hasModifiers(2) ? m2113n() : m2102b(66);
                    } else if (keyCode != 61) {
                        zM2102b = false;
                    } else if (keyEvent.hasNoModifiers()) {
                        zM2102b = m2102b(2);
                    } else if (keyEvent.hasModifiers(1)) {
                        zM2102b = m2102b(1);
                    } else {
                        zM2102b = false;
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    int i11 = this.f3367f;
                    if (i11 > 0) {
                        m2122w(i11 + this.f3359T2, true);
                        zM2102b = true;
                    } else {
                        zM2102b = false;
                    }
                } else {
                    zM2102b = m2102b(17);
                }
            }
            if (!zM2102b) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C8177c c8177cM2107h;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (c8177cM2107h = m2107h(childAt)) != null && c8177cM2107h.f34549b == this.f3367f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        AbstractC8175a abstractC8175a;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (abstractC8175a = this.f3366e) != null && abstractC8175a.mo14649c() > 1)) {
            if (!this.f3342G2.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                if (m2121v()) {
                    canvas.translate(getPaddingTop() + (-height), ((-(this.f3372l2 + 1.0f)) * width) + 1.6777216E7f);
                } else {
                    canvas.translate(getPaddingTop() + (-height), this.f3371k2 * width);
                }
                this.f3342G2.setSize(height, width);
                zDraw = this.f3342G2.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f3344H2.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                if (m2121v()) {
                    canvas.translate(-getPaddingTop(), (this.f3371k2 * width2) - 1.6777216E7f);
                } else {
                    canvas.translate(-getPaddingTop(), (-(this.f3372l2 + 1.0f)) * width2);
                }
                this.f3344H2.setSize(height2, width2);
                zDraw |= this.f3344H2.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.f3342G2.finish();
            this.f3344H2.finish();
        }
        if (zDraw) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f3368h2;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    /* JADX INFO: renamed from: e */
    public final void m2104e() {
        int iMo14649c = this.f3366e.mo14649c();
        this.f3362a = iMo14649c;
        ArrayList arrayList = this.f3363b;
        boolean z9 = arrayList.size() < (this.f3376p2 * 2) + 1 && arrayList.size() < iMo14649c;
        int iMax = this.f3367f;
        boolean z11 = false;
        while (arrayList.size() > 0) {
            C8177c c8177c = (C8177c) arrayList.get(0);
            AbstractC8175a abstractC8175a = this.f3366e;
            C6595i0 c6595i0 = c8177c.f34548a;
            abstractC8175a.getClass();
            arrayList.remove(0);
            if (!z11) {
                this.f3366e.m17301e();
                z11 = true;
            }
            this.f3366e.m17298a(this, c8177c.f34549b, c8177c.f34548a);
            int i11 = this.f3367f;
            if (i11 == c8177c.f34549b) {
                iMax = Math.max(0, Math.min(i11, iMo14649c - 1));
            }
            z9 = true;
        }
        if (z11) {
            this.f3366e.m17299b();
        }
        Collections.sort(arrayList, f3334W2);
        if (z9) {
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                C8178d c8178d = (C8178d) getChildAt(i12).getLayoutParams();
                if (!c8178d.f34553a) {
                    c8178d.f34555c = 0.0f;
                }
            }
            m2123x(iMax, 0, false, true);
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m2105f(int i11) {
        InterfaceC8179e interfaceC8179e;
        InterfaceC8179e interfaceC8179e2 = this.f3351M2;
        if (interfaceC8179e2 != null) {
            interfaceC8179e2.mo14195c(i11);
        }
        ArrayList arrayList = this.f3349L2;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                try {
                    interfaceC8179e = (InterfaceC8179e) this.f3349L2.get(i12);
                } catch (IndexOutOfBoundsException unused) {
                    StringBuilder sbM19444j = AbstractC10177l0.m19444j(i12, "IndexOutOfBoundsException: Index: ", ", Size: ");
                    sbM19444j.append(this.f3349L2.size());
                    Log.e("ViewPager", sbM19444j.toString());
                    interfaceC8179e = null;
                }
                if (interfaceC8179e != null) {
                    interfaceC8179e.mo14195c(i11);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final Rect m2106g(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C8178d c8178d = new C8178d(-1, -1);
        c8178d.f34555c = 0.0f;
        return c8178d;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public AbstractC8175a getAdapter() {
        return this.f3366e;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i11, int i12) {
        throw null;
    }

    public int getCurrentItem() {
        return this.f3367f;
    }

    public int getOffscreenPageLimit() {
        return this.f3376p2;
    }

    public int getPageMargin() {
        return this.f3361V1;
    }

    /* JADX INFO: renamed from: h */
    public final C8177c m2107h(View view) {
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f3363b;
            if (i11 >= arrayList.size()) {
                return null;
            }
            C8177c c8177c = (C8177c) arrayList.get(i11);
            AbstractC8175a abstractC8175a = this.f3366e;
            C6595i0 c6595i0 = c8177c.f34548a;
            ((C6586e) abstractC8175a).getClass();
            if (view != null && view.equals(c6595i0)) {
                return c8177c;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: i */
    public final C8177c m2108i() {
        C8177c c8177c;
        int i11;
        int scrollStart = getScrollStart();
        int clientWidth = getClientWidth();
        float f11 = 0.0f;
        float f12 = clientWidth > 0 ? scrollStart / clientWidth : 0.0f;
        float f13 = clientWidth > 0 ? this.f3361V1 / clientWidth : 0.0f;
        int i12 = 0;
        boolean z9 = true;
        C8177c c8177c2 = null;
        int i13 = -1;
        float f14 = 0.0f;
        while (true) {
            ArrayList arrayList = this.f3363b;
            if (i12 >= arrayList.size()) {
                break;
            }
            C8177c c8177c3 = (C8177c) arrayList.get(i12);
            if (z9 || c8177c3.f34549b == (i11 = i13 + 1)) {
                c8177c = c8177c3;
            } else {
                float f15 = f11 + f14 + f13;
                C8177c c8177c4 = this.f3364c;
                c8177c4.f34552e = f15;
                c8177c4.f34549b = i11;
                this.f3366e.getClass();
                c8177c4.f34551d = 1.0f;
                i12--;
                c8177c = c8177c4;
            }
            f11 = c8177c.f34552e;
            float f16 = c8177c.f34551d + f11 + f13;
            if (!z9 && f12 < f11) {
                break;
            }
            if (f12 < f16 || i12 == arrayList.size() - 1) {
                return c8177c;
            }
            int i14 = c8177c.f34549b;
            float f17 = c8177c.f34551d;
            i12++;
            C8177c c8177c5 = c8177c;
            i13 = i14;
            f14 = f17;
            c8177c2 = c8177c5;
            z9 = false;
        }
        return c8177c2;
    }

    /* JADX INFO: renamed from: j */
    public final C8177c m2109j(int i11) {
        int i12 = 0;
        while (true) {
            ArrayList arrayList = this.f3363b;
            if (i12 >= arrayList.size()) {
                return null;
            }
            C8177c c8177c = (C8177c) arrayList.get(i12);
            if (c8177c.f34549b == i11) {
                return c8177c;
            }
            i12++;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m2110k(Context context) {
        setWillNotDraw(false);
        setDescendantFocusability(SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN);
        setFocusable(true);
        this.f3348L = new Scroller(context, f3335X2);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f11 = context.getResources().getDisplayMetrics().density;
        this.f3382u2 = viewConfiguration.getScaledPagingTouchSlop();
        viewConfiguration.getScaledTouchSlop();
        viewConfiguration.getScaledPagingTouchSlop();
        this.f3338C2 = (int) (400.0f * f11);
        this.f3339D2 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f3342G2 = new EdgeEffect(context);
        this.f3344H2 = new EdgeEffect(context);
        this.f3340E2 = (int) (25.0f * f11);
        this.f3341F2 = (int) (2.0f * f11);
        this.f3380s2 = (int) (f11 * 16.0f);
        AbstractC3898n0.m11322h(this, new C1617b(1, this));
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        AbstractC3880h0.m11279i(this, new C6455o(this));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX INFO: renamed from: l */
    public final void m2111l(int i11, float f11, int i12) {
        InterfaceC8179e interfaceC8179e;
        int iMax;
        int width;
        int left;
        if (this.f3347K2 > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                C8178d c8178d = (C8178d) childAt.getLayoutParams();
                if (c8178d.f34553a) {
                    int i14 = c8178d.f34554b & 7;
                    if (i14 != 1) {
                        if (i14 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i14 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i15 = iMax;
                    width = paddingLeft;
                    paddingLeft = i15;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        InterfaceC8179e interfaceC8179e2 = this.f3351M2;
        if (interfaceC8179e2 != null) {
            interfaceC8179e2.mo14193a(f11, i11);
        }
        ArrayList arrayList = this.f3349L2;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                try {
                    interfaceC8179e = (InterfaceC8179e) this.f3349L2.get(i16);
                } catch (IndexOutOfBoundsException unused) {
                    StringBuilder sbM19444j = AbstractC10177l0.m19444j(i16, "IndexOutOfBoundsException: Index: ", ", Size: ");
                    sbM19444j.append(this.f3349L2.size());
                    Log.e("ViewPager", sbM19444j.toString());
                    interfaceC8179e = null;
                }
                if (interfaceC8179e != null) {
                    interfaceC8179e.mo14193a(f11, i11);
                }
            }
        }
        this.f3346J2 = true;
    }

    /* JADX INFO: renamed from: m */
    public final void m2112m(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3336A2) {
            int i11 = actionIndex == 0 ? 1 : 0;
            this.f3384w2 = motionEvent.getX(i11);
            this.f3336A2 = motionEvent.getPointerId(i11);
            VelocityTracker velocityTracker = this.f3337B2;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m2113n() {
        AbstractC8175a abstractC8175a = this.f3366e;
        if (abstractC8175a == null || this.f3367f >= abstractC8175a.mo14649c() - 1) {
            return false;
        }
        m2122w(this.f3367f - this.f3359T2, true);
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m2114o(int i11) {
        if (this.f3363b.size() == 0) {
            if (!this.f3345I2) {
                this.f3346J2 = false;
                m2111l(0, 0.0f, 0);
                if (!this.f3346J2) {
                    throw new IllegalStateException("onPageScrolled did not call superclass implementation");
                }
            }
            return false;
        }
        if (m2121v()) {
            i11 = SpenWritingView.CAPTURE_BACKGROUND - i11;
        }
        C8177c c8177cM2108i = m2108i();
        int clientWidth = getClientWidth();
        int i12 = this.f3361V1;
        int i13 = clientWidth + i12;
        float f11 = clientWidth;
        int i14 = c8177cM2108i.f34549b;
        float f12 = ((i11 / f11) - c8177cM2108i.f34552e) / (c8177cM2108i.f34551d + (i12 / f11));
        this.f3346J2 = false;
        m2111l(i14, f12, (int) (i13 * f12));
        if (this.f3346J2) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3345I2 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f3353O2);
        Scroller scroller = this.f3348L;
        if (scroller != null && !scroller.isFinished()) {
            this.f3348L.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i11;
        float f11;
        super.onDraw(canvas);
        if (this.f3361V1 <= 0 || this.f3368h2 == null) {
            return;
        }
        ArrayList arrayList = this.f3363b;
        if (arrayList.size() <= 0 || this.f3366e == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f12 = width;
        float f13 = this.f3361V1 / f12;
        int i12 = 0;
        C8177c c8177c = (C8177c) arrayList.get(0);
        float f14 = c8177c.f34552e;
        int size = arrayList.size();
        int i13 = c8177c.f34549b;
        int i14 = ((C8177c) arrayList.get(size - 1)).f34549b;
        while (i13 < i14) {
            while (true) {
                i11 = c8177c.f34549b;
                if (i13 <= i11 || i12 >= size) {
                    break;
                }
                i12++;
                c8177c = (C8177c) arrayList.get(i12);
            }
            if (i13 == i11) {
                f11 = m2121v() ? 1.6777216E7f - c8177c.f34552e : (c8177c.f34552e + c8177c.f34551d) * f12;
                f14 = c8177c.f34552e + c8177c.f34551d + f13;
            } else {
                this.f3366e.getClass();
                f11 = m2121v() ? 1.6777216E7f - f14 : (f14 + 1.0f) * f12;
                f14 = 1.0f + f13 + f14;
            }
            if (this.f3361V1 + f11 > scrollX) {
                this.f3368h2.setBounds(Math.round(f11), this.f3369i2, Math.round(this.f3361V1 + f11), this.f3370j2);
                this.f3368h2.draw(canvas);
            }
            if (f11 > scrollX + width) {
                return;
            }
            i13++;
            arrayList = arrayList;
            scrollX = scrollX;
        }
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (this.f3356Q2 && (motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue > 0.0f) {
                m2122w(this.f3367f - 1, true);
                return true;
            }
            if (axisValue < 0.0f) {
                m2122w(this.f3367f + 1, true);
                return true;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        int action = motionEvent.getAction() & ScoverState.TYPE_NFC_SMART_COVER;
        if (action == 3 || action == 1) {
            m2119t();
            return false;
        }
        if (action != 0) {
            if (this.f3377q2) {
                return true;
            }
            if (this.f3378r2) {
                return false;
            }
        }
        if (action == 0) {
            float x2 = motionEvent.getX();
            this.f3386y2 = x2;
            this.f3384w2 = x2;
            float y6 = motionEvent.getY();
            this.f3387z2 = y6;
            this.f3385x2 = y6;
            this.f3336A2 = motionEvent.getPointerId(0);
            this.f3378r2 = false;
            this.f3350M = true;
            this.f3348L.computeScrollOffset();
            if (this.f3354P2 == 2 && Math.abs(this.f3348L.getFinalX() - this.f3348L.getCurrX()) > this.f3341F2) {
                this.f3348L.abortAnimation();
                this.f3375o2 = false;
                m2116q();
                this.f3377q2 = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                setScrollState(1);
            } else if (AbstractC4283f.m11751b(this.f3342G2) == 0.0f && AbstractC4283f.m11751b(this.f3344H2) == 0.0f) {
                m2103d(false);
                this.f3377q2 = false;
            } else {
                this.f3377q2 = true;
                setScrollState(1);
                if (AbstractC4283f.m11751b(this.f3342G2) != 0.0f) {
                    AbstractC4283f.m11752c(this.f3342G2, 0.0f, 1.0f - (this.f3385x2 / getHeight()));
                }
                if (AbstractC4283f.m11751b(this.f3344H2) != 0.0f) {
                    AbstractC4283f.m11752c(this.f3344H2, 0.0f, this.f3385x2 / getHeight());
                }
            }
        } else if (action == 2) {
            int i11 = this.f3336A2;
            if (i11 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i11)) != -1) {
                float x5 = motionEvent.getX(iFindPointerIndex);
                float f11 = x5 - this.f3384w2;
                float fAbs = Math.abs(f11);
                float y11 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y11 - this.f3387z2);
                if (f11 != 0.0f) {
                    float f12 = this.f3384w2;
                    if ((this.f3383v2 || ((f12 >= this.f3381t2 || f11 <= 0.0f) && (f12 <= getWidth() - this.f3381t2 || f11 >= 0.0f))) && m2100c((int) f11, (int) x5, (int) y11, this, false)) {
                        this.f3384w2 = x5;
                        this.f3385x2 = y11;
                        this.f3378r2 = true;
                        return false;
                    }
                }
                float f13 = this.f3382u2;
                if (fAbs > f13 && fAbs * this.f3358S2 > fAbs2) {
                    this.f3377q2 = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                    this.f3384w2 = f11 > 0.0f ? this.f3386y2 + this.f3382u2 : this.f3386y2 - this.f3382u2;
                    this.f3385x2 = y11;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > f13) {
                    this.f3378r2 = true;
                }
                if (this.f3377q2 && m2115p(x5, y11)) {
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            m2112m(motionEvent);
        }
        if (this.f3337B2 == null) {
            this.f3337B2 = VelocityTracker.obtain();
        }
        this.f3337B2.addMovement(motionEvent);
        return this.f3377q2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        boolean z11;
        C8177c c8177cM2107h;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i15 = i13 - i11;
        int i16 = i14 - i12;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                C8178d c8178d = (C8178d) childAt.getLayoutParams();
                if (c8178d.f34553a) {
                    int i19 = c8178d.f34554b;
                    int i21 = i19 & 7;
                    int i22 = i19 & 112;
                    if (i21 != 1) {
                        if (i21 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i21 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i15 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i22 != 16) {
                            if (i22 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i22 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i16 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i23 = paddingLeft + scrollX;
                            childAt.layout(i23, paddingTop, childAt.getMeasuredWidth() + i23, childAt.getMeasuredHeight() + paddingTop);
                            i17++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i16 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i24 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i24;
                        int i25 = paddingLeft + scrollX;
                        childAt.layout(i25, paddingTop, childAt.getMeasuredWidth() + i25, childAt.getMeasuredHeight() + paddingTop);
                        i17++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i15 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i26 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i26;
                    if (i22 != 16) {
                        if (i22 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i22 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i16 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i27 = paddingLeft + scrollX;
                        childAt.layout(i27, paddingTop, childAt.getMeasuredWidth() + i27, childAt.getMeasuredHeight() + paddingTop);
                        i17++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i16 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i28 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i28;
                    int i29 = paddingLeft + scrollX;
                    childAt.layout(i29, paddingTop, childAt.getMeasuredWidth() + i29, childAt.getMeasuredHeight() + paddingTop);
                    i17++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i31 = (i15 - paddingLeft) - paddingRight;
        for (int i32 = 0; i32 < childCount; i32++) {
            View childAt2 = getChildAt(i32);
            if (childAt2.getVisibility() != 8) {
                C8178d c8178d2 = (C8178d) childAt2.getLayoutParams();
                if (!c8178d2.f34553a && (c8177cM2107h = m2107h(childAt2)) != null) {
                    float f11 = i31;
                    int i33 = (int) (c8177cM2107h.f34552e * f11);
                    int measuredWidth2 = m2121v() ? ((SpenWritingView.CAPTURE_BACKGROUND - paddingRight) - i33) - childAt2.getMeasuredWidth() : paddingLeft + i33;
                    if (c8178d2.f34556d) {
                        c8178d2.f34556d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f11 * c8178d2.f34555c), 1073741824), View.MeasureSpec.makeMeasureSpec((i16 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(measuredWidth2, paddingTop, childAt2.getMeasuredWidth() + measuredWidth2, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f3369i2 = paddingTop;
        this.f3370j2 = i16 - paddingBottom;
        this.f3347K2 = i17;
        if (this.f3345I2 || this.f3357R2) {
            z11 = false;
            m2120u(this.f3367f, 0, false, false);
            this.f3357R2 = false;
        } else {
            z11 = false;
        }
        this.f3345I2 = z11;
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        C8178d c8178d;
        C8178d c8178d2;
        int i13;
        setMeasuredDimension(View.getDefaultSize(0, i11), View.getDefaultSize(0, i12));
        int measuredWidth = getMeasuredWidth();
        this.f3381t2 = Math.min(measuredWidth / 10, this.f3380s2);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i14 = 0;
        while (true) {
            boolean z9 = true;
            int i15 = 1073741824;
            if (i14 >= childCount) {
                break;
            }
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8 && (c8178d2 = (C8178d) childAt.getLayoutParams()) != null && c8178d2.f34553a) {
                int i16 = c8178d2.f34554b;
                int i17 = i16 & 7;
                int i18 = i16 & 112;
                boolean z11 = i18 == 48 || i18 == 80;
                if (i17 != 3 && i17 != 5) {
                    z9 = false;
                }
                int i19 = Integer.MIN_VALUE;
                if (z11) {
                    i13 = Integer.MIN_VALUE;
                    i19 = 1073741824;
                } else {
                    i13 = z9 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i21 = ((ViewGroup.LayoutParams) c8178d2).width;
                if (i21 != -2) {
                    if (i21 == -1) {
                        i21 = paddingLeft;
                    }
                    i19 = 1073741824;
                } else {
                    i21 = paddingLeft;
                }
                int i22 = ((ViewGroup.LayoutParams) c8178d2).height;
                if (i22 == -2) {
                    i22 = measuredHeight;
                    i15 = i13;
                } else if (i22 == -1) {
                    i22 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i21, i19), View.MeasureSpec.makeMeasureSpec(i22, i15));
                if (z11) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z9) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i14++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f3373m2 = true;
        m2116q();
        this.f3373m2 = false;
        int childCount2 = getChildCount();
        for (int i23 = 0; i23 < childCount2; i23++) {
            View childAt2 = getChildAt(i23);
            if (childAt2.getVisibility() != 8 && (c8178d = (C8178d) childAt2.getLayoutParams()) != null && !c8178d.f34553a) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c8178d.f34555c), 1073741824), iMakeMeasureSpec);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i11, Rect rect) {
        int i12;
        int i13;
        int i14;
        C8177c c8177cM2107h;
        int childCount = getChildCount();
        if ((i11 & 2) != 0) {
            i13 = childCount;
            i12 = 0;
            i14 = 1;
        } else {
            i12 = childCount - 1;
            i13 = -1;
            i14 = -1;
        }
        while (i12 != i13) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() == 0 && (c8177cM2107h = m2107h(childAt)) != null && c8177cM2107h.f34549b == this.f3367f && childAt.requestFocus(i11, rect)) {
                return true;
            }
            i12 += i14;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C8180f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C8180f c8180f = (C8180f) parcelable;
        super.onRestoreInstanceState(c8180f.f23778a);
        if (this.f3366e != null) {
            m2123x(c8180f.f34557c, 0, false, true);
        } else {
            this.f3379s = c8180f.f34557c;
            this.f3343H = c8180f.f34558d;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i11) {
        super.onRtlPropertiesChanged(i11);
        if (this.f3360U2) {
            this.f3359T2 = i11 == 0 ? -1 : 1;
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C8180f c8180f = new C8180f(super.onSaveInstanceState());
        c8180f.f34557c = this.f3367f;
        AbstractC8175a abstractC8175a = this.f3366e;
        if (abstractC8175a != null) {
            abstractC8175a.getClass();
            c8180f.f34558d = null;
        }
        return c8180f;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i11 != i13) {
            int i15 = this.f3361V1;
            m2118s(i11, i13, i15, i15);
            if (this.f3361V1 > 0) {
                m2123x(this.f3367f, 0, false, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f4  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC8175a abstractC8175a;
        int iM20947b;
        int iFindPointerIndex;
        boolean zM2119t = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (abstractC8175a = this.f3366e) == null || abstractC8175a.mo14649c() == 0) {
            return false;
        }
        if (this.f3337B2 == null) {
            this.f3337B2 = VelocityTracker.obtain();
        }
        this.f3337B2.addMovement(motionEvent);
        int action = motionEvent.getAction() & ScoverState.TYPE_NFC_SMART_COVER;
        if (action == 0) {
            this.f3348L.abortAnimation();
            this.f3375o2 = false;
            m2116q();
            float x2 = motionEvent.getX();
            this.f3386y2 = x2;
            this.f3384w2 = x2;
            float y6 = motionEvent.getY();
            this.f3387z2 = y6;
            this.f3385x2 = y6;
            this.f3336A2 = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.f3384w2 = motionEvent.getX(actionIndex);
                        this.f3336A2 = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        m2112m(motionEvent);
                        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f3336A2);
                        if (iFindPointerIndex2 == -1) {
                            zM2119t = m2119t();
                        } else {
                            this.f3384w2 = motionEvent.getX(iFindPointerIndex2);
                        }
                    }
                } else if (this.f3377q2) {
                    m2120u(this.f3367f, 0, true, false);
                    zM2119t = m2119t();
                }
            } else if (!this.f3377q2) {
                int iFindPointerIndex3 = motionEvent.findPointerIndex(this.f3336A2);
                if (iFindPointerIndex3 == -1) {
                    zM2119t = m2119t();
                } else {
                    float x5 = motionEvent.getX(iFindPointerIndex3);
                    float fAbs = Math.abs(x5 - this.f3384w2);
                    float y11 = motionEvent.getY(iFindPointerIndex3);
                    float fAbs2 = Math.abs(y11 - this.f3385x2);
                    if (fAbs > this.f3382u2 && fAbs > fAbs2) {
                        this.f3377q2 = true;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        float f11 = this.f3386y2;
                        this.f3384w2 = x5 - f11 > 0.0f ? f11 + this.f3382u2 : f11 - this.f3382u2;
                        this.f3385x2 = y11;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.f3377q2) {
                        iFindPointerIndex = motionEvent.findPointerIndex(this.f3336A2);
                        if (iFindPointerIndex == -1) {
                            zM2119t = m2119t();
                        } else {
                            zM2119t = m2115p(motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex));
                        }
                    }
                }
            } else if (this.f3377q2) {
                iFindPointerIndex = motionEvent.findPointerIndex(this.f3336A2);
                if (iFindPointerIndex == -1) {
                    zM2119t = m2119t();
                } else {
                    zM2119t = m2115p(motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex));
                }
            }
        } else if (this.f3377q2) {
            VelocityTracker velocityTracker = this.f3337B2;
            velocityTracker.computeCurrentVelocity(1000, this.f3339D2);
            int xVelocity = (int) velocityTracker.getXVelocity(this.f3336A2);
            this.f3375o2 = true;
            float clientWidth = getClientWidth();
            float scrollStart = getScrollStart() / clientWidth;
            C8177c c8177cM2108i = m2108i();
            float f12 = this.f3361V1 / clientWidth;
            int i11 = c8177cM2108i.f34549b;
            float f13 = m2121v() ? (c8177cM2108i.f34552e - scrollStart) / (c8177cM2108i.f34551d + f12) : (scrollStart - c8177cM2108i.f34552e) / (c8177cM2108i.f34551d + f12);
            int iFindPointerIndex4 = motionEvent.findPointerIndex(this.f3336A2);
            if (iFindPointerIndex4 == -1) {
                zM2119t = m2119t();
            } else {
                if (Math.abs((int) (motionEvent.getX(iFindPointerIndex4) - this.f3386y2)) <= this.f3340E2 || Math.abs(xVelocity) <= this.f3338C2 || AbstractC4283f.m11751b(this.f3342G2) != 0.0f || AbstractC4283f.m11751b(this.f3344H2) != 0.0f) {
                    iM20947b = i11 - (this.f3359T2 * ((int) (f13 + (i11 >= this.f3367f ? 0.4f : 0.6f))));
                } else {
                    iM20947b = i11 - (xVelocity > 0 ? 0 : this.f3359T2);
                }
                ArrayList arrayList = this.f3363b;
                if (arrayList.size() > 0) {
                    iM20947b = AbstractC11660a6.m20947b(iM20947b, ((C8177c) arrayList.get(0)).f34549b, ((C8177c) AbstractC2834b.m8491h(1, arrayList)).f34549b);
                }
                m2123x(iM20947b, xVelocity, true, true);
                zM2119t = m2119t();
                if (iM20947b == i11 && zM2119t) {
                    if (AbstractC4283f.m11751b(this.f3344H2) != 0.0f) {
                        this.f3344H2.onAbsorb(-xVelocity);
                    } else if (AbstractC4283f.m11751b(this.f3342G2) != 0.0f) {
                        this.f3342G2.onAbsorb(xVelocity);
                    }
                }
            }
        }
        if (zM2119t) {
            postInvalidateOnAnimation();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:41:0x00be  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:61:0x0108  */
    /* JADX INFO: renamed from: p */
    public final boolean m2115p(float f11, float f12) {
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        float fM11752c;
        float f13;
        float f14;
        float f15;
        boolean z9;
        float f16;
        float f17;
        float f18;
        if (m2121v()) {
            this.f3357R2 = false;
        }
        if (m2121v()) {
            edgeEffect = this.f3344H2;
            edgeEffect2 = this.f3342G2;
        } else {
            edgeEffect = this.f3342G2;
            edgeEffect2 = this.f3344H2;
        }
        float f19 = this.f3384w2 - f11;
        this.f3384w2 = f11;
        float height = f12 / getHeight();
        float width = f19 / getWidth();
        if (AbstractC4283f.m11751b(this.f3342G2) != 0.0f) {
            fM11752c = -AbstractC4283f.m11752c(this.f3342G2, -width, 1.0f - height);
        } else {
            fM11752c = AbstractC4283f.m11751b(this.f3344H2) != 0.0f ? AbstractC4283f.m11752c(this.f3344H2, width, height) : 0.0f;
        }
        float width2 = fM11752c * getWidth();
        float f21 = f19 - width2;
        boolean z11 = true;
        boolean z12 = width2 != 0.0f;
        if (Math.abs(f21) < 1.0E-4f) {
            return z12;
        }
        float scrollX = getScrollX() + f21;
        if (m2121v()) {
            scrollX = 1.6777216E7f - scrollX;
        }
        int clientWidth = getClientWidth();
        ArrayList arrayList = this.f3363b;
        C8177c c8177c = (C8177c) arrayList.get(0);
        C8177c c8177c2 = (C8177c) AbstractC2834b.m8491h(1, arrayList);
        boolean z13 = c8177c.f34549b == 0;
        if (z13) {
            if (m2121v()) {
                float f22 = clientWidth;
                f15 = (this.f3371k2 * f22) + f22;
            } else {
                f13 = clientWidth;
                f14 = this.f3371k2;
            }
            z9 = c8177c2.f34549b == this.f3366e.mo14649c() - 1;
            if (z9) {
                if (m2121v()) {
                    float f23 = clientWidth;
                    f18 = (this.f3372l2 * f23) + f23;
                } else {
                    f16 = clientWidth;
                    f17 = this.f3372l2;
                }
                if (scrollX < f15) {
                    if (z13) {
                        AbstractC4283f.m11752c(edgeEffect, (f15 - scrollX) / clientWidth, 1.0f - (f12 / getHeight()));
                    } else {
                        z11 = z12;
                    }
                    z12 = z11;
                    scrollX = f15;
                } else if (scrollX > f18) {
                    if (z9) {
                        AbstractC4283f.m11752c(edgeEffect2, (scrollX - f18) / clientWidth, f12 / getHeight());
                    } else {
                        z11 = z12;
                    }
                    z12 = z11;
                    scrollX = f18;
                }
                if (m2121v()) {
                    scrollX = 1.6777216E7f - scrollX;
                }
                int i11 = (int) scrollX;
                this.f3384w2 = (scrollX - i11) + this.f3384w2;
                scrollTo(i11, getScrollY());
                m2114o(i11);
                return z12;
            }
            f16 = c8177c2.f34552e;
            f17 = clientWidth;
            f18 = f17 * f16;
            if (scrollX < f15) {
                if (z13) {
                    AbstractC4283f.m11752c(edgeEffect, (f15 - scrollX) / clientWidth, 1.0f - (f12 / getHeight()));
                } else {
                    z11 = z12;
                }
                z12 = z11;
                scrollX = f15;
            } else if (scrollX > f18) {
                if (z9) {
                    AbstractC4283f.m11752c(edgeEffect2, (scrollX - f18) / clientWidth, f12 / getHeight());
                } else {
                    z11 = z12;
                }
                z12 = z11;
                scrollX = f18;
            }
            if (m2121v()) {
                scrollX = 1.6777216E7f - scrollX;
            }
            int i12 = (int) scrollX;
            this.f3384w2 = (scrollX - i12) + this.f3384w2;
            scrollTo(i12, getScrollY());
            m2114o(i12);
            return z12;
        }
        f13 = c8177c.f34552e;
        f14 = clientWidth;
        f15 = f14 * f13;
        if (c8177c2.f34549b == this.f3366e.mo14649c() - 1) {
        }
        if (z9) {
            if (m2121v()) {
                float f24 = clientWidth;
                f18 = (this.f3372l2 * f24) + f24;
            } else {
                f16 = clientWidth;
                f17 = this.f3372l2;
            }
            if (scrollX < f15) {
                if (z13) {
                    AbstractC4283f.m11752c(edgeEffect, (f15 - scrollX) / clientWidth, 1.0f - (f12 / getHeight()));
                } else {
                    z11 = z12;
                }
                z12 = z11;
                scrollX = f15;
            } else if (scrollX > f18) {
                if (z9) {
                    AbstractC4283f.m11752c(edgeEffect2, (scrollX - f18) / clientWidth, f12 / getHeight());
                } else {
                    z11 = z12;
                }
                z12 = z11;
                scrollX = f18;
            }
            if (m2121v()) {
                scrollX = 1.6777216E7f - scrollX;
            }
            int i13 = (int) scrollX;
            this.f3384w2 = (scrollX - i13) + this.f3384w2;
            scrollTo(i13, getScrollY());
            m2114o(i13);
            return z12;
        }
        f16 = c8177c2.f34552e;
        f17 = clientWidth;
        f18 = f17 * f16;
        if (scrollX < f15) {
            if (z13) {
                AbstractC4283f.m11752c(edgeEffect, (f15 - scrollX) / clientWidth, 1.0f - (f12 / getHeight()));
            } else {
                z11 = z12;
            }
            z12 = z11;
            scrollX = f15;
        } else if (scrollX > f18) {
            if (z9) {
                AbstractC4283f.m11752c(edgeEffect2, (scrollX - f18) / clientWidth, f12 / getHeight());
            } else {
                z11 = z12;
            }
            z12 = z11;
            scrollX = f18;
        }
        if (m2121v()) {
            scrollX = 1.6777216E7f - scrollX;
        }
        int i14 = (int) scrollX;
        this.f3384w2 = (scrollX - i14) + this.f3384w2;
        scrollTo(i14, getScrollY());
        m2114o(i14);
        return z12;
    }

    /* JADX INFO: renamed from: q */
    public final void m2116q() {
        m2117r(this.f3367f);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00d4 A[PHI: r8 r11 r12 r17
      0x00d4: PHI (r8v15 int) = (r8v14 int), (r8v4 int), (r8v17 int) binds: [B:66:0x00f7, B:63:0x00e3, B:55:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x00d4: PHI (r11v38 float) = (r11v36 float), (r11v37 float), (r11v2 float) binds: [B:66:0x00f7, B:63:0x00e3, B:55:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x00d4: PHI (r12v26 int) = (r12v1 int), (r12v25 int), (r12v28 int) binds: [B:66:0x00f7, B:63:0x00e3, B:55:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x00d4: PHI (r17v3 float) = (r17v2 float), (r17v2 float), (r17v5 float) binds: [B:66:0x00f7, B:63:0x00e3, B:55:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0157 A[PHI: r3 r13
      0x0157: PHI (r3v20 float) = (r3v18 float), (r3v19 float), (r3v17 float) binds: [B:100:0x017e, B:97:0x0168, B:90:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x0157: PHI (r13v25 int) = (r13v23 int), (r13v24 int), (r13v22 int) binds: [B:100:0x017e, B:97:0x0168, B:90:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: r */
    public final void m2117r(int i11) {
        C8177c c8177cM2109j;
        String hexString;
        ArrayList arrayList;
        C8177c c8177cM2101a;
        float f11;
        C8177c c8177cM2107h;
        C8177c c8177cM2107h2;
        float paddingLeft;
        int i12;
        int i13;
        C8177c c8177c;
        C8177c c8177c2;
        float f12;
        int i14 = this.f3367f;
        int i15 = 2;
        if (i14 != i11) {
            i15 = this.f3360U2 ? i14 < i11 ? 66 : 17 : 2;
            c8177cM2109j = m2109j(i14);
            this.f3367f = i11;
        } else {
            c8177cM2109j = null;
        }
        if (this.f3366e == null || this.f3375o2 || getWindowToken() == null) {
            return;
        }
        this.f3366e.m17301e();
        int i16 = this.f3376p2;
        int iMax = Math.max(0, this.f3367f - i16);
        int iMo14649c = this.f3366e.mo14649c();
        int iMin = Math.min(iMo14649c - 1, this.f3367f + i16);
        if (iMo14649c != this.f3362a) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            StringBuilder sb2 = new StringBuilder("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: ");
            AbstractC6317a.m14178v(sb2, this.f3362a, ", found: ", iMo14649c, " Pager id: ");
            sb2.append(hexString);
            sb2.append(" Pager class: ");
            sb2.append(getClass());
            sb2.append(" Problematic adapter: ");
            sb2.append(this.f3366e.getClass());
            throw new IllegalStateException(sb2.toString());
        }
        int i17 = 0;
        while (true) {
            arrayList = this.f3363b;
            if (i17 < arrayList.size()) {
                c8177cM2101a = (C8177c) arrayList.get(i17);
                int i18 = c8177cM2101a.f34549b;
                int i19 = this.f3367f;
                if (i18 >= i19) {
                    if (i18 != i19) {
                        break;
                    } else {
                        break;
                    }
                }
                i17++;
            }
            c8177cM2101a = null;
            break;
        }
        if (c8177cM2101a == null && iMo14649c > 0) {
            c8177cM2101a = m2101a(this.f3367f, i17);
        }
        if (c8177cM2101a != null) {
            int i21 = i17 - 1;
            C8177c c8177c3 = i21 >= 0 ? (C8177c) arrayList.get(i21) : null;
            int clientWidth = getClientWidth();
            float f13 = 2.0f;
            if (clientWidth <= 0) {
                paddingLeft = 0.0f;
                f11 = 0.0f;
            } else {
                f11 = 0.0f;
                paddingLeft = (getPaddingLeft() / clientWidth) + (2.0f - c8177cM2101a.f34551d);
            }
            int i22 = this.f3367f - 1;
            float f14 = f11;
            while (i22 >= 0) {
                if (f14 < paddingLeft || i22 >= iMax) {
                    f12 = f13;
                    if (c8177c3 == null || i22 != c8177c3.f34549b) {
                        f14 += m2101a(i22, i21 + 1).f34551d;
                        i17++;
                        if (i21 >= 0) {
                            c8177c3 = (C8177c) arrayList.get(i21);
                        } else {
                            c8177c3 = null;
                        }
                    } else {
                        f14 += c8177c3.f34551d;
                        i21--;
                        if (i21 >= 0) {
                            c8177c3 = (C8177c) arrayList.get(i21);
                        } else {
                            c8177c3 = null;
                        }
                    }
                } else {
                    if (c8177c3 == null) {
                        break;
                    }
                    f12 = f13;
                    if (i22 == c8177c3.f34549b && !c8177c3.f34550c) {
                        arrayList.remove(i21);
                        this.f3366e.m17298a(this, i22, c8177c3.f34548a);
                        i21--;
                        i17--;
                        if (i21 >= 0) {
                            c8177c3 = (C8177c) arrayList.get(i21);
                        } else {
                            c8177c3 = null;
                        }
                    }
                }
                i22--;
                f13 = f12;
            }
            float f15 = f13;
            float f16 = c8177cM2101a.f34551d;
            int i23 = i17 + 1;
            if (f16 < f15) {
                C8177c c8177c4 = i23 < arrayList.size() ? (C8177c) arrayList.get(i23) : null;
                float paddingRight = clientWidth <= 0 ? f11 : (getPaddingRight() / clientWidth) + f15;
                int i24 = i23;
                for (int i25 = this.f3367f + 1; i25 < iMo14649c; i25++) {
                    if (f16 >= paddingRight && i25 > iMin) {
                        if (c8177c4 == null) {
                            break;
                        }
                        if (i25 == c8177c4.f34549b && !c8177c4.f34550c) {
                            arrayList.remove(i24);
                            this.f3366e.m17298a(this, i25, c8177c4.f34548a);
                            if (i24 < arrayList.size()) {
                                c8177c4 = (C8177c) arrayList.get(i24);
                            } else {
                                c8177c4 = null;
                            }
                        }
                    } else if (c8177c4 == null || i25 != c8177c4.f34549b) {
                        C8177c c8177cM2101a2 = m2101a(i25, i24);
                        i24++;
                        f16 += c8177cM2101a2.f34551d;
                        if (i24 < arrayList.size()) {
                            c8177c4 = (C8177c) arrayList.get(i24);
                        } else {
                            c8177c4 = null;
                        }
                    } else {
                        f16 += c8177c4.f34551d;
                        i24++;
                        if (i24 < arrayList.size()) {
                            c8177c4 = (C8177c) arrayList.get(i24);
                        } else {
                            c8177c4 = null;
                        }
                    }
                }
            }
            int iMo14649c2 = this.f3366e.mo14649c();
            int clientWidth2 = getClientWidth();
            float f17 = clientWidth2 > 0 ? this.f3361V1 / clientWidth2 : f11;
            if (c8177cM2109j != null) {
                int i26 = c8177cM2109j.f34549b;
                int i27 = c8177cM2101a.f34549b;
                if (i26 < i27) {
                    float f18 = c8177cM2109j.f34552e + c8177cM2109j.f34551d + f17;
                    int i28 = i26 + 1;
                    int i29 = 0;
                    while (i28 <= c8177cM2101a.f34549b && i29 < arrayList.size()) {
                        Object obj = arrayList.get(i29);
                        while (true) {
                            c8177c2 = (C8177c) obj;
                            if (i28 <= c8177c2.f34549b || i29 >= arrayList.size() - 1) {
                                break;
                            }
                            i29++;
                            obj = arrayList.get(i29);
                        }
                        while (i28 < c8177c2.f34549b) {
                            this.f3366e.getClass();
                            f18 += 1.0f + f17;
                            i28++;
                        }
                        c8177c2.f34552e = f18;
                        f18 += c8177c2.f34551d + f17;
                        i28++;
                    }
                } else if (i26 > i27) {
                    int size = arrayList.size() - 1;
                    float f19 = c8177cM2109j.f34552e;
                    while (true) {
                        i26--;
                        if (i26 < c8177cM2101a.f34549b || size < 0) {
                            break;
                        }
                        Object obj2 = arrayList.get(size);
                        while (true) {
                            c8177c = (C8177c) obj2;
                            if (i26 >= c8177c.f34549b || size <= 0) {
                                break;
                            }
                            size--;
                            obj2 = arrayList.get(size);
                        }
                        while (i26 > c8177c.f34549b) {
                            this.f3366e.getClass();
                            f19 -= 1.0f + f17;
                            i26--;
                        }
                        f19 -= c8177c.f34551d + f17;
                        c8177c.f34552e = f19;
                    }
                }
            }
            int size2 = arrayList.size();
            float f21 = c8177cM2101a.f34552e;
            int i31 = c8177cM2101a.f34549b;
            int i32 = i31 - 1;
            this.f3371k2 = i31 == 0 ? f21 : -3.4028235E38f;
            int i33 = iMo14649c2 - 1;
            this.f3372l2 = i31 == i33 ? (c8177cM2101a.f34551d + f21) - 1.0f : Float.MAX_VALUE;
            int i34 = i17 - 1;
            while (i34 >= 0) {
                C8177c c8177c5 = (C8177c) arrayList.get(i34);
                while (true) {
                    i13 = c8177c5.f34549b;
                    if (i32 <= i13) {
                        break;
                    }
                    i32--;
                    this.f3366e.getClass();
                    f21 -= 1.0f + f17;
                }
                f21 -= c8177c5.f34551d + f17;
                c8177c5.f34552e = f21;
                if (i13 == 0) {
                    this.f3371k2 = f21;
                }
                i34--;
                i32--;
            }
            float f22 = c8177cM2101a.f34552e + c8177cM2101a.f34551d + f17;
            int i35 = c8177cM2101a.f34549b;
            while (true) {
                i35++;
                if (i23 >= size2) {
                    break;
                }
                C8177c c8177c6 = (C8177c) arrayList.get(i23);
                while (true) {
                    i12 = c8177c6.f34549b;
                    if (i35 >= i12) {
                        break;
                    }
                    i35++;
                    this.f3366e.getClass();
                    f22 += 1.0f + f17;
                }
                if (i12 == i33) {
                    this.f3372l2 = (c8177c6.f34551d + f22) - 1.0f;
                }
                c8177c6.f34552e = f22;
                f22 += c8177c6.f34551d + f17;
                i23++;
            }
            this.f3366e.getClass();
        } else {
            f11 = 0.0f;
        }
        this.f3366e.m17299b();
        int childCount = getChildCount();
        for (int i36 = 0; i36 < childCount; i36++) {
            View childAt = getChildAt(i36);
            C8178d c8178d = (C8178d) childAt.getLayoutParams();
            c8178d.getClass();
            if (!c8178d.f34553a && c8178d.f34555c == f11 && (c8177cM2107h2 = m2107h(childAt)) != null) {
                c8178d.f34555c = c8177cM2107h2.f34551d;
            }
        }
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus == null) {
                c8177cM2107h = null;
                break;
            }
            while (true) {
                Object parent = viewFindFocus.getParent();
                if (parent == this) {
                    c8177cM2107h = m2107h(viewFindFocus);
                    break;
                } else {
                    if (!(parent instanceof View)) {
                        c8177cM2107h = null;
                        break;
                    }
                    viewFindFocus = (View) parent;
                }
            }
            if (c8177cM2107h == null || c8177cM2107h.f34549b != this.f3367f) {
                for (int i37 = 0; i37 < getChildCount(); i37++) {
                    View childAt2 = getChildAt(i37);
                    C8177c c8177cM2107h3 = m2107h(childAt2);
                    if (c8177cM2107h3 != null && c8177cM2107h3.f34549b == this.f3367f && childAt2.requestFocus(i15)) {
                        return;
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.f3373m2) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m2118s(int i11, int i12, int i13, int i14) {
        if (i12 <= 0 || this.f3363b.isEmpty()) {
            C8177c c8177cM2109j = m2109j(this.f3367f);
            int iMin = (int) ((c8177cM2109j != null ? Math.min(c8177cM2109j.f34552e, this.f3372l2) : 0.0f) * ((i11 - getPaddingLeft()) - getPaddingRight()));
            if (iMin != getScrollX()) {
                m2103d(false);
                scrollTo(iMin, getScrollY());
                return;
            }
            return;
        }
        if (!this.f3348L.isFinished()) {
            this.f3348L.setFinalX(getCurrentItem() * getClientWidth());
            return;
        }
        int paddingLeft = ((i11 - getPaddingLeft()) - getPaddingRight()) + i13;
        float scrollStart = getScrollStart() / (((i12 - getPaddingLeft()) - getPaddingRight()) + i14);
        scrollTo(m2121v() ? (int) (1.6777216E7f - (scrollStart * paddingLeft)) : (int) (scrollStart * paddingLeft), getScrollY());
    }

    public void setAdapter(AbstractC8175a abstractC8175a) {
        ArrayList arrayList = this.f3363b;
        AbstractC8175a abstractC8175a2 = this.f3366e;
        if (abstractC8175a2 != null) {
            synchronized (abstractC8175a2) {
                abstractC8175a2.f34547b = null;
            }
            this.f3366e.m17301e();
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                C8177c c8177c = (C8177c) arrayList.get(i11);
                this.f3366e.m17298a(this, c8177c.f34549b, c8177c.f34548a);
            }
            this.f3366e.m17299b();
            arrayList.clear();
            int i12 = 0;
            while (i12 < getChildCount()) {
                if (!((C8178d) getChildAt(i12).getLayoutParams()).f34553a) {
                    removeViewAt(i12);
                    i12--;
                }
                i12++;
            }
            this.f3367f = 0;
            scrollTo(0, 0);
        }
        this.f3366e = abstractC8175a;
        this.f3362a = 0;
        if (abstractC8175a != null) {
            if (this.f3355Q == null) {
                this.f3355Q = new C6347g(1, this);
            }
            AbstractC8175a abstractC8175a3 = this.f3366e;
            C6347g c6347g = this.f3355Q;
            synchronized (abstractC8175a3) {
                abstractC8175a3.f34547b = c6347g;
            }
            this.f3375o2 = false;
            boolean z9 = this.f3345I2;
            this.f3345I2 = true;
            this.f3362a = this.f3366e.mo14649c();
            if (this.f3379s >= 0) {
                this.f3366e.getClass();
                m2123x(this.f3379s, 0, false, true);
                this.f3379s = -1;
                this.f3343H = null;
            } else if (z9) {
                requestLayout();
            } else {
                m2116q();
            }
        }
        ArrayList arrayList2 = this.f3352N2;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        int size = this.f3352N2.size();
        for (int i13 = 0; i13 < size; i13++) {
            C6344d c6344d = (C6344d) this.f3352N2.get(i13);
            TabLayout tabLayout = c6344d.f27979b;
            if (tabLayout.f7183K2 == this) {
                tabLayout.m3737B(abstractC8175a, c6344d.f27978a);
            }
        }
    }

    public void setCurrentItem(int i11) {
        this.f3375o2 = false;
        m2123x(i11, 0, !this.f3345I2, false);
    }

    public void setDragInGutterEnabled(boolean z9) {
        this.f3383v2 = z9;
    }

    public void setOffscreenPageLimit(int i11) {
        if (i11 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i11 + " too small; defaulting to 1");
            i11 = 1;
        }
        if (i11 != this.f3376p2) {
            this.f3376p2 = i11;
            m2116q();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(InterfaceC8179e interfaceC8179e) {
        this.f3351M2 = interfaceC8179e;
    }

    public void setPageMargin(int i11) {
        int i12 = this.f3361V1;
        this.f3361V1 = i11;
        int width = getWidth();
        m2118s(width, width, i11, i12);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f3368h2 = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i11) {
        InterfaceC8179e interfaceC8179e;
        if (this.f3354P2 == i11) {
            return;
        }
        this.f3354P2 = i11;
        InterfaceC8179e interfaceC8179e2 = this.f3351M2;
        if (interfaceC8179e2 != null) {
            interfaceC8179e2.mo14194b(i11);
        }
        ArrayList arrayList = this.f3349L2;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                try {
                    interfaceC8179e = (InterfaceC8179e) this.f3349L2.get(i12);
                } catch (IndexOutOfBoundsException unused) {
                    StringBuilder sbM19444j = AbstractC10177l0.m19444j(i12, "IndexOutOfBoundsException: Index: ", ", Size: ");
                    sbM19444j.append(this.f3349L2.size());
                    Log.e("ViewPager", sbM19444j.toString());
                    interfaceC8179e = null;
                }
                if (interfaceC8179e != null) {
                    interfaceC8179e.mo14194b(i11);
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m2119t() {
        this.f3336A2 = -1;
        this.f3377q2 = false;
        this.f3378r2 = false;
        VelocityTracker velocityTracker = this.f3337B2;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3337B2 = null;
        }
        this.f3342G2.onRelease();
        this.f3344H2.onRelease();
        return (this.f3342G2.isFinished() && this.f3344H2.isFinished()) ? false : true;
    }

    /* JADX INFO: renamed from: u */
    public final void m2120u(int i11, int i12, boolean z9, boolean z11) {
        int iM20946a;
        int scrollX;
        int iAbs;
        C8177c c8177cM2109j = m2109j(i11);
        if (c8177cM2109j != null) {
            float clientWidth = getClientWidth();
            iM20946a = (int) (AbstractC11660a6.m20946a(c8177cM2109j.f34552e, this.f3371k2, this.f3372l2) * clientWidth);
            if (m2121v()) {
                iM20946a = (SpenWritingView.CAPTURE_BACKGROUND - ((int) ((clientWidth * c8177cM2109j.f34551d) + 0.5f))) - iM20946a;
            }
        } else {
            iM20946a = 0;
        }
        if (!z9) {
            if (z11) {
                m2105f(i11);
            }
            m2103d(false);
            scrollTo(iM20946a, 0);
            m2114o(iM20946a);
            return;
        }
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
        } else {
            Scroller scroller = this.f3348L;
            if (scroller == null || scroller.isFinished()) {
                scrollX = getScrollX();
            } else {
                scrollX = this.f3350M ? this.f3348L.getCurrX() : this.f3348L.getStartX();
                this.f3348L.abortAnimation();
                setScrollingCacheEnabled(false);
            }
            int i13 = scrollX;
            int scrollY = getScrollY();
            int i14 = iM20946a - i13;
            int i15 = 0 - scrollY;
            if (i14 == 0 && i15 == 0) {
                m2103d(false);
                m2116q();
                setScrollState(0);
            } else {
                setScrollingCacheEnabled(true);
                setScrollState(2);
                int clientWidth2 = getClientWidth();
                int i16 = clientWidth2 / 2;
                float f11 = clientWidth2;
                float f12 = i16;
                float fSin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i14) * 1.0f) / f11) - 0.5f) * 0.47123894f)) * f12) + f12;
                int iAbs2 = Math.abs(i12);
                if (iAbs2 > 0) {
                    iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
                } else {
                    this.f3366e.getClass();
                    iAbs = (int) (((Math.abs(i14) / ((f11 * 1.0f) + this.f3361V1)) + 1.0f) * 100.0f);
                }
                int iMin = Math.min(iAbs, SeslTokenTypography.FontWeight.basic_token_sys_font_weight_600_semibold);
                Scroller scroller2 = this.f3348L;
                if (scroller2 != null) {
                    scroller2.startScroll(i13, scrollY, i14, i15, iMin);
                }
                postInvalidateOnAnimation();
            }
        }
        if (z11) {
            m2105f(i11);
        }
    }

    /* JADX INFO: renamed from: v */
    public final boolean m2121v() {
        if (!this.f3360U2) {
            return false;
        }
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        return getLayoutDirection() == 1;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3368h2;
    }

    /* JADX INFO: renamed from: w */
    public final void m2122w(int i11, boolean z9) {
        this.f3375o2 = false;
        m2123x(i11, 0, z9, false);
    }

    /* JADX INFO: renamed from: x */
    public final void m2123x(int i11, int i12, boolean z9, boolean z11) {
        AbstractC8175a abstractC8175a = this.f3366e;
        if (abstractC8175a == null || abstractC8175a.mo14649c() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        ArrayList arrayList = this.f3363b;
        if (!z11 && this.f3367f == i11 && arrayList.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i11 < 0) {
            i11 = 0;
        } else if (i11 >= this.f3366e.mo14649c()) {
            i11 = this.f3366e.mo14649c() - 1;
        }
        int i13 = this.f3376p2;
        int i14 = this.f3367f;
        if (i11 > i14 + i13 || i11 < i14 - i13) {
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                ((C8177c) arrayList.get(i15)).f34550c = true;
            }
        }
        boolean z12 = this.f3367f != i11;
        if (!this.f3345I2) {
            m2117r(i11);
            m2120u(i11, i12, z9, z12);
        } else {
            this.f3367f = i11;
            if (z12) {
                m2105f(i11);
            }
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C8178d c8178d = new C8178d(context, attributeSet);
        c8178d.f34555c = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3333V2);
        c8178d.f34554b = typedArrayObtainStyledAttributes.getInteger(0, 48);
        typedArrayObtainStyledAttributes.recycle();
        return c8178d;
    }

    public void setPageMarginDrawable(int i11) {
        setPageMarginDrawable(getContext().getDrawable(i11));
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3363b = new ArrayList();
        this.f3364c = new C8177c();
        this.f3365d = new Rect();
        this.f3379s = -1;
        this.f3343H = null;
        this.f3371k2 = -3.4028235E38f;
        this.f3372l2 = Float.MAX_VALUE;
        this.f3376p2 = 1;
        this.f3383v2 = true;
        this.f3336A2 = -1;
        this.f3345I2 = true;
        this.f3353O2 = new RunnableC8139i(2, this);
        this.f3354P2 = 0;
        this.f3356Q2 = false;
        this.f3357R2 = false;
        this.f3358S2 = 0.5f;
        this.f3359T2 = -1;
        this.f3360U2 = false;
        m2110k(context);
    }
}
