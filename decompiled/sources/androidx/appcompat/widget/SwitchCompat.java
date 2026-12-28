package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.PathInterpolator;
import android.widget.CompoundButton;
import androidx.core.oneui.graphics.drawable.SeslStrokeDrawable;
import java.util.WeakHashMap;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p083d4.C3865c0;
import p179h.AbstractC5200a;
import p279l6.C6622b;
import p306m8.C7238b;
import p336o4.C7801h;
import p386q4.C8513h;
import p411r.C8810a;
import p491v.AbstractC10518e1;
import p491v.AbstractC10570o3;
import p491v.AnimationAnimationListenerC10560m3;
import p491v.C10565n3;
import p491v.C10587s0;
import p491v.C10611x;
import p522w9.AbstractC11227oc;
import p522w9.AbstractC11411yc;
import p545x9.AbstractC11782k8;
import p545x9.AbstractC11792l6;
import p578y9.AbstractC12433hb;
import p578y9.AbstractC12522mb;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* JADX INFO: renamed from: U2 */
    public static final int[] f1116U2;

    /* JADX INFO: renamed from: A2 */
    public int f1117A2;

    /* JADX INFO: renamed from: B2 */
    public int f1118B2;

    /* JADX INFO: renamed from: C2 */
    public int f1119C2;

    /* JADX INFO: renamed from: D2 */
    public int f1120D2;

    /* JADX INFO: renamed from: E2 */
    public int f1121E2;

    /* JADX INFO: renamed from: F2 */
    public final TextPaint f1122F2;

    /* JADX INFO: renamed from: G2 */
    public final ColorStateList f1123G2;

    /* JADX INFO: renamed from: H */
    public PorterDuff.Mode f1124H;

    /* JADX INFO: renamed from: H2 */
    public StaticLayout f1125H2;

    /* JADX INFO: renamed from: I2 */
    public StaticLayout f1126I2;

    /* JADX INFO: renamed from: J2 */
    public final C8810a f1127J2;

    /* JADX INFO: renamed from: K2 */
    public C10565n3 f1128K2;

    /* JADX INFO: renamed from: L */
    public boolean f1129L;

    /* JADX INFO: renamed from: L2 */
    public C10611x f1130L2;

    /* JADX INFO: renamed from: M */
    public boolean f1131M;

    /* JADX INFO: renamed from: M2 */
    public C8513h f1132M2;

    /* JADX INFO: renamed from: N2 */
    public final Rect f1133N2;

    /* JADX INFO: renamed from: O2 */
    public Drawable f1134O2;

    /* JADX INFO: renamed from: P2 */
    public Drawable f1135P2;

    /* JADX INFO: renamed from: Q */
    public LayerDrawable f1136Q;

    /* JADX INFO: renamed from: Q2 */
    public String f1137Q2;

    /* JADX INFO: renamed from: R2 */
    public String f1138R2;

    /* JADX INFO: renamed from: S2 */
    public final PathInterpolator f1139S2;

    /* JADX INFO: renamed from: T2 */
    public int f1140T2;

    /* JADX INFO: renamed from: V1 */
    public SeslStrokeDrawable f1141V1;

    /* JADX INFO: renamed from: a */
    public Drawable f1142a;

    /* JADX INFO: renamed from: b */
    public ColorStateList f1143b;

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode f1144c;

    /* JADX INFO: renamed from: d */
    public boolean f1145d;

    /* JADX INFO: renamed from: e */
    public boolean f1146e;

    /* JADX INFO: renamed from: f */
    public Drawable f1147f;

    /* JADX INFO: renamed from: h2 */
    public int f1148h2;

    /* JADX INFO: renamed from: i2 */
    public int f1149i2;

    /* JADX INFO: renamed from: j2 */
    public int f1150j2;

    /* JADX INFO: renamed from: k2 */
    public int f1151k2;

    /* JADX INFO: renamed from: l2 */
    public int f1152l2;

    /* JADX INFO: renamed from: m2 */
    public boolean f1153m2;

    /* JADX INFO: renamed from: n2 */
    public CharSequence f1154n2;

    /* JADX INFO: renamed from: o2 */
    public CharSequence f1155o2;

    /* JADX INFO: renamed from: p2 */
    public CharSequence f1156p2;

    /* JADX INFO: renamed from: q2 */
    public CharSequence f1157q2;

    /* JADX INFO: renamed from: r2 */
    public boolean f1158r2;

    /* JADX INFO: renamed from: s */
    public ColorStateList f1159s;

    /* JADX INFO: renamed from: s2 */
    public int f1160s2;

    /* JADX INFO: renamed from: t2 */
    public final int f1161t2;

    /* JADX INFO: renamed from: u2 */
    public float f1162u2;

    /* JADX INFO: renamed from: v2 */
    public float f1163v2;

    /* JADX INFO: renamed from: w2 */
    public final VelocityTracker f1164w2;

    /* JADX INFO: renamed from: x2 */
    public float f1165x2;

    /* JADX INFO: renamed from: y2 */
    public int f1166y2;

    /* JADX INFO: renamed from: z2 */
    public int f1167z2;

    static {
        new C6622b(Float.class, "thumbPos", 7);
        f1116U2 = new int[]{R.attr.state_checked};
    }

    public SwitchCompat(Context context) {
        this(context, null);
    }

    private C10611x getEmojiTextViewHelper() {
        if (this.f1130L2 == null) {
            this.f1130L2 = new C10611x(this);
        }
        return this.f1130L2;
    }

    private int getFocusStrokeReservedGap() {
        if (this.f1141V1 != null) {
            return this.f1149i2 * 2;
        }
        return 0;
    }

    private boolean getTargetCheckedState() {
        return this.f1165x2 > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((getLayoutDirection() == 1 ? 1.0f - this.f1165x2 : this.f1165x2) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f1147f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f1133N2;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f1142a;
        Rect rectM19805a = drawable2 != null ? AbstractC10518e1.m19805a(drawable2) : AbstractC10518e1.f42044a;
        return (((((this.f1166y2 + this.f1140T2) - this.f1117A2) - rect.left) - rect.right) - rectM19805a.left) - rectM19805a.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f1156p2 = charSequence;
        TransformationMethod transformationMethodMo17615e = ((AbstractC11792l6) getEmojiTextViewHelper().f42363b.f34114a).mo17615e(this.f1127J2);
        if (transformationMethodMo17615e != null) {
            charSequence = transformationMethodMo17615e.getTransformation(charSequence, this);
        }
        this.f1157q2 = charSequence;
        this.f1126I2 = null;
        if (this.f1158r2) {
            m704f();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f1154n2 = charSequence;
        TransformationMethod transformationMethodMo17615e = ((AbstractC11792l6) getEmojiTextViewHelper().f42363b.f34114a).mo17615e(this.f1127J2);
        if (transformationMethodMo17615e != null) {
            charSequence = transformationMethodMo17615e.getTransformation(charSequence, this);
        }
        this.f1155o2 = charSequence;
        this.f1125H2 = null;
        if (this.f1158r2) {
            m704f();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m699a() {
        Drawable drawable = this.f1142a;
        if (drawable != null) {
            if (this.f1145d || this.f1146e) {
                Drawable drawableMutate = drawable.mutate();
                this.f1142a = drawableMutate;
                if (this.f1145d) {
                    drawableMutate.setTintList(this.f1143b);
                }
                if (this.f1146e) {
                    this.f1142a.setTintMode(this.f1144c);
                }
                if (this.f1142a.isStateful()) {
                    this.f1142a.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m700b() {
        Drawable drawable = this.f1147f;
        if (drawable != null) {
            if (this.f1129L || this.f1131M) {
                Drawable drawableMutate = drawable.mutate();
                this.f1147f = drawableMutate;
                if (this.f1129L) {
                    drawableMutate.setTintList(this.f1159s);
                }
                if (this.f1131M) {
                    this.f1147f.setTintMode(this.f1124H);
                }
                if (this.f1147f.isStateful()) {
                    this.f1147f.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m701c(boolean z9) {
        return z9 != isChecked() && hasWindowFocus() && AbstractC12522mb.m22032c(null, this) && !isTemporarilyDetached();
    }

    /* JADX INFO: renamed from: d */
    public final void m702d() {
        setTextOnInternal(this.f1154n2);
        setTextOffInternal(this.f1156p2);
        requestLayout();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i11;
        int i12;
        int i13 = this.f1118B2;
        int i14 = this.f1119C2;
        int i15 = this.f1120D2;
        int i16 = this.f1121E2;
        int thumbOffset = getThumbOffset() + i13;
        Drawable drawable = this.f1142a;
        Rect rectM19805a = drawable != null ? AbstractC10518e1.m19805a(drawable) : AbstractC10518e1.f42044a;
        Drawable drawable2 = this.f1147f;
        Rect rect = this.f1133N2;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i17 = rect.left;
            thumbOffset += i17;
            int i18 = this.f1140T2;
            int i19 = (i18 / 2) + i13;
            int i21 = i15 - (i18 / 2);
            if (rectM19805a != null) {
                int i22 = rectM19805a.left;
                if (i22 > i17) {
                    i19 += i22 - i17;
                }
                int i23 = rectM19805a.top;
                int i24 = rect.top;
                i11 = i23 > i24 ? (i23 - i24) + i14 : i14;
                int i25 = rectM19805a.right;
                int i26 = rect.right;
                if (i25 > i26) {
                    i21 -= i25 - i26;
                }
                int i27 = rectM19805a.bottom;
                int i28 = rect.bottom;
                if (i27 > i28) {
                    i12 = i16 - (i27 - i28);
                }
                this.f1147f.setBounds(i19, i11, i21, i12);
            } else {
                i11 = i14;
            }
            i12 = i16;
            this.f1147f.setBounds(i19, i11, i21, i12);
        }
        Drawable drawable3 = this.f1142a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i29 = thumbOffset - rect.left;
            int i31 = thumbOffset + this.f1117A2 + rect.right;
            this.f1142a.setBounds(i29, i14, i31, i16);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i29, i14, i31, i16);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f11, float f12) {
        super.drawableHotspotChanged(f11, f12);
        Drawable drawable = this.f1142a;
        if (drawable != null) {
            drawable.setHotspot(f11, f12);
        }
        Drawable drawable2 = this.f1147f;
        if (drawable2 != null) {
            drawable2.setHotspot(f11, f12);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1142a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f1147f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m703e(Drawable drawable) {
        LayerDrawable layerDrawable;
        SeslStrokeDrawable seslStrokeDrawableM822d;
        this.f1136Q = null;
        this.f1141V1 = null;
        this.f1148h2 = -1;
        this.f1149i2 = 0;
        if ((drawable instanceof LayerDrawable) && (seslStrokeDrawableM822d = SeslStrokeDrawable.m822d((layerDrawable = (LayerDrawable) drawable))) != null) {
            this.f1136Q = layerDrawable;
            this.f1141V1 = seslStrokeDrawableM822d;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i11 = 0; i11 < numberOfLayers; i11++) {
                if (layerDrawable.getDrawable(i11) == seslStrokeDrawableM822d) {
                    this.f1148h2 = i11;
                    break;
                }
            }
            Resources resources = getResources();
            this.f1149i2 = resources.getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_focus_stroke_width) + resources.getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_switch_focus_stroke_gap);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m704f() {
        if (this.f1132M2 == null && ((AbstractC11792l6) this.f1130L2.f42363b.f34114a).mo17612b() && C7801h.m16534c()) {
            C7801h c7801hM16533a = C7801h.m16533a();
            int iM16535b = c7801hM16533a.m16535b();
            if (iM16535b == 3 || iM16535b == 0) {
                C8513h c8513h = new C8513h(this);
                this.f1132M2 = c8513h;
                c7801hM16533a.m16539g(c8513h);
            }
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (getLayoutDirection() != 1) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f1166y2 + this.f1140T2 + getFocusStrokeReservedGap();
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f1152l2 : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f1166y2 + this.f1140T2 + getFocusStrokeReservedGap();
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f1152l2 : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    public boolean getShowText() {
        return this.f1158r2;
    }

    public boolean getSplitTrack() {
        return this.f1153m2;
    }

    public int getSwitchMinWidth() {
        return this.f1151k2;
    }

    public int getSwitchPadding() {
        return this.f1152l2;
    }

    public CharSequence getTextOff() {
        return this.f1156p2;
    }

    public CharSequence getTextOn() {
        return this.f1154n2;
    }

    public Drawable getThumbDrawable() {
        return this.f1142a;
    }

    public final float getThumbPosition() {
        return this.f1165x2;
    }

    public int getThumbTextPadding() {
        return this.f1150j2;
    }

    public ColorStateList getThumbTintList() {
        return this.f1143b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f1144c;
    }

    public Drawable getTrackDrawable() {
        return this.f1147f;
    }

    public ColorStateList getTrackTintList() {
        return this.f1159s;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f1124H;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1142a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1147f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        if (this.f1128K2 != null) {
            clearAnimation();
            this.f1128K2 = null;
        }
        setThumbPosition(isChecked() ? 1.0f : 0.0f);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f1166y2 = getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_switch_width);
        this.f1137Q2 = getResources().getString(com.samsung.android.app.smartcapture.R.string.sesl_switch_on);
        this.f1138R2 = getResources().getString(com.samsung.android.app.smartcapture.R.string.sesl_switch_off);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f1116U2);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f1147f;
        Rect rect = this.f1133N2;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i11 = this.f1119C2;
        int i12 = this.f1121E2;
        int i13 = i11 + rect.top;
        int i14 = i12 - rect.bottom;
        Drawable drawable2 = this.f1142a;
        if (drawable != null) {
            if (!this.f1153m2 || drawable2 == null) {
                Drawable drawable3 = isChecked() ? this.f1135P2 : this.f1134O2;
                drawable3.setBounds(drawable.getBounds());
                int i15 = (int) (this.f1165x2 * 255.0f);
                if (i15 > 255) {
                    i15 = 255;
                } else if (i15 < 0) {
                    i15 = 0;
                }
                int i16 = 255 - i15;
                if (isChecked()) {
                    drawable.setAlpha(i15);
                    drawable3.setAlpha(i16);
                } else {
                    drawable.setAlpha(i16);
                    drawable3.setAlpha(i15);
                }
                drawable.draw(canvas);
                drawable3.draw(canvas);
            } else {
                Rect rectM19805a = AbstractC10518e1.m19805a(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectM19805a.left;
                rect.right -= rectM19805a.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.f1125H2 : this.f1126I2;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            TextPaint textPaint = this.f1122F2;
            ColorStateList colorStateList = this.f1123G2;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i13 + i14) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        int iMax;
        int iMax2;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z9, i11, i12, i13, i14);
        if (this.f1142a != null) {
            Drawable drawable = this.f1147f;
            Rect rect = this.f1133N2;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectM19805a = AbstractC10518e1.m19805a(this.f1142a);
            iMax2 = Math.max(0, rectM19805a.left - rect.left);
            iMax = Math.max(0, rectM19805a.right - rect.right);
        } else {
            iMax = 0;
            iMax2 = 0;
        }
        int i15 = this.f1141V1 != null ? this.f1149i2 : 0;
        if (getLayoutDirection() == 1) {
            paddingLeft = getPaddingLeft() + iMax2 + i15;
            width = (((this.f1166y2 + paddingLeft) + this.f1140T2) - iMax2) - iMax;
        } else {
            width = ((getWidth() - getPaddingRight()) - iMax) - i15;
            paddingLeft = ((width - this.f1166y2) - this.f1140T2) + iMax2 + iMax;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i16 = this.f1167z2;
            int i17 = height2 - (i16 / 2);
            height = i16 + i17;
            paddingTop = i17;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop() + i15;
            height = this.f1167z2 + paddingTop;
        } else {
            height = (getHeight() - getPaddingBottom()) - i15;
            paddingTop = height - this.f1167z2;
        }
        this.f1118B2 = paddingLeft;
        this.f1119C2 = paddingTop;
        this.f1121E2 = height;
        this.f1120D2 = width;
        if (this.f1141V1 != null) {
            LayerDrawable layerDrawable = this.f1136Q;
            int i18 = this.f1148h2;
            int i19 = this.f1149i2;
            layerDrawable.setLayerInset(i18, paddingLeft - i19, paddingTop - i19, (getWidth() - width) - this.f1149i2, (getHeight() - height) - this.f1149i2);
            this.f1141V1.m838p((this.f1167z2 / 2.0f) + this.f1149i2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i11, int i12) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        int intrinsicHeight2;
        if (this.f1158r2) {
            StaticLayout staticLayout = this.f1125H2;
            TextPaint textPaint = this.f1122F2;
            if (staticLayout == null) {
                CharSequence charSequence = this.f1155o2;
                this.f1125H2 = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.f1126I2 == null) {
                CharSequence charSequence2 = this.f1157q2;
                this.f1126I2 = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f1142a;
        Rect rect = this.f1133N2;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f1142a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f1142a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.f1158r2) {
            iMax = (this.f1150j2 * 2) + Math.max(this.f1125H2.getWidth(), this.f1126I2.getWidth());
        } else {
            iMax = 0;
        }
        this.f1117A2 = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f1147f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f1147f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
            intrinsicHeight2 = 0;
        }
        int i13 = rect.left;
        int i14 = rect.right;
        Drawable drawable3 = this.f1142a;
        if (drawable3 != null) {
            Rect rectM19805a = AbstractC10518e1.m19805a(drawable3);
            Math.max(i13, rectM19805a.left);
            Math.max(i14, rectM19805a.right);
        }
        int iMax2 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f1167z2 = iMax2;
        float f11 = this.f1117A2;
        float f12 = this.f1166y2;
        this.f1140T2 = f11 / f12 > 0.625f ? (int) Math.ceil(f11 - (f12 * 0.625f)) : 0;
        super.onMeasure(i11, i12);
        int focusStrokeReservedGap = iMax2 + getFocusStrokeReservedGap();
        if (getMeasuredHeight() < focusStrokeReservedGap) {
            setMeasuredDimension(getMeasuredWidthAndState(), focusStrokeReservedGap);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        String str = isChecked() ? this.f1137Q2 : this.f1138R2;
        if (str != null) {
            accessibilityEvent.getText().add(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00db  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:74:0x0102  */
    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z9;
        boolean zIsChecked;
        boolean targetCheckedState;
        float xVelocity;
        float f11;
        VelocityTracker velocityTracker = this.f1164w2;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i11 = this.f1161t2;
        if (actionMasked != 0) {
            float f12 = 1.0f;
            if (actionMasked == 1) {
                if (this.f1160s2 == 2) {
                    this.f1160s2 = 0;
                    if (motionEvent.getAction() == 1 || !isEnabled()) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                    zIsChecked = isChecked();
                    if (z9) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= 2000.0f || Math.abs(xVelocity) > 500.0f) {
                            targetCheckedState = getLayoutDirection() == 1 ? xVelocity > 0.0f : xVelocity < 0.0f;
                        } else {
                            float f13 = this.f1165x2;
                            if (f13 == 0.0f || f13 == 1.0f) {
                                targetCheckedState = getTargetCheckedState();
                            } else if (getLayoutDirection() == 1) {
                            }
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f1160s2 = 0;
                velocityTracker.clear();
            } else if (actionMasked == 2) {
                int i12 = this.f1160s2;
                if (i12 == 1) {
                    float x2 = motionEvent.getX();
                    float y6 = motionEvent.getY();
                    float f14 = i11;
                    if (Math.abs(x2 - this.f1162u2) > f14 || Math.abs(y6 - this.f1163v2) > f14) {
                        this.f1160s2 = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.f1162u2 = x2;
                        this.f1163v2 = y6;
                        return true;
                    }
                } else if (i12 == 2) {
                    float x5 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f15 = x5 - this.f1162u2;
                    if (thumbScrollRange != 0) {
                        f11 = f15 / thumbScrollRange;
                    } else {
                        f11 = f15 > 0.0f ? 1.0f : -1.0f;
                    }
                    if (getLayoutDirection() == 1) {
                        f11 = -f11;
                    }
                    float f16 = this.f1165x2;
                    float f17 = f11 + f16;
                    if (f17 < 0.0f) {
                        f12 = 0.0f;
                    } else if (f17 <= 1.0f) {
                        f12 = f17;
                    }
                    if (f12 != f16) {
                        this.f1162u2 = x5;
                        setThumbPosition(f12);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.f1160s2 == 2) {
                    this.f1160s2 = 0;
                    if (motionEvent.getAction() == 1) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    zIsChecked = isChecked();
                    if (z9) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= 2000.0f) {
                            if (getLayoutDirection() == 1) {
                            }
                        } else if (getLayoutDirection() == 1) {
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    super.onTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f1160s2 = 0;
                velocityTracker.clear();
            }
        } else {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            if (isEnabled() && this.f1142a != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.f1142a;
                Rect rect = this.f1133N2;
                drawable.getPadding(rect);
                int i13 = this.f1119C2 - i11;
                int i14 = (this.f1118B2 + thumbOffset) - i11;
                int i15 = this.f1117A2 + i14 + rect.left + rect.right + i11;
                int i16 = this.f1121E2 + i11;
                if (x11 > i14 && x11 < i15 && y11 > i13 && y11 < i16) {
                    this.f1160s2 = 1;
                    this.f1162u2 = x11;
                    this.f1163v2 = y11;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z9) {
        super.setAllCaps(z9);
        getEmojiTextViewHelper().m19911c(z9);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z9) {
        if (m701c(z9)) {
            performHapticFeedback(AbstractC12433hb.m21947a(27));
        }
        super.setChecked(z9);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            String string = this.f1137Q2;
            if (string == null) {
                string = getResources().getString(com.samsung.android.app.smartcapture.R.string.abc_capital_on);
            }
            String str = string;
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            new C3865c0(com.samsung.android.app.smartcapture.R.id.tag_state_description, CharSequence.class, 64, 30, 1).m11261f(this, str);
        } else {
            String string2 = this.f1138R2;
            if (string2 == null) {
                string2 = getResources().getString(com.samsung.android.app.smartcapture.R.string.abc_capital_off);
            }
            String str2 = string2;
            WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
            new C3865c0(com.samsung.android.app.smartcapture.R.id.tag_state_description, CharSequence.class, 64, 30, 1).m11261f(this, str2);
        }
        if (getWindowToken() == null || !isLaidOut()) {
            if (this.f1128K2 != null) {
                clearAnimation();
                this.f1128K2 = null;
            }
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
            return;
        }
        C10565n3 c10565n3 = this.f1128K2;
        if (c10565n3 != null && c10565n3 != null) {
            clearAnimation();
            this.f1128K2 = null;
        }
        C10565n3 c10565n4 = new C10565n3(this, this.f1165x2, zIsChecked ? 1.0f : 0.0f);
        this.f1128K2 = c10565n4;
        c10565n4.setDuration(150L);
        this.f1128K2.setDuration(300L);
        this.f1128K2.setInterpolator(this.f1139S2);
        this.f1128K2.setAnimationListener(new AnimationAnimationListenerC10560m3(this, zIsChecked));
        startAnimation(this.f1128K2);
    }

    public void setCheckedWithoutAnimation(boolean z9) {
        super.setChecked(z9);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            String string = this.f1137Q2;
            if (string == null) {
                string = getResources().getString(com.samsung.android.app.smartcapture.R.string.abc_capital_on);
            }
            String str = string;
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            new C3865c0(com.samsung.android.app.smartcapture.R.id.tag_state_description, CharSequence.class, 64, 30, 1).m11261f(this, str);
        } else {
            String string2 = this.f1138R2;
            if (string2 == null) {
                string2 = getResources().getString(com.samsung.android.app.smartcapture.R.string.abc_capital_off);
            }
            String str2 = string2;
            WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
            new C3865c0(com.samsung.android.app.smartcapture.R.id.tag_state_description, CharSequence.class, 64, 30, 1).m11261f(this, str2);
        }
        if (this.f1128K2 != null) {
            clearAnimation();
            this.f1128K2 = null;
        }
        setThumbPosition(zIsChecked ? 1.0f : 0.0f);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z9) {
        getEmojiTextViewHelper().m19912d(z9);
        setTextOnInternal(this.f1154n2);
        setTextOffInternal(this.f1156p2);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z9) {
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m19909a(inputFilterArr));
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        super.setForeground(drawable);
        m703e(drawable);
        requestLayout();
    }

    public void setShowText(boolean z9) {
        if (this.f1158r2 != z9) {
            this.f1158r2 = z9;
            requestLayout();
            if (z9) {
                m704f();
            }
        }
    }

    public void setSplitTrack(boolean z9) {
        this.f1153m2 = z9;
        invalidate();
    }

    public void setSwitchMinWidth(int i11) {
        this.f1151k2 = i11;
        requestLayout();
    }

    public void setSwitchPadding(int i11) {
        this.f1152l2 = i11;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f1122F2;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        String string = this.f1138R2;
        if (string == null) {
            string = getResources().getString(com.samsung.android.app.smartcapture.R.string.abc_capital_off);
        }
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        new C3865c0(com.samsung.android.app.smartcapture.R.id.tag_state_description, CharSequence.class, 64, 30, 1).m11261f(this, string);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            String string = this.f1137Q2;
            if (string == null) {
                string = getResources().getString(com.samsung.android.app.smartcapture.R.string.abc_capital_on);
            }
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            new C3865c0(com.samsung.android.app.smartcapture.R.id.tag_state_description, CharSequence.class, 64, 30, 1).m11261f(this, string);
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1142a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1142a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f11) {
        this.f1165x2 = f11;
        invalidate();
    }

    public void setThumbResource(int i11) {
        setThumbDrawable(AbstractC11227oc.m20516a(getContext(), i11));
    }

    public void setThumbTextPadding(int i11) {
        this.f1150j2 = i11;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f1143b = colorStateList;
        this.f1145d = true;
        m699a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f1144c = mode;
        this.f1146e = true;
        m699a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1147f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1147f = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                this.f1134O2 = constantState.newDrawable();
                this.f1135P2 = constantState.newDrawable();
            } else {
                this.f1134O2 = drawable;
                this.f1135P2 = drawable;
            }
            this.f1134O2.setState(new int[]{R.attr.state_enabled, R.attr.state_checked});
            this.f1135P2.setState(new int[]{R.attr.state_enabled, -16842912});
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i11) {
        setTrackDrawable(AbstractC11227oc.m20516a(getContext(), i11));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f1159s = colorStateList;
        this.f1129L = true;
        m700b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f1124H = mode;
        this.f1131M = true;
        m700b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1142a || drawable == this.f1147f;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.samsung.android.app.smartcapture.R.attr.switchStyle);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i11) {
        Typeface typeface;
        Typeface typefaceCreate;
        int resourceId;
        super(context, attributeSet, i11);
        this.f1143b = null;
        this.f1144c = null;
        this.f1145d = false;
        this.f1146e = false;
        this.f1159s = null;
        this.f1124H = null;
        this.f1129L = false;
        this.f1131M = false;
        this.f1148h2 = -1;
        this.f1164w2 = VelocityTracker.obtain();
        this.f1133N2 = new Rect();
        this.f1140T2 = 0;
        AbstractC10570o3.m19855a(getContext(), this);
        TextPaint textPaint = new TextPaint(1);
        this.f1122F2 = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int i12 = AbstractC11782k8.m21092d(context) ? com.samsung.android.app.smartcapture.R.attr.themeSwitchStyle : i11;
        int[] iArr = AbstractC5200a.f24282z;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i12, 0);
        C7238b c7238b = new C7238b(context, typedArrayObtainStyledAttributes);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3892l0.m11302b(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i12, 0);
        m703e(getForeground());
        Drawable drawableM15566s = c7238b.m15566s(2);
        this.f1142a = drawableM15566s;
        if (drawableM15566s != null) {
            drawableM15566s.setCallback(this);
        }
        Drawable drawableM15566s2 = c7238b.m15566s(12);
        this.f1147f = drawableM15566s2;
        if (drawableM15566s2 != null) {
            drawableM15566s2.setCallback(this);
            Drawable.ConstantState constantState = this.f1147f.getConstantState();
            if (constantState != null) {
                this.f1134O2 = constantState.newDrawable();
                this.f1135P2 = constantState.newDrawable();
            } else {
                Drawable drawable = this.f1147f;
                this.f1134O2 = drawable;
                this.f1135P2 = drawable;
            }
            this.f1134O2.setState(new int[]{R.attr.state_enabled, R.attr.state_checked});
            this.f1135P2.setState(new int[]{R.attr.state_enabled, -16842912});
        }
        setTextOnInternal(typedArrayObtainStyledAttributes.getText(0));
        setTextOffInternal(typedArrayObtainStyledAttributes.getText(1));
        this.f1158r2 = typedArrayObtainStyledAttributes.getBoolean(3, true);
        this.f1150j2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
        this.f1151k2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.f1152l2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        this.f1153m2 = typedArrayObtainStyledAttributes.getBoolean(4, false);
        ColorStateList colorStateListM15565r = c7238b.m15565r(10);
        if (colorStateListM15565r != null) {
            this.f1143b = colorStateListM15565r;
            this.f1145d = true;
        }
        PorterDuff.Mode modeM19806b = AbstractC10518e1.m19806b(typedArrayObtainStyledAttributes.getInt(11, -1), null);
        if (this.f1144c != modeM19806b) {
            this.f1144c = modeM19806b;
            this.f1146e = true;
        }
        if (this.f1145d || this.f1146e) {
            m699a();
        }
        ColorStateList colorStateListM15565r2 = c7238b.m15565r(13);
        if (colorStateListM15565r2 != null) {
            this.f1159s = colorStateListM15565r2;
            this.f1129L = true;
        }
        PorterDuff.Mode modeM19806b2 = AbstractC10518e1.m19806b(typedArrayObtainStyledAttributes.getInt(14, -1), null);
        if (this.f1124H != modeM19806b2) {
            this.f1124H = modeM19806b2;
            this.f1131M = true;
        }
        if (this.f1129L || this.f1131M) {
            m700b();
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(8, 0);
        if (resourceId2 != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId2, AbstractC5200a.f24252A);
            ColorStateList colorStateList = (!typedArrayObtainStyledAttributes2.hasValue(3) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(3, 0)) == 0 || (colorStateList = AbstractC11411yc.m20680a(context, resourceId)) == null) ? typedArrayObtainStyledAttributes2.getColorStateList(3) : colorStateList;
            if (colorStateList != null) {
                this.f1123G2 = colorStateList;
            } else {
                this.f1123G2 = getTextColors();
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f11 = dimensionPixelSize;
                if (f11 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f11);
                    requestLayout();
                }
            }
            int i13 = typedArrayObtainStyledAttributes2.getInt(1, -1);
            int i14 = typedArrayObtainStyledAttributes2.getInt(2, -1);
            if (i13 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i13 != 2) {
                typeface = i13 != 3 ? null : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            if (i14 > 0) {
                if (typeface == null) {
                    typefaceCreate = Typeface.defaultFromStyle(i14);
                } else {
                    typefaceCreate = Typeface.create(typeface, i14);
                }
                setSwitchTypeface(typefaceCreate);
                int i15 = (~(typefaceCreate != null ? typefaceCreate.getStyle() : 0)) & i14;
                textPaint.setFakeBoldText((i15 & 1) != 0);
                textPaint.setTextSkewX((2 & i15) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (typedArrayObtainStyledAttributes2.getBoolean(14, false)) {
                Context context2 = getContext();
                C8810a c8810a = new C8810a();
                c8810a.f36754a = context2.getResources().getConfiguration().locale;
                this.f1127J2 = c8810a;
            } else {
                this.f1127J2 = null;
            }
            setTextOnInternal(this.f1154n2);
            setTextOffInternal(this.f1156p2);
            typedArrayObtainStyledAttributes2.recycle();
        }
        new C10587s0(this).m19886g(attributeSet, i11);
        c7238b.m15545F();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f1161t2 = viewConfiguration.getScaledTouchSlop();
        viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().m19910b(attributeSet, i11);
        this.f1166y2 = getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_switch_width);
        this.f1137Q2 = getResources().getString(com.samsung.android.app.smartcapture.R.string.sesl_switch_on);
        this.f1138R2 = getResources().getString(com.samsung.android.app.smartcapture.R.string.sesl_switch_off);
        this.f1139S2 = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
