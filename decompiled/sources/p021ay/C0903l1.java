package p021ay;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Job;
import p405qu.AbstractC8697a;
import p534wx.C11556d;
import p534wx.InterfaceC11562j;

/* JADX INFO: renamed from: ay.l1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0903l1 extends AbstractC8697a implements Job {

    /* JADX INFO: renamed from: b */
    public static final C0903l1 f3953b = new C0903l1(C0940y.f3999b);

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: J */
    public final InterfaceC0905m0 mo2405J(Function1 function1) {
        return C0906m1.f3959a;
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: T */
    public final boolean mo2411T() {
        return false;
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: X */
    public final InterfaceC0913p mo2413X(C0891h1 c0891h1) {
        return C0906m1.f3959a;
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: a */
    public final boolean mo2415a() {
        return true;
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: e */
    public final void mo2419e(CancellationException cancellationException) {
    }

    @Override // kotlinx.coroutines.Job
    public final InterfaceC11562j getChildren() {
        return C11556d.f44658a;
    }

    @Override // kotlinx.coroutines.Job
    public final boolean isCancelled() {
        return false;
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: l */
    public final Object mo2426l(Continuation continuation) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: r */
    public final InterfaceC0905m0 mo2431r(boolean z9, boolean z11, Function1 function1) {
        return C0906m1.f3959a;
    }

    @Override // kotlinx.coroutines.Job
    public final boolean start() {
        return false;
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: t */
    public final CancellationException mo2432t() {
        throw new IllegalStateException("This job is always active");
    }

    public final String toString() {
        return "NonCancellable";
    }
}
