package p083d4;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Map;

/* JADX INFO: renamed from: d4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3864c {

    /* JADX INFO: renamed from: a */
    public final Context f20425a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3867d f20426b;

    /* JADX INFO: renamed from: c */
    public VelocityTracker f20427c;

    /* JADX INFO: renamed from: d */
    public float f20428d;

    /* JADX INFO: renamed from: e */
    public int f20429e = -1;

    /* JADX INFO: renamed from: f */
    public int f20430f = -1;

    /* JADX INFO: renamed from: g */
    public int f20431g = -1;

    /* JADX INFO: renamed from: h */
    public final int[] f20432h = {EnumC1814f0.EDITION_MAX_VALUE, 0};

    public C3864c(Context context, InterfaceC3867d interfaceC3867d) {
        this.f20425a = context;
        this.f20426b = interfaceC3867d;
    }

    /* JADX INFO: renamed from: a */
    public final void m11242a(MotionEvent motionEvent, int i11) {
        boolean z9;
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        int i12 = this.f20430f;
        int[] iArr = this.f20432h;
        if (i12 == source && this.f20431g == deviceId && this.f20429e == i11) {
            z9 = false;
        } else {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(this.f20425a);
            iArr[0] = viewConfiguration.getScaledMinimumFlingVelocity(motionEvent.getDeviceId(), i11, motionEvent.getSource());
            iArr[1] = viewConfiguration.getScaledMaximumFlingVelocity(motionEvent.getDeviceId(), i11, motionEvent.getSource());
            this.f20430f = source;
            this.f20431g = deviceId;
            this.f20429e = i11;
            z9 = true;
        }
        if (iArr[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f20427c;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f20427c = null;
                return;
            }
            return;
        }
        if (this.f20427c == null) {
            this.f20427c = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = this.f20427c;
        Map map = AbstractC3862b0.f20424a;
        velocityTracker2.addMovement(motionEvent);
        velocityTracker2.computeCurrentVelocity(1000, Float.MAX_VALUE);
        AbstractC2834b.m8509z(AbstractC3862b0.f20424a.get(velocityTracker2));
        float axisVelocity = velocityTracker2.getAxisVelocity(i11);
        InterfaceC3867d interfaceC3867d = this.f20426b;
        float fMo879f = interfaceC3867d.mo879f() * axisVelocity;
        float fSignum = Math.signum(fMo879f);
        if (z9 || (fSignum != Math.signum(this.f20428d) && fSignum != 0.0f)) {
            interfaceC3867d.mo880g();
        }
        if (Math.abs(fMo879f) < iArr[0]) {
            return;
        }
        int i13 = iArr[1];
        float fMax = Math.max(-i13, Math.min(fMo879f, i13));
        this.f20428d = interfaceC3867d.mo878b(fMax) ? fMax : 0.0f;
    }
}
