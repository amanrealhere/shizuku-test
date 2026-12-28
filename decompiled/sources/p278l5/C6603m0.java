package p278l5;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;

/* JADX INFO: renamed from: l5.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6603m0 implements TextWatcher {

    /* JADX INFO: renamed from: a */
    public final int f28863a;

    /* JADX INFO: renamed from: b */
    public final int f28864b;

    /* JADX INFO: renamed from: c */
    public int f28865c = 0;

    /* JADX INFO: renamed from: d */
    public String f28866d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6605n0 f28867e;

    public C6603m0(C6605n0 c6605n0, int i11) {
        this.f28867e = c6605n0;
        this.f28863a = i11;
        int i12 = i11 + 1;
        this.f28864b = i12 >= 2 ? -1 : i12;
    }

    /* JADX INFO: renamed from: b */
    public static int m14666b(String str) {
        int i11 = 0;
        for (int i12 = 0; i12 < 70; i12++) {
            if (str.equals(Character.toString(C6605n0.f28868H[i12]))) {
                return i11 % 10;
            }
            i11++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public final void m14667a() {
        C6605n0 c6605n0 = this.f28867e;
        EditText[] editTextArr = c6605n0.f28873E;
        boolean zIsTouchExplorationEnabled = ((AccessibilityManager) c6605n0.f28877b.getSystemService("accessibility")).isTouchExplorationEnabled();
        int i11 = this.f28863a;
        if (zIsTouchExplorationEnabled) {
            if (i11 == 0) {
                c6605n0.m14673f(Integer.parseInt(String.valueOf(editTextArr[i11].getText())), true);
                editTextArr[i11].selectAll();
                return;
            } else {
                if (i11 == 1) {
                    c6605n0.m14675h(Integer.parseInt(String.valueOf(editTextArr[i11].getText())));
                    editTextArr[i11].selectAll();
                    return;
                }
                return;
            }
        }
        int i12 = this.f28864b;
        if (i12 >= 0) {
            editTextArr[i12].requestFocus();
            if (editTextArr[i11].isFocused()) {
                editTextArr[i11].clearFocus();
                return;
            }
            return;
        }
        if (i11 == 1) {
            c6605n0.m14675h(Integer.parseInt(String.valueOf(editTextArr[i11].getText())));
            editTextArr[i11].selectAll();
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.f28866d = charSequence.toString();
        this.f28865c = i13;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        C6605n0 c6605n0 = this.f28867e;
        EditText[] editTextArr = c6605n0.f28873E;
        int i14 = this.f28863a;
        String str = (String) editTextArr[i14].getTag();
        if (str != null && (str.equals("onClick") || str.equals("onLongClick"))) {
            editTextArr[i14].setTag("");
            return;
        }
        if (i14 == 0) {
            if (this.f28865c == 1) {
                if (charSequence.length() == 2) {
                    if (editTextArr[i14].isFocused()) {
                        m14667a();
                        return;
                    }
                    return;
                } else {
                    if (charSequence.length() > 0) {
                        int iM14666b = m14666b(charSequence.toString());
                        if ((iM14666b > 2 || (iM14666b > 1 && !c6605n0.f28880e)) && editTextArr[i14].isFocused()) {
                            m14667a();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (i14 != 1) {
            if (this.f28866d.length() < charSequence.length() && charSequence.length() == 2 && editTextArr[i14].isFocused()) {
                m14667a();
                return;
            }
            return;
        }
        if (this.f28865c == 1) {
            if (charSequence.length() == 2) {
                if (editTextArr[i14].isFocused()) {
                    m14667a();
                    return;
                }
                return;
            }
            if (charSequence.length() > 0) {
                int iM14666b2 = m14666b(charSequence.toString());
                if (iM14666b2 >= 6 && iM14666b2 <= 9) {
                    if (editTextArr[i14].isFocused()) {
                        c6605n0.f28882g = true;
                        m14667a();
                        return;
                    }
                    return;
                }
                if (c6605n0.f28882g && (iM14666b2 == 5 || iM14666b2 == 0)) {
                    c6605n0.f28882g = false;
                    c6605n0.f28883h = true;
                } else {
                    c6605n0.f28882g = false;
                    c6605n0.f28883h = false;
                }
            }
        }
    }
}
