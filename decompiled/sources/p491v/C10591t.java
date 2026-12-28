package p491v;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import java.util.WeakHashMap;
import n00.C7437b;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p179h.AbstractC5200a;
import p306m8.C7238b;
import p522w9.AbstractC11227oc;
import p578y9.AbstractC12718x9;

/* JADX INFO: renamed from: v.t */
/* JADX INFO: loaded from: classes.dex */
public final class C10591t extends CheckedTextView {

    /* JADX INFO: renamed from: a */
    public final C7437b f42330a;

    /* JADX INFO: renamed from: b */
    public final C10576q f42331b;

    /* JADX INFO: renamed from: c */
    public final C10587s0 f42332c;

    /* JADX INFO: renamed from: d */
    public C10611x f42333d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10591t(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        AbstractC10575p3.m19858a(context);
        AbstractC10570o3.m19855a(getContext(), this);
        C10587s0 c10587s0 = new C10587s0(this);
        this.f42332c = c10587s0;
        c10587s0.m19886g(attributeSet, R.attr.checkedTextViewStyle);
        c10587s0.m19882b();
        C10576q c10576q = new C10576q(this);
        this.f42331b = c10576q;
        c10576q.m19862d(attributeSet, R.attr.checkedTextViewStyle);
        this.f42330a = new C7437b(this);
        Context context2 = getContext();
        int[] iArr = AbstractC5200a.f24268l;
        C7238b c7238bM15540C = C7238b.m15540C(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) c7238bM15540C.f30698c;
        Context context3 = getContext();
        TypedArray typedArray2 = (TypedArray) c7238bM15540C.f30698c;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3892l0.m11302b(this, context3, iArr, attributeSet, typedArray2, R.attr.checkedTextViewStyle, 0);
        try {
            if (typedArray.hasValue(4) && (resourceId2 = typedArray.getResourceId(4, 0)) != 0) {
                try {
                    setCheckMarkDrawable(AbstractC11227oc.m20516a(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(1)) {
                        setCheckMarkDrawable(AbstractC11227oc.m20516a(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(1) && (resourceId = typedArray.getResourceId(1, 0)) != 0) {
                setCheckMarkDrawable(AbstractC11227oc.m20516a(getContext(), resourceId));
            }
            if (typedArray.hasValue(6)) {
                setCheckMarkTintList(c7238bM15540C.m15565r(6));
            }
            if (typedArray.hasValue(7)) {
                setCheckMarkTintMode(AbstractC10518e1.m19806b(typedArray.getInt(7, -1), null));
            }
            c7238bM15540C.m15545F();
            getEmojiTextViewHelper().m19910b(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th2) {
            c7238bM15540C.m15545F();
            throw th2;
        }
    }

    private C10611x getEmojiTextViewHelper() {
        if (this.f42333d == null) {
            this.f42333d = new C10611x(this);
        }
        return this.f42333d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C10587s0 c10587s0 = this.f42332c;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
        C10576q c10576q = this.f42331b;
        if (c10576q != null) {
            c10576q.m19859a();
        }
        C7437b c7437b = this.f42330a;
        if (c7437b != null) {
            c7437b.m15962c();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C10576q c10576q = this.f42331b;
        if (c10576q != null) {
            return c10576q.m19860b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C10576q c10576q = this.f42331b;
        if (c10576q != null) {
            return c10576q.m19861c();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C7437b c7437b = this.f42330a;
        if (c7437b != null) {
            return (ColorStateList) c7437b.f31129e;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C7437b c7437b = this.f42330a;
        if (c7437b != null) {
            return (PorterDuff.Mode) c7437b.f31130f;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f42332c.m19884e();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f42332c.m19885f();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        AbstractC12718x9.m22230a(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z9) {
        super.setAllCaps(z9);
        getEmojiTextViewHelper().m19911c(z9);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C10576q c10576q = this.f42331b;
        if (c10576q != null) {
            c10576q.m19863e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        C10576q c10576q = this.f42331b;
        if (c10576q != null) {
            c10576q.m19864f(i11);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C7437b c7437b = this.f42330a;
        if (c7437b != null) {
            if (c7437b.f31127c) {
                c7437b.f31127c = false;
            } else {
                c7437b.f31127c = true;
                c7437b.m15962c();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C10587s0 c10587s0 = this.f42332c;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C10587s0 c10587s0 = this.f42332c;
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

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C10576q c10576q = this.f42331b;
        if (c10576q != null) {
            c10576q.m19866h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C10576q c10576q = this.f42331b;
        if (c10576q != null) {
            c10576q.m19867i(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C7437b c7437b = this.f42330a;
        if (c7437b != null) {
            c7437b.f31129e = colorStateList;
            c7437b.f31125a = true;
            c7437b.m15962c();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C7437b c7437b = this.f42330a;
        if (c7437b != null) {
            c7437b.f31130f = mode;
            c7437b.f31126b = true;
            c7437b.m15962c();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C10587s0 c10587s0 = this.f42332c;
        c10587s0.m19888i(colorStateList);
        c10587s0.m19882b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C10587s0 c10587s0 = this.f42332c;
        c10587s0.m19889j(mode);
        c10587s0.m19882b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i11) {
        super.setTextAppearance(context, i11);
        C10587s0 c10587s0 = this.f42332c;
        if (c10587s0 != null) {
            c10587s0.m19887h(context, i11);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i11) {
        setCheckMarkDrawable(AbstractC11227oc.m20516a(getContext(), i11));
    }
}
