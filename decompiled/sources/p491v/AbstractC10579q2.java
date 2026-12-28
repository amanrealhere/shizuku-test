package p491v;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CheckedTextView;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p545x9.AbstractC11804m6;

/* JADX INFO: renamed from: v.q2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10579q2 extends TextView implements Checkable {

    /* JADX INFO: renamed from: j2 */
    public static final int[] f42285j2 = {R.attr.state_checked};

    /* JADX INFO: renamed from: H */
    public int f42286H;

    /* JADX INFO: renamed from: L */
    public int f42287L;

    /* JADX INFO: renamed from: M */
    public int f42288M;

    /* JADX INFO: renamed from: Q */
    public boolean f42289Q;

    /* JADX INFO: renamed from: V1 */
    public int f42290V1;

    /* JADX INFO: renamed from: a */
    public boolean f42291a;

    /* JADX INFO: renamed from: b */
    public int f42292b;

    /* JADX INFO: renamed from: c */
    public Drawable f42293c;

    /* JADX INFO: renamed from: d */
    public ColorStateList f42294d;

    /* JADX INFO: renamed from: e */
    public PorterDuff.Mode f42295e;

    /* JADX INFO: renamed from: f */
    public boolean f42296f;

    /* JADX INFO: renamed from: h2 */
    public int f42297h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f42298i2;

    /* JADX INFO: renamed from: s */
    public boolean f42299s;

    private void setBasePadding(boolean z9) {
        if (z9) {
            this.f42286H = getPaddingLeft();
        } else {
            this.f42286H = getPaddingRight();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m19874a() {
        Drawable drawable = this.f42293c;
        if (drawable != null) {
            if (this.f42296f || this.f42299s) {
                Drawable drawableMutate = drawable.mutate();
                this.f42293c = drawableMutate;
                if (this.f42296f) {
                    drawableMutate.setTintList(this.f42294d);
                }
                if (this.f42299s) {
                    this.f42293c.setTintMode(this.f42295e);
                }
                if (this.f42293c.isStateful()) {
                    this.f42293c.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m19875b() {
        int i11 = this.f42288M;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        return (Gravity.getAbsoluteGravity(i11, getLayoutDirection()) & 7) == 3;
    }

    /* JADX INFO: renamed from: c */
    public final void m19876c() {
        Method methodM21105d = AbstractC11804m6.m21105d(View.class, "resetPaddingToInitialValues", new Class[0]);
        if (methodM21105d != null) {
            AbstractC11804m6.m21109h(this, methodM21105d, new Object[0]);
        }
        setBasePadding(m19875b());
        m19878e();
    }

    /* JADX INFO: renamed from: d */
    public final void m19877d(Drawable drawable, int i11) {
        Drawable drawable2 = this.f42293c;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f42293c);
        }
        this.f42289Q = drawable != this.f42293c;
        if (drawable != null) {
            drawable.setCallback(this);
            drawable.setVisible(getVisibility() == 0, false);
            drawable.setState(f42285j2);
            setMinHeight(drawable.getIntrinsicHeight());
            this.f42287L = drawable.getIntrinsicWidth();
            drawable.setState(getDrawableState());
        } else {
            this.f42287L = 0;
        }
        this.f42293c = drawable;
        this.f42292b = i11;
        m19874a();
        Method methodM21105d = AbstractC11804m6.m21105d(View.class, "hidden_resolvePadding", new Class[0]);
        if (methodM21105d != null) {
            AbstractC11804m6.m21109h(this, methodM21105d, new Object[0]);
        }
        setBasePadding(m19875b());
        if (this.f42298i2) {
            m19876c();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f11, float f12) {
        super.drawableHotspotChanged(f11, f12);
        Drawable drawable = this.f42293c;
        if (drawable != null) {
            drawable.setHotspot(f11, f12);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f42293c;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidateDrawable(drawable);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:30:0x0073  */
    /* JADX INFO: renamed from: e */
    public final void m19878e() {
        int iIntValue;
        int iIntValue2;
        Method methodM21105d = AbstractC11804m6.m21105d(View.class, "resetPaddingToInitialValues", new Class[0]);
        if (methodM21105d != null) {
            AbstractC11804m6.m21109h(this, methodM21105d, new Object[0]);
        }
        int i11 = this.f42293c != null ? this.f42287L + this.f42286H + this.f42297h2 + this.f42290V1 : this.f42286H;
        try {
            if (m19875b()) {
                boolean z9 = this.f42289Q;
                Field fieldM21104c = AbstractC11804m6.m21104c("mPaddingLeft", View.class);
                if (fieldM21104c != null) {
                    Object objM21102a = AbstractC11804m6.m21102a(this, fieldM21104c);
                    if (objM21102a instanceof Integer) {
                        iIntValue2 = ((Integer) objM21102a).intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                } else {
                    iIntValue2 = 0;
                }
                this.f42289Q = z9 | (iIntValue2 != i11);
                Field fieldM21104c2 = AbstractC11804m6.m21104c("mPaddingLeft", View.class);
                if (fieldM21104c2 != null) {
                    fieldM21104c2.set(this, Integer.valueOf(i11));
                }
            } else {
                boolean z11 = this.f42289Q;
                Field fieldM21104c3 = AbstractC11804m6.m21104c("mPaddingRight", View.class);
                if (fieldM21104c3 != null) {
                    Object objM21102a2 = AbstractC11804m6.m21102a(this, fieldM21104c3);
                    if (objM21102a2 instanceof Integer) {
                        iIntValue = ((Integer) objM21102a2).intValue();
                    } else {
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = 0;
                }
                this.f42289Q = z11 | (iIntValue != i11);
                Field fieldM21104c4 = AbstractC11804m6.m21104c("mPaddingRight", View.class);
                if (fieldM21104c4 != null) {
                    fieldM21104c4.set(this, Integer.valueOf(i11));
                }
            }
        } catch (IllegalAccessException | IllegalArgumentException unused) {
        }
        if (this.f42289Q) {
            requestLayout();
            this.f42289Q = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return CheckedTextView.class.getName();
    }

    public Drawable getCheckMarkDrawable() {
        return this.f42293c;
    }

    public ColorStateList getCheckMarkTintList() {
        return this.f42294d;
    }

    public PorterDuff.Mode getCheckMarkTintMode() {
        return this.f42295e;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        boolean zBooleanValue;
        super.invalidateDrawable(drawable);
        if (verifyDrawable(drawable)) {
            Rect bounds = drawable.getBounds();
            if (getLayoutDirection() == 1) {
                Field fieldM21104c = AbstractC11804m6.m21104c("mSingleLine", TextView.class);
                if (fieldM21104c != null) {
                    Object objM21102a = AbstractC11804m6.m21102a(this, fieldM21104c);
                    if (objM21102a instanceof Boolean) {
                        zBooleanValue = ((Boolean) objM21102a).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                } else {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    invalidate(bounds.left, bounds.top, bounds.right, bounds.bottom);
                }
            }
        }
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f42291a;
    }

    @Override // android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f42293c;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 1);
        if (this.f42291a) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f42285j2);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int height;
        int i11;
        int i12;
        super.onDraw(canvas);
        Drawable drawable = this.f42293c;
        if (drawable != null) {
            int gravity = getGravity() & 112;
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (gravity != 16) {
                height = gravity != 80 ? 0 : getHeight() - intrinsicHeight;
            } else {
                height = (getHeight() - intrinsicHeight) / 2;
            }
            boolean zM19875b = m19875b();
            int width = getWidth();
            int i13 = intrinsicHeight + height;
            if (zM19875b) {
                i12 = this.f42286H;
                i11 = this.f42287L + i12;
            } else {
                i11 = width - this.f42286H;
                i12 = i11 - this.f42287L;
            }
            int scrollX = getScrollX();
            if (getLayoutDirection() == 1) {
                drawable.setBounds(scrollX + i12, height, scrollX + i11, i13);
            } else {
                drawable.setBounds(i12, height, i11, i13);
            }
            drawable.draw(canvas);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i12 + scrollX, height, scrollX + i11, i13);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setChecked(this.f42291a);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.f42291a);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        C10574p2 c10574p2 = (C10574p2) parcelable;
        super.onRestoreInstanceState(c10574p2.getSuperState());
        setChecked(c10574p2.f42261a);
        requestLayout();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i11) {
        super.onRtlPropertiesChanged(i11);
        m19878e();
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        C10574p2 c10574p2 = new C10574p2(super.onSaveInstanceState());
        c10574p2.f42261a = this.f42291a;
        return c10574p2;
    }

    public void setCheckMarkDrawable(int i11) {
        if (i11 == 0 || i11 != this.f42292b) {
            m19877d(i11 != 0 ? getContext().getDrawable(i11) : null, i11);
        }
    }

    public void setCheckMarkTintList(ColorStateList colorStateList) {
        this.f42294d = colorStateList;
        this.f42296f = true;
        m19874a();
    }

    public void setCheckMarkTintMode(PorterDuff.Mode mode) {
        this.f42295e = mode;
        this.f42299s = true;
        m19874a();
    }

    public void setChecked(boolean z9) {
        Method method;
        if (this.f42291a != z9) {
            this.f42291a = z9;
            refreshDrawableState();
            try {
                method = View.class.getMethod("hidden_notifyViewAccessibilityStateChangedIfNeeded", Integer.TYPE);
            } catch (NoSuchMethodException unused) {
                method = null;
            }
            if (method != null) {
                AbstractC11804m6.m21109h(this, method, 0);
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        Drawable drawable = this.f42293c;
        if (drawable != null) {
            drawable.setVisible(i11 == 0, false);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f42291a);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f42293c || super.verifyDrawable(drawable);
    }

    public void setCheckMarkDrawable(Drawable drawable) {
        m19877d(drawable, 0);
    }
}
