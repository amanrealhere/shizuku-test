package r50;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import p513vy.InterfaceC10859e;

/* JADX INFO: renamed from: r50.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C8878o extends AbstractC8880p {

    /* JADX INFO: renamed from: d */
    public final InterfaceC8860f f37019d;

    /* JADX INFO: renamed from: e */
    public final boolean f37020e;

    public C8878o(C8877n0 c8877n0, InterfaceC10859e interfaceC10859e, InterfaceC8870k interfaceC8870k, InterfaceC8860f interfaceC8860f, boolean z9) {
        super(c8877n0, interfaceC10859e, interfaceC8870k);
        this.f37019d = interfaceC8860f;
        this.f37020e = z9;
    }

    @Override // r50.AbstractC8880p
    /* JADX INFO: renamed from: a */
    public final Object mo18148a(C8892x c8892x, Object[] objArr) {
        InterfaceC8856d interfaceC8856d = (InterfaceC8856d) this.f37019d.mo16472e(c8892x);
        Continuation continuation = (Continuation) objArr[objArr.length - 1];
        try {
            if (!this.f37020e) {
                return AbstractC8887s0.m18155b(interfaceC8856d, continuation);
            }
            AbstractC6405j.m14276d(interfaceC8856d, "null cannot be cast to non-null type retrofit2.Call<kotlin.Unit?>");
            return AbstractC8887s0.m18156c(interfaceC8856d, continuation);
        } catch (LinkageError | ThreadDeath | VirtualMachineError e2) {
            throw e2;
        } catch (Throwable th2) {
            return AbstractC8887s0.m18170q(th2, continuation);
        }
    }
}
