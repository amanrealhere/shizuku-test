package lb;

import af.ViewOnClickListenerC0248f;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: renamed from: lb.s */
/* JADX INFO: loaded from: classes.dex */
public final class C6686s extends AbstractC6680m {

    /* JADX INFO: renamed from: e */
    public final int f29218e;

    /* JADX INFO: renamed from: f */
    public EditText f29219f;

    /* JADX INFO: renamed from: g */
    public final ViewOnClickListenerC0248f f29220g;

    public C6686s(C6679l c6679l, int i11) {
        super(c6679l);
        this.f29218e = R.drawable.design_password_eye;
        this.f29220g = new ViewOnClickListenerC0248f(17, this);
        if (i11 != 0) {
            this.f29218e = i11;
        }
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: b */
    public final void mo14797b() {
        m14799p();
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: c */
    public final int mo14764c() {
        return R.string.password_toggle_content_description;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: d */
    public final int mo14765d() {
        return this.f29218e;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: f */
    public final View.OnClickListener mo14767f() {
        return this.f29220g;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: j */
    public final boolean mo14798j() {
        return true;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: k */
    public final boolean mo14778k() {
        EditText editText = this.f29219f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: l */
    public final void mo14769l(EditText editText) {
        this.f29219f = editText;
        m14799p();
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: q */
    public final void mo14771q() {
        EditText editText = this.f29219f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f29219f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: r */
    public final void mo14772r() {
        EditText editText = this.f29219f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
