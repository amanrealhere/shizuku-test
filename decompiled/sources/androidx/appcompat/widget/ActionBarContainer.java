package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p179h.AbstractC5200a;
import p491v.AbstractC10529g2;
import p491v.C10492a;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: H */
    public boolean f910H;

    /* JADX INFO: renamed from: L */
    public final int f911L;

    /* JADX INFO: renamed from: a */
    public boolean f912a;

    /* JADX INFO: renamed from: b */
    public View f913b;

    /* JADX INFO: renamed from: c */
    public View f914c;

    /* JADX INFO: renamed from: d */
    public Drawable f915d;

    /* JADX INFO: renamed from: e */
    public Drawable f916e;

    /* JADX INFO: renamed from: f */
    public Drawable f917f;

    /* JADX INFO: renamed from: s */
    public final boolean f918s;

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f915d;
        if (drawable != null && drawable.isStateful()) {
            this.f915d.setState(getDrawableState());
        }
        Drawable drawable2 = this.f916e;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f916e.setState(getDrawableState());
        }
        Drawable drawable3 = this.f917f;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f917f.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f915d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f916e;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f917f;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f913b = findViewById(R.id.action_bar);
        this.f914c = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f912a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        View view;
        super.onLayout(z9, i11, i12, i13, i14);
        boolean z11 = true;
        if (this.f918s) {
            Drawable drawable = this.f917f;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = false;
            }
        } else {
            if (this.f915d == null) {
                z11 = false;
            } else if (this.f913b.getVisibility() == 0 || ((view = this.f914c) != null && view.getVisibility() == 0)) {
                this.f915d.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                this.f915d.setBounds(0, 0, 0, 0);
            }
            this.f910H = false;
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        int i13;
        if (this.f913b == null && View.MeasureSpec.getMode(i12) == Integer.MIN_VALUE && (i13 = this.f911L) >= 0) {
            i12 = View.MeasureSpec.makeMeasureSpec(Math.min(i13, View.MeasureSpec.getSize(i12)), Integer.MIN_VALUE);
        }
        super.onMeasure(i11, i12);
        if (this.f913b == null) {
            return;
        }
        View.MeasureSpec.getMode(i12);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f915d;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f915d);
        }
        this.f915d = drawable;
        boolean z9 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f913b != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f918s ? !(this.f915d != null || this.f916e != null) : this.f917f == null) {
            z9 = true;
        }
        setWillNotDraw(z9);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f917f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f917f);
        }
        this.f917f = drawable;
        boolean z9 = this.f918s;
        boolean z11 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z9 && (drawable2 = this.f917f) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getPaddingBottom() + getMeasuredHeight());
            }
        }
        if (!z9 ? !(this.f915d != null || this.f916e != null) : this.f917f == null) {
            z11 = true;
        }
        setWillNotDraw(z11);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f916e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f916e);
        }
        this.f916e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f910H && this.f916e != null) {
                throw null;
            }
        }
        boolean z9 = false;
        if (!this.f918s ? !(this.f915d != null || this.f916e != null) : this.f917f == null) {
            z9 = true;
        }
        setWillNotDraw(z9);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(AbstractC10529g2 abstractC10529g2) {
    }

    public void setTransitioning(boolean z9) {
        this.f912a = z9;
        setDescendantFocusability(z9 ? 393216 : SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN);
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        boolean z9 = i11 == 0;
        Drawable drawable = this.f915d;
        if (drawable != null) {
            drawable.setVisible(z9, false);
        }
        Drawable drawable2 = this.f916e;
        if (drawable2 != null) {
            drawable2.setVisible(z9, false);
        }
        Drawable drawable3 = this.f917f;
        if (drawable3 != null) {
            drawable3.setVisible(z9, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f915d;
        boolean z9 = this.f918s;
        if (drawable == drawable2 && !z9) {
            return true;
        }
        if (drawable == this.f916e && this.f910H) {
            return true;
        }
        return (drawable == this.f917f && z9) || super.verifyDrawable(drawable);
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C10492a(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5200a.f24257a);
        boolean z9 = false;
        this.f915d = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f916e = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f911L = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f918s = true;
            this.f917f = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f918s ? !(this.f915d != null || this.f916e != null) : this.f917f == null) {
            z9 = true;
        }
        setWillNotDraw(z9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i11) {
        if (i11 != 0) {
            return super.startActionModeForChild(view, callback, i11);
        }
        return null;
    }
}
