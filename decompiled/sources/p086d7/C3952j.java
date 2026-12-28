package p086d7;

import androidx.room.C0668p;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p021ay.C0918q1;
import p131ey.C4360a;
import p131ey.C4379g0;
import p131ey.C4393l;
import p131ey.C4427y;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p160fy.C4927q;
import p160fy.C4932v;
import p522w9.AbstractC11075gb;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: d7.j */
/* JADX INFO: loaded from: classes.dex */
public final class C3952j implements InterfaceC4387j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20571a;

    /* JADX INFO: renamed from: b */
    public final Object f20572b;

    public /* synthetic */ C3952j(int i11, Object obj) {
        this.f20571a = i11;
        this.f20572b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cf  */
    /* JADX WARN: Type inference failed for: r6v24, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) throws Throwable {
        C4393l c4393l;
        Iterator it;
        C4360a c4360a;
        Throwable th2;
        C4932v c4932v;
        switch (this.f20571a) {
            case 0:
                InterfaceC4387j[] interfaceC4387jArr = (InterfaceC4387j[]) this.f20572b;
                C4927q c4927q = new C4927q(interfaceC4387jArr, new C3950h(0, interfaceC4387jArr), new C3951i(3, (Continuation) null, 0), interfaceC4390k, null);
                C0918q1 c0918q1 = new C0918q1(continuation.getContext(), continuation, 1);
                Object objM20388a = AbstractC11075gb.m20388a(c0918q1, c0918q1, c4927q);
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                Unit unit = Unit.f28134a;
                if (objM20388a != enumC9174a) {
                    objM20388a = unit;
                }
                return objM20388a == enumC9174a ? objM20388a : unit;
            case 1:
                if (continuation instanceof C4393l) {
                    c4393l = (C4393l) continuation;
                    int i11 = c4393l.f21825f;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c4393l.f21825f = i11 - Integer.MIN_VALUE;
                    } else {
                        c4393l = new C4393l(this, continuation);
                    }
                } else {
                    c4393l = new C4393l(this, continuation);
                }
                Object obj = c4393l.f21824e;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = c4393l.f21825f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    it = ((Iterable) this.f20572b).iterator();
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = c4393l.f21823L;
                    interfaceC4390k = c4393l.f21822H;
                    AbstractC11267qe.m20542b(obj);
                }
                while (it.hasNext()) {
                    Object next = it.next();
                    c4393l.f21822H = interfaceC4390k;
                    c4393l.f21823L = it;
                    c4393l.f21825f = 1;
                    if (interfaceC4390k.mo2071h(next, c4393l) == enumC9174a2) {
                        return enumC9174a2;
                    }
                }
                return Unit.f28134a;
            case 2:
                Object objMo2071h = interfaceC4390k.mo2071h(this.f20572b, continuation);
                return objMo2071h == EnumC9174a.COROUTINE_SUSPENDED ? objMo2071h : Unit.f28134a;
            case 3:
                Object objMo2086c = ((C0668p) this.f20572b).mo2086c(new C4379g0(interfaceC4390k, 0), continuation);
                return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
            case 4:
                if (continuation instanceof C4360a) {
                    c4360a = (C4360a) continuation;
                    int i13 = c4360a.f21733H;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c4360a.f21733H = i13 - Integer.MIN_VALUE;
                    } else {
                        c4360a = new C4360a(this, continuation);
                    }
                } else {
                    c4360a = new C4360a(this, continuation);
                }
                Object obj2 = c4360a.f21735f;
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = c4360a.f21733H;
                Unit unit2 = Unit.f28134a;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c4932v = c4360a.f21734e;
                    try {
                        AbstractC11267qe.m20542b(obj2);
                        c4932v.releaseIntercepted();
                        return unit2;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c4932v.releaseIntercepted();
                        throw th2;
                    }
                }
                AbstractC11267qe.m20542b(obj2);
                C4932v c4932v2 = new C4932v(interfaceC4390k, c4360a.getContext());
                try {
                    c4360a.f21734e = c4932v2;
                    c4360a.f21733H = 1;
                    try {
                        Object objInvoke = ((AbstractC9534h) this.f20572b).invoke(c4932v2, c4360a);
                        if (objInvoke != enumC9174a3) {
                            objInvoke = unit2;
                        }
                        if (objInvoke == enumC9174a3) {
                            return enumC9174a3;
                        }
                        c4932v = c4932v2;
                        c4932v.releaseIntercepted();
                        return unit2;
                    } catch (Throwable th4) {
                        th2 = th4;
                        c4932v = c4932v2;
                        c4932v.releaseIntercepted();
                        throw th2;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                }
                break;
            case 5:
                Object objMo2086c2 = ((C4427y) this.f20572b).mo2086c(new C4379g0(interfaceC4390k, 1), continuation);
                return objMo2086c2 == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c2 : Unit.f28134a;
            default:
                Object objMo2086c3 = ((InterfaceC4387j) this.f20572b).mo2086c(new C4379g0(interfaceC4390k, 2), continuation);
                return objMo2086c3 == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c3 : Unit.f28134a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3952j(Function2 function2) {
        this.f20571a = 4;
        this.f20572b = (AbstractC9534h) function2;
    }
}
