package p491v;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import androidx.core.widget.InterfaceC0324k0;
import com.samsung.android.app.smartcapture.R;
import n00.C7437b;
import p522w9.AbstractC11227oc;

/* JADX INFO: renamed from: v.d0 */
/* JADX INFO: loaded from: classes.dex */
public class C10511d0 extends RadioButton implements InterfaceC0324k0 {

    /* JADX INFO: renamed from: a */
    public final C7437b f42031a;

    /* JADX INFO: renamed from: b */
    public final C10576q f42032b;

    /* JADX INFO: renamed from: c */
    public final C10587s0 f42033c;

    /* JADX INFO: renamed from: d */
    public C10611x f42034d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10511d0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        AbstractC10575p3.m19858a(context);
        AbstractC10570o3.m19855a(getContext(), this);
        C7437b c7437b = new C7437b(this);
        this.f42031a = c7437b;
        c7437b.m15963g(attributeSet, R.attr.radioButtonStyle);
        C10576q c10576q = new C10576q(this);
        this.f42032b = c10576q;
        c10576q.m19862d(attributeSet, R.attr.radioButtonStyle);
        C10587s0 c10587s0 = new C10587s0(this);
        this.f42033c = c10587s0;
        c10587s0.m19886g(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().m19910b(attributeSet, R.attr.radioButtonStyle);
    }

    private C10611x getEmojiTextViewHelper() {
        if (this.f42034d == null) {
            this.f42034d = new C10611x(this);
        }
        return this.f42034d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C10576q c10576q = this.f42032b;
        if (c10576q != null) {
            c10576q.m19859a();
        }
        C10587s0 c10587s0 = this.f42033c;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C10576q c10576q = this.f42032b;
        if (c10576q != null) {
            return c10576q.m19860b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C10576q c10576q = this.f42032b;
        if (c10576q != null) {
            return c10576q.m19861c();
        }
        return null;
    }

    @Override // androidx.core.widget.InterfaceC0324k0
    public ColorStateList getSupportButtonTintList() {
        C7437b c7437b = this.f42031a;
        if (c7437b != null) {
            return (ColorStateList) c7437b.f31129e;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C7437b c7437b = this.f42031a;
        if (c7437b != null) {
            return (PorterDuff.Mode) c7437b.f31130f;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f42033c.m19884e();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f42033c.m19885f();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z9) {
        super.setAllCaps(z9);
        getEmojiTextViewHelper().m19911c(z9);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C10576q c10576q = this.f42032b;
        if (c10576q != null) {
            c10576q.m19863e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        C10576q c10576q = this.f42032b;
        if (c10576q != null) {
            c10576q.m19864f(i11);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C7437b c7437b = this.f42031a;
        if (c7437b != null) {
            if (c7437b.f31127c) {
                c7437b.f31127c = false;
            } else {
                c7437b.f31127c = true;
                c7437b.m15961b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C10587s0 c10587s0 = this.f42033c;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C10587s0 c10587s0 = this.f42033c;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
    }

    public void setEmojiCompatEnabled(boolean z9) {
        getEmojiTextViewHelper().m19912d(z9);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m19909a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C10576q c10576q = this.f42032b;
        if (c10576q != null) {
            c10576q.m19866h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C10576q c10576q = this.f42032b;
        if (c10576q != null) {
            c10576q.m19867i(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC0324k0
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C7437b c7437b = this.f42031a;
        if (c7437b != null) {
            c7437b.f31129e = colorStateList;
            c7437b.f31125a = true;
            c7437b.m15961b();
        }
    }

    @Override // androidx.core.widget.InterfaceC0324k0
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C7437b c7437b = this.f42031a;
        if (c7437b != null) {
            c7437b.f31130f = mode;
            c7437b.f31126b = true;
            c7437b.m15961b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C10587s0 c10587s0 = this.f42033c;
        c10587s0.m19888i(colorStateList);
        c10587s0.m19882b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C10587s0 c10587s0 = this.f42033c;
        c10587s0.m19889j(mode);
        c10587s0.m19882b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i11) {
        setButtonDrawable(AbstractC11227oc.m20516a(getContext(), i11));
    }
}
