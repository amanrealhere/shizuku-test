package p278l5;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.picker.widget.C0581a;
import androidx.picker.widget.SeslDatePicker;

/* JADX INFO: renamed from: l5.a */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnFocusChangeListenerC6578a implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28750a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f28751b;

    public /* synthetic */ ViewOnFocusChangeListenerC6578a(int i11, Object obj) {
        this.f28750a = i11;
        this.f28751b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z9) {
        switch (this.f28750a) {
            case 0:
                if (!z9) {
                    ((SeslDatePicker) this.f28751b).m1566n();
                }
                break;
            case 1:
                if (z9) {
                    SeslDatePicker seslDatePicker = (SeslDatePicker) this.f28751b;
                    if (seslDatePicker.f2365n2 == 1) {
                        seslDatePicker.setEditTextMode(false);
                    }
                }
                break;
            default:
                C0581a c0581a = (C0581a) this.f28751b;
                EditText editText = c0581a.f2477f;
                if (!z9) {
                    editText.setSelection(0, 0);
                    String strValueOf = String.valueOf(((TextView) view).getText());
                    int iM1597H = c0581a.m1597H(strValueOf);
                    if (TextUtils.isEmpty(strValueOf) || c0581a.f2500p == iM1597H) {
                        int i11 = c0581a.f2502q;
                        if (i11 != 1 && c0581a.f2504r && c0581a.f2506s) {
                            c0581a.m1590A(iM1597H % i11 == 0);
                        } else {
                            c0581a.m1616c0();
                        }
                    } else {
                        int i12 = c0581a.f2502q;
                        if (i12 != 1 && c0581a.f2504r) {
                            c0581a.m1590A(iM1597H % i12 == 0);
                        }
                        c0581a.m1611X(iM1597H, true);
                    }
                } else {
                    c0581a.m1609V(true);
                    editText.selectAll();
                }
                break;
        }
    }
}
