package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p083d4.C3909s0;
import p179h.AbstractC5200a;
import p180h0.C5201a;
import p449t.AbstractC9604b;
import p464u.AbstractC9955s;
import p464u.InterfaceC9961y;
import p464u.MenuC9947k;
import p474u9.AbstractC10177l0;
import p491v.C10526g;
import p491v.C10551l;
import p491v.ViewOnClickListenerC10498b;
import p495v3.AbstractC10659a;
import p522w9.AbstractC11227oc;
import p545x9.AbstractC11770j8;
import p546xa.C11991n0;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* JADX INFO: renamed from: H */
    public CharSequence f919H;

    /* JADX INFO: renamed from: L */
    public CharSequence f920L;

    /* JADX INFO: renamed from: M */
    public View f921M;

    /* JADX INFO: renamed from: Q */
    public View f922Q;

    /* JADX INFO: renamed from: V1 */
    public View f923V1;

    /* JADX INFO: renamed from: a */
    public final C5201a f924a;

    /* JADX INFO: renamed from: b */
    public final Context f925b;

    /* JADX INFO: renamed from: c */
    public ActionMenuView f926c;

    /* JADX INFO: renamed from: d */
    public C10551l f927d;

    /* JADX INFO: renamed from: e */
    public int f928e;

    /* JADX INFO: renamed from: f */
    public C3909s0 f929f;

    /* JADX INFO: renamed from: h2 */
    public LinearLayout f930h2;

    /* JADX INFO: renamed from: i2 */
    public TextView f931i2;

    /* JADX INFO: renamed from: j2 */
    public TextView f932j2;

    /* JADX INFO: renamed from: k2 */
    public final int f933k2;

    /* JADX INFO: renamed from: l2 */
    public final int f934l2;

    /* JADX INFO: renamed from: m2 */
    public boolean f935m2;

    /* JADX INFO: renamed from: n2 */
    public final int f936n2;

    /* JADX INFO: renamed from: o2 */
    public boolean f937o2;

    /* JADX INFO: renamed from: p2 */
    public boolean f938p2;

    /* JADX INFO: renamed from: q2 */
    public boolean f939q2;

    /* JADX INFO: renamed from: r2 */
    public C11991n0 f940r2;

    /* JADX INFO: renamed from: s */
    public boolean f941s;

    /* JADX INFO: renamed from: s2 */
    public boolean f942s2;

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i11) {
        int resourceId;
        super(context, attributeSet, i11);
        this.f924a = new C5201a(this);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f925b = context;
        } else {
            this.f925b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        this.f939q2 = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5200a.f24260d, i11, 0);
        setBackground((!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : AbstractC11227oc.m20516a(context, resourceId));
        this.f933k2 = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f934l2 = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f928e = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.f936n2 = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.sesl_action_mode_close_item);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: f */
    public static int m633f(View view, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE), i12);
        return Math.max(0, i11 - view.getMeasuredWidth());
    }

    /* JADX INFO: renamed from: h */
    public static int m634h(int i11, int i12, int i13, View view, boolean z9) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int iM19435a = AbstractC10177l0.m19435a(i13, measuredHeight, 2, i12);
        if (z9) {
            view.layout(i11 - measuredWidth, iM19435a, i11, measuredHeight + iM19435a);
        } else {
            view.layout(i11, iM19435a, i11 + measuredWidth, measuredHeight + iM19435a);
        }
        return z9 ? -measuredWidth : measuredWidth;
    }

    /* JADX INFO: renamed from: c */
    public final void m635c(AbstractC9604b abstractC9604b) {
        AbstractC9955s abstractC9955s;
        this.f938p2 = true;
        View view = this.f921M;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f936n2, (ViewGroup) this, false);
            this.f921M = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f921M);
        }
        View viewFindViewById = this.f921M.findViewById(R.id.action_mode_close_button);
        this.f922Q = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC10498b(0, abstractC9604b));
        MenuC9947k menuC9947kMo13650e = abstractC9604b.mo13650e();
        C10551l c10551l = this.f927d;
        if (c10551l != null) {
            c10551l.m19826j();
            C10526g c10526g = c10551l.f42134l2;
            if (c10526g != null && c10526g.m19246b()) {
                c10526g.f40808i.dismiss();
            }
        }
        C10551l c10551l2 = new C10551l(getContext());
        this.f927d = c10551l2;
        c10551l2.f42121X = true;
        c10551l2.f42122Y = true;
        C10526g c10526g2 = c10551l2.f42133k2;
        if (c10526g2 != null && (abstractC9955s = c10526g2.f40808i) != null) {
            abstractC9955s.mo19200l();
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        menuC9947kMo13650e.m19225b(this.f927d, this.f925b);
        C10551l c10551l3 = this.f927d;
        InterfaceC9961y interfaceC9961y = c10551l3.f42116H;
        if (interfaceC9961y == null) {
            InterfaceC9961y interfaceC9961y2 = (InterfaceC9961y) c10551l3.f42127d.inflate(c10551l3.f42129f, (ViewGroup) this, false);
            c10551l3.f42116H = interfaceC9961y2;
            interfaceC9961y2.mo629a(c10551l3.f42126c);
            c10551l3.mo19198g();
        }
        InterfaceC9961y interfaceC9961y3 = c10551l3.f42116H;
        if (interfaceC9961y != interfaceC9961y3) {
            ((ActionMenuView) interfaceC9961y3).setPresenter(c10551l3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) interfaceC9961y3;
        this.f926c = actionMenuView;
        actionMenuView.setBackground(null);
        if (this.f926c != null) {
            this.f926c.setPadding(getResources().getDimensionPixelSize(R.dimen.sesl_action_menu_view_padding_start), 0, getResources().getDimensionPixelSize(R.dimen.sesl_action_menu_view_padding_end), 0);
        }
        addView(this.f926c, layoutParams);
    }

    /* JADX INFO: renamed from: d */
    public final void m636d() {
        if (this.f930h2 == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.sesl_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f930h2 = linearLayout;
            this.f931i2 = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f932j2 = (TextView) this.f930h2.findViewById(R.id.action_bar_subtitle);
            int i11 = this.f933k2;
            if (i11 != 0) {
                this.f931i2.setTextAppearance(getContext(), i11);
            }
            int i12 = this.f934l2;
            if (i12 != 0) {
                this.f932j2.setTextAppearance(getContext(), i12);
            }
        }
        this.f931i2.setText(this.f919H);
        this.f932j2.setText(this.f920L);
        boolean zIsEmpty = TextUtils.isEmpty(this.f919H);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f920L);
        this.f932j2.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f930h2.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f930h2.getParent() == null) {
            addView(this.f930h2);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m637e() {
        removeAllViews();
        this.f923V1 = null;
        this.f926c = null;
        this.f927d = null;
        View view = this.f922Q;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m638g(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC5200a.f24257a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        C10551l c10551l = this.f927d;
        if (c10551l != null) {
            c10551l.m19828l();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f929f != null ? this.f924a.f24284b : getVisibility();
    }

    public int getContentHeight() {
        return this.f928e;
    }

    public boolean getIsActionModeAccessibilityOn() {
        return this.f937o2;
    }

    public CharSequence getSubtitle() {
        return this.f920L;
    }

    public CharSequence getTitle() {
        return this.f919H;
    }

    /* JADX INFO: renamed from: i */
    public final void m639i(int i11, int i12, String str) {
        StringBuilder sbM8501r = AbstractC2834b.m8501r("onMeasure violation: ", str, " widthSpec=");
        sbM8501r.append(View.MeasureSpec.toString(i11));
        sbM8501r.append(" heightSpec=");
        sbM8501r.append(View.MeasureSpec.toString(i12));
        sbM8501r.append(" visibility=");
        sbM8501r.append(getVisibility());
        sbM8501r.append(" alpha=");
        sbM8501r.append(getAlpha());
        sbM8501r.append(" attached=");
        sbM8501r.append(isAttachedToWindow());
        sbM8501r.append(" laidOut=");
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        sbM8501r.append(isLaidOut());
        sbM8501r.append(" layoutRequested=");
        sbM8501r.append(isLayoutRequested());
        sbM8501r.append(" measured=");
        sbM8501r.append(getMeasuredWidth());
        sbM8501r.append('x');
        sbM8501r.append(getMeasuredHeight());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        sbM8501r.append(" lp=");
        sbM8501r.append(layoutParams == null ? "null" : layoutParams.width + "x" + layoutParams.height);
        Configuration configuration = getResources().getConfiguration();
        sbM8501r.append(" uiMode=0x");
        sbM8501r.append(Integer.toHexString(configuration.uiMode));
        sbM8501r.append(" orientation=");
        sbM8501r.append(configuration.orientation);
        sbM8501r.append(" screenWidthDp=");
        sbM8501r.append(configuration.screenWidthDp);
        sbM8501r.append(" density=");
        sbM8501r.append(configuration.densityDpi);
        Object parent = getParent();
        for (int i13 = 0; (parent instanceof View) && i13 < 16; i13++) {
            View view = (View) parent;
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            sbM8501r.append("\n  ^ ");
            sbM8501r.append(view.getClass().getName());
            sbM8501r.append(" lp=");
            sbM8501r.append(layoutParams2 == null ? "null" : layoutParams2.width + "x" + layoutParams2.height);
            sbM8501r.append(" measured=");
            sbM8501r.append(view.getMeasuredWidth());
            sbM8501r.append('x');
            sbM8501r.append(view.getMeasuredHeight());
            sbM8501r.append(" visibility=");
            sbM8501r.append(view.getVisibility());
            sbM8501r.append(" laidOut=");
            sbM8501r.append(view.isLaidOut());
            parent = view.getParent();
        }
        Log.e("ActionBarContextView", sbM8501r.toString());
    }

    /* JADX INFO: renamed from: j */
    public final void m640j(boolean z9) {
        C11991n0 c11991n0 = this.f940r2;
        if (c11991n0 != null) {
            FloatingToolbarLayout floatingToolbarLayout = (FloatingToolbarLayout) c11991n0.f45615b;
            int i11 = FloatingToolbarLayout.f7093w3;
            AbstractC10659a.m20002c(floatingToolbarLayout, "onActionModeTransition received entering:" + z9 + " currentIsActionMode:" + floatingToolbarLayout.f7103n3);
            floatingToolbarLayout.m3708A(z9);
        }
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i11) {
        if (i11 != getVisibility()) {
            C3909s0 c3909s0 = this.f929f;
            if (c3909s0 != null) {
                c3909s0.m11331b();
            }
            super.setVisibility(i11);
        }
    }

    /* JADX INFO: renamed from: l */
    public final C3909s0 m642l(int i11, long j11) {
        C3909s0 c3909s0 = this.f929f;
        if (c3909s0 != null) {
            c3909s0.m11331b();
        }
        C5201a c5201a = this.f924a;
        if (i11 != 0) {
            C3909s0 c3909s0M11315a = AbstractC3898n0.m11315a(this);
            c3909s0M11315a.m11330a(0.0f);
            c3909s0M11315a.m11332c(j11);
            ((ActionBarContextView) c5201a.f24286d).f929f = c3909s0M11315a;
            c5201a.f24284b = i11;
            c3909s0M11315a.m11333d(c5201a);
            return c3909s0M11315a;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C3909s0 c3909s0M11315a2 = AbstractC3898n0.m11315a(this);
        c3909s0M11315a2.m11330a(1.0f);
        c3909s0M11315a2.m11332c(j11);
        ((ActionBarContextView) c5201a.f24286d).f929f = c3909s0M11315a2;
        c5201a.f24284b = i11;
        c3909s0M11315a2.m11333d(c5201a);
        return c3909s0M11315a2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int iM21080b = AbstractC11770j8.m21080b(getContext());
        setPadding(0, iM21080b, 0, 0);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC5200a.f24260d, android.R.attr.actionModeStyle, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1);
        typedArrayObtainStyledAttributes.recycle();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = dimensionPixelSize + iM21080b;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        m638g(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC5200a.f24260d, android.R.attr.actionModeStyle, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1);
        if (dimensionPixelSize >= 0) {
            setContentHeight(dimensionPixelSize);
        }
        setPadding(0, AbstractC11770j8.m21080b(getContext()), 0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C10551l c10551l = this.f927d;
        if (c10551l != null) {
            c10551l.m19826j();
            C10526g c10526g = this.f927d.f42134l2;
            if (c10526g == null || !c10526g.m19246b()) {
                return;
            }
            c10526g.f40808i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f941s = false;
        }
        if (!this.f941s) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f941s = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f941s = false;
        return true;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            return;
        }
        Log.d("ActionBarContextView", "onInitializeAccessibilityEvent Check ActionMode :" + this.f938p2);
        if (this.f938p2) {
            this.f937o2 = true;
            this.f938p2 = false;
        } else {
            this.f937o2 = false;
        }
        Log.d("ActionBarContextView", "onInitializeAccessibilityEvent mIsActionModeAccessibilityOn :" + this.f937o2);
        accessibilityEvent.setSource(this);
        accessibilityEvent.setClassName(getClass().getName());
        accessibilityEvent.setPackageName(getContext().getPackageName());
        accessibilityEvent.setContentDescription(this.f919H);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        C10551l c10551l = this.f927d;
        if (c10551l == null || !c10551l.m19829m()) {
            return super.onInterceptHoverEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        boolean z11 = getLayoutDirection() == 1;
        int paddingRight = z11 ? (i13 - i11) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i14 - i12) - getPaddingTop()) - getPaddingBottom();
        View view = this.f921M;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f921M.getLayoutParams();
            int i15 = z11 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i16 = z11 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i17 = z11 ? paddingRight - i15 : paddingRight + i15;
            int iM634h = m634h(i17, paddingTop, paddingTop2, this.f921M, z11) + i17;
            paddingRight = z11 ? iM634h - i16 : iM634h + i16;
        }
        LinearLayout linearLayout = this.f930h2;
        if (linearLayout != null && this.f923V1 == null && linearLayout.getVisibility() != 8) {
            paddingRight += m634h(paddingRight, paddingTop, paddingTop2, this.f930h2, z11);
        }
        View view2 = this.f923V1;
        if (view2 != null) {
            m634h(paddingRight, paddingTop, paddingTop2, view2, z11);
        }
        int paddingLeft = z11 ? getPaddingLeft() : (i13 - i11) - getPaddingRight();
        ActionMenuView actionMenuView = this.f926c;
        if (actionMenuView != null) {
            m634h(paddingLeft, paddingTop, paddingTop2, actionMenuView, !z11);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        if (View.MeasureSpec.getMode(i11) != 1073741824) {
            m639i(i11, i12, "width mode is not EXACTLY");
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i12) == 0) {
            m639i(i11, i12, "height mode is UNSPECIFIED");
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i11);
        int iM21080b = AbstractC11770j8.m21080b(getContext());
        int i13 = this.f928e;
        int size2 = i13 > 0 ? i13 + iM21080b : View.MeasureSpec.getSize(i12);
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f921M;
        if (view != null && view.getVisibility() == 0) {
            int iM633f = m633f(this.f921M, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f921M.getLayoutParams();
            paddingLeft = iM633f - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f926c;
        if (actionMenuView != null && actionMenuView.getParent() == this && this.f926c.getChildCount() != 0) {
            paddingLeft = m633f(this.f926c, paddingLeft, iMakeMeasureSpec);
        }
        if (this.f930h2 != null && this.f923V1 == null) {
            Context context = getContext();
            if (this.f931i2 != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(this.f933k2, AbstractC5200a.f24252A);
                TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(0);
                typedArrayObtainStyledAttributes.recycle();
                float fComplexToFloat = TypedValue.complexToFloat(typedValuePeekValue.data);
                if (TextUtils.isEmpty(this.f920L)) {
                    this.f931i2.setTextSize(1, fComplexToFloat * Math.min(context.getResources().getConfiguration().fontScale, 1.2f));
                } else {
                    this.f931i2.setTextSize(1, fComplexToFloat);
                }
            }
            View view2 = this.f921M;
            if (view2 == null || view2.getVisibility() == 8) {
                int dimension = (int) context.getResources().getDimension(R.dimen.sesl_toolbar_content_inset);
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                boolean z9 = getLayoutDirection() == 0;
                TextView textView = this.f931i2;
                if (textView != null && textView.getVisibility() == 0) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f931i2.getLayoutParams();
                    if (z9) {
                        layoutParams.leftMargin = dimension;
                    } else {
                        layoutParams.rightMargin = dimension;
                    }
                    this.f931i2.setLayoutParams(layoutParams);
                }
                TextView textView2 = this.f932j2;
                if (textView2 != null && textView2.getVisibility() == 0) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f932j2.getLayoutParams();
                    if (z9) {
                        layoutParams2.leftMargin = dimension;
                    } else {
                        layoutParams2.rightMargin = dimension;
                    }
                    this.f932j2.setLayoutParams(layoutParams2);
                }
            }
            if (this.f935m2) {
                this.f930h2.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f930h2.getMeasuredWidth();
                boolean z11 = measuredWidth <= paddingLeft;
                if (z11) {
                    paddingLeft -= measuredWidth;
                }
                this.f930h2.setVisibility(z11 ? 0 : 8);
            } else {
                paddingLeft = m633f(this.f930h2, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view3 = this.f923V1;
        if (view3 != null) {
            ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
            int i14 = layoutParams3.width;
            int i15 = i14 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i14 >= 0) {
                paddingLeft = Math.min(i14, paddingLeft);
            }
            int i16 = layoutParams3.height;
            int i17 = i16 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i16 >= 0) {
                iMin = Math.min(i16, iMin);
            }
            this.f923V1.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i15), View.MeasureSpec.makeMeasureSpec(iMin, i17));
        }
        if (this.f928e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i18 = 0;
        for (int i19 = 0; i19 < childCount; i19++) {
            int measuredHeight = getChildAt(i19).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i18) {
                i18 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i18);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f939q2;
    }

    public void setContentHeight(int i11) {
        this.f928e = i11;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f923V1;
        if (view2 != null) {
            removeView(view2);
        }
        this.f923V1 = view;
        if (view != null && (linearLayout = this.f930h2) != null) {
            removeView(linearLayout);
            this.f930h2 = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f920L = charSequence;
        m636d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f919H = charSequence;
        m636d();
        AbstractC3898n0.m11323i(this, charSequence);
    }

    public void setTitleOptional(boolean z9) {
        if (z9 != this.f935m2) {
            requestLayout();
        }
        this.f935m2 = z9;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.actionModeStyle);
    }
}
