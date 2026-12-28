package p160fy;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import p021ay.AbstractC0878d0;
import p106dy.EnumC4052c;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: fy.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C4922l extends AbstractC4918h {

    /* JADX INFO: renamed from: e */
    public final AbstractC9534h f23389e;

    /* JADX WARN: Multi-variable type inference failed */
    public C4922l(Function3 function3, InterfaceC4387j interfaceC4387j, CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        super(i11, enumC4052c, interfaceC4387j, coroutineContext);
        this.f23389e = (AbstractC9534h) function3;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.functions.Function3, su.h] */
    @Override // p160fy.AbstractC4915e
    /* JADX INFO: renamed from: i */
    public final AbstractC4915e mo11814i(CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        return new C4922l(this.f23389e, this.f23377d, coroutineContext, i11, enumC4052c);
    }

    @Override // p160fy.AbstractC4918h
    /* JADX INFO: renamed from: l */
    public final Object mo12370l(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        Object objM2372n = AbstractC0878d0.m2372n(new C4920j(this, interfaceC4390k, null), continuation);
        return objM2372n == EnumC9174a.COROUTINE_SUSPENDED ? objM2372n : Unit.f28134a;
    }
}
