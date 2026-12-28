package p160fy;

import androidx.lifecycle.C0548l0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.C0934w;
import p106dy.EnumC4052c;
import p106dy.InterfaceC4077z;
import p131ey.C4361a0;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p203hy.AbstractC5516a;
import p405qu.C8699c;
import ru.EnumC9174a;

/* JADX INFO: renamed from: fy.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4918h extends AbstractC4915e {

    /* JADX INFO: renamed from: d */
    public final InterfaceC4387j f23377d;

    public AbstractC4918h(int i11, EnumC4052c enumC4052c, InterfaceC4387j interfaceC4387j, CoroutineContext coroutineContext) {
        super(coroutineContext, i11, enumC4052c);
        this.f23377d = interfaceC4387j;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:26:0x0078 A[RETURN] */
    @Override // p160fy.AbstractC4915e, p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        Object objMo2086c;
        if (this.f23368b == -3) {
            CoroutineContext context = continuation.getContext();
            Boolean bool = Boolean.FALSE;
            C0934w c0934w = new C0934w(0);
            CoroutineContext coroutineContext = this.f23367a;
            CoroutineContext coroutineContextMo2091j = !((Boolean) coroutineContext.mo2089P(bool, c0934w)).booleanValue() ? context.mo2091j(coroutineContext) : AbstractC0878d0.m2375q(context, coroutineContext, false);
            if (AbstractC6405j.m14274b(coroutineContextMo2091j, context)) {
                Object objMo12370l = mo12370l(interfaceC4390k, continuation);
                if (objMo12370l == EnumC9174a.COROUTINE_SUSPENDED) {
                    return objMo12370l;
                }
            } else {
                C8699c c8699c = C8699c.f36529a;
                if (AbstractC6405j.m14274b(coroutineContextMo2091j.mo2090U(c8699c), context.mo2090U(c8699c))) {
                    CoroutineContext context2 = continuation.getContext();
                    if (!(interfaceC4390k instanceof C4935y) && !(interfaceC4390k instanceof C4931u)) {
                        interfaceC4390k = new C4361a0(interfaceC4390k, context2);
                    }
                    Object objM12369c = AbstractC4913c.m12369c(coroutineContextMo2091j, interfaceC4390k, AbstractC5516a.m13053k(coroutineContextMo2091j), new C0548l0(this, (Continuation) null, 18), continuation);
                    if (objM12369c == EnumC9174a.COROUTINE_SUSPENDED) {
                        return objM12369c;
                    }
                } else {
                    objMo2086c = super.mo2086c(interfaceC4390k, continuation);
                    if (objMo2086c == EnumC9174a.COROUTINE_SUSPENDED) {
                        return objMo2086c;
                    }
                }
            }
        } else {
            objMo2086c = super.mo2086c(interfaceC4390k, continuation);
            if (objMo2086c == EnumC9174a.COROUTINE_SUSPENDED) {
                return objMo2086c;
            }
        }
        return Unit.f28134a;
    }

    @Override // p160fy.AbstractC4915e
    /* JADX INFO: renamed from: h */
    public final Object mo11813h(InterfaceC4077z interfaceC4077z, Continuation continuation) {
        Object objMo12370l = mo12370l(new C4935y(interfaceC4077z), continuation);
        return objMo12370l == EnumC9174a.COROUTINE_SUSPENDED ? objMo12370l : Unit.f28134a;
    }

    /* JADX INFO: renamed from: l */
    public abstract Object mo12370l(InterfaceC4390k interfaceC4390k, Continuation continuation);

    @Override // p160fy.AbstractC4915e
    public final String toString() {
        return this.f23377d + " -> " + super.toString();
    }
}
