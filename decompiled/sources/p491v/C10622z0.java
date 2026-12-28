package p491v;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: renamed from: v.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10622z0 extends ToggleButton {

    /* JADX INFO: renamed from: a */
    public final C10576q f42428a;

    /* JADX INFO: renamed from: b */
    public final C10587s0 f42429b;

    /* JADX INFO: renamed from: c */
    public C10611x f42430c;

    public C10622z0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyleToggle);
        AbstractC10570o3.m19855a(getContext(), this);
        C10576q c10576q = new C10576q(this);
        this.f42428a = c10576q;
        c10576q.m19862d(attributeSet, R.attr.buttonStyleToggle);
        C10587s0 c10587s0 = new C10587s0(this);
        this.f42429b = c10587s0;
        c10587s0.m19886g(attributeSet, R.attr.buttonStyleToggle);
        getEmojiTextViewHelper().m19910b(attributeSet, R.attr.buttonStyleToggle);
    }

    private C10611x getEmojiTextViewHelper() {
        if (this.f42430c == null) {
            this.f42430c = new C10611x(this);
        }
        return this.f42430c;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C10576q c10576q = this.f42428a;
        if (c10576q != null) {
            c10576q.m19859a();
        }
        C10587s0 c10587s0 = this.f42429b;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C10576q c10576q = this.f42428a;
        if (c10576q != null) {
            return c10576q.m19860b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C10576q c10576q = this.f42428a;
        if (c10576q != null) {
            return c10576q.m19861c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f42429b.m19884e();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f42429b.m19885f();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z9) {
        super.setAllCaps(z9);
        getEmojiTextViewHelper().m19911c(z9);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C10576q c10576q = this.f42428a;
        if (c10576q != null) {
            c10576q.m19863e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        C10576q c10576q = this.f42428a;
        if (c10576q != null) {
            c10576q.m19864f(i11);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C10587s0 c10587s0 = this.f42429b;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C10587s0 c10587s0 = this.f42429b;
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
        C10576q c10576q = this.f42428a;
        if (c10576q != null) {
            c10576q.m19866h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C10576q c10576q = this.f42428a;
        if (c10576q != null) {
            c10576q.m19867i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C10587s0 c10587s0 = this.f42429b;
        c10587s0.m19888i(colorStateList);
        c10587s0.m19882b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C10587s0 c10587s0 = this.f42429b;
        c10587s0.m19889j(mode);
        c10587s0.m19882b();
    }
}
