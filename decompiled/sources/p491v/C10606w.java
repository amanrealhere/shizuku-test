package p491v;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import com.samsung.android.app.smartcapture.R;
import p578y9.AbstractC12718x9;
import t00.C9699a;

/* JADX INFO: renamed from: v.w */
/* JADX INFO: loaded from: classes.dex */
public class C10606w extends EditText {

    /* JADX INFO: renamed from: a */
    public final C10576q f42355a;

    /* JADX INFO: renamed from: b */
    public final C10587s0 f42356b;

    /* JADX INFO: renamed from: c */
    public final C9699a f42357c;

    /* JADX INFO: renamed from: d */
    public C10601v f42358d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10606w(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.editTextStyle);
        AbstractC10575p3.m19858a(context);
        AbstractC10570o3.m19855a(getContext(), this);
        C10576q c10576q = new C10576q(this);
        this.f42355a = c10576q;
        c10576q.m19862d(attributeSet, R.attr.editTextStyle);
        C10587s0 c10587s0 = new C10587s0(this);
        this.f42356b = c10587s0;
        c10587s0.m19886g(attributeSet, R.attr.editTextStyle);
        c10587s0.m19882b();
        C9699a c9699a = new C9699a(this);
        this.f42357c = c9699a;
        c9699a.m18976D0(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = isFocusable();
        boolean zIsClickable = isClickable();
        boolean zIsLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener keyListenerM18973A0 = c9699a.m18973A0(keyListener);
        if (keyListenerM18973A0 == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerM18973A0);
        setRawInputType(inputType);
        setFocusable(zIsFocusable);
        setClickable(zIsClickable);
        setLongClickable(zIsLongClickable);
    }

    private C10601v getSuperCaller() {
        if (this.f42358d == null) {
            this.f42358d = new C10601v(this);
        }
        return this.f42358d;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C10576q c10576q = this.f42355a;
        if (c10576q != null) {
            c10576q.m19859a();
        }
        C10587s0 c10587s0 = this.f42356b;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C10576q c10576q = this.f42355a;
        if (c10576q != null) {
            return c10576q.m19860b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C10576q c10576q = this.f42355a;
        if (c10576q != null) {
            return c10576q.m19861c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f42356b.m19884e();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f42356b.m19885f();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return super.getTextClassifier();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f42356b.getClass();
        AbstractC12718x9.m22230a(inputConnectionOnCreateInputConnection, editorInfo, this);
        return this.f42357c.m18980H0(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C10576q c10576q = this.f42355a;
        if (c10576q != null) {
            c10576q.m19863e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        C10576q c10576q = this.f42355a;
        if (c10576q != null) {
            c10576q.m19864f(i11);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C10587s0 c10587s0 = this.f42356b;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C10587s0 c10587s0 = this.f42356b;
        if (c10587s0 != null) {
            c10587s0.m19882b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z9) {
        this.f42357c.m18983K0(z9);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f42357c.m18973A0(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C10576q c10576q = this.f42355a;
        if (c10576q != null) {
            c10576q.m19866h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C10576q c10576q = this.f42355a;
        if (c10576q != null) {
            c10576q.m19867i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C10587s0 c10587s0 = this.f42356b;
        c10587s0.m19888i(colorStateList);
        c10587s0.m19882b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C10587s0 c10587s0 = this.f42356b;
        c10587s0.m19889j(mode);
        c10587s0.m19882b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i11) {
        super.setTextAppearance(context, i11);
        C10587s0 c10587s0 = this.f42356b;
        if (c10587s0 != null) {
            c10587s0.m19887h(context, i11);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        super.setTextClassifier(textClassifier);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return super.getText();
    }
}
