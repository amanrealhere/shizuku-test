package com.google.android.material.appbar;

import a10.C0009b;
import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p005a4.RunnableC0104p;
import p012ab.C0201m;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p083d4.C3896m1;
import p083d4.InterfaceC3879h;
import p089da.AbstractC3985a;
import p117ea.AbstractC4220a;
import p142f8.C4652l;
import p143f9.C4679l;
import p144fa.AbstractC4712s;
import p144fa.AbstractC4713t;
import p144fa.AbstractC4719z;
import p144fa.C4696c;
import p144fa.C4697d;
import p144fa.C4698e;
import p144fa.C4700g;
import p144fa.C4702i;
import p144fa.C4706m;
import p144fa.C4718y;
import p144fa.InterfaceC4707n;
import p167g4.AbstractC5050c;
import p183h3.AbstractC5299c;
import p183h3.C5302f;
import p183h3.InterfaceC5297a;
import p183h3.InterfaceC5298b;
import p191hb.C5377i;
import p195hi.C5425e;
import p205i.AbstractC5542a;
import p257k3.AbstractC6317a;
import p320nb.AbstractC7520a;
import p420ra.AbstractC8939k;
import p453t3.EnumC9711a;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10238q8;
import p474u9.AbstractC10248r8;
import p522w9.AbstractC11216o1;
import p522w9.AbstractC11227oc;
import p545x9.AbstractC11660a6;
import p545x9.AbstractC11672b6;
import p545x9.AbstractC11770j8;
import p545x9.AbstractC11771j9;
import p545x9.AbstractC11782k8;
import p545x9.AbstractC11807m9;
import p545x9.AbstractC11902u8;
import p546xa.C12003t0;
import p600z.C12938f0;

