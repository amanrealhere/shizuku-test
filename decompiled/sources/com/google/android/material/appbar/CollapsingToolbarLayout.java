package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import com.samsung.android.app.smartcapture.R;
import ga.AbstractC5124a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p083d4.C3896m1;
import p089da.AbstractC3985a;
import p117ea.AbstractC4220a;
import p143f9.C4679l;
import p144fa.AbstractC4719z;
import p144fa.C4708o;
import p144fa.C4709p;
import p144fa.C4710q;
import p144fa.C4714u;
import p144fa.C4718y;
import p144fa.InterfaceC4711r;
import p179h.AbstractC5200a;
import p320nb.AbstractC7520a;
import p403qr.C8642l;
import p420ra.AbstractC8931c;
import p420ra.AbstractC8939k;
import p420ra.C8930b;
import p474u9.AbstractC10248r8;
import p545x9.AbstractC11770j8;
import p545x9.AbstractC11845q;
import p545x9.AbstractC11902u8;
import p578y9.AbstractC12673v0;
import p578y9.AbstractC12758ze;
import qa.C8558a;

/* JADX INFO: loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* JADX INFO: renamed from: U2 */
    public static final /* synthetic */ int f6922U2 = 0;

    /* JADX INFO: renamed from: A2 */
    public int f6923A2;

    /* JADX INFO: renamed from: B2 */
    public boolean f6924B2;

    /* JADX INFO: renamed from: C2 */
    public int f6925C2;

    /* JADX INFO: renamed from: D2 */
    public int f6926D2;

    /* JADX INFO: renamed from: E2 */
    public boolean f6927E2;

    /* JADX INFO: renamed from: F2 */
    public int f6928F2;

    /* JADX INFO: renamed from: G2 */
    public final C4679l f6929G2;

    /* JADX INFO: renamed from: H */
    public int f6930H;

    /* JADX INFO: renamed from: H2 */
    public int f6931H2;

    /* JADX INFO: renamed from: I2 */
    public final HashMap f6932I2;

    /* JADX INFO: renamed from: J2 */
    public final LinearLayout f6933J2;

    /* JADX INFO: renamed from: K2 */
    public final LinearLayout f6934K2;

    /* JADX INFO: renamed from: L */
    public int f6935L;

    /* JADX INFO: renamed from: L2 */
    public final ViewStubCompat f6936L2;

    /* JADX INFO: renamed from: M */
    public int f6937M;

    /* JADX INFO: renamed from: M2 */
    public final TextView f6938M2;

    /* JADX INFO: renamed from: N2 */
    public final TextView f6939N2;

    /* JADX INFO: renamed from: O2 */
    public boolean f6940O2;

    /* JADX INFO: renamed from: P2 */
    public final boolean f6941P2;

    /* JADX INFO: renamed from: Q */
    public final Rect f6942Q;

    /* JADX INFO: renamed from: Q2 */
    public final int f6943Q2;

    /* JADX INFO: renamed from: R2 */
    public float f6944R2;

    /* JADX INFO: renamed from: S2 */
    public float f6945S2;

    /* JADX INFO: renamed from: T2 */
    public final boolean f6946T2;

    /* JADX INFO: renamed from: V1 */
    public final C8930b f6947V1;

    /* JADX INFO: renamed from: a */
    public boolean f6948a;

    /* JADX INFO: renamed from: b */
    public final int f6949b;

    /* JADX INFO: renamed from: c */
    public ViewGroup f6950c;

    /* JADX INFO: renamed from: d */
    public View f6951d;

    /* JADX INFO: renamed from: e */
    public View f6952e;

    /* JADX INFO: renamed from: f */
    public int f6953f;

    /* JADX INFO: renamed from: h2 */
    public final C8930b f6954h2;

    /* JADX INFO: renamed from: i2 */
    public final C8558a f6955i2;

    /* JADX INFO: renamed from: j2 */
    public boolean f6956j2;

    /* JADX INFO: renamed from: k2 */
    public boolean f6957k2;

    /* JADX INFO: renamed from: l2 */
    public final int f6958l2;

    /* JADX INFO: renamed from: m2 */
    public Drawable f6959m2;

    /* JADX INFO: renamed from: n2 */
    public Drawable f6960n2;

    /* JADX INFO: renamed from: o2 */
    public int f6961o2;

    /* JADX INFO: renamed from: p2 */
    public boolean f6962p2;

    /* JADX INFO: renamed from: q2 */
    public ValueAnimator f6963q2;

    /* JADX INFO: renamed from: r2 */
    public long f6964r2;

    /* JADX INFO: renamed from: s */
    public int f6965s;

    /* JADX INFO: renamed from: s2 */
    public final TimeInterpolator f6966s2;

    /* JADX INFO: renamed from: t2 */
    public final TimeInterpolator f6967t2;

    /* JADX INFO: renamed from: u2 */
    public int f6968u2;

    /* JADX INFO: renamed from: v2 */
    public C4710q f6969v2;

    /* JADX INFO: renamed from: w2 */
    public int f6970w2;

    /* JADX INFO: renamed from: x2 */
    public int f6971x2;

    /* JADX INFO: renamed from: y2 */
    public int f6972y2;

    /* JADX INFO: renamed from: z2 */
    public C3896m1 f6973z2;

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: b */
    public static C4718y m3662b(View view) {
        C4718y c4718y = (C4718y) view.getTag(R.id.view_offset_helper);
        if (c4718y != null) {
            return c4718y;
        }
        C4718y c4718y2 = new C4718y(view);
        view.setTag(R.id.view_offset_helper, c4718y2);
        return c4718y2;
    }

    private int getDefaultContentScrimColorForTitleCollapseFadeMode() {
        ColorStateList colorStateListM21167b = AbstractC11845q.m21167b(getContext(), R.attr.colorSurfaceContainer);
        if (colorStateListM21167b != null) {
            return colorStateListM21167b.getDefaultColor();
        }
        float dimension = getResources().getDimension(R.dimen.design_appbar_elevation);
        C8558a c8558a = this.f6955i2;
        return c8558a.m17656a(dimension, c8558a.f36173d);
    }

    private int getStatusbarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelOffset(identifier);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m3663a() {
        if (this.f6948a) {
            ViewGroup viewGroup = null;
            this.f6950c = null;
            this.f6951d = null;
            int i11 = this.f6949b;
            if (i11 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i11);
                this.f6950c = viewGroup2;
                if (viewGroup2 != null) {
                    ViewParent parent = viewGroup2.getParent();
                    View view = viewGroup2;
                    while (parent != this && parent != null) {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                        parent = parent.getParent();
                        view = view;
                    }
                    this.f6951d = view;
                }
            }
            if (this.f6950c == null) {
                int childCount = getChildCount();
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.f6950c = viewGroup;
                ViewStubCompat viewStubCompat = this.f6936L2;
                if (viewStubCompat != null) {
                    viewStubCompat.bringToFront();
                    viewStubCompat.invalidate();
                }
            }
            m3665d();
            this.f6948a = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        C4709p c4709p;
        super.addView(view, layoutParams);
        if (this.f6940O2 && (c4709p = (C4709p) view.getLayoutParams()) != null && c4709p.f23008c) {
            TextView textView = this.f6938M2;
            if (textView != null && textView.getParent() == this.f6933J2) {
                this.f6938M2.setVisibility(8);
            }
            TextView textView2 = this.f6939N2;
            if (textView2 != null && textView2.getParent() == this.f6933J2) {
                this.f6939N2.setVisibility(8);
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f6933J2.addView(view, layoutParams);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3664c() {
        if (!(getParent() instanceof AppBarLayout)) {
            this.f6944R2 = AbstractC11770j8.m21079a(getContext());
            return;
        }
        AppBarLayout appBarLayout = (AppBarLayout) getParent();
        if (appBarLayout.f6867M2) {
            this.f6944R2 = appBarLayout.f6902z2;
        } else {
            this.f6944R2 = AbstractC11770j8.m21079a(getContext());
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4709p;
    }

    /* JADX INFO: renamed from: d */
    public final void m3665d() {
        View view;
        if (!this.f6956j2 && (view = this.f6952e) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f6952e);
            }
        }
        if (!this.f6956j2 || this.f6950c == null) {
            return;
        }
        if (this.f6952e == null) {
            this.f6952e = new View(getContext());
        }
        if (this.f6952e.getParent() == null) {
            this.f6950c.addView(this.f6952e, -1, -1);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        m3663a();
        if (this.f6950c == null && (drawable = this.f6959m2) != null && this.f6961o2 > 0) {
            drawable.mutate().setAlpha(this.f6961o2);
            this.f6959m2.draw(canvas);
        }
        if (this.f6956j2 && this.f6957k2) {
            ViewGroup viewGroup = this.f6950c;
            C8930b c8930b = this.f6954h2;
            C8930b c8930b2 = this.f6947V1;
            if (viewGroup == null || this.f6959m2 == null || this.f6961o2 <= 0 || this.f6972y2 != 1 || c8930b2.f37162b >= c8930b2.f37166d) {
                c8930b2.m18207f(canvas);
                c8930b.m18207f(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.f6959m2.getBounds(), Region.Op.DIFFERENCE);
                c8930b2.m18207f(canvas);
                c8930b.m18207f(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.f6960n2 == null || this.f6961o2 <= 0) {
            return;
        }
        C3896m1 c3896m1 = this.f6973z2;
        int iM11312d = c3896m1 != null ? c3896m1.m11312d() : 0;
        if (iM11312d > 0) {
            this.f6960n2.setBounds(0, -this.f6970w2, getWidth(), iM11312d - this.f6970w2);
            this.f6960n2.mutate().setAlpha(this.f6961o2);
            this.f6960n2.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j11) {
        boolean z9;
        View view2;
        Drawable drawable = this.f6959m2;
        if (drawable == null || this.f6961o2 <= 0 || ((view2 = this.f6951d) == null || view2 == this ? view != this.f6950c : view != view2)) {
            z9 = false;
        } else {
            int width = getWidth();
            int height = getHeight();
            if (this.f6972y2 == 1 && view != null && this.f6956j2) {
                height = view.getBottom();
            }
            drawable.setBounds(0, 0, width, height);
            this.f6959m2.mutate().setAlpha(this.f6961o2);
            this.f6959m2.draw(canvas);
            z9 = true;
        }
        return super.drawChild(canvas, view, j11) || z9;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        ColorStateList colorStateList;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f6960n2;
        boolean z9 = false;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f6959m2;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        C8930b c8930b = this.f6947V1;
        if (c8930b != null) {
            c8930b.f37150Q = drawableState;
            ColorStateList colorStateList2 = c8930b.f37186n;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = c8930b.f37184m) != null && colorStateList.isStateful())) {
                c8930b.m18212l(false);
                z9 = true;
            }
            state |= z9;
        }
        if (state) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3666e() {
        if (this.f6934K2 == null) {
            return;
        }
        ViewParent parent = getParent();
        int iMax = parent instanceof AppBarLayout ? Math.max(0, ((AppBarLayout) parent).f6862J2) : 0;
        if (iMax == this.f6931H2) {
            return;
        }
        this.f6931H2 = iMax;
        int statusbarHeight = iMax == 0 ? getStatusbarHeight() : 0;
        if (AbstractC12758ze.m22258a(getContext().getResources().getConfiguration())) {
            statusbarHeight = getStatusbarHeight() / 2;
        }
        if (statusbarHeight != this.f6934K2.getPaddingBottom()) {
            LinearLayout linearLayout = this.f6934K2;
            linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), statusbarHeight);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3667f() {
        if (this.f6959m2 == null && this.f6960n2 == null) {
            return;
        }
        setScrimsShown(getHeight() + this.f6970w2 < getScrimVisibleHeightTrigger());
    }

    /* JADX INFO: renamed from: g */
    public final void m3668g(int i11, int i12, int i13, int i14, boolean z9) {
        View view;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        if (!this.f6956j2 || (view = this.f6952e) == null) {
            return;
        }
        int titleMarginStart = 0;
        boolean z11 = view.isAttachedToWindow() && this.f6952e.getVisibility() == 0;
        this.f6957k2 = z11;
        if (z11 || z9) {
            boolean z12 = getLayoutDirection() == 1;
            View view2 = this.f6951d;
            if (view2 == null) {
                view2 = this.f6950c;
            }
            int height = ((getHeight() - m3662b(view2).f23031b) - view2.getHeight()) - ((FrameLayout.LayoutParams) ((C4709p) view2.getLayoutParams())).bottomMargin;
            View view3 = this.f6952e;
            Rect rect = this.f6942Q;
            AbstractC8931c.m18226a(this, view3, rect);
            ViewGroup viewGroup = this.f6950c;
            if (viewGroup instanceof Toolbar) {
                Toolbar toolbar = (Toolbar) viewGroup;
                titleMarginStart = toolbar.getTitleMarginStart();
                titleMarginEnd = toolbar.getTitleMarginEnd();
                titleMarginTop = toolbar.getTitleMarginTop();
                titleMarginBottom = toolbar.getTitleMarginBottom();
            } else if (viewGroup instanceof android.widget.Toolbar) {
                android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
                titleMarginStart = toolbar2.getTitleMarginStart();
                titleMarginEnd = toolbar2.getTitleMarginEnd();
                titleMarginTop = toolbar2.getTitleMarginTop();
                titleMarginBottom = toolbar2.getTitleMarginBottom();
            } else {
                titleMarginBottom = 0;
                titleMarginEnd = 0;
                titleMarginTop = 0;
            }
            int i15 = rect.left + (z12 ? titleMarginEnd : titleMarginStart);
            int i16 = rect.right - (z12 ? titleMarginStart : titleMarginEnd);
            int i17 = rect.top + height + titleMarginTop;
            int i18 = (rect.bottom + height) - titleMarginBottom;
            C8930b c8930b = this.f6954h2;
            TextPaint textPaint = c8930b.f37153T;
            textPaint.setTextSize(c8930b.f37182l);
            textPaint.setTypeface(c8930b.f37201v);
            textPaint.setLetterSpacing(c8930b.f37169e0);
            int iDescent = (int) (i18 - (textPaint.descent() + (-textPaint.ascent())));
            C8930b c8930b2 = this.f6947V1;
            TextPaint textPaint2 = c8930b2.f37153T;
            textPaint2.setTextSize(c8930b2.f37182l);
            textPaint2.setTypeface(c8930b2.f37201v);
            textPaint2.setLetterSpacing(c8930b2.f37169e0);
            int iDescent2 = (int) (textPaint2.descent() + (-textPaint2.ascent()) + i17);
            if (TextUtils.isEmpty(c8930b.f37139F)) {
                c8930b2.m18214o(i15, i17, i16, i18);
            } else {
                c8930b2.m18214o(i15, i17, i16, iDescent);
                c8930b.m18214o(i15, iDescent2, i16, i18);
            }
            if (this.f6958l2 == 0) {
                AbstractC8931c.m18226a(this, this, rect);
                int i19 = rect.left + (z12 ? titleMarginEnd : titleMarginStart);
                int i21 = rect.right;
                if (!z12) {
                    titleMarginStart = titleMarginEnd;
                }
                int i22 = i21 - titleMarginStart;
                if (TextUtils.isEmpty(c8930b.f37139F)) {
                    c8930b2.m18215p(i19, i17, i22, i18);
                } else {
                    c8930b2.m18215p(i19, i17, i22, iDescent);
                    c8930b.m18215p(i19, iDescent2, i22, i18);
                }
            }
            int i23 = z12 ? this.f6930H : this.f6953f;
            int i24 = rect.top + this.f6965s;
            int i25 = (i13 - i11) - (z12 ? this.f6953f : this.f6930H);
            int i26 = (i14 - i12) - this.f6935L;
            if (TextUtils.isEmpty(c8930b.f37139F)) {
                this.f6947V1.m18220u(i23, i24, i25, i26, true);
                c8930b2.m18212l(z9);
            } else {
                this.f6947V1.m18220u(i23, i24, i25, (int) ((i26 - (c8930b.m18210i() + this.f6926D2)) - this.f6937M), false);
                this.f6954h2.m18220u(i23, (int) (c8930b2.m18210i() + this.f6925C2 + i24 + this.f6937M), i25, i26, false);
                c8930b2.m18212l(z9);
                c8930b.m18212l(z9);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C4709p c4709p = new C4709p(-1, -1);
        c4709p.f23006a = 0;
        c4709p.f23007b = 0.5f;
        return c4709p;
    }

    public float getCollapsedSubtitleTextSize() {
        return this.f6954h2.f37182l;
    }

    public Typeface getCollapsedSubtitleTypeface() {
        Typeface typeface = this.f6954h2.f37201v;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getCollapsedTitleGravity() {
        if (this.f6956j2) {
            return this.f6947V1.f37178j;
        }
        return 0;
    }

    public float getCollapsedTitleTextSize() {
        return this.f6947V1.f37182l;
    }

    public Typeface getCollapsedTitleTypeface() {
        Typeface typeface;
        return (!this.f6956j2 || (typeface = this.f6947V1.f37201v) == null) ? Typeface.DEFAULT : typeface;
    }

    public Drawable getContentScrim() {
        return this.f6959m2;
    }

    public float getExpandedSubtitleTextSize() {
        return this.f6954h2.f37180k;
    }

    public Typeface getExpandedSubtitleTypeface() {
        Typeface typeface = this.f6954h2.f37204y;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getExpandedTitleGravity() {
        if (this.f6940O2) {
            return this.f6938M2.getGravity();
        }
        if (this.f6956j2) {
            return this.f6947V1.f37176i;
        }
        return 0;
    }

    public int getExpandedTitleMarginBottom() {
        return this.f6935L;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f6930H;
    }

    public int getExpandedTitleMarginStart() {
        return this.f6953f;
    }

    public int getExpandedTitleMarginTop() {
        return this.f6965s;
    }

    public int getExpandedTitleSpacing() {
        return this.f6937M;
    }

    public float getExpandedTitleTextSize() {
        return this.f6947V1.f37180k;
    }

    public Typeface getExpandedTitleTypeface() {
        Typeface typeface;
        if (this.f6940O2) {
            return this.f6938M2.getTypeface();
        }
        return (!this.f6956j2 || (typeface = this.f6947V1.f37204y) == null) ? Typeface.DEFAULT : typeface;
    }

    public int getHyphenationFrequency() {
        return this.f6947V1.f37193q0;
    }

    public int getLineCount() {
        StaticLayout staticLayout = this.f6947V1.f37175h0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public float getLineSpacingAdd() {
        return this.f6947V1.f37175h0.getSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.f6947V1.f37175h0.getSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.f6947V1.f37185m0;
    }

    public int getScrimAlpha() {
        return this.f6961o2;
    }

    public long getScrimAnimationDuration() {
        return this.f6964r2;
    }

    public int getScrimVisibleHeightTrigger() {
        int i11 = this.f6968u2;
        if (i11 >= 0) {
            return i11 + this.f6923A2 + this.f6925C2 + this.f6926D2 + this.f6928F2;
        }
        C3896m1 c3896m1 = this.f6973z2;
        int iM11312d = c3896m1 != null ? c3896m1.m11312d() : 0;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + iM11312d, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.f6960n2;
    }

    public CharSequence getSubTitle() {
        TextView textView;
        TextView textView2 = this.f6939N2;
        if (textView2 == null || textView2.getVisibility() != 0 || (textView = this.f6939N2) == null) {
            return null;
        }
        return textView.getText();
    }

    public CharSequence getSubtitle() {
        if (this.f6956j2) {
            return this.f6954h2.f37139F;
        }
        return null;
    }

    public CharSequence getTitle() {
        return this.f6956j2 ? this.f6947V1.f37139F : this.f6938M2.getText();
    }

    public int getTitleCollapseMode() {
        return this.f6972y2;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.f6947V1.f37154U;
    }

    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.f6947V1.f37138E;
    }

    /* JADX INFO: renamed from: h */
    public final void m3669h() {
        CharSequence title;
        ViewGroup viewGroup = this.f6950c;
        if (viewGroup == null || !this.f6956j2) {
            return;
        }
        CharSequence subtitle = null;
        if (viewGroup instanceof Toolbar) {
            title = ((Toolbar) viewGroup).getTitle();
        } else {
            title = viewGroup instanceof android.widget.Toolbar ? ((android.widget.Toolbar) viewGroup).getTitle() : null;
        }
        if (TextUtils.isEmpty(this.f6947V1.f37139F) && !TextUtils.isEmpty(title)) {
            setTitle(title);
        }
        ViewGroup viewGroup2 = this.f6950c;
        if (viewGroup2 instanceof Toolbar) {
            subtitle = ((Toolbar) viewGroup2).getSubtitle();
        } else if (viewGroup2 instanceof android.widget.Toolbar) {
            subtitle = ((android.widget.Toolbar) viewGroup2).getSubtitle();
        }
        if (!TextUtils.isEmpty(this.f6954h2.f37139F) || TextUtils.isEmpty(subtitle)) {
            return;
        }
        setSubtitle(subtitle);
    }

    /* JADX INFO: renamed from: i */
    public final void m3670i() {
        Resources resources = getResources();
        this.f6945S2 = AbstractC4719z.m12200a(getContext());
        if (this.f6940O2) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.f6943Q2, AbstractC5200a.f24252A);
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(0);
            if (typedValuePeekValue == null) {
                Log.i("Sesl_CTL", "ExtendTitleAppearance value is null");
                typedArrayObtainStyledAttributes.recycle();
                return;
            }
            float fComplexToFloat = TypedValue.complexToFloat(typedValuePeekValue.data);
            float fMin = Math.min(resources.getConfiguration().fontScale, 1.0f);
            typedArrayObtainStyledAttributes.recycle();
            StringBuilder sb2 = new StringBuilder("updateTitleLayout : context : ");
            sb2.append(getContext());
            sb2.append(", textSize : ");
            sb2.append(fComplexToFloat);
            sb2.append(", fontScale : ");
            sb2.append(fMin);
            sb2.append(", mSubTitleEnabled : ");
            boolean z9 = this.f6941P2;
            sb2.append(z9);
            Log.i("Sesl_CTL", sb2.toString());
            TextView textView = this.f6938M2;
            if (z9) {
                textView.setTextSize(0, resources.getDimensionPixelSize(R.dimen.sesl_appbar_extended_title_text_size_with_subtitle));
                TextView textView2 = this.f6939N2;
                if (textView2 != null) {
                    textView2.setTextSize(0, resources.getDimensionPixelSize(R.dimen.sesl_appbar_extended_subtitle_text_size));
                }
            } else {
                textView.setTextSize(1, fComplexToFloat * fMin);
            }
            if (Math.abs(this.f6945S2 - 0.3f) >= 1.0E-5f || !z9) {
                textView.setSingleLine(false);
                textView.setMaxLines(2);
            } else {
                textView.setSingleLine(true);
                textView.setMaxLines(1);
            }
            int maxLines = textView.getMaxLines();
            if (AbstractC12673v0.m22196a() >= 120000 && maxLines <= 1) {
                textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                textView.setAutoSizeTextTypeWithDefaults(0);
                textView.setTextSize(0, resources.getDimensionPixelSize(R.dimen.sesl_appbar_extended_title_text_size_with_subtitle));
            }
        }
        Iterator it = this.f6932I2.values().iterator();
        while (it.hasNext()) {
            ((AbstractC5124a) it.next()).updateResource(getContext());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.f6972y2 == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
            setFitsSystemWindows(appBarLayout.getFitsSystemWindows());
            if (this.f6969v2 == null) {
                this.f6969v2 = new C4710q(this);
            }
            appBarLayout.m3611a(this.f6969v2);
            requestApplyInsets();
            m3666e();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        boolean z9 = this.f6956j2;
        C8930b c8930b = this.f6947V1;
        if (z9) {
            c8930b.m18211k(configuration);
        }
        if (this.f6971x2 != configuration.orientation && this.f6927E2 && c8930b.f37162b == 1.0f) {
            ViewParent parent = getParent();
            if (parent instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) parent;
                if (appBarLayout.getPendingAction() == 0) {
                    appBarLayout.setPendingAction(2);
                }
            }
        }
        this.f6971x2 = configuration.orientation;
        this.f6945S2 = AbstractC4719z.m12200a(getContext());
        m3664c();
        m3670i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        ViewParent parent = getParent();
        C4710q c4710q = this.f6969v2;
        if (c4710q != null && (parent instanceof AppBarLayout) && (arrayList = ((AppBarLayout) parent).f6859H) != null) {
            arrayList.remove(c4710q);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        super.onLayout(z9, i11, i12, i13, i14);
        C3896m1 c3896m1 = this.f6973z2;
        if (c3896m1 != null) {
            int iM11312d = c3896m1.m11312d();
            int childCount = getChildCount();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt = getChildAt(i15);
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < iM11312d) {
                    WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                    childAt.offsetTopAndBottom(iM11312d);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i16 = 0; i16 < childCount2; i16++) {
            C4718y c4718yM3662b = m3662b(getChildAt(i16));
            View view = c4718yM3662b.f23030a;
            c4718yM3662b.f23031b = view.getTop();
            c4718yM3662b.f23032c = view.getLeft();
        }
        m3668g(i11, i12, i13, i14, false);
        m3669h();
        m3667f();
        int childCount3 = getChildCount();
        for (int i17 = 0; i17 < childCount3; i17++) {
            m3662b(getChildAt(i17)).m12198a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        CollapsingToolbarLayout collapsingToolbarLayout;
        int measuredHeight;
        int measuredHeight2;
        m3663a();
        m3666e();
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i12);
        C3896m1 c3896m1 = this.f6973z2;
        int iM11312d = c3896m1 != null ? c3896m1.m11312d() : 0;
        if ((mode == 0 || this.f6924B2) && iM11312d > 0) {
            this.f6923A2 = iM11312d;
            super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iM11312d, 1073741824));
        }
        m3669h();
        if (this.f6956j2) {
            C8930b c8930b = this.f6947V1;
            if (TextUtils.isEmpty(c8930b.f37139F)) {
                collapsingToolbarLayout = this;
            } else {
                int measuredHeight3 = getMeasuredHeight();
                collapsingToolbarLayout = this;
                collapsingToolbarLayout.m3668g(0, 0, getMeasuredWidth(), measuredHeight3, true);
                float fM18210i = c8930b.m18210i() + collapsingToolbarLayout.f6923A2 + collapsingToolbarLayout.f6965s;
                C8930b c8930b2 = collapsingToolbarLayout.f6954h2;
                int iM18210i = (int) (fM18210i + (TextUtils.isEmpty(c8930b2.f37139F) ? 0.0f : collapsingToolbarLayout.f6937M + c8930b2.m18210i()) + collapsingToolbarLayout.f6935L);
                if (iM18210i > measuredHeight3) {
                    collapsingToolbarLayout.f6928F2 = iM18210i - measuredHeight3;
                } else {
                    collapsingToolbarLayout.f6928F2 = 0;
                }
                if (collapsingToolbarLayout.f6927E2) {
                    if (c8930b.f37185m0 > 1) {
                        int i13 = c8930b.f37188o;
                        if (i13 > 1) {
                            collapsingToolbarLayout.f6925C2 = (i13 - 1) * Math.round(c8930b.m18210i());
                        } else {
                            collapsingToolbarLayout.f6925C2 = 0;
                        }
                    }
                    if (c8930b2.f37185m0 > 1) {
                        int i14 = c8930b2.f37188o;
                        if (i14 > 1) {
                            collapsingToolbarLayout.f6926D2 = (i14 - 1) * Math.round(c8930b2.m18210i());
                        } else {
                            collapsingToolbarLayout.f6926D2 = 0;
                        }
                    }
                }
                int i15 = collapsingToolbarLayout.f6928F2;
                int i16 = collapsingToolbarLayout.f6925C2;
                int i17 = collapsingToolbarLayout.f6926D2;
                if (i15 + i16 + i17 > 0) {
                    super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(measuredHeight3 + i15 + i16 + i17, 1073741824));
                }
            }
        } else {
            collapsingToolbarLayout = this;
        }
        ViewGroup viewGroup = collapsingToolbarLayout.f6950c;
        if (viewGroup != null) {
            View view = collapsingToolbarLayout.f6951d;
            if (view == null || view == collapsingToolbarLayout) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    measuredHeight = viewGroup.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                } else {
                    measuredHeight = viewGroup.getMeasuredHeight();
                }
                collapsingToolbarLayout.setMinimumHeight(measuredHeight);
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                measuredHeight2 = view.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            } else {
                measuredHeight2 = view.getMeasuredHeight();
            }
            collapsingToolbarLayout.setMinimumHeight(measuredHeight2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        Drawable drawable = this.f6959m2;
        if (drawable != null) {
            ViewGroup viewGroup = this.f6950c;
            if (this.f6972y2 == 1 && viewGroup != null && this.f6956j2) {
                i12 = viewGroup.getBottom();
            }
            drawable.setBounds(0, 0, i11, i12);
        }
    }

    public void setCollapsedSubtitleTextAppearance(int i11) {
        this.f6954h2.m18216q(i11);
    }

    public void setCollapsedSubtitleTextColor(int i11) {
        setCollapsedSubtitleTextColor(ColorStateList.valueOf(i11));
    }

    public void setCollapsedSubtitleTextSize(float f11) {
        C8930b c8930b = this.f6954h2;
        if (c8930b.f37182l != f11) {
            c8930b.f37182l = f11;
            c8930b.m18212l(false);
        }
    }

    public void setCollapsedSubtitleTypeface(Typeface typeface) {
        C8930b c8930b = this.f6954h2;
        if (c8930b.m18219t(typeface)) {
            c8930b.m18212l(false);
        }
    }

    public void setCollapsedTitleGravity(int i11) {
        if (this.f6956j2) {
            this.f6947V1.m18218s(i11);
            this.f6954h2.m18218s(i11);
        }
    }

    public void setCollapsedTitleTextAppearance(int i11) {
        if (this.f6956j2) {
            this.f6947V1.m18216q(i11);
        }
    }

    public void setCollapsedTitleTextColor(int i11) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i11));
    }

    public void setCollapsedTitleTextSize(float f11) {
        C8930b c8930b = this.f6947V1;
        if (c8930b.f37182l != f11) {
            c8930b.f37182l = f11;
            c8930b.m18212l(false);
        }
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        if (this.f6956j2) {
            C8930b c8930b = this.f6947V1;
            if (c8930b.m18219t(typeface)) {
                c8930b.m18212l(false);
            }
        }
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.f6959m2;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f6959m2 = drawableMutate;
            if (drawableMutate != null) {
                drawableMutate.setBounds(0, 0, getWidth(), getHeight());
                this.f6959m2.setCallback(this);
                this.f6959m2.setAlpha(this.f6961o2);
            }
            postInvalidateOnAnimation();
        }
    }

    public void setContentScrimColor(int i11) {
        setContentScrim(new ColorDrawable(i11));
    }

    public void setContentScrimResource(int i11) {
        setContentScrim(getContext().getDrawable(i11));
    }

    public void setExpandedSubtitleColor(int i11) {
        setExpandedSubtitleTextColor(ColorStateList.valueOf(i11));
    }

    public void setExpandedSubtitleTextAppearance(int i11) {
        this.f6954h2.m18222w(i11);
    }

    public void setExpandedSubtitleTextColor(ColorStateList colorStateList) {
        C8930b c8930b = this.f6954h2;
        if (c8930b.f37184m != colorStateList) {
            c8930b.f37184m = colorStateList;
            c8930b.m18212l(false);
        }
    }

    public void setExpandedSubtitleTextSize(float f11) {
        this.f6954h2.m18224y(f11);
    }

    public void setExpandedSubtitleTypeface(Typeface typeface) {
        C8930b c8930b = this.f6954h2;
        if (c8930b.m18225z(typeface)) {
            c8930b.m18212l(false);
        }
    }

    public void setExpandedTitleColor(int i11) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i11));
    }

    public void setExpandedTitleGravity(int i11) {
        if (this.f6940O2) {
            this.f6938M2.setGravity(i11);
        } else if (this.f6956j2) {
            this.f6947V1.m18223x(i11);
            this.f6954h2.m18223x(i11);
        }
    }

    public void setExpandedTitleMarginBottom(int i11) {
        this.f6935L = i11;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i11) {
        this.f6930H = i11;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i11) {
        this.f6953f = i11;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i11) {
        this.f6965s = i11;
        requestLayout();
    }

    public void setExpandedTitleSpacing(int i11) {
        this.f6937M = i11;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i11) {
        if (this.f6940O2) {
            this.f6938M2.setTextAppearance(getContext(), i11);
        } else if (this.f6956j2) {
            this.f6947V1.m18222w(i11);
        }
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        if (this.f6940O2) {
            this.f6938M2.setTextColor(colorStateList);
            return;
        }
        if (this.f6956j2) {
            C8930b c8930b = this.f6947V1;
            if (c8930b.f37184m != colorStateList) {
                c8930b.f37184m = colorStateList;
                c8930b.m18212l(false);
            }
        }
    }

    public void setExpandedTitleTextSize(float f11) {
        this.f6947V1.m18224y(f11);
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        if (this.f6940O2) {
            this.f6938M2.setTypeface(typeface);
        } else if (this.f6956j2) {
            C8930b c8930b = this.f6947V1;
            if (c8930b.m18225z(typeface)) {
                c8930b.m18212l(false);
            }
        }
    }

    public void setExtraMultilineHeightEnabled(boolean z9) {
        this.f6927E2 = z9;
    }

    public void setForceApplySystemWindowInsetTop(boolean z9) {
        this.f6924B2 = z9;
    }

    public void setHyphenationFrequency(int i11) {
        this.f6947V1.f37193q0 = i11;
    }

    public void setLineSpacingAdd(float f11) {
        this.f6947V1.f37189o0 = f11;
    }

    public void setLineSpacingMultiplier(float f11) {
        this.f6947V1.f37191p0 = f11;
    }

    public void setMaxLines(int i11) {
        this.f6947V1.m18221v(i11);
        this.f6954h2.m18221v(i11);
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z9) {
        this.f6947V1.f37142I = z9;
    }

    public void setScrimAlpha(int i11) {
        ViewGroup viewGroup;
        if (i11 != this.f6961o2) {
            if (this.f6959m2 != null && (viewGroup = this.f6950c) != null) {
                viewGroup.postInvalidateOnAnimation();
            }
            this.f6961o2 = i11;
            postInvalidateOnAnimation();
        }
    }

    public void setScrimAnimationDuration(long j11) {
        this.f6964r2 = j11;
    }

    public void setScrimVisibleHeightTrigger(int i11) {
        if (this.f6968u2 != i11) {
            this.f6968u2 = i11;
            m3667f();
        }
    }

    public void setScrimsShown(boolean z9) {
        boolean z11 = isLaidOut() && !isInEditMode();
        if (this.f6962p2 != z9) {
            if (z11) {
                int i11 = z9 ? 255 : 0;
                m3663a();
                if (this.f6964r2 == 0) {
                    ValueAnimator valueAnimator = this.f6963q2;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        this.f6963q2.cancel();
                    }
                    setScrimAlpha(i11);
                } else {
                    ValueAnimator valueAnimator2 = this.f6963q2;
                    if (valueAnimator2 == null) {
                        ValueAnimator valueAnimator3 = new ValueAnimator();
                        this.f6963q2 = valueAnimator3;
                        valueAnimator3.addUpdateListener(new C4708o(0, this));
                    } else if (valueAnimator2.isRunning()) {
                        this.f6963q2.cancel();
                    }
                    this.f6963q2.setInterpolator(i11 > this.f6961o2 ? this.f6966s2 : this.f6967t2);
                    this.f6963q2.setDuration(this.f6964r2);
                    this.f6963q2.setIntValues(this.f6961o2, i11);
                    this.f6963q2.start();
                }
            } else {
                setScrimAlpha(z9 ? 255 : 0);
            }
            this.f6962p2 = z9;
        }
    }

    public void setStaticLayoutBuilderConfigurer(InterfaceC4711r interfaceC4711r) {
        C8930b c8930b = this.f6947V1;
        c8930b.getClass();
        if (interfaceC4711r != null) {
            c8930b.m18212l(true);
        }
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.f6960n2;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f6960n2 = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f6960n2.setState(getDrawableState());
                }
                this.f6960n2.setLayoutDirection(getLayoutDirection());
                this.f6960n2.setVisible(getVisibility() == 0, false);
                this.f6960n2.setCallback(this);
                this.f6960n2.setAlpha(this.f6961o2);
            }
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarScrimColor(int i11) {
        setStatusBarScrim(new ColorDrawable(i11));
    }

    public void setStatusBarScrimResource(int i11) {
        setStatusBarScrim(getContext().getDrawable(i11));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f6954h2.m18201B(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        if (this.f6956j2) {
            this.f6947V1.m18201B(charSequence);
            setContentDescription(getTitle());
        } else {
            TextView textView = this.f6938M2;
            if (textView != null) {
                textView.setText(charSequence);
            }
        }
        m3670i();
    }

    public void setTitleCollapseMode(int i11) {
        this.f6972y2 = i11;
        boolean z9 = i11 == 1;
        this.f6947V1.f37164c = z9;
        this.f6954h2.f37164c = z9;
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.f6972y2 == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
        }
        if (z9 && this.f6959m2 == null) {
            setContentScrimColor(getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(TextUtils.TruncateAt truncateAt) {
        C8930b c8930b = this.f6947V1;
        c8930b.f37138E = truncateAt;
        c8930b.m18212l(false);
    }

    public void setTitleEnabled(boolean z9) {
        TextView textView;
        if (!z9) {
            this.f6940O2 = false;
            this.f6956j2 = false;
        } else if (this.f6938M2 != null) {
            this.f6940O2 = true;
        } else {
            this.f6940O2 = false;
        }
        if (!z9 && !this.f6940O2 && (textView = this.f6938M2) != null) {
            textView.setVisibility(4);
        }
        if (z9 && this.f6956j2) {
            m3665d();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        C8930b c8930b = this.f6947V1;
        c8930b.f37154U = timeInterpolator;
        c8930b.m18212l(false);
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        boolean z9 = i11 == 0;
        Drawable drawable = this.f6960n2;
        if (drawable != null && drawable.isVisible() != z9) {
            this.f6960n2.setVisible(z9, false);
        }
        Drawable drawable2 = this.f6959m2;
        if (drawable2 == null || drawable2.isVisible() == z9) {
            return;
        }
        this.f6959m2.setVisible(z9, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f6959m2 || drawable == this.f6960n2;
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.collapsingToolbarLayoutStyle);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C4709p c4709p = new C4709p(context, attributeSet);
        c4709p.f23006a = 0;
        c4709p.f23007b = 0.5f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3985a.f20722g);
        c4709p.f23006a = typedArrayObtainStyledAttributes.getInt(1, 0);
        c4709p.f23007b = typedArrayObtainStyledAttributes.getFloat(2, 0.5f);
        c4709p.f23008c = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return c4709p;
    }

    public void setCollapsedSubtitleTextColor(ColorStateList colorStateList) {
        this.f6954h2.m18217r(colorStateList);
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        if (this.f6956j2) {
            this.f6947V1.m18217r(colorStateList);
        }
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i11) {
        ColorStateList colorStateListM19518a;
        ColorStateList colorStateListM19518a2;
        TextUtils.TruncateAt truncateAt;
        super(AbstractC7520a.m16047a(context, attributeSet, i11, R.style.Widget_Design_CollapsingToolbar), attributeSet, i11);
        this.f6948a = true;
        this.f6942Q = new Rect();
        this.f6968u2 = -1;
        this.f6923A2 = 0;
        this.f6925C2 = 0;
        this.f6926D2 = 0;
        this.f6928F2 = 0;
        this.f6931H2 = Integer.MIN_VALUE;
        this.f6932I2 = new HashMap();
        this.f6946T2 = true;
        Context context2 = getContext();
        this.f6971x2 = getResources().getConfiguration().orientation;
        C8930b c8930b = new C8930b(this);
        this.f6947V1 = c8930b;
        this.f6955i2 = new C8558a(context2);
        AbstractC8939k.m18231a(context2, attributeSet, i11, R.style.Widget_Design_CollapsingToolbar);
        int[] iArr = AbstractC3985a.f20721f;
        AbstractC8939k.m18232b(context2, attributeSet, iArr, i11, R.style.Widget_Design_CollapsingToolbar, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i11, R.style.Widget_Design_CollapsingToolbar);
        this.f6956j2 = typedArrayObtainStyledAttributes.getBoolean(32, false);
        boolean z9 = typedArrayObtainStyledAttributes.getBoolean(19, true);
        this.f6940O2 = z9;
        boolean z11 = this.f6956j2;
        if (z11 == z9 && z11) {
            this.f6956j2 = false;
        }
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(29, true);
        int i12 = typedArrayObtainStyledAttributes.getInt(9, 8388691);
        int i13 = typedArrayObtainStyledAttributes.getInt(2, 8388627);
        this.f6958l2 = typedArrayObtainStyledAttributes.getInt(3, 1);
        if (this.f6956j2) {
            c8930b.f37155V = AbstractC4220a.f21343e;
            c8930b.m18212l(false);
            c8930b.f37142I = false;
            c8930b.m18223x(i12);
            c8930b.m18218s(i13);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
            this.f6935L = dimensionPixelSize;
            this.f6930H = dimensionPixelSize;
            this.f6965s = dimensionPixelSize;
            this.f6953f = dimensionPixelSize;
        }
        this.f6943Q2 = typedArrayObtainStyledAttributes.getResourceId(20, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(18, 0);
        if (typedArrayObtainStyledAttributes.hasValue(16)) {
            this.f6943Q2 = typedArrayObtainStyledAttributes.getResourceId(16, 0);
        }
        CharSequence text = typedArrayObtainStyledAttributes.getText(27);
        this.f6941P2 = this.f6940O2 && !TextUtils.isEmpty(text);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f6929G2 = new C4679l(frameLayout);
        addView(frameLayout);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context2).inflate(R.layout.sesl_app_bar, (ViewGroup) frameLayout, false);
        C4679l c4679l = this.f6929G2;
        if (viewGroup != null) {
            ((C4714u) c4679l.f22898c).push(viewGroup);
            ((FrameLayout) c4679l.f22897b).addView(viewGroup);
        } else {
            c4679l.getClass();
        }
        this.f6934K2 = (LinearLayout) viewGroup.findViewById(R.id.collapsing_appbar_title_layout_parent);
        this.f6933J2 = (LinearLayout) findViewById(R.id.collapsing_appbar_title_layout);
        if (this.f6940O2) {
            TextView textView = (TextView) findViewById(R.id.collapsing_appbar_extended_title);
            textView.setHyphenationFrequency(1);
            textView.setTextAppearance(context2, this.f6943Q2);
            textView.setVisibility(0);
            this.f6938M2 = textView;
        }
        if (this.f6941P2) {
            if (this.f6940O2 && !TextUtils.isEmpty(text)) {
                this.f6941P2 = true;
                if (this.f6939N2 == null) {
                    TextView textView2 = (TextView) findViewById(R.id.collapsing_appbar_extended_subtitle);
                    textView2.setTextAppearance(getContext(), resourceId);
                    this.f6939N2 = textView2;
                }
                this.f6939N2.setText(text);
                this.f6939N2.setVisibility(0);
                TextView textView3 = this.f6938M2;
                if (textView3 != null) {
                    textView3.setTextSize(0, getContext().getResources().getDimensionPixelSize(R.dimen.sesl_appbar_extended_title_text_size_with_subtitle));
                }
            } else {
                this.f6941P2 = false;
                TextView textView4 = this.f6939N2;
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
            }
            m3670i();
            requestLayout();
        }
        m3664c();
        m3670i();
        if (typedArrayObtainStyledAttributes.hasValue(13)) {
            this.f6953f = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, 0);
        }
        int i14 = 12;
        if (typedArrayObtainStyledAttributes.hasValue(12)) {
            this.f6930H = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(14)) {
            this.f6965s = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(11)) {
            this.f6935L = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            this.f6937M = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, 0);
        }
        setTitle(typedArrayObtainStyledAttributes.getText(30));
        if (this.f6956j2) {
            c8930b.m18222w(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
            c8930b.m18216q(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
            if (typedArrayObtainStyledAttributes.hasValue(16)) {
                c8930b.m18222w(typedArrayObtainStyledAttributes.getResourceId(16, 0));
            }
            if (typedArrayObtainStyledAttributes.hasValue(4)) {
                c8930b.m18216q(typedArrayObtainStyledAttributes.getResourceId(4, 0));
            }
            if (typedArrayObtainStyledAttributes.hasValue(35)) {
                int i15 = typedArrayObtainStyledAttributes.getInt(35, -1);
                if (i15 == 0) {
                    truncateAt = TextUtils.TruncateAt.START;
                } else if (i15 == 1) {
                    truncateAt = TextUtils.TruncateAt.MIDDLE;
                } else if (i15 != 3) {
                    truncateAt = TextUtils.TruncateAt.END;
                } else {
                    truncateAt = TextUtils.TruncateAt.MARQUEE;
                }
                setTitleEllipsize(truncateAt);
            }
            if (typedArrayObtainStyledAttributes.hasValue(17) && c8930b.f37184m != (colorStateListM19518a2 = AbstractC10248r8.m19518a(context2, typedArrayObtainStyledAttributes, 17))) {
                c8930b.f37184m = colorStateListM19518a2;
                c8930b.m18212l(false);
            }
            if (typedArrayObtainStyledAttributes.hasValue(5)) {
                c8930b.m18217r(AbstractC10248r8.m19518a(context2, typedArrayObtainStyledAttributes, 5));
            }
        }
        this.f6968u2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(25, -1);
        if (typedArrayObtainStyledAttributes.hasValue(33)) {
            c8930b.m18221v(typedArrayObtainStyledAttributes.getInt(33, 1));
        } else if (typedArrayObtainStyledAttributes.hasValue(23)) {
            c8930b.m18221v(typedArrayObtainStyledAttributes.getInt(23, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(34)) {
            c8930b.f37154U = AnimationUtils.loadInterpolator(context2, typedArrayObtainStyledAttributes.getResourceId(34, 0));
            c8930b.m18212l(false);
        }
        C8930b c8930b2 = new C8930b(this);
        this.f6954h2 = c8930b2;
        c8930b2.f37155V = AbstractC4220a.f21343e;
        c8930b2.m18212l(false);
        c8930b2.f37142I = false;
        if (typedArrayObtainStyledAttributes.hasValue(27)) {
            setSubtitle(typedArrayObtainStyledAttributes.getText(27));
        }
        c8930b2.m18223x(i12);
        c8930b2.m18218s(i13);
        c8930b2.m18222w(R.style.TextAppearance_AppCompat_Headline);
        c8930b2.m18216q(R.style.TextAppearance_AppCompat_Widget_ActionBar_Subtitle);
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            c8930b2.m18222w(typedArrayObtainStyledAttributes.getResourceId(7, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            c8930b2.m18216q(typedArrayObtainStyledAttributes.getResourceId(0, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(8) && c8930b2.f37184m != (colorStateListM19518a = AbstractC10248r8.m19518a(context2, typedArrayObtainStyledAttributes, 8))) {
            c8930b2.f37184m = colorStateListM19518a;
            c8930b2.m18212l(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            c8930b2.m18217r(AbstractC10248r8.m19518a(context2, typedArrayObtainStyledAttributes, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(28)) {
            c8930b2.m18221v(typedArrayObtainStyledAttributes.getInt(28, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(34)) {
            c8930b2.f37154U = AnimationUtils.loadInterpolator(context2, typedArrayObtainStyledAttributes.getResourceId(34, 0));
            c8930b2.m18212l(false);
        }
        this.f6964r2 = typedArrayObtainStyledAttributes.getInt(24, 0);
        this.f6966s2 = AbstractC11902u8.m21297d(context2, R.attr.motionEasingStandardInterpolator, AbstractC4220a.f21341c);
        this.f6967t2 = AbstractC11902u8.m21297d(context2, R.attr.motionEasingStandardInterpolator, AbstractC4220a.f21342d);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(6));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(26));
        this.f6949b = typedArrayObtainStyledAttributes.getResourceId(36, -1);
        this.f6924B2 = typedArrayObtainStyledAttributes.getBoolean(22, false);
        this.f6927E2 = typedArrayObtainStyledAttributes.getBoolean(21, false);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(AbstractC5200a.f24266j);
        boolean z13 = typedArrayObtainStyledAttributes2.getBoolean(154, false);
        if (z12 && !z13) {
            LayoutInflater.from(context2).inflate(R.layout.sesl_material_action_mode_view_stub, (ViewGroup) this, true);
            this.f6936L2 = (ViewStubCompat) findViewById(R.id.action_mode_bar_stub);
        }
        typedArrayObtainStyledAttributes2.recycle();
        setWillNotDraw(false);
        C8642l c8642l = new C8642l(i14, this);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3880h0.m11279i(this, c8642l);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        C4709p c4709p = new C4709p(-1, -1);
        c4709p.f23006a = 0;
        c4709p.f23007b = 0.5f;
        return c4709p;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C4709p c4709p = new C4709p(layoutParams);
        c4709p.f23006a = 0;
        c4709p.f23007b = 0.5f;
        return c4709p;
    }
}
