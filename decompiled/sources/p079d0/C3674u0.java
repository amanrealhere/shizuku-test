package p079d0;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import p021ay.C0940y;
import p040c0.C1276f0;
import p405qu.InterfaceC8701e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: d0.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3674u0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public C3676v0 f19743H;

    /* JADX INFO: renamed from: L */
    public int f19744L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f19745M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ EnumC3670s0 f19746Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ C3676v0 f19747X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ AbstractC9534h f19748Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ Object f19749Z;

    /* JADX INFO: renamed from: e */
    public Mutex f19750e;

    /* JADX INFO: renamed from: f */
    public Object f19751f;

    /* JADX INFO: renamed from: s */
    public Object f19752s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3674u0(EnumC3670s0 enumC3670s0, C3676v0 c3676v0, Function2 function2, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f19746Q = enumC3670s0;
        this.f19747X = c3676v0;
        this.f19748Y = (AbstractC9534h) function2;
        this.f19749Z = obj;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C3674u0 c3674u0 = new C3674u0(this.f19746Q, this.f19747X, this.f19748Y, this.f19749Z, continuation);
        c3674u0.f19745M = obj;
        return c3674u0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3674u0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r6v4, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        C3672t0 c3672t0;
        C3676v0 c3676v0;
        C3672t0 c3672t1;
        Mutex mutex;
        Object obj2;
        ?? r11;
        C3676v0 c3676v1;
        Throwable th2;
        C3672t0 c3672t2;
        Mutex mutex2;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        ?? r1 = this.f19744L;
        try {
            try {
                if (r1 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    InterfaceC8701e interfaceC8701eMo2090U = ((CoroutineScope) this.f19745M).mo1514d().mo2090U(C0940y.f3999b);
                    AbstractC6405j.m14275c(interfaceC8701eMo2090U);
                    c3672t0 = new C3672t0(this.f19746Q, (Job) interfaceC8701eMo2090U);
                    c3676v0 = this.f19747X;
                    AtomicReference atomicReference = c3676v0.f19757a;
                    do {
                        c3672t1 = (C3672t0) atomicReference.get();
                        if (c3672t1 != null && c3672t0.f19738a.compareTo(c3672t1.f19738a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                    } while (!atomicReference.compareAndSet(c3672t1, c3672t0));
                    if (c3672t1 != null) {
                        c3672t1.f19739b.mo2419e(new C1276f0("Mutation interrupted", 1));
                    }
                    mutex = c3676v0.f19758b;
                    this.f19745M = c3672t0;
                    this.f19750e = mutex;
                    AbstractC9534h abstractC9534h = this.f19748Y;
                    this.f19751f = abstractC9534h;
                    Object obj3 = this.f19749Z;
                    this.f19752s = obj3;
                    this.f19743H = c3676v0;
                    this.f19744L = 1;
                    if (mutex.mo14314a(this) != enumC9174a) {
                        obj2 = obj3;
                        r11 = abstractC9534h;
                    }
                    return enumC9174a;
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c3676v1 = (C3676v0) this.f19751f;
                    mutex2 = this.f19750e;
                    c3672t2 = (C3672t0) this.f19745M;
                    try {
                        AbstractC11267qe.m20542b(obj);
                        c3676v1.f19757a.compareAndSet(c3672t2, null);
                        mutex2.mo14315d(null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c3676v1.f19757a.compareAndSet(c3672t2, null);
                        throw th2;
                    }
                }
                C3676v0 c3676v2 = this.f19743H;
                obj2 = this.f19752s;
                Function2 function2 = (Function2) this.f19751f;
                Mutex mutex3 = this.f19750e;
                C3672t0 c3672t3 = (C3672t0) this.f19745M;
                AbstractC11267qe.m20542b(obj);
                r11 = function2;
                mutex = mutex3;
                c3676v0 = c3676v2;
                c3672t0 = c3672t3;
                this.f19745M = c3672t0;
                this.f19750e = mutex;
                this.f19751f = c3676v0;
                this.f19752s = null;
                this.f19743H = null;
                this.f19744L = 2;
                Object objInvoke = r11.invoke(obj2, this);
                if (objInvoke != enumC9174a) {
                    c3676v1 = c3676v0;
                    obj = objInvoke;
                    c3672t2 = c3672t0;
                    mutex2 = mutex;
                    c3676v1.f19757a.compareAndSet(c3672t2, null);
                    mutex2.mo14315d(null);
                    return obj;
                }
                return enumC9174a;
            } catch (Throwable th4) {
                c3676v1 = c3676v0;
                th2 = th4;
                c3672t2 = c3672t0;
                c3676v1.f19757a.compareAndSet(c3672t2, null);
                throw th2;
            }
        } catch (Throwable th5) {
            r1.mo14315d(null);
            throw th5;
        }
    }
}
