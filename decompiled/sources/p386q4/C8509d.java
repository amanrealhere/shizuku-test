package p386q4;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;
import p336o4.C7801h;

/* JADX INFO: renamed from: q4.d */
/* JADX INFO: loaded from: classes.dex */
public final class C8509d implements InputFilter {

    /* JADX INFO: renamed from: a */
    public final TextView f36077a;

    /* JADX INFO: renamed from: b */
    public C8508c f36078b;

    public C8509d(TextView textView) {
        this.f36077a = textView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r1 != 3) goto L27;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence filter(CharSequence charSequence, int i11, int i12, Spanned spanned, int i13, int i14) {
        TextView textView = this.f36077a;
        if (!textView.isInEditMode()) {
            int iM16535b = C7801h.m16533a().m16535b();
            if (iM16535b != 0) {
                if (iM16535b == 1) {
                    if ((i14 != 0 || i13 != 0 || spanned.length() != 0 || charSequence != textView.getText()) && charSequence != null) {
                        if (i11 != 0 || i12 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i11, i12);
                        }
                        return C7801h.m16533a().m16538f(0, charSequence.length(), 0, charSequence);
                    }
                }
            }
            C7801h c7801hM16533a = C7801h.m16533a();
            if (this.f36078b == null) {
                this.f36078b = new C8508c(textView, this);
            }
            c7801hM16533a.m16539g(this.f36078b);
            return charSequence;
        }
        return charSequence;
    }
}
