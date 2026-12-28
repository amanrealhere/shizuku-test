package na;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.core.widget.C0333t;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p089da.AbstractC3985a;
import p276l3.AbstractC6559k;
import p304m6.C7197b;
import p304m6.C7199d;
import p304m6.C7200e;
import p304m6.C7201f;
import p306m8.C7238b;
import p320nb.AbstractC7520a;
import p420ra.AbstractC8939k;
import p474u9.AbstractC10238q8;
import p474u9.AbstractC10248r8;
import p491v.C10586s;
import p522w9.AbstractC11227oc;
import p545x9.AbstractC11845q;

/* JADX INFO: renamed from: na.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7519c extends C10586s {

    /* JADX INFO: renamed from: t2 */
    public static final int[] f31386t2 = {R.attr.state_indeterminate};

    /* JADX INFO: renamed from: u2 */
    public static final int[] f31387u2 = {R.attr.state_error};

    /* JADX INFO: renamed from: v2 */
    public static final int[][] f31388v2 = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: w2 */
    public static final int f31389w2 = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    /* JADX INFO: renamed from: H */
    public boolean f31390H;

    /* JADX INFO: renamed from: L */
    public boolean f31391L;

    /* JADX INFO: renamed from: M */
    public boolean f31392M;

    /* JADX INFO: renamed from: Q */
    public CharSequence f31393Q;

    /* JADX INFO: renamed from: V1 */
    public Drawable f31394V1;

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet f31395e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashSet f31396f;

    /* JADX INFO: renamed from: h2 */
    public Drawable f31397h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f31398i2;

    /* JADX INFO: renamed from: j2 */
    public ColorStateList f31399j2;

    /* JADX INFO: renamed from: k2 */
    public ColorStateList f31400k2;

    /* JADX INFO: renamed from: l2 */
    public PorterDuff.Mode f31401l2;

    /* JADX INFO: renamed from: m2 */
    public int f31402m2;

    /* JADX INFO: renamed from: n2 */
    public int[] f31403n2;

    /* JADX INFO: renamed from: o2 */
    public boolean f31404o2;

    /* JADX INFO: renamed from: p2 */
    public CharSequence f31405p2;

    /* JADX INFO: renamed from: q2 */
    public CompoundButton.OnCheckedChangeListener f31406q2;

    /* JADX INFO: renamed from: r2 */
    public final C7201f f31407r2;

    /* JADX INFO: renamed from: s */
    public ColorStateList f31408s;

    /* JADX INFO: renamed from: s2 */
    public final C7517a f31409s2;

    public C7519c(Context context, AttributeSet attributeSet) {
        super(AbstractC7520a.m16047a(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet);
        this.f31395e = new LinkedHashSet();
        this.f31396f = new LinkedHashSet();
        Context context2 = getContext();
        C7201f c7201f = new C7201f(context2, 0);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = AbstractC6559k.f28705a;
        Drawable drawable = resources.getDrawable(R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        c7201f.f30569a = drawable;
        drawable.setCallback(c7201f.f30568f);
        new C7200e(c7201f.f30569a.getConstantState());
        this.f31407r2 = c7201f;
        this.f31409s2 = new C7517a(this);
        Context context3 = getContext();
        this.f31394V1 = getButtonDrawable();
        this.f31399j2 = getSuperButtonTintList();
        setSupportButtonTintList(null);
        AbstractC8939k.m18231a(context3, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        int[] iArr = AbstractC3985a.f20729n;
        AbstractC8939k.m18232b(context3, attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        C7238b c7238b = new C7238b(context3, typedArrayObtainStyledAttributes);
        this.f31397h2 = c7238b.m15566s(2);
        if (this.f31394V1 != null && AbstractC10238q8.m19508b(context3, R.attr.isMaterial3Theme, false)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            if (resourceId == f31389w2 && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f31394V1 = AbstractC11227oc.m20516a(context3, R.drawable.mtrl_checkbox_button);
                this.f31398i2 = true;
                if (this.f31397h2 == null) {
                    this.f31397h2 = AbstractC11227oc.m20516a(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f31400k2 = AbstractC10248r8.m19519b(context3, c7238b, 3);
        this.f31401l2 = AbstractC8939k.m18236f(typedArrayObtainStyledAttributes.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.f31390H = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.f31391L = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.f31392M = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.f31393Q = typedArrayObtainStyledAttributes.getText(8);
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            setCheckedState(typedArrayObtainStyledAttributes.getInt(7, 0));
        }
        c7238b.m15545F();
        m16046a();
    }

    private String getButtonStateDescription() {
        int i11 = this.f31402m2;
        if (i11 == 1) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_checked);
        }
        return i11 == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f31408s == null) {
            int iM21166a = AbstractC11845q.m21166a(this, R.attr.colorControlActivated);
            int iM21166a2 = AbstractC11845q.m21166a(this, R.attr.colorError);
            int iM21166a3 = AbstractC11845q.m21166a(this, R.attr.colorSurface);
            int iM21166a4 = AbstractC11845q.m21166a(this, R.attr.colorOnSurface);
            this.f31408s = new ColorStateList(f31388v2, new int[]{AbstractC11845q.m21168c(1.0f, iM21166a3, iM21166a2), AbstractC11845q.m21168c(1.0f, iM21166a3, iM21166a), AbstractC11845q.m21168c(0.54f, iM21166a3, iM21166a4), AbstractC11845q.m21168c(0.38f, iM21166a3, iM21166a4), AbstractC11845q.m21168c(0.38f, iM21166a3, iM21166a4)});
        }
        return this.f31408s;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f31399j2;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    /* JADX INFO: renamed from: a */
    public final void m16046a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C0333t c0333t;
        Drawable drawableMutate = this.f31394V1;
        ColorStateList colorStateList3 = this.f31399j2;
        PorterDuff.Mode buttonTintMode = getButtonTintMode();
        if (drawableMutate == null) {
            drawableMutate = null;
        } else if (colorStateList3 != null) {
            drawableMutate = drawableMutate.mutate();
            if (buttonTintMode != null) {
                drawableMutate.setTintMode(buttonTintMode);
            }
        }
        this.f31394V1 = drawableMutate;
        Drawable drawableMutate2 = this.f31397h2;
        ColorStateList colorStateList4 = this.f31400k2;
        PorterDuff.Mode mode = this.f31401l2;
        if (drawableMutate2 == null) {
            drawableMutate2 = null;
        } else if (colorStateList4 != null) {
            drawableMutate2 = drawableMutate2.mutate();
            if (mode != null) {
                drawableMutate2.setTintMode(mode);
            }
        }
        this.f31397h2 = drawableMutate2;
        if (this.f31398i2) {
            C7201f c7201f = this.f31407r2;
            if (c7201f != null) {
                C7199d c7199d = c7201f.f30564b;
                Drawable drawable = c7201f.f30569a;
                C7517a c7517a = this.f31409s2;
                if (drawable != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (c7517a.f31383a == null) {
                        c7517a.f31383a = new C7197b(c7517a);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(c7517a.f31383a);
                }
                ArrayList arrayList = c7201f.f30567e;
                if (arrayList != null && c7517a != null) {
                    arrayList.remove(c7517a);
                    if (c7201f.f30567e.size() == 0 && (c0333t = c7201f.f30566d) != null) {
                        c7199d.f30559b.removeListener(c0333t);
                        c7201f.f30566d = null;
                    }
                }
                Drawable drawable2 = c7201f.f30569a;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                    if (c7517a.f31383a == null) {
                        c7517a.f31383a = new C7197b(c7517a);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(c7517a.f31383a);
                } else if (c7517a != null) {
                    if (c7201f.f30567e == null) {
                        c7201f.f30567e = new ArrayList();
                    }
                    if (!c7201f.f30567e.contains(c7517a)) {
                        c7201f.f30567e.add(c7517a);
                        if (c7201f.f30566d == null) {
                            c7201f.f30566d = new C0333t(6, c7201f);
                        }
                        c7199d.f30559b.addListener(c7201f.f30566d);
                    }
                }
            }
            Drawable drawable3 = this.f31394V1;
            if ((drawable3 instanceof AnimatedStateListDrawable) && c7201f != null) {
                ((AnimatedStateListDrawable) drawable3).addTransition(R.id.checked, R.id.unchecked, c7201f, false);
                ((AnimatedStateListDrawable) this.f31394V1).addTransition(R.id.indeterminate, R.id.unchecked, c7201f, false);
            }
        }
        Drawable drawable4 = this.f31394V1;
        if (drawable4 != null && (colorStateList2 = this.f31399j2) != null) {
            drawable4.setTintList(colorStateList2);
        }
        Drawable drawable5 = this.f31397h2;
        if (drawable5 != null && (colorStateList = this.f31400k2) != null) {
            drawable5.setTintList(colorStateList);
        }
        Drawable drawable6 = this.f31394V1;
        Drawable drawable7 = this.f31397h2;
        if (drawable6 == null) {
            drawable6 = drawable7;
        } else if (drawable7 != null) {
            int intrinsicWidth = drawable7.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable6.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable7.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable6.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable6.getIntrinsicWidth() || intrinsicHeight > drawable6.getIntrinsicHeight()) {
                float f11 = intrinsicWidth / intrinsicHeight;
                if (f11 >= drawable6.getIntrinsicWidth() / drawable6.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable6.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f11);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable6.getIntrinsicHeight();
                    intrinsicWidth = (int) (f11 * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable6, drawable7});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable6 = layerDrawable;
        }
        super.setButtonDrawable(drawable6);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f31394V1;
    }

    public Drawable getButtonIconDrawable() {
        return this.f31397h2;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f31400k2;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f31401l2;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f31399j2;
    }

    public int getCheckedState() {
        return this.f31402m2;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f31393Q;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f31402m2 == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f31390H && this.f31399j2 == null && this.f31400k2 == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i11) {
        int[] iArrCopyOf;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f31386t2);
        }
        if (this.f31392M) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f31387u2);
        }
        for (int i12 = 0; i12 < iArrOnCreateDrawableState.length; i12++) {
            int i13 = iArrOnCreateDrawableState[i12];
            if (i13 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
            } else if (i13 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i12] = 16842912;
            }
            this.f31403n2 = iArrCopyOf;
            return iArrOnCreateDrawableState;
        }
        iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
        iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
        this.f31403n2 = iArrCopyOf;
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable buttonDrawable;
        if (!this.f31391L || !TextUtils.isEmpty(getText()) || (buttonDrawable = getButtonDrawable()) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - buttonDrawable.getIntrinsicWidth()) / 2) * (getLayoutDirection() == 1 ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = buttonDrawable.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.f31392M) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ArcCommonLog.TAG_COMMA + ((Object) this.f31393Q));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C7518b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C7518b c7518b = (C7518b) parcelable;
        super.onRestoreInstanceState(c7518b.getSuperState());
        setCheckedState(c7518b.f31385a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        C7518b c7518b = new C7518b(super.onSaveInstanceState());
        c7518b.f31385a = getCheckedState();
        return c7518b;
    }

    @Override // p491v.C10586s, android.widget.CompoundButton
    public void setButtonDrawable(int i11) {
        setButtonDrawable(AbstractC11227oc.m20516a(getContext(), i11));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f31397h2 = drawable;
        m16046a();
    }

    public void setButtonIconDrawableResource(int i11) {
        setButtonIconDrawable(AbstractC11227oc.m20516a(getContext(), i11));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f31400k2 == colorStateList) {
            return;
        }
        this.f31400k2 = colorStateList;
        m16046a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f31401l2 == mode) {
            return;
        }
        this.f31401l2 = mode;
        m16046a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f31399j2 == colorStateList) {
            return;
        }
        this.f31399j2 = colorStateList;
        m16046a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        m16046a();
    }

    public void setCenterIfNoTextEnabled(boolean z9) {
        this.f31391L = z9;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z9) {
        setCheckedState(z9 ? 1 : 0);
    }

    public void setCheckedState(int i11) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f31402m2 != i11) {
            this.f31402m2 = i11;
            super.setChecked(i11 == 1);
            refreshDrawableState();
            if (this.f31405p2 == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f31404o2) {
                return;
            }
            this.f31404o2 = true;
            LinkedHashSet linkedHashSet = this.f31396f;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw AbstractC2834b.m8490g(it);
                }
            }
            if (this.f31402m2 != 2 && (onCheckedChangeListener = this.f31406q2) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f31404o2 = false;
        }
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f31393Q = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i11) {
        setErrorAccessibilityLabel(i11 != 0 ? getResources().getText(i11) : null);
    }

    public void setErrorShown(boolean z9) {
        if (this.f31392M == z9) {
            return;
        }
        this.f31392M = z9;
        refreshDrawableState();
        Iterator it = this.f31395e.iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f31406q2 = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f31405p2 = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else if (charSequence == null) {
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z9) {
        this.f31390H = z9;
        if (z9) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // p491v.C10586s, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f31394V1 = drawable;
        this.f31398i2 = false;
        m16046a();
    }
}
