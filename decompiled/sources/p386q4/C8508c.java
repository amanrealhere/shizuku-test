package p386q4;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import p20.C8114d;
import p336o4.AbstractC7799f;
import p336o4.C7801h;
import p413r2.AbstractC8832i;
import p413r2.C8833j;
import p450t0.C9619a1;

/* JADX INFO: renamed from: q4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C8508c extends AbstractC7799f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36074a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f36075b;

    /* JADX INFO: renamed from: c */
    public final Object f36076c;

    public C8508c(TextView textView, C8509d c8509d) {
        this.f36075b = new WeakReference(textView);
        this.f36076c = new WeakReference(c8509d);
    }

    @Override // p336o4.AbstractC7799f
    /* JADX INFO: renamed from: a */
    public void mo16530a() {
        switch (this.f36074a) {
            case 1:
                ((C8114d) this.f36076c).f34309b = AbstractC8832i.f36841a;
                break;
        }
    }

    @Override // p336o4.AbstractC7799f
    /* JADX INFO: renamed from: b */
    public final void mo16531b() throws Throwable {
        InputFilter[] filters;
        int length;
        switch (this.f36074a) {
            case 0:
                TextView textView = (TextView) ((WeakReference) this.f36075b).get();
                InputFilter inputFilter = (InputFilter) ((WeakReference) this.f36076c).get();
                if (inputFilter != null && textView != null && (filters = textView.getFilters()) != null) {
                    for (InputFilter inputFilter2 : filters) {
                        if (inputFilter2 == inputFilter) {
                            if (textView.isAttachedToWindow()) {
                                CharSequence text = textView.getText();
                                C7801h c7801hM16533a = C7801h.m16533a();
                                if (text == null) {
                                    length = 0;
                                } else {
                                    c7801hM16533a.getClass();
                                    length = text.length();
                                }
                                CharSequence charSequenceM16538f = c7801hM16533a.m16538f(0, length, 0, text);
                                if (text != charSequenceM16538f) {
                                    int selectionStart = Selection.getSelectionStart(charSequenceM16538f);
                                    int selectionEnd = Selection.getSelectionEnd(charSequenceM16538f);
                                    textView.setText(charSequenceM16538f);
                                    if (charSequenceM16538f instanceof Spannable) {
                                        Spannable spannable = (Spannable) charSequenceM16538f;
                                        if (selectionStart >= 0 && selectionEnd >= 0) {
                                            Selection.setSelection(spannable, selectionStart, selectionEnd);
                                        } else if (selectionStart >= 0) {
                                            Selection.setSelection(spannable, selectionStart);
                                        } else if (selectionEnd >= 0) {
                                            Selection.setSelection(spannable, selectionEnd);
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                ((C9619a1) this.f36075b).setValue(Boolean.TRUE);
                ((C8114d) this.f36076c).f34309b = new C8833j(true);
                break;
        }
    }

    public C8508c(C9619a1 c9619a1, C8114d c8114d) {
        this.f36075b = c9619a1;
        this.f36076c = c8114d;
    }
}
