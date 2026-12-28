package lb;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.samsung.android.app.smartcapture.R;
import p306m8.C7238b;
import p420ra.AbstractC8939k;
import p474u9.AbstractC10248r8;
import p522w9.AbstractC11340ud;

/* JADX INFO: renamed from: lb.t */
/* JADX INFO: loaded from: classes.dex */
public final class C6687t extends LinearLayout {

    /* JADX INFO: renamed from: H */
    public ImageView.ScaleType f29221H;

    /* JADX INFO: renamed from: L */
    public View.OnLongClickListener f29222L;

    /* JADX INFO: renamed from: M */
    public boolean f29223M;

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f29224a;

    /* JADX INFO: renamed from: b */
    public final AppCompatTextView f29225b;

    /* JADX INFO: renamed from: c */
    public CharSequence f29226c;

    /* JADX INFO: renamed from: d */
    public final CheckableImageButton f29227d;

    /* JADX INFO: renamed from: e */
    public ColorStateList f29228e;

    /* JADX INFO: renamed from: f */
    public PorterDuff.Mode f29229f;

    /* JADX INFO: renamed from: s */
    public int f29230s;

    public C6687t(TextInputLayout textInputLayout, C7238b c7238b) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f29224a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f29227d = checkableImageButton;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f29225b = appCompatTextView;
        if (AbstractC10248r8.m19520c(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.f29222L;
        checkableImageButton.setOnClickListener(null);
        AbstractC11340ud.m20586d(checkableImageButton, onLongClickListener);
        this.f29222L = null;
        checkableImageButton.setOnLongClickListener(null);
        AbstractC11340ud.m20586d(checkableImageButton, null);
        TypedArray typedArray = (TypedArray) c7238b.f30698c;
        if (typedArray.hasValue(70)) {
            this.f29228e = AbstractC10248r8.m19519b(getContext(), c7238b, 70);
        }
        if (typedArray.hasValue(71)) {
            this.f29229f = AbstractC8939k.m18236f(typedArray.getInt(71, -1), null);
        }
        if (typedArray.hasValue(67)) {
            m14814b(c7238b.m15566s(67));
            if (typedArray.hasValue(66) && checkableImageButton.getContentDescription() != (text = typedArray.getText(66))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(65, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(68, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f29230s) {
            this.f29230s = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(69)) {
            ImageView.ScaleType scaleTypeM20584b = AbstractC11340ud.m20584b(typedArray.getInt(69, -1));
            this.f29221H = scaleTypeM20584b;
            checkableImageButton.setScaleType(scaleTypeM20584b);
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R.id.textinput_prefix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        appCompatTextView.setAccessibilityLiveRegion(1);
        appCompatTextView.setTextAppearance(typedArray.getResourceId(61, 0));
        if (typedArray.hasValue(62)) {
            appCompatTextView.setTextColor(c7238b.m15565r(62));
        }
        CharSequence text2 = typedArray.getText(60);
        this.f29226c = TextUtils.isEmpty(text2) ? null : text2;
        appCompatTextView.setText(text2);
        m14817e();
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    /* JADX INFO: renamed from: a */
    public final int m14813a() {
        int marginEnd;
        CheckableImageButton checkableImageButton = this.f29227d;
        if (checkableImageButton.getVisibility() == 0) {
            marginEnd = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            marginEnd = 0;
        }
        return this.f29225b.getPaddingStart() + getPaddingStart() + marginEnd;
    }

    /* JADX INFO: renamed from: b */
    public final void m14814b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f29227d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f29228e;
            PorterDuff.Mode mode = this.f29229f;
            TextInputLayout textInputLayout = this.f29224a;
            AbstractC11340ud.m20583a(textInputLayout, checkableImageButton, colorStateList, mode);
            m14815c(true);
            AbstractC11340ud.m20585c(textInputLayout, checkableImageButton, this.f29228e);
            return;
        }
        m14815c(false);
        View.OnLongClickListener onLongClickListener = this.f29222L;
        checkableImageButton.setOnClickListener(null);
        AbstractC11340ud.m20586d(checkableImageButton, onLongClickListener);
        this.f29222L = null;
        checkableImageButton.setOnLongClickListener(null);
        AbstractC11340ud.m20586d(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m14815c(boolean z9) {
        CheckableImageButton checkableImageButton = this.f29227d;
        if ((checkableImageButton.getVisibility() == 0) != z9) {
            checkableImageButton.setVisibility(z9 ? 0 : 8);
            m14816d();
            m14817e();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m14816d() {
        EditText editText = this.f29224a.f7294e;
        if (editText == null) {
            return;
        }
        this.f29225b.setPaddingRelative(this.f29227d.getVisibility() == 0 ? 0 : editText.getPaddingStart(), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), editText.getCompoundPaddingBottom());
    }

    /* JADX INFO: renamed from: e */
    public final void m14817e() {
        int i11 = (this.f29226c == null || this.f29223M) ? 8 : 0;
        setVisibility((this.f29227d.getVisibility() == 0 || i11 == 0) ? 0 : 8);
        this.f29225b.setVisibility(i11);
        this.f29224a.m3782s();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        m14816d();
    }
}
