package p278l5;

import android.content.Context;
import android.os.Handler;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.picker.widget.C0581a;
import androidx.picker.widget.SeslNumberPicker;
import p005a4.RunnableC0090b;
import p012ab.RunnableC0209u;

/* JADX INFO: renamed from: l5.y */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC6616y implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28920a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0581a f28921b;

    public /* synthetic */ RunnableC6616y(C0581a c0581a, int i11) {
        this.f28920a = i11;
        this.f28921b = c0581a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28920a) {
            case 0:
                C0581a c0581a = this.f28921b;
                Context context = (Context) c0581a.f19915c;
                EditText editText = c0581a.f2477f;
                InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
                if (inputMethodManager != null && c0581a.f2491k0 && editText.isFocused() && !inputMethodManager.showSoftInput(editText, 0)) {
                    ((SeslNumberPicker) c0581a.f19914b).postDelayed(new RunnableC0209u(19, this), 20L);
                    break;
                }
                break;
            case 1:
                C0581a c0581a2 = this.f28921b;
                int i11 = c0581a2.f2419D;
                if (i11 != 0) {
                    c0581a2.f2507s0 = true;
                    c0581a2.f2425G = c0581a2.f2511u0;
                    int i12 = c0581a2.f2500p;
                    int i13 = c0581a2.f2496n;
                    int i14 = i12 != i13 ? i11 : -i11;
                    int i15 = i12 - i13;
                    boolean z9 = c0581a2.f2451T;
                    int i16 = (z9 || i15 >= 5) ? 5 : i15;
                    float f11 = (z9 || i15 >= 5) ? 5.4f : i15 + 0.4f;
                    boolean z11 = c0581a2.f2487i0;
                    int i17 = z11 ? i14 : i16 * i11;
                    if (!z11) {
                        i14 = (int) (i11 * f11);
                    }
                    c0581a2.m1608U(i17);
                    ((SeslNumberPicker) c0581a2.f19914b).invalidate();
                    new Handler().postDelayed(new RunnableC0090b(i14, 2, this), 0);
                } else {
                    c0581a2.f2509t0 = true;
                }
                break;
            case 2:
                C0581a c0581a3 = this.f28921b;
                c0581a3.f2459X = true;
                if (c0581a3.f2489j0) {
                    c0581a3.f2505r0 = true;
                    break;
                }
                break;
            default:
                C0581a c0581a4 = this.f28921b;
                c0581a4.f2459X = true;
                c0581a4.f2461Y = true;
                c0581a4.m1590A(true ^ c0581a4.f2504r);
                break;
        }
    }
}
