package p261kb;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.SeslRecoilDrawable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.tabs.SeslTabRoundRectIndicator;
import com.google.android.material.tabs.TabLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.WeakHashMap;
import p044c4.C1532c;
import p081d2.ViewTreeObserverOnTouchModeChangeListenerC3758j;
import p083d4.AbstractC3898n0;
import p111e4.C4176b;
import p111e4.C4178d;
import p137f3.C4542h;
import p190ha.C5366a;
import p190ha.C5367b;
import p190ha.C5368c;
import p228j.ViewOnLayoutChangeListenerC5928b;
import p301m3.AbstractC7140c;
import p420ra.AbstractC8939k;
import p491v.AbstractC10497a4;
import p522w9.AbstractC11227oc;
import p545x9.AbstractC11782k8;
import p573y3.C12263a;

/* JADX INFO: renamed from: kb.l */
/* JADX INFO: loaded from: classes.dex */
public final class C6352l extends LinearLayout {

    /* JADX INFO: renamed from: w2 */
    public static final /* synthetic */ int f27994w2 = 0;

    /* JADX INFO: renamed from: H */
    public ImageView f27995H;

    /* JADX INFO: renamed from: L */
    public Drawable f27996L;

    /* JADX INFO: renamed from: M */
    public int f27997M;

    /* JADX INFO: renamed from: Q */
    public boolean f27998Q;

    /* JADX INFO: renamed from: V1 */
    public ConstraintLayout f27999V1;

    /* JADX INFO: renamed from: a */
    public C6349i f28000a;

    /* JADX INFO: renamed from: b */
    public TextView f28001b;

    /* JADX INFO: renamed from: c */
    public ImageView f28002c;

    /* JADX INFO: renamed from: d */
    public View f28003d;

    /* JADX INFO: renamed from: e */
    public C5366a f28004e;

    /* JADX INFO: renamed from: f */
    public View f28005f;

    /* JADX INFO: renamed from: h2 */
    public SeslTabRoundRectIndicator f28006h2;

    /* JADX INFO: renamed from: i2 */
    public View f28007i2;

    /* JADX INFO: renamed from: j2 */
    public TextView f28008j2;

    /* JADX INFO: renamed from: k2 */
    public boolean f28009k2;

    /* JADX INFO: renamed from: l2 */
    public final Rect f28010l2;

    /* JADX INFO: renamed from: m2 */
    public float f28011m2;

    /* JADX INFO: renamed from: n2 */
    public boolean f28012n2;

    /* JADX INFO: renamed from: o2 */
    public Drawable f28013o2;

    /* JADX INFO: renamed from: p2 */
    public boolean f28014p2;

    /* JADX INFO: renamed from: q2 */
    public boolean f28015q2;

    /* JADX INFO: renamed from: r2 */
    public int f28016r2;

    /* JADX INFO: renamed from: s */
    public TextView f28017s;

    /* JADX INFO: renamed from: s2 */
    public final ViewTreeObserverOnTouchModeChangeListenerC3758j f28018s2;

    /* JADX INFO: renamed from: t2 */
    public int f28019t2;

    /* JADX INFO: renamed from: u2 */
    public boolean f28020u2;

    /* JADX INFO: renamed from: v2 */
    public final /* synthetic */ TabLayout f28021v2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6352l(Context context, TabLayout tabLayout) {
        super(context);
        this.f28021v2 = tabLayout;
        this.f27997M = 2;
        this.f28010l2 = new Rect(-1, -1, -1, -1);
        this.f28011m2 = -1.0f;
        this.f28018s2 = new ViewTreeObserverOnTouchModeChangeListenerC3758j(this, 1);
        ViewOnKeyListenerC6351k viewOnKeyListenerC6351k = new ViewOnKeyListenerC6351k(0);
        m14204i(context);
        setGravity(17);
        setOrientation(!tabLayout.f7253z2 ? 1 : 0);
        setClickable(true);
        setOnKeyListener(viewOnKeyListenerC6351k);
        if (tabLayout.f7194S2 == 1) {
            setPaddingRelative(0, tabLayout.f7191Q, 0, tabLayout.f7197V1);
        }
        getResources().getDimensionPixelOffset(R.dimen.sesl_tab_icon_size);
    }

    private C5366a getBadge() {
        return this.f28004e;
    }

