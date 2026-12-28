package p278l5;

import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.NumberKeyListener;
import androidx.picker.widget.C0581a;
import java.util.Locale;

/* JADX INFO: renamed from: l5.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6589f0 extends NumberKeyListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0581a f28776a;

    public C6589f0(C0581a c0581a) {
        this.f28776a = c0581a;
    }

    @Override // android.text.method.NumberKeyListener, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i11, int i12, Spanned spanned, int i13, int i14) {
        C0581a c0581a = this.f28776a;
        boolean z9 = true;
        if (c0581a.f2494m == null) {
            CharSequence charSequenceFilter = super.filter(charSequence, i11, i12, spanned, i13, i14);
            if (charSequenceFilter == null) {
                charSequenceFilter = charSequence.subSequence(i11, i12);
            }
            String str = String.valueOf(spanned.subSequence(0, i13)) + ((Object) charSequenceFilter) + ((Object) spanned.subSequence(i14, spanned.length()));
            if ("".equals(str)) {
                if (i12 <= i11) {
                    return str;
                }
                if (c0581a.f2491k0) {
                    if (c0581a.f2468b1 == null) {
                        C0581a.m1589z(c0581a);
                    }
                    c0581a.f2468b1.show();
                }
                c0581a.f2477f.post(new RunnableC6587e0(this, spanned.length() >= c0581a.m1594E(c0581a.f2498o).length(), spanned.length()));
                return spanned.subSequence(i13, i14);
            }
            if (c0581a.m1597H(str) <= c0581a.f2498o && str.length() <= c0581a.m1594E(c0581a.f2498o).length()) {
                return charSequenceFilter;
            }
            if (c0581a.f2491k0) {
                if (c0581a.f2468b1 == null) {
                    C0581a.m1589z(c0581a);
                }
                c0581a.f2468b1.show();
            }
            c0581a.f2477f.post(new RunnableC6587e0(this, spanned.length() >= c0581a.m1594E(c0581a.f2498o).length(), spanned.length()));
            return spanned.subSequence(i13, i14);
        }
        String strValueOf = String.valueOf(charSequence.subSequence(i11, i12));
        String lowerCase = String.valueOf(String.valueOf(spanned.subSequence(0, i13)) + ((Object) strValueOf) + ((Object) spanned.subSequence(i14, spanned.length()))).toLowerCase();
        boolean z11 = "vi".equals(Locale.getDefault().getLanguage()) && "inputType=month_edittext".equals(c0581a.f2477f.getPrivateImeOptions());
        for (String str2 : c0581a.f2494m) {
            String lowerCase2 = str2.toLowerCase();
            if ((z11 && lowerCase2.equals(lowerCase)) || lowerCase2.startsWith(lowerCase)) {
                return strValueOf;
            }
        }
        if (c0581a.f2491k0 && !TextUtils.isEmpty(lowerCase)) {
            if (c0581a.f2468b1 == null) {
                C0581a.m1589z(c0581a);
            }
            c0581a.f2468b1.show();
        }
        String[] strArr = c0581a.f2494m;
        int length = strArr.length;
        int i15 = 0;
        while (true) {
            if (i15 >= length) {
                z9 = false;
                break;
            }
            if (strArr[i15].equalsIgnoreCase(spanned.toString())) {
                break;
            }
            i15++;
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            c0581a.f2477f.post(new RunnableC6587e0(this, z9, spanned.length()));
        }
        return TextUtils.isEmpty(strValueOf) ? "" : spanned.subSequence(i13, i14);
    }

    @Override // android.text.method.NumberKeyListener
    public final char[] getAcceptedChars() {
        return C0581a.f2412l1;
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return 1;
    }
}
