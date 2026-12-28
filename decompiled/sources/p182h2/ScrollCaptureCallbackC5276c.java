package p182h2;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import androidx.lifecycle.C0548l0;
import androidx.lifecycle.C0550m0;
import java.util.function.Consumer;
import kotlin.Unit;
import p021ay.AbstractC0878d0;
import p021ay.C0903l1;
import p021ay.C0915p1;
import p023b0.C0960d;
import p042c2.AbstractC1440j1;
import p104dv.AbstractC4040a;
import p203hy.C5518c;
import p208i2.C5616m;
import p257k3.AbstractC6317a;
import p299m1.AbstractC7041c;
import p299m1.AbstractC7044d0;
import p299m1.C7039b;
import p382q0.C8458w2;
import p450t0.C9629d;
import p494v2.C10647h;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11346v1;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: h2.c */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollCaptureCallbackC5276c implements ScrollCaptureCallback {

    /* JADX INFO: renamed from: a */
    public final C5616m f24498a;

    /* JADX INFO: renamed from: b */
    public final C10647h f24499b;

    /* JADX INFO: renamed from: c */
    public final C5282i f24500c;

    /* JADX INFO: renamed from: d */
    public final C5518c f24501d;

    /* JADX INFO: renamed from: e */
    public final C5280g f24502e;

    public ScrollCaptureCallbackC5276c(C5616m c5616m, C10647h c10647h, C5518c c5518c, C5282i c5282i) {
        this.f24498a = c5616m;
        this.f24499b = c10647h;
        this.f24500c = c5282i;
        this.f24501d = new C5518c(c5518c.f25365b.mo2091j(C5278e.f24504a));
        this.f24502e = new C5280g(c10647h.f42527d - c10647h.f42525b, new C8458w2(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00da  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:54:0x0121  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m12754a(ScrollCaptureCallbackC5276c scrollCaptureCallbackC5276c, ScrollCaptureSession scrollCaptureSession, C10647h c10647h, AbstractC9529c abstractC9529c) {
        C5274a c5274a;
        int i11;
        int i12;
        ScrollCaptureCallbackC5276c scrollCaptureCallbackC5276c2;
        ScrollCaptureSession scrollCaptureSession2;
        int i13;
        int i14;
        C5280g c5280g;
        int iM20596c;
        int iM20596c2;
        int i15;
        int i16;
        AbstractC1440j1 abstractC1440j1M13127c;
        Canvas canvasLockHardwareCanvas;
        if (abstractC9529c instanceof C5274a) {
            c5274a = (C5274a) abstractC9529c;
            int i17 = c5274a.f24490X;
            if ((i17 & Integer.MIN_VALUE) != 0) {
                c5274a.f24490X = i17 - Integer.MIN_VALUE;
            } else {
                c5274a = new C5274a(scrollCaptureCallbackC5276c, abstractC9529c);
            }
        } else {
            c5274a = new C5274a(scrollCaptureCallbackC5276c, abstractC9529c);
        }
        Object obj = c5274a.f24488M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i18 = c5274a.f24490X;
        if (i18 == 0) {
            AbstractC11267qe.m20542b(obj);
            i11 = c10647h.f42525b;
            i12 = c10647h.f42527d;
            C5280g c5280g2 = scrollCaptureCallbackC5276c.f24502e;
            c5274a.f24491e = scrollCaptureCallbackC5276c;
            c5274a.f24492f = scrollCaptureSession;
            c5274a.f24493s = c10647h;
            c5274a.f24486H = i11;
            c5274a.f24487L = i12;
            c5274a.f24490X = 1;
            int i19 = c5280g2.f24509a;
            if (i11 > i12) {
                throw new IllegalArgumentException(AbstractC6317a.m14163g(i11, i12, "Expected min=", " ≤ max=").toString());
            }
            int i21 = i12 - i11;
            if (i21 > i19) {
                throw new IllegalArgumentException(AbstractC6317a.m14163g(i21, i19, "Expected range (", ") to be ≤ viewportSize=").toString());
            }
            float f11 = i11;
            float f12 = c5280g2.f24511c;
            Object obj2 = Unit.f28134a;
            if (f11 < f12 || i12 > i19 + f12) {
                Object objM12755a = c5280g2.m12755a((f11 < f12 ? i11 : i12 - i19) - f12, c5274a);
                if (objM12755a != enumC9174a) {
                    objM12755a = obj2;
                }
                if (objM12755a == enumC9174a) {
                    obj2 = objM12755a;
                }
            }
            if (obj2 != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i18 == 1) {
            int i22 = c5274a.f24487L;
            int i23 = c5274a.f24486H;
            c10647h = c5274a.f24493s;
            ScrollCaptureSession scrollCaptureSession3 = c5274a.f24492f;
            ScrollCaptureCallbackC5276c scrollCaptureCallbackC5276c3 = c5274a.f24491e;
            AbstractC11267qe.m20542b(obj);
            i11 = i23;
            scrollCaptureSession = scrollCaptureSession3;
            i12 = i22;
            scrollCaptureCallbackC5276c = scrollCaptureCallbackC5276c3;
        } else {
            if (i18 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i14 = c5274a.f24487L;
            i13 = c5274a.f24486H;
            c10647h = c5274a.f24493s;
            scrollCaptureSession2 = c5274a.f24492f;
            scrollCaptureCallbackC5276c2 = c5274a.f24491e;
            AbstractC11267qe.m20542b(obj);
        }
        c5280g = scrollCaptureCallbackC5276c2.f24502e;
        float f13 = c5280g.f24511c;
        int i24 = c5280g.f24509a;
        iM20596c = AbstractC11346v1.m20596c(i13 - AbstractC4040a.m11465b(f13), 0, i24);
        iM20596c2 = AbstractC11346v1.m20596c(i14 - AbstractC4040a.m11465b(c5280g.f24511c), 0, i24);
        i15 = c10647h.f42524a;
        i16 = c10647h.f42526c;
        if (iM20596c == iM20596c2) {
            return C10647h.f42523e;
        }
        abstractC1440j1M13127c = scrollCaptureCallbackC5276c2.f24498a.m13127c();
        if (abstractC1440j1M13127c != null) {
            throw new IllegalStateException("Could not find coordinator for semantics node.");
        }
        canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
        try {
            canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
            Canvas canvas = AbstractC7041c.f30153a;
            C7039b c7039b = new C7039b();
            c7039b.f30150a = canvasLockHardwareCanvas;
            c7039b.mo15255m(-i15, -iM20596c);
            abstractC1440j1M13127c.m3243t0(c7039b, null);
            int iM11465b = AbstractC4040a.m11465b(c5280g.f24511c);
            return new C10647h(i15, iM20596c + iM11465b, i16, iM20596c2 + iM11465b);
        } finally {
            scrollCaptureSession2.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
        C5275b c5275b = C5275b.f24494c;
        c5274a.f24491e = scrollCaptureCallbackC5276c;
        c5274a.f24492f = scrollCaptureSession;
        c5274a.f24493s = c10647h;
        c5274a.f24486H = i11;
        c5274a.f24487L = i12;
        c5274a.f24490X = 2;
        if (C9629d.m18743A(c5274a.getContext()).mo11162W(c5275b, c5274a) != enumC9174a) {
            scrollCaptureCallbackC5276c2 = scrollCaptureCallbackC5276c;
            scrollCaptureSession2 = scrollCaptureSession;
            i13 = i11;
            i14 = i12;
            c5280g = scrollCaptureCallbackC5276c2.f24502e;
            float f14 = c5280g.f24511c;
            int i25 = c5280g.f24509a;
            iM20596c = AbstractC11346v1.m20596c(i13 - AbstractC4040a.m11465b(f14), 0, i25);
            iM20596c2 = AbstractC11346v1.m20596c(i14 - AbstractC4040a.m11465b(c5280g.f24511c), 0, i25);
            i15 = c10647h.f42524a;
            i16 = c10647h.f42526c;
            if (iM20596c == iM20596c2) {
                return C10647h.f42523e;
            }
            abstractC1440j1M13127c = scrollCaptureCallbackC5276c2.f24498a.m13127c();
            if (abstractC1440j1M13127c != null) {
                throw new IllegalStateException("Could not find coordinator for semantics node.");
            }
            canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
            canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
            Canvas canvas2 = AbstractC7041c.f30153a;
            C7039b c7039b2 = new C7039b();
            c7039b2.f30150a = canvasLockHardwareCanvas;
            c7039b2.mo15255m(-i15, -iM20596c);
            abstractC1440j1M13127c.m3243t0(c7039b2, null);
            int iM11465b2 = AbstractC4040a.m11465b(c5280g.f24511c);
            return new C10647h(i15, iM20596c + iM11465b2, i16, iM20596c2 + iM11465b2);
        }
        return enumC9174a;
    }

    @Override // android.view.ScrollCaptureCallback
    public final void onScrollCaptureEnd(Runnable runnable) {
        AbstractC0878d0.m2345C(this.f24501d, C0903l1.f3953b, null, new C0548l0(this, runnable, null, 21), 2);
    }

    @Override // android.view.ScrollCaptureCallback
    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        final C0915p1 c0915p1M2345C = AbstractC0878d0.m2345C(this.f24501d, null, null, new C0550m0(this, scrollCaptureSession, rect, consumer, null, 11), 3);
        c0915p1M2345C.mo2405J(new C0960d(20, cancellationSignal));
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: h2.d
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                c0915p1M2345C.mo2419e(null);
            }
        });
    }

    @Override // android.view.ScrollCaptureCallback
    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(AbstractC7044d0.m15279s(this.f24499b));
    }

    @Override // android.view.ScrollCaptureCallback
    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f24502e.f24511c = 0.0f;
        this.f24500c.f24512a.setValue(Boolean.TRUE);
        runnable.run();
    }
}
