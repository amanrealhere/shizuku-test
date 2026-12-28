package p131ey;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import p106dy.AbstractC4065n;
import p106dy.EnumC4052c;
import p106dy.InterfaceC4077z;
import p160fy.AbstractC4915e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ey.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4366c extends C4372e {

    /* JADX INFO: renamed from: f */
    public final AbstractC9534h f21754f;

    /* JADX WARN: Multi-variable type inference failed */
    public C4366c(Function2 function2, CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        super(function2, coroutineContext, i11, enumC4052c);
        this.f21754f = (AbstractC9534h) function2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p131ey.C4372e, p160fy.AbstractC4915e
    /* JADX INFO: renamed from: h */
    public final Object mo11813h(InterfaceC4077z interfaceC4077z, Continuation continuation) {
        C4363b c4363b;
        Object obj;
        if (continuation instanceof C4363b) {
            c4363b = (C4363b) continuation;
            int i11 = c4363b.f21745H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4363b.f21745H = i11 - Integer.MIN_VALUE;
            } else {
                c4363b = new C4363b(this, (AbstractC9529c) continuation);
            }
        } else {
            c4363b = new C4363b(this, (AbstractC9529c) continuation);
        }
        Object obj2 = c4363b.f21747f;
        Object obj3 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4363b.f21745H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj2);
            c4363b.f21746e = interfaceC4077z;
            c4363b.f21745H = 1;
            Object objMo11813h = super.mo11813h(interfaceC4077z, c4363b);
            obj = interfaceC4077z;
            if (objMo11813h == obj3) {
                return obj3;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC4077z interfaceC4077z2 = c4363b.f21746e;
            AbstractC11267qe.m20542b(obj2);
            obj = interfaceC4077z2;
        }
        if (((AbstractC4065n) obj).f20954d.m11504x()) {
            return Unit.f28134a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // p131ey.C4372e, p160fy.AbstractC4915e
    /* JADX INFO: renamed from: i */
    public final AbstractC4915e mo11814i(CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        return new C4366c(this.f21754f, coroutineContext, i11, enumC4052c);
    }
}
