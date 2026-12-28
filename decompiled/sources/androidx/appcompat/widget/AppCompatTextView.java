package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.SeslRecoilDrawable;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p027b4.AbstractC0996d;
import p027b4.C0995c;
import p044c4.C1531b;
import p301m3.AbstractC7144g;
import p301m3.C7145h;
import p367p5.C8164u0;
import p491v.AbstractC10570o3;
import p491v.AbstractC10575p3;
import p491v.AbstractC10577q0;
import p491v.C10562n0;
import p491v.C10576q;
import p491v.C10587s0;
import p491v.C10597u0;
import p491v.C10611x;
import p491v.InterfaceC10592t0;
import p522w9.AbstractC11227oc;
import p578y9.AbstractC12703wc;
import p578y9.AbstractC12718x9;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatTextView extends TextView {
    private boolean isNeedToSkipRefreshDrawable;
    private final C10576q mBackgroundTintHelper;
    private C10611x mEmojiTextViewHelper;
    private String mFontVariationSettings;
    private boolean mIsSetTypefaceProcessing;
    private Typeface mLastKnownTypefaceSetOnPaint;
    private Typeface mOriginalTypeface;
    private Future<AbstractC0996d> mPrecomputedTextFuture;
    private InterfaceC10592t0 mSuperCaller;
    private final C10562n0 mTextClassifierHelper;
    private final C10587s0 mTextHelper;

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    private C10611x getEmojiTextViewHelper() {
        if (this.mEmojiTextViewHelper == null) {
            this.mEmojiTextViewHelper = new C10611x(this);
        }
        return this.mEmojiTextViewHelper;
    }

    private void setTypefaceInternal(Typeface typeface) {
        this.mLastKnownTypefaceSetOnPaint = typeface;
        super.setTypeface(typeface);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C10576q c10576q = this.mBackgroundTintHelper;
        if (c10576q != null) {
            c10576q.m19859a();
        }
        C10587s0 c10587s0 = this.mTextHelper;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        return super.getAutoSizeMaxTextSize();
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        return super.getAutoSizeMinTextSize();
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        return super.getAutoSizeStepGranularity();
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        return super.getAutoSizeTextAvailableSizes();
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        return super.getAutoSizeTextType() == 1 ? 1 : 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        return this.mFontVariationSettings;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public InterfaceC10592t0 getSuperCaller() {
        if (this.mSuperCaller == null) {
            this.mSuperCaller = new C10597u0(this);
        }
        return this.mSuperCaller;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C10576q c10576q = this.mBackgroundTintHelper;
        if (c10576q != null) {
            return c10576q.m19860b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C10576q c10576q = this.mBackgroundTintHelper;
        if (c10576q != null) {
            return c10576q.m19861c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.m19884e();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.m19885f();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future<AbstractC0996d> future = this.mPrecomputedTextFuture;
        if (future != null) {
            try {
                this.mPrecomputedTextFuture = null;
                if (future.get() == null) {
                    throw null;
                }
                throw new ClassCastException();
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return super.getTextClassifier();
    }

    public C0995c getTextMetricsParamsCompat() {
        return new C0995c(getTextMetricsParams());
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        return this.mOriginalTypeface;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getBackground() instanceof SeslRecoilDrawable) {
            this.isNeedToSkipRefreshDrawable = true;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.getClass();
        AbstractC12718x9.m22230a(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        super.onLayout(z9, i11, i12, i13, i14);
        C10587s0 c10587s0 = this.mTextHelper;
        if (c10587s0 != null) {
            c10587s0.getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i11, int i12) {
        Future<AbstractC0996d> future = this.mPrecomputedTextFuture;
        if (future != null) {
            try {
                this.mPrecomputedTextFuture = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i11, i12);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        super.onTextChanged(charSequence, i11, i12, i13);
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (!this.isNeedToSkipRefreshDrawable || getStateListAnimator() == null) {
            return;
        }
        getStateListAnimator().jumpToCurrentState();
        this.isNeedToSkipRefreshDrawable = false;
    }

    public void seslSetButtonShapeEnabled(boolean z9) {
        AbstractC12703wc.m22211a(this, z9);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z9) {
        super.setAllCaps(z9);
        getEmojiTextViewHelper().m19911c(z9);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i11, int i12, int i13, int i14) throws IllegalArgumentException {
        super.setAutoSizeTextTypeUniformWithConfiguration(i11, i12, i13, i14);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i11) throws IllegalArgumentException {
        super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i11);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i11) {
        super.setAutoSizeTextTypeWithDefaults(i11);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C10576q c10576q = this.mBackgroundTintHelper;
        if (c10576q != null) {
            c10576q.m19863e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        C10576q c10576q = this.mBackgroundTintHelper;
        if (c10576q != null) {
            c10576q.m19864f(i11);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C10587s0 c10587s0 = this.mTextHelper;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C10587s0 c10587s0 = this.mTextHelper;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C10587s0 c10587s0 = this.mTextHelper;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C10587s0 c10587s0 = this.mTextHelper;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z9) {
        getEmojiTextViewHelper().m19912d(z9);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m19909a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i11) {
        getSuperCaller().mo19894s0(i11);
    }

    @Override // android.widget.TextView
    public boolean setFontVariationSettings(String str) {
        Typeface typeface = this.mOriginalTypeface;
        if (this.mLastKnownTypefaceSetOnPaint != getPaint().getTypeface()) {
            Log.w("AppCompatTextView", "getPaint().getTypeface() changed unexpectedly. App code should not modify the result of getPaint().");
            typeface = getPaint().getTypeface();
        }
        C1531b c1531b = new C1531b(typeface, str);
        C8164u0 c8164u0 = AbstractC10577q0.f42268a;
        Typeface typeface2 = (Typeface) c8164u0.m17290h(c1531b);
        if (typeface2 == null) {
            Paint paint = AbstractC10577q0.f42269b;
            if (paint == null) {
                paint = new Paint();
                AbstractC10577q0.f42269b = paint;
            }
            if (Objects.equals(paint.getFontVariationSettings(), str)) {
                paint.setFontVariationSettings(null);
            }
            paint.setTypeface(typeface);
            if (paint.setFontVariationSettings(str)) {
                typeface2 = paint.getTypeface();
                c8164u0.m17294l(c1531b, typeface2);
            } else {
                typeface2 = null;
            }
        }
        if (typeface2 == null) {
            return false;
        }
        setTypefaceInternal(typeface2);
        this.mFontVariationSettings = str;
        return true;
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i11) {
        getSuperCaller().mo19893a0(i11);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i11, float f11) {
        getSuperCaller().mo19895z0(i11, f11);
    }

    public void setPrecomputedText(AbstractC0996d abstractC0996d) {
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C10576q c10576q = this.mBackgroundTintHelper;
        if (c10576q != null) {
            c10576q.m19866h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C10576q c10576q = this.mBackgroundTintHelper;
        if (c10576q != null) {
            c10576q.m19867i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.m19888i(colorStateList);
        this.mTextHelper.m19882b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.m19889j(mode);
        this.mTextHelper.m19882b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i11) {
        super.setTextAppearance(context, i11);
        C10587s0 c10587s0 = this.mTextHelper;
        if (c10587s0 != null) {
            c10587s0.m19887h(context, i11);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        super.setTextClassifier(textClassifier);
    }

    public void setTextFuture(Future<AbstractC0996d> future) {
        this.mPrecomputedTextFuture = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C0995c c0995c) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = c0995c.f4143b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i11 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i11 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i11 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i11 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i11 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i11 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i11 = 7;
            }
        }
        setTextDirection(i11);
        getPaint().set(c0995c.f4142a);
        setBreakStrategy(c0995c.f4144c);
        setHyphenationFrequency(c0995c.f4145d);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i11, float f11) {
        super.setTextSize(i11, f11);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        this.mOriginalTypeface = typeface;
        setTypefaceInternal(typeface);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        int fontMetricsInt = getPaint().getFontMetricsInt(null);
        if (i11 != fontMetricsInt) {
            setLineSpacing(i11 - fontMetricsInt, 1.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC10575p3.m19858a(context);
        this.mIsSetTypefaceProcessing = false;
        this.mSuperCaller = null;
        AbstractC10570o3.m19855a(getContext(), this);
        C10576q c10576q = new C10576q(this);
        this.mBackgroundTintHelper = c10576q;
        c10576q.m19862d(attributeSet, i11);
        C10587s0 c10587s0 = new C10587s0(this);
        this.mTextHelper = c10587s0;
        c10587s0.m19886g(attributeSet, i11);
        c10587s0.m19882b();
        this.mTextClassifierHelper = new C10562n0();
        getEmojiTextViewHelper().m19910b(attributeSet, i11);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i11) {
        if (this.mIsSetTypefaceProcessing) {
            return;
        }
        if (typeface != null && i11 > 0) {
            Context context = getContext();
            C7145h c7145h = AbstractC7144g.f30407a;
            if (context != null) {
                typeface = Typeface.create(typeface, i11);
            } else {
                throw new IllegalArgumentException("Context cannot be null");
            }
        }
        this.mIsSetTypefaceProcessing = true;
        try {
            super.setTypeface(typeface, i11);
        } finally {
            this.mIsSetTypefaceProcessing = false;
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i11, int i12, int i13, int i14) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i11 != 0 ? AbstractC11227oc.m20516a(context, i11) : null, i12 != 0 ? AbstractC11227oc.m20516a(context, i12) : null, i13 != 0 ? AbstractC11227oc.m20516a(context, i13) : null, i14 != 0 ? AbstractC11227oc.m20516a(context, i14) : null);
        C10587s0 c10587s0 = this.mTextHelper;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i11, int i12, int i13, int i14) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i11 != 0 ? AbstractC11227oc.m20516a(context, i11) : null, i12 != 0 ? AbstractC11227oc.m20516a(context, i12) : null, i13 != 0 ? AbstractC11227oc.m20516a(context, i13) : null, i14 != 0 ? AbstractC11227oc.m20516a(context, i14) : null);
        C10587s0 c10587s0 = this.mTextHelper;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
    }
}
