package p081d2;

import android.os.SystemClock;
import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: d2.p */
/* JADX INFO: loaded from: classes.dex */
public final class C3782p extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f20144b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3790r f20145c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3782p(C3790r c3790r, int i11) {
        super(0);
        this.f20144b = i11;
        this.f20145c = c3790r;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int actionMasked;
        switch (this.f20144b) {
            case 0:
                C3790r c3790r = this.f20145c;
                MotionEvent motionEvent = c3790r.f20201d3;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    c3790r.f20203e3 = SystemClock.uptimeMillis();
                    c3790r.post(c3790r.f20208h3);
                }
                return Unit.f28134a;
            default:
                return this.f20145c.get_viewTreeOwners();
        }
    }
}
