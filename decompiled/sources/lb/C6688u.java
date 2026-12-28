package lb;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: renamed from: lb.u */
/* JADX INFO: loaded from: classes.dex */
public final class C6688u implements TextWatcher {

    /* JADX INFO: renamed from: a */
    public int f29231a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EditText f29232b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ TextInputLayout f29233c;

    public C6688u(TextInputLayout textInputLayout, EditText editText) {
        this.f29233c = textInputLayout;
        this.f29232b = editText;
        this.f29231a = editText.getLineCount();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        TextInputLayout textInputLayout = this.f29233c;
        textInputLayout.m3786w(!textInputLayout.f7325t3, false);
        if (textInputLayout.f7280V1) {
            textInputLayout.m3779p(editable);
        }
        if (textInputLayout.f7313o2) {
            textInputLayout.m3787x(editable);
        }
        EditText editText = this.f29232b;
        int lineCount = editText.getLineCount();
        int i11 = this.f29231a;
        if (lineCount != i11) {
            if (lineCount < i11) {
                int minimumHeight = editText.getMinimumHeight();
                int i12 = textInputLayout.f7310m3;
                if (minimumHeight != i12) {
                    editText.setMinimumHeight(i12);
                }
            }
            this.f29231a = lineCount;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