    private C5366a getOrCreateBadge() {
        if (this.f28004e == null) {
            this.f28004e = new C5366a(getContext());
        }
        m14201f();
        C5366a c5366a = this.f28004e;
        if (c5366a != null) {
            return c5366a;
        }
        throw new IllegalStateException("Unable to create badge");
    }

    /* JADX INFO: renamed from: a */
    public final void m14196a(int i11) {
        SeslTabRoundRectIndicator seslTabRoundRectIndicator = this.f28006h2;
        if (seslTabRoundRectIndicator == null) {
            return;
        }
        this.f28019t2 = i11;
        this.f28020u2 = true;
        seslTabRoundRectIndicator.setSelectedIndicatorColor(i11);
    }

    /* JADX INFO: renamed from: b */
    public final void m14197b(boolean z9) {
        if (!z9) {
            if (this.f28009k2) {
                AbstractC10497a4.m19792a(this, null);
                this.f28009k2 = false;
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(null) && !TextUtils.isEmpty(null)) {
            AbstractC10497a4.m19792a(this, null);
            this.f28009k2 = true;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m14198c(float f11) {
        this.f27999V1.setAlpha(f11);
        if (getBackground() != null) {
            getBackground().setAlpha((int) (f11 * 255.0f));
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m14199d() {
        boolean zIsEmpty;
        boolean z9;
        int i11;
        if (this.f28021v2.f7194S2 != 2 || this.f28006h2 == null || this.f28012n2 == (z9 = !(zIsEmpty = TextUtils.isEmpty(null)))) {
            return;
        }
        this.f28012n2 = z9;
        boolean zM21089a = AbstractC11782k8.m21089a(getContext());
        if (zIsEmpty) {
            i11 = zM21089a ? R.drawable.sesl_tablayout_subtab_indicator_background_light : R.drawable.sesl_tablayout_subtab_indicator_background_dark;
        } else {
            i11 = zM21089a ? R.drawable.sesl_tablayout_subtab_subtext_indicator_background_light : R.drawable.sesl_tablayout_subtab_subtext_indicator_background_dark;
        }
        SeslTabRoundRectIndicator seslTabRoundRectIndicator = this.f28006h2;
        Drawable drawable = getContext().getDrawable(i11);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        seslTabRoundRectIndicator.setBackground(drawable);
        if (this.f28020u2) {
            this.f28006h2.setSelectedIndicatorColor(this.f28019t2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
    }

    /* JADX INFO: renamed from: e */
    public final void m14200e() {
        if (this.f28004e != null) {
            setClipChildren(true);
            setClipToPadding(true);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(true);
                viewGroup.setClipToPadding(true);
            }
            View view = this.f28003d;
            if (view != null) {
                C5366a c5366a = this.f28004e;
                if (c5366a != null) {
                    if (c5366a.m12861c() != null) {
                        c5366a.m12861c().setForeground(null);
                    } else {
                        view.getOverlay().remove(c5366a);
                    }
                }
                this.f28003d = null;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m14201f() {
        C6349i c6349i;
        if (this.f28004e != null) {
            if (this.f28005f != null) {
                m14200e();
                return;
            }
            TextView textView = this.f28001b;
            if (textView == null || (c6349i = this.f28000a) == null || c6349i.f27986c != 1) {
                m14200e();
                return;
            }
            if (this.f28003d == textView) {
                m14202g(textView);
                return;
            }
            m14200e();
            TextView textView2 = this.f28001b;
            if (this.f28004e == null || textView2 == null) {
                return;
            }
            setClipChildren(false);
            setClipToPadding(false);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
            }
            C5366a c5366a = this.f28004e;
            Rect rect = new Rect();
            textView2.getDrawingRect(rect);
            c5366a.setBounds(rect);
            c5366a.m12866h(textView2, null);
            if (c5366a.m12861c() != null) {
                c5366a.m12861c().setForeground(c5366a);
            } else {
                textView2.getOverlay().add(c5366a);
            }
            this.f28003d = textView2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m14202g(View view) {
        C5366a c5366a = this.f28004e;
        if (c5366a == null || view != this.f28003d) {
            return;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        c5366a.setBounds(rect);
        c5366a.m12866h(view, null);
    }

    public int getContentHeight() {
        View[] viewArr = {this.f28001b, this.f28002c, this.f28005f};
        int iMax = 0;
        int iMin = 0;
        boolean z9 = false;
        for (int i11 = 0; i11 < 3; i11++) {
            View view = viewArr[i11];
            if (view != null && view.getVisibility() == 0) {
                iMin = z9 ? Math.min(iMin, view.getTop()) : view.getTop();
                iMax = z9 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                z9 = true;
            }
        }
        return iMax - iMin;
    }

    public int getContentWidth() {
        View[] viewArr = {this.f28001b, this.f28002c, this.f28005f};
        int iMax = 0;
        int iMin = 0;
        boolean z9 = false;
        for (int i11 = 0; i11 < 3; i11++) {
            View view = viewArr[i11];
            if (view != null && view.getVisibility() == 0) {
                iMin = z9 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                iMax = z9 ? Math.max(iMax, view.getRight()) : view.getRight();
                z9 = true;
            }
        }
        return iMax - iMin;
    }

    public C6349i getTab() {
        return this.f28000a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    /* JADX INFO: renamed from: h */
    public final void m14203h() {
        boolean z9;
        m14206k();
        C6349i c6349i = this.f28000a;
        if (c6349i == null) {
            z9 = false;
        } else {
            TabLayout tabLayout = c6349i.f27988e;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            int selectedTabPosition = tabLayout.getSelectedTabPosition();
            if (selectedTabPosition == -1 || selectedTabPosition != c6349i.f27984a) {
                z9 = false;
            } else {
                z9 = true;
            }
        }
        setSelected(z9);
    }

    /* JADX INFO: renamed from: i */
    public final void m14204i(Context context) {
        TabLayout tabLayout = this.f28021v2;
        int i11 = tabLayout.f7236r2;
        if (i11 == 0 || tabLayout.f7194S2 == 2) {
            this.f27996L = null;
            m14205j();
            return;
        }
        Drawable drawableM20516a = AbstractC11227oc.m20516a(context, i11);
        this.f27996L = drawableM20516a;
        if (drawableM20516a != null && drawableM20516a.isStateful()) {
            this.f27996L.setState(getDrawableState());
        }
        Drawable drawable = this.f27996L;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        setBackground(drawable);
        m14205j();
    }

    /* JADX INFO: renamed from: j */
    public final void m14205j() {
        C12263a.m21801g(this);
        Rect rect = this.f28010l2;
        rect.set(-1, -1, -1, -1);
        this.f28011m2 = -1.0f;
        TabLayout tabLayout = this.f28021v2;
        if (tabLayout.f7194S2 != 2) {
            if (this.f27996L instanceof SeslRecoilDrawable) {
                int i11 = -((tabLayout.f7231o3 && tabLayout.m3758u()) ? 0 : tabLayout.f7208c3);
                C12263a.m21797c(this, getResources().getDimension(R.dimen.sesl_tablayout_item_radius), i11, 0, i11, 0);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout = this.f27999V1;
        if (constraintLayout == null || constraintLayout.getParent() != this || this.f28005f != null || getWidth() <= 0 || this.f27999V1.getWidth() <= 0) {
            return;
        }
        int left = this.f27999V1.getLeft();
        int top = this.f27999V1.getTop();
        int width = getWidth() - this.f27999V1.getRight();
        int height = getHeight() - this.f27999V1.getBottom();
        float dimension = getResources().getDimension(TextUtils.isEmpty(null) ? R.dimen.sesl_tablayout_subtab_indicator_radius : R.dimen.sesl_tablayout_subtab_subtext_indicator_radius);
        if (C12263a.m21797c(this, dimension, left, top, width, height)) {
            rect.set(left, top, width, height);
            this.f28011m2 = dimension;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m14206k() {
        ConstraintLayout constraintLayout;
        int i11;
        ViewParent parent;
        TabLayout tabLayout = this.f28021v2;
        int i12 = tabLayout.f7194S2;
        C6349i c6349i = this.f28000a;
        View view = c6349i != null ? c6349i.f27985b : null;
        if (view != null) {
            ViewParent parent2 = view.getParent();
            if (parent2 != this) {
                if (parent2 != null) {
                    ((ViewGroup) parent2).removeView(view);
                }
                View view2 = this.f28005f;
                if (view2 != null && (parent = view2.getParent()) != null) {
                    ((ViewGroup) parent).removeView(this.f28005f);
                }
                addView(view);
            }
            this.f28005f = view;
            TextView textView = this.f28001b;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.f28002c;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.f28002c.setImageDrawable(null);
            }
            TextView textView2 = this.f28008j2;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = (TextView) view.findViewById(android.R.id.text1);
            this.f28017s = textView3;
            if (textView3 != null) {
                this.f27997M = textView3.getMaxLines();
            }
            this.f27995H = (ImageView) view.findViewById(android.R.id.icon);
        } else {
            View view3 = this.f28005f;
            if (view3 != null) {
                removeView(view3);
                this.f28005f = null;
            }
            this.f28017s = null;
            this.f27995H = null;
        }
        boolean z9 = false;
        if (this.f28005f != null || this.f28000a == null) {
            TextView textView4 = this.f28017s;
            if (textView4 != null || this.f27995H != null) {
                m14207l(textView4, this.f27995H, false);
            }
        } else {
            if (this.f27999V1 == null) {
                if (i12 == 2) {
                    this.f27999V1 = (ConstraintLayout) LayoutInflater.from(getContext()).inflate(R.layout.sesl_tabs_sub_tab_layout, (ViewGroup) this, false);
                } else {
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) LayoutInflater.from(getContext()).inflate(R.layout.sesl_tabs_main_tab_layout, (ViewGroup) this, false);
                    this.f27999V1 = constraintLayout2;
                    View viewFindViewById = constraintLayout2.findViewById(R.id.main_tab_touch_background);
                    this.f28007i2 = viewFindViewById;
                    if (viewFindViewById != null) {
                        this.f28000a.getClass();
                        Drawable drawable = getContext().getDrawable(AbstractC11782k8.m21089a(getContext()) ? R.drawable.sesl_tablayout_maintab_touch_background_light : R.drawable.sesl_tablayout_maintab_touch_background_dark);
                        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                        viewFindViewById.setBackground(drawable);
                        this.f28007i2.setAlpha(0.0f);
                    }
                }
            }
            if (this.f28006h2 == null) {
                this.f28006h2 = (SeslTabRoundRectIndicator) this.f27999V1.findViewById(R.id.indicator);
            }
            SeslTabRoundRectIndicator seslTabRoundRectIndicator = this.f28006h2;
            int i13 = -1;
            if (seslTabRoundRectIndicator != null) {
                if (i12 != 2) {
                    m14196a(tabLayout.f7214f3);
                } else {
                    int i14 = tabLayout.f7215g3;
                    if (i14 != -1) {
                        m14196a(i14);
                    } else if (tabLayout.f7217h3) {
                        m14196a(tabLayout.f7214f3);
                    } else if (this.f28020u2) {
                        Drawable background = seslTabRoundRectIndicator.getBackground();
                        if (background != null) {
                            background.setTintList(null);
                        }
                        this.f28020u2 = false;
                    }
                }
            }
            m14199d();
            if (this.f28001b == null) {
                this.f28001b = (TextView) this.f27999V1.findViewById(R.id.title);
            }
            this.f27997M = this.f28001b.getMaxLines();
            this.f28001b.setTextAppearance(tabLayout.f7216h2);
            if (!isSelected() || (i11 = tabLayout.f7220j2) == -1) {
                this.f28001b.setTextAppearance(tabLayout.f7218i2);
            } else {
                this.f28001b.setTextAppearance(i11);
            }
            if (isSelected()) {
                this.f28001b.setTypeface(tabLayout.f7195T2);
            } else {
                this.f28001b.setTypeface(tabLayout.f7196U2);
            }
            TabLayout.m3732a(tabLayout, this.f28001b, (int) tabLayout.f7230o2);
            this.f28001b.setTextColor(tabLayout.f7222k2);
            if (i12 == 2) {
                if (this.f28008j2 == null) {
                    this.f28008j2 = (TextView) this.f27999V1.findViewById(R.id.sub_title);
                }
                TextView textView5 = this.f28008j2;
                if (textView5 != null) {
                    textView5.setTextAppearance(tabLayout.f7225l3);
                    this.f28008j2.setTextColor(tabLayout.f7227m3);
                }
                TextView textView6 = this.f28008j2;
                if (textView6 != null) {
                    TabLayout.m3732a(tabLayout, textView6, tabLayout.f7229n3);
                }
            }
            if (this.f28002c == null && (constraintLayout = this.f27999V1) != null) {
                this.f28002c = (ImageView) constraintLayout.findViewById(R.id.icon);
            }
            TextView textView7 = this.f28001b;
            TextView textView8 = this.f28008j2;
            int i15 = 1;
            m14207l(textView7, this.f28002c, true);
            if (textView8 != null) {
                C4542h c4542h = (C4542h) textView7.getLayoutParams();
                C4542h c4542h2 = (C4542h) textView8.getLayoutParams();
                if (TextUtils.isEmpty(null)) {
                    c4542h.f22263i = 0;
                    c4542h.f22269l = 0;
                    c4542h.f22267k = -1;
                    c4542h.f22231K = 0;
                    c4542h2.f22263i = -1;
                    c4542h2.f22265j = R.id.center_anchor;
                    c4542h2.f22269l = -1;
                    textView8.setText((CharSequence) null);
                    textView8.setVisibility(8);
                } else {
                    c4542h.f22263i = 0;
                    c4542h.f22269l = -1;
                    c4542h.f22267k = R.id.sub_title;
                    c4542h.f22231K = 2;
                    c4542h2.f22263i = -1;
                    c4542h2.f22265j = R.id.title;
                    c4542h2.f22269l = 0;
                    textView8.setText((CharSequence) null);
                    if (this.f28000a.f27986c == 1) {
                        textView8.setVisibility(0);
                    } else {
                        textView8.setVisibility(8);
                    }
                    setVisibility(0);
                }
                textView7.setLayoutParams(c4542h);
                textView8.setLayoutParams(c4542h2);
            }
            int i16 = -2;
            if (i12 == 2) {
                i13 = tabLayout.f7251y2 == 0 ? -2 : -1;
                int i17 = !TextUtils.isEmpty(null) ? tabLayout.f7223k3 : tabLayout.f7221j3;
                ConstraintLayout constraintLayout3 = this.f27999V1;
                if (constraintLayout3 != null && constraintLayout3.getHeight() != i17) {
                    z9 = true;
                }
                i16 = i13;
                i13 = i17;
            }
            ConstraintLayout constraintLayout4 = this.f27999V1;
            if (constraintLayout4 != null && constraintLayout4.getParent() == null) {
                addView(this.f27999V1, i16, i13);
            } else if (z9) {
                removeView(this.f27999V1);
                addView(this.f27999V1, i16, i13);
            }
            m14201f();
            ImageView imageView2 = this.f28002c;
            if (imageView2 != null) {
                imageView2.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC5928b(this, imageView2, i15));
            }
            TextView textView9 = this.f28001b;
            if (textView9 != null) {
                textView9.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC5928b(this, textView9, i15));
            }
        }
        if (c6349i == null || TextUtils.isEmpty(null)) {
            return;
        }
        setContentDescription(null);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX INFO: renamed from: l */
    public final void m14207l(TextView textView, ImageView imageView, boolean z9) {
        boolean z11;
        if (imageView != null) {
            imageView.setVisibility(8);
            imageView.setImageDrawable(null);
        }
        boolean zIsEmpty = TextUtils.isEmpty(null);
        boolean z12 = false;
        if (textView != null) {
            if (!zIsEmpty) {
                z11 = this.f28000a.f27986c == 1;
            }
            textView.setText((CharSequence) null);
            textView.setVisibility(z11 ? 0 : 8);
            if (!zIsEmpty) {
                setVisibility(0);
            }
            z12 = z11;
        }
        if (z9 && imageView != null) {
            if (z12 && imageView.getVisibility() == 0 && this.f28021v2.f7201Y2 == -1) {
                AbstractC8939k.m18234d(getContext(), 8);
            }
        }
        if (this.f28009k2 && TextUtils.isEmpty(null)) {
            return;
        }
        AbstractC10497a4.m19792a(this, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnTouchModeChangeListener(this.f28018s2);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getResources().getDimensionPixelOffset(R.dimen.sesl_tab_icon_size);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f28018s2);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f27996L != null) {
            TabLayout tabLayout = this.f28021v2;
            if (tabLayout.f7231o3 && tabLayout.m3758u()) {
                this.f27996L.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                this.f27996L.setBounds(-tabLayout.f7208c3, 0, getMeasuredWidth() + tabLayout.f7208c3, getMeasuredHeight());
            }
        }
    }

    @Override // android.view.View
    public final void onDrawForeground(Canvas canvas) {
        ConstraintLayout constraintLayout;
        int i11;
        if (this.f28021v2.f7194S2 == 2 && isFocused() && !isInTouchMode() && (constraintLayout = this.f27999V1) != null && constraintLayout.getParent() == this && this.f28005f == null && this.f27999V1.getWidth() > 0 && this.f27999V1.getHeight() > 0 && !C12263a.m21800f(this)) {
            boolean z9 = (this.f28000a == null || TextUtils.isEmpty(null)) ? false : true;
            boolean zM21089a = AbstractC11782k8.m21089a(getContext());
            int i12 = getResources().getConfiguration().densityDpi;
            if (this.f28013o2 != null && this.f28014p2 == z9 && this.f28015q2 == zM21089a && this.f28016r2 == i12) {
                this.f28013o2.setBounds(this.f27999V1.getLeft(), this.f27999V1.getTop(), this.f27999V1.getRight(), this.f27999V1.getBottom());
                this.f28013o2.draw(canvas);
            } else {
                if (z9) {
                    i11 = zM21089a ? R.drawable.sesl_tablayout_subtab_subtext_indicator_background_light : R.drawable.sesl_tablayout_subtab_subtext_indicator_background_dark;
                } else {
                    i11 = zM21089a ? R.drawable.sesl_tablayout_subtab_indicator_background_light : R.drawable.sesl_tablayout_subtab_indicator_background_dark;
                }
                Drawable drawable = getContext().getDrawable(i11);
                if (drawable != null) {
                    int color = getContext().getColor(zM21089a ? R.color.sesl_ripple_color_light : R.color.sesl_ripple_color_dark);
                    float fAlpha = (Color.alpha(color) / 255.0f) * 0.8f;
                    Drawable drawableMutate = drawable.mutate();
                    this.f28013o2 = drawableMutate;
                    drawableMutate.setTint(AbstractC7140c.m15475i(color, (int) (fAlpha * 255.0f)));
                    this.f28014p2 = z9;
                    this.f28015q2 = zM21089a;
                    this.f28016r2 = i12;
                    this.f28013o2.setBounds(this.f27999V1.getLeft(), this.f27999V1.getTop(), this.f27999V1.getRight(), this.f27999V1.getBottom());
                    this.f28013o2.draw(canvas);
                }
            }
        }
        super.onDrawForeground(canvas);
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z9, int i11, Rect rect) {
        super.onFocusChanged(z9, i11, rect);
        if (this.f28021v2.f7194S2 == 2) {
            invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        Context context;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C5366a c5366a = this.f28004e;
        if (c5366a != null && c5366a.isVisible()) {
            C5366a c5366a2 = this.f28004e;
            C5368c c5368c = c5366a2.f24851e;
            CharSequence quantityString = null;
            if (c5366a2.isVisible()) {
                C5367b c5367b = c5368c.f24886b;
                if (c5367b.f24856M != null) {
                    quantityString = c5367b.f24858V1;
                    if (quantityString == null) {
                        quantityString = c5366a2.f24851e.f24886b.f24856M;
                    }
                } else if (!c5366a2.m12864f()) {
                    quantityString = c5367b.f24868h2;
                } else if (c5367b.f24869i2 != 0 && (context = (Context) c5366a2.f24847a.get()) != null) {
                    if (c5366a2.f24841H != -2) {
                        int iM12862d = c5366a2.m12862d();
                        int i11 = c5366a2.f24841H;
                        if (iM12862d <= i11) {
                            quantityString = context.getResources().getQuantityString(c5367b.f24869i2, c5366a2.m12862d(), Integer.valueOf(c5366a2.m12862d()));
                        } else {
                            quantityString = context.getString(c5367b.f24870j2, Integer.valueOf(i11));
                        }
                    } else {
                        quantityString = context.getResources().getQuantityString(c5367b.f24869i2, c5366a2.m12862d(), Integer.valueOf(c5366a2.m12862d()));
                    }
                }
            }
            accessibilityNodeInfo.setContentDescription(quantityString);
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) C4178d.m11576b(0, 1, this.f28000a.f27984a, 1, isSelected()).f21293b);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) C4176b.f21274e.f21288a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(R.string.item_view_role_description));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        super.onLayout(z9, i11, i12, i13, i14);
        if (this.f28021v2.f7194S2 == 2) {
            ConstraintLayout constraintLayout = this.f27999V1;
            Rect rect = this.f28010l2;
            if (constraintLayout != null && constraintLayout.getParent() == this && this.f28005f == null) {
                if (rect.left == this.f27999V1.getLeft() && rect.top == this.f27999V1.getTop() && rect.right == getWidth() - this.f27999V1.getRight() && rect.bottom == getHeight() - this.f27999V1.getBottom()) {
                    if (this.f28011m2 != getResources().getDimension(TextUtils.isEmpty(null) ? R.dimen.sesl_tablayout_subtab_indicator_radius : R.dimen.sesl_tablayout_subtab_subtext_indicator_radius)) {
                        m14205j();
                    }
                } else {
                    m14205j();
                }
            } else if (rect.left != -1) {
                m14205j();
            }
        }
        View view = this.f28007i2;
        if (view != null && view.getAnimation() != null && this.f28007i2.getAnimation().hasEnded()) {
            this.f28007i2.setAlpha(0.0f);
        }
        if (this.f28002c != null) {
            this.f28000a.getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        int size = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        TabLayout tabLayout = this.f28021v2;
        int tabMaxWidth = tabLayout.getTabMaxWidth();
        int i13 = tabLayout.f7251y2;
        if (i13 != 11 && i13 != 12) {
            int i14 = tabLayout.f7202Z2;
            if (i14 != -1) {
                i11 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
            } else if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i11 = View.MeasureSpec.makeMeasureSpec(tabLayout.f7239s2, Integer.MIN_VALUE);
            }
        } else if (mode == 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(tabLayout.f7239s2, 0);
        } else if (mode == 1073741824) {
            i11 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        }
        super.onMeasure(i11, i12);
        if (this.f28001b != null && this.f28005f == null) {
            float f11 = tabLayout.f7230o2;
            if (isSelected() && tabLayout.f7220j2 != -1) {
                f11 = tabLayout.f7232p2;
            }
            TabLayout.m3732a(tabLayout, this.f28001b, (int) f11);
            if (tabLayout.f7194S2 == 2 && (textView3 = this.f28008j2) != null) {
                TabLayout.m3732a(tabLayout, textView3, tabLayout.f7229n3);
            }
            int i15 = this.f27997M;
            ImageView imageView = this.f28002c;
            if (imageView == null || imageView.getVisibility() != 0) {
                TextView textView4 = this.f28001b;
                if (textView4 != null && textView4.getLineCount() > 1) {
                    f11 = tabLayout.f7234q2;
                }
            } else {
                f11 = tabLayout.f7229n3;
                i15 = 1;
            }
            float textSize = this.f28001b.getTextSize();
            int lineCount = this.f28001b.getLineCount();
            int maxLines = this.f28001b.getMaxLines();
            if (f11 != textSize || (maxLines >= 0 && i15 != maxLines)) {
                if (tabLayout.f7251y2 == 1 && f11 > textSize && lineCount == 1) {
                    Layout layout = this.f28001b.getLayout();
                    if (layout != null) {
                        if ((f11 / layout.getPaint().getTextSize()) * layout.getLineWidth(0) <= (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                            this.f28001b.setTextSize(0, f11);
                            TabLayout.m3732a(tabLayout, this.f28001b, (int) f11);
                            if (tabLayout.f7194S2 == 2) {
                                TabLayout.m3732a(tabLayout, textView2, tabLayout.f7229n3);
                            }
                            this.f28001b.setMaxLines(i15);
                            super.onMeasure(i11, i12);
                        }
                    }
                } else {
                    this.f28001b.setTextSize(0, f11);
                    TabLayout.m3732a(tabLayout, this.f28001b, (int) f11);
                    if (tabLayout.f7194S2 == 2 && (textView2 = this.f28008j2) != null) {
                        TabLayout.m3732a(tabLayout, textView2, tabLayout.f7229n3);
                    }
                    this.f28001b.setMaxLines(i15);
                    super.onMeasure(i11, i12);
                }
            }
        }
        if (this.f28017s != null || this.f27999V1 == null || (textView = this.f28001b) == null || this.f28000a == null || tabLayout.f7251y2 != 0 || tabLayout.f7194S2 != 2) {
            return;
        }
        if (tabMaxWidth > 0) {
            textView.measure(tabMaxWidth, 0);
        } else {
            textView.measure(0, 0);
        }
        int measuredWidth = this.f28001b.getMeasuredWidth();
        ViewGroup.LayoutParams layoutParams = this.f27999V1.getLayoutParams();
        layoutParams.width = (getContext().getResources().getDimensionPixelSize(R.dimen.sesl_tablayout_subtab_side_space) * 2) + measuredWidth;
        this.f27999V1.setLayoutParams(layoutParams);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, Integer.MIN_VALUE), i12);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        SeslTabRoundRectIndicator seslTabRoundRectIndicator;
        if (isEnabled()) {
            C1532c c1532c = TabLayout.f7171z3;
            TabLayout tabLayout = this.f28021v2;
            if (!tabLayout.m3759v()) {
                View view = this.f28000a.f27985b;
                if (view != null) {
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent == null || view != null) {
                    return false;
                }
                int action = motionEvent.getAction() & ScoverState.TYPE_NFC_SMART_COVER;
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                if (action == 0) {
                    this.f27998Q = false;
                    if (this.f28000a.f27984a != tabLayout.getSelectedTabPosition()) {
                        setSelected(true);
                        SeslTabRoundRectIndicator seslTabRoundRectIndicator2 = this.f28006h2;
                        if (seslTabRoundRectIndicator2 != null) {
                            seslTabRoundRectIndicator2.m3729b();
                        }
                        C6349i c6349iM3757t = tabLayout.m3757t(tabLayout.getSelectedTabPosition());
                        if (c6349iM3757t != null) {
                            c6349iM3757t.f27989f.setSelected(false);
                            SeslTabRoundRectIndicator seslTabRoundRectIndicator3 = c6349iM3757t.f27989f.f28006h2;
                            if (seslTabRoundRectIndicator3 != null) {
                                seslTabRoundRectIndicator3.m3728a();
                            }
                        }
                    } else if (this.f28000a.f27984a == tabLayout.getSelectedTabPosition() && (seslTabRoundRectIndicator = this.f28006h2) != null) {
                        seslTabRoundRectIndicator.m3729b();
                    }
                } else if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            TabLayout.m3734h(tabLayout, this);
                        }
                    } else if (TabLayout.m3733b(tabLayout, this, (int) rawX, (int) rawY)) {
                        TabLayout.m3734h(tabLayout, this);
                    }
                } else if (!TabLayout.m3733b(tabLayout, this, (int) rawX, (int) rawY)) {
                    SeslTabRoundRectIndicator seslTabRoundRectIndicator4 = this.f28006h2;
                    if (seslTabRoundRectIndicator4 != null) {
                        seslTabRoundRectIndicator4.m3730c();
                        this.f28006h2.onTouchEvent(motionEvent);
                    }
                    performClick();
                    this.f27998Q = true;
                }
                return super.onTouchEvent(motionEvent);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.f27998Q) {
            this.f27998Q = false;
            return true;
        }
        boolean zPerformClick = super.performClick();
        if (this.f28000a == null) {
            return zPerformClick;
        }
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        C6349i c6349i = this.f28000a;
        TabLayout tabLayout = c6349i.f27988e;
        if (tabLayout == null) {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
        tabLayout.m3736A(c6349i, true);
        return true;
    }

    @Override // android.view.View
    public void setEnabled(boolean z9) {
        super.setEnabled(z9);
        TextView textView = this.f28001b;
        if (textView != null) {
            textView.setEnabled(z9);
        }
        TextView textView2 = this.f28008j2;
        if (textView2 != null) {
            textView2.setEnabled(z9);
        }
        ImageView imageView = this.f28002c;
        if (imageView != null) {
            imageView.setEnabled(z9);
        }
        View view = this.f28007i2;
        if (view != null) {
            view.setVisibility(z9 ? 0 : 8);
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z9) {
        if (isEnabled()) {
            isSelected();
            super.setSelected(z9);
            TextView textView = this.f28001b;
            if (textView != null) {
                textView.setSelected(z9);
                TextView textView2 = this.f28001b;
                boolean zIsSelected = isSelected();
                TabLayout tabLayout = this.f28021v2;
                textView2.setTypeface(zIsSelected ? tabLayout.f7195T2 : tabLayout.f7196U2);
            }
            ImageView imageView = this.f28002c;
            if (imageView != null) {
                imageView.setSelected(z9);
            }
            View view = this.f28005f;
            if (view != null) {
                view.setSelected(z9);
            }
            SeslTabRoundRectIndicator seslTabRoundRectIndicator = this.f28006h2;
            if (seslTabRoundRectIndicator != null) {
                seslTabRoundRectIndicator.setSelected(z9);
                m14199d();
            }
            TextView textView3 = this.f28008j2;
            if (textView3 != null) {
                textView3.setSelected(z9);
            }
        }
    }

    public void setTab(C6349i c6349i) {
        if (c6349i != this.f28000a) {
            this.f28000a = c6349i;
            m14203h();
        }
    }
}
