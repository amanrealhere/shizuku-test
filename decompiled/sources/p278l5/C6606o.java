package p278l5;

import android.view.KeyEvent;
import android.widget.TextView;
import androidx.picker.widget.C0581a;
import androidx.picker.widget.SeslDatePickerSpinnerLayout;
import androidx.picker.widget.SeslNumberPicker;

/* JADX INFO: renamed from: l5.o */
/* JADX INFO: loaded from: classes.dex */
public final class C6606o implements TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28902a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f28903b;

    public /* synthetic */ C6606o(int i11, Object obj) {
        this.f28902a = i11;
        this.f28903b = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
        switch (this.f28902a) {
            case 0:
                SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout = (SeslDatePickerSpinnerLayout) this.f28903b;
                if (i11 == 6) {
                    seslDatePickerSpinnerLayout.m1582l();
                    seslDatePickerSpinnerLayout.m1576d(false);
                }
                break;
            default:
                C6605n0 c6605n0 = (C6605n0) this.f28903b;
                SeslNumberPicker seslNumberPicker = c6605n0.f28885j;
                if (i11 == 6) {
                    if (!c6605n0.f28883h) {
                        C0581a c0581a = seslNumberPicker.f2405a;
                        if ((c0581a.f2502q == 1 || c0581a.f2504r) && seslNumberPicker.getValue() % 5 != 0) {
                            seslNumberPicker.f2405a.m1590A(false);
                        }
                    }
                    C6605n0.m14668a(c6605n0);
                    c6605n0.m14674g(false);
                }
                break;
        }
        return false;
    }
}
