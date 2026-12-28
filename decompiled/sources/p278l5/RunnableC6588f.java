package p278l5;

import androidx.picker.widget.SeslDatePicker;
import p430rr.C9120v0;
import p430rr.RunnableC9043k0;
import p609zb.C13083j;

/* JADX INFO: renamed from: l5.f */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC6588f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28773a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f28774b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f28775c;

    public RunnableC6588f(RunnableC9043k0 runnableC9043k0, boolean z9) {
        this.f28775c = runnableC9043k0;
        this.f28774b = z9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28773a) {
            case 0:
                SeslDatePicker seslDatePicker = (SeslDatePicker) this.f28775c;
                if (this.f28774b) {
                    seslDatePicker.setCalendarCurrentPage(seslDatePicker.f2316E2 + 1);
                } else {
                    seslDatePicker.setCalendarCurrentPage(seslDatePicker.f2316E2 - 1);
                }
                seslDatePicker.postDelayed(this, 300L);
                break;
            default:
                C9120v0 c9120v0 = (C9120v0) ((RunnableC9043k0) this.f28775c).f37548c;
                if (this.f28774b) {
                    c9120v0.f37797v = true;
                    if (c9120v0.f37793r > 0) {
                        C13083j c13083j = c9120v0.f37796u;
                        c13083j.f48262a = false;
                        c13083j.m22560b();
                    }
                }
                c9120v0.f37800y = false;
                break;
        }
    }

    public RunnableC6588f(SeslDatePicker seslDatePicker) {
        this.f28775c = seslDatePicker;
    }
}
