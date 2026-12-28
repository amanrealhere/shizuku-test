package p491v;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import android.widget.AbsSeekBar;
import androidx.appcompat.widget.SeslProgressBar;
import androidx.appcompat.widget.SeslSeekBar;
import androidx.core.oneui.graphics.drawable.SeslStrokeDrawable;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.token.SeslTokenTypography;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p179h.AbstractC5200a;
import p205i.AbstractC5542a;
import p272l.C6468a;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10299x;
import p545x9.AbstractC11782k8;
import p545x9.AbstractC11804m6;
import p573y3.C12263a;
import p578y9.AbstractC12433hb;
import p578y9.AbstractC12522mb;

/* JADX INFO: renamed from: v.n2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10564n2 extends SeslProgressBar {

    /* JADX INFO: renamed from: A3 */
    public int f42188A3;

    /* JADX INFO: renamed from: B3 */
    public Drawable f42189B3;

    /* JADX INFO: renamed from: C3 */
    public Drawable f42190C3;

    /* JADX INFO: renamed from: D3 */
    public float f42191D3;

    /* JADX INFO: renamed from: E3 */
    public int f42192E3;

    /* JADX INFO: renamed from: F3 */
    public Drawable f42193F3;

    /* JADX INFO: renamed from: G3 */
    public ColorStateList f42194G3;

    /* JADX INFO: renamed from: H3 */
    public final ColorStateList f42195H3;

    /* JADX INFO: renamed from: I3 */
    public final ColorStateList f42196I3;

    /* JADX INFO: renamed from: J3 */
    public ColorStateList f42197J3;

    /* JADX INFO: renamed from: K3 */
    public ColorStateList f42198K3;

    /* JADX INFO: renamed from: L3 */
    public ColorStateList f42199L3;

    /* JADX INFO: renamed from: M3 */
    public boolean f42200M3;

    /* JADX INFO: renamed from: N3 */
    public AnimatorSet f42201N3;

    /* JADX INFO: renamed from: O3 */
    public int f42202O3;

    /* JADX INFO: renamed from: P3 */
    public boolean f42203P3;

    /* JADX INFO: renamed from: Q3 */
    public final boolean f42204Q3;

    /* JADX INFO: renamed from: R3 */
    public final boolean f42205R3;

    /* JADX INFO: renamed from: S3 */
    public boolean f42206S3;

    /* JADX INFO: renamed from: T3 */
    public int f42207T3;

    /* JADX INFO: renamed from: U3 */
    public boolean f42208U3;

    /* JADX INFO: renamed from: V3 */
    public final int f42209V3;

    /* JADX INFO: renamed from: W3 */
    public final int f42210W3;

    /* JADX INFO: renamed from: X3 */
    public final int f42211X3;

    /* JADX INFO: renamed from: Y3 */
    public final int f42212Y3;

    /* JADX INFO: renamed from: Z3 */
    public final int f42213Z3;

    /* JADX INFO: renamed from: a4 */
    public final int f42214a4;

    /* JADX INFO: renamed from: b4 */
    public boolean f42215b4;

    /* JADX INFO: renamed from: c4 */
    public ValueAnimator f42216c4;

    /* JADX INFO: renamed from: d4 */
    public float f42217d4;

    /* JADX INFO: renamed from: e3 */
    public final Rect f42218e3;

    /* JADX INFO: renamed from: f3 */
    public Drawable f42219f3;

    /* JADX INFO: renamed from: g3 */
    public ColorStateList f42220g3;

    /* JADX INFO: renamed from: h3 */
    public PorterDuff.Mode f42221h3;

    /* JADX INFO: renamed from: i3 */
    public boolean f42222i3;

    /* JADX INFO: renamed from: j3 */
    public boolean f42223j3;

    /* JADX INFO: renamed from: k3 */
    public Drawable f42224k3;

    /* JADX INFO: renamed from: l3 */
    public ColorStateList f42225l3;

    /* JADX INFO: renamed from: m3 */
    public PorterDuff.Mode f42226m3;

    /* JADX INFO: renamed from: n3 */
    public boolean f42227n3;

    /* JADX INFO: renamed from: o3 */
    public boolean f42228o3;

    /* JADX INFO: renamed from: p3 */
    public int f42229p3;

    /* JADX INFO: renamed from: q3 */
    public boolean f42230q3;

    /* JADX INFO: renamed from: r3 */
    public final boolean f42231r3;

    /* JADX INFO: renamed from: s3 */
    public int f42232s3;

    /* JADX INFO: renamed from: t3 */
    public final float f42233t3;

    /* JADX INFO: renamed from: u3 */
    public final int f42234u3;

    /* JADX INFO: renamed from: v3 */
    public float f42235v3;

    /* JADX INFO: renamed from: w3 */
    public boolean f42236w3;

    /* JADX INFO: renamed from: x3 */
    public List f42237x3;

    /* JADX INFO: renamed from: y3 */
    public final ArrayList f42238y3;

    /* JADX INFO: renamed from: z3 */
    public final Rect f42239z3;

    public AbstractC10564n2(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f42218e3 = new Rect();
        this.f42220g3 = null;
        this.f42221h3 = null;
        this.f42222i3 = false;
        this.f42223j3 = false;
        this.f42225l3 = null;
        this.f42226m3 = null;
        this.f42227n3 = false;
        this.f42228o3 = false;
        this.f42231r3 = true;
        this.f42232s3 = 1;
        this.f42237x3 = Collections.EMPTY_LIST;
        this.f42238y3 = new ArrayList();
        this.f42239z3 = new Rect();
        this.f42192E3 = -1;
        this.f42200M3 = false;
        this.f42203P3 = false;
        this.f42206S3 = false;
        this.f42207T3 = 0;
        this.f42208U3 = false;
        this.f42215b4 = false;
        this.f42217d4 = 0.0f;
        int[] iArr = AbstractC5200a.f24263g;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i11, i12);
        try {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i11, i12);
            Resources resources = context.getResources();
            setThumb(typedArrayObtainStyledAttributes.getDrawable(0));
            if (typedArrayObtainStyledAttributes.hasValue(4)) {
                this.f42221h3 = AbstractC10518e1.m19806b(typedArrayObtainStyledAttributes.getInt(4, -1), this.f42221h3);
                this.f42223j3 = true;
            }
            if (typedArrayObtainStyledAttributes.hasValue(3)) {
                this.f42220g3 = typedArrayObtainStyledAttributes.getColorStateList(3);
                this.f42222i3 = true;
            }
            setTickMark(typedArrayObtainStyledAttributes.getDrawable(10));
            if (typedArrayObtainStyledAttributes.hasValue(12)) {
                this.f42226m3 = AbstractC10518e1.m19806b(typedArrayObtainStyledAttributes.getInt(12, -1), this.f42226m3);
                this.f42228o3 = true;
            }
            if (typedArrayObtainStyledAttributes.hasValue(11)) {
                this.f42225l3 = typedArrayObtainStyledAttributes.getColorStateList(11);
                this.f42227n3 = true;
            }
            this.f42230q3 = typedArrayObtainStyledAttributes.getBoolean(2, false);
            this.f42205R3 = typedArrayObtainStyledAttributes.getBoolean(5, true);
            this.f42209V3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, Math.round(resources.getDimension(R.dimen.sesl_seekbar_track_height)));
            this.f42210W3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, Math.round(resources.getDimension(R.dimen.sesl_seekbar_track_height_expand)));
            this.f42211X3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, Math.round(resources.getDimension(R.dimen.sesl_seekbar_mode_expand_track_height)));
            this.f42212Y3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, Math.round(resources.getDimension(R.dimen.sesl_seekbar_mode_expand_track_height_expand)));
            this.f42213Z3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, Math.round(resources.getDimension(R.dimen.sesl_seekbar_thumb_radius)));
            this.f42214a4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, Math.round(resources.getDimension(R.dimen.sesl_seekbar_mode_expand_thumb_radius)));
            setThumbOffset(typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, getThumbOffset()));
            if (typedArrayObtainStyledAttributes.hasValue(6)) {
                this.f1072c = typedArrayObtainStyledAttributes.getInt(6, 0);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(13, true)) {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5200a.f24266j, 0, 0);
                try {
                    this.f42233t3 = typedArrayObtainStyledAttributes.getFloat(0, 0.5f);
                    typedArrayObtainStyledAttributes.recycle();
                } finally {
                    typedArrayObtainStyledAttributes.recycle();
                }
            } else {
                this.f42233t3 = 1.0f;
            }
            m19853z();
            m19839A();
            this.f42234u3 = ViewConfiguration.get(context).getScaledTouchSlop();
            boolean zM21089a = AbstractC11782k8.m21089a(context);
            this.f42204Q3 = zM21089a;
            this.f42196I3 = m19836B(resources.getColor(zM21089a ? R.color.sesl_seekbar_control_color_default : R.color.sesl_seekbar_control_color_default_dark));
            this.f42195H3 = m19836B(resources.getColor(R.color.sesl_seekbar_control_color_secondary));
            this.f42194G3 = m19836B(resources.getColor(R.color.sesl_seekbar_control_color_activated));
            this.f42198K3 = m19836B(resources.getColor(zM21089a ? R.color.sesl_seekbar_overlap_color_default_light : R.color.sesl_seekbar_overlap_color_default_dark));
            this.f42199L3 = m19836B(resources.getColor(zM21089a ? R.color.sesl_seekbar_overlap_color_activated_light : R.color.sesl_seekbar_overlap_color_activated_dark));
            ColorStateList thumbTintList = getThumbTintList();
            this.f42197J3 = thumbTintList;
            if (thumbTintList == null) {
                this.f42197J3 = new ColorStateList(new int[][]{new int[]{android.R.attr.state_enabled}, new int[]{-16842910}}, new int[]{resources.getColor(R.color.sesl_thumb_control_color_activated), resources.getColor(zM21089a ? R.color.sesl_seekbar_disable_color_activated_light : R.color.sesl_seekbar_disable_color_activated_dark)});
            }
            if (resources.getBoolean(R.bool.sesl_seekbar_sliding_animation)) {
                m19841D();
            }
            int i13 = this.f1072c;
            if (i13 != 0) {
                setMode(i13);
            } else {
                m19842E();
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: B */
    public static ColorStateList m19836B(int i11) {
        return new ColorStateList(new int[][]{new int[0]}, new int[]{i11});
    }

    /* JADX INFO: renamed from: F */
    public static boolean m19837F(int i11) {
        Method methodM21106e = AbstractC11804m6.m21106e("com.samsung.android.widget.SemHoverPopupWindow", "hidden_TYPE_USER_CUSTOM", new Class[0]);
        Object objM21109h = methodM21106e != null ? AbstractC11804m6.m21109h(null, methodM21106e, new Object[0]) : null;
        return i11 == (objM21109h instanceof Integer ? ((Integer) objM21109h).intValue() : 3);
    }

    private int getHoverPopupType() {
        Method method = null;
        try {
            method = View.class.getMethod("semGetHoverPopupType", null);
        } catch (NoSuchMethodException unused) {
        }
        if (method != null) {
            Object objM21109h = AbstractC11804m6.m21109h(this, method, new Object[0]);
            if (objM21109h instanceof Integer) {
                return ((Integer) objM21109h).intValue();
            }
        }
        return 0;
    }

    private float getScale() {
        int min = getMin();
        int max = getMax() - min;
        if (max > 0) {
            return (getProgress() - min) / max;
        }
        return 0.0f;
    }

    private void setHoverPopupGravity(int i11) {
        Object objM22033d = AbstractC12522mb.m22033d(this);
        Method methodM21106e = AbstractC11804m6.m21106e("com.samsung.android.widget.SemHoverPopupWindow", "hidden_setGravity", Integer.TYPE);
        if (methodM21106e != null) {
            AbstractC11804m6.m21109h(objM22033d, methodM21106e, Integer.valueOf(i11));
        }
    }

    private void setProgressOverlapTintList(ColorStateList colorStateList) {
        super.setProgressTintList(colorStateList);
    }

    private void setThumbOverlapTintList(ColorStateList colorStateList) {
        this.f42220g3 = colorStateList;
        this.f42222i3 = true;
        m19853z();
    }

    /* JADX INFO: renamed from: y */
    public static void m19838y(SeslSeekBar seslSeekBar, int i11) {
        super.setProgress(i11);
    }

    /* JADX INFO: renamed from: A */
    public final void m19839A() {
        Drawable drawable = this.f42224k3;
        if (drawable != null) {
            if (this.f42227n3 || this.f42228o3) {
                Drawable drawableMutate = drawable.mutate();
                this.f42224k3 = drawableMutate;
                if (this.f42227n3) {
                    drawableMutate.setTintList(this.f42225l3);
                }
                if (this.f42228o3) {
                    this.f42224k3.setTintMode(this.f42226m3);
                }
                if (this.f42224k3.isStateful()) {
                    this.f42224k3.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m19840C(Canvas canvas) {
        if (this.f42224k3 != null) {
            int max = getMax() - getMin();
            if (max > 1) {
                int intrinsicWidth = this.f42224k3.getIntrinsicWidth();
                int intrinsicHeight = this.f42224k3.getIntrinsicHeight();
                int i11 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i12 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f42224k3.setBounds(-i11, -i12, i11, i12);
                float width = (((getWidth() - getPaddingLeft()) - getPaddingRight()) - (this.f42217d4 * 2.0f)) / max;
                int iSave = canvas.save();
                canvas.translate(this.f42217d4 + getPaddingLeft(), getHeight() / 2.0f);
                for (int i13 = 0; i13 <= max; i13++) {
                    this.f42224k3.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m19841D() {
        this.f42201N3 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        int i11 = SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular;
        for (int i12 = 0; i12 < 8; i12++) {
            boolean z9 = i12 % 2 == 0;
            ValueAnimator valueAnimatorOfInt = z9 ? ValueAnimator.ofInt(0, i11) : ValueAnimator.ofInt(i11, 0);
            valueAnimatorOfInt.setDuration(62);
            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
            valueAnimatorOfInt.addUpdateListener(new C10539i2(this, 1));
            arrayList.add(valueAnimatorOfInt);
            if (z9) {
                i11 = (int) (((double) i11) * 0.6d);
            }
        }
        this.f42201N3.playSequentially(arrayList);
    }

    /* JADX INFO: renamed from: E */
    public final void m19842E() {
        int i11 = this.f42209V3;
        int i12 = this.f42210W3;
        C10549k2 c10549k2 = new C10549k2(this, i11, i12, this.f42196I3, false);
        C10549k2 c10549k3 = new C10549k2(this, i11, i12, this.f42195H3, false);
        C10549k2 c10549k4 = new C10549k2(this, i11, i12, this.f42194G3, false);
        Drawable c6468a = new C6468a(new C10559m2(this, this.f42213Z3, this.f42197J3, false));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c10549k2, new ClipDrawable(c10549k3, 19, 1), new ClipDrawable(c10549k4, 19, 1)});
        layerDrawable.setPaddingMode(1);
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        setProgressDrawable(layerDrawable);
        setThumb(c6468a);
        setBackgroundResource(R.drawable.sesl_seekbar_background_borderless_expand);
        if (getMaxHeight() > i12) {
            setMaxHeight(i12);
        }
    }

    /* JADX INFO: renamed from: G */
    public void mo692G() {
        this.f42236w3 = false;
        if (!this.f42215b4 || !isPressed()) {
            if (this.f42215b4) {
                setProgress(Math.round(super.getProgress() / 1000.0f));
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(super.getProgress(), (int) (Math.round(super.getProgress() / 1000.0f) * 1000.0f));
        this.f42216c4 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(300L);
        this.f42216c4.setInterpolator(AbstractC5542a.f25413b);
        this.f42216c4.start();
        this.f42216c4.addUpdateListener(new C10539i2((SeslSeekBar) this, 0));
    }

    /* JADX INFO: renamed from: H */
    public final void m19843H(int i11, Drawable drawable, float f11, int i12) {
        int i13;
        int i14 = this.f1072c;
        if (i14 == 3 || i14 == 6) {
            m19844I(getHeight(), drawable, f11, i12);
            return;
        }
        int paddingLeft = ((i11 - getPaddingLeft()) - getPaddingRight()) - ((int) (this.f42217d4 * 2.0f));
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int i15 = (this.f42229p3 * 2) + (paddingLeft - intrinsicWidth);
        int i16 = (int) ((f11 * i15) + 0.5f);
        if (i12 == Integer.MIN_VALUE) {
            Rect bounds = drawable.getBounds();
            i12 = bounds.top;
            i13 = bounds.bottom;
        } else {
            i13 = i12 + intrinsicHeight;
        }
        int i17 = (int) this.f42217d4;
        if (getLayoutDirection() == 1 && this.f1064W2) {
            i16 = i15 - i16;
        }
        int i18 = i17 + i16;
        int i19 = i18 + intrinsicWidth;
        Drawable background = getBackground();
        if (background != null) {
            int paddingLeft2 = getPaddingLeft() - this.f42229p3;
            int paddingTop = getPaddingTop();
            background.setHotspotBounds(i18 + paddingLeft2, i12 + paddingTop, paddingLeft2 + i19, paddingTop + i13);
        }
        drawable.setBounds(i18, i12, i19, i13);
        m19849N();
        this.f42188A3 = (getPaddingLeft() + i18) - (getPaddingLeft() - (intrinsicWidth / 2));
        m19850O();
    }

    /* JADX INFO: renamed from: I */
    public final void m19844I(int i11, Drawable drawable, float f11, int i12) {
        int i13;
        int paddingTop = (i11 - getPaddingTop()) - getPaddingBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int i14 = (this.f42229p3 * 2) + (paddingTop - intrinsicHeight);
        int i15 = (int) ((f11 * i14) + 0.5f);
        if (i12 == Integer.MIN_VALUE) {
            Rect bounds = drawable.getBounds();
            i12 = bounds.left;
            i13 = bounds.right;
        } else {
            i13 = i12 + intrinsicWidth;
        }
        int i16 = i14 - i15;
        int i17 = intrinsicHeight + i16;
        Drawable background = getBackground();
        if (background != null) {
            int paddingLeft = getPaddingLeft();
            int paddingTop2 = getPaddingTop() - this.f42229p3;
            background.setHotspotBounds(i12 + paddingLeft, i16 + paddingTop2, paddingLeft + i13, paddingTop2 + i17);
        }
        drawable.setBounds(i12, i16, i13, i17);
        this.f42188A3 = getPaddingLeft() + (intrinsicWidth / 2) + i16;
    }

    /* JADX INFO: renamed from: J */
    public final void m19845J(MotionEvent motionEvent) {
        setPressed(true);
        Drawable drawable = this.f42219f3;
        if (drawable != null) {
            invalidate(drawable.getBounds());
        }
        SeslSeekBar seslSeekBar = (SeslSeekBar) this;
        seslSeekBar.f42236w3 = true;
        ValueAnimator valueAnimator = seslSeekBar.f42216c4;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        InterfaceC10520e3 interfaceC10520e3 = seslSeekBar.f1098f4;
        if (interfaceC10520e3 != null) {
            interfaceC10520e3.mo5107c();
        }
        m19847L(motionEvent);
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m19846K(int i11) {
        int width = getWidth();
        getPaddingLeft();
        getPaddingRight();
        if (i11 >= getPaddingLeft() && i11 <= width - getPaddingRight()) {
            getPaddingLeft();
        }
        getMax();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX INFO: renamed from: L */
    public final void m19847L(MotionEvent motionEvent) {
        float paddingBottom;
        float f11;
        int min;
        float paddingLeft;
        float f12;
        float f13;
        int min2;
        int i11 = this.f1072c;
        if (i11 == 3 || i11 == 6) {
            int height = getHeight();
            int paddingTop = (height - getPaddingTop()) - getPaddingBottom();
            int iRound = Math.round(motionEvent.getX());
            int iRound2 = height - Math.round(motionEvent.getY());
            if (iRound2 < getPaddingBottom()) {
                paddingBottom = 0.0f;
            } else {
                paddingBottom = iRound2 > height - getPaddingTop() ? 1.0f : (iRound2 - getPaddingBottom()) / paddingTop;
            }
            if (this.f42215b4) {
                float max = super.getMax() - super.getMin();
                float f14 = 1.0f / max;
                if (paddingBottom > 0.0f && paddingBottom < 1.0f) {
                    float f15 = paddingBottom % f14;
                    if (f15 > f14 / 2.0f) {
                        paddingBottom += f14 - f15;
                    }
                }
                f11 = paddingBottom * max;
                min = super.getMin();
            } else {
                float max2 = getMax() - getMin();
                float f16 = 1.0f / max2;
                if (paddingBottom > 0.0f && paddingBottom < 1.0f) {
                    float f17 = paddingBottom % f16;
                    if (f17 > f16 / 2.0f) {
                        paddingBottom += f16 - f17;
                    }
                }
                f11 = paddingBottom * max2;
                min = getMin();
            }
            float f18 = f11 + min + 0.0f;
            float f19 = iRound;
            float f21 = iRound2;
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspot(f19, f21);
            }
            mo684q(Math.round(f18), true, false);
            return;
        }
        int iRound3 = Math.round(motionEvent.getX());
        int iRound4 = Math.round(motionEvent.getY());
        int width = getWidth();
        int paddingLeft2 = (width - getPaddingLeft()) - getPaddingRight();
        if (getLayoutDirection() == 1 && this.f1064W2) {
            if (iRound3 > width - getPaddingRight()) {
                f12 = 0.0f;
            } else if (iRound3 < getPaddingLeft()) {
                f12 = 1.0f;
            } else {
                paddingLeft = getPaddingLeft() + (paddingLeft2 - iRound3);
                f12 = paddingLeft / paddingLeft2;
            }
        } else if (iRound3 < getPaddingLeft()) {
            f12 = 0.0f;
        } else if (iRound3 > width - getPaddingRight()) {
            f12 = 1.0f;
        } else {
            paddingLeft = iRound3 - getPaddingLeft();
            f12 = paddingLeft / paddingLeft2;
        }
        if (this.f42215b4) {
            float max3 = super.getMax() - super.getMin();
            float f22 = 1.0f / max3;
            if (f12 > 0.0f && f12 < 1.0f) {
                float f23 = f12 % f22;
                if (f23 > f22 / 2.0f) {
                    f12 += f22 - f23;
                }
            }
            f13 = f12 * max3;
            min2 = super.getMin();
        } else {
            float max4 = getMax() - getMin();
            float f24 = 1.0f / max4;
            if (f12 > 0.0f && f12 < 1.0f) {
                float f25 = f12 % f24;
                if (f25 > f24 / 2.0f) {
                    f12 += f24 - f25;
                }
            }
            f13 = f12 * max4;
            min2 = getMin();
        }
        float f26 = f13 + min2 + 0.0f;
        float f27 = iRound3;
        float f28 = iRound4;
        Drawable background2 = getBackground();
        if (background2 != null) {
            background2.setHotspot(f27, f28);
        }
        mo684q(Math.round(f26), true, false);
    }

    /* JADX INFO: renamed from: M */
    public final void m19848M() {
        Drawable drawable;
        if (this.f42192E3 == -1 || (drawable = this.f42193F3) == null) {
            return;
        }
        drawable.setTintList(this.f42198K3);
        if (!this.f42203P3) {
            if ((!this.f42215b4 || super.getProgress() <= this.f42192E3 * 1000.0f) && getProgress() <= this.f42192E3) {
                setProgressTintList(this.f42194G3);
                setThumbTintList(this.f42197J3);
            } else {
                setProgressOverlapTintList(this.f42199L3);
                setThumbOverlapTintList(this.f42199L3);
            }
        }
        if (getCurrentDrawable() == null || this.f42192E3 == -1 || this.f42193F3 == null) {
            return;
        }
        this.f42193F3.setBounds(getCurrentDrawable().getBounds());
    }

    /* JADX INFO: renamed from: N */
    public final void m19849N() {
        Drawable drawable = this.f42219f3;
        if (drawable == null) {
            super.setSystemGestureExclusionRects(this.f42237x3);
            return;
        }
        ArrayList arrayList = this.f42238y3;
        arrayList.clear();
        Rect rect = this.f42239z3;
        drawable.copyBounds(rect);
        arrayList.add(rect);
        arrayList.addAll(this.f42237x3);
        super.setSystemGestureExclusionRects(arrayList);
    }

    /* JADX INFO: renamed from: O */
    public final void m19850O() {
        if (this.f1072c != 4) {
            return;
        }
        Drawable drawable = this.f42189B3;
        Rect bounds = getCurrentDrawable().getBounds();
        if (drawable != null) {
            if (this.f1064W2 && getLayoutDirection() == 1) {
                drawable.setBounds(this.f42188A3, bounds.top, getWidth() - getPaddingRight(), bounds.bottom);
            } else {
                drawable.setBounds(getPaddingLeft(), bounds.top, this.f42188A3, bounds.bottom);
            }
        }
        int width = getWidth();
        int height = getHeight();
        Drawable drawable2 = this.f42190C3;
        if (drawable2 != null) {
            float f11 = width / 2.0f;
            float f12 = this.f1074d;
            float f13 = height / 2.0f;
            drawable2.setBounds((int) (f11 - ((f12 * 4.0f) / 2.0f)), (int) (f13 - ((f12 * 22.0f) / 2.0f)), (int) (((4.0f * f12) / 2.0f) + f11), (int) (((f12 * 22.0f) / 2.0f) + f13));
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m19851P(int i11, int i12) {
        int iM19435a;
        int iM19435a2;
        int iM19435a3;
        int iM19435a4;
        int i13 = this.f1072c;
        if (i13 == 3 || i13 == 6) {
            int paddingLeft = (i11 - getPaddingLeft()) - getPaddingRight();
            Drawable currentDrawable = getCurrentDrawable();
            Drawable drawable = this.f42219f3;
            int iMin = Math.min(this.f1087r2, paddingLeft);
            int intrinsicWidth = drawable == null ? 0 : drawable.getIntrinsicWidth();
            if (intrinsicWidth > iMin) {
                iM19435a = (paddingLeft - intrinsicWidth) / 2;
                iM19435a2 = AbstractC10177l0.m19435a(intrinsicWidth, iMin, 2, iM19435a);
            } else {
                int i14 = (paddingLeft - iMin) / 2;
                iM19435a = AbstractC10177l0.m19435a(iMin, intrinsicWidth, 2, i14);
                iM19435a2 = i14;
            }
            if (currentDrawable != null) {
                currentDrawable.setBounds(iM19435a2, 0, paddingLeft - iM19435a2, (i12 - getPaddingBottom()) - getPaddingTop());
            }
            if (drawable != null) {
                m19844I(i12, drawable, getScale(), iM19435a);
                return;
            }
            return;
        }
        int paddingTop = (i12 - getPaddingTop()) - getPaddingBottom();
        Drawable currentDrawable2 = getCurrentDrawable();
        Drawable drawable2 = this.f42219f3;
        int iMin2 = Math.min(this.f1090t2, paddingTop);
        int intrinsicHeight = drawable2 == null ? 0 : drawable2.getIntrinsicHeight();
        if (intrinsicHeight > iMin2) {
            iM19435a4 = (paddingTop - intrinsicHeight) / 2;
            iM19435a3 = AbstractC10177l0.m19435a(intrinsicHeight, iMin2, 2, iM19435a4);
        } else {
            int i15 = (paddingTop - iMin2) / 2;
            iM19435a3 = i15;
            iM19435a4 = AbstractC10177l0.m19435a(iMin2, intrinsicHeight, 2, i15);
        }
        if (currentDrawable2 != null) {
            currentDrawable2.setBounds(0, iM19435a3, (i11 - getPaddingRight()) - getPaddingLeft(), iMin2 + iM19435a3);
        }
        if (drawable2 != null) {
            m19843H(i11, drawable2, getScale(), iM19435a4);
        }
        m19850O();
    }

    /* JADX INFO: renamed from: Q */
    public final void m19852Q(int i11) {
        if (this.f1072c == 1) {
            if (i11 == getMax()) {
                setProgressOverlapTintList(this.f42199L3);
                setThumbOverlapTintList(this.f42199L3);
            } else {
                setProgressTintList(this.f42194G3);
                setThumbTintList(this.f42197J3);
            }
        }
    }

    @Override // androidx.appcompat.widget.SeslProgressBar, android.view.View
    public final void drawableHotspotChanged(float f11, float f12) {
        super.drawableHotspotChanged(f11, f12);
        Drawable drawable = this.f42219f3;
        if (drawable != null) {
            drawable.setHotspot(f11, f12);
        }
    }

    @Override // androidx.appcompat.widget.SeslProgressBar, android.view.View
    public final void drawableStateChanged() {
        Drawable drawable;
        super.drawableStateChanged();
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            float f11 = this.f42233t3;
            if (f11 < 1.0f) {
                int i11 = isEnabled() ? ScoverState.TYPE_NFC_SMART_COVER : (int) (f11 * 255.0f);
                progressDrawable.setAlpha(i11);
                Drawable drawable2 = this.f42193F3;
                if (drawable2 != null) {
                    drawable2.setAlpha(i11);
                }
            }
        }
        if (this.f42219f3 != null && this.f42222i3) {
            if (isEnabled()) {
                this.f42219f3.setTintList(this.f42197J3);
                m19848M();
            } else {
                this.f42219f3.setTintList(null);
            }
        }
        if (this.f42206S3 && progressDrawable != null && progressDrawable.isStateful() && (drawable = this.f42193F3) != null) {
            drawable.setState(getDrawableState());
        }
        Drawable drawable3 = this.f42219f3;
        if (drawable3 != null && drawable3.isStateful() && drawable3.setState(getDrawableState())) {
            invalidateDrawable(drawable3);
        }
        Drawable drawable4 = this.f42224k3;
        if (drawable4 != null && drawable4.isStateful() && drawable4.setState(getDrawableState())) {
            invalidateDrawable(drawable4);
        }
    }

    @Override // androidx.appcompat.widget.SeslProgressBar, android.view.View
    public CharSequence getAccessibilityClassName() {
        Log.d("SeslAbsSeekBar", "Stack:", new Throwable("stack dump"));
        return AbsSeekBar.class.getName();
    }

    public int getKeyProgressIncrement() {
        return this.f42232s3;
    }

    @Override // androidx.appcompat.widget.SeslProgressBar
    public synchronized int getMax() {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f42215b4 ? Math.round(super.getMax() / 1000.0f) : super.getMax();
    }

    @Override // androidx.appcompat.widget.SeslProgressBar
    public synchronized int getMin() {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f42215b4 ? Math.round(super.getMin() / 1000.0f) : super.getMin();
    }

    @Override // androidx.appcompat.widget.SeslProgressBar
    public synchronized int getProgress() {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f42215b4 ? Math.round(super.getProgress() / 1000.0f) : super.getProgress();
    }

    public boolean getSplitTrack() {
        return this.f42230q3;
    }

    public Drawable getThumb() {
        return this.f42219f3;
    }

    public Rect getThumbBounds() {
        Drawable drawable = this.f42219f3;
        if (drawable != null) {
            return drawable.getBounds();
        }
        return null;
    }

    public int getThumbHeight() {
        return this.f42219f3.getIntrinsicHeight();
    }

    public int getThumbOffset() {
        return this.f42229p3;
    }

    public ColorStateList getThumbTintList() {
        return this.f42220g3;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f42221h3;
    }

    public Drawable getTickMark() {
        return this.f42224k3;
    }

    public ColorStateList getTickMarkTintList() {
        return this.f42225l3;
    }

    public PorterDuff.Mode getTickMarkTintMode() {
        return this.f42226m3;
    }

    @Override // androidx.appcompat.widget.SeslProgressBar
    /* JADX INFO: renamed from: h */
    public final void mo676h(Canvas canvas) {
        int iMax;
        int max;
        Drawable drawable = this.f42219f3;
        Rect rect = this.f42218e3;
        if (drawable == null || !this.f42230q3) {
            super.mo676h(canvas);
            m19840C(canvas);
        } else {
            Rect rectM19805a = AbstractC10518e1.m19805a(drawable);
            drawable.copyBounds(rect);
            rect.offset(getPaddingLeft() - this.f42229p3, getPaddingTop());
            rect.left += rectM19805a.left;
            rect.right -= rectM19805a.right;
            int iSave = canvas.save();
            canvas.clipRect(rect, Region.Op.DIFFERENCE);
            super.mo676h(canvas);
            m19840C(canvas);
            canvas.restoreToCount(iSave);
        }
        if (this.f42192E3 == -1 || this.f42193F3 == null) {
            return;
        }
        canvas.save();
        if (this.f1064W2 && getLayoutDirection() == 1) {
            canvas.translate(getWidth() - getPaddingRight(), getPaddingTop());
            canvas.scale(-1.0f, 1.0f);
        } else {
            canvas.translate(getPaddingLeft(), getPaddingTop());
        }
        Rect bounds = this.f42193F3.getBounds();
        this.f42193F3.copyBounds(rect);
        if (this.f42215b4) {
            iMax = Math.max(super.getProgress(), (int) (this.f42192E3 * 1000.0f));
            max = super.getMax();
        } else {
            iMax = Math.max(getProgress(), this.f42192E3);
            max = getMax();
        }
        int min = getMin();
        float f11 = (iMax - min) / (max - min);
        int i11 = this.f1072c;
        if (i11 == 3 || i11 == 6) {
            rect.bottom = (int) (bounds.bottom - (bounds.height() * f11));
        } else {
            rect.left = (int) ((bounds.width() * f11) + bounds.left);
        }
        canvas.clipRect(rect);
        if (this.f42196I3.getDefaultColor() != this.f42198K3.getDefaultColor()) {
            this.f42193F3.draw(canvas);
        }
        canvas.restore();
    }

    @Override // androidx.appcompat.widget.SeslProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f42219f3;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f42224k3;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.SeslProgressBar
    /* JADX INFO: renamed from: m */
    public void mo680m(int i11, float f11, boolean z9) {
        int i12 = (int) (10000.0f * f11);
        AnimatorSet animatorSet = this.f42201N3;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.f42201N3.cancel();
        }
        this.f42202O3 = i12;
        super.mo680m(i11, f11, z9);
        Drawable drawable = this.f42219f3;
        if (drawable != null) {
            m19843H(getWidth(), drawable, f11, Integer.MIN_VALUE);
            invalidate();
        }
        if (z9 && this.f1072c == 8) {
            performHapticFeedback(AbstractC12433hb.m21947a(41));
            return;
        }
        if (z9 && this.f42205R3) {
            int i13 = this.f1072c;
            if (i13 == 5 || i13 == 0 || i13 == 6 || i13 == 3) {
                if (i11 == getMin() || i11 == getMax()) {
                    performHapticFeedback(AbstractC12433hb.m21947a(41));
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.SeslProgressBar
    /* JADX INFO: renamed from: n */
    public final void mo681n(float f11, int i11) {
        Drawable drawable;
        if (i11 != 16908301 || (drawable = this.f42219f3) == null) {
            return;
        }
        m19843H(getWidth(), drawable, f11, Integer.MIN_VALUE);
        invalidate();
    }

    @Override // androidx.appcompat.widget.SeslProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) getParent();
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
        }
    }

    @Override // androidx.appcompat.widget.SeslProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
            int hoverPopupType = getHoverPopupType();
            if (m19837F(hoverPopupType) && this.f42207T3 != hoverPopupType) {
                this.f42207T3 = hoverPopupType;
                setHoverPopupGravity(12849);
                int measuredHeight = getMeasuredHeight() / 2;
                Object objM22033d = AbstractC12522mb.m22033d(this);
                Class cls = Integer.TYPE;
                Method methodM21106e = AbstractC11804m6.m21106e("com.samsung.android.widget.SemHoverPopupWindow", "hidden_setOffset", cls, cls);
                if (methodM21106e != null) {
                    AbstractC11804m6.m21109h(objM22033d, methodM21106e, 0, Integer.valueOf(measuredHeight));
                }
                Object objM22033d2 = AbstractC12522mb.m22033d(this);
                Method methodM21106e2 = AbstractC11804m6.m21106e("com.samsung.android.widget.SemHoverPopupWindow", "hidden_setHoverDetectTime", cls);
                if (methodM21106e2 != null) {
                    AbstractC11804m6.m21109h(objM22033d2, methodM21106e2, 200);
                }
            }
            if (this.f1072c == 4) {
                this.f42189B3.draw(canvas);
                this.f42190C3.draw(canvas);
            }
            if (this.f42219f3 != null) {
                int iSave = canvas.save();
                int i11 = this.f1072c;
                if (i11 == 3 || i11 == 6) {
                    canvas.translate(getPaddingLeft(), getPaddingTop() - this.f42229p3);
                } else {
                    canvas.translate(getPaddingLeft() - this.f42229p3, getPaddingTop());
                }
                this.f42219f3.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    public final void onDrawForeground(Canvas canvas) {
        SeslStrokeDrawable seslStrokeDrawableM21798d;
        Drawable currentDrawable;
        float fHeight;
        Drawable foreground = getForeground();
        if (foreground != null && (seslStrokeDrawableM21798d = C12263a.m21798d(this)) != null && (currentDrawable = getCurrentDrawable()) != null) {
            Rect bounds = currentDrawable.getBounds();
            float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sesl_seekbar_focus_stroke_height);
            float dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.sesl_seekbar_focus_stroke_horizontal_padding);
            int i11 = this.f1072c;
            if (i11 == 3 || i11 == 6) {
                fHeight = dimensionPixelSize2;
                dimensionPixelSize2 = (dimensionPixelSize - bounds.width()) / 2.0f;
            } else {
                fHeight = (dimensionPixelSize - bounds.height()) / 2.0f;
            }
            int iRound = Math.round((getPaddingLeft() + bounds.left) - dimensionPixelSize2);
            int iRound2 = Math.round((getPaddingTop() + bounds.top) - fHeight);
            int iRound3 = Math.round(getPaddingLeft() + bounds.right + dimensionPixelSize2);
            int iRound4 = Math.round(getPaddingTop() + bounds.bottom + fHeight);
            Rect rect = this.f42218e3;
            rect.set(iRound, iRound2, iRound3, iRound4);
            foreground.setBounds(rect);
            seslStrokeDrawableM21798d.m838p(dimensionPixelSize / 2.0f);
        }
        super.onDrawForeground(canvas);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        Drawable background;
        Drawable background2;
        int action = motionEvent.getAction();
        int x2 = (int) motionEvent.getX();
        motionEvent.getY();
        if (action == 7) {
            m19846K(x2);
            if (m19837F(getHoverPopupType())) {
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                Object objM22033d = AbstractC12522mb.m22033d(this);
                Class cls = Integer.TYPE;
                Method methodM21108g = AbstractC11804m6.m21108g("com.samsung.android.widget.SemHoverPopupWindow", "setHoveringPoint", cls, cls);
                if (methodM21108g != null) {
                    AbstractC11804m6.m21109h(objM22033d, methodM21108g, Integer.valueOf(rawX), Integer.valueOf(rawY));
                }
                Object objM22033d2 = AbstractC12522mb.m22033d(this);
                Method methodM21106e = AbstractC11804m6.m21106e("com.samsung.android.widget.SemHoverPopupWindow", "hidden_update", new Class[0]);
                if (methodM21106e != null) {
                    AbstractC11804m6.m21109h(objM22033d2, methodM21106e, new Object[0]);
                }
            }
        } else if (action == 9) {
            m19846K(x2);
            SeslSeekBar seslSeekBar = (SeslSeekBar) this;
            if (seslSeekBar.isEnabled() && (background = seslSeekBar.getBackground()) != null && background.isStateful()) {
                background.setState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled});
            }
        } else if (action == 10 && (background2 = ((SeslSeekBar) this).getBackground()) != null && background2.isStateful()) {
            background2.setState(new int[]{android.R.attr.state_enabled});
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.SeslProgressBar, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (isEnabled()) {
            int progress = getProgress();
            if (progress > getMin()) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            }
            if (progress < getMax()) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0029  */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:23:0x0035  */
    /* JADX WARN: Code duplicated, block: B:24:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0063  */
    /* JADX WARN: Code duplicated, block: B:42:0x0068  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f A[RETURN] */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i11, KeyEvent keyEvent) {
        int progress;
        int progress2;
        if (isEnabled()) {
            int i12 = this.f42232s3;
            int i13 = this.f1072c;
            if (i13 == 3 || i13 == 6) {
                if (i11 == 19) {
                    if (getLayoutDirection() == 1) {
                        i12 = -i12;
                    }
                    if (this.f42215b4) {
                        progress = Math.round((getProgress() + i12) * 1000.0f);
                    } else {
                        progress = i12 + getProgress();
                    }
                    if (mo684q(progress, true, true)) {
                        return true;
                    }
                } else {
                    if (i11 == 20 || i11 == 69) {
                        i12 = -i12;
                    } else if (i11 == 70 || i11 == 81) {
                    }
                    if (getLayoutDirection() == 1) {
                        i12 = -i12;
                    }
                    if (this.f42215b4) {
                        progress = Math.round((getProgress() + i12) * 1000.0f);
                    } else {
                        progress = i12 + getProgress();
                    }
                    if (mo684q(progress, true, true)) {
                        return true;
                    }
                }
            } else if (i11 == 21) {
                i12 = -i12;
                if (getLayoutDirection() == 1) {
                    i12 = -i12;
                }
                if (this.f42215b4) {
                    progress2 = Math.round((getProgress() + i12) * 1000.0f);
                } else {
                    progress2 = i12 + getProgress();
                }
                if (mo684q(progress2, true, true)) {
                    return true;
                }
            } else if (i11 == 22) {
                if (getLayoutDirection() == 1) {
                    i12 = -i12;
                }
                if (this.f42215b4) {
                    progress2 = Math.round((getProgress() + i12) * 1000.0f);
                } else {
                    progress2 = i12 + getProgress();
                }
                if (mo684q(progress2, true, true)) {
                    return true;
                }
            } else {
                if (i11 == 69) {
                    i12 = -i12;
                } else if (i11 == 70 || i11 == 81) {
                }
                if (getLayoutDirection() == 1) {
                    i12 = -i12;
                }
                if (this.f42215b4) {
                    progress2 = Math.round((getProgress() + i12) * 1000.0f);
                } else {
                    progress2 = i12 + getProgress();
                }
                if (mo684q(progress2, true, true)) {
                    return true;
                }
            }
        }
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.appcompat.widget.SeslProgressBar, android.view.View
    public final synchronized void onMeasure(int i11, int i12) {
        int iMax;
        int iMax2;
        try {
            Drawable currentDrawable = getCurrentDrawable();
            if (currentDrawable != null) {
                int i13 = this.f1072c;
                if (i13 == 3 || i13 == 6) {
                    Drawable drawable = this.f42219f3;
                    int intrinsicHeight = drawable == null ? 0 : drawable.getIntrinsicHeight();
                    int iMax3 = Math.max(this.f1086q2, Math.min(this.f1087r2, currentDrawable.getIntrinsicHeight()));
                    iMax = Math.max(this.f1089s2, Math.min(this.f1090t2, currentDrawable.getIntrinsicWidth()));
                    iMax2 = Math.max(intrinsicHeight, iMax3);
                } else {
                    Drawable drawable2 = this.f42219f3;
                    int intrinsicHeight2 = drawable2 == null ? 0 : drawable2.getIntrinsicHeight();
                    iMax2 = Math.max(this.f1086q2, Math.min(this.f1087r2, currentDrawable.getIntrinsicWidth()));
                    iMax = Math.max(intrinsicHeight2, Math.max(this.f1089s2, Math.min(this.f1090t2, currentDrawable.getIntrinsicHeight())));
                }
            } else {
                iMax = 0;
                iMax2 = 0;
            }
            setMeasuredDimension(View.resolveSizeAndState(getPaddingLeft() + getPaddingRight() + iMax2, i11, 0), View.resolveSizeAndState(getPaddingTop() + getPaddingBottom() + iMax, i12, 0));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i11) {
        super.onRtlPropertiesChanged(i11);
        Drawable drawable = this.f42219f3;
        if (drawable != null) {
            m19843H(getWidth(), drawable, getScale(), Integer.MIN_VALUE);
            invalidate();
        }
    }

    @Override // androidx.appcompat.widget.SeslProgressBar, android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        mo690w(i11, i12);
        m19851P(i11, i12);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00c9  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i11;
        boolean zBooleanValue = false;
        if (!this.f42231r3 || !isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f42200M3 = false;
            int i12 = this.f1072c;
            if (i12 == 5 || i12 == 6 || i12 == 0) {
                this.f42235v3 = motionEvent.getX();
                this.f42191D3 = motionEvent.getY();
            } else {
                Method method = null;
                try {
                    method = View.class.getMethod("hidden_isInScrollingContainer", null);
                } catch (NoSuchMethodException unused) {
                }
                if (method != null) {
                    Object objM21109h = AbstractC11804m6.m21109h(this, method, new Object[0]);
                    if (objM21109h instanceof Boolean) {
                        zBooleanValue = ((Boolean) objM21109h).booleanValue();
                    }
                }
                if (zBooleanValue) {
                    this.f42235v3 = motionEvent.getX();
                    this.f42191D3 = motionEvent.getY();
                } else {
                    m19845J(motionEvent);
                }
            }
        } else {
            if (action == 1) {
                if (this.f42200M3) {
                    this.f42200M3 = false;
                }
                if (this.f42236w3) {
                    m19847L(motionEvent);
                    mo692G();
                    setPressed(false);
                } else {
                    SeslSeekBar seslSeekBar = (SeslSeekBar) this;
                    seslSeekBar.f42236w3 = true;
                    ValueAnimator valueAnimator = seslSeekBar.f42216c4;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    InterfaceC10520e3 interfaceC10520e3 = seslSeekBar.f1098f4;
                    if (interfaceC10520e3 != null) {
                        interfaceC10520e3.mo5107c();
                    }
                    m19847L(motionEvent);
                    mo692G();
                }
                invalidate();
                return true;
            }
            if (action == 2) {
                this.f42200M3 = true;
                if (this.f42236w3) {
                    m19847L(motionEvent);
                    return true;
                }
                float x2 = motionEvent.getX();
                float y6 = motionEvent.getY();
                int i13 = this.f1072c;
                int i14 = this.f42234u3;
                if ((i13 != 3 && i13 != 6 && Math.abs(x2 - this.f42235v3) > i14) || (((i11 = this.f1072c) == 3 || i11 == 6) && Math.abs(y6 - this.f42191D3) > i14)) {
                    m19845J(motionEvent);
                    return true;
                }
            } else if (action == 3) {
                this.f42200M3 = false;
                if (this.f42236w3) {
                    mo692G();
                    setPressed(false);
                }
                invalidate();
                return true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i11, Bundle bundle) {
        boolean z9;
        boolean z11;
        if (!super.performAccessibilityAction(i11, bundle)) {
            if (isEnabled()) {
                if (i11 == 4096 || i11 == 8192) {
                    synchronized (this) {
                        z9 = this.f1039C2;
                    }
                    if (!z9 && isEnabled()) {
                        int iMax = Math.max(1, Math.round((getMax() - getMin()) / 20.0f));
                        if (i11 == 8192) {
                            iMax = -iMax;
                        }
                        if (mo684q(this.f42215b4 ? Math.round((getProgress() + iMax) * 1000.0f) : getProgress() + iMax, true, true)) {
                        }
                    }
                } else if (i11 == 16908349) {
                    synchronized (this) {
                        z11 = this.f1039C2;
                    }
                    if (!z11 && isEnabled() && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                        float f11 = bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE");
                        return mo684q(this.f42215b4 ? Math.round(f11 * 1000.0f) : (int) f11, true, true);
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // androidx.appcompat.widget.SeslProgressBar
    /* JADX INFO: renamed from: q */
    public final boolean mo684q(int i11, boolean z9, boolean z11) {
        boolean zMo684q = super.mo684q(i11, z9, z11);
        m19852Q(i11);
        m19848M();
        return zMo684q;
    }

    public void setKeyProgressIncrement(int i11) {
        if (i11 < 0) {
            i11 = -i11;
        }
        this.f42232s3 = i11;
    }

    @Override // androidx.appcompat.widget.SeslProgressBar
    public synchronized void setMax(int i11) {
        try {
            if (this.f42215b4) {
                i11 = Math.round(i11 * 1000.0f);
            }
            super.setMax(i11);
            int max = getMax() - getMin();
            int i12 = this.f42232s3;
            if (i12 == 0 || max / i12 > 20) {
                setKeyProgressIncrement(Math.max(1, Math.round(max / 20.0f)));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // androidx.appcompat.widget.SeslProgressBar
    public synchronized void setMin(int i11) {
        try {
            if (this.f42215b4) {
                i11 = Math.round(i11 * 1000.0f);
            }
            super.setMin(i11);
            int max = getMax() - getMin();
            int i12 = this.f42232s3;
            if (i12 == 0 || max / i12 > 20) {
                setKeyProgressIncrement(Math.max(1, Math.round(max / 20.0f)));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // androidx.appcompat.widget.SeslProgressBar
    public void setMode(int i11) {
        AbstractC10564n2 abstractC10564n2 = this;
        if (abstractC10564n2.f1072c == i11 && abstractC10564n2.f42208U3) {
            Log.w("SeslAbsSeekBar", "Seekbar mode is already set. Do not call this method redundant");
            return;
        }
        super.setMode(i11);
        abstractC10564n2.f42217d4 = 0.0f;
        if (i11 == 0) {
            abstractC10564n2.setProgressTintList(abstractC10564n2.f42194G3);
            abstractC10564n2.setThumbTintList(abstractC10564n2.f42197J3);
        } else if (i11 == 1) {
            abstractC10564n2.m19852Q(abstractC10564n2.getProgress());
        } else if (i11 == 3) {
            abstractC10564n2.setThumb(abstractC10564n2.getContext().getResources().getDrawable(abstractC10564n2.f42204Q3 ? R.drawable.sesl_scrubber_control_anim_light : R.drawable.sesl_scrubber_control_anim_dark));
            abstractC10564n2.setBackgroundResource(R.drawable.sesl_seek_bar_background_borderless);
        } else if (i11 != 4) {
            ColorStateList colorStateList = abstractC10564n2.f42195H3;
            ColorStateList colorStateList2 = abstractC10564n2.f42196I3;
            if (i11 == 5) {
                float f11 = abstractC10564n2.f42211X3;
                int i12 = abstractC10564n2.f42212Y3;
                float f12 = i12;
                C10549k2 c10549k2 = new C10549k2(abstractC10564n2, f11, f12, colorStateList2, false);
                abstractC10564n2 = this;
                C10549k2 c10549k3 = new C10549k2(abstractC10564n2, f11, f12, colorStateList, false);
                C10549k2 c10549k4 = new C10549k2(abstractC10564n2, f11, f12, abstractC10564n2.f42194G3, false);
                C6468a c6468a = new C6468a(new C10559m2(abstractC10564n2, abstractC10564n2.f42214a4, abstractC10564n2.f42197J3, false));
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c10549k2, new ClipDrawable(c10549k3, 19, 1), new ClipDrawable(c10549k4, 19, 1)});
                layerDrawable.setPaddingMode(1);
                layerDrawable.setId(0, android.R.id.background);
                layerDrawable.setId(1, android.R.id.secondaryProgress);
                layerDrawable.setId(2, android.R.id.progress);
                abstractC10564n2.setProgressDrawable(layerDrawable);
                abstractC10564n2.setThumb(c6468a);
                abstractC10564n2.setBackgroundResource(R.drawable.sesl_seekbar_background_borderless_expand);
                if (abstractC10564n2.getMaxHeight() > i12) {
                    abstractC10564n2.setMaxHeight(i12);
                }
                abstractC10564n2.f42217d4 = abstractC10564n2.getContext().getResources().getDimension(R.dimen.sesl_seekbar_level_progress_padding_start_end);
            } else if (i11 == 6) {
                float f13 = abstractC10564n2.f42209V3;
                int i13 = abstractC10564n2.f42210W3;
                float f14 = i13;
                C10549k2 c10549k5 = new C10549k2(abstractC10564n2, f13, f14, colorStateList2, true);
                abstractC10564n2 = this;
                C10549k2 c10549k6 = new C10549k2(abstractC10564n2, f13, f14, colorStateList, true);
                C10549k2 c10549k7 = new C10549k2(abstractC10564n2, f13, f14, abstractC10564n2.f42194G3, true);
                C6468a c6468a2 = new C6468a(new C10559m2(abstractC10564n2, abstractC10564n2.f42213Z3, abstractC10564n2.f42197J3, true));
                LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{c10549k5, new ClipDrawable(c10549k6, 81, 2), new ClipDrawable(c10549k7, 81, 2)});
                layerDrawable2.setPaddingMode(1);
                layerDrawable2.setId(0, android.R.id.background);
                layerDrawable2.setId(1, android.R.id.secondaryProgress);
                layerDrawable2.setId(2, android.R.id.progress);
                abstractC10564n2.setProgressDrawable(layerDrawable2);
                abstractC10564n2.setThumb(c6468a2);
                abstractC10564n2.setBackgroundResource(R.drawable.sesl_seekbar_background_borderless_expand);
                if (abstractC10564n2.getMaxWidth() > i13) {
                    abstractC10564n2.setMaxWidth(i13);
                }
            } else if (i11 == 8) {
                abstractC10564n2.f42217d4 = abstractC10564n2.getContext().getResources().getDimension(R.dimen.sesl_seekbar_level_progress_padding_start_end);
                abstractC10564n2.setProgressDrawable(abstractC10564n2.getContext().getDrawable(R.drawable.sesl_level_seekbar_progress));
                abstractC10564n2.setTickMark(abstractC10564n2.getContext().getDrawable(R.drawable.sesl_level_seekbar_tick_mark));
                abstractC10564n2.setThumb(abstractC10564n2.getContext().getDrawable(R.drawable.sesl_level_seekbar_thumb));
            }
        } else {
            abstractC10564n2.f42189B3 = abstractC10564n2.getContext().getResources().getDrawable(R.drawable.sesl_split_seekbar_primary_progress);
            abstractC10564n2.f42190C3 = abstractC10564n2.getContext().getResources().getDrawable(R.drawable.sesl_split_seekbar_vertical_bar);
            abstractC10564n2.m19850O();
        }
        abstractC10564n2.invalidate();
        abstractC10564n2.f42208U3 = true;
    }

    @Deprecated
    public void setOverlapBackgroundForDualColor(int i11) {
        ColorStateList colorStateListM19836B = m19836B(i11);
        if (!colorStateListM19836B.equals(this.f42198K3)) {
            this.f42198K3 = colorStateListM19836B;
        }
        this.f42199L3 = this.f42198K3;
        this.f42203P3 = true;
    }

    public void setOverlapPointForDualColor(int i11) {
        AbstractC10564n2 abstractC10564n2;
        if (i11 >= getMax()) {
            return;
        }
        this.f42206S3 = true;
        this.f42192E3 = i11;
        if (i11 == -1) {
            setProgressTintList(this.f42194G3);
            setThumbTintList(this.f42197J3);
            abstractC10564n2 = this;
        } else {
            if (this.f42193F3 == null) {
                int i12 = this.f1072c;
                if (i12 == 5) {
                    abstractC10564n2 = this;
                    abstractC10564n2.f42193F3 = new C10549k2(this, this.f42211X3, this.f42212Y3, this.f42198K3, false);
                } else {
                    abstractC10564n2 = this;
                    int i13 = abstractC10564n2.f42210W3;
                    int i14 = abstractC10564n2.f42209V3;
                    if (i12 == 6) {
                        abstractC10564n2.f42193F3 = new C10549k2(abstractC10564n2, i14, i13, abstractC10564n2.f42198K3, true);
                    } else if (i12 == 0) {
                        abstractC10564n2.f42193F3 = new C10549k2(abstractC10564n2, i14, i13, abstractC10564n2.f42198K3, false);
                    } else if (abstractC10564n2.getProgressDrawable() != null && abstractC10564n2.getProgressDrawable().getConstantState() != null) {
                        abstractC10564n2.f42193F3 = abstractC10564n2.getProgressDrawable().getConstantState().newDrawable().mutate();
                    }
                }
            } else {
                abstractC10564n2 = this;
            }
            abstractC10564n2.m19848M();
        }
        abstractC10564n2.invalidate();
    }

    @Override // androidx.appcompat.widget.SeslProgressBar
    public synchronized void setProgress(int i11) {
        try {
            if (this.f42215b4) {
                i11 = Math.round(i11 * 1000.0f);
            }
            super.setProgress(i11);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // androidx.appcompat.widget.SeslProgressBar
    public void setProgressDrawable(Drawable drawable) {
        super.setProgressDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.SeslProgressBar
    public void setProgressTintList(ColorStateList colorStateList) {
        super.setProgressTintList(colorStateList);
        this.f42194G3 = colorStateList;
    }

    public void setSeamless(boolean z9) {
        if (this.f42215b4 != z9) {
            this.f42215b4 = z9;
            if (z9) {
                super.setMax(Math.round(super.getMax() * 1000.0f));
                super.setMin(Math.round(super.getMin() * 1000.0f));
                super.setProgress(Math.round(super.getProgress() * 1000.0f));
                super.setSecondaryProgress(Math.round(super.getSecondaryProgress() * 1000.0f));
                return;
            }
            super.setProgress(Math.round(super.getProgress() / 1000.0f));
            super.setSecondaryProgress(Math.round(super.getSecondaryProgress() / 1000.0f));
            super.setMax(Math.round(super.getMax() / 1000.0f));
            super.setMin(Math.round(super.getMin() / 1000.0f));
        }
    }

    @Override // androidx.appcompat.widget.SeslProgressBar
    public synchronized void setSecondaryProgress(int i11) {
        try {
            if (this.f42215b4) {
                i11 = Math.round(i11 * 1000.0f);
            }
            super.setSecondaryProgress(i11);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setSplitTrack(boolean z9) {
        this.f42230q3 = z9;
        invalidate();
    }

    @Override // android.view.View
    public void setSystemGestureExclusionRects(List<Rect> list) {
        AbstractC10299x.m19558a(list, "rects must not be null");
        this.f42237x3 = list;
        m19849N();
    }

    public void setThumb(Drawable drawable) {
        boolean z9;
        Drawable drawable2 = this.f42219f3;
        if (drawable2 == null || drawable == drawable2) {
            z9 = false;
        } else {
            drawable2.setCallback(null);
            z9 = true;
        }
        if (drawable != null) {
            drawable.setCallback(this);
            if (canResolveLayoutDirection()) {
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                drawable.setLayoutDirection(getLayoutDirection());
            }
            int i11 = this.f1072c;
            if (i11 == 3 || i11 == 6) {
                this.f42229p3 = drawable.getIntrinsicHeight() / 2;
            } else {
                this.f42229p3 = drawable.getIntrinsicWidth() / 2;
            }
            if (z9 && (drawable.getIntrinsicWidth() != this.f42219f3.getIntrinsicWidth() || drawable.getIntrinsicHeight() != this.f42219f3.getIntrinsicHeight())) {
                requestLayout();
            }
        }
        this.f42219f3 = drawable;
        m19853z();
        invalidate();
        if (z9) {
            m19851P(getWidth(), getHeight());
            if (drawable == null || !drawable.isStateful()) {
                return;
            }
            drawable.setState(getDrawableState());
        }
    }

    public void setThumbOffset(int i11) {
        this.f42229p3 = i11;
        invalidate();
    }

    public void setThumbTintColor(int i11) {
        ColorStateList colorStateListM19836B = m19836B(i11);
        if (colorStateListM19836B.equals(this.f42197J3)) {
            return;
        }
        this.f42197J3 = colorStateListM19836B;
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f42220g3 = colorStateList;
        this.f42222i3 = true;
        m19853z();
        this.f42197J3 = colorStateList;
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f42221h3 = mode;
        this.f42223j3 = true;
        m19853z();
    }

    public void setTickMark(Drawable drawable) {
        Drawable drawable2 = this.f42224k3;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f42224k3 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            drawable.setLayoutDirection(getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(getDrawableState());
            }
            m19839A();
        }
        invalidate();
    }

    public void setTickMarkTintList(ColorStateList colorStateList) {
        this.f42225l3 = colorStateList;
        this.f42227n3 = true;
        m19839A();
    }

    public void setTickMarkTintMode(PorterDuff.Mode mode) {
        this.f42226m3 = mode;
        this.f42228o3 = true;
        m19839A();
    }

    @Override // androidx.appcompat.widget.SeslProgressBar, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return (drawable instanceof RippleDrawable) || drawable == this.f42219f3 || drawable == this.f42224k3 || super.verifyDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.SeslProgressBar
    /* JADX INFO: renamed from: w */
    public final void mo690w(int i11, int i12) {
        super.mo690w(i11, i12);
        m19851P(i11, i12);
        if (getCurrentDrawable() == null || this.f42192E3 == -1 || this.f42193F3 == null) {
            return;
        }
        this.f42193F3.setBounds(getCurrentDrawable().getBounds());
    }

    /* JADX INFO: renamed from: z */
    public final void m19853z() {
        Drawable drawable = this.f42219f3;
        if (drawable != null) {
            if (this.f42222i3 || this.f42223j3) {
                Drawable drawableMutate = drawable.mutate();
                this.f42219f3 = drawableMutate;
                if (this.f42222i3) {
                    drawableMutate.setTintList(this.f42220g3);
                }
                if (this.f42223j3) {
                    this.f42219f3.setTintMode(this.f42221h3);
                }
                if (this.f42219f3.isStateful()) {
                    this.f42219f3.setState(getDrawableState());
                }
            }
        }
    }
}
