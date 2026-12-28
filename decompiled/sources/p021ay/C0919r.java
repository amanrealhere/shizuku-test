package p021ay;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CompletableDeferred;
import ru.EnumC9174a;

/* JADX INFO: renamed from: ay.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C0919r extends C0891h1 implements CompletableDeferred {
    @Override // kotlinx.coroutines.CompletableDeferred
    /* JADX INFO: renamed from: L */
    public final boolean mo2465L(Throwable th2) {
        return m2418d0(new C0928u(th2, false));
    }

    @Override // kotlinx.coroutines.Deferred
    /* JADX INFO: renamed from: x */
    public final Object mo2387x(Continuation continuation) throws Throwable {
        Object objM2433u = m2433u(continuation);
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM2433u;
    }
}
