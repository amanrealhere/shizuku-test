package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.internal.CheckableImageButton;
import com.samsung.android.imagetranslation.common.LttEngineErrors;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import fj.RunnableC4750h;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import lb.C6673f;
import lb.C6674g;
import lb.C6676i;
import lb.C6678k;
import lb.C6679l;
import lb.C6682o;
import lb.C6685r;
import lb.C6687t;
import lb.C6688u;
import lb.C6689v;
import lb.C6690w;
import lb.C6692y;
import lb.InterfaceC6691x;
import p012ab.RunnableC0209u;
import p027b4.AbstractC0999g;
import p027b4.C0994b;
import p027b4.C0998f;
import p083d4.AbstractC3898n0;
import p089da.AbstractC3985a;
import p112e5.C4193a;
import p117ea.AbstractC4220a;
import p144fa.C4708o;
import p191hb.C5369a;
import p191hb.C5374f;
import p191hb.C5375g;
import p191hb.C5376h;
import p191hb.C5377i;
import p191hb.C5379k;
import p191hb.C5380l;
import p191hb.C5381m;
import p191hb.InterfaceC5372d;
import p234j5.C6099a;
import p257k3.AbstractC6317a;
import p276l3.AbstractC6559k;
import p278l5.C6614w;
import p279l6.AbstractC6655y;
import p279l6.C6634h;
import p301m3.AbstractC7140c;
import p306m8.C7238b;
import p320nb.AbstractC7520a;
import p420ra.AbstractC8931c;
import p420ra.AbstractC8939k;
import p420ra.C8930b;
import p420ra.C8934f;
import p474u9.AbstractC10238q8;
import p474u9.AbstractC10248r8;
import p491v.AbstractC10518e1;
import p491v.C10513d2;
import p491v.C10596u;
import p522w9.AbstractC11197n1;
import p522w9.AbstractC11216o1;
import p522w9.AbstractC11227oc;
import p522w9.AbstractC11340ud;
import p545x9.AbstractC11845q;
import p545x9.AbstractC11902u8;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: v3 */
    public static final int[][] f7254v3 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: A2 */
    public boolean f7255A2;

    /* JADX INFO: renamed from: B2 */
    public C5377i f7256B2;

    /* JADX INFO: renamed from: C2 */
    public C5377i f7257C2;

    /* JADX INFO: renamed from: D2 */
    public StateListDrawable f7258D2;

    /* JADX INFO: renamed from: E2 */
    public boolean f7259E2;

    /* JADX INFO: renamed from: F2 */
    public C5377i f7260F2;

    /* JADX INFO: renamed from: G2 */
    public C5377i f7261G2;

    /* JADX INFO: renamed from: H */
    public int f7262H;

    /* JADX INFO: renamed from: H2 */
    public C5381m f7263H2;

    /* JADX INFO: renamed from: I2 */
    public boolean f7264I2;

    /* JADX INFO: renamed from: J2 */
    public final int f7265J2;

    /* JADX INFO: renamed from: K2 */
    public int f7266K2;

    /* JADX INFO: renamed from: L */
    public int f7267L;

    /* JADX INFO: renamed from: L2 */
    public int f7268L2;

    /* JADX INFO: renamed from: M */
    public int f7269M;

    /* JADX INFO: renamed from: M2 */
    public int f7270M2;

    /* JADX INFO: renamed from: N2 */
    public int f7271N2;

    /* JADX INFO: renamed from: O2 */
    public int f7272O2;

    /* JADX INFO: renamed from: P2 */
    public int f7273P2;

    /* JADX INFO: renamed from: Q */
    public final C6682o f7274Q;

    /* JADX INFO: renamed from: Q2 */
    public int f7275Q2;

    /* JADX INFO: renamed from: R2 */
    public final Rect f7276R2;

    /* JADX INFO: renamed from: S2 */
    public final Rect f7277S2;

    /* JADX INFO: renamed from: T2 */
    public final RectF f7278T2;

    /* JADX INFO: renamed from: U2 */
    public Typeface f7279U2;

    /* JADX INFO: renamed from: V1 */
    public boolean f7280V1;

    /* JADX INFO: renamed from: V2 */
    public ColorDrawable f7281V2;

    /* JADX INFO: renamed from: W2 */
    public int f7282W2;

    /* JADX INFO: renamed from: X2 */
    public final LinkedHashSet f7283X2;

    /* JADX INFO: renamed from: Y2 */
    public ColorDrawable f7284Y2;

    /* JADX INFO: renamed from: Z2 */
    public int f7285Z2;

    /* JADX INFO: renamed from: a */
    public final FrameLayout f7286a;

    /* JADX INFO: renamed from: a3 */
    public Drawable f7287a3;

    /* JADX INFO: renamed from: b */
    public final C6687t f7288b;

    /* JADX INFO: renamed from: b3 */
    public ColorStateList f7289b3;

    /* JADX INFO: renamed from: c */
    public final C6679l f7290c;

    /* JADX INFO: renamed from: c3 */
    public ColorStateList f7291c3;

    /* JADX INFO: renamed from: d */
    public final int f7292d;

    /* JADX INFO: renamed from: d3 */
    public int f7293d3;

    /* JADX INFO: renamed from: e */
    public EditText f7294e;

    /* JADX INFO: renamed from: e3 */
    public int f7295e3;

    /* JADX INFO: renamed from: f */
    public CharSequence f7296f;

    /* JADX INFO: renamed from: f3 */
    public int f7297f3;

    /* JADX INFO: renamed from: g3 */
    public ColorStateList f7298g3;

    /* JADX INFO: renamed from: h2 */
    public int f7299h2;

    /* JADX INFO: renamed from: h3 */
    public int f7300h3;

    /* JADX INFO: renamed from: i2 */
    public boolean f7301i2;

    /* JADX INFO: renamed from: i3 */
    public int f7302i3;

    /* JADX INFO: renamed from: j2 */
    public InterfaceC6691x f7303j2;

    /* JADX INFO: renamed from: j3 */
    public int f7304j3;

    /* JADX INFO: renamed from: k2 */
    public AppCompatTextView f7305k2;

    /* JADX INFO: renamed from: k3 */
    public int f7306k3;

    /* JADX INFO: renamed from: l2 */
    public int f7307l2;

    /* JADX INFO: renamed from: l3 */
    public int f7308l3;

    /* JADX INFO: renamed from: m2 */
    public int f7309m2;

    /* JADX INFO: renamed from: m3 */
    public int f7310m3;

    /* JADX INFO: renamed from: n2 */
    public CharSequence f7311n2;

    /* JADX INFO: renamed from: n3 */
    public boolean f7312n3;

    /* JADX INFO: renamed from: o2 */
    public boolean f7313o2;

    /* JADX INFO: renamed from: o3 */
    public final C8930b f7314o3;

    /* JADX INFO: renamed from: p2 */
    public AppCompatTextView f7315p2;

    /* JADX INFO: renamed from: p3 */
    public boolean f7316p3;

    /* JADX INFO: renamed from: q2 */
    public ColorStateList f7317q2;

    /* JADX INFO: renamed from: q3 */
    public boolean f7318q3;

    /* JADX INFO: renamed from: r2 */
    public int f7319r2;

    /* JADX INFO: renamed from: r3 */
    public ValueAnimator f7320r3;

    /* JADX INFO: renamed from: s */
    public int f7321s;

    /* JADX INFO: renamed from: s2 */
    public C6634h f7322s2;

    /* JADX INFO: renamed from: s3 */
    public boolean f7323s3;

    /* JADX INFO: renamed from: t2 */
    public C6634h f7324t2;

    /* JADX INFO: renamed from: t3 */
    public boolean f7325t3;

    /* JADX INFO: renamed from: u2 */
    public ColorStateList f7326u2;

    /* JADX INFO: renamed from: u3 */
    public boolean f7327u3;

    /* JADX INFO: renamed from: v2 */
    public ColorStateList f7328v2;

    /* JADX INFO: renamed from: w2 */
    public ColorStateList f7329w2;

    /* JADX INFO: renamed from: x2 */
    public ColorStateList f7330x2;

    /* JADX INFO: renamed from: y2 */
    public boolean f7331y2;

    /* JADX INFO: renamed from: z2 */
    public CharSequence f7332z2;

    public TextInputLayout(Context context) {
        this(context, null);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f7294e;
        if (!(editText instanceof AutoCompleteTextView) || editText.getInputType() != 0) {
            return this.f7256B2;
        }
        int iM21166a = AbstractC11845q.m21166a(this.f7294e, com.samsung.android.app.smartcapture.R.attr.colorControlHighlight);
        int i11 = this.f7266K2;
        int[][] iArr = f7254v3;
        if (i11 != 2) {
            if (i11 != 1) {
                return null;
            }
            C5377i c5377i = this.f7256B2;
            int i12 = this.f7275Q2;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{AbstractC11845q.m21168c(0.1f, iM21166a, i12), i12}), c5377i, c5377i);
        }
        Context context = getContext();
        C5377i c5377i2 = this.f7256B2;
        TypedValue typedValueM19507a = AbstractC10238q8.m19507a(context, com.samsung.android.app.smartcapture.R.attr.colorSurface);
        if (typedValueM19507a == null) {
            throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", "TextInputLayout", context.getResources().getResourceName(com.samsung.android.app.smartcapture.R.attr.colorSurface)));
        }
        int i13 = typedValueM19507a.resourceId;
        int color = i13 != 0 ? context.getColor(i13) : typedValueM19507a.data;
        C5377i c5377i3 = new C5377i(c5377i2.f24931b.f24903a);
        int iM21168c = AbstractC11845q.m21168c(0.1f, iM21166a, color);
        c5377i3.m12882j(new ColorStateList(iArr, new int[]{iM21168c, 0}));
        c5377i3.setTint(color);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iM21168c, color});
        C5377i c5377i4 = new C5377i(c5377i2.f24931b.f24903a);
        c5377i4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, c5377i3, c5377i4), c5377i2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f7258D2 == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f7258D2 = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f7258D2.addState(new int[0], m3772h(false));
        }
        return this.f7258D2;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f7257C2 == null) {
            this.f7257C2 = m3772h(true);
        }
        return this.f7257C2;
    }

    /* JADX INFO: renamed from: m */
    public static void m3764m(ViewGroup viewGroup, boolean z9) {
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            childAt.setEnabled(z9);
            if (childAt instanceof ViewGroup) {
                m3764m((ViewGroup) childAt, z9);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f7294e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f7294e = editText;
        int i11 = this.f7321s;
        if (i11 != -1) {
            setMinEms(i11);
        } else {
            setMinWidth(this.f7267L);
        }
        int i12 = this.f7262H;
        if (i12 != -1) {
            setMaxEms(i12);
        } else {
            setMaxWidth(this.f7269M);
        }
        this.f7259E2 = false;
        m3775k();
        setTextInputAccessibilityDelegate(new C6690w(this));
        Typeface typeface = this.f7294e.getTypeface();
        C8930b c8930b = this.f7314o3;
        boolean zM18219t = c8930b.m18219t(typeface);
        boolean zM18225z = c8930b.m18225z(typeface);
        if (zM18219t || zM18225z) {
            c8930b.m18212l(false);
        }
        c8930b.m18224y(this.f7294e.getTextSize());
        float letterSpacing = this.f7294e.getLetterSpacing();
        if (c8930b.f37171f0 != letterSpacing) {
            c8930b.f37171f0 = letterSpacing;
            c8930b.m18212l(false);
        }
        int gravity = this.f7294e.getGravity();
        c8930b.m18218s((gravity & LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_TABULAR) | 48);
        c8930b.m18223x(gravity);
        this.f7310m3 = editText.getMinimumHeight();
        this.f7294e.addTextChangedListener(new C6688u(this, editText));
        if (this.f7289b3 == null) {
            this.f7289b3 = this.f7294e.getHintTextColors();
        }
        if (this.f7331y2) {
            if (TextUtils.isEmpty(this.f7332z2)) {
                CharSequence hint = this.f7294e.getHint();
                this.f7296f = hint;
                setHint(hint);
                this.f7294e.setHint((CharSequence) null);
            }
            this.f7255A2 = true;
        }
        m3781r();
        if (this.f7305k2 != null) {
            m3779p(this.f7294e.getText());
        }
        m3783t();
        this.f7274Q.m14801b();
        this.f7288b.bringToFront();
        C6679l c6679l = this.f7290c;
        c6679l.bringToFront();
        Iterator it = this.f7283X2.iterator();
        while (it.hasNext()) {
            ((C6678k) it.next()).m14783a(this);
        }
        c6679l.m14795l();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        m3786w(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f7332z2)) {
            return;
        }
        this.f7332z2 = charSequence;
        this.f7314o3.m18201B(charSequence);
        if (this.f7312n3) {
            return;
        }
        m3776l();
    }

    private void setPlaceholderTextEnabled(boolean z9) {
        if (this.f7313o2 == z9) {
            return;
        }
        if (z9) {
            AppCompatTextView appCompatTextView = this.f7315p2;
            if (appCompatTextView != null) {
                this.f7286a.addView(appCompatTextView);
                this.f7315p2.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.f7315p2;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setVisibility(8);
            }
            this.f7315p2 = null;
        }
        this.f7313o2 = z9;
    }

    /* JADX INFO: renamed from: a */
    public final void m3765a() {
        if (this.f7294e == null || this.f7266K2 != 1) {
            return;
        }
        if (getHintMaxLines() != 1) {
            EditText editText = this.f7294e;
            editText.setPaddingRelative(editText.getPaddingStart(), (int) (this.f7314o3.m18208g() + this.f7292d), this.f7294e.getPaddingEnd(), getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
        } else if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
            EditText editText2 = this.f7294e;
            editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.material_filled_edittext_font_2_0_padding_top), this.f7294e.getPaddingEnd(), getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
        } else if (AbstractC10248r8.m19520c(getContext())) {
            EditText editText3 = this.f7294e;
            editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.material_filled_edittext_font_1_3_padding_top), this.f7294e.getPaddingEnd(), getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i11, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_TABULAR) | 16;
        FrameLayout frameLayout = this.f7286a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        m3785v();
        setEditText((EditText) view);
    }

    /* JADX INFO: renamed from: b */
    public final void m3766b(float f11) {
        C8930b c8930b = this.f7314o3;
        if (c8930b.f37162b == f11) {
            return;
        }
        if (this.f7320r3 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f7320r3 = valueAnimator;
            valueAnimator.setInterpolator(AbstractC11902u8.m21297d(getContext(), com.samsung.android.app.smartcapture.R.attr.motionEasingEmphasizedInterpolator, AbstractC4220a.f21340b));
            this.f7320r3.setDuration(AbstractC11902u8.m21296c(getContext(), com.samsung.android.app.smartcapture.R.attr.motionDurationMedium4, 167));
            this.f7320r3.addUpdateListener(new C4708o(3, this));
        }
        this.f7320r3.setFloatValues(c8930b.f37162b, f11);
        this.f7320r3.start();
    }

    /* JADX INFO: renamed from: c */
    public final void m3767c() {
        Integer numValueOf;
        int i11;
        int i12;
        C5377i c5377i = this.f7256B2;
        if (c5377i == null) {
            return;
        }
        C5381m c5381m = c5377i.f24931b.f24903a;
        C5381m c5381m2 = this.f7263H2;
        if (c5381m != c5381m2) {
            c5377i.setShapeAppearanceModel(c5381m2);
        }
        if (this.f7266K2 == 2 && (i11 = this.f7270M2) > -1 && (i12 = this.f7273P2) != 0) {
            C5377i c5377i2 = this.f7256B2;
            c5377i2.f24931b.f24913k = i11;
            c5377i2.invalidateSelf();
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i12);
            C5375g c5375g = c5377i2.f24931b;
            if (c5375g.f24907e != colorStateListValueOf) {
                c5375g.f24907e = colorStateListValueOf;
                c5377i2.onStateChange(c5377i2.getState());
            }
        }
        int iM15473g = this.f7275Q2;
        if (this.f7266K2 == 1) {
            Context context = getContext();
            TypedValue typedValueM19507a = AbstractC10238q8.m19507a(context, com.samsung.android.app.smartcapture.R.attr.colorSurface);
            if (typedValueM19507a != null) {
                int i13 = typedValueM19507a.resourceId;
                numValueOf = Integer.valueOf(i13 != 0 ? context.getColor(i13) : typedValueM19507a.data);
            } else {
                numValueOf = null;
            }
            iM15473g = AbstractC7140c.m15473g(this.f7275Q2, numValueOf != null ? numValueOf.intValue() : 0);
        }
        this.f7275Q2 = iM15473g;
        this.f7256B2.m12882j(ColorStateList.valueOf(iM15473g));
        C5377i c5377i3 = this.f7260F2;
        if (c5377i3 != null && this.f7261G2 != null) {
            if (this.f7270M2 > -1 && this.f7273P2 != 0) {
                c5377i3.m12882j(this.f7294e.isFocused() ? ColorStateList.valueOf(this.f7293d3) : ColorStateList.valueOf(this.f7273P2));
                this.f7261G2.m12882j(ColorStateList.valueOf(this.f7273P2));
            }
            invalidate();
        }
        m3784u();
    }

    /* JADX INFO: renamed from: d */
    public final Rect m3768d(Rect rect) {
        if (this.f7294e == null) {
            throw new IllegalStateException();
        }
        boolean z9 = getLayoutDirection() == 1;
        int i11 = rect.bottom;
        Rect rect2 = this.f7277S2;
        rect2.bottom = i11;
        int i12 = this.f7266K2;
        if (i12 == 1) {
            rect2.left = m3773i(rect.left, z9);
            rect2.top = rect.top + this.f7268L2;
            rect2.right = m3774j(rect.right, z9);
            return rect2;
        }
        if (i12 != 2) {
            rect2.left = m3773i(rect.left, z9);
            rect2.top = getPaddingTop();
            rect2.right = m3774j(rect.right, z9);
            return rect2;
        }
        rect2.left = this.f7294e.getPaddingLeft() + rect.left;
        rect2.top = rect.top - m3769e();
        rect2.right = rect.right - this.f7294e.getPaddingRight();
        return rect2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i11) {
        EditText editText = this.f7294e;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i11);
            return;
        }
        if (this.f7296f != null) {
            boolean z9 = this.f7255A2;
            this.f7255A2 = false;
            CharSequence hint = editText.getHint();
            this.f7294e.setHint(this.f7296f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i11);
                return;
            } finally {
                this.f7294e.setHint(hint);
                this.f7255A2 = z9;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i11);
        onProvideAutofillVirtualStructure(viewStructure, i11);
        FrameLayout frameLayout = this.f7286a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i12 = 0; i12 < frameLayout.getChildCount(); i12++) {
            View childAt = frameLayout.getChildAt(i12);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i12);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i11);
            if (childAt == this.f7294e) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f7325t3 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f7325t3 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        C5377i c5377i;
        super.draw(canvas);
        boolean z9 = this.f7331y2;
        C8930b c8930b = this.f7314o3;
        if (z9) {
            c8930b.m18207f(canvas);
        }
        if (this.f7261G2 == null || (c5377i = this.f7260F2) == null) {
            return;
        }
        c5377i.draw(canvas);
        if (this.f7294e.isFocused()) {
            Rect bounds = this.f7261G2.getBounds();
            Rect bounds2 = this.f7260F2.getBounds();
            float f11 = c8930b.f37162b;
            int iCenterX = bounds2.centerX();
            bounds.left = AbstractC4220a.m11689c(f11, iCenterX, bounds2.left);
            bounds.right = AbstractC4220a.m11689c(f11, iCenterX, bounds2.right);
            this.f7261G2.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z9;
        ColorStateList colorStateList;
        if (this.f7323s3) {
            return;
        }
        this.f7323s3 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C8930b c8930b = this.f7314o3;
        if (c8930b != null) {
            c8930b.f37150Q = drawableState;
            ColorStateList colorStateList2 = c8930b.f37186n;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = c8930b.f37184m) == null || !colorStateList.isStateful())) {
                z9 = false;
            } else {
                c8930b.m18212l(false);
                z9 = true;
            }
        } else {
            z9 = false;
        }
        if (this.f7294e != null) {
            m3786w(isLaidOut() && isEnabled(), false);
        }
        m3783t();
        m3789z();
        if (z9) {
            invalidate();
        }
        this.f7323s3 = false;
    }

    /* JADX INFO: renamed from: e */
    public final int m3769e() {
        if (this.f7331y2) {
            int i11 = this.f7266K2;
            C8930b c8930b = this.f7314o3;
            if (i11 == 0) {
                return (int) c8930b.m18208g();
            }
            if (i11 == 2) {
                if (getHintMaxLines() == 1) {
                    return (int) (c8930b.m18208g() / 2.0f);
                }
                float fM18208g = c8930b.m18208g();
                TextPaint textPaint = c8930b.f37153T;
                textPaint.setTextSize(c8930b.f37182l);
                textPaint.setTypeface(c8930b.f37201v);
                textPaint.setLetterSpacing(c8930b.f37169e0);
                return Math.max(0, (int) (fM18208g - ((-textPaint.ascent()) / 2.0f)));
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public final C6634h m3770f() {
        C6634h c6634h = new C6634h();
        c6634h.f29014c = AbstractC11902u8.m21296c(getContext(), com.samsung.android.app.smartcapture.R.attr.motionDurationShort2, 87);
        c6634h.f29015d = AbstractC11902u8.m21297d(getContext(), com.samsung.android.app.smartcapture.R.attr.motionEasingLinearInterpolator, AbstractC4220a.f21339a);
        return c6634h;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3771g() {
        return this.f7331y2 && !TextUtils.isEmpty(this.f7332z2) && (this.f7256B2 instanceof C6674g);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f7294e;
        if (editText == null) {
            return super.getBaseline();
        }
        return m3769e() + getPaddingTop() + editText.getBaseline();
    }

    public C5377i getBoxBackground() {
        int i11 = this.f7266K2;
        if (i11 == 1 || i11 == 2) {
            return this.f7256B2;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f7275Q2;
    }

    public int getBoxBackgroundMode() {
        return this.f7266K2;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f7268L2;
    }

    public float getBoxCornerRadiusBottomEnd() {
        int layoutDirection = getLayoutDirection();
        RectF rectF = this.f7278T2;
        return layoutDirection == 1 ? this.f7263H2.f24971h.mo12868a(rectF) : this.f7263H2.f24970g.mo12868a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        int layoutDirection = getLayoutDirection();
        RectF rectF = this.f7278T2;
        return layoutDirection == 1 ? this.f7263H2.f24970g.mo12868a(rectF) : this.f7263H2.f24971h.mo12868a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        int layoutDirection = getLayoutDirection();
        RectF rectF = this.f7278T2;
        return layoutDirection == 1 ? this.f7263H2.f24968e.mo12868a(rectF) : this.f7263H2.f24969f.mo12868a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        int layoutDirection = getLayoutDirection();
        RectF rectF = this.f7278T2;
        return layoutDirection == 1 ? this.f7263H2.f24969f.mo12868a(rectF) : this.f7263H2.f24968e.mo12868a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f7297f3;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f7298g3;
    }

    public int getBoxStrokeWidth() {
        return this.f7271N2;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f7272O2;
    }

    public int getCounterMaxLength() {
        return this.f7299h2;
    }

    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (this.f7280V1 && this.f7301i2 && (appCompatTextView = this.f7305k2) != null) {
            return appCompatTextView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f7328v2;
    }

    public ColorStateList getCounterTextColor() {
        return this.f7326u2;
    }

    public ColorStateList getCursorColor() {
        return this.f7329w2;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f7330x2;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f7289b3;
    }

    public EditText getEditText() {
        return this.f7294e;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f7290c.f29168s.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f7290c.f29168s.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f7290c.f29158h2;
    }

    public int getEndIconMode() {
        return this.f7290c.f29148L;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f7290c.f29159i2;
    }

    public CheckableImageButton getEndIconView() {
        return this.f7290c.f29168s;
    }

    public CharSequence getError() {
        C6682o c6682o = this.f7274Q;
        if (c6682o.f29196q) {
            return c6682o.f29195p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f7274Q.f29199t;
    }

    public CharSequence getErrorContentDescription() {
        return this.f7274Q.f29198s;
    }

    public int getErrorCurrentTextColors() {
        AppCompatTextView appCompatTextView = this.f7274Q.f29197r;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f7290c.f29154c.getDrawable();
    }

    public CharSequence getHelperText() {
        C6682o c6682o = this.f7274Q;
        if (c6682o.f29203x) {
            return c6682o.f29202w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.f7274Q.f29204y;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f7331y2) {
            return this.f7332z2;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f7314o3.m18208g();
    }

    public final int getHintCurrentCollapsedTextColor() {
        C8930b c8930b = this.f7314o3;
        return c8930b.m18209h(c8930b.f37186n);
    }

    public int getHintMaxLines() {
        return this.f7314o3.f37185m0;
    }

    public ColorStateList getHintTextColor() {
        return this.f7291c3;
    }

    public InterfaceC6691x getLengthCounter() {
        return this.f7303j2;
    }

    public int getMaxEms() {
        return this.f7262H;
    }

    public int getMaxWidth() {
        return this.f7269M;
    }

    public int getMinEms() {
        return this.f7321s;
    }

    public int getMinWidth() {
        return this.f7267L;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f7290c.f29168s.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f7290c.f29168s.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f7313o2) {
            return this.f7311n2;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f7319r2;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f7317q2;
    }

    public CharSequence getPrefixText() {
        return this.f7288b.f29226c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f7288b.f29225b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f7288b.f29225b;
    }

    public C5381m getShapeAppearanceModel() {
        return this.f7263H2;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f7288b.f29227d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f7288b.f29227d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f7288b.f29230s;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f7288b.f29221H;
    }

    public CharSequence getSuffixText() {
        return this.f7290c.f29161k2;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f7290c.f29162l2.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f7290c.f29162l2;
    }

    public Typeface getTypeface() {
        return this.f7279U2;
    }

    /* JADX INFO: renamed from: h */
    public final C5377i m3772h(boolean z9) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.mtrl_shape_corner_size_small_component);
        float f11 = z9 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f7294e;
        float popupElevation = editText instanceof C6685r ? ((C6685r) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        C5379k c5379k = new C5379k();
        C5379k c5379k2 = new C5379k();
        C5379k c5379k3 = new C5379k();
        C5379k c5379k4 = new C5379k();
        int i11 = 0;
        C5374f c5374f = new C5374f(i11);
        C5374f c5374f2 = new C5374f(i11);
        C5374f c5374f3 = new C5374f(i11);
        C5374f c5374f4 = new C5374f(i11);
        C5369a c5369a = new C5369a(f11);
        C5369a c5369a2 = new C5369a(f11);
        C5369a c5369a3 = new C5369a(dimensionPixelOffset);
        C5369a c5369a4 = new C5369a(dimensionPixelOffset);
        C5381m c5381m = new C5381m();
        c5381m.f24964a = c5379k;
        c5381m.f24965b = c5379k2;
        c5381m.f24966c = c5379k3;
        c5381m.f24967d = c5379k4;
        c5381m.f24968e = c5369a;
        c5381m.f24969f = c5369a2;
        c5381m.f24970g = c5369a4;
        c5381m.f24971h = c5369a3;
        c5381m.f24972i = c5374f;
        c5381m.f24973j = c5374f2;
        c5381m.f24974k = c5374f3;
        c5381m.f24975l = c5374f4;
        EditText editText2 = this.f7294e;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof C6685r ? ((C6685r) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            C5376h[] c5376hArr = C5377i.f24921v2;
            String simpleName = C5377i.class.getSimpleName();
            TypedValue typedValueM19507a = AbstractC10238q8.m19507a(context, com.samsung.android.app.smartcapture.R.attr.colorSurface);
            if (typedValueM19507a == null) {
                throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", simpleName, context.getResources().getResourceName(com.samsung.android.app.smartcapture.R.attr.colorSurface)));
            }
            int i12 = typedValueM19507a.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i12 != 0 ? context.getColor(i12) : typedValueM19507a.data);
        }
        C5377i c5377i = new C5377i();
        c5377i.m12879g(context);
        c5377i.m12882j(dropDownBackgroundTintList);
        c5377i.m12881i(popupElevation);
        c5377i.setShapeAppearanceModel(c5381m);
        C5375g c5375g = c5377i.f24931b;
        if (c5375g.f24910h == null) {
            c5375g.f24910h = new Rect();
        }
        c5377i.f24931b.f24910h.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        c5377i.invalidateSelf();
        return c5377i;
    }

    /* JADX INFO: renamed from: i */
    public final int m3773i(int i11, boolean z9) {
        int compoundPaddingLeft;
        if (z9 || getPrefixText() == null) {
            compoundPaddingLeft = (!z9 || getSuffixText() == null) ? this.f7294e.getCompoundPaddingLeft() : this.f7290c.m14785b();
        } else {
            compoundPaddingLeft = this.f7288b.m14813a();
        }
        return compoundPaddingLeft + i11;
    }

    /* JADX INFO: renamed from: j */
    public final int m3774j(int i11, boolean z9) {
        int compoundPaddingRight;
        if (z9 || getSuffixText() == null) {
            compoundPaddingRight = (!z9 || getPrefixText() == null) ? this.f7294e.getCompoundPaddingRight() : this.f7288b.m14813a();
        } else {
            compoundPaddingRight = this.f7290c.m14785b();
        }
        return i11 - compoundPaddingRight;
    }

    /* JADX INFO: renamed from: k */
    public final void m3775k() {
        int i11 = this.f7266K2;
        if (i11 == 0) {
            this.f7256B2 = null;
            this.f7260F2 = null;
            this.f7261G2 = null;
        } else if (i11 == 1) {
            this.f7256B2 = new C5377i(this.f7263H2);
            this.f7260F2 = new C5377i();
            this.f7261G2 = new C5377i();
        } else {
            if (i11 != 2) {
                throw new IllegalArgumentException(AbstractC6317a.m14169m(new StringBuilder(), this.f7266K2, " is illegal; only @BoxBackgroundMode constants are supported."));
            }
            if (!this.f7331y2 || (this.f7256B2 instanceof C6674g)) {
                this.f7256B2 = new C5377i(this.f7263H2);
            } else {
                C5381m c5381m = this.f7263H2;
                int i12 = C6674g.f29128x2;
                if (c5381m == null) {
                    c5381m = new C5381m();
                }
                C6673f c6673f = new C6673f(c5381m, new RectF());
                C6674g c6674g = new C6674g(c6673f);
                c6674g.f29129w2 = c6673f;
                this.f7256B2 = c6674g;
            }
            this.f7260F2 = null;
            this.f7261G2 = null;
        }
        m3784u();
        m3789z();
        if (this.f7266K2 == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f7268L2 = getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (AbstractC10248r8.m19520c(getContext())) {
                this.f7268L2 = getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        m3765a();
        if (this.f7266K2 != 0) {
            m3785v();
        }
        EditText editText = this.f7294e;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i13 = this.f7266K2;
                if (i13 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i13 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX INFO: renamed from: l */
    public final void m3776l() {
        float f11;
        float f12;
        float f13;
        RectF rectF;
        float f14;
        float lineWidth;
        int i11;
        float f15;
        int i12;
        if (m3771g()) {
            int width = this.f7294e.getWidth();
            int gravity = this.f7294e.getGravity();
            C8930b c8930b = this.f7314o3;
            boolean zM18204c = c8930b.m18204c(c8930b.f37139F);
            c8930b.f37141H = zM18204c;
            Rect rect = c8930b.f37170f;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (zM18204c) {
                        i12 = rect.left;
                        f13 = i12;
                    } else {
                        f11 = rect.right;
                        f12 = c8930b.f37177i0;
                    }
                } else if (zM18204c) {
                    f11 = rect.right;
                    f12 = c8930b.f37177i0;
                } else {
                    i12 = rect.left;
                    f13 = i12;
                }
                float fMax = Math.max(f13, rect.left);
                rectF = this.f7278T2;
                rectF.left = fMax;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f14 = (width / 2.0f) + (c8930b.f37177i0 / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (c8930b.f37141H) {
                        f15 = c8930b.f37177i0;
                        f14 = f15 + fMax;
                    } else {
                        i11 = rect.right;
                        f14 = i11;
                    }
                } else if (c8930b.f37141H) {
                    i11 = rect.right;
                    f14 = i11;
                } else {
                    f15 = c8930b.f37177i0;
                    f14 = f15 + fMax;
                }
                rectF.right = Math.min(f14, rect.right);
                rectF.bottom = c8930b.m18208g() + rect.top;
                if (c8930b.f37175h0 != null && !c8930b.m18202C()) {
                    StaticLayout staticLayout = c8930b.f37175h0;
                    lineWidth = (c8930b.f37182l / c8930b.f37180k) * staticLayout.getLineWidth(staticLayout.getLineCount() - 1);
                    if (c8930b.f37141H) {
                        rectF.left = rectF.right - lineWidth;
                    } else {
                        rectF.right = rectF.left + lineWidth;
                    }
                }
                if (rectF.width() > 0.0f || rectF.height() <= 0.0f) {
                }
                float f16 = rectF.left;
                float f17 = this.f7265J2;
                rectF.left = f16 - f17;
                rectF.right += f17;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f7270M2);
                rectF.top = 0.0f;
                C6674g c6674g = (C6674g) this.f7256B2;
                c6674g.getClass();
                c6674g.m14775p(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f11 = width / 2.0f;
            f12 = c8930b.f37177i0 / 2.0f;
            f13 = f11 - f12;
            float fMax2 = Math.max(f13, rect.left);
            rectF = this.f7278T2;
            rectF.left = fMax2;
            rectF.top = rect.top;
            if (gravity != 17) {
                f14 = (width / 2.0f) + (c8930b.f37177i0 / 2.0f);
            } else {
                f14 = (width / 2.0f) + (c8930b.f37177i0 / 2.0f);
            }
            rectF.right = Math.min(f14, rect.right);
            rectF.bottom = c8930b.m18208g() + rect.top;
            if (c8930b.f37175h0 != null) {
                StaticLayout staticLayout2 = c8930b.f37175h0;
                lineWidth = (c8930b.f37182l / c8930b.f37180k) * staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1);
                if (c8930b.f37141H) {
                    rectF.left = rectF.right - lineWidth;
                } else {
                    rectF.right = rectF.left + lineWidth;
                }
            }
            if (rectF.width() > 0.0f) {
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m3777n(AppCompatTextView appCompatTextView, int i11) {
        try {
            appCompatTextView.setTextAppearance(i11);
            if (appCompatTextView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        appCompatTextView.setTextAppearance(com.samsung.android.app.smartcapture.R.style.TextAppearance_AppCompat_Caption);
        appCompatTextView.setTextColor(getContext().getColor(com.samsung.android.app.smartcapture.R.color.design_error));
    }

    /* JADX INFO: renamed from: o */
    public final boolean m3778o() {
        C6682o c6682o = this.f7274Q;
        return (c6682o.f29194o != 1 || c6682o.f29197r == null || TextUtils.isEmpty(c6682o.f29195p)) ? false : true;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f7314o3.m18211k(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        C6679l c6679l = this.f7290c;
        c6679l.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z9 = false;
        this.f7327u3 = false;
        if (this.f7294e != null && this.f7294e.getMeasuredHeight() < (iMax = Math.max(c6679l.getMeasuredHeight(), this.f7288b.getMeasuredHeight()))) {
            this.f7294e.setMinimumHeight(iMax);
            z9 = true;
        }
        boolean zM3782s = m3782s();
        if (z9 || zM3782s) {
            this.f7294e.post(new RunnableC4750h(21, this));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        float fM18210i;
        int i15;
        int compoundPaddingTop;
        super.onLayout(z9, i11, i12, i13, i14);
        EditText editText = this.f7294e;
        if (editText != null) {
            Rect rect = this.f7276R2;
            AbstractC8931c.m18226a(this, editText, rect);
            C5377i c5377i = this.f7260F2;
            if (c5377i != null) {
                int i16 = rect.bottom;
                c5377i.setBounds(rect.left, i16 - this.f7271N2, rect.right, i16);
            }
            C5377i c5377i2 = this.f7261G2;
            if (c5377i2 != null) {
                int i17 = rect.bottom;
                c5377i2.setBounds(rect.left, i17 - this.f7272O2, rect.right, i17);
            }
            if (this.f7331y2) {
                float textSize = this.f7294e.getTextSize();
                C8930b c8930b = this.f7314o3;
                c8930b.m18224y(textSize);
                TextPaint textPaint = c8930b.f37153T;
                int gravity = this.f7294e.getGravity();
                c8930b.m18218s((gravity & LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_TABULAR) | 48);
                c8930b.m18223x(gravity);
                Rect rectM3768d = m3768d(rect);
                c8930b.m18214o(rectM3768d.left, rectM3768d.top, rectM3768d.right, rectM3768d.bottom);
                if (this.f7294e == null) {
                    throw new IllegalStateException();
                }
                if (getHintMaxLines() == 1) {
                    textPaint.setTextSize(c8930b.f37180k);
                    textPaint.setTypeface(c8930b.f37204y);
                    textPaint.setLetterSpacing(c8930b.f37171f0);
                    fM18210i = -textPaint.ascent();
                } else {
                    fM18210i = c8930b.m18210i() * c8930b.f37188o;
                }
                int compoundPaddingLeft = this.f7294e.getCompoundPaddingLeft() + rect.left;
                Rect rect2 = this.f7277S2;
                rect2.left = compoundPaddingLeft;
                if (this.f7266K2 != 1 || this.f7294e.getMinLines() > 1) {
                    if (this.f7266K2 != 0 || getHintMaxLines() == 1) {
                        i15 = 0;
                    } else {
                        textPaint.setTextSize(c8930b.f37180k);
                        textPaint.setTypeface(c8930b.f37204y);
                        textPaint.setLetterSpacing(c8930b.f37171f0);
                        i15 = (int) ((-textPaint.ascent()) / 2.0f);
                    }
                    compoundPaddingTop = (this.f7294e.getCompoundPaddingTop() + rect.top) - i15;
                } else {
                    compoundPaddingTop = (int) (rect.centerY() - (fM18210i / 2.0f));
                }
                rect2.top = compoundPaddingTop;
                rect2.right = rect.right - this.f7294e.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.f7266K2 != 1 || this.f7294e.getMinLines() > 1) ? rect.bottom - this.f7294e.getCompoundPaddingBottom() : (int) (rect2.top + fM18210i);
                rect2.bottom = compoundPaddingBottom;
                c8930b.m18220u(rect2.left, rect2.top, rect2.right, compoundPaddingBottom, true);
                c8930b.m18212l(false);
                if (!m3771g() || this.f7312n3) {
                    return;
                }
                m3776l();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        float f11;
        EditText editText;
        super.onMeasure(i11, i12);
        boolean z9 = this.f7327u3;
        C6679l c6679l = this.f7290c;
        if (!z9) {
            c6679l.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f7327u3 = true;
        }
        if (this.f7315p2 != null && (editText = this.f7294e) != null) {
            this.f7315p2.setGravity(editText.getGravity());
            this.f7315p2.setPadding(this.f7294e.getCompoundPaddingLeft(), this.f7294e.getCompoundPaddingTop(), this.f7294e.getCompoundPaddingRight(), this.f7294e.getCompoundPaddingBottom());
        }
        c6679l.m14795l();
        if (getHintMaxLines() == 1) {
            return;
        }
        int measuredWidth = (this.f7294e.getMeasuredWidth() - this.f7294e.getCompoundPaddingLeft()) - this.f7294e.getCompoundPaddingRight();
        C8930b c8930b = this.f7314o3;
        TextPaint textPaint = c8930b.f37153T;
        textPaint.setTextSize(c8930b.f37182l);
        textPaint.setTypeface(c8930b.f37201v);
        textPaint.setLetterSpacing(c8930b.f37169e0);
        float f12 = measuredWidth;
        c8930b.f37195r0 = c8930b.m18206e(c8930b.f37187n0, textPaint, c8930b.f37139F, (c8930b.f37182l / c8930b.f37180k) * f12, c8930b.f37141H).getHeight();
        textPaint.setTextSize(c8930b.f37180k);
        textPaint.setTypeface(c8930b.f37204y);
        textPaint.setLetterSpacing(c8930b.f37171f0);
        c8930b.f37197s0 = c8930b.m18206e(c8930b.f37185m0, textPaint, c8930b.f37139F, f12, c8930b.f37141H).getHeight();
        EditText editText2 = this.f7294e;
        Rect rect = this.f7276R2;
        AbstractC8931c.m18226a(this, editText2, rect);
        Rect rectM3768d = m3768d(rect);
        c8930b.m18214o(rectM3768d.left, rectM3768d.top, rectM3768d.right, rectM3768d.bottom);
        m3785v();
        m3765a();
        if (this.f7294e == null) {
            return;
        }
        int i13 = c8930b.f37197s0;
        if (i13 != -1) {
            f11 = i13;
        } else {
            TextPaint textPaint2 = c8930b.f37153T;
            textPaint2.setTextSize(c8930b.f37180k);
            textPaint2.setTypeface(c8930b.f37204y);
            textPaint2.setLetterSpacing(c8930b.f37171f0);
            f11 = -textPaint2.ascent();
        }
        float fM18208g = 0.0f;
        if (this.f7311n2 != null) {
            TextPaint textPaint3 = new TextPaint(129);
            textPaint3.set(this.f7315p2.getPaint());
            textPaint3.setTextSize(this.f7315p2.getTextSize());
            textPaint3.setTypeface(this.f7315p2.getTypeface());
            textPaint3.setLetterSpacing(this.f7315p2.getLetterSpacing());
            C8934f c8934f = new C8934f(this.f7311n2, textPaint3, measuredWidth);
            c8934f.f37219k = getLayoutDirection() == 1;
            c8934f.f37218j = true;
            float lineSpacingExtra = this.f7315p2.getLineSpacingExtra();
            float lineSpacingMultiplier = this.f7315p2.getLineSpacingMultiplier();
            c8934f.f37215g = lineSpacingExtra;
            c8934f.f37216h = lineSpacingMultiplier;
            c8934f.f37221m = new C6099a(4, this);
            fM18208g = (this.f7266K2 == 1 ? c8930b.m18208g() + this.f7268L2 + this.f7292d : 0.0f) + c8934f.m18229a().getHeight();
        }
        float fMax = Math.max(f11, fM18208g);
        if (this.f7294e.getMeasuredHeight() < fMax) {
            this.f7294e.setMinimumHeight(Math.round(fMax));
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C6692y)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C6692y c6692y = (C6692y) parcelable;
        super.onRestoreInstanceState(c6692y.f23778a);
        setError(c6692y.f29235c);
        if (c6692y.f29236d) {
            post(new RunnableC0209u(24, this));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i11) {
        super.onRtlPropertiesChanged(i11);
        boolean z9 = i11 == 1;
        if (z9 != this.f7264I2) {
            InterfaceC5372d interfaceC5372d = this.f7263H2.f24968e;
            RectF rectF = this.f7278T2;
            float fMo12868a = interfaceC5372d.mo12868a(rectF);
            float fMo12868a2 = this.f7263H2.f24969f.mo12868a(rectF);
            float fMo12868a3 = this.f7263H2.f24971h.mo12868a(rectF);
            float fMo12868a4 = this.f7263H2.f24970g.mo12868a(rectF);
            C5381m c5381m = this.f7263H2;
            AbstractC11197n1 abstractC11197n1 = c5381m.f24964a;
            AbstractC11197n1 abstractC11197n2 = c5381m.f24965b;
            AbstractC11197n1 abstractC11197n3 = c5381m.f24967d;
            AbstractC11197n1 abstractC11197n4 = c5381m.f24966c;
            C5374f c5374f = new C5374f(0);
            C5374f c5374f2 = new C5374f(0);
            C5374f c5374f3 = new C5374f(0);
            C5374f c5374f4 = new C5374f(0);
            C5369a c5369a = new C5369a(fMo12868a2);
            C5369a c5369a2 = new C5369a(fMo12868a);
            C5369a c5369a3 = new C5369a(fMo12868a4);
            C5369a c5369a4 = new C5369a(fMo12868a3);
            C5381m c5381m2 = new C5381m();
            c5381m2.f24964a = abstractC11197n2;
            c5381m2.f24965b = abstractC11197n1;
            c5381m2.f24966c = abstractC11197n3;
            c5381m2.f24967d = abstractC11197n4;
            c5381m2.f24968e = c5369a;
            c5381m2.f24969f = c5369a2;
            c5381m2.f24970g = c5369a4;
            c5381m2.f24971h = c5369a3;
            c5381m2.f24972i = c5374f;
            c5381m2.f24973j = c5374f2;
            c5381m2.f24974k = c5374f3;
            c5381m2.f24975l = c5374f4;
            this.f7264I2 = z9;
            setShapeAppearanceModel(c5381m2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C6692y c6692y = new C6692y(super.onSaveInstanceState());
        if (m3778o()) {
            c6692y.f29235c = getError();
        }
        C6679l c6679l = this.f7290c;
        c6692y.f29236d = c6679l.f29148L != 0 && c6679l.f29168s.f7090e;
        return c6692y;
    }

    /* JADX INFO: renamed from: p */
    public final void m3779p(Editable editable) {
        String str;
        ((C4193a) this.f7303j2).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z9 = this.f7301i2;
        int i11 = this.f7299h2;
        String string = null;
        if (i11 == -1) {
            this.f7305k2.setText(String.valueOf(length));
            this.f7305k2.setContentDescription(null);
            this.f7301i2 = false;
        } else {
            this.f7301i2 = length > i11;
            Context context = getContext();
            this.f7305k2.setContentDescription(context.getString(this.f7301i2 ? com.samsung.android.app.smartcapture.R.string.character_counter_overflowed_content_description : com.samsung.android.app.smartcapture.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.f7299h2)));
            if (z9 != this.f7301i2) {
                m3780q();
            }
            String str2 = C0994b.f4137b;
            C0994b c0994b = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? C0994b.f4140e : C0994b.f4139d;
            AppCompatTextView appCompatTextView = this.f7305k2;
            String string2 = getContext().getString(com.samsung.android.app.smartcapture.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.f7299h2));
            c0994b.getClass();
            C0998f c0998f = AbstractC0999g.f4152c;
            if (string2 != null) {
                String str3 = C0994b.f4138c;
                String str4 = C0994b.f4137b;
                boolean z11 = c0994b.f4141a;
                boolean zM2563q = c0998f.m2563q(string2, string2.length());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                boolean zM2563q2 = (zM2563q ? AbstractC0999g.f4151b : AbstractC0999g.f4150a).m2563q(string2, string2.length());
                if (z11 || !(zM2563q2 || C0994b.m2540a(string2) == 1)) {
                    str = (!z11 || (zM2563q2 && C0994b.m2540a(string2) != -1)) ? "" : str3;
                } else {
                    str = str4;
                }
                spannableStringBuilder.append((CharSequence) str);
                if (zM2563q != z11) {
                    spannableStringBuilder.append(zM2563q ? (char) 8235 : (char) 8234);
                    spannableStringBuilder.append((CharSequence) string2);
                    spannableStringBuilder.append((char) 8236);
                } else {
                    spannableStringBuilder.append((CharSequence) string2);
                }
                boolean zM2563q3 = (zM2563q ? AbstractC0999g.f4151b : AbstractC0999g.f4150a).m2563q(string2, string2.length());
                if (!z11 && (zM2563q3 || C0994b.m2541b(string2) == 1)) {
                    str3 = str4;
                } else if (!z11 || (zM2563q3 && C0994b.m2541b(string2) != -1)) {
                    str3 = "";
                }
                spannableStringBuilder.append((CharSequence) str3);
                string = spannableStringBuilder.toString();
            }
            appCompatTextView.setText(string);
        }
        if (this.f7294e == null || z9 == this.f7301i2) {
            return;
        }
        m3786w(false, false);
        m3789z();
        m3783t();
    }

    /* JADX INFO: renamed from: q */
    public final void m3780q() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.f7305k2;
        if (appCompatTextView != null) {
            m3777n(appCompatTextView, this.f7301i2 ? this.f7307l2 : this.f7309m2);
            if (!this.f7301i2 && (colorStateList2 = this.f7326u2) != null) {
                this.f7305k2.setTextColor(colorStateList2);
            }
            if (!this.f7301i2 || (colorStateList = this.f7328v2) == null) {
                return;
            }
            this.f7305k2.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m3781r() {
        ColorStateList colorStateList;
        ColorStateList colorStateListM21167b = this.f7329w2;
        if (colorStateListM21167b == null) {
            colorStateListM21167b = AbstractC11845q.m21167b(getContext(), com.samsung.android.app.smartcapture.R.attr.colorControlActivated);
        }
        EditText editText = this.f7294e;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = this.f7294e.getTextCursorDrawable().mutate();
        if ((m3778o() || (this.f7305k2 != null && this.f7301i2)) && (colorStateList = this.f7330x2) != null) {
            colorStateListM21167b = colorStateList;
        }
        drawableMutate.setTintList(colorStateListM21167b);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX INFO: renamed from: s */
    public final boolean m3782s() {
        boolean z9;
        if (this.f7294e == null) {
            return false;
        }
        CheckableImageButton checkableImageButton = null;
        boolean z11 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            C6687t c6687t = this.f7288b;
            if (c6687t.getMeasuredWidth() > 0) {
                int measuredWidth = c6687t.getMeasuredWidth() - this.f7294e.getPaddingLeft();
                if (this.f7281V2 == null || this.f7282W2 != measuredWidth) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    this.f7281V2 = colorDrawable;
                    this.f7282W2 = measuredWidth;
                    colorDrawable.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] compoundDrawablesRelative = this.f7294e.getCompoundDrawablesRelative();
                Drawable drawable = compoundDrawablesRelative[0];
                ColorDrawable colorDrawable2 = this.f7281V2;
                if (drawable != colorDrawable2) {
                    this.f7294e.setCompoundDrawablesRelative(colorDrawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                    z9 = true;
                } else {
                    z9 = false;
                }
            } else if (this.f7281V2 != null) {
                Drawable[] compoundDrawablesRelative2 = this.f7294e.getCompoundDrawablesRelative();
                this.f7294e.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.f7281V2 = null;
                z9 = true;
            } else {
                z9 = false;
            }
        } else if (this.f7281V2 != null) {
            Drawable[] compoundDrawablesRelative3 = this.f7294e.getCompoundDrawablesRelative();
            this.f7294e.setCompoundDrawablesRelative(null, compoundDrawablesRelative3[1], compoundDrawablesRelative3[2], compoundDrawablesRelative3[3]);
            this.f7281V2 = null;
            z9 = true;
        } else {
            z9 = false;
        }
        C6679l c6679l = this.f7290c;
        if ((c6679l.m14787d() || ((c6679l.f29148L != 0 && c6679l.m14786c()) || c6679l.f29161k2 != null)) && c6679l.getMeasuredWidth() > 0) {
            int measuredWidth2 = c6679l.f29162l2.getMeasuredWidth() - this.f7294e.getPaddingRight();
            if (c6679l.m14787d()) {
                checkableImageButton = c6679l.f29154c;
            } else if (c6679l.f29148L != 0 && c6679l.m14786c()) {
                checkableImageButton = c6679l.f29168s;
            }
            if (checkableImageButton != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative4 = this.f7294e.getCompoundDrawablesRelative();
            ColorDrawable colorDrawable3 = this.f7284Y2;
            if (colorDrawable3 != null && this.f7285Z2 != measuredWidth2) {
                this.f7285Z2 = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                this.f7294e.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f7284Y2, compoundDrawablesRelative4[3]);
                return true;
            }
            if (colorDrawable3 == null) {
                ColorDrawable colorDrawable4 = new ColorDrawable();
                this.f7284Y2 = colorDrawable4;
                this.f7285Z2 = measuredWidth2;
                colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable2 = compoundDrawablesRelative4[2];
            ColorDrawable colorDrawable5 = this.f7284Y2;
            if (drawable2 != colorDrawable5) {
                this.f7287a3 = drawable2;
                this.f7294e.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], colorDrawable5, compoundDrawablesRelative4[3]);
                return true;
            }
        } else if (this.f7284Y2 != null) {
            Drawable[] compoundDrawablesRelative5 = this.f7294e.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative5[2] == this.f7284Y2) {
                this.f7294e.setCompoundDrawablesRelative(compoundDrawablesRelative5[0], compoundDrawablesRelative5[1], this.f7287a3, compoundDrawablesRelative5[3]);
            } else {
                z11 = z9;
            }
            this.f7284Y2 = null;
            return z11;
        }
        return z9;
    }

    public void setBoxBackgroundColor(int i11) {
        if (this.f7275Q2 != i11) {
            this.f7275Q2 = i11;
            this.f7300h3 = i11;
            this.f7304j3 = i11;
            this.f7306k3 = i11;
            m3767c();
        }
    }

    public void setBoxBackgroundColorResource(int i11) {
        setBoxBackgroundColor(getContext().getColor(i11));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f7300h3 = defaultColor;
        this.f7275Q2 = defaultColor;
        this.f7302i3 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f7304j3 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f7306k3 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m3767c();
    }

    public void setBoxBackgroundMode(int i11) {
        if (i11 == this.f7266K2) {
            return;
        }
        this.f7266K2 = i11;
        if (this.f7294e != null) {
            m3775k();
        }
    }

    public void setBoxCollapsedPaddingTop(int i11) {
        this.f7268L2 = i11;
    }

    public void setBoxCornerFamily(int i11) {
        C5380l c5380lM12898f = this.f7263H2.m12898f();
        InterfaceC5372d interfaceC5372d = this.f7263H2.f24968e;
        c5380lM12898f.f24952a = AbstractC11216o1.m20512a(i11);
        c5380lM12898f.f24956e = interfaceC5372d;
        InterfaceC5372d interfaceC5372d2 = this.f7263H2.f24969f;
        c5380lM12898f.f24953b = AbstractC11216o1.m20512a(i11);
        c5380lM12898f.f24957f = interfaceC5372d2;
        InterfaceC5372d interfaceC5372d3 = this.f7263H2.f24971h;
        c5380lM12898f.f24955d = AbstractC11216o1.m20512a(i11);
        c5380lM12898f.f24959h = interfaceC5372d3;
        InterfaceC5372d interfaceC5372d4 = this.f7263H2.f24970g;
        c5380lM12898f.f24954c = AbstractC11216o1.m20512a(i11);
        c5380lM12898f.f24958g = interfaceC5372d4;
        this.f7263H2 = c5380lM12898f.m12889a();
        m3767c();
    }

    public void setBoxStrokeColor(int i11) {
        if (this.f7297f3 != i11) {
            this.f7297f3 = i11;
            m3789z();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f7293d3 = colorStateList.getDefaultColor();
            this.f7308l3 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f7295e3 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f7297f3 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f7297f3 != colorStateList.getDefaultColor()) {
            this.f7297f3 = colorStateList.getDefaultColor();
        }
        m3789z();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f7298g3 != colorStateList) {
            this.f7298g3 = colorStateList;
            m3789z();
        }
    }

    public void setBoxStrokeWidth(int i11) {
        this.f7271N2 = i11;
        m3789z();
    }

    public void setBoxStrokeWidthFocused(int i11) {
        this.f7272O2 = i11;
        m3789z();
    }

    public void setBoxStrokeWidthFocusedResource(int i11) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i11));
    }

    public void setBoxStrokeWidthResource(int i11) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i11));
    }

    public void setCounterEnabled(boolean z9) {
        if (this.f7280V1 != z9) {
            C6682o c6682o = this.f7274Q;
            if (z9) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f7305k2 = appCompatTextView;
                appCompatTextView.setId(com.samsung.android.app.smartcapture.R.id.textinput_counter);
                Typeface typeface = this.f7279U2;
                if (typeface != null) {
                    this.f7305k2.setTypeface(typeface);
                }
                this.f7305k2.setMaxLines(1);
                c6682o.m14800a(this.f7305k2, 2);
                ((ViewGroup.MarginLayoutParams) this.f7305k2.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.mtrl_textinput_counter_margin_start));
                m3780q();
                if (this.f7305k2 != null) {
                    EditText editText = this.f7294e;
                    m3779p(editText != null ? editText.getText() : null);
                }
            } else {
                c6682o.m14806g(this.f7305k2, 2);
                this.f7305k2 = null;
            }
            this.f7280V1 = z9;
        }
    }

    public void setCounterMaxLength(int i11) {
        if (this.f7299h2 != i11) {
            if (i11 > 0) {
                this.f7299h2 = i11;
            } else {
                this.f7299h2 = -1;
            }
            if (!this.f7280V1 || this.f7305k2 == null) {
                return;
            }
            EditText editText = this.f7294e;
            m3779p(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i11) {
        if (this.f7307l2 != i11) {
            this.f7307l2 = i11;
            m3780q();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f7328v2 != colorStateList) {
            this.f7328v2 = colorStateList;
            m3780q();
        }
    }

    public void setCounterTextAppearance(int i11) {
        if (this.f7309m2 != i11) {
            this.f7309m2 = i11;
            m3780q();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f7326u2 != colorStateList) {
            this.f7326u2 = colorStateList;
            m3780q();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f7329w2 != colorStateList) {
            this.f7329w2 = colorStateList;
            m3781r();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f7330x2 != colorStateList) {
            this.f7330x2 = colorStateList;
            if (m3778o() || (this.f7305k2 != null && this.f7301i2)) {
                m3781r();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f7289b3 = colorStateList;
        this.f7291c3 = colorStateList;
        if (this.f7294e != null) {
            m3786w(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z9) {
        m3764m(this, z9);
        super.setEnabled(z9);
    }

    public void setEndIconActivated(boolean z9) {
        this.f7290c.f29168s.setActivated(z9);
    }

    public void setEndIconCheckable(boolean z9) {
        this.f7290c.f29168s.setCheckable(z9);
    }

    public void setEndIconContentDescription(int i11) {
        C6679l c6679l = this.f7290c;
        CharSequence text = i11 != 0 ? c6679l.getResources().getText(i11) : null;
        CheckableImageButton checkableImageButton = c6679l.f29168s;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i11) {
        C6679l c6679l = this.f7290c;
        Drawable drawableM20516a = i11 != 0 ? AbstractC11227oc.m20516a(c6679l.getContext(), i11) : null;
        TextInputLayout textInputLayout = c6679l.f29152a;
        CheckableImageButton checkableImageButton = c6679l.f29168s;
        checkableImageButton.setImageDrawable(drawableM20516a);
        if (drawableM20516a != null) {
            AbstractC11340ud.m20583a(textInputLayout, checkableImageButton, c6679l.f29150Q, c6679l.f29151V1);
            AbstractC11340ud.m20585c(textInputLayout, checkableImageButton, c6679l.f29150Q);
        }
    }

    public void setEndIconMinSize(int i11) {
        C6679l c6679l = this.f7290c;
        if (i11 < 0) {
            c6679l.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i11 != c6679l.f29158h2) {
            c6679l.f29158h2 = i11;
            CheckableImageButton checkableImageButton = c6679l.f29168s;
            checkableImageButton.setMinimumWidth(i11);
            checkableImageButton.setMinimumHeight(i11);
            CheckableImageButton checkableImageButton2 = c6679l.f29154c;
            checkableImageButton2.setMinimumWidth(i11);
            checkableImageButton2.setMinimumHeight(i11);
        }
    }

    public void setEndIconMode(int i11) {
        this.f7290c.m14789f(i11);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        C6679l c6679l = this.f7290c;
        CheckableImageButton checkableImageButton = c6679l.f29168s;
        View.OnLongClickListener onLongClickListener = c6679l.f29160j2;
        checkableImageButton.setOnClickListener(onClickListener);
        AbstractC11340ud.m20586d(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        C6679l c6679l = this.f7290c;
        c6679l.f29160j2 = onLongClickListener;
        CheckableImageButton checkableImageButton = c6679l.f29168s;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        AbstractC11340ud.m20586d(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        C6679l c6679l = this.f7290c;
        c6679l.f29159i2 = scaleType;
        c6679l.f29168s.setScaleType(scaleType);
        c6679l.f29154c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        C6679l c6679l = this.f7290c;
        if (c6679l.f29150Q != colorStateList) {
            c6679l.f29150Q = colorStateList;
            AbstractC11340ud.m20583a(c6679l.f29152a, c6679l.f29168s, colorStateList, c6679l.f29151V1);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        C6679l c6679l = this.f7290c;
        if (c6679l.f29151V1 != mode) {
            c6679l.f29151V1 = mode;
            AbstractC11340ud.m20583a(c6679l.f29152a, c6679l.f29168s, c6679l.f29150Q, mode);
        }
    }

    public void setEndIconVisible(boolean z9) {
        this.f7290c.m14790g(z9);
    }

    public void setError(CharSequence charSequence) {
        C6682o c6682o = this.f7274Q;
        if (!c6682o.f29196q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            c6682o.m14805f();
            return;
        }
        c6682o.m14802c();
        c6682o.f29195p = charSequence;
        c6682o.f29197r.setText(charSequence);
        int i11 = c6682o.f29193n;
        if (i11 != 1) {
            c6682o.f29194o = 1;
        }
        c6682o.m14808i(i11, c6682o.f29194o, c6682o.m14807h(c6682o.f29197r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i11) {
        C6682o c6682o = this.f7274Q;
        c6682o.f29199t = i11;
        AppCompatTextView appCompatTextView = c6682o.f29197r;
        if (appCompatTextView != null) {
            appCompatTextView.setAccessibilityLiveRegion(i11);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        C6682o c6682o = this.f7274Q;
        c6682o.f29198s = charSequence;
        AppCompatTextView appCompatTextView = c6682o.f29197r;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z9) {
        C6682o c6682o = this.f7274Q;
        TextInputLayout textInputLayout = c6682o.f29187h;
        if (c6682o.f29196q == z9) {
            return;
        }
        c6682o.m14802c();
        if (z9) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(c6682o.f29186g);
            c6682o.f29197r = appCompatTextView;
            appCompatTextView.setId(com.samsung.android.app.smartcapture.R.id.textinput_error);
            c6682o.f29197r.setTextAlignment(5);
            Typeface typeface = c6682o.f29179B;
            if (typeface != null) {
                c6682o.f29197r.setTypeface(typeface);
            }
            int i11 = c6682o.f29200u;
            c6682o.f29200u = i11;
            AppCompatTextView appCompatTextView2 = c6682o.f29197r;
            if (appCompatTextView2 != null) {
                c6682o.f29187h.m3777n(appCompatTextView2, i11);
            }
            ColorStateList colorStateList = c6682o.f29201v;
            c6682o.f29201v = colorStateList;
            AppCompatTextView appCompatTextView3 = c6682o.f29197r;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            CharSequence charSequence = c6682o.f29198s;
            c6682o.f29198s = charSequence;
            AppCompatTextView appCompatTextView4 = c6682o.f29197r;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setContentDescription(charSequence);
            }
            int i12 = c6682o.f29199t;
            c6682o.f29199t = i12;
            AppCompatTextView appCompatTextView5 = c6682o.f29197r;
            if (appCompatTextView5 != null) {
                appCompatTextView5.setAccessibilityLiveRegion(i12);
            }
            c6682o.f29197r.setVisibility(4);
            c6682o.m14800a(c6682o.f29197r, 0);
        } else {
            c6682o.m14805f();
            c6682o.m14806g(c6682o.f29197r, 0);
            c6682o.f29197r = null;
            textInputLayout.m3783t();
            textInputLayout.m3789z();
        }
        c6682o.f29196q = z9;
    }

    public void setErrorIconDrawable(int i11) {
        C6679l c6679l = this.f7290c;
        c6679l.m14791h(i11 != 0 ? AbstractC11227oc.m20516a(c6679l.getContext(), i11) : null);
        AbstractC11340ud.m20585c(c6679l.f29152a, c6679l.f29154c, c6679l.f29155d);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        C6679l c6679l = this.f7290c;
        CheckableImageButton checkableImageButton = c6679l.f29154c;
        View.OnLongClickListener onLongClickListener = c6679l.f29157f;
        checkableImageButton.setOnClickListener(onClickListener);
        AbstractC11340ud.m20586d(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        C6679l c6679l = this.f7290c;
        c6679l.f29157f = onLongClickListener;
        CheckableImageButton checkableImageButton = c6679l.f29154c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        AbstractC11340ud.m20586d(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        C6679l c6679l = this.f7290c;
        if (c6679l.f29155d != colorStateList) {
            c6679l.f29155d = colorStateList;
            AbstractC11340ud.m20583a(c6679l.f29152a, c6679l.f29154c, colorStateList, c6679l.f29156e);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        C6679l c6679l = this.f7290c;
        if (c6679l.f29156e != mode) {
            c6679l.f29156e = mode;
            AbstractC11340ud.m20583a(c6679l.f29152a, c6679l.f29154c, c6679l.f29155d, mode);
        }
    }

    public void setErrorTextAppearance(int i11) {
        C6682o c6682o = this.f7274Q;
        c6682o.f29200u = i11;
        AppCompatTextView appCompatTextView = c6682o.f29197r;
        if (appCompatTextView != null) {
            c6682o.f29187h.m3777n(appCompatTextView, i11);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        C6682o c6682o = this.f7274Q;
        c6682o.f29201v = colorStateList;
        AppCompatTextView appCompatTextView = c6682o.f29197r;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z9) {
        if (this.f7316p3 != z9) {
            this.f7316p3 = z9;
            m3786w(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        C6682o c6682o = this.f7274Q;
        if (zIsEmpty) {
            if (c6682o.f29203x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!c6682o.f29203x) {
            setHelperTextEnabled(true);
        }
        c6682o.m14802c();
        c6682o.f29202w = charSequence;
        c6682o.f29204y.setText(charSequence);
        int i11 = c6682o.f29193n;
        if (i11 != 2) {
            c6682o.f29194o = 2;
        }
        c6682o.m14808i(i11, c6682o.f29194o, c6682o.m14807h(c6682o.f29204y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        C6682o c6682o = this.f7274Q;
        c6682o.f29178A = colorStateList;
        AppCompatTextView appCompatTextView = c6682o.f29204y;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z9) {
        C6682o c6682o = this.f7274Q;
        TextInputLayout textInputLayout = c6682o.f29187h;
        if (c6682o.f29203x == z9) {
            return;
        }
        c6682o.m14802c();
        int i11 = 1;
        if (z9) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(c6682o.f29186g);
            c6682o.f29204y = appCompatTextView;
            appCompatTextView.setId(com.samsung.android.app.smartcapture.R.id.textinput_helper_text);
            c6682o.f29204y.setTextAlignment(5);
            Typeface typeface = c6682o.f29179B;
            if (typeface != null) {
                c6682o.f29204y.setTypeface(typeface);
            }
            c6682o.f29204y.setVisibility(4);
            c6682o.f29204y.setAccessibilityLiveRegion(1);
            int i12 = c6682o.f29205z;
            c6682o.f29205z = i12;
            AppCompatTextView appCompatTextView2 = c6682o.f29204y;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setTextAppearance(i12);
            }
            ColorStateList colorStateList = c6682o.f29178A;
            c6682o.f29178A = colorStateList;
            AppCompatTextView appCompatTextView3 = c6682o.f29204y;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            c6682o.m14800a(c6682o.f29204y, 1);
            c6682o.f29204y.setAccessibilityDelegate(new C6614w(i11, c6682o));
        } else {
            c6682o.m14802c();
            int i13 = c6682o.f29193n;
            if (i13 == 2) {
                c6682o.f29194o = 0;
            }
            c6682o.m14808i(i13, c6682o.f29194o, c6682o.m14807h(c6682o.f29204y, ""));
            c6682o.m14806g(c6682o.f29204y, 1);
            c6682o.f29204y = null;
            textInputLayout.m3783t();
            textInputLayout.m3789z();
        }
        c6682o.f29203x = z9;
    }

    public void setHelperTextTextAppearance(int i11) {
        C6682o c6682o = this.f7274Q;
        c6682o.f29205z = i11;
        AppCompatTextView appCompatTextView = c6682o.f29204y;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i11);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.f7331y2) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(SpenSettingSelectionInfo.FIND_TYPE_TABLE);
        }
    }

    public void setHintAnimationEnabled(boolean z9) {
        this.f7318q3 = z9;
    }

    public void setHintEnabled(boolean z9) {
        if (z9 != this.f7331y2) {
            this.f7331y2 = z9;
            if (z9) {
                CharSequence hint = this.f7294e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f7332z2)) {
                        setHint(hint);
                    }
                    this.f7294e.setHint((CharSequence) null);
                }
                this.f7255A2 = true;
            } else {
                this.f7255A2 = false;
                if (!TextUtils.isEmpty(this.f7332z2) && TextUtils.isEmpty(this.f7294e.getHint())) {
                    this.f7294e.setHint(this.f7332z2);
                }
                setHintInternal(null);
            }
            if (this.f7294e != null) {
                m3785v();
            }
        }
    }

    public void setHintMaxLines(int i11) {
        C8930b c8930b = this.f7314o3;
        if (i11 != c8930b.f37187n0) {
            c8930b.f37187n0 = i11;
            c8930b.m18212l(false);
        }
        c8930b.m18221v(i11);
        requestLayout();
    }

    public void setHintTextAppearance(int i11) {
        C8930b c8930b = this.f7314o3;
        c8930b.m18216q(i11);
        this.f7291c3 = c8930b.f37186n;
        if (this.f7294e != null) {
            m3786w(false, false);
            m3785v();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f7291c3 != colorStateList) {
            if (this.f7289b3 == null) {
                this.f7314o3.m18217r(colorStateList);
            }
            this.f7291c3 = colorStateList;
            if (this.f7294e != null) {
                m3786w(false, false);
            }
        }
    }

    public void setLengthCounter(InterfaceC6691x interfaceC6691x) {
        this.f7303j2 = interfaceC6691x;
    }

    public void setMaxEms(int i11) {
        this.f7262H = i11;
        EditText editText = this.f7294e;
        if (editText == null || i11 == -1) {
            return;
        }
        editText.setMaxEms(i11);
    }

    public void setMaxWidth(int i11) {
        this.f7269M = i11;
        EditText editText = this.f7294e;
        if (editText == null || i11 == -1) {
            return;
        }
        editText.setMaxWidth(i11);
    }

    public void setMaxWidthResource(int i11) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i11));
    }

    public void setMinEms(int i11) {
        this.f7321s = i11;
        EditText editText = this.f7294e;
        if (editText == null || i11 == -1) {
            return;
        }
        editText.setMinEms(i11);
    }

    public void setMinWidth(int i11) {
        this.f7267L = i11;
        EditText editText = this.f7294e;
        if (editText == null || i11 == -1) {
            return;
        }
        editText.setMinWidth(i11);
    }

    public void setMinWidthResource(int i11) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i11));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i11) {
        C6679l c6679l = this.f7290c;
        c6679l.f29168s.setContentDescription(i11 != 0 ? c6679l.getResources().getText(i11) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i11) {
        C6679l c6679l = this.f7290c;
        c6679l.f29168s.setImageDrawable(i11 != 0 ? AbstractC11227oc.m20516a(c6679l.getContext(), i11) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z9) {
        C6679l c6679l = this.f7290c;
        if (z9 && c6679l.f29148L != 1) {
            c6679l.m14789f(1);
        } else if (z9) {
            c6679l.getClass();
        } else {
            c6679l.m14789f(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        C6679l c6679l = this.f7290c;
        c6679l.f29150Q = colorStateList;
        AbstractC11340ud.m20583a(c6679l.f29152a, c6679l.f29168s, colorStateList, c6679l.f29151V1);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        C6679l c6679l = this.f7290c;
        c6679l.f29151V1 = mode;
        AbstractC11340ud.m20583a(c6679l.f29152a, c6679l.f29168s, c6679l.f29150Q, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f7315p2 == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f7315p2 = appCompatTextView;
            appCompatTextView.setId(com.samsung.android.app.smartcapture.R.id.textinput_placeholder);
            this.f7315p2.setImportantForAccessibility(1);
            this.f7315p2.setAccessibilityLiveRegion(1);
            C6634h c6634hM3770f = m3770f();
            this.f7322s2 = c6634hM3770f;
            c6634hM3770f.f29013b = 67L;
            this.f7324t2 = m3770f();
            setPlaceholderTextAppearance(this.f7319r2);
            setPlaceholderTextColor(this.f7317q2);
            AbstractC3898n0.m11322h(this.f7315p2, new C6689v());
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f7313o2) {
                setPlaceholderTextEnabled(true);
            }
            this.f7311n2 = charSequence;
        }
        EditText editText = this.f7294e;
        m3787x(editText == null ? null : editText.getText());
    }

    public void setPlaceholderTextAppearance(int i11) {
        this.f7319r2 = i11;
        AppCompatTextView appCompatTextView = this.f7315p2;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i11);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f7317q2 != colorStateList) {
            this.f7317q2 = colorStateList;
            AppCompatTextView appCompatTextView = this.f7315p2;
            if (appCompatTextView == null || colorStateList == null) {
                return;
            }
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        C6687t c6687t = this.f7288b;
        c6687t.getClass();
        c6687t.f29226c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        c6687t.f29225b.setText(charSequence);
        c6687t.m14817e();
    }

    public void setPrefixTextAppearance(int i11) {
        this.f7288b.f29225b.setTextAppearance(i11);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f7288b.f29225b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(C5381m c5381m) {
        C5377i c5377i = this.f7256B2;
        if (c5377i == null || c5377i.f24931b.f24903a == c5381m) {
            return;
        }
        this.f7263H2 = c5381m;
        m3767c();
    }

    public void setStartIconCheckable(boolean z9) {
        this.f7288b.f29227d.setCheckable(z9);
    }

    public void setStartIconContentDescription(int i11) {
        setStartIconContentDescription(i11 != 0 ? getResources().getText(i11) : null);
    }

    public void setStartIconDrawable(int i11) {
        setStartIconDrawable(i11 != 0 ? AbstractC11227oc.m20516a(getContext(), i11) : null);
    }

    public void setStartIconMinSize(int i11) {
        C6687t c6687t = this.f7288b;
        if (i11 < 0) {
            c6687t.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i11 != c6687t.f29230s) {
            c6687t.f29230s = i11;
            CheckableImageButton checkableImageButton = c6687t.f29227d;
            checkableImageButton.setMinimumWidth(i11);
            checkableImageButton.setMinimumHeight(i11);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        C6687t c6687t = this.f7288b;
        CheckableImageButton checkableImageButton = c6687t.f29227d;
        View.OnLongClickListener onLongClickListener = c6687t.f29222L;
        checkableImageButton.setOnClickListener(onClickListener);
        AbstractC11340ud.m20586d(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        C6687t c6687t = this.f7288b;
        c6687t.f29222L = onLongClickListener;
        CheckableImageButton checkableImageButton = c6687t.f29227d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        AbstractC11340ud.m20586d(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        C6687t c6687t = this.f7288b;
        c6687t.f29221H = scaleType;
        c6687t.f29227d.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        C6687t c6687t = this.f7288b;
        if (c6687t.f29228e != colorStateList) {
            c6687t.f29228e = colorStateList;
            AbstractC11340ud.m20583a(c6687t.f29224a, c6687t.f29227d, colorStateList, c6687t.f29229f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        C6687t c6687t = this.f7288b;
        if (c6687t.f29229f != mode) {
            c6687t.f29229f = mode;
            AbstractC11340ud.m20583a(c6687t.f29224a, c6687t.f29227d, c6687t.f29228e, mode);
        }
    }

    public void setStartIconVisible(boolean z9) {
        this.f7288b.m14815c(z9);
    }

    public void setSuffixText(CharSequence charSequence) {
        C6679l c6679l = this.f7290c;
        c6679l.getClass();
        c6679l.f29161k2 = TextUtils.isEmpty(charSequence) ? null : charSequence;
        c6679l.f29162l2.setText(charSequence);
        c6679l.m14796m();
    }

    public void setSuffixTextAppearance(int i11) {
        this.f7290c.f29162l2.setTextAppearance(i11);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f7290c.f29162l2.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(C6690w c6690w) {
        EditText editText = this.f7294e;
        if (editText != null) {
            AbstractC3898n0.m11322h(editText, c6690w);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f7279U2) {
            this.f7279U2 = typeface;
            C8930b c8930b = this.f7314o3;
            boolean zM18219t = c8930b.m18219t(typeface);
            boolean zM18225z = c8930b.m18225z(typeface);
            if (zM18219t || zM18225z) {
                c8930b.m18212l(false);
            }
            C6682o c6682o = this.f7274Q;
            if (typeface != c6682o.f29179B) {
                c6682o.f29179B = typeface;
                AppCompatTextView appCompatTextView = c6682o.f29197r;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = c6682o.f29204y;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.f7305k2;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m3783t() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        PorterDuffColorFilter porterDuffColorFilterM19800e;
        PorterDuffColorFilter porterDuffColorFilterM19800e2;
        EditText editText = this.f7294e;
        if (editText == null || this.f7266K2 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        Rect rect = AbstractC10518e1.f42044a;
        Drawable drawableMutate = background.mutate();
        if (m3778o()) {
            int errorCurrentTextColors = getErrorCurrentTextColors();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            C10596u c10596u = C10596u.f42336b;
            synchronized (C10596u.class) {
                porterDuffColorFilterM19800e2 = C10513d2.m19800e(errorCurrentTextColors, mode);
            }
            drawableMutate.setColorFilter(porterDuffColorFilterM19800e2);
            return;
        }
        if (!this.f7301i2 || (appCompatTextView = this.f7305k2) == null) {
            drawableMutate.clearColorFilter();
            this.f7294e.refreshDrawableState();
            return;
        }
        int currentTextColor = appCompatTextView.getCurrentTextColor();
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        C10596u c10596u2 = C10596u.f42336b;
        synchronized (C10596u.class) {
            porterDuffColorFilterM19800e = C10513d2.m19800e(currentTextColor, mode2);
        }
        drawableMutate.setColorFilter(porterDuffColorFilterM19800e);
    }

    /* JADX INFO: renamed from: u */
    public final void m3784u() {
        EditText editText = this.f7294e;
        if (editText == null || this.f7256B2 == null) {
            return;
        }
        if ((this.f7259E2 || editText.getBackground() == null) && this.f7266K2 != 0) {
            this.f7294e.setBackground(getEditTextBoxBackground());
            this.f7259E2 = true;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m3785v() {
        if (this.f7266K2 != 1) {
            FrameLayout frameLayout = this.f7286a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iM3769e = m3769e();
            if (iM3769e != layoutParams.topMargin) {
                layoutParams.topMargin = iM3769e;
                frameLayout.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m3786w(boolean z9, boolean z11) {
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f7294e;
        boolean z12 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f7294e;
        boolean z13 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f7289b3;
        C8930b c8930b = this.f7314o3;
        if (colorStateList2 != null) {
            c8930b.m18213n(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f7289b3;
            c8930b.m18213n(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f7308l3) : this.f7308l3));
        } else if (m3778o()) {
            AppCompatTextView appCompatTextView2 = this.f7274Q.f29197r;
            c8930b.m18213n(appCompatTextView2 != null ? appCompatTextView2.getTextColors() : null);
        } else if (this.f7301i2 && (appCompatTextView = this.f7305k2) != null) {
            c8930b.m18213n(appCompatTextView.getTextColors());
        } else if (z13 && (colorStateList = this.f7291c3) != null) {
            c8930b.m18217r(colorStateList);
        }
        C6679l c6679l = this.f7290c;
        C6687t c6687t = this.f7288b;
        if (z12 || !this.f7316p3 || (isEnabled() && z13)) {
            if (z11 || this.f7312n3) {
                ValueAnimator valueAnimator = this.f7320r3;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f7320r3.cancel();
                }
                if (z9 && this.f7318q3) {
                    m3766b(1.0f);
                } else {
                    c8930b.m18200A(1.0f);
                }
                this.f7312n3 = false;
                if (m3771g()) {
                    m3776l();
                }
                EditText editText3 = this.f7294e;
                m3787x(editText3 != null ? editText3.getText() : null);
                c6687t.f29223M = false;
                c6687t.m14817e();
                c6679l.f29163m2 = false;
                c6679l.m14796m();
                return;
            }
            return;
        }
        if (z11 || !this.f7312n3) {
            ValueAnimator valueAnimator2 = this.f7320r3;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f7320r3.cancel();
            }
            if (z9 && this.f7318q3) {
                m3766b(0.0f);
            } else {
                c8930b.m18200A(0.0f);
            }
            if (m3771g() && !((C6674g) this.f7256B2).f29129w2.f29127r.isEmpty() && m3771g()) {
                ((C6674g) this.f7256B2).m14775p(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.f7312n3 = true;
            AppCompatTextView appCompatTextView3 = this.f7315p2;
            if (appCompatTextView3 != null && this.f7313o2) {
                appCompatTextView3.setText((CharSequence) null);
                AbstractC6655y.m14740a(this.f7286a, this.f7324t2);
                this.f7315p2.setVisibility(4);
            }
            c6687t.f29223M = true;
            c6687t.m14817e();
            c6679l.f29163m2 = true;
            c6679l.m14796m();
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m3787x(Editable editable) {
        ((C4193a) this.f7303j2).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.f7286a;
        if (length != 0 || this.f7312n3) {
            AppCompatTextView appCompatTextView = this.f7315p2;
            if (appCompatTextView == null || !this.f7313o2) {
                return;
            }
            appCompatTextView.setText((CharSequence) null);
            AbstractC6655y.m14740a(frameLayout, this.f7324t2);
            this.f7315p2.setVisibility(4);
            return;
        }
        if (this.f7315p2 == null || !this.f7313o2 || TextUtils.isEmpty(this.f7311n2)) {
            return;
        }
        this.f7315p2.setText(this.f7311n2);
        AbstractC6655y.m14740a(frameLayout, this.f7322s2);
        this.f7315p2.setVisibility(0);
        this.f7315p2.bringToFront();
    }

    /* JADX INFO: renamed from: y */
    public final void m3788y(boolean z9, boolean z11) {
        int defaultColor = this.f7298g3.getDefaultColor();
        int colorForState = this.f7298g3.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f7298g3.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z9) {
            this.f7273P2 = colorForState2;
        } else if (z11) {
            this.f7273P2 = colorForState;
        } else {
            this.f7273P2 = defaultColor;
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m3789z() {
        AppCompatTextView appCompatTextView;
        EditText editText;
        EditText editText2;
        if (this.f7256B2 == null || this.f7266K2 == 0) {
            return;
        }
        boolean z9 = false;
        boolean z11 = isFocused() || ((editText2 = this.f7294e) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f7294e) != null && editText.isHovered())) {
            z9 = true;
        }
        if (!isEnabled()) {
            this.f7273P2 = this.f7308l3;
        } else if (m3778o()) {
            if (this.f7298g3 != null) {
                m3788y(z11, z9);
            } else {
                this.f7273P2 = getErrorCurrentTextColors();
            }
        } else if (!this.f7301i2 || (appCompatTextView = this.f7305k2) == null) {
            if (z11) {
                this.f7273P2 = this.f7297f3;
            } else if (z9) {
                this.f7273P2 = this.f7295e3;
            } else {
                this.f7273P2 = this.f7293d3;
            }
        } else if (this.f7298g3 != null) {
            m3788y(z11, z9);
        } else {
            this.f7273P2 = appCompatTextView.getCurrentTextColor();
        }
        m3781r();
        C6679l c6679l = this.f7290c;
        TextInputLayout textInputLayout = c6679l.f29152a;
        CheckableImageButton checkableImageButton = c6679l.f29168s;
        TextInputLayout textInputLayout2 = c6679l.f29152a;
        c6679l.m14794k();
        AbstractC11340ud.m20585c(textInputLayout2, c6679l.f29154c, c6679l.f29155d);
        AbstractC11340ud.m20585c(textInputLayout2, checkableImageButton, c6679l.f29150Q);
        if (c6679l.m14784a() instanceof C6676i) {
            if (!textInputLayout.m3778o() || checkableImageButton.getDrawable() == null) {
                AbstractC11340ud.m20583a(textInputLayout, checkableImageButton, c6679l.f29150Q, c6679l.f29151V1);
            } else {
                Drawable drawableMutate = checkableImageButton.getDrawable().mutate();
                drawableMutate.setTint(textInputLayout.getErrorCurrentTextColors());
                checkableImageButton.setImageDrawable(drawableMutate);
            }
        }
        C6687t c6687t = this.f7288b;
        AbstractC11340ud.m20585c(c6687t.f29224a, c6687t.f29227d, c6687t.f29228e);
        if (this.f7266K2 == 2) {
            int i11 = this.f7270M2;
            if (z11 && isEnabled()) {
                this.f7270M2 = this.f7272O2;
            } else {
                this.f7270M2 = this.f7271N2;
            }
            if (this.f7270M2 != i11 && m3771g() && !this.f7312n3) {
                if (m3771g()) {
                    ((C6674g) this.f7256B2).m14775p(0.0f, 0.0f, 0.0f, 0.0f);
                }
                m3776l();
            }
        }
        if (this.f7266K2 == 1) {
            if (!isEnabled()) {
                this.f7275Q2 = this.f7302i3;
            } else if (z9 && !z11) {
                this.f7275Q2 = this.f7306k3;
            } else if (z11) {
                this.f7275Q2 = this.f7304j3;
            } else {
                this.f7275Q2 = this.f7300h3;
            }
        }
        m3767c();
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.samsung.android.app.smartcapture.R.attr.textInputStyle);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f7288b.f29227d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f7288b.m14814b(drawable);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet, int i11) {
        super(AbstractC7520a.m16047a(context, attributeSet, i11, com.samsung.android.app.smartcapture.R.style.Widget_Design_TextInputLayout), attributeSet, i11);
        this.f7321s = -1;
        this.f7262H = -1;
        this.f7267L = -1;
        this.f7269M = -1;
        this.f7274Q = new C6682o(this);
        this.f7303j2 = new C4193a(25);
        this.f7276R2 = new Rect();
        this.f7277S2 = new Rect();
        this.f7278T2 = new RectF();
        this.f7283X2 = new LinkedHashSet();
        C8930b c8930b = new C8930b(this);
        this.f7314o3 = c8930b;
        this.f7327u3 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f7286a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = AbstractC4220a.f21339a;
        c8930b.f37155V = linearInterpolator;
        c8930b.m18212l(false);
        c8930b.f37154U = linearInterpolator;
        c8930b.m18212l(false);
        c8930b.m18218s(8388659);
        AbstractC8939k.m18231a(context2, attributeSet, i11, com.samsung.android.app.smartcapture.R.style.Widget_Design_TextInputLayout);
        int[] iArr = AbstractC3985a.f20740y;
        AbstractC8939k.m18232b(context2, attributeSet, iArr, i11, com.samsung.android.app.smartcapture.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 50);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i11, com.samsung.android.app.smartcapture.R.style.Widget_Design_TextInputLayout);
        C7238b c7238b = new C7238b(context2, typedArrayObtainStyledAttributes);
        C6687t c6687t = new C6687t(this, c7238b);
        this.f7288b = c6687t;
        this.f7331y2 = typedArrayObtainStyledAttributes.getBoolean(48, true);
        setHint(typedArrayObtainStyledAttributes.getText(4));
        this.f7318q3 = typedArrayObtainStyledAttributes.getBoolean(47, true);
        this.f7316p3 = typedArrayObtainStyledAttributes.getBoolean(42, true);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setMinEms(typedArrayObtainStyledAttributes.getInt(6, -1));
        } else if (typedArrayObtainStyledAttributes.hasValue(3)) {
            setMinWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            setMaxEms(typedArrayObtainStyledAttributes.getInt(5, -1));
        } else if (typedArrayObtainStyledAttributes.hasValue(2)) {
            setMaxWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1));
        }
        this.f7263H2 = C5381m.m12894b(context2, attributeSet, i11, com.samsung.android.app.smartcapture.R.style.Widget_Design_TextInputLayout).m12889a();
        this.f7265J2 = context2.getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f7268L2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(9, 0);
        this.f7292d = getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.m3_multiline_hint_filled_text_extra_space);
        this.f7271N2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f7272O2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f7270M2 = this.f7271N2;
        float dimension = typedArrayObtainStyledAttributes.getDimension(13, -1.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(12, -1.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(10, -1.0f);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(11, -1.0f);
        C5380l c5380lM12898f = this.f7263H2.m12898f();
        if (dimension >= 0.0f) {
            c5380lM12898f.f24956e = new C5369a(dimension);
        }
        if (dimension2 >= 0.0f) {
            c5380lM12898f.f24957f = new C5369a(dimension2);
        }
        if (dimension3 >= 0.0f) {
            c5380lM12898f.f24958g = new C5369a(dimension3);
        }
        if (dimension4 >= 0.0f) {
            c5380lM12898f.f24959h = new C5369a(dimension4);
        }
        this.f7263H2 = c5380lM12898f.m12889a();
        ColorStateList colorStateListM19519b = AbstractC10248r8.m19519b(context2, c7238b, 7);
        if (colorStateListM19519b != null) {
            int defaultColor = colorStateListM19519b.getDefaultColor();
            this.f7300h3 = defaultColor;
            this.f7275Q2 = defaultColor;
            if (colorStateListM19519b.isStateful()) {
                this.f7302i3 = colorStateListM19519b.getColorForState(new int[]{-16842910}, -1);
                this.f7304j3 = colorStateListM19519b.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f7306k3 = colorStateListM19519b.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f7304j3 = this.f7300h3;
                ColorStateList colorStateListM14612a = AbstractC6559k.m14612a(context2.getResources(), com.samsung.android.app.smartcapture.R.color.mtrl_filled_background_color, context2.getTheme());
                this.f7302i3 = colorStateListM14612a.getColorForState(new int[]{-16842910}, -1);
                this.f7306k3 = colorStateListM14612a.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f7275Q2 = 0;
            this.f7300h3 = 0;
            this.f7302i3 = 0;
            this.f7304j3 = 0;
            this.f7306k3 = 0;
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            ColorStateList colorStateListM15565r = c7238b.m15565r(1);
            this.f7291c3 = colorStateListM15565r;
            this.f7289b3 = colorStateListM15565r;
        }
        ColorStateList colorStateListM19519b2 = AbstractC10248r8.m19519b(context2, c7238b, 14);
        this.f7297f3 = typedArrayObtainStyledAttributes.getColor(14, 0);
        this.f7293d3 = context2.getColor(com.samsung.android.app.smartcapture.R.color.mtrl_textinput_default_box_stroke_color);
        this.f7308l3 = context2.getColor(com.samsung.android.app.smartcapture.R.color.mtrl_textinput_disabled_color);
        this.f7295e3 = context2.getColor(com.samsung.android.app.smartcapture.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListM19519b2 != null) {
            setBoxStrokeColorStateList(colorStateListM19519b2);
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            setBoxStrokeErrorColor(AbstractC10248r8.m19519b(context2, c7238b, 15));
        }
        if (typedArrayObtainStyledAttributes.getResourceId(50, -1) != -1) {
            setHintTextAppearance(typedArrayObtainStyledAttributes.getResourceId(50, 0));
        }
        this.f7329w2 = c7238b.m15565r(24);
        this.f7330x2 = c7238b.m15565r(25);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(40, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(35);
        int i12 = typedArrayObtainStyledAttributes.getInt(34, 1);
        boolean z9 = typedArrayObtainStyledAttributes.getBoolean(36, false);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(45, 0);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(44, false);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(43);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(58, 0);
        CharSequence text3 = typedArrayObtainStyledAttributes.getText(57);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(18, false);
        setCounterMaxLength(typedArrayObtainStyledAttributes.getInt(19, -1));
        this.f7309m2 = typedArrayObtainStyledAttributes.getResourceId(22, 0);
        this.f7307l2 = typedArrayObtainStyledAttributes.getResourceId(20, 0);
        setBoxBackgroundMode(typedArrayObtainStyledAttributes.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i12);
        setCounterOverflowTextAppearance(this.f7307l2);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f7309m2);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArrayObtainStyledAttributes.hasValue(41)) {
            setErrorTextColor(c7238b.m15565r(41));
        }
        if (typedArrayObtainStyledAttributes.hasValue(46)) {
            setHelperTextColor(c7238b.m15565r(46));
        }
        if (typedArrayObtainStyledAttributes.hasValue(51)) {
            setHintTextColor(c7238b.m15565r(51));
        }
        if (typedArrayObtainStyledAttributes.hasValue(23)) {
            setCounterTextColor(c7238b.m15565r(23));
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            setCounterOverflowTextColor(c7238b.m15565r(21));
        }
        if (typedArrayObtainStyledAttributes.hasValue(59)) {
            setPlaceholderTextColor(c7238b.m15565r(59));
        }
        C6679l c6679l = new C6679l(this, c7238b);
        this.f7290c = c6679l;
        boolean z13 = typedArrayObtainStyledAttributes.getBoolean(0, true);
        setHintMaxLines(typedArrayObtainStyledAttributes.getInt(49, 1));
        c7238b.m15545F();
        setImportantForAccessibility(2);
        setImportantForAutofill(1);
        frameLayout.addView(c6687t);
        frameLayout.addView(c6679l);
        addView(frameLayout);
        setEnabled(z13);
        setHelperTextEnabled(z11);
        setErrorEnabled(z9);
        setCounterEnabled(z12);
        setHelperText(text2);
    }

    public void setHint(int i11) {
        setHint(i11 != 0 ? getResources().getText(i11) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f7290c.f29168s.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f7290c.f29168s.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f7290c.m14791h(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f7290c.f29168s;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        C6679l c6679l = this.f7290c;
        TextInputLayout textInputLayout = c6679l.f29152a;
        CheckableImageButton checkableImageButton = c6679l.f29168s;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            AbstractC11340ud.m20583a(textInputLayout, checkableImageButton, c6679l.f29150Q, c6679l.f29151V1);
            AbstractC11340ud.m20585c(textInputLayout, checkableImageButton, c6679l.f29150Q);
        }
    }
}
