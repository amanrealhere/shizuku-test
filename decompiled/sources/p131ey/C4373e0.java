package p131ey;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ey.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4373e0 implements InterfaceC4390k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21782a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4390k f21783b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC9534h f21784c;

    /* JADX WARN: Multi-variable type inference failed */
    public C4373e0(InterfaceC4390k interfaceC4390k, Function2 function2, int i11) {
        this.f21782a = i11;
        switch (i11) {
            case 1:
                this.f21783b = interfaceC4390k;
                this.f21784c = (AbstractC9534h) function2;
                break;
            default:
                this.f21783b = interfaceC4390k;
                this.f21784c = (AbstractC9534h) function2;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0078  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Type inference failed for: r6v1, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r6v8, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) {
        C4370d0 c4370d0;
        InterfaceC4390k interfaceC4390k;
        C4415s0 c4415s0;
        InterfaceC4390k interfaceC4390k2;
        switch (this.f21782a) {
            case 0:
                if (continuation instanceof C4370d0) {
                    c4370d0 = (C4370d0) continuation;
                    int i11 = c4370d0.f21770f;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c4370d0.f21770f = i11 - Integer.MIN_VALUE;
                    } else {
                        c4370d0 = new C4370d0(this, continuation);
                    }
                } else {
                    c4370d0 = new C4370d0(this, continuation);
                }
                Object obj2 = c4370d0.f21769e;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = c4370d0.f21770f;
                if (i12 != 0) {
                    if (i12 == 1) {
                        interfaceC4390k = c4370d0.f21771s;
                        AbstractC11267qe.m20542b(obj2);
                    } else {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj2);
                    }
                    return Unit.f28134a;
                }
                AbstractC11267qe.m20542b(obj2);
                InterfaceC4390k interfaceC4390k3 = this.f21783b;
                c4370d0.f21771s = interfaceC4390k3;
                c4370d0.f21770f = 1;
                Object objInvoke = this.f21784c.invoke(obj, c4370d0);
                if (objInvoke == enumC9174a) {
                    return enumC9174a;
                }
                obj2 = objInvoke;
                interfaceC4390k = interfaceC4390k3;
                c4370d0.f21771s = null;
                c4370d0.f21770f = 2;
                if (interfaceC4390k.mo2071h(obj2, c4370d0) == enumC9174a) {
                    return enumC9174a;
                }
                return Unit.f28134a;
            default:
                if (continuation instanceof C4415s0) {
                    c4415s0 = (C4415s0) continuation;
                    int i13 = c4415s0.f21906f;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c4415s0.f21906f = i13 - Integer.MIN_VALUE;
                    } else {
                        c4415s0 = new C4415s0(this, continuation);
                    }
                } else {
                    c4415s0 = new C4415s0(this, continuation);
                }
                Object obj3 = c4415s0.f21905e;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = c4415s0.f21906f;
                if (i14 != 0) {
                    if (i14 == 1) {
                        interfaceC4390k2 = c4415s0.f21904L;
                        obj = c4415s0.f21903H;
                        AbstractC11267qe.m20542b(obj3);
                    } else {
                        if (i14 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj3);
                    }
                    return Unit.f28134a;
                }
                AbstractC11267qe.m20542b(obj3);
                c4415s0.f21903H = obj;
                InterfaceC4390k interfaceC4390k4 = this.f21783b;
                c4415s0.f21904L = interfaceC4390k4;
                c4415s0.f21906f = 1;
                if (this.f21784c.invoke(obj, c4415s0) == enumC9174a2) {
                    return enumC9174a2;
                }
                interfaceC4390k2 = interfaceC4390k4;
                c4415s0.f21903H = null;
                c4415s0.f21904L = null;
                c4415s0.f21906f = 2;
                if (interfaceC4390k2.mo2071h(obj, c4415s0) == enumC9174a2) {
                    return enumC9174a2;
                }
                return Unit.f28134a;
        }
    }
}
