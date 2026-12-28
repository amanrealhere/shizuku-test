package p278l5;

import android.util.Log;
import android.view.WindowInsetsAnimation;
import androidx.picker.widget.C0581a;
import androidx.picker.widget.SeslNumberPicker;
import java.util.List;
import java.util.WeakHashMap;
import p004a3.C0080h;
import p083d4.AbstractC3883i0;
import p083d4.AbstractC3898n0;
import p083d4.AbstractC3915v0;
import p083d4.C3896m1;
import p083d4.C3919x0;

/* JADX INFO: renamed from: l5.x */
/* JADX INFO: loaded from: classes.dex */
public final class C6615x extends AbstractC3915v0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0581a f28919b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6615x(C0581a c0581a) {
        super(1);
        this.f28919b = c0581a;
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: m */
    public final C3896m1 mo11344m(C3896m1 c3896m1, List list) {
        return c3896m1;
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: n */
    public final C0080h mo11345n(C3919x0 c3919x0, C0080h c0080h) {
        if ((((WindowInsetsAnimation) c3919x0.f20507a.f36396b).getTypeMask() & 8) != 0) {
            C0581a c0581a = this.f28919b;
            SeslNumberPicker seslNumberPicker = (SeslNumberPicker) c0581a.f19914b;
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            C3896m1 c3896m1M11290a = AbstractC3883i0.m11290a(seslNumberPicker);
            if (c3896m1M11290a != null) {
                boolean zMo11296m = c3896m1M11290a.f20458a.mo11296m(8);
                if (zMo11296m) {
                    c0581a.f2476e1 = false;
                    C0581a.f2411k1 = false;
                }
                if (!c0581a.f2479f1 || zMo11296m) {
                    c0581a.f2479f1 = zMo11296m;
                } else {
                    c0581a.f2479f1 = false;
                    if (c0581a.f2491k0 && c0581a.f2477f.isFocused()) {
                        if (c0581a.f2476e1 || C0581a.f2411k1) {
                            c0581a.f2476e1 = false;
                            C0581a.f2411k1 = false;
                            Log.d("a", "Soft keyboard dismissed by Physical/BT Keyboard typing owner.");
                            return c0080h;
                        }
                        Log.d("a", "Soft keyboard dismissed by actual Back button/gesture instantly");
                        c0581a.f2506s = true;
                        c0581a.m1609V(false);
                        return c0080h;
                    }
                }
            }
        }
        return c0080h;
    }
}
