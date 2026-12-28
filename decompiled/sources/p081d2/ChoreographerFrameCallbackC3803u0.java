package p081d2;

import android.view.Choreographer;
import kotlin.jvm.functions.Function1;
import p021ay.C0904m;
import p450t0.C9693y;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: d2.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC3803u0 implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20284a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0904m f20285b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function1 f20286c;

    public ChoreographerFrameCallbackC3803u0(C0904m c0904m, C3807v0 c3807v0, Function1 function1) {
        this.f20285b = c0904m;
        this.f20286c = function1;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j11) {
        Object objM20541a;
        Object objM20541a2;
        int i11 = this.f20284a;
        Function1 function1 = this.f20286c;
        C0904m c0904m = this.f20285b;
        switch (i11) {
            case 0:
                try {
                    objM20541a = function1.invoke(Long.valueOf(j11));
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                c0904m.resumeWith(objM20541a);
                break;
            default:
                C9693y c9693y = C9693y.f40013a;
                try {
                    objM20541a2 = function1.invoke(Long.valueOf(j11));
                } catch (Throwable th3) {
                    objM20541a2 = AbstractC11267qe.m20541a(th3);
                }
                c0904m.resumeWith(objM20541a2);
                break;
        }
    }

    public ChoreographerFrameCallbackC3803u0(C0904m c0904m, Function1 function1) {
        this.f20285b = c0904m;
        this.f20286c = function1;
    }
}
