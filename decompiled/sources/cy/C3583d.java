package cy;

import ai.C0261d;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;
import p005a4.RunnableC0089a;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0904m;
import p021ay.C0906m1;
import p021ay.InterfaceC0887g0;
import p021ay.InterfaceC0905m0;
import p203hy.AbstractC5516a;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: cy.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C3583d extends AbstractC6422a implements InterfaceC0887g0 {

    /* JADX INFO: renamed from: c */
    public final Handler f19412c;

    /* JADX INFO: renamed from: d */
    public final String f19413d;

    /* JADX INFO: renamed from: e */
    public final boolean f19414e;

    /* JADX INFO: renamed from: f */
    public final C3583d f19415f;

    public C3583d(Handler handler, String str, boolean z9) {
        this.f19412c = handler;
        this.f19413d = str;
        this.f19414e = z9;
        this.f19415f = z9 ? this : new C3583d(handler, str, true);
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: D */
    public final void mo2478D(CoroutineContext coroutineContext, Runnable runnable) {
        if (this.f19412c.post(runnable)) {
            return;
        }
        m10801i0(coroutineContext, runnable);
    }

    @Override // p021ay.InterfaceC0887g0
    /* JADX INFO: renamed from: d */
    public final void mo2393d(long j11, C0904m c0904m) {
        RunnableC0089a runnableC0089a = new RunnableC0089a(9, c0904m, this);
        if (j11 > 4611686018427387903L) {
            j11 = 4611686018427387903L;
        }
        if (this.f19412c.postDelayed(runnableC0089a, j11)) {
            c0904m.m2461s(new C0261d(9, this, runnableC0089a));
        } else {
            m10801i0(c0904m.f3958e, runnableC0089a);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3583d)) {
            return false;
        }
        C3583d c3583d = (C3583d) obj;
        return c3583d.f19412c == this.f19412c && c3583d.f19414e == this.f19414e;
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: g0 */
    public final boolean mo10800g0(CoroutineContext coroutineContext) {
        return (this.f19414e && AbstractC6405j.m14274b(Looper.myLooper(), this.f19412c.getLooper())) ? false : true;
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: h0 */
    public AbstractC6422a mo2470h0(int i11) {
        AbstractC5516a.m13043a(1);
        return this;
    }

    public final int hashCode() {
        return (this.f19414e ? 1231 : 1237) ^ System.identityHashCode(this.f19412c);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m10801i0(CoroutineContext coroutineContext, Runnable runnable) {
        AbstractC0878d0.m2367i(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C6237f c6237f = AbstractC0899k0.f3948a;
        ExecutorC6236e.f27668c.mo2478D(coroutineContext, runnable);
    }

    @Override // p021ay.InterfaceC0887g0
    /* JADX INFO: renamed from: s */
    public final InterfaceC0905m0 mo2394s(long j11, Runnable runnable, CoroutineContext coroutineContext) {
        if (j11 > 4611686018427387903L) {
            j11 = 4611686018427387903L;
        }
        if (this.f19412c.postDelayed(runnable, j11)) {
            return new C3582c(0, this, runnable);
        }
        m10801i0(coroutineContext, runnable);
        return C0906m1.f3959a;
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    public final String toString() {
        C3583d c3583d;
        String str;
        C6237f c6237f = AbstractC0899k0.f3948a;
        C3583d c3583d2 = AbstractC5528m.f25392a;
        if (this == c3583d2) {
            str = "Dispatchers.Main";
        } else {
            try {
                c3583d = c3583d2.f19415f;
            } catch (UnsupportedOperationException unused) {
                c3583d = null;
            }
            str = this == c3583d ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f19413d;
        if (string == null) {
            string = this.f19412c.toString();
        }
        return this.f19414e ? AbstractC10177l0.m19441g(string, ".immediate") : string;
    }

    public C3583d(Handler handler) {
        this(handler, null, false);
    }
}
