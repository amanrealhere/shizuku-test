package com.google.android.material.tabs;

import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sesl.token.SeslTokenTypography;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.C0078f;
import p044c4.C1532c;
import p089da.AbstractC3985a;
import p117ea.AbstractC4220a;
import p144fa.C4708o;
import p179h.AbstractC5200a;
import p191hb.C5377i;
import p261kb.C6341a;
import p261kb.C6344d;
import p261kb.C6347g;
import p261kb.C6348h;
import p261kb.C6349i;
import p261kb.C6350j;
import p261kb.C6352l;
import p261kb.C6353m;
import p261kb.InterfaceC6345e;
import p261kb.InterfaceC6346f;
import p261kb.RunnableC6343c;
import p276l3.AbstractC6559k;
import p297m.InterfaceC7031a;
import p310n.C7425b;
import p310n.C7426c;
import p310n.C7427d;
import p320nb.AbstractC7520a;
import p331o.AbstractC7710c;
import p331o.C7708a;
import p331o.C7709b;
import p331o.C7711d;
import p368p6.AbstractC8175a;
import p414r3.InterfaceC8834a;
import p420ra.AbstractC8939k;
import p457t9.C9781v;
import p474u9.AbstractC10238q8;
import p474u9.AbstractC10248r8;
import p522w9.AbstractC11216o1;
import p522w9.AbstractC11227oc;
import p522w9.AbstractC11411yc;
import p545x9.AbstractC11672b6;
import p545x9.AbstractC11782k8;
import p545x9.AbstractC11804m6;
import p545x9.AbstractC11902u8;
import p578y9.AbstractC12415gb;
import p578y9.AbstractC12614rd;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView implements InterfaceC7031a, InterfaceC8834a {

    /* JADX INFO: renamed from: z3 */
    public static final C1532c f7171z3 = new C1532c(16);

    /* JADX INFO: renamed from: A2 */
    public boolean f7172A2;

    /* JADX INFO: renamed from: B2 */
    public int f7173B2;

    /* JADX INFO: renamed from: C2 */
    public int f7174C2;

    /* JADX INFO: renamed from: D2 */
    public boolean f7175D2;

    /* JADX INFO: renamed from: E2 */
    public C9781v f7176E2;

    /* JADX INFO: renamed from: F2 */
    public final TimeInterpolator f7177F2;

    /* JADX INFO: renamed from: G2 */
    public InterfaceC6345e f7178G2;

    /* JADX INFO: renamed from: H */
    public final ArrayList f7179H;

    /* JADX INFO: renamed from: H2 */
    public final ArrayList f7180H2;

    /* JADX INFO: renamed from: I2 */
    public C6353m f7181I2;

    /* JADX INFO: renamed from: J2 */
    public ValueAnimator f7182J2;

    /* JADX INFO: renamed from: K2 */
    public ViewPager f7183K2;

    /* JADX INFO: renamed from: L */
    public C6349i f7184L;

    /* JADX INFO: renamed from: L2 */
    public AbstractC8175a f7185L2;

    /* JADX INFO: renamed from: M */
    public final C6348h f7186M;

    /* JADX INFO: renamed from: M2 */
    public C6347g f7187M2;

    /* JADX INFO: renamed from: N2 */
    public C6350j f7188N2;

    /* JADX INFO: renamed from: O2 */
    public C6344d f7189O2;

    /* JADX INFO: renamed from: P2 */
    public boolean f7190P2;

    /* JADX INFO: renamed from: Q */
    public final int f7191Q;

    /* JADX INFO: renamed from: Q2 */
    public int f7192Q2;

    /* JADX INFO: renamed from: R2 */
    public final C0078f f7193R2;

    /* JADX INFO: renamed from: S2 */
    public final int f7194S2;

    /* JADX INFO: renamed from: T2 */
    public final Typeface f7195T2;

    /* JADX INFO: renamed from: U2 */
    public final Typeface f7196U2;

    /* JADX INFO: renamed from: V1 */
    public final int f7197V1;

    /* JADX INFO: renamed from: V2 */
    public final boolean f7198V2;

    /* JADX INFO: renamed from: W2 */
    public final int f7199W2;

    /* JADX INFO: renamed from: X2 */
    public int f7200X2;

    /* JADX INFO: renamed from: Y2 */
    public final int f7201Y2;

    /* JADX INFO: renamed from: Z2 */
    public final int f7202Z2;

    /* JADX INFO: renamed from: a */
    public final int f7203a;

    /* JADX INFO: renamed from: a3 */
    public final int f7204a3;

    /* JADX INFO: renamed from: b */
    public int f7205b;

    /* JADX INFO: renamed from: b3 */
    public final int f7206b3;

    /* JADX INFO: renamed from: c */
    public int f7207c;

    /* JADX INFO: renamed from: c3 */
    public final int f7208c3;

    /* JADX INFO: renamed from: d */
    public int f7209d;

    /* JADX INFO: renamed from: d3 */
    public boolean f7210d3;

    /* JADX INFO: renamed from: e */
    public AbstractC12415gb f7211e;

    /* JADX INFO: renamed from: e3 */
    public int f7212e3;

    /* JADX INFO: renamed from: f */
    public Drawable f7213f;

    /* JADX INFO: renamed from: f3 */
    public int f7214f3;

    /* JADX INFO: renamed from: g3 */
    public final int f7215g3;

    /* JADX INFO: renamed from: h2 */
    public final int f7216h2;

    /* JADX INFO: renamed from: h3 */
    public boolean f7217h3;

    /* JADX INFO: renamed from: i2 */
    public final int f7218i2;

    /* JADX INFO: renamed from: i3 */
    public final boolean f7219i3;

    /* JADX INFO: renamed from: j2 */
    public final int f7220j2;

    /* JADX INFO: renamed from: j3 */
    public final int f7221j3;

    /* JADX INFO: renamed from: k2 */
    public ColorStateList f7222k2;

    /* JADX INFO: renamed from: k3 */
    public final int f7223k3;

    /* JADX INFO: renamed from: l2 */
    public ColorStateList f7224l2;

    /* JADX INFO: renamed from: l3 */
    public final int f7225l3;

    /* JADX INFO: renamed from: m2 */
    public ColorStateList f7226m2;

    /* JADX INFO: renamed from: m3 */
    public final ColorStateList f7227m3;

    /* JADX INFO: renamed from: n2 */
    public Drawable f7228n2;

    /* JADX INFO: renamed from: n3 */
    public final int f7229n3;

    /* JADX INFO: renamed from: o2 */
    public final float f7230o2;

    /* JADX INFO: renamed from: o3 */
    public boolean f7231o3;

    /* JADX INFO: renamed from: p2 */
    public final float f7232p2;

    /* JADX INFO: renamed from: p3 */
    public int f7233p3;

    /* JADX INFO: renamed from: q2 */
    public final float f7234q2;

    /* JADX INFO: renamed from: q3 */
    public int f7235q3;

    /* JADX INFO: renamed from: r2 */
    public final int f7236r2;

    /* JADX INFO: renamed from: r3 */
    public Boolean f7237r3;

    /* JADX INFO: renamed from: s */
    public int f7238s;

    /* JADX INFO: renamed from: s2 */
    public int f7239s2;

    /* JADX INFO: renamed from: s3 */
    public boolean f7240s3;

    /* JADX INFO: renamed from: t2 */
    public final int f7241t2;

    /* JADX INFO: renamed from: t3 */
    public final int f7242t3;

    /* JADX INFO: renamed from: u2 */
    public final int f7243u2;

    /* JADX INFO: renamed from: u3 */
    public final Paint f7244u3;

    /* JADX INFO: renamed from: v2 */
    public int f7245v2;

    /* JADX INFO: renamed from: v3 */
    public final Paint f7246v3;

    /* JADX INFO: renamed from: w2 */
    public final int f7247w2;

    /* JADX INFO: renamed from: w3 */
    public int f7248w3;

    /* JADX INFO: renamed from: x2 */
    public int f7249x2;

    /* JADX INFO: renamed from: x3 */
    public final ContentResolver f7250x3;

    /* JADX INFO: renamed from: y2 */
    public int f7251y2;

    /* JADX INFO: renamed from: y3 */
    public final ColorDrawable f7252y3;

    /* JADX INFO: renamed from: z2 */
    public boolean f7253z2;

    public TabLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m3732a(TabLayout tabLayout, TextView textView, int i11) {
        float f11 = tabLayout.getResources().getConfiguration().fontScale;
        if (textView == null || !tabLayout.f7198V2 || f11 <= 1.3f) {
            return;
        }
        textView.setTextSize(0, (i11 / f11) * 1.3f);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3733b(TabLayout tabLayout, C6352l c6352l, int i11, int i12) {
        Rect rect = new Rect();
        int[] iArr = new int[2];
        c6352l.getDrawingRect(rect);
        c6352l.getLocationOnScreen(iArr);
        rect.offset(iArr[0], iArr[1]);
        return !rect.contains(i11, i12);
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.f7179H;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
        }
        return 56;
    }

    private int getSelectedTabTextColor() {
        ColorStateList colorStateList = this.f7222k2;
        if (colorStateList != null) {
            return colorStateList.getColorForState(new int[]{R.attr.state_selected, R.attr.state_enabled}, colorStateList.getDefaultColor());
        }
        return -1;
    }

    private int getTabMinWidth() {
        int i11 = this.f7241t2;
        if (i11 != -1) {
            return i11;
        }
        if (m3758u() && this.f7231o3) {
            return getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_tablayout_small_screen_icon_only_width);
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f7186M.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    /* JADX INFO: renamed from: h */
    public static void m3734h(TabLayout tabLayout, C6352l c6352l) {
        SeslTabRoundRectIndicator seslTabRoundRectIndicator = c6352l.f28006h2;
        c6352l.setSelected(false);
        if (seslTabRoundRectIndicator != null && !seslTabRoundRectIndicator.isSelected()) {
            seslTabRoundRectIndicator.m3728a();
        }
        C6349i c6349iM3757t = tabLayout.m3757t(tabLayout.getSelectedTabPosition());
        if (c6349iM3757t != null) {
            c6349iM3757t.f27989f.setSelected(true);
            SeslTabRoundRectIndicator seslTabRoundRectIndicator2 = c6349iM3757t.f27989f.f28006h2;
            if (seslTabRoundRectIndicator2 != null) {
                seslTabRoundRectIndicator2.m3731d();
            }
        }
        if (tabLayout.f7194S2 == 1 || seslTabRoundRectIndicator == null || !seslTabRoundRectIndicator.isSelected()) {
            return;
        }
        seslTabRoundRectIndicator.m3730c();
    }

    /* JADX INFO: renamed from: r */
    public static ColorStateList m3735r(int i11, int i12) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i12, i11});
    }

    private void setShowButtonShape(C6352l c6352l) {
        ColorStateList tabTextColors = getTabTextColors();
        if (this.f7194S2 == 1) {
            if (Settings.System.getInt(this.f7250x3, "show_button_background", 0) == 1) {
                ColorDrawable colorDrawable = this.f7252y3;
                int color = colorDrawable != null ? colorDrawable.getColor() : 0;
                if (color == 0) {
                    color = getResources().getColor(AbstractC11782k8.m21089a(getContext()) ? com.samsung.android.app.smartcapture.R.color.sesl_bottom_navigation_background_light : com.samsung.android.app.smartcapture.R.color.sesl_bottom_navigation_background_dark, null);
                }
                Drawable drawable = c6352l.getResources().getDrawable(com.samsung.android.app.smartcapture.R.drawable.sesl_bottom_nav_show_button_shapes_background);
                TextView textView = c6352l.f28001b;
                if (textView != null) {
                    textView.setTextColor(color);
                    c6352l.f28001b.setBackground(drawable);
                    c6352l.f28001b.setBackgroundTintList(tabTextColors);
                }
                TextView textView2 = c6352l.f28008j2;
                if (textView2 != null) {
                    textView2.setTextColor(color);
                    c6352l.f28008j2.setBackground(drawable);
                    c6352l.f28008j2.setBackgroundTintList(tabTextColors);
                }
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m3736A(C6349i c6349i, boolean z9) {
        TabLayout tabLayout;
        ViewPager viewPager;
        if (c6349i != null && !c6349i.f27989f.isEnabled() && (viewPager = this.f7183K2) != null) {
            viewPager.setCurrentItem(getSelectedTabPosition());
            return;
        }
        C6349i c6349i2 = this.f7184L;
        ArrayList arrayList = this.f7180H2;
        if (c6349i2 == c6349i) {
            if (c6349i2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((InterfaceC6345e) arrayList.get(size)).getClass();
                }
                m3749k(c6349i.f27984a);
                return;
            }
            return;
        }
        int i11 = c6349i != null ? c6349i.f27984a : -1;
        if (z9) {
            if ((c6349i2 == null || c6349i2.f27984a == -1) && i11 != -1) {
                tabLayout = this;
                tabLayout.m3738C(i11, 0.0f, true, true, true);
            } else {
                tabLayout = this;
                tabLayout.m3749k(i11);
            }
            if (i11 != -1) {
                tabLayout.m3739D(i11);
            }
        } else {
            tabLayout = this;
        }
        tabLayout.f7184L = c6349i;
        if (c6349i2 != null && c6349i2.f27988e != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((InterfaceC6345e) arrayList.get(size2)).mo5093a(c6349i2);
            }
        }
        if (c6349i != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                ((InterfaceC6345e) arrayList.get(size3)).mo5094b(c6349i);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m3737B(AbstractC8175a abstractC8175a, boolean z9) {
        C6347g c6347g;
        AbstractC8175a abstractC8175a2 = this.f7185L2;
        if (abstractC8175a2 != null && (c6347g = this.f7187M2) != null) {
            abstractC8175a2.f34546a.unregisterObserver(c6347g);
        }
        this.f7185L2 = abstractC8175a;
        if (z9 && abstractC8175a != null) {
            if (this.f7187M2 == null) {
                this.f7187M2 = new C6347g(0, this);
            }
            abstractC8175a.f34546a.registerObserver(this.f7187M2);
        }
        m3761x();
    }

    /* JADX INFO: renamed from: C */
    public final void m3738C(int i11, float f11, boolean z9, boolean z11, boolean z12) {
        float f12;
        float f13 = i11 + f11;
        int iRound = Math.round(f13);
        if (iRound >= 0) {
            C6348h c6348h = this.f7186M;
            if (iRound >= c6348h.getChildCount()) {
                return;
            }
            if (z11) {
                TabLayout tabLayout = c6348h.f27983a;
                tabLayout.f7238s = Math.round(f13);
                View childAt = c6348h.getChildAt(i11);
                View childAt2 = c6348h.getChildAt(i11 + 1);
                if (childAt == null || childAt.getWidth() <= 0) {
                    f12 = f11;
                    Drawable drawable = tabLayout.f7228n2;
                    drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.f7228n2.getBounds().bottom);
                } else {
                    f12 = f11;
                    tabLayout.f7176E2.mo14190d(tabLayout, childAt, childAt2, f12, tabLayout.f7228n2);
                }
                c6348h.postInvalidateOnAnimation();
            } else {
                f12 = f11;
            }
            ValueAnimator valueAnimator = this.f7182J2;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f7182J2.cancel();
            }
            int iM3754p = m3754p(f12, i11);
            int scrollX = getScrollX();
            boolean z13 = (i11 < getSelectedTabPosition() && iM3754p >= scrollX) || (i11 > getSelectedTabPosition() && iM3754p <= scrollX) || i11 == getSelectedTabPosition();
            if (getLayoutDirection() == 1) {
                z13 = (i11 < getSelectedTabPosition() && iM3754p <= scrollX) || (i11 > getSelectedTabPosition() && iM3754p >= scrollX) || i11 == getSelectedTabPosition();
            }
            if (z13 || this.f7192Q2 == 1 || z12) {
                if (i11 < 0) {
                    iM3754p = 0;
                }
                scrollTo(iM3754p, 0);
            }
            if (z9) {
                m3739D(iRound);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m3739D(int i11) {
        SeslTabRoundRectIndicator seslTabRoundRectIndicator;
        C6348h c6348h = this.f7186M;
        int childCount = c6348h.getChildCount();
        if (i11 < childCount) {
            int i12 = 0;
            while (i12 < childCount) {
                View childAt = c6348h.getChildAt(i12);
                if ((i12 != i11 || childAt.isSelected()) && (i12 == i11 || !childAt.isSelected())) {
                    childAt.setSelected(i12 == i11);
                    childAt.setActivated(i12 == i11);
                } else {
                    childAt.setSelected(i12 == i11);
                    childAt.setActivated(i12 == i11);
                    if (childAt instanceof C6352l) {
                        ((C6352l) childAt).m14206k();
                    }
                }
                i12++;
            }
            for (int i13 = 0; i13 < getTabCount(); i13++) {
                C6349i c6349i = (C6349i) this.f7179H.get(i13);
                if (c6349i != null && (seslTabRoundRectIndicator = c6349i.f27989f.f28006h2) != null) {
                    if (i13 != i11) {
                        seslTabRoundRectIndicator.m3728a();
                    } else if (seslTabRoundRectIndicator.getAlpha() != 1.0f) {
                        seslTabRoundRectIndicator.m3731d();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m3740E(ViewPager viewPager, boolean z9) {
        TabLayout tabLayout;
        ArrayList arrayList;
        ArrayList arrayList2;
        ViewPager viewPager2 = this.f7183K2;
        if (viewPager2 != null) {
            C6350j c6350j = this.f7188N2;
            if (c6350j != null && (arrayList2 = viewPager2.f3349L2) != null) {
                arrayList2.remove(c6350j);
            }
            C6344d c6344d = this.f7189O2;
            if (c6344d != null && (arrayList = this.f7183K2.f3352N2) != null) {
                arrayList.remove(c6344d);
            }
        }
        C6353m c6353m = this.f7181I2;
        if (c6353m != null) {
            this.f7180H2.remove(c6353m);
            this.f7181I2 = null;
        }
        if (viewPager != null) {
            this.f7183K2 = viewPager;
            if (this.f7188N2 == null) {
                this.f7188N2 = new C6350j(this);
            }
            C6350j c6350j2 = this.f7188N2;
            c6350j2.f27992c = 0;
            c6350j2.f27991b = 0;
            if (viewPager.f3349L2 == null) {
                viewPager.f3349L2 = new ArrayList();
            }
            viewPager.f3349L2.add(c6350j2);
            C6353m c6353m2 = new C6353m(viewPager, 0);
            this.f7181I2 = c6353m2;
            m3747i(c6353m2);
            AbstractC8175a adapter = viewPager.getAdapter();
            if (adapter != null) {
                m3737B(adapter, true);
            }
            if (this.f7189O2 == null) {
                this.f7189O2 = new C6344d(this);
            }
            C6344d c6344d2 = this.f7189O2;
            c6344d2.f27978a = true;
            if (viewPager.f3352N2 == null) {
                viewPager.f3352N2 = new ArrayList();
            }
            viewPager.f3352N2.add(c6344d2);
            tabLayout = this;
            tabLayout.m3738C(viewPager.getCurrentItem(), 0.0f, true, true, true);
        } else {
            tabLayout = this;
            tabLayout.f7183K2 = null;
            tabLayout.m3737B(null, false);
        }
        tabLayout.f7190P2 = z9;
    }

    /* JADX INFO: renamed from: F */
    public final void m3741F(float f11, int i11) {
        int i12;
        C6348h c6348h = this.f7186M;
        int childCount = c6348h.getChildCount();
        if (childCount <= 0 || (i12 = this.f7233p3) <= 0 || this.f7235q3 <= 0) {
            return;
        }
        if (childCount == 1) {
            View childAt = c6348h.getChildAt(0);
            if (childAt != null) {
                childAt.setTranslationX(0.0f);
                return;
            }
            return;
        }
        float f12 = i11 - i12;
        float f13 = childCount - 1;
        float f14 = f12 / f13;
        float f15 = f13 / 2.0f;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt2 = c6348h.getChildAt(i13);
            if (childAt2 instanceof C6352l) {
                ((C6352l) childAt2).m14198c(f11);
                childAt2.setTranslationX((i13 - f15) * f14);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    /* JADX INFO: renamed from: G */
    public final void m3742G(C6349i c6349i) {
        boolean z9;
        if (c6349i.f27989f == null) {
            return;
        }
        if (this.f7231o3) {
            z9 = c6349i.f27987d == 1 && !TextUtils.isEmpty(null) && TextUtils.isEmpty(null);
        }
        c6349i.f27989f.m14197b(z9);
    }

    /* JADX INFO: renamed from: H */
    public final void m3743H(LinearLayout.LayoutParams layoutParams, boolean z9, boolean z11) {
        if (!m3758u()) {
            int i11 = this.f7251y2;
            if (i11 == 1 && this.f7245v2 == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
                return;
            } else if (i11 == 11 || i11 == 12) {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
                return;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
                return;
            }
        }
        if (this.f7231o3) {
            Resources resources = getResources();
            int dimensionPixelOffset = resources.getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.sesl_tablayout_small_screen_selected_side_margin_icon_only);
            int dimensionPixelOffset2 = (z9 || z11) ? resources.getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.sesl_tablayout_small_screen_selected_side_margin_icon_only) : resources.getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.sesl_tablayout_small_screen_side_margin_icon_only);
            layoutParams.setMarginStart(dimensionPixelOffset);
            layoutParams.setMarginEnd(dimensionPixelOffset2);
        } else {
            int i12 = this.f7208c3;
            int i13 = (z9 || z11) ? i12 : this.f7206b3 - i12;
            layoutParams.setMarginStart(i12);
            layoutParams.setMarginEnd(i13);
        }
        if (this.f7245v2 == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m3744I() {
        ArrayList arrayList = this.f7179H;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            C6352l c6352l = ((C6349i) arrayList.get(i11)).f27989f;
            TextView textView = c6352l.f28001b;
            c6352l.getWidth();
            setShowButtonShape(c6352l);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m3745J(boolean z9) {
        C6348h c6348h = this.f7186M;
        int childCount = c6348h.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = c6348h.getChildAt(i11);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            m3743H(layoutParams, childCount == 1, i11 == childCount + (-1));
            childAt.setLayoutParams(layoutParams);
            if (z9) {
                childAt.requestLayout();
            }
            i11++;
        }
        m3744I();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // p414r3.InterfaceC8834a
    /* JADX INFO: renamed from: c */
    public final void mo652c(int i11, int i12, boolean z9, float f11) {
        if (z9) {
            i11 = i12;
        }
        this.f7233p3 = i11;
        this.f7235q3 = i12;
        int i13 = 0;
        if (this.f7237r3 == null) {
            this.f7237r3 = Boolean.valueOf(getClipChildren());
            this.f7240s3 = getClipToPadding();
            setClipChildren(false);
            setClipToPadding(false);
        }
        while (true) {
            C6348h c6348h = this.f7186M;
            if (i13 >= c6348h.getChildCount()) {
                return;
            }
            View childAt = c6348h.getChildAt(i13);
            if (childAt instanceof C6352l) {
                ((C6352l) childAt).m14198c(f11);
            }
            i13++;
        }
    }

    @Override // p414r3.InterfaceC8834a
    /* JADX INFO: renamed from: d */
    public final void mo653d(float f11, int i11) {
        m3741F(f11, i11);
        m3763z();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i11 = this.f7242t3;
        if (i11 <= 0 || this.f7251y2 != 14) {
            super.dispatchDraw(canvas);
            return;
        }
        int iMin = Math.min(i11, getWidth() / 2);
        boolean zCanScrollHorizontally = canScrollHorizontally(-1);
        boolean zCanScrollHorizontally2 = canScrollHorizontally(1);
        if (iMin <= 0 || !(zCanScrollHorizontally || zCanScrollHorizontally2)) {
            super.dispatchDraw(canvas);
            return;
        }
        int i12 = this.f7248w3;
        Paint paint = this.f7246v3;
        Paint paint2 = this.f7244u3;
        if (i12 != iMin) {
            this.f7248w3 = iMin;
            float f11 = iMin;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint2.setShader(new LinearGradient(0.0f, 0.0f, f11, 0.0f, -16777216, 0, tileMode));
            paint.setShader(new LinearGradient(0.0f, 0.0f, f11, 0.0f, 0, -16777216, tileMode));
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int width = getWidth() + scrollX;
        int height = getHeight() + scrollY;
        float f12 = scrollX;
        float f13 = scrollY;
        Canvas canvas2 = canvas;
        int iSaveLayer = canvas2.saveLayer(f12, f13, width, height, null);
        super.dispatchDraw(canvas);
        if (zCanScrollHorizontally) {
            int iSave = canvas2.save();
            canvas2.translate(f12, f13);
            canvas2.drawRect(0.0f, 0.0f, iMin, getHeight(), paint2);
            canvas2.restoreToCount(iSave);
        }
        if (zCanScrollHorizontally2) {
            int iSave2 = canvas2.save();
            canvas2.translate(width - iMin, f13);
            canvas.drawRect(0.0f, 0.0f, iMin, getHeight(), paint);
            canvas2 = canvas;
            canvas2.restoreToCount(iSave2);
        }
        canvas2.restoreToCount(iSaveLayer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.f7251y2 != 14 || getAlpha() == 1.0f || motionEvent.getActionMasked() == 10) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return false;
    }

    @Override // p414r3.InterfaceC8834a
    /* JADX INFO: renamed from: e */
    public final void mo654e(float f11, int i11) {
        m3741F(f11, i11);
    }

    @Override // p297m.InterfaceC7031a
    /* JADX INFO: renamed from: f */
    public final boolean mo3746f() {
        return this.f7211e != null;
    }

    @Override // p414r3.InterfaceC8834a
    /* JADX INFO: renamed from: g */
    public final void mo655g() {
        this.f7233p3 = -1;
        this.f7235q3 = -1;
        m3763z();
        int i11 = 0;
        while (true) {
            C6348h c6348h = this.f7186M;
            if (i11 >= c6348h.getChildCount()) {
                return;
            }
            View childAt = c6348h.getChildAt(i11);
            if (childAt instanceof C6352l) {
                ((C6352l) childAt).m14198c(1.0f);
                childAt.setTranslationX(0.0f);
            }
            i11++;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Override // p297m.InterfaceC7031a
    public /* bridge */ /* synthetic */ View getBlurTargetView() {
        return null;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public float getLeftFadingEdgeStrength() {
        int scrollX = getScrollX();
        if (scrollX <= 0) {
            return 0.0f;
        }
        int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength();
        if (horizontalFadingEdgeLength <= 0) {
            return 100.0f;
        }
        return Math.min(1.0f, scrollX / horizontalFadingEdgeLength);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public float getRightFadingEdgeStrength() {
        int iComputeHorizontalScrollRange = (computeHorizontalScrollRange() - getWidth()) - getScrollX();
        if (iComputeHorizontalScrollRange <= 0) {
            return 0.0f;
        }
        int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength();
        if (horizontalFadingEdgeLength <= 0) {
            return 100.0f;
        }
        return Math.min(1.0f, iComputeHorizontalScrollRange / horizontalFadingEdgeLength);
    }

    public int getSelectedTabPosition() {
        C6349i c6349i = this.f7184L;
        if (c6349i != null) {
            return c6349i.f27984a;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f7179H.size();
    }

    public int getTabGravity() {
        return this.f7245v2;
    }

    public ColorStateList getTabIconTint() {
        return this.f7224l2;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f7174C2;
    }

    public int getTabIndicatorGravity() {
        return this.f7249x2;
    }

    public int getTabMaxWidth() {
        return this.f7239s2;
    }

    public int getTabMode() {
        return this.f7251y2;
    }

    public ColorStateList getTabRippleColor() {
        return this.f7226m2;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f7228n2;
    }

    public ColorStateList getTabTextColors() {
        return this.f7222k2;
    }

    @Override // p414r3.InterfaceC8834a
    public View getView() {
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final void m3747i(InterfaceC6345e interfaceC6345e) {
        ArrayList arrayList = this.f7180H2;
        if (arrayList.contains(interfaceC6345e)) {
            return;
        }
        arrayList.add(interfaceC6345e);
    }

    /* JADX INFO: renamed from: j */
    public final void m3748j(C6349i c6349i, boolean z9) {
        ArrayList arrayList = this.f7179H;
        int size = arrayList.size();
        if (c6349i.f27988e != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        c6349i.f27984a = size;
        arrayList.add(size, c6349i);
        int size2 = arrayList.size();
        int i11 = -1;
        for (int i12 = size + 1; i12 < size2; i12++) {
            if (((C6349i) arrayList.get(i12)).f27984a == this.f7238s) {
                i11 = i12;
            }
            ((C6349i) arrayList.get(i12)).f27984a = i12;
        }
        this.f7238s = i11;
        C6352l c6352l = c6349i.f27989f;
        c6352l.setSelected(false);
        c6352l.setActivated(false);
        int i13 = c6349i.f27984a;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m3743H(layoutParams, false, false);
        this.f7186M.addView(c6352l, i13, layoutParams);
        if (m3758u()) {
            m3745J(true);
        }
        c6352l.post(new RunnableC6343c(0, this, c6352l));
        if (this.f7231o3) {
            m3753o(c6349i, true);
        }
        if (z9) {
            TabLayout tabLayout = c6349i.f27988e;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.m3736A(c6349i, true);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3749k(int i11) {
        if (i11 == -1) {
            return;
        }
        if (getWindowToken() != null && isLaidOut()) {
            C6348h c6348h = this.f7186M;
            int childCount = c6348h.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                if (c6348h.getChildAt(i12).getWidth() > 0) {
                }
            }
            int scrollX = getScrollX();
            int iM3754p = m3754p(0.0f, i11);
            if (scrollX != iM3754p) {
                m3756s();
                this.f7182J2.setIntValues(scrollX, iM3754p);
                this.f7182J2.start();
                return;
            }
            return;
        }
        m3738C(i11, 0.0f, true, true, true);
    }

    /* JADX INFO: renamed from: l */
    public final void m3750l(Context context) {
        AbstractC12415gb c7711d;
        AbstractC12415gb abstractC12415gb = this.f7211e;
        if (abstractC12415gb != null) {
            abstractC12415gb.mo16259b(this);
        }
        this.f7211e = null;
        float dimension = context.getResources().getDimension(com.samsung.android.app.smartcapture.R.dimen.sesl_tablayout_item_radius);
        int i11 = this.f7209d;
        C7708a c7708a = new C7708a(AbstractC7710c.f32202e, AbstractC7710c.f32203f);
        C7425b c7425b = new C7425b();
        Drawable drawable = this.f7213f;
        Drawable drawable2 = drawable != null ? drawable : null;
        Float fValueOf = Float.valueOf(dimension);
        if (i11 == 0) {
            c7711d = new C7711d(i11, fValueOf, c7708a, c7425b, drawable2);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException(AbstractC8471a.m17546g(i11, "blurMode(", ") is not supported. support mode: BLUR_MODE_CANVAS, BLUR_MODE_WINDOW"));
            }
            c7711d = new C7709b(i11, c7708a, c7425b, drawable2);
        }
        if (this.f7194S2 == 1 && m3758u() && c7711d.mo16258a(this)) {
            this.f7211e = c7711d;
        } else {
            this.f7211e = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x007e  */
    /* JADX INFO: renamed from: m */
    public final void m3751m() {
        int i11;
        setHorizontalFadingEdgeEnabled(this.f7251y2 == 14 && this.f7242t3 <= 0);
        boolean zM3758u = m3758u();
        C6348h c6348h = this.f7186M;
        if (zM3758u) {
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.sesl_tablayout_maintab_inner_padding);
            if (this.f7231o3) {
                int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.sesl_tablayout_small_screen_edge_padding);
                c6348h.setPaddingRelative(dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset);
            } else {
                c6348h.setPaddingRelative(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            }
        } else {
            c6348h.setPaddingRelative(0, 0, 0, 0);
        }
        int i12 = this.f7251y2;
        if (i12 == 0) {
            i11 = this.f7245v2;
            if (i11 == 0) {
                if (i11 != 1) {
                    c6348h.setGravity(1);
                } else if (i11 == 2) {
                    c6348h.setGravity(8388611);
                }
            } else if (i12 == 14 || this.f7200X2 != 0 || this.f7199W2 == 1) {
                Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
                c6348h.setGravity(8388611);
            } else {
                c6348h.setGravity(8388611);
            }
        } else if (i12 != 1 && i12 != 2) {
            switch (i12) {
                case 11:
                case 12:
                case 14:
                    i11 = this.f7245v2;
                    if (i11 == 0) {
                        if (i12 == 14) {
                        }
                        Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
                        c6348h.setGravity(8388611);
                    } else if (i11 != 1) {
                        c6348h.setGravity(1);
                    } else if (i11 == 2) {
                        c6348h.setGravity(8388611);
                    }
                    break;
                case 13:
                    if (this.f7245v2 == 2) {
                        Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
                    }
                    c6348h.setGravity(1);
                    break;
            }
        } else {
            if (this.f7245v2 == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            c6348h.setGravity(1);
        }
        m3745J(true);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    /* JADX INFO: renamed from: n */
    public final boolean m3752n() {
        boolean z9;
        if (this.f7251y2 == 13) {
            Configuration configuration = getResources().getConfiguration();
            AbstractC6405j.m14278f(configuration, "configuration");
            if (configuration.screenWidthDp >= 401 || configuration.screenHeightDp >= 442) {
                z9 = false;
            } else {
                z9 = true;
            }
        } else {
            z9 = false;
        }
        if (this.f7231o3 == z9) {
            return false;
        }
        this.f7231o3 = z9;
        for (int i11 = 0; i11 < getTabCount(); i11++) {
            C6349i c6349iM3757t = m3757t(i11);
            if (c6349iM3757t != null) {
                m3753o(c6349iM3757t, z9);
            }
        }
        m3745J(true);
        requestLayout();
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final void m3753o(C6349i c6349i, boolean z9) {
        if (z9) {
            if (c6349i.f27987d == -1) {
                c6349i.f27987d = c6349i.f27986c;
            }
            c6349i.f27986c = 0;
            c6349i.m14192a();
            m3742G(c6349i);
        } else {
            int i11 = c6349i.f27987d;
            if (i11 != -1) {
                c6349i.f27986c = i11;
                c6349i.f27987d = -1;
                c6349i.m14192a();
                C6352l c6352l = c6349i.f27989f;
                if (c6352l != null) {
                    c6352l.m14197b(false);
                }
            }
        }
        C6352l c6352l2 = c6349i.f27989f;
        if (c6352l2 != null) {
            c6352l2.m14205j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C6352l c6352l;
        super.onAttachedToWindow();
        for (int i11 = 0; i11 < getTabCount(); i11++) {
            C6349i c6349iM3757t = m3757t(i11);
            if (c6349iM3757t != null && (c6352l = c6349iM3757t.f27989f) != null) {
                View view = c6352l.f28007i2;
                if (view != null) {
                    view.setAlpha(0.0f);
                }
                if (c6349iM3757t.f27989f.f28006h2 != null) {
                    if (getSelectedTabPosition() == i11) {
                        c6349iM3757t.f27989f.f28006h2.m3731d();
                    } else {
                        c6349iM3757t.f27989f.f28006h2.m3728a();
                    }
                }
            }
        }
        Drawable background = getBackground();
        if (background instanceof C5377i) {
            AbstractC11216o1.m20513b(this, (C5377i) background);
        }
        m3752n();
        if (this.f7183K2 == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                m3740E((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        C6352l c6352l;
        View view;
        super.onConfigurationChanged(configuration);
        for (int i11 = 0; i11 < getTabCount(); i11++) {
            C6349i c6349iM3757t = m3757t(i11);
            if (c6349iM3757t != null && (c6352l = c6349iM3757t.f27989f) != null && (view = c6352l.f28007i2) != null) {
                view.setAlpha(0.0f);
            }
        }
        if (m3752n()) {
            return;
        }
        m3745J(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m3763z();
        if (this.f7190P2) {
            setupWithViewPager(null);
            this.f7190P2 = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return m3759v() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        super.onLayout(z9, i11, i12, i13, i14);
        m3744I();
        if (z9) {
            this.f7207c = Math.max(this.f7207c, i13 - i11);
        }
        int i15 = (this.f7251y2 == 1 || !(canScrollHorizontally(1) || canScrollHorizontally(-1))) ? this.f7207c : this.f7203a;
        if (this.f7205b != i15) {
            Method methodM21105d = AbstractC11804m6.m21105d(HorizontalScrollView.class, "hidden_setTouchSlop", Integer.TYPE);
            if (methodM21105d != null) {
                AbstractC11804m6.m21109h(this, methodM21105d, Integer.valueOf(i15));
            }
            this.f7205b = i15;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c2  */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        int measuredWidth;
        int iRound = Math.round(AbstractC8939k.m18234d(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i12);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i12 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + iRound, 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i12) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i11);
        int i13 = this.f7243u2;
        if (mode2 != 0) {
            this.f7239s2 = i13 > 0 ? i13 : (int) (size - AbstractC8939k.m18234d(getContext(), 56));
        }
        if (this.f7251y2 == 14 && i13 <= 0) {
            this.f7239s2 = 0;
        }
        super.onMeasure(i11, i12);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i14 = this.f7251y2;
            if (i14 == 0) {
                if (childAt.getMeasuredWidth() < getMeasuredWidth()) {
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height);
                    if (m3758u()) {
                        measuredWidth = View.MeasureSpec.getSize(i11);
                    } else {
                        measuredWidth = getMeasuredWidth();
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), childMeasureSpec);
                }
            } else if (i14 != 1) {
                if (i14 != 2) {
                    switch (i14) {
                        case 11:
                        case 12:
                            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height);
                            if (m3758u()) {
                                measuredWidth = View.MeasureSpec.getSize(i11);
                            } else {
                                measuredWidth = getMeasuredWidth();
                            }
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), childMeasureSpec2);
                            break;
                        case 13:
                            if (childAt.getMeasuredWidth() != getMeasuredWidth()) {
                                int childMeasureSpec3 = ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height);
                                if (m3758u()) {
                                    measuredWidth = View.MeasureSpec.getSize(i11);
                                } else {
                                    measuredWidth = getMeasuredWidth();
                                }
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), childMeasureSpec3);
                            }
                            break;
                        case 14:
                            if (childAt.getMeasuredWidth() < getMeasuredWidth()) {
                                int childMeasureSpec4 = ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height);
                                if (m3758u()) {
                                    measuredWidth = View.MeasureSpec.getSize(i11);
                                } else {
                                    measuredWidth = getMeasuredWidth();
                                }
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), childMeasureSpec4);
                            }
                            break;
                    }
                } else if (childAt.getMeasuredWidth() < getMeasuredWidth()) {
                    int childMeasureSpec5 = ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height);
                    if (m3758u()) {
                        measuredWidth = View.MeasureSpec.getSize(i11);
                    } else {
                        measuredWidth = getMeasuredWidth();
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), childMeasureSpec5);
                }
            } else if (childAt.getMeasuredWidth() != getMeasuredWidth()) {
                int childMeasureSpec6 = ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height);
                if (m3758u()) {
                    measuredWidth = View.MeasureSpec.getSize(i11);
                } else {
                    measuredWidth = getMeasuredWidth();
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), childMeasureSpec6);
            }
            m3755q();
            if (!this.f7210d3 || getChildAt(0).getMeasuredWidth() >= getMeasuredWidth()) {
                setPaddingRelative(0, 0, 0, 0);
            } else {
                setPaddingRelative((getMeasuredWidth() - getChildAt(0).getMeasuredWidth()) / 2, 0, 0, 0);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || m3759v()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i11) {
        C6352l c6352l;
        View view2;
        super.onVisibilityChanged(view, i11);
        for (int i12 = 0; i12 < getTabCount(); i12++) {
            C6349i c6349iM3757t = m3757t(i12);
            if (c6349iM3757t != null && (c6352l = c6349iM3757t.f27989f) != null && (view2 = c6352l.f28007i2) != null) {
                view2.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final int m3754p(float f11, int i11) {
        C6348h c6348h;
        View childAt;
        int i12 = this.f7251y2;
        if ((i12 != 0 && i12 != 2 && i12 != 11 && i12 != 12 && i12 != 14) || (childAt = (c6348h = this.f7186M).getChildAt(i11)) == null) {
            return 0;
        }
        int i13 = i11 + 1;
        View childAt2 = i13 < c6348h.getChildCount() ? c6348h.getChildAt(i13) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i14 = (int) ((width + width2) * 0.5f * f11);
        return getLayoutDirection() == 0 ? left + i14 : left - i14;
    }

    /* JADX INFO: renamed from: q */
    public final void m3755q() {
        int measuredWidth = getMeasuredWidth();
        if (measuredWidth <= ((int) ((getContext().getResources().getDisplayMetrics().densityDpi / 160.0f) * getResources().getInteger(com.samsung.android.app.smartcapture.R.integer.sesl_tablayout_over_screen_width_dp)))) {
            this.f7210d3 = false;
        } else {
            this.f7210d3 = true;
            this.f7212e3 = (int) (getResources().getFloat(com.samsung.android.app.smartcapture.R.dimen.sesl_tablayout_over_screen_max_width_rate) * measuredWidth);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m3756s() {
        if (this.f7182J2 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f7182J2 = valueAnimator;
            valueAnimator.setInterpolator(this.f7177F2);
            this.f7182J2.setDuration(this.f7247w2);
            this.f7182J2.addUpdateListener(new C4708o(2, this));
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(drawable);
        this.f7213f = getBackground();
    }

    @Override // p297m.InterfaceC7031a
    public void setBlurMode(int i11) {
        this.f7209d = i11;
        m3750l(getContext());
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        super.setElevation(f11);
        Drawable background = getBackground();
        if (background instanceof C5377i) {
            ((C5377i) background).m12881i(f11);
        }
    }

    @Override // android.view.View
    public void setHorizontalFadingEdgeEnabled(boolean z9) {
        if (this.f7242t3 <= 0 || this.f7251y2 != 14) {
            super.setHorizontalFadingEdgeEnabled(z9);
        } else {
            super.setHorizontalFadingEdgeEnabled(false);
        }
    }

    public void setInlineLabel(boolean z9) {
        if (this.f7253z2 == z9) {
            return;
        }
        this.f7253z2 = z9;
        int i11 = 0;
        while (true) {
            C6348h c6348h = this.f7186M;
            if (i11 >= c6348h.getChildCount()) {
                m3751m();
                return;
            }
            View childAt = c6348h.getChildAt(i11);
            if (childAt instanceof C6352l) {
                C6352l c6352l = (C6352l) childAt;
                c6352l.setOrientation(!c6352l.f28021v2.f7253z2 ? 1 : 0);
                TextView textView = c6352l.f28017s;
                if (textView == null && c6352l.f27995H == null) {
                    c6352l.m14207l(c6352l.f28001b, c6352l.f28002c, true);
                } else {
                    c6352l.m14207l(textView, c6352l.f27995H, false);
                }
            }
            i11++;
        }
    }

    public void setInlineLabelResource(int i11) {
        setInlineLabel(getResources().getBoolean(i11));
    }

    @Deprecated
    public void setOnTabSelectedListener(InterfaceC6346f interfaceC6346f) {
        setOnTabSelectedListener((InterfaceC6345e) interfaceC6346f);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m3756s();
        this.f7182J2.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = drawable.mutate();
        this.f7228n2 = drawableMutate;
        drawableMutate.setTintList(null);
        int intrinsicHeight = this.f7173B2;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.f7228n2.getIntrinsicHeight();
        }
        this.f7186M.m14191a(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(int i11) {
        int i12;
        m3745J(false);
        this.f7214f3 = i11;
        boolean z9 = this.f7219i3;
        int i13 = this.f7194S2;
        if (z9 && i13 == 2) {
            this.f7217h3 = true;
        }
        Iterator it = this.f7179H.iterator();
        while (it.hasNext()) {
            C6352l c6352l = ((C6349i) it.next()).f27989f;
            SeslTabRoundRectIndicator seslTabRoundRectIndicator = c6352l.f28006h2;
            if (seslTabRoundRectIndicator != null) {
                if (i13 != 2 || (i12 = this.f7215g3) == -1) {
                    c6352l.m14196a(i11);
                } else {
                    c6352l.m14196a(i12);
                }
                seslTabRoundRectIndicator.invalidate();
            }
        }
    }

    public void setSelectedTabIndicatorGravity(int i11) {
        if (this.f7249x2 != i11) {
            this.f7249x2 = i11;
            this.f7186M.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i11) {
        this.f7173B2 = i11;
        this.f7186M.m14191a(i11);
    }

    public void setTabGravity(int i11) {
        if (this.f7251y2 == 14 && this.f7199W2 != 1 && this.f7245v2 == i11 && this.f7200X2 != i11) {
            this.f7200X2 = i11;
            m3751m();
            return;
        }
        this.f7200X2 = i11;
        if (this.f7245v2 != i11) {
            this.f7245v2 = i11;
            m3751m();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f7224l2 != colorStateList) {
            this.f7224l2 = colorStateList;
            ArrayList arrayList = this.f7179H;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((C6349i) arrayList.get(i11)).m14192a();
            }
        }
    }

    public void setTabIconTintResource(int i11) {
        setTabIconTint(AbstractC11411yc.m20680a(getContext(), i11));
    }

    public void setTabIndicatorAnimationMode(int i11) {
        this.f7174C2 = i11;
        if (i11 == 0) {
            this.f7176E2 = new C9781v();
            return;
        }
        if (i11 == 1) {
            this.f7176E2 = new C6341a(0);
        } else {
            if (i11 == 2) {
                this.f7176E2 = new C6341a(1);
                return;
            }
            throw new IllegalArgumentException(i11 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z9) {
        this.f7172A2 = z9;
        int i11 = C6348h.f27982b;
        C6348h c6348h = this.f7186M;
        c6348h.getClass();
        c6348h.postInvalidateOnAnimation();
    }

    public void setTabMode(int i11) {
        if (i11 != this.f7251y2) {
            this.f7251y2 = i11;
            m3752n();
            m3751m();
            m3744I();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f7226m2 == colorStateList) {
            return;
        }
        this.f7226m2 = colorStateList;
        int i11 = 0;
        while (true) {
            C6348h c6348h = this.f7186M;
            if (i11 >= c6348h.getChildCount()) {
                return;
            }
            View childAt = c6348h.getChildAt(i11);
            if (childAt instanceof C6352l) {
                Context context = getContext();
                int i12 = C6352l.f27994w2;
                ((C6352l) childAt).m14204i(context);
            }
            i11++;
        }
    }

    public void setTabRippleColorResource(int i11) {
        setTabRippleColor(AbstractC11411yc.m20680a(getContext(), i11));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f7222k2 != colorStateList) {
            this.f7222k2 = colorStateList;
            ArrayList arrayList = this.f7179H;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((C6349i) arrayList.get(i11)).m14192a();
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(AbstractC8175a abstractC8175a) {
        m3737B(abstractC8175a, false);
    }

    public void setUnboundedRipple(boolean z9) {
        if (this.f7175D2 == z9) {
            return;
        }
        this.f7175D2 = z9;
        int i11 = 0;
        while (true) {
            C6348h c6348h = this.f7186M;
            if (i11 >= c6348h.getChildCount()) {
                return;
            }
            View childAt = c6348h.getChildAt(i11);
            if (childAt instanceof C6352l) {
                Context context = getContext();
                int i12 = C6352l.f27994w2;
                ((C6352l) childAt).m14204i(context);
            }
            i11++;
        }
    }

    public void setUnboundedRippleResource(int i11) {
        setUnboundedRipple(getResources().getBoolean(i11));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        m3740E(viewPager, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    /* JADX INFO: renamed from: t */
    public final C6349i m3757t(int i11) {
        if (i11 < 0 || i11 >= getTabCount()) {
            return null;
        }
        return (C6349i) this.f7179H.get(i11);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m3758u() {
        int i11 = this.f7251y2;
        return i11 == 13 || i11 == 14;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m3759v() {
        return getTabMode() == 0 || getTabMode() == 2 || getTabMode() == 14;
    }

    /* JADX INFO: renamed from: w */
    public final C6349i m3760w() {
        C6349i c6349i = (C6349i) f7171z3.mo252a();
        if (c6349i == null) {
            c6349i = new C6349i();
            c6349i.f27984a = -1;
            c6349i.f27986c = 1;
            c6349i.f27987d = -1;
        }
        c6349i.f27988e = this;
        C0078f c0078f = this.f7193R2;
        C6352l c6352l = c0078f != null ? (C6352l) c0078f.mo252a() : null;
        if (c6352l == null) {
            c6352l = new C6352l(getContext(), this);
        }
        View view = c6352l.f28007i2;
        if (view != null) {
            view.setAlpha(0.0f);
        }
        ConstraintLayout constraintLayout = c6352l.f27999V1;
        if (constraintLayout != null) {
            constraintLayout.removeView(null);
            c6352l.f27999V1.removeView(null);
        }
        c6352l.setTab(c6349i);
        c6352l.setFocusable(true);
        c6352l.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(null)) {
            c6352l.setContentDescription(null);
        } else {
            c6352l.setContentDescription(null);
        }
        c6349i.f27989f = c6352l;
        return c6349i;
    }

    /* JADX INFO: renamed from: x */
    public final void m3761x() {
        int currentItem;
        m3762y();
        AbstractC8175a abstractC8175a = this.f7185L2;
        if (abstractC8175a != null) {
            int iMo14649c = abstractC8175a.mo14649c();
            for (int i11 = 0; i11 < iMo14649c; i11++) {
                C6349i c6349iM3760w = m3760w();
                this.f7185L2.getClass();
                if (TextUtils.isEmpty(null) && !TextUtils.isEmpty(null)) {
                    c6349iM3760w.f27989f.setContentDescription(null);
                }
                c6349iM3760w.m14192a();
                TabLayout tabLayout = c6349iM3760w.f27988e;
                if (tabLayout != null && tabLayout.f7231o3) {
                    tabLayout.m3742G(c6349iM3760w);
                }
                m3748j(c6349iM3760w, false);
            }
            ViewPager viewPager = this.f7183K2;
            if (viewPager == null || iMo14649c <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            m3736A(m3757t(currentItem), true);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m3762y() {
        C6348h c6348h = this.f7186M;
        for (int childCount = c6348h.getChildCount() - 1; childCount >= 0; childCount--) {
            C6352l c6352l = (C6352l) c6348h.getChildAt(childCount);
            c6348h.removeViewAt(childCount);
            if (c6352l != null) {
                c6352l.m14197b(false);
                c6352l.setTab(null);
                c6352l.setSelected(false);
                this.f7193R2.mo254c(c6352l);
            }
            requestLayout();
        }
        Iterator it = this.f7179H.iterator();
        while (it.hasNext()) {
            C6349i c6349i = (C6349i) it.next();
            it.remove();
            c6349i.f27988e = null;
            c6349i.f27989f = null;
            c6349i.f27984a = -1;
            c6349i.f27985b = null;
            c6349i.f27986c = 1;
            c6349i.f27987d = -1;
            f7171z3.mo254c(c6349i);
        }
        this.f7184L = null;
    }

    /* JADX INFO: renamed from: z */
    public final void m3763z() {
        Boolean bool = this.f7237r3;
        if (bool == null) {
            return;
        }
        setClipChildren(bool.booleanValue());
        setClipToPadding(this.f7240s3);
        this.f7237r3 = null;
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.samsung.android.app.smartcapture.R.attr.tabStyle);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i11) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(InterfaceC6345e interfaceC6345e) {
        InterfaceC6345e interfaceC6345e2 = this.f7178G2;
        if (interfaceC6345e2 != null) {
            this.f7180H2.remove(interfaceC6345e2);
        }
        this.f7178G2 = interfaceC6345e;
        if (interfaceC6345e != null) {
            m3747i(interfaceC6345e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLayout(Context context, AttributeSet attributeSet, int i11) {
        int i12;
        int resourceId;
        Drawable drawableM20516a;
        super(AbstractC7520a.m16047a(context, attributeSet, i11, com.samsung.android.app.smartcapture.R.style.Widget_Design_TabLayout), attributeSet, i11);
        int i13 = com.samsung.android.app.smartcapture.R.style.Widget_Design_TabLayout;
        this.f7209d = 2;
        this.f7238s = -1;
        this.f7179H = new ArrayList();
        this.f7220j2 = -1;
        this.f7239s2 = EnumC1814f0.EDITION_MAX_VALUE;
        this.f7173B2 = -1;
        this.f7180H2 = new ArrayList();
        this.f7193R2 = new C0078f(12);
        this.f7198V2 = false;
        this.f7201Y2 = -1;
        this.f7202Z2 = -1;
        this.f7210d3 = false;
        this.f7212e3 = -1;
        this.f7215g3 = -1;
        this.f7221j3 = 1;
        this.f7223k3 = 1;
        this.f7231o3 = false;
        this.f7233p3 = -1;
        this.f7235q3 = -1;
        Paint paint = new Paint();
        this.f7244u3 = paint;
        Paint paint2 = new Paint();
        this.f7246v3 = paint2;
        this.f7248w3 = -1;
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        C6348h c6348h = new C6348h(context2, this);
        this.f7186M = c6348h;
        super.addView(c6348h, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC3985a.f20739x, i11, AbstractC11782k8.m21089a(context2) ? com.samsung.android.app.smartcapture.R.style.Widget_Design_TabLayout_Light : i13);
        boolean z9 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(2, false);
        int i14 = typedArrayObtainStyledAttributes.getInt(7, 1);
        this.f7194S2 = i14;
        if (z11 && i14 == 1 && !TextUtils.isEmpty(Settings.System.getString(context2.getContentResolver(), "current_sec_active_themepackage"))) {
            setBackground(context2.getDrawable(new C7427d(com.samsung.android.app.smartcapture.R.drawable.sesl_tablayout_maintab_background_for_theme, com.samsung.android.app.smartcapture.R.drawable.sesl_tablayout_maintab_background_dark_for_theme).mo15950a(context2).intValue()));
        }
        ColorStateList colorStateListM20957a = AbstractC11672b6.m20957a(getBackground());
        if (colorStateListM20957a != null) {
            C5377i c5377i = new C5377i();
            c5377i.m12882j(colorStateListM20957a);
            c5377i.m12879g(context2);
            c5377i.m12881i(getElevation());
            setBackground(c5377i);
        }
        if (z12) {
            AbstractC12614rd.m22143a(this, context2, getResources().getDimension(com.samsung.android.app.smartcapture.R.dimen.sesl_tablayout_item_radius), AbstractC11782k8.m21089a(context2));
        }
        setSelectedTabIndicator((!typedArrayObtainStyledAttributes.hasValue(15) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(15, 0)) == 0 || (drawableM20516a = AbstractC11227oc.m20516a(context2, resourceId)) == null) ? typedArrayObtainStyledAttributes.getDrawable(15) : drawableM20516a);
        setSelectedTabIndicatorColor(typedArrayObtainStyledAttributes.getColor(18, 0));
        c6348h.m14191a(typedArrayObtainStyledAttributes.getDimensionPixelSize(21, -1));
        this.f7214f3 = typedArrayObtainStyledAttributes.getColor(18, 0);
        setSelectedTabIndicatorGravity(typedArrayObtainStyledAttributes.getInt(20, 0));
        setTabIndicatorAnimationMode(typedArrayObtainStyledAttributes.getInt(17, 0));
        setTabIndicatorFullWidth(typedArrayObtainStyledAttributes.getBoolean(19, true));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(26, 0);
        this.f7197V1 = dimensionPixelSize;
        this.f7191Q = dimensionPixelSize;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(29, dimensionPixelSize);
        this.f7191Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(30, dimensionPixelSize);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(28, dimensionPixelSize);
        this.f7197V1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(27, dimensionPixelSize);
        if (AbstractC10238q8.m19508b(context2, com.samsung.android.app.smartcapture.R.attr.isMaterial3Theme, false)) {
            this.f7216h2 = com.samsung.android.app.smartcapture.R.attr.textAppearanceTitleSmall;
        } else {
            this.f7216h2 = com.samsung.android.app.smartcapture.R.attr.textAppearanceButton;
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(34, com.samsung.android.app.smartcapture.R.style.TextAppearance_Design_Tab);
        this.f7218i2 = resourceId2;
        int[] iArr = AbstractC5200a.f24252A;
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(resourceId2, iArr);
        float dimensionPixelSize2 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, 0);
        this.f7230o2 = dimensionPixelSize2;
        this.f7198V2 = typedArrayObtainStyledAttributes2.getText(0).toString().contains("sp");
        this.f7222k2 = AbstractC10248r8.m19518a(context2, typedArrayObtainStyledAttributes2, 3);
        Resources resources = getResources();
        this.f7207c = resources.getDisplayMetrics().widthPixels;
        int scaledTouchSlop = ViewConfiguration.get(context2).getScaledTouchSlop();
        this.f7203a = scaledTouchSlop;
        this.f7205b = scaledTouchSlop;
        Typeface typefaceCreate = Typeface.create("sec", 0);
        this.f7195T2 = Typeface.create(typefaceCreate, SeslTokenTypography.FontWeight.basic_token_sys_font_weight_600_semibold, false);
        this.f7196U2 = Typeface.create(typefaceCreate, SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular, false);
        this.f7221j3 = resources.getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_tablayout_subtab_indicator_height);
        this.f7223k3 = resources.getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_tablayout_subtab_indicator_2nd_height);
        this.f7204a3 = resources.getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_tab_min_side_space);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(8, com.samsung.android.app.smartcapture.R.style.TextAppearance_Design_Tab_SubText);
        this.f7225l3 = resourceId3;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(resourceId3, iArr);
        try {
            this.f7227m3 = AbstractC10248r8.m19518a(context2, typedArrayObtainStyledAttributes3, 3);
            this.f7229n3 = typedArrayObtainStyledAttributes3.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            typedArrayObtainStyledAttributes3.recycle();
            if (typedArrayObtainStyledAttributes.hasValue(9)) {
                this.f7227m3 = AbstractC10248r8.m19518a(context2, typedArrayObtainStyledAttributes, 9);
            }
            if (typedArrayObtainStyledAttributes.hasValue(5)) {
                i12 = 0;
                this.f7227m3 = m3735r(this.f7227m3.getDefaultColor(), typedArrayObtainStyledAttributes.getColor(5, 0));
            } else {
                i12 = 0;
            }
            this.f7206b3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, i12);
            this.f7208c3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, i12);
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, i12);
            this.f7242t3 = dimensionPixelSize3;
            if (dimensionPixelSize3 > 0) {
                PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
                paint.setXfermode(porterDuffXfermode);
                paint2.setXfermode(porterDuffXfermode);
            }
            if (typedArrayObtainStyledAttributes.hasValue(32)) {
                this.f7220j2 = typedArrayObtainStyledAttributes.getResourceId(32, resourceId2);
            }
            int i15 = this.f7220j2;
            if (i15 != -1) {
                TypedArray typedArrayObtainStyledAttributes4 = context2.obtainStyledAttributes(i15, iArr);
                try {
                    this.f7232p2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(0, (int) dimensionPixelSize2);
                    ColorStateList colorStateListM19518a = AbstractC10248r8.m19518a(context2, typedArrayObtainStyledAttributes4, 3);
                    if (colorStateListM19518a != null) {
                        this.f7222k2 = m3735r(this.f7222k2.getDefaultColor(), colorStateListM19518a.getColorForState(new int[]{R.attr.state_selected}, colorStateListM19518a.getDefaultColor()));
                    }
                    typedArrayObtainStyledAttributes4.recycle();
                } catch (Throwable th2) {
                    typedArrayObtainStyledAttributes4.recycle();
                    throw th2;
                }
            }
            if (typedArrayObtainStyledAttributes.hasValue(35)) {
                this.f7222k2 = AbstractC10248r8.m19518a(context2, typedArrayObtainStyledAttributes, 35);
            }
            if (typedArrayObtainStyledAttributes.hasValue(33)) {
                this.f7222k2 = m3735r(this.f7222k2.getDefaultColor(), typedArrayObtainStyledAttributes.getColor(33, 0));
            }
            this.f7224l2 = AbstractC10248r8.m19518a(context2, typedArrayObtainStyledAttributes, 13);
            AbstractC8939k.m18236f(typedArrayObtainStyledAttributes.getInt(14, -1), null);
            this.f7226m2 = AbstractC10248r8.m19518a(context2, typedArrayObtainStyledAttributes, 31);
            this.f7247w2 = typedArrayObtainStyledAttributes.getInt(16, 300);
            this.f7177F2 = AbstractC11902u8.m21297d(context2, com.samsung.android.app.smartcapture.R.attr.motionEasingEmphasizedInterpolator, AbstractC4220a.f21340b);
            this.f7241t2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(24, -1);
            this.f7243u2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(23, -1);
            this.f7236r2 = typedArrayObtainStyledAttributes.getResourceId(10, 0);
            typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
            this.f7251y2 = typedArrayObtainStyledAttributes.getInt(25, 1);
            int i16 = typedArrayObtainStyledAttributes.getInt(12, 0);
            this.f7245v2 = i16;
            this.f7199W2 = i16;
            this.f7200X2 = i16;
            this.f7253z2 = typedArrayObtainStyledAttributes.getBoolean(22, false);
            this.f7175D2 = typedArrayObtainStyledAttributes.getBoolean(36, false);
            typedArrayObtainStyledAttributes.recycle();
            this.f7234q2 = resources.getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_tab_text_size_2line);
            resources.getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_tab_scrollable_min_width);
            m3751m();
            if (!TextUtils.isEmpty(Settings.System.getString(context2.getContentResolver(), "current_sec_active_themepackage"))) {
                if (z9 && i14 == 2) {
                    this.f7222k2 = AbstractC11411yc.m20680a(getContext(), new C7426c(com.samsung.android.app.smartcapture.R.color.sesl_tablayout_subtab_date_picker_text_color_light_for_theme, com.samsung.android.app.smartcapture.R.color.sesl_tablayout_subtab_date_picker_text_color_dark_for_theme).mo15950a(getContext()).intValue());
                } else if (m3758u()) {
                    C7426c c7426c = new C7426c(com.samsung.android.app.smartcapture.R.color.sesl_tablayout_text_color_default_selector_for_theme, com.samsung.android.app.smartcapture.R.color.sesl_tablayout_text_color_default_selector_dark_for_theme);
                    Resources resources2 = getResources();
                    int iIntValue = c7426c.mo15950a(getContext()).intValue();
                    Resources.Theme theme = getContext().getTheme();
                    ThreadLocal threadLocal = AbstractC6559k.f28705a;
                    this.f7222k2 = ColorStateList.valueOf(resources2.getColor(iIntValue, theme));
                    this.f7222k2 = m3735r(this.f7222k2.getDefaultColor(), getResources().getColor(new C7426c(com.samsung.android.app.smartcapture.R.color.sesl_tablayout_text_color_selected_for_theme, com.samsung.android.app.smartcapture.R.color.sesl_tablayout_text_color_selected_dark_for_theme).mo15950a(getContext()).intValue(), getContext().getTheme()));
                    this.f7236r2 = new C7427d(com.samsung.android.app.smartcapture.R.drawable.sesl_tabview_maintab_ripple_background_for_theme, com.samsung.android.app.smartcapture.R.drawable.sesl_tabview_maintab_ripple_background_dark_for_theme).mo15950a(getContext()).intValue();
                }
            }
            Drawable background = getBackground();
            this.f7250x3 = context2.getContentResolver();
            if (background instanceof ColorDrawable) {
                this.f7252y3 = (ColorDrawable) background;
            }
            if (!z9 && i14 == 2) {
                this.f7222k2 = getResources().getColorStateList(AbstractC11782k8.m21089a(getContext()) ? com.samsung.android.app.smartcapture.R.color.sesl_tablayout_subtab_text_color_light : com.samsung.android.app.smartcapture.R.color.sesl_tablayout_subtab_text_color_dark);
            }
            if (z11) {
                m3750l(context2);
            }
            this.f7219i3 = true;
        } catch (Throwable th3) {
            typedArrayObtainStyledAttributes2.recycle();
            typedArrayObtainStyledAttributes3.recycle();
            throw th3;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public void setSelectedTabIndicator(int i11) {
        if (i11 != 0) {
            setSelectedTabIndicator(AbstractC11227oc.m20516a(getContext(), i11));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
