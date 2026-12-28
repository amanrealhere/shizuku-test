package p021ay;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.Deferred;
import ru.EnumC9174a;

/* JADX INFO: renamed from: ay.f0 */
/* JADX INFO: loaded from: classes2.dex */
public class C0884f0 extends AbstractC0867a implements Deferred {
    @Override // kotlinx.coroutines.Deferred
    /* JADX INFO: renamed from: x */
    public final Object mo2387x(Continuation continuation) throws Throwable {
        Object objM2433u = m2433u(continuation);
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM2433u;
    }
}