/* JADX INFO: loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements InterfaceC5298b, InterfaceC5297a {

    /* JADX INFO: renamed from: U2 */
    public static final /* synthetic */ int f6851U2 = 0;

    /* JADX INFO: renamed from: A2 */
    public float f6852A2;

    /* JADX INFO: renamed from: B2 */
    public boolean f6853B2;

    /* JADX INFO: renamed from: C2 */
    public boolean f6854C2;

    /* JADX INFO: renamed from: D2 */
    public final boolean f6855D2;

    /* JADX INFO: renamed from: E2 */
    public float f6856E2;

    /* JADX INFO: renamed from: F2 */
    public int f6857F2;

    /* JADX INFO: renamed from: G2 */
    public int f6858G2;

    /* JADX INFO: renamed from: H */
    public ArrayList f6859H;

    /* JADX INFO: renamed from: H2 */
    public boolean f6860H2;

    /* JADX INFO: renamed from: I2 */
    public final boolean f6861I2;

    /* JADX INFO: renamed from: J2 */
    public int f6862J2;

    /* JADX INFO: renamed from: K2 */
    public Drawable f6863K2;

    /* JADX INFO: renamed from: L */
    public boolean f6864L;

    /* JADX INFO: renamed from: L2 */
    public int f6865L2;

    /* JADX INFO: renamed from: M */
    public boolean f6866M;

    /* JADX INFO: renamed from: M2 */
    public boolean f6867M2;

    /* JADX INFO: renamed from: N2 */
    public final Resources f6868N2;

    /* JADX INFO: renamed from: O2 */
    public ArrayList f6869O2;

    /* JADX INFO: renamed from: P2 */
    public boolean f6870P2;

    /* JADX INFO: renamed from: Q */
    public boolean f6871Q;

    /* JADX INFO: renamed from: Q2 */
    public final C4652l f6872Q2;

    /* JADX INFO: renamed from: R2 */
    public boolean f6873R2;

    /* JADX INFO: renamed from: S2 */
    public boolean f6874S2;

    /* JADX INFO: renamed from: T2 */
    public boolean f6875T2;

    /* JADX INFO: renamed from: V1 */
    public boolean f6876V1;

    /* JADX INFO: renamed from: a */
    public int f6877a;

    /* JADX INFO: renamed from: b */
    public int f6878b;

    /* JADX INFO: renamed from: c */
    public int f6879c;

    /* JADX INFO: renamed from: d */
    public int f6880d;

    /* JADX INFO: renamed from: e */
    public boolean f6881e;

    /* JADX INFO: renamed from: f */
    public int f6882f;

    /* JADX INFO: renamed from: h2 */
    public ColorStateList f6883h2;

    /* JADX INFO: renamed from: i2 */
    public int f6884i2;

    /* JADX INFO: renamed from: j2 */
    public WeakReference f6885j2;

    /* JADX INFO: renamed from: k2 */
    public ValueAnimator f6886k2;

    /* JADX INFO: renamed from: l2 */
    public ValueAnimator.AnimatorUpdateListener f6887l2;

    /* JADX INFO: renamed from: m2 */
    public final ArrayList f6888m2;

    /* JADX INFO: renamed from: n2 */
    public final LinkedHashSet f6889n2;

    /* JADX INFO: renamed from: o2 */
    public final long f6890o2;

    /* JADX INFO: renamed from: p2 */
    public final TimeInterpolator f6891p2;

    /* JADX INFO: renamed from: q2 */
    public int[] f6892q2;

    /* JADX INFO: renamed from: r2 */
    public int f6893r2;

    /* JADX INFO: renamed from: s */
    public C3896m1 f6894s;

    /* JADX INFO: renamed from: s2 */
    public Drawable f6895s2;

    /* JADX INFO: renamed from: t2 */
    public Integer f6896t2;

    /* JADX INFO: renamed from: u2 */
    public final float f6897u2;

    /* JADX INFO: renamed from: v2 */
    public Behavior f6898v2;

    /* JADX INFO: renamed from: w2 */
    public final int f6899w2;

    /* JADX INFO: renamed from: x2 */
    public boolean f6900x2;

    /* JADX INFO: renamed from: y2 */
    public boolean f6901y2;

    /* JADX INFO: renamed from: z2 */
    public float f6902z2;

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends AbstractC4713t {
        public ScrollingViewBehavior() {
        }

        /* JADX INFO: renamed from: w */
        public static AppBarLayout m3657w(List list) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = (View) list.get(i11);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // p183h3.AbstractC5299c
        /* JADX INFO: renamed from: b */
        public final boolean mo3658b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // p183h3.AbstractC5299c
        /* JADX INFO: renamed from: d */
        public boolean mo3659d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            AbstractC5299c abstractC5299c = ((C5302f) view2.getLayoutParams()).f24552a;
            if (abstractC5299c instanceof BaseBehavior) {
                int bottom = (((view2.getBottom() - view.getTop()) + ((BaseBehavior) abstractC5299c).f6904Y) + this.f23022e) - m12186v(view2);
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                view.offsetTopAndBottom(bottom);
            }
            if (!(view2 instanceof AppBarLayout)) {
                return false;
            }
            AppBarLayout appBarLayout = (AppBarLayout) view2;
            if (!appBarLayout.f6876V1) {
                return false;
            }
            appBarLayout.m3628t(appBarLayout.m3629u(view), !appBarLayout.f6864L);
            return false;
        }

        @Override // p183h3.AbstractC5299c
        /* JADX INFO: renamed from: e */
        public final void mo3660e(CoordinatorLayout coordinatorLayout, View view) {
            if (view instanceof AppBarLayout) {
                AbstractC3898n0.m11322h(coordinatorLayout, null);
            }
        }

        @Override // p183h3.AbstractC5299c
        /* JADX INFO: renamed from: n */
        public final boolean mo3661n(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z9) {
            AppBarLayout appBarLayoutM3657w = m3657w(coordinatorLayout.m800d(view));
            if (appBarLayoutM3657w != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect3 = this.f23020c;
                rect3.set(0, 0, width, height);
                if (!rect3.contains(rect2)) {
                    int i11 = AppBarLayout.f6851U2;
                    Log.d("AppBarLayout", "onRequestChildRectangleOnScreen appbar State=" + appBarLayoutM3657w.f6872Q2.f22831b);
                    if (appBarLayoutM3657w.m3618i(1)) {
                        appBarLayoutM3657w.m3627s(false, !z9, true);
                        return true;
                    }
                    if (appBarLayoutM3657w.m3618i(2)) {
                        appBarLayoutM3657w.m3624o(!z9);
                    }
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3985a.f20736u);
            this.f23023f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: d */
    public static C4706m m3609d(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            C4706m c4706m = new C4706m((LinearLayout.LayoutParams) layoutParams);
            c4706m.f23001a = 1;
            return c4706m;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C4706m c4706m2 = new C4706m((ViewGroup.MarginLayoutParams) layoutParams);
            c4706m2.f23001a = 1;
            return c4706m2;
        }
        C4706m c4706m3 = new C4706m(layoutParams);
        c4706m3.f23001a = 1;
        return c4706m3;
    }

    private float getHeightPercent() {
        if (!this.f6854C2) {
            return this.f6856E2;
        }
        float f11 = this.f6852A2;
        if (f11 != 0.0f) {
            return f11;
        }
        return 0.0f;
    }

    private int getWindowHeight() {
        return AbstractC4719z.m12201b(this);
    }

    /* JADX INFO: renamed from: r */
    public static String m3610r(Throwable th2, int i11) {
        StackTraceElement[] stackTrace = th2.getStackTrace();
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 1; i12 < stackTrace.length && i12 < 1 + i11; i12++) {
            sb2.append("\n  at ");
            sb2.append(stackTrace[i12].getClassName().substring(stackTrace[i12].getClassName().lastIndexOf(46) + 1));
            sb2.append('.');
            sb2.append(stackTrace[i12].getMethodName());
            sb2.append(':');
            sb2.append(stackTrace[i12].getLineNumber());
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public final void m3611a(InterfaceC4707n interfaceC4707n) {
        if (this.f6859H == null) {
            this.f6859H = new ArrayList();
        }
        if (interfaceC4707n == null || this.f6859H.contains(interfaceC4707n)) {
            return;
        }
        this.f6859H.add(interfaceC4707n);
    }

    /* JADX INFO: renamed from: b */
    public final int m3612b() {
        int windowHeight = getWindowHeight();
        float heightPercent = windowHeight * getHeightPercent();
        if (heightPercent == 0.0f) {
            if (!this.f6867M2) {
                float f11 = this.f6902z2;
                Log.i("AppBarLayout", "update InternalCollapsedHeight from updateInternalHeight() : " + f11);
                m3622m(f11, false);
            }
            heightPercent = this.f6902z2;
        }
        StringBuilder sb2 = new StringBuilder("[calculateInternalHeight] orientation:");
        Resources resources = this.f6868N2;
        sb2.append(resources.getConfiguration().orientation);
        sb2.append(", density:");
        AbstractC6317a.m14178v(sb2, resources.getConfiguration().densityDpi, ", windowHeight:", windowHeight, ", heightDp:");
        sb2.append(heightPercent);
        StringBuilder sb3 = new StringBuilder(sb2.toString());
        if (!this.f6854C2) {
            sb3.append(", [3]mHeightProportion : ");
            sb3.append(this.f6856E2);
            if (this.f6856E2 != 0.0f && this.f6862J2 != 0) {
                sb3.append(", [4]mProportionExtraHeight : ");
                sb3.append(this.f6862J2);
                heightPercent += this.f6862J2;
            }
        } else if (this.f6853B2) {
            sb3.append(", [1]mCustomHeightProportion : ");
            sb3.append(this.f6852A2);
        } else if (getLayoutParams() != null && getLayoutParams().height >= 0) {
            heightPercent = getLayoutParams().height;
            sb3.append(", [5]LayoutParamsHeight : ");
            sb3.append(getLayoutParams().height);
        }
        Log.i("AppBarLayout", sb3.toString());
        return (int) heightPercent;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C4706m generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C4706m c4706m = new C4706m(context, attributeSet);
        c4706m.f23001a = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3985a.f20717b);
        c4706m.f23001a = typedArrayObtainStyledAttributes.getInt(1, 0);
        c4706m.f23002b = typedArrayObtainStyledAttributes.getInt(0, 0) != 1 ? null : new C4679l(2);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            c4706m.f23003c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        return c4706m;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4706m;
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 8) {
            float axisValue = motionEvent.getAxisValue(9);
            boolean z9 = this.f6885j2 != null && canScrollVertically(-1);
            if (axisValue < 0.0f) {
                if (this.f6873R2) {
                    WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                    m3624o(isLaidOut());
                } else {
                    setExpanded(false);
                }
            } else if (axisValue > 0.0f && !z9) {
                setExpanded(!m3621l());
            }
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f6895s2 == null || getTopInset() <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(0.0f, -this.f6877a);
        this.f6895s2.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f6895s2;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3614e() {
        Behavior behavior = this.f6898v2;
        C1722f c1722fM3642G = (behavior == null || this.f6878b == -1 || this.f6882f != 0) ? null : behavior.m3642G(AbstractC5050c.f23777b, this);
        this.f6878b = -1;
        this.f6879c = -1;
        this.f6880d = -1;
        if (c1722fM3642G != null) {
            Behavior behavior2 = this.f6898v2;
            if (behavior2.f6907i2 != null) {
                return;
            }
            behavior2.f6907i2 = c1722fM3642G;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:34:0x009e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8 A[LOOP:0: B:35:0x00a2->B:37:0x00a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00da A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d7 A[SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public final void m3615f(final int i11) {
        int i12;
        int i13;
        EnumC9711a enumC9711a;
        int i14;
        AppBarLayout appBarLayout;
        ArrayList arrayList;
        int size;
        InterfaceC4707n interfaceC4707n;
        int i15;
        boolean z9;
        ArrayList<C12003t0> arrayList2;
        this.f6877a = i11;
        final int totalScrollRange = getTotalScrollRange();
        getHeight();
        C4652l c4652l = this.f6872Q2;
        int i16 = c4652l.f22831b;
        if (i11 == (-getHeight())) {
            i13 = 4;
        } else {
            float f11 = i11;
            if (f11 < (-getHeight()) + this.f6902z2) {
                i13 = 6;
            } else {
                if (f11 != (-getHeight()) + this.f6902z2) {
                    if (i11 < 0) {
                        i13 = 3;
                    } else {
                        i12 = i11 == 0 ? 1 : 0;
                    }
                    enumC9711a = EnumC9711a.APPBAR_OFFSET;
                    if (AbstractC11807m9.m21113a(enumC9711a)) {
                        AbstractC11807m9.m21114b("AppBarLayout", enumC9711a, new Function0() { // from class: fa.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i17 = AppBarLayout.f6851U2;
                                AppBarLayout appBarLayout2 = this.f22947a;
                                appBarLayout2.getClass();
                                return "onOffsetChanged offset=" + i11 + " height=" + appBarLayout2.getHeight() + " collapsedHeight=" + appBarLayout2.f6902z2 + " totalScrollRange=" + totalScrollRange;
                            }
                        });
                    }
                    if (i16 != i12 || this.f6875T2) {
                        i14 = i11;
                    } else {
                        EnumC9711a enumC9711a2 = EnumC9711a.APPBAR_NESTED;
                        if (AbstractC11807m9.m21113a(enumC9711a2)) {
                            this.f6875T2 = true;
                            i14 = i11;
                            AbstractC11807m9.m21114b("AppBarLayout", enumC9711a2, new C4696c(i16, i12, i14, 0, m3610r(new Throwable(), 12)));
                        } else {
                            i14 = i11;
                        }
                    }
                    if (i16 != i12) {
                        EnumC9711a enumC9711a3 = EnumC9711a.APPBAR_STATE;
                        int i17 = i14;
                        i15 = i12;
                        appBarLayout = this;
                        C4697d c4697d = new C4697d(appBarLayout, i16, i15, i17, 0);
                        i14 = i17;
                        AbstractC11807m9.m21114b("AppBarLayout", enumC9711a3, c4697d);
                        if ((i15 & 1) == 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        appBarLayout.m3628t(z9, true);
                        c4652l.f22831b = i15;
                        arrayList2 = appBarLayout.f6869O2;
                        if (arrayList2 != null) {
                            for (C12003t0 c12003t0 : arrayList2) {
                                c12003t0.f45695a.mo3713v(i16, i15, c12003t0.f45696b);
                            }
                        }
                    } else {
                        appBarLayout = this;
                    }
                    if (!appBarLayout.willNotDraw()) {
                        appBarLayout.postInvalidateOnAnimation();
                    }
                    arrayList = appBarLayout.f6859H;
                    if (arrayList != null) {
                        size = arrayList.size();
                        for (int i18 = 0; i18 < size; i18++) {
                            interfaceC4707n = (InterfaceC4707n) appBarLayout.f6859H.get(i18);
                            if (interfaceC4707n != null) {
                                interfaceC4707n.mo12182a(appBarLayout, i14);
                            }
                        }
                    }
                }
                i13 = 2;
            }
        }
        i12 = i13;
        enumC9711a = EnumC9711a.APPBAR_OFFSET;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            AbstractC11807m9.m21114b("AppBarLayout", enumC9711a, new Function0() { // from class: fa.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i19 = AppBarLayout.f6851U2;
                    AppBarLayout appBarLayout2 = this.f22947a;
                    appBarLayout2.getClass();
                    return "onOffsetChanged offset=" + i11 + " height=" + appBarLayout2.getHeight() + " collapsedHeight=" + appBarLayout2.f6902z2 + " totalScrollRange=" + totalScrollRange;
                }
            });
        }
        if (i16 != i12) {
            i14 = i11;
        } else {
            i14 = i11;
        }
        if (i16 != i12) {
            EnumC9711a enumC9711a4 = EnumC9711a.APPBAR_STATE;
            int i19 = i14;
            i15 = i12;
            appBarLayout = this;
            C4697d c4697d2 = new C4697d(appBarLayout, i16, i15, i19, 0);
            i14 = i19;
            AbstractC11807m9.m21114b("AppBarLayout", enumC9711a4, c4697d2);
            if ((i15 & 1) == 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            appBarLayout.m3628t(z9, true);
            c4652l.f22831b = i15;
            arrayList2 = appBarLayout.f6869O2;
            if (arrayList2 != null) {
                while (r11.hasNext()) {
                    c12003t0.f45695a.mo3713v(i16, i15, c12003t0.f45696b);
                }
            }
        } else {
            appBarLayout = this;
        }
        if (!appBarLayout.willNotDraw()) {
            appBarLayout.postInvalidateOnAnimation();
        }
        arrayList = appBarLayout.f6859H;
        if (arrayList != null) {
            size = arrayList.size();
            while (i18 < size) {
                interfaceC4707n = (InterfaceC4707n) appBarLayout.f6859H.get(i18);
                if (interfaceC4707n != null) {
                    interfaceC4707n.mo12182a(appBarLayout, i14);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m3616g() {
        int i11 = this.f6872Q2.f22831b;
        int i12 = this.f6882f;
        if ((i12 == 0 || (i12 & 256) != 0) && (i11 & 4) != 0) {
            this.f6882f = 256 | 8;
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "repositionAppBarOffset: state=", ", height=");
            sbM19444j.append(getHeight());
            sbM19444j.append(", collapsedHeight=");
            sbM19444j.append(this.f6902z2);
            sbM19444j.append(", set PENDING_ACTION_HIDE");
            Log.i("AppBarLayout", sbM19444j.toString());
            requestLayout();
            return;
        }
        if ((i12 == 0 || (i12 & 2) != 0) && i11 == 2) {
            this.f6882f = 2 | 8;
            StringBuilder sbM19444j2 = AbstractC10177l0.m19444j(i11, "repositionAppBarOffset: state=", ", height=");
            sbM19444j2.append(getHeight());
            sbM19444j2.append(", collapsedHeight=");
            sbM19444j2.append(this.f6902z2);
            sbM19444j2.append(", set PENDING_ACTION_COLLAPSED");
            Log.i("AppBarLayout", sbM19444j2.toString());
            requestLayout();
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C4706m c4706m = new C4706m(-1, -2);
        c4706m.f23001a = 1;
        return c4706m;
    }

    @Override // p183h3.InterfaceC5298b
    public AbstractC5299c getBehavior() {
        Behavior behavior = new Behavior();
        this.f6898v2 = behavior;
        return behavior;
    }

    public int getCurrentOrientation() {
        return this.f6857F2;
    }

    public int getDownNestedPreScrollRange() {
        int iMin;
        int minimumHeight;
        int i11 = this.f6879c;
        if (i11 != -1) {
            return i11;
        }
        if (this.f6867M2) {
            return (int) ((-getHeight()) + this.f6902z2);
        }
        int i12 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                C4706m c4706m = (C4706m) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = c4706m.f23001a;
                if ((i13 & 5) != 5) {
                    break;
                }
                int i14 = ((LinearLayout.LayoutParams) c4706m).topMargin + ((LinearLayout.LayoutParams) c4706m).bottomMargin;
                if ((i13 & 8) != 0) {
                    minimumHeight = childAt.getMinimumHeight();
                } else {
                    if ((i13 & 2) != 0) {
                        minimumHeight = measuredHeight - childAt.getMinimumHeight();
                    } else {
                        iMin = i14 + measuredHeight;
                    }
                    if (childCount == 0 && childAt.getFitsSystemWindows()) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                    i12 += iMin;
                }
                iMin = minimumHeight + i14;
                if (childCount == 0) {
                    iMin = Math.min(iMin, measuredHeight - getTopInset());
                }
                i12 += iMin;
            }
        }
        int iMax = Math.max(0, i12);
        this.f6879c = iMax;
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    public int getDownNestedScrollRange() {
        int minimumHeight;
        int i11;
        int i12 = this.f6880d;
        if (i12 != -1) {
            return i12;
        }
        int childCount = getChildCount();
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                C4706m c4706m = (C4706m) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) c4706m).topMargin + ((LinearLayout.LayoutParams) c4706m).bottomMargin + childAt.getMeasuredHeight();
                int i15 = c4706m.f23001a;
                if ((i15 & 1) == 0) {
                    break;
                }
                i13 += measuredHeight;
                if ((i15 & 2) != 0) {
                    if (this.f6873R2) {
                        minimumHeight = childAt.getMinimumHeight();
                    } else if (childAt instanceof CollapsingToolbarLayout) {
                        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) childAt;
                        View view = collapsingToolbarLayout.f6950c;
                        if (view == null) {
                            i11 = 0;
                        } else {
                            View view2 = collapsingToolbarLayout.f6951d;
                            if (view2 != null && view2 != collapsingToolbarLayout) {
                                view = view2;
                            }
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                i11 = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                            } else {
                                i11 = 0;
                            }
                        }
                        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                        minimumHeight = collapsingToolbarLayout.getMinimumHeight() - i11;
                    } else {
                        WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
                        minimumHeight = childAt.getMinimumHeight();
                    }
                    i13 -= minimumHeight;
                    break;
                }
            }
        }
        int iMax = Math.max(0, i13);
        this.f6880d = iMax;
        return iMax;
    }

    public boolean getIsMouse() {
        return this.f6870P2;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f6884i2;
    }

    public C5377i getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof C5377i) {
            return (C5377i) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int minimumHeight = getMinimumHeight();
        if (minimumHeight != 0) {
            int i11 = (minimumHeight * 2) + topInset;
            return i11 < getHeight() ? i11 : minimumHeight + topInset;
        }
        int childCount = getChildCount();
        int minimumHeight2 = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
        if (minimumHeight2 == 0) {
            return getHeight() / 3;
        }
        int i12 = (minimumHeight2 * 2) + topInset;
        return i12 < getHeight() ? i12 : minimumHeight2 + topInset;
    }

    public int getPendingAction() {
        return this.f6882f;
    }

    public Drawable getStatusBarForeground() {
        return this.f6895s2;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        C3896m1 c3896m1 = this.f6894s;
        if (c3896m1 != null) {
            return c3896m1.m11312d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int minimumHeight;
        int i11 = this.f6878b;
        if (i11 != -1) {
            return i11;
        }
        int childCount = getChildCount();
        int iM3612b = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                C4706m c4706m = (C4706m) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = c4706m.f23001a;
                if ((i13 & 1) == 0) {
                    break;
                }
                int topInset = measuredHeight + ((LinearLayout.LayoutParams) c4706m).topMargin + ((LinearLayout.LayoutParams) c4706m).bottomMargin + iM3612b;
                if (i12 == 0 && childAt.getFitsSystemWindows()) {
                    topInset -= getTopInset();
                }
                iM3612b = topInset;
                if ((i13 & 2) != 0) {
                    if (!this.f6873R2) {
                        if (this.f6867M2) {
                            minimumHeight = (int) this.f6902z2;
                        } else {
                            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                            minimumHeight = childAt.getMinimumHeight();
                        }
                        iM3612b -= minimumHeight;
                        break;
                    }
                    iM3612b = m3612b() - ((int) this.f6902z2);
                    break;
                }
            }
        }
        int iMax = Math.max(0, iM3612b);
        this.f6878b = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m3617h() {
        int i11 = this.f6899w2;
        if (i11 != 1) {
            if (i11 == 2) {
                return false;
            }
            if (!m3618i(4)) {
                return this.f6874S2;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m3618i(int i11) {
        return (this.f6872Q2.f22831b & i11) != 0;
    }

    /* JADX INFO: renamed from: j */
    public final void m3619j(boolean z9) {
        if (this.f6874S2 != z9) {
            AbstractC11807m9.m21114b("AppBarLayout", EnumC9711a.APPBAR_STATE, new C4698e(this, z9, 0));
        }
        this.f6874S2 = z9;
        if (!z9 && m3621l() && this.f6860H2) {
            m3627s(false, false, true);
        }
        this.f6860H2 = false;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m3620k() {
        return this.f6871Q || this.f6902z2 == ((float) getHeight()) || getHeightPercent() == 0.0f;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m3621l() {
        return this.f6873R2 && ((float) getBottom()) < this.f6902z2;
    }

    /* JADX INFO: renamed from: m */
    public final void m3622m(final float f11, final boolean z9) {
        boolean z11 = this.f6902z2 != f11;
        AbstractC11807m9.m21114b("AppBarLayout", EnumC9711a.APPBAR_HEIGHT, new Function0() { // from class: fa.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = AppBarLayout.f6851U2;
                StringBuilder sb2 = new StringBuilder("seslSetCollapsedHeight ");
                AbstractC2834b.m8481B(sb2, this.f22944a.f6902z2, " -> ", f11, " byUser=");
                sb2.append(z9);
                sb2.append(" repositionOffset=true");
                return sb2.toString();
            }
        });
        this.f6878b = -1;
        this.f6867M2 = z9;
        this.f6902z2 = f11;
        if (z11) {
            m3616g();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m3623n(float f11, boolean z9) {
        if (f11 > 1.0f) {
            Log.e("AppBarLayout", "Height proportion float range is 0..1");
            return;
        }
        Log.i("AppBarLayout", "seslSetCustomHeightProportion: useCustomHeight = " + z9 + ", heightProportion = " + f11);
        this.f6854C2 = z9;
        this.f6853B2 = z9;
        this.f6852A2 = f11;
        m3631w();
        requestLayout();
    }

    /* JADX INFO: renamed from: o */
    public final void m3624o(boolean z9) {
        if (m3617h()) {
            m3625p(z9);
            return;
        }
        EnumC9711a category = EnumC9711a.APPBAR_STATE;
        AbstractC6405j.m14278f(category, "category");
        if (AbstractC11807m9.m21113a(category)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(category.m18994b());
            sb2.append("] ");
            sb2.append("seslSetHide(animate=" + z9 + ") blocked canChangeToHideState=false");
            Log.d("AppBarLayout", sb2.toString());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof C5377i) {
            AbstractC11216o1.m20513b(this, (C5377i) background);
        }
        AbstractC11807m9.m21115c();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x011e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0122  */
    /* JADX WARN: Code duplicated, block: B:51:0x0127  */
    /* JADX WARN: Code duplicated, block: B:52:0x012b  */
    /* JADX WARN: Code duplicated, block: B:54:0x012f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0133  */
    /* JADX WARN: Code duplicated, block: B:72:0x0182  */
    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        AbstractC11807m9.m21115c();
        Drawable drawable = this.f6863K2;
        Resources resources = this.f6868N2;
        if (drawable != null) {
            setBackgroundDrawable(drawable == getBackground() ? this.f6863K2 : getBackground());
        } else if (getBackground() != null) {
            Drawable background = getBackground();
            this.f6863K2 = background;
            setBackgroundDrawable(background);
        } else {
            this.f6863K2 = null;
            setBackgroundColor(resources.getColor(AbstractC11782k8.m21089a(getContext()) ? R.color.sesl_action_bar_background_color_light : R.color.sesl_action_bar_background_color_dark));
        }
        if (this.f6858G2 != configuration.screenHeightDp || this.f6857F2 != configuration.orientation) {
            boolean z9 = this.f6855D2;
            if (!z9 && !this.f6867M2) {
                Log.i("AppBarLayout", "Update bottom padding");
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.sesl_extended_appbar_bottom_padding);
                this.f6865L2 = dimensionPixelSize;
                setPadding(0, 0, 0, dimensionPixelSize);
                m3622m(AbstractC11770j8.m21079a(getContext()) + this.f6865L2, false);
            } else if (z9 && this.f6865L2 == 0 && !this.f6867M2) {
                m3622m(AbstractC11770j8.m21079a(getContext()), false);
            }
        }
        if (!this.f6853B2) {
            this.f6856E2 = AbstractC4719z.m12200a(getContext());
        }
        m3631w();
        Log.i("AppBarLayout", "onConfigurationChanged : mCollapsedHeight = " + this.f6902z2 + ", mHeightProportion = " + this.f6856E2 + ", mHasSuggestion = false, mUseCollapsedHeight = " + this.f6867M2);
        if (this.f6873R2) {
            C4652l c4652l = this.f6872Q2;
            if (c4652l.f22831b == 1) {
                Context context = getContext();
                Object obj = Boolean.TRUE;
                AbstractC6405j.m14278f(context, "context");
                int i11 = context.getResources().getConfiguration().smallestScreenWidthDp;
                int i12 = (int) (context.getResources().getDisplayMetrics().heightPixels / context.getResources().getDisplayMetrics().density);
                if (!obj.equals(obj) ? i11 < 600 && i12 > 751 : i12 > 562) {
                    m3627s(false, false, true);
                } else if (c4652l.f22831b != 0) {
                    if (c4652l.f22831b == 4) {
                        m3624o(false);
                    } else if (this.f6871Q) {
                        m3627s(false, false, true);
                    } else {
                        m3627s(true, false, true);
                    }
                }
            } else if (c4652l.f22831b != 0) {
                if (c4652l.f22831b == 4) {
                    m3624o(false);
                } else if (this.f6871Q) {
                    m3627s(false, false, true);
                } else {
                    m3627s(true, false, true);
                }
            }
        } else if (this.f6871Q) {
            m3627s(false, false, true);
        } else {
            Context context2 = getContext();
            Object obj2 = Boolean.TRUE;
            AbstractC6405j.m14278f(context2, "context");
            int i13 = context2.getResources().getConfiguration().smallestScreenWidthDp;
            int i14 = (int) (context2.getResources().getDisplayMetrics().heightPixels / context2.getResources().getDisplayMetrics().density);
            if (!obj2.equals(obj2) ? i13 < 600 && i14 > 751 : i14 > 562) {
                m3627s(false, false, true);
            } else if (this.f6857F2 == 1 && configuration.orientation == 2) {
                m3627s(false, false, true);
            } else {
                m3627s(true, false, true);
            }
        }
        int i15 = this.f6857F2;
        int i16 = configuration.orientation;
        if (i15 != i16) {
            this.f6860H2 = true;
        }
        this.f6857F2 = i16;
        this.f6858G2 = configuration.screenHeightDp;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i11) {
        if (this.f6892q2 == null) {
            this.f6892q2 = new int[4];
        }
        int[] iArr = this.f6892q2;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + iArr.length);
        boolean z9 = this.f6866M;
        int i12 = R.attr.state_liftable;
        if (!z9) {
            i12 = -R.attr.state_liftable;
        }
        iArr[0] = i12;
        int i13 = R.attr.state_lifted;
        if (!z9 || !this.f6871Q) {
            i13 = -R.attr.state_lifted;
        }
        iArr[1] = i13;
        int i14 = R.attr.state_collapsible;
        if (!z9) {
            i14 = -R.attr.state_collapsible;
        }
        iArr[2] = i14;
        int i15 = R.attr.state_collapsed;
        if (!z9 || !this.f6871Q) {
            i15 = -R.attr.state_collapsed;
        }
        iArr[3] = i15;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference = this.f6885j2;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f6885j2 = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        super.onLayout(z9, i11, i12, i13, i14);
        boolean z11 = true;
        if (getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int topInset = getTopInset();
                for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt2 = getChildAt(childCount);
                    WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                    childAt2.offsetTopAndBottom(topInset);
                }
            }
        }
        if (this.f6900x2) {
            m3614e();
            this.f6900x2 = false;
        }
        this.f6881e = false;
        int childCount2 = getChildCount();
        for (int i15 = 0; i15 < childCount2; i15++) {
            if (((C4706m) getChildAt(i15).getLayoutParams()).f23003c != null) {
                this.f6881e = true;
                break;
            }
        }
        Drawable drawable = this.f6895s2;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f6864L) {
            return;
        }
        if (!this.f6876V1) {
            int childCount3 = getChildCount();
            int i16 = 0;
            while (true) {
                if (i16 >= childCount3) {
                    z11 = false;
                    break;
                }
                int i17 = ((C4706m) getChildAt(i16).getLayoutParams()).f23001a;
                if ((i17 & 1) == 1 && (i17 & 10) != 0) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        if (this.f6866M != z11) {
            this.f6866M = z11;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        m3631w();
        if (getLayoutParams().height >= 0) {
            super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(getLayoutParams().height, 1073741824));
            if (this.f6882f == 256 && getHeight() > 0 && getHeight() != getLayoutParams().height && getTop() == (-getHeight()) + this.f6902z2) {
                Log.i("AppBarLayout", "Height changed and refresh collapsed offset");
                this.f6882f = 10;
            }
        } else {
            super.onMeasure(i11, i12);
        }
        int mode = View.MeasureSpec.getMode(i12);
        if (mode != 1073741824 && getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int measuredHeight = getMeasuredHeight();
                if (mode == Integer.MIN_VALUE) {
                    measuredHeight = AbstractC11660a6.m20947b(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i12));
                } else if (mode == 0) {
                    measuredHeight += getTopInset();
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        m3614e();
    }

    /* JADX INFO: renamed from: p */
    public final void m3625p(boolean z9) {
        EnumC9711a category = EnumC9711a.APPBAR_API;
        AbstractC6405j.m14278f(category, "category");
        if (AbstractC11807m9.m21113a(category)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(category.m18994b());
            sb2.append("] ");
            sb2.append("seslSetHide(animate=" + z9 + ", force=true)");
            Log.d("AppBarLayout", sb2.toString());
        }
        EnumC9711a enumC9711a = EnumC9711a.APPBAR_NESTED;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            String strM3610r = m3610r(new Throwable(), 8);
            if (AbstractC11807m9.m21113a(enumC9711a)) {
                StringBuilder sb3 = new StringBuilder("[");
                sb3.append(enumC9711a.m18994b());
                sb3.append("] ");
                sb3.append("seslSetHide caller=" + strM3610r);
                Log.d("AppBarLayout", sb3.toString());
            }
        }
        m3617h();
        m3628t(true, true);
        this.f6882f = (z9 ? 4 : 0) | 264;
        requestLayout();
    }

    /* JADX INFO: renamed from: q */
    public final void m3626q(int i11) {
        if (this.f6862J2 != i11) {
            AbstractC10177l0.m19454t(i11, "seslSetProportionExtraHeight=", "AppBarLayout");
            this.f6862J2 = i11;
            m3631w();
            if (this.f6872Q2.f22831b == 2) {
                this.f6882f = 2;
            }
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (getTop() < 0) {
            setExpanded(true);
        }
        super.requestChildFocus(view, view2);
    }

    /* JADX INFO: renamed from: s */
    public final void m3627s(final boolean z9, final boolean z11, final boolean z12) {
        AbstractC11807m9.m21114b("AppBarLayout", EnumC9711a.APPBAR_STATE, new Function0() { // from class: fa.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = AppBarLayout.f6851U2;
                return "setExpanded expanded=" + z9 + " animate=" + z11 + " force=" + z12 + " state=0x" + Integer.toHexString(this.f22963a.f6872Q2.f22831b);
            }
        });
        EnumC9711a enumC9711a = EnumC9711a.APPBAR_NESTED;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            String strM3610r = m3610r(new Throwable(), 8);
            if (AbstractC11807m9.m21113a(enumC9711a)) {
                StringBuilder sb2 = new StringBuilder("[");
                sb2.append(enumC9711a.m18994b());
                sb2.append("] ");
                sb2.append("setExpanded caller=" + strM3610r);
                Log.d("AppBarLayout", sb2.toString());
            }
        }
        m3628t(!z9, true);
        if (z9) {
            this.f6882f = 1;
        } else {
            this.f6882f = 2;
        }
        this.f6882f |= (z11 ? 4 : 0) | (z12 ? 8 : 0);
        requestLayout();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        C5377i c5377i;
        AppBarLayout appBarLayout;
        ColorStateList colorStateList;
        Context context = getContext();
        Integer numValueOf = null;
        if (drawable instanceof C5377i) {
            c5377i = (C5377i) drawable;
        } else {
            ColorStateList colorStateListM20957a = AbstractC11672b6.m20957a(drawable);
            if (colorStateListM20957a == null) {
                c5377i = null;
            } else {
                C5377i c5377i2 = new C5377i();
                c5377i2.m12882j(colorStateListM20957a);
                c5377i = c5377i2;
            }
        }
        if (c5377i == null || (colorStateList = c5377i.f24931b.f24906d) == null) {
            appBarLayout = this;
        } else {
            this.f6893r2 = colorStateList.getDefaultColor();
            ColorStateList colorStateList2 = this.f6883h2;
            if (colorStateList2 != null) {
                Context context2 = getContext();
                TypedValue typedValueM19507a = AbstractC10238q8.m19507a(context2, R.attr.colorSurface);
                if (typedValueM19507a != null) {
                    int i11 = typedValueM19507a.resourceId;
                    numValueOf = Integer.valueOf(i11 != 0 ? context2.getColor(i11) : typedValueM19507a.data);
                }
                appBarLayout = this;
                appBarLayout.f6887l2 = new C5425e(appBarLayout, colorStateList2, c5377i, numValueOf, 4);
            } else {
                appBarLayout = this;
                c5377i.m12879g(context);
                appBarLayout.f6887l2 = new C0201m(5, appBarLayout, c5377i);
            }
            drawable = c5377i;
        }
        super.setBackground(drawable);
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        super.setElevation(f11);
        Drawable background = getBackground();
        if (background instanceof C5377i) {
            ((C5377i) background).m12881i(f11);
        }
    }

    public void setExpanded(boolean z9) {
        m3627s(z9, isLaidOut(), true);
    }

    public void setLiftOnScroll(boolean z9) {
        this.f6876V1 = z9;
    }

    public void setLiftOnScrollColor(ColorStateList colorStateList) {
        if (this.f6883h2 != colorStateList) {
            this.f6883h2 = colorStateList;
            setBackground(getBackground());
        }
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f6884i2 = -1;
        if (view != null) {
            this.f6885j2 = new WeakReference(view);
            return;
        }
        WeakReference weakReference = this.f6885j2;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f6885j2 = null;
    }

    public void setLiftOnScrollTargetViewId(int i11) {
        this.f6884i2 = i11;
        WeakReference weakReference = this.f6885j2;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f6885j2 = null;
    }

    public void setLiftableOverrideEnabled(boolean z9) {
        this.f6864L = z9;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i11) {
        if (i11 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i11);
    }

    public void setPendingAction(int i11) {
        this.f6882f = i11;
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f6895s2;
        if (drawable2 != drawable) {
            Integer numValueOf = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f6895s2 = drawableMutate;
            if (drawableMutate instanceof C5377i) {
                numValueOf = Integer.valueOf(((C5377i) drawableMutate).f24941m2);
            } else {
                ColorStateList colorStateListM20957a = AbstractC11672b6.m20957a(drawableMutate);
                if (colorStateListM20957a != null) {
                    numValueOf = Integer.valueOf(colorStateListM20957a.getDefaultColor());
                }
            }
            this.f6896t2 = numValueOf;
            Drawable drawable3 = this.f6895s2;
            boolean z9 = false;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f6895s2.setState(getDrawableState());
                }
                this.f6895s2.setLayoutDirection(getLayoutDirection());
                this.f6895s2.setVisible(getVisibility() == 0, false);
                this.f6895s2.setCallback(this);
            }
            if (this.f6895s2 != null && getTopInset() > 0) {
                z9 = true;
            }
            setWillNotDraw(!z9);
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i11) {
        setStatusBarForeground(new ColorDrawable(i11));
    }

    public void setStatusBarForegroundResource(int i11) {
        setStatusBarForeground(AbstractC11227oc.m20516a(getContext(), i11));
    }

    @Deprecated
    public void setTargetElevation(float f11) {
        AbstractC4719z.m12202c(this, f11);
    }

    public void setUseFloatingToolbar(boolean z9) {
        Log.i("AppBarLayout", "setUseFloatingToolbar " + z9);
        this.f6873R2 = z9;
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        boolean z9 = i11 == 0;
        Drawable drawable = this.f6895s2;
        if (drawable != null) {
            drawable.setVisible(z9, false);
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m3628t(boolean z9, boolean z11) {
        if (!z11 || this.f6871Q == z9) {
            return false;
        }
        this.f6871Q = z9;
        refreshDrawableState();
        if (!(getBackground() instanceof C5377i)) {
            return true;
        }
        if (this.f6883h2 != null) {
            m3630v(z9 ? 0.0f : 1.0f, z9 ? 1.0f : 0.0f);
            return true;
        }
        if (!this.f6876V1) {
            return true;
        }
        float f11 = this.f6897u2;
        m3630v(z9 ? 0.0f : f11, z9 ? f11 : 0.0f);
        return true;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m3629u(View view) {
        int i11;
        if (this.f6885j2 == null && (i11 = this.f6884i2) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i11) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f6884i2);
            }
            if (viewFindViewById != null) {
                this.f6885j2 = new WeakReference(viewFindViewById);
            }
        }
        WeakReference weakReference = this.f6885j2;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public final void m3630v(float f11, float f12) {
        ValueAnimator valueAnimator = this.f6886k2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, f12);
        this.f6886k2 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f6890o2);
        this.f6886k2.setInterpolator(this.f6891p2);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f6887l2;
        if (animatorUpdateListener != null) {
            this.f6886k2.addUpdateListener(animatorUpdateListener);
        }
        this.f6886k2.start();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f6895s2;
    }

    /* JADX INFO: renamed from: w */
    public final void m3631w() {
        int iM3612b = m3612b();
        if (getHeight() != iM3612b) {
            this.f6878b = -1;
            if (this.f6882f == 256 && getTop() == getHeight() - this.f6902z2) {
                this.f6882f = 10;
                requestLayout();
            } else {
                m3616g();
            }
        }
        boolean z9 = this.f6854C2;
        if (!z9 || (z9 && this.f6853B2)) {
            try {
                C5302f c5302f = (C5302f) getLayoutParams();
                ((ViewGroup.MarginLayoutParams) c5302f).height = iM3612b;
                setLayoutParams(c5302f);
            } catch (ClassCastException e2) {
                Log.e("AppBarLayout", Log.getStackTraceString(e2));
            }
        }
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.appBarLayoutStyle);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m3609d(layoutParams);
    }

    public AppBarLayout(Context context, AttributeSet attributeSet, int i11) {
        super(AbstractC7520a.m16047a(context, attributeSet, i11, R.style.Widget_Design_AppBarLayout), attributeSet, i11);
        this.f6878b = -1;
        this.f6879c = -1;
        this.f6880d = -1;
        this.f6882f = 0;
        this.f6871Q = false;
        this.f6888m2 = new ArrayList();
        this.f6889n2 = new LinkedHashSet();
        this.f6899w2 = 0;
        int i12 = 1;
        this.f6900x2 = true;
        this.f6901y2 = false;
        this.f6861I2 = true;
        this.f6862J2 = 0;
        this.f6865L2 = 0;
        this.f6867M2 = false;
        this.f6870P2 = false;
        this.f6873R2 = true;
        this.f6874S2 = true;
        this.f6875T2 = false;
        Context context2 = getContext();
        setOrientation(1);
        int iM21081a = AbstractC11771j9.m21081a("sesl.debug.material.appbarlayout");
        if (iM21081a != -1) {
            this.f6899w2 = iM21081a & 3;
        }
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        TypedArray typedArrayM18235e = AbstractC8939k.m18235e(context3, attributeSet, AbstractC4719z.f23034a, i11, R.style.Widget_Design_AppBarLayout, new int[0]);
        try {
            if (typedArrayM18235e.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, typedArrayM18235e.getResourceId(0, 0)));
            }
            typedArrayM18235e.recycle();
            TypedArray typedArrayM18235e2 = AbstractC8939k.m18235e(context2, attributeSet, AbstractC3985a.f20716a, i11, R.style.Widget_Design_AppBarLayout, new int[0]);
            C4652l c4652l = new C4652l(i12);
            c4652l.f22831b = 0;
            this.f6872Q2 = c4652l;
            Resources resources = getResources();
            this.f6868N2 = resources;
            boolean zM21089a = AbstractC11782k8.m21089a(context2);
            if (typedArrayM18235e2.hasValue(0)) {
                Drawable drawable = typedArrayM18235e2.getDrawable(0);
                this.f6863K2 = drawable;
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                setBackground(drawable);
            } else {
                this.f6863K2 = null;
                setBackgroundColor(resources.getColor(zM21089a ? R.color.sesl_action_bar_background_color_light : R.color.sesl_action_bar_background_color_dark));
            }
            this.f6883h2 = AbstractC10248r8.m19518a(context2, typedArrayM18235e2, 7);
            this.f6890o2 = AbstractC11902u8.m21296c(context2, R.attr.motionDurationMedium2, getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.f6891p2 = AbstractC11902u8.m21297d(context2, R.attr.motionEasingStandardInterpolator, AbstractC4220a.f21339a);
            if (typedArrayM18235e2.hasValue(5)) {
                m3627s(typedArrayM18235e2.getBoolean(5, false), false, false);
            } else {
                Boolean bool = Boolean.FALSE;
                int i13 = context2.getResources().getConfiguration().smallestScreenWidthDp;
                int i14 = (int) (context2.getResources().getDisplayMetrics().heightPixels / context2.getResources().getDisplayMetrics().density);
                if (!bool.equals(Boolean.TRUE) ? !(i13 < 600 && i14 > 751) : i14 <= 562) {
                    m3627s(false, false, false);
                }
            }
            if (typedArrayM18235e2.hasValue(10) && typedArrayM18235e2.getBoolean(10, false)) {
                m3625p(false);
            }
            if (typedArrayM18235e2.hasValue(4)) {
                AbstractC4719z.m12202c(this, typedArrayM18235e2.getDimensionPixelSize(4, 0));
            }
            setBackground(typedArrayM18235e2.getDrawable(0));
            if (typedArrayM18235e2.hasValue(11)) {
                this.f6854C2 = typedArrayM18235e2.getBoolean(11, false);
            }
            if (typedArrayM18235e2.hasValue(9)) {
                this.f6853B2 = true;
                this.f6852A2 = typedArrayM18235e2.getFloat(9, 0.39f);
            } else {
                this.f6853B2 = false;
                this.f6852A2 = 0.39f;
            }
            this.f6856E2 = AbstractC4719z.m12200a(getContext());
            int i15 = 12;
            if (typedArrayM18235e2.hasValue(12)) {
                this.f6855D2 = typedArrayM18235e2.getBoolean(12, false);
            }
            if (this.f6855D2) {
                this.f6865L2 = typedArrayM18235e2.getDimensionPixelSize(1, 0);
            } else {
                this.f6865L2 = resources.getDimensionPixelOffset(R.dimen.sesl_extended_appbar_bottom_padding);
            }
            setPadding(0, 0, 0, this.f6865L2);
            float fM21079a = AbstractC11770j8.m21079a(getContext()) + this.f6865L2;
            this.f6902z2 = fM21079a;
            m3622m(fM21079a, false);
            if (typedArrayM18235e2.hasValue(4)) {
                AbstractC4719z.m12202c(this, typedArrayM18235e2.getDimensionPixelSize(4, 0));
            }
            if (typedArrayM18235e2.hasValue(3)) {
                setKeyboardNavigationCluster(typedArrayM18235e2.getBoolean(3, false));
            }
            if (typedArrayM18235e2.hasValue(2)) {
                setTouchscreenBlocksFocus(typedArrayM18235e2.getBoolean(2, false));
            }
            this.f6897u2 = getResources().getDimension(R.dimen.design_appbar_elevation);
            this.f6876V1 = typedArrayM18235e2.getBoolean(6, false);
            this.f6884i2 = typedArrayM18235e2.getResourceId(8, -1);
            this.f6873R2 = typedArrayM18235e2.getBoolean(13, true);
            setStatusBarForeground(typedArrayM18235e2.getDrawable(14));
            typedArrayM18235e2.recycle();
            C0009b c0009b = new C0009b(i15, this);
            WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
            AbstractC3880h0.m11279i(this, c0009b);
            this.f6857F2 = resources.getConfiguration().orientation;
            this.f6858G2 = resources.getConfiguration().screenHeightDp;
            Log.i("AppBarLayout", "Init : mUseCustomHeight = " + this.f6854C2 + ", mCustomHeightProportion = " + this.f6852A2 + ", mHeightProportion = " + this.f6856E2 + ", mUseCustomPadding = " + this.f6855D2 + ", mCurrentScreenHeight = " + this.f6858G2);
        } catch (Throwable th2) {
            typedArrayM18235e.recycle();
            throw th2;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        C4706m c4706m = new C4706m(-1, -2);
        c4706m.f23001a = 1;
        return c4706m;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m3609d(layoutParams);
    }

    public static class BaseBehavior<T extends AppBarLayout> extends AbstractC4712s {

        /* JADX INFO: renamed from: V1 */
        public ValueAnimator f6903V1;

        /* JADX INFO: renamed from: Y */
        public int f6904Y;

        /* JADX INFO: renamed from: Z */
        public int f6905Z;

        /* JADX INFO: renamed from: h2 */
        public boolean f6906h2;

        /* JADX INFO: renamed from: i2 */
        public C1722f f6907i2;

        /* JADX INFO: renamed from: j2 */
        public WeakReference f6908j2;

        /* JADX INFO: renamed from: k2 */
        public AbstractC1720d f6909k2;

        /* JADX INFO: renamed from: l2 */
        public boolean f6910l2;

        /* JADX INFO: renamed from: m2 */
        public boolean f6911m2;

        /* JADX INFO: renamed from: n2 */
        public boolean f6912n2;

        /* JADX INFO: renamed from: o2 */
        public float f6913o2;

        /* JADX INFO: renamed from: p2 */
        public float f6914p2;

        /* JADX INFO: renamed from: q2 */
        public boolean f6915q2;

        /* JADX INFO: renamed from: r2 */
        public boolean f6916r2;

        /* JADX INFO: renamed from: s2 */
        public int f6917s2;

        /* JADX INFO: renamed from: t2 */
        public float f6918t2;

        /* JADX INFO: renamed from: u2 */
        public boolean f6919u2;

        /* JADX INFO: renamed from: v2 */
        public boolean f6920v2;

        /* JADX INFO: renamed from: w2 */
        public boolean f6921w2;

        public BaseBehavior() {
            this.f23018f = -1;
            this.f23010H = -1;
            this.f6906h2 = true;
            this.f6910l2 = false;
            this.f6911m2 = false;
            this.f6912n2 = true;
            this.f6915q2 = false;
            this.f6917s2 = -1;
            this.f6918t2 = 0.0f;
            this.f6919u2 = false;
            this.f6920v2 = false;
            this.f6921w2 = false;
        }

        /* JADX INFO: renamed from: B */
        public static int m3632B(AppBarLayout appBarLayout, int i11) {
            int paddingBottom = i11 + (appBarLayout.f6871Q ? appBarLayout.getPaddingBottom() : 0);
            int childCount = appBarLayout.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = appBarLayout.getChildAt(i12);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                C4706m c4706m = (C4706m) childAt.getLayoutParams();
                if ((c4706m.f23001a & 32) == 32) {
                    top -= ((LinearLayout.LayoutParams) c4706m).topMargin;
                    bottom += ((LinearLayout.LayoutParams) c4706m).bottomMargin;
                }
                int i13 = -paddingBottom;
                if (top <= i13 && bottom >= i13) {
                    return i12;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: C */
        public static int m3633C(AppBarLayout appBarLayout) {
            if (!appBarLayout.f6873R2) {
                return appBarLayout.getTopInset() + (-appBarLayout.getDownNestedScrollRange());
            }
            if (!appBarLayout.m3617h()) {
                return (int) ((-appBarLayout.getHeight()) + appBarLayout.f6902z2);
            }
            return appBarLayout.getTopInset() + (-appBarLayout.getHeight());
        }

        /* JADX INFO: renamed from: H */
        public static String m3634H() {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 2; i11 < stackTrace.length && i11 < 7; i11++) {
                sb2.append(stackTrace[i11].getMethodName());
                sb2.append(':');
                sb2.append(stackTrace[i11].getLineNumber());
                sb2.append(' ');
            }
            return sb2.toString().trim();
        }

        /* JADX INFO: renamed from: I */
        public static String m3635I(View view) {
            String str;
            if (view == null) {
                return "null";
            }
            if (view.getId() != -1) {
                try {
                    str = "#" + view.getResources().getResourceEntryName(view.getId());
                } catch (Resources.NotFoundException unused) {
                    str = "#0x" + Integer.toHexString(view.getId());
                }
            } else {
                str = "";
            }
            return view.getClass().getSimpleName() + str + com.samsung.android.sdk.scs.base.utils.Log.TAG_SEPARATOR + Integer.toHexString(System.identityHashCode(view));
        }

        /* JADX WARN: Code duplicated, block: B:6:0x0015  */
        /* JADX INFO: renamed from: L */
        public static void m3636L(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i11, int i12) {
            View childAt;
            boolean zM3629u;
            View childAt2;
            if (!appBarLayout.f6873R2) {
                int iAbs = Math.abs(i11);
                int childCount = appBarLayout.getChildCount();
                int i13 = 0;
                while (true) {
                    if (i13 >= childCount) {
                        childAt = null;
                        break;
                    }
                    childAt = appBarLayout.getChildAt(i13);
                    if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                        break;
                    } else {
                        i13++;
                    }
                }
                if (childAt != null) {
                    int i14 = ((C4706m) childAt.getLayoutParams()).f23001a;
                    if ((i14 & 1) != 0) {
                        int minimumHeight = childAt.getMinimumHeight();
                        if (i12 <= 0 || (i14 & 12) == 0 ? !((i14 & 2) == 0 || (-i11) < (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset()) : (-i11) >= (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset()) {
                            zM3629u = true;
                        }
                    }
                }
                zM3629u = false;
            } else if (i11 <= (-appBarLayout.getHeight()) + appBarLayout.f6902z2) {
                zM3629u = true;
            } else {
                zM3629u = false;
            }
            if (appBarLayout.f6876V1) {
                int childCount2 = coordinatorLayout.getChildCount();
                int i15 = 0;
                while (true) {
                    if (i15 >= childCount2) {
                        childAt2 = null;
                        break;
                    }
                    childAt2 = coordinatorLayout.getChildAt(i15);
                    if ((childAt2 instanceof InterfaceC3879h) || (childAt2 instanceof AbsListView) || (childAt2 instanceof ScrollView)) {
                        break;
                    } else {
                        i15++;
                    }
                }
                zM3629u = appBarLayout.m3629u(childAt2);
            }
            if (appBarLayout.m3628t(zM3629u, !appBarLayout.f6864L)) {
                ArrayList arrayList = (ArrayList) ((C12938f0) coordinatorLayout.f1456b.f3520c).get(appBarLayout);
                List arrayList2 = arrayList != null ? new ArrayList(arrayList) : null;
                if (arrayList2 == null) {
                    arrayList2 = Collections.EMPTY_LIST;
                }
                int size = arrayList2.size();
                for (int i16 = 0; i16 < size; i16++) {
                    AbstractC5299c abstractC5299c = ((C5302f) ((View) arrayList2.get(i16)).getLayoutParams()).f24552a;
                    if (abstractC5299c instanceof ScrollingViewBehavior) {
                        if (((ScrollingViewBehavior) abstractC5299c).f23023f != 0) {
                            if (appBarLayout.getBackground() != null) {
                                appBarLayout.getBackground().jumpToCurrentState();
                            }
                            if (appBarLayout.getForeground() != null) {
                                appBarLayout.getForeground().jumpToCurrentState();
                            }
                            if (appBarLayout.getStateListAnimator() != null) {
                                appBarLayout.getStateListAnimator().jumpToCurrentState();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: z */
        public static View m3637z(BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = coordinatorLayout.getChildAt(i11);
                if (((C5302f) childAt.getLayoutParams()).f24552a instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: A */
        public final void m3638A(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i11) {
            int i12;
            EnumC9711a enumC9711a = EnumC9711a.APPBAR_NESTED;
            int i13 = 0;
            if (AbstractC11807m9.m21113a(enumC9711a)) {
                String strM3634H = m3634H();
                int i14 = AppBarLayout.f6851U2;
                AbstractC11807m9.m21114b("AppBarLayout", enumC9711a, new C4700g(this, i11, strM3634H, i13));
            }
            int iAbs = (Math.abs(this.f6918t2) <= 0.0f || Math.abs(this.f6918t2) > 3000.0f) ? 250 : (int) (((double) (3000.0f - Math.abs(this.f6918t2))) * 0.4d);
            if (iAbs <= 250) {
                iAbs = 250;
            }
            if (this.f6919u2) {
                this.f6919u2 = false;
                i12 = 250;
            } else {
                i12 = iAbs;
            }
            if (Math.abs(this.f6918t2) >= 2000.0f) {
                appBarLayout.getClass();
            } else {
                int iMo3655v = mo3655v();
                if (AbstractC11807m9.m21113a(enumC9711a)) {
                    String strM3634H2 = m3634H();
                    int i15 = AppBarLayout.f6851U2;
                    AbstractC11807m9.m21114b("AppBarLayout", enumC9711a, new C4696c(i11, iMo3655v, i12, 1, strM3634H2));
                }
                if (iMo3655v == i11) {
                    ValueAnimator valueAnimator = this.f6903V1;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        this.f6903V1.cancel();
                    }
                } else {
                    ValueAnimator valueAnimator2 = this.f6903V1;
                    if (valueAnimator2 == null) {
                        ValueAnimator valueAnimator3 = new ValueAnimator();
                        this.f6903V1 = valueAnimator3;
                        valueAnimator3.setInterpolator(AbstractC5542a.f25415d);
                        this.f6903V1.addUpdateListener(new C1717a(coordinatorLayout, this, appBarLayout));
                        this.f6903V1.addListener(new C1718b(this, appBarLayout));
                    } else {
                        valueAnimator2.cancel();
                    }
                    this.f6903V1.setDuration(Math.abs(i11 - iMo3655v) < 10 ? 0L : Math.min(i12, 450));
                    this.f6903V1.setIntValues(iMo3655v, i11);
                    this.f6906h2 = false;
                    this.f6903V1.start();
                }
            }
            this.f6918t2 = 0.0f;
        }

        /* JADX INFO: renamed from: D */
        public final boolean m3639D(AppBarLayout appBarLayout) {
            if (this.f6916r2) {
                return false;
            }
            int iM3632B = m3632B(appBarLayout, mo3655v());
            return iM3632B < 0 || (((C4706m) appBarLayout.getChildAt(iM3632B).getLayoutParams()).f23001a & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 65536;
        }

        @Override // p183h3.AbstractC5299c
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public void mo3648k(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, final View view, int i11, final int i12, final int[] iArr, int i13) {
            BaseBehavior<T> baseBehavior;
            int i14;
            int i15;
            int downNestedPreScrollRange;
            int i16;
            int i17;
            OverScroller overScroller;
            AppBarLayout appBarLayout2 = appBarLayout;
            final int i18 = i13;
            if (i12 != 0) {
                if (i12 < 0) {
                    i15 = -appBarLayout2.getTotalScrollRange();
                    downNestedPreScrollRange = appBarLayout2.getDownNestedPreScrollRange() + i15;
                    this.f6910l2 = true;
                    this.f6911m2 = false;
                    if (appBarLayout2.getBottom() >= ((double) appBarLayout2.getHeight()) * 0.52d) {
                        this.f6919u2 = true;
                    }
                    if (i12 < -30) {
                        this.f6910l2 = true;
                    } else {
                        this.f6918t2 = 0.0f;
                        this.f6910l2 = false;
                    }
                } else {
                    if (appBarLayout2.f6873R2) {
                        i15 = -appBarLayout2.getHeight();
                        if (!appBarLayout2.m3617h()) {
                            i15 = (int) ((-appBarLayout2.getHeight()) + appBarLayout2.f6902z2);
                        }
                    } else {
                        i15 = -appBarLayout2.getUpNestedPreScrollRange();
                    }
                    this.f6910l2 = false;
                    this.f6911m2 = true;
                    if (appBarLayout2.getBottom() <= ((double) appBarLayout2.getHeight()) * 0.43d) {
                        this.f6919u2 = true;
                    }
                    if (i12 > 30) {
                        this.f6911m2 = true;
                    } else {
                        this.f6918t2 = 0.0f;
                        this.f6911m2 = false;
                    }
                    if (this.f6920v2 && m12197t() == i15) {
                        this.f6920v2 = true;
                    }
                    if (m12197t() == (-appBarLayout2.getHeight())) {
                        this.f6921w2 = true;
                    }
                    downNestedPreScrollRange = 0;
                }
                if (this.f23015c != null && (overScroller = this.f23016d) != null) {
                    overScroller.forceFinished(true);
                }
                if (i15 != downNestedPreScrollRange) {
                    if (!appBarLayout2.f6873R2 || i12 <= 0) {
                        appBarLayout2 = appBarLayout;
                        iArr[1] = m12183w(coordinatorLayout, appBarLayout2, i12, i15, downNestedPreScrollRange);
                    } else {
                        if (appBarLayout2.f6871Q) {
                            int i19 = -appBarLayout2.getHeight();
                            if (!appBarLayout2.m3617h()) {
                                i19 = (int) ((-appBarLayout2.getHeight()) + appBarLayout2.f6902z2);
                            }
                            int i21 = i19;
                            i17 = 0;
                            i16 = i21;
                        } else {
                            if (!this.f6912n2) {
                                i15 = (int) ((-appBarLayout2.getHeight()) + appBarLayout2.f6902z2);
                            }
                            i16 = i15;
                            i17 = downNestedPreScrollRange;
                        }
                        if (i18 == 1 && appBarLayout2.f6872Q2.f22831b == 2 && appBarLayout2.f6901y2) {
                            iArr[1] = i12;
                        } else {
                            if (this.f6906h2) {
                                iArr[1] = m12183w(coordinatorLayout, appBarLayout2, i12, i16, i17);
                            } else {
                                iArr[1] = i12;
                            }
                            appBarLayout2 = appBarLayout;
                        }
                    }
                }
            }
            if (appBarLayout2.f6876V1) {
                appBarLayout2.m3628t(appBarLayout.m3629u(view), !appBarLayout2.f6864L);
            }
            EnumC9711a enumC9711a = EnumC9711a.APPBAR_NESTED;
            if (AbstractC11807m9.m21113a(enumC9711a)) {
                int i22 = AppBarLayout.f6851U2;
                final AppBarLayout appBarLayout3 = appBarLayout2;
                Function0 function0 = new Function0() { // from class: fa.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        StringBuilder sbM8502s = AbstractC2834b.m8502s("onNestedPreScroll dy=", " type=", " target=", i12, i18);
                        sbM8502s.append(AppBarLayout.BaseBehavior.m3635I(view));
                        sbM8502s.append(" consumedY=");
                        sbM8502s.append(iArr[1]);
                        sbM8502s.append(" floating=");
                        AppBarLayout appBarLayout4 = appBarLayout3;
                        sbM8502s.append(appBarLayout4.f6873R2);
                        sbM8502s.append(" animatorEnded=");
                        AppBarLayout.BaseBehavior baseBehavior2 = this.f22995a;
                        sbM8502s.append(baseBehavior2.f6906h2);
                        sbM8502s.append(" noneTouchConsume=");
                        sbM8502s.append(appBarLayout4.f6901y2);
                        sbM8502s.append(" state=0x");
                        sbM8502s.append(Integer.toHexString(appBarLayout4.f6872Q2.f22831b));
                        sbM8502s.append(" offset=");
                        sbM8502s.append(baseBehavior2.m12197t());
                        return sbM8502s.toString();
                    }
                };
                baseBehavior = this;
                i14 = i12;
                appBarLayout2 = appBarLayout3;
                i18 = i18;
                AbstractC11807m9.m21114b("AppBarLayout", enumC9711a, function0);
            } else {
                baseBehavior = this;
                i14 = i12;
            }
            baseBehavior.m3644K(i14, appBarLayout2, view, i18);
        }

        @Override // p183h3.AbstractC5299c
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public boolean mo3652q(final CoordinatorLayout coordinatorLayout, final AppBarLayout appBarLayout, final View view, final View view2, final int i11, final int i12) {
            boolean z9;
            final boolean z11;
            ValueAnimator valueAnimator;
            final boolean z12 = (i11 & 2) != 0 && (appBarLayout.f6876V1 || appBarLayout.f6871Q || (appBarLayout.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view.getHeight() <= appBarLayout.getHeight()));
            appBarLayout.f6901y2 = false;
            if (z12 || !appBarLayout.f6873R2) {
                z9 = z12;
                z11 = false;
            } else {
                z9 = true;
                z11 = true;
            }
            final boolean z13 = !appBarLayout.f6861I2 ? false : z9;
            EnumC9711a enumC9711a = EnumC9711a.APPBAR_NESTED;
            if (AbstractC11807m9.m21113a(enumC9711a)) {
                int i13 = AppBarLayout.f6851U2;
                AbstractC11807m9.m21114b("AppBarLayout", enumC9711a, new Function0() { // from class: fa.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        StringBuilder sbM8502s = AbstractC2834b.m8502s("onStartNestedScroll axes=", " type=", " target=", i11, i12);
                        sbM8502s.append(AppBarLayout.BaseBehavior.m3635I(view2));
                        sbM8502s.append(" upstream[lift=");
                        AppBarLayout appBarLayout2 = appBarLayout;
                        sbM8502s.append(appBarLayout2.f6876V1);
                        sbM8502s.append(" lifted=");
                        sbM8502s.append(appBarLayout2.f6871Q);
                        sbM8502s.append(" canScroll=");
                        sbM8502s.append(appBarLayout2.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view.getHeight() <= appBarLayout2.getHeight());
                        sbM8502s.append("] upstreamStarted=");
                        sbM8502s.append(z12);
                        sbM8502s.append(" forcedByFloating=");
                        sbM8502s.append(z11);
                        sbM8502s.append(" allowStart=");
                        sbM8502s.append(appBarLayout2.f6861I2);
                        sbM8502s.append(" started=");
                        sbM8502s.append(z13);
                        sbM8502s.append(" state=0x");
                        sbM8502s.append(Integer.toHexString(appBarLayout2.f6872Q2.f22831b));
                        sbM8502s.append(" offset=");
                        sbM8502s.append(this.f22974a.m12197t());
                        return sbM8502s.toString();
                    }
                });
            }
            if (z13 && (valueAnimator = this.f6903V1) != null) {
                valueAnimator.cancel();
            }
            if (appBarLayout.getBottom() <= appBarLayout.f6902z2) {
                appBarLayout.m3628t(true, true);
                this.f6913o2 = 0.0f;
                appBarLayout.getBottom();
            } else {
                appBarLayout.m3628t(false, true);
            }
            if (!appBarLayout.f6867M2) {
                float f11 = appBarLayout.f6902z2;
                float height = appBarLayout.getHeight() - appBarLayout.getTotalScrollRange();
                if (height != f11 && height > 0.0f) {
                    Log.i("AppBarLayout", "Internal collapsedHeight/ oldCollapsedHeight :" + f11 + " newCollapsedHeight :" + height);
                    appBarLayout.m3622m(height, false);
                    appBarLayout.m3631w();
                }
            }
            this.f6908j2 = null;
            this.f6905Z = i12;
            this.f6916r2 = appBarLayout.getIsMouse();
            return z13;
        }

        /* JADX INFO: renamed from: G */
        public final C1722f m3642G(Parcelable parcelable, AppBarLayout appBarLayout) {
            int i11;
            int iM12197t = m12197t();
            int childCount = appBarLayout.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = appBarLayout.getChildAt(i12);
                int bottom = childAt.getBottom() + iM12197t;
                if (childAt.getTop() + iM12197t <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbstractC5050c.f23777b;
                    }
                    C1722f c1722f = new C1722f(parcelable);
                    boolean z9 = iM12197t == 0;
                    c1722f.f6987e = z9;
                    boolean z11 = !z9 && (i11 = -iM12197t) >= appBarLayout.getTotalScrollRange() && i11 < appBarLayout.getHeight();
                    c1722f.f6986d = z11;
                    c1722f.f6985c = (z11 || appBarLayout.getHeight() == 0 || (-iM12197t) != appBarLayout.getHeight()) ? false : true;
                    c1722f.f6988f = i12;
                    c1722f.f6982H = bottom == appBarLayout.getTopInset() + childAt.getMinimumHeight();
                    c1722f.f6989s = bottom / childAt.getHeight();
                    c1722f.f6983L = iM12197t;
                    c1722f.f6984M = childAt.getMeasuredHeight();
                    return c1722f;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: J */
        public final void m3643J(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int iMo3655v = mo3655v() - (appBarLayout.getPaddingTop() + appBarLayout.getTopInset());
            int iM3632B = m3632B(appBarLayout, iMo3655v);
            View childAt = null;
            for (int i11 = 0; i11 < coordinatorLayout.getChildCount(); i11++) {
                View childAt2 = coordinatorLayout.getChildAt(i11);
                C5302f c5302f = (C5302f) childAt2.getLayoutParams();
                if (!(childAt2 instanceof AppBarLayout) && (c5302f.f24552a instanceof ScrollingViewBehavior)) {
                    childAt = childAt2;
                }
            }
            if (childAt == null) {
                childAt = coordinatorLayout.getChildAt(1);
            }
            if (iM3632B >= 0) {
                View childAt3 = appBarLayout.getChildAt(iM3632B);
                C4706m c4706m = (C4706m) childAt3.getLayoutParams();
                int i12 = c4706m.f23001a;
                if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_WEB) == 4096) {
                    this.f23014X = true;
                    return;
                }
                this.f23014X = false;
                if (m12197t() <= (-appBarLayout.getHeight()) + appBarLayout.f6902z2) {
                    m12197t();
                    return;
                }
                int i13 = -appBarLayout.getHeight();
                int i14 = (int) (i13 + appBarLayout.f6902z2);
                int topInset = (iM3632B == 0 && appBarLayout.getFitsSystemWindows() && childAt3.getFitsSystemWindows()) ? 0 - appBarLayout.getTopInset() : 0;
                if ((i12 & 2) != 2 && (i12 & 5) == 5) {
                    int minimumHeight = childAt3.getMinimumHeight() + i14;
                    if (iMo3655v < minimumHeight) {
                        topInset = minimumHeight;
                    } else {
                        i14 = minimumHeight;
                    }
                }
                if ((i12 & 32) == 32) {
                    topInset += ((LinearLayout.LayoutParams) c4706m).topMargin;
                    i14 -= ((LinearLayout.LayoutParams) c4706m).bottomMargin;
                }
                int i15 = (!appBarLayout.f6871Q ? ((float) iMo3655v) < ((float) (i14 + topInset)) * 0.43f : ((float) iMo3655v) < ((float) (i14 + topInset)) * 0.52f) ? topInset : i14;
                if (childAt != null) {
                    if (this.f6911m2) {
                        if (!this.f6912n2 || !appBarLayout.m3617h()) {
                            i13 = i14;
                        }
                        this.f6911m2 = false;
                        this.f6910l2 = false;
                        i15 = i13;
                    }
                    if (this.f6910l2 && childAt.getTop() > appBarLayout.f6902z2) {
                        this.f6910l2 = false;
                    }
                    if (appBarLayout.f6902z2 - appBarLayout.getHeight() == topInset && appBarLayout.f6872Q2.f22831b == 3) {
                        appBarLayout.f6901y2 = true;
                    }
                    m3638A(coordinatorLayout, appBarLayout, AbstractC11660a6.m20947b(topInset, m3633C(appBarLayout), 0));
                }
                int i16 = AppBarLayout.f6851U2;
                Log.w("AppBarLayout", "coordinatorLayout.getChildAt(1) is null");
                topInset = i15;
                if (appBarLayout.f6902z2 - appBarLayout.getHeight() == topInset) {
                    appBarLayout.f6901y2 = true;
                }
                m3638A(coordinatorLayout, appBarLayout, AbstractC11660a6.m20947b(topInset, m3633C(appBarLayout), 0));
            }
        }

        /* JADX INFO: renamed from: K */
        public final void m3644K(int i11, AppBarLayout appBarLayout, View view, int i12) {
            if (i12 == 1) {
                int iMo3655v = mo3655v();
                if ((i11 >= 0 || iMo3655v != 0) && (i11 <= 0 || iMo3655v != (-appBarLayout.getDownNestedScrollRange()))) {
                    return;
                }
                AbstractC3898n0.m11324j(view);
            }
        }

        @Override // p144fa.AbstractC4717x, p183h3.AbstractC5299c
        /* JADX INFO: renamed from: h */
        public final boolean mo3645h(CoordinatorLayout coordinatorLayout, View view, int i11) {
            int iRound;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.mo3645h(coordinatorLayout, appBarLayout, i11);
            this.f6918t2 = 0.0f;
            int pendingAction = appBarLayout.getPendingAction();
            EnumC9711a enumC9711a = EnumC9711a.APPBAR_OFFSET;
            int i12 = 1;
            if (AbstractC11807m9.m21113a(enumC9711a)) {
                int i13 = AppBarLayout.f6851U2;
                AbstractC11807m9.m21114b("AppBarLayout", enumC9711a, new C4700g(this, pendingAction, appBarLayout, i12));
            }
            C1722f c1722f = this.f6907i2;
            int i14 = 0;
            if (c1722f == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z9 = (pendingAction & 4) != 0;
                    int i15 = AppBarLayout.f6851U2;
                    AbstractC11807m9.m21114b("AppBarLayout", EnumC9711a.APPBAR_NESTED, new C4702i(this, pendingAction, z9, i14));
                    if ((pendingAction & 2) != 0) {
                        float f11 = -appBarLayout.getTotalScrollRange();
                        if (z9) {
                            m3638A(coordinatorLayout, appBarLayout, (int) f11);
                        } else {
                            m12184y(coordinatorLayout, appBarLayout, (int) f11);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z9) {
                            m3638A(coordinatorLayout, appBarLayout, 0);
                        } else {
                            m12184y(coordinatorLayout, appBarLayout, 0);
                        }
                    } else if ((pendingAction & 256) != 0) {
                        if (z9) {
                            m3638A(coordinatorLayout, appBarLayout, -appBarLayout.m3612b());
                        } else {
                            m12184y(coordinatorLayout, appBarLayout, -appBarLayout.m3612b());
                        }
                    }
                }
            } else if (c1722f.f6985c) {
                m12184y(coordinatorLayout, appBarLayout, -appBarLayout.getHeight());
            } else if (c1722f.f6986d) {
                if (c1722f.f6984M == appBarLayout.getMeasuredHeight()) {
                    m12184y(coordinatorLayout, appBarLayout, this.f6907i2.f6983L);
                } else {
                    m12184y(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
                }
            } else if (c1722f.f6987e) {
                m12184y(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(c1722f.f6988f);
                if (childAt != null) {
                    int i16 = -childAt.getBottom();
                    if (this.f6907i2.f6982H) {
                        iRound = appBarLayout.getTopInset() + childAt.getMinimumHeight() + i16;
                    } else {
                        iRound = Math.round(childAt.getHeight() * this.f6907i2.f6989s) + i16;
                    }
                    m12184y(coordinatorLayout, appBarLayout, iRound);
                } else {
                    int i17 = AppBarLayout.f6851U2;
                    Log.e("AppBarLayout", "Failed get firstVisible child skip the offset control");
                }
            }
            appBarLayout.f6882f = 0;
            this.f6907i2 = null;
            if (appBarLayout.f6873R2) {
                int iM20947b = AbstractC11660a6.m20947b(m12197t(), -appBarLayout.getHeight(), 0);
                C4718y c4718y = this.f23028a;
                if (c4718y != null) {
                    c4718y.m12199b(iM20947b);
                } else {
                    this.f23029b = iM20947b;
                }
            } else if (appBarLayout.f6867M2) {
                int iM20947b2 = AbstractC11660a6.m20947b(m12197t(), (int) ((-appBarLayout.getHeight()) + appBarLayout.f6902z2), 0);
                C4718y c4718y2 = this.f23028a;
                if (c4718y2 != null) {
                    c4718y2.m12199b(iM20947b2);
                } else {
                    this.f23029b = iM20947b2;
                }
            } else {
                int iM20947b3 = AbstractC11660a6.m20947b(m12197t(), -appBarLayout.getTotalScrollRange(), 0);
                C4718y c4718y3 = this.f23028a;
                if (c4718y3 != null) {
                    c4718y3.m12199b(iM20947b3);
                } else {
                    this.f23029b = iM20947b3;
                }
            }
            m3636L(coordinatorLayout, appBarLayout, m12197t(), 0);
            appBarLayout.m3615f(m12197t());
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            if (AbstractC3892l0.m11301a(coordinatorLayout) != null) {
                return true;
            }
            AbstractC3898n0.m11322h(coordinatorLayout, new C1719c(coordinatorLayout, this, appBarLayout));
            return true;
        }

        @Override // p183h3.AbstractC5299c
        /* JADX INFO: renamed from: i */
        public final boolean mo3646i(CoordinatorLayout coordinatorLayout, View view, int i11, int i12, int i13) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((C5302f) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.m806l(i11, i12, View.MeasureSpec.makeMeasureSpec(0, 0), appBarLayout);
            return true;
        }

        @Override // p183h3.AbstractC5299c
        /* JADX INFO: renamed from: j */
        public final boolean mo3647j(View view, View view2, float f11, float f12) {
            this.f6918t2 = f12;
            this.f6912n2 = !((AppBarLayout) view).m3618i(4);
            if (f11 != 0.0f) {
                return false;
            }
            if (f12 < -300.0f) {
                this.f6910l2 = true;
                this.f6911m2 = false;
                return false;
            }
            if (f12 > 300.0f) {
                this.f6910l2 = false;
                this.f6911m2 = true;
                this.f6912n2 = f12 > 4500.0f;
                return false;
            }
            this.f6918t2 = 0.0f;
            this.f6910l2 = false;
            this.f6911m2 = false;
            return true;
        }

        @Override // p183h3.AbstractC5299c
        /* JADX INFO: renamed from: m */
        public final void mo3649m(CoordinatorLayout coordinatorLayout, View view, View view2, int i11, final int i12, int i13, final int i14, int i15, int[] iArr) {
            final View view3;
            int i16;
            final int i17;
            final AppBarLayout appBarLayout = (AppBarLayout) view;
            EnumC9711a enumC9711a = EnumC9711a.APPBAR_NESTED;
            if (AbstractC11807m9.m21113a(enumC9711a)) {
                int i18 = AppBarLayout.f6851U2;
                i17 = i15;
                view3 = view2;
                Function0 function0 = new Function0() { // from class: fa.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        StringBuilder sbM8502s = AbstractC2834b.m8502s("onNestedScroll dyConsumed=", " dyUnconsumed=", " type=", i12, i14);
                        sbM8502s.append(i17);
                        sbM8502s.append(" target=");
                        sbM8502s.append(AppBarLayout.BaseBehavior.m3635I(view3));
                        sbM8502s.append(" floating=");
                        AppBarLayout appBarLayout2 = appBarLayout;
                        sbM8502s.append(appBarLayout2.f6873R2);
                        sbM8502s.append(" holdOnHide=");
                        AppBarLayout.BaseBehavior baseBehavior = this.f22985a;
                        sbM8502s.append(baseBehavior.f6920v2);
                        sbM8502s.append(" holdMode=");
                        sbM8502s.append(baseBehavior.m3639D(appBarLayout2));
                        sbM8502s.append(" state=0x");
                        sbM8502s.append(Integer.toHexString(appBarLayout2.f6872Q2.f22831b));
                        sbM8502s.append(" offset=");
                        sbM8502s.append(baseBehavior.m12197t());
                        return sbM8502s.toString();
                    }
                };
                i16 = i14;
                appBarLayout = appBarLayout;
                AbstractC11807m9.m21114b("AppBarLayout", enumC9711a, function0);
            } else {
                view3 = view2;
                i16 = i14;
                i17 = i15;
            }
            if (appBarLayout.f6873R2) {
                if (this.f6920v2 && m3639D(appBarLayout)) {
                    if (i16 < 0 && !this.f6921w2 && m12197t() < (-appBarLayout.getDownNestedScrollRange())) {
                        iArr[1] = m12183w(coordinatorLayout, appBarLayout, i16, -appBarLayout.getHeight(), -appBarLayout.getDownNestedScrollRange());
                        m3644K(i16, appBarLayout, view3, i17);
                    } else if (i16 < 0) {
                        iArr[1] = m12183w(coordinatorLayout, appBarLayout, i16, -appBarLayout.getDownNestedScrollRange(), 0);
                        m3644K(i16, appBarLayout, view3, i17);
                    } else {
                        AbstractC3898n0.m11324j(view3);
                    }
                } else if (m3639D(appBarLayout)) {
                    int i19 = (-appBarLayout.getHeight()) + ((int) appBarLayout.f6902z2);
                    if (i16 < 0 && appBarLayout.getTop() >= i19) {
                        iArr[1] = m12183w(coordinatorLayout, appBarLayout, i16, i19, 0);
                    } else if (i16 < 0 && appBarLayout.getTop() < i19) {
                        iArr[1] = m12183w(coordinatorLayout, appBarLayout, i16, -appBarLayout.getHeight(), i19);
                        if (appBarLayout.getTop() == i19) {
                            AbstractC3898n0.m11324j(view3);
                        }
                    }
                } else if (i16 < 0) {
                    appBarLayout.getHeight();
                    iArr[1] = m12183w(coordinatorLayout, appBarLayout, i16, -appBarLayout.getHeight(), 0);
                }
            } else if (m3639D(appBarLayout)) {
                if (i16 < 0) {
                    iArr[1] = m12183w(coordinatorLayout, appBarLayout, i16, -appBarLayout.getDownNestedScrollRange(), 0);
                    m3644K(i16, appBarLayout, view3, i17);
                } else {
                    AbstractC3898n0.m11324j(view3);
                }
            } else if (i16 < 0) {
                iArr[1] = m12183w(coordinatorLayout, appBarLayout, i16, -appBarLayout.getDownNestedScrollRange(), 0);
                m3644K(i16, appBarLayout, view3, i17);
            }
            if (i16 == 0) {
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                if (AbstractC3892l0.m11301a(coordinatorLayout) != null) {
                    return;
                }
                AbstractC3898n0.m11322h(coordinatorLayout, new C1719c(coordinatorLayout, this, appBarLayout));
            }
        }

        @Override // p183h3.AbstractC5299c
        /* JADX INFO: renamed from: o */
        public final void mo3650o(View view, Parcelable parcelable) {
            if (parcelable instanceof C1722f) {
                this.f6907i2 = (C1722f) parcelable;
            } else {
                this.f6907i2 = null;
            }
        }

        @Override // p183h3.AbstractC5299c
        /* JADX INFO: renamed from: p */
        public final Parcelable mo3651p(View view) {
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            C1722f c1722fM3642G = m3642G(absSavedState, (AppBarLayout) view);
            return c1722fM3642G == null ? absSavedState : c1722fM3642G;
        }

        @Override // p183h3.AbstractC5299c
        /* JADX INFO: renamed from: r */
        public final void mo3653r(CoordinatorLayout coordinatorLayout, View view, final View view2, final int i11) {
            int i12;
            final AppBarLayout appBarLayout = (AppBarLayout) view;
            EnumC9711a enumC9711a = EnumC9711a.APPBAR_NESTED;
            if (AbstractC11807m9.m21113a(enumC9711a)) {
                int i13 = AppBarLayout.f6851U2;
                AbstractC11807m9.m21114b("AppBarLayout", enumC9711a, new Function0() { // from class: fa.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "onStopNestedScroll type=", " lastStartedType=");
                        AppBarLayout.BaseBehavior baseBehavior = this.f22991a;
                        sbM19444j.append(baseBehavior.f6905Z);
                        sbM19444j.append(" target=");
                        sbM19444j.append(AppBarLayout.BaseBehavior.m3635I(view2));
                        sbM19444j.append(" state=0x");
                        sbM19444j.append(Integer.toHexString(appBarLayout.f6872Q2.f22831b));
                        sbM19444j.append(" offset=");
                        sbM19444j.append(baseBehavior.m12197t());
                        return sbM19444j.toString();
                    }
                });
            }
            int i14 = this.f23013Q;
            if ((i14 == 3 || i14 == 1 || (i12 = this.f23012M) == 3 || i12 == 1) && i11 != 1) {
                m3643J(coordinatorLayout, appBarLayout);
            }
            if (i11 == 1) {
                appBarLayout.f6901y2 = false;
                this.f6912n2 = !appBarLayout.m3618i(4);
            }
            if (this.f6905Z == 0 || i11 == 1) {
                if (appBarLayout.f6876V1) {
                    appBarLayout.m3628t(appBarLayout.m3629u(view2), !appBarLayout.f6864L);
                }
                if (this.f6921w2) {
                    this.f6921w2 = false;
                }
            }
            this.f6908j2 = new WeakReference(view2);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0054  */
        /* JADX WARN: Code duplicated, block: B:19:0x0060  */
        /* JADX WARN: Code duplicated, block: B:21:0x0066  */
        /* JADX WARN: Code duplicated, block: B:22:0x006b  */
        /* JADX WARN: Code duplicated, block: B:24:0x006f  */
        /* JADX WARN: Code duplicated, block: B:25:0x0074  */
        /* JADX WARN: Code duplicated, block: B:28:0x007e  */
        /* JADX WARN: Code duplicated, block: B:67:0x016a  */
        /* JADX WARN: Code duplicated, block: B:70:0x0171 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:71:0x0172 A[RETURN] */
        @Override // p183h3.AbstractC5299c
        /* JADX INFO: renamed from: s */
        public final boolean mo3654s(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            CoordinatorLayout coordinatorLayout2;
            VelocityTracker velocityTracker;
            VelocityTracker velocityTracker2;
            float f11;
            BaseBehavior<T> baseBehavior = this;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (baseBehavior.f6917s2 < 0) {
                baseBehavior.f6917s2 = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
            }
            int action = motionEvent.getAction();
            baseBehavior.f6916r2 = appBarLayout.getIsMouse();
            if (action == 0) {
                coordinatorLayout2 = coordinatorLayout;
                baseBehavior.f6915q2 = true;
                motionEvent.getX();
                baseBehavior.f6914p2 = motionEvent.getY();
                baseBehavior.f6913o2 = 0.0f;
            } else if (action == 1) {
                if (Math.abs(baseBehavior.f6913o2) > 21.0f) {
                    f11 = baseBehavior.f6913o2;
                    if (f11 < 0.0f) {
                        baseBehavior.f6911m2 = true;
                        baseBehavior.f6910l2 = false;
                    } else if (f11 > 0.0f) {
                        baseBehavior.f6911m2 = false;
                        baseBehavior.f6910l2 = true;
                    }
                } else {
                    baseBehavior.f6911m2 = false;
                    baseBehavior.f6910l2 = false;
                    baseBehavior.f6914p2 = 0.0f;
                }
                if (baseBehavior.f6915q2) {
                    baseBehavior.f6915q2 = false;
                    coordinatorLayout2 = coordinatorLayout;
                    baseBehavior.m3643J(coordinatorLayout2, appBarLayout);
                } else {
                    coordinatorLayout2 = coordinatorLayout;
                }
            } else {
                if (action == 2) {
                    baseBehavior.f6915q2 = true;
                    float y6 = motionEvent.getY();
                    float f12 = y6 - baseBehavior.f6914p2;
                    if (f12 != 0.0f) {
                        baseBehavior.f6913o2 = f12;
                    }
                    if (Math.abs(baseBehavior.f6913o2) > baseBehavior.f6917s2) {
                        baseBehavior.f6914p2 = y6;
                    }
                } else if (action == 3) {
                    if (Math.abs(baseBehavior.f6913o2) > 21.0f) {
                        f11 = baseBehavior.f6913o2;
                        if (f11 < 0.0f) {
                            baseBehavior.f6911m2 = true;
                            baseBehavior.f6910l2 = false;
                        } else if (f11 > 0.0f) {
                            baseBehavior.f6911m2 = false;
                            baseBehavior.f6910l2 = true;
                        }
                    } else {
                        baseBehavior.f6911m2 = false;
                        baseBehavior.f6910l2 = false;
                        baseBehavior.f6914p2 = 0.0f;
                    }
                    if (baseBehavior.f6915q2) {
                        baseBehavior.f6915q2 = false;
                        coordinatorLayout2 = coordinatorLayout;
                        baseBehavior.m3643J(coordinatorLayout2, appBarLayout);
                    }
                }
                coordinatorLayout2 = coordinatorLayout;
            }
            baseBehavior.f23013Q = motionEvent.getAction();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(baseBehavior.f23018f);
                    if (iFindPointerIndex != -1) {
                        int y11 = (int) motionEvent.getY(iFindPointerIndex);
                        int i11 = baseBehavior.f23019s - y11;
                        baseBehavior.f23019s = y11;
                        baseBehavior.m12183w(coordinatorLayout2, appBarLayout, i11, m3633C(appBarLayout), 0);
                    }
                    return false;
                }
                if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        int i12 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                        baseBehavior.f23018f = motionEvent.getPointerId(i12);
                        baseBehavior.f23019s = (int) (motionEvent.getY(i12) + 0.5f);
                    }
                }
                velocityTracker2 = baseBehavior.f23011L;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
                if (baseBehavior.f23017e) {
                    return true;
                }
                return false;
            }
            if (baseBehavior.f23014X && (velocityTracker = baseBehavior.f23011L) != null) {
                velocityTracker.addMovement(motionEvent);
                baseBehavior.f23011L.computeCurrentVelocity(1000);
                float yVelocity = baseBehavior.f23011L.getYVelocity(baseBehavior.f23018f);
                int i13 = -appBarLayout.getTotalScrollRange();
                RunnableC0104p runnableC0104p = baseBehavior.f23015c;
                if (runnableC0104p != null) {
                    appBarLayout.removeCallbacks(runnableC0104p);
                    baseBehavior.f23015c = null;
                }
                if (baseBehavior.f23016d == null) {
                    baseBehavior.f23016d = new OverScroller(appBarLayout.getContext());
                }
                baseBehavior.f23016d.fling(0, baseBehavior.m12197t(), 0, Math.round(yVelocity), 0, 0, i13, 0);
                if (baseBehavior.f23016d.computeScrollOffset()) {
                    RunnableC0104p runnableC0104p2 = new RunnableC0104p(this, coordinatorLayout, appBarLayout, 2, false);
                    baseBehavior = this;
                    baseBehavior.f23015c = runnableC0104p2;
                    appBarLayout.postOnAnimation(runnableC0104p2);
                } else {
                    OverScroller overScroller = baseBehavior.f23016d;
                    if (overScroller != null) {
                        overScroller.forceFinished(true);
                    }
                }
            }
            baseBehavior.f23017e = false;
            baseBehavior.f23018f = -1;
            VelocityTracker velocityTracker3 = baseBehavior.f23011L;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                baseBehavior.f23011L = null;
            }
            velocityTracker2 = baseBehavior.f23011L;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (baseBehavior.f23017e) {
                return false;
            }
            return true;
        }

        @Override // p144fa.AbstractC4712s
        /* JADX INFO: renamed from: v */
        public final int mo3655v() {
            return m12197t() + this.f6904Y;
        }

        @Override // p144fa.AbstractC4712s
        /* JADX INFO: renamed from: x */
        public final int mo3656x(CoordinatorLayout coordinatorLayout, View view, int i11, int i12, int i13) {
            int top;
            boolean zM12199b;
            ArrayList arrayList;
            int topInset;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int iMo3655v = mo3655v();
            int i14 = 0;
            if (iMo3655v < i12 || iMo3655v > i13) {
                this.f6904Y = 0;
            } else {
                int iM20947b = AbstractC11660a6.m20947b(i11, i12, i13);
                if (iMo3655v != iM20947b) {
                    if (!appBarLayout.f6881e) {
                        top = iM20947b;
                        break;
                    }
                    int iAbs = Math.abs(iM20947b);
                    int childCount = appBarLayout.getChildCount();
                    int i15 = 0;
                    while (true) {
                        if (i15 < childCount) {
                            View childAt = appBarLayout.getChildAt(i15);
                            C4706m c4706m = (C4706m) childAt.getLayoutParams();
                            Interpolator interpolator = c4706m.f23003c;
                            if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                                if (interpolator != null) {
                                    int i16 = c4706m.f23001a;
                                    if ((i16 & 1) != 0) {
                                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) c4706m).topMargin + ((LinearLayout.LayoutParams) c4706m).bottomMargin;
                                        if ((i16 & 2) != 0) {
                                            topInset -= childAt.getMinimumHeight();
                                        }
                                    } else {
                                        topInset = 0;
                                    }
                                    if (childAt.getFitsSystemWindows()) {
                                        topInset -= appBarLayout.getTopInset();
                                    }
                                    if (topInset > 0) {
                                        float f11 = topInset;
                                        top = (childAt.getTop() + Math.round(interpolator.getInterpolation((iAbs - childAt.getTop()) / f11) * f11)) * Integer.signum(iM20947b);
                                        break;
                                    }
                                }
                            } else {
                                i15++;
                            }
                        }
                        top = iM20947b;
                        break;
                    }
                    C4718y c4718y = this.f23028a;
                    if (c4718y != null) {
                        zM12199b = c4718y.m12199b(top);
                    } else {
                        this.f23029b = top;
                        zM12199b = false;
                    }
                    int i17 = iMo3655v - iM20947b;
                    this.f6904Y = iM20947b - top;
                    int i18 = 1;
                    if (zM12199b) {
                        int i19 = 0;
                        while (i19 < appBarLayout.getChildCount()) {
                            C4706m c4706m2 = (C4706m) appBarLayout.getChildAt(i19).getLayoutParams();
                            C4679l c4679l = c4706m2.f23002b;
                            if (c4679l != null && (c4706m2.f23001a & i18) != 0) {
                                View childAt2 = appBarLayout.getChildAt(i19);
                                float fM12197t = m12197t();
                                Rect rect = (Rect) c4679l.f22898c;
                                Rect rect2 = (Rect) c4679l.f22897b;
                                childAt2.getDrawingRect(rect2);
                                appBarLayout.offsetDescendantRectToMyCoords(childAt2, rect2);
                                rect2.offset(0, -appBarLayout.getTopInset());
                                float fAbs = rect2.top - Math.abs(fM12197t);
                                if (fAbs <= 0.0f) {
                                    float fM20946a = 1.0f - AbstractC11660a6.m20946a(Math.abs(fAbs / rect2.height()), 0.0f, 1.0f);
                                    float fHeight = (-fAbs) - ((rect2.height() * 0.3f) * (1.0f - (fM20946a * fM20946a)));
                                    childAt2.setTranslationY(fHeight);
                                    childAt2.getDrawingRect(rect);
                                    rect.offset(0, (int) (-fHeight));
                                    if (fHeight >= rect.height()) {
                                        childAt2.setAlpha(0.0f);
                                    } else {
                                        childAt2.setAlpha(1.0f);
                                    }
                                    childAt2.setClipBounds(rect);
                                } else {
                                    childAt2.setClipBounds(null);
                                    childAt2.setTranslationY(0.0f);
                                    childAt2.setAlpha(1.0f);
                                }
                            }
                            i19++;
                            i18 = 1;
                        }
                    }
                    if (!zM12199b && appBarLayout.f6881e && (arrayList = (ArrayList) ((C12938f0) coordinatorLayout.f1456b.f3520c).get(appBarLayout)) != null && !arrayList.isEmpty()) {
                        while (i14 < arrayList.size()) {
                            View view2 = (View) arrayList.get(i14);
                            AbstractC5299c abstractC5299c = ((C5302f) view2.getLayoutParams()).f24552a;
                            if (abstractC5299c != null) {
                                abstractC5299c.mo3659d(coordinatorLayout, view2, appBarLayout);
                            }
                            i14++;
                        }
                    }
                    appBarLayout.m3615f(m12197t());
                    m3636L(coordinatorLayout, appBarLayout, iM20947b, iM20947b < iMo3655v ? -1 : 1);
                    i14 = i17;
                }
            }
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            if (AbstractC3892l0.m11301a(coordinatorLayout) != null) {
                return i14;
            }
            AbstractC3898n0.m11322h(coordinatorLayout, new C1719c(coordinatorLayout, this, appBarLayout));
            return i14;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            this.f23018f = -1;
            this.f23010H = -1;
            this.f6906h2 = true;
            this.f6910l2 = false;
            this.f6911m2 = false;
            this.f6912n2 = true;
            this.f6915q2 = false;
            this.f6917s2 = -1;
            this.f6918t2 = 0.0f;
            this.f6919u2 = false;
            this.f6920v2 = false;
            this.f6921w2 = false;
        }
    }
}
