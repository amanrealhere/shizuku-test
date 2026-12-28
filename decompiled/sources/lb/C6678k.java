package lb;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: renamed from: lb.k */
/* JADX INFO: loaded from: classes.dex */
public final class C6678k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6679l f29146a;

    public C6678k(C6679l c6679l) {
        this.f29146a = c6679l;
    }

    /* JADX INFO: renamed from: a */
    public final void m14783a(TextInputLayout textInputLayout) {
        C6679l c6679l = this.f29146a;
        C6677j c6677j = c6679l.f29167q2;
        if (c6679l.f29164n2 == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = c6679l.f29164n2;
        if (editText != null) {
            editText.removeTextChangedListener(c6677j);
            if (c6679l.f29164n2.getOnFocusChangeListener() == c6679l.m14784a().mo14766e()) {
                c6679l.f29164n2.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        c6679l.f29164n2 = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(c6677j);
        }
        c6679l.m14784a().mo14769l(c6679l.f29164n2);
        c6679l.m14792i(c6679l.m14784a());
    }
}
