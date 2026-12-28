package p278l5;

import android.view.ViewConfiguration;
import androidx.picker.widget.C0581a;
import androidx.picker.widget.SeslNumberPicker;

/* JADX INFO: renamed from: l5.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC6591g0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public int f28777a;

    /* JADX INFO: renamed from: b */
    public int f28778b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0581a f28779c;

    public RunnableC6591g0(C0581a c0581a) {
        this.f28779c = c0581a;
    }

    /* JADX INFO: renamed from: a */
    public final void m14650a() {
        C0581a c0581a = this.f28779c;
        int right = ((SeslNumberPicker) c0581a.f19914b).getRight();
        int bottom = ((SeslNumberPicker) c0581a.f19914b).getBottom();
        this.f28778b = 0;
        this.f28777a = 0;
        ((SeslNumberPicker) c0581a.f19914b).removeCallbacks(this);
        if (c0581a.f2472d0) {
            c0581a.f2472d0 = false;
            ((SeslNumberPicker) c0581a.f19914b).invalidate(0, c0581a.f2467b0, right, bottom);
        }
        if (c0581a.f2475e0) {
            c0581a.f2475e0 = false;
            ((SeslNumberPicker) c0581a.f19914b).invalidate(0, 0, right, c0581a.f2465a0);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0581a c0581a = this.f28779c;
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) c0581a.f19914b;
        int right = seslNumberPicker.getRight();
        int bottom = seslNumberPicker.getBottom();
        int i11 = this.f28778b;
        if (i11 == 1) {
            int i12 = this.f28777a;
            if (i12 == 1) {
                c0581a.f2472d0 = true;
                seslNumberPicker.invalidate(0, c0581a.f2467b0, right, bottom);
                return;
            } else {
                if (i12 != 2) {
                    return;
                }
                c0581a.f2475e0 = true;
                seslNumberPicker.invalidate(0, 0, right, c0581a.f2465a0);
                return;
            }
        }
        if (i11 != 2) {
            return;
        }
        int i13 = this.f28777a;
        if (i13 == 1) {
            if (!c0581a.f2472d0) {
                seslNumberPicker.postDelayed(this, ViewConfiguration.getPressedStateDuration());
            }
            c0581a.f2472d0 = !c0581a.f2472d0;
            seslNumberPicker.invalidate(0, c0581a.f2467b0, right, bottom);
            return;
        }
        if (i13 != 2) {
            return;
        }
        if (!c0581a.f2475e0) {
            seslNumberPicker.postDelayed(this, ViewConfiguration.getPressedStateDuration());
        }
        c0581a.f2475e0 = !c0581a.f2475e0;
        seslNumberPicker.invalidate(0, 0, right, c0581a.f2465a0);
    }
}
