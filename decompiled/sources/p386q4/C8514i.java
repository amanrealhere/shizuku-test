package p386q4;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import p336o4.C7801h;

/* JADX INFO: renamed from: q4.i */
/* JADX INFO: loaded from: classes.dex */
public final class C8514i implements TextWatcher {

    /* JADX INFO: renamed from: a */
    public final EditText f36087a;

    /* JADX INFO: renamed from: b */
    public C8513h f36088b;

    /* JADX INFO: renamed from: c */
    public boolean f36089c = true;

    public C8514i(EditText editText) {
        this.f36087a = editText;
    }

    /* JADX INFO: renamed from: a */
    public static void m17616a(EditText editText, int i11) {
        int length;
        if (i11 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C7801h c7801hM16533a = C7801h.m16533a();
            if (editableText == null) {
                length = 0;
            } else {
                c7801hM16533a.getClass();
                length = editableText.length();
            }
            c7801hM16533a.m16538f(0, length, 0, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) throws Throwable {
        EditText editText = this.f36087a;
        if (!editText.isInEditMode() && this.f36089c && C7801h.m16534c() && i12 <= i13 && (charSequence instanceof Spannable)) {
            int iM16535b = C7801h.m16533a().m16535b();
            if (iM16535b != 0) {
                if (iM16535b == 1) {
                    C7801h.m16533a().m16538f(i11, i13 + i11, 0, (Spannable) charSequence);
                    return;
                } else if (iM16535b != 3) {
                    return;
                }
            }
            C7801h c7801hM16533a = C7801h.m16533a();
            if (this.f36088b == null) {
                this.f36088b = new C8513h(editText);
            }
            c7801hM16533a.m16539g(this.f36088b);
        }
    }
}
