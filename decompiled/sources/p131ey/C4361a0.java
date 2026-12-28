package p131ey;

import androidx.lifecycle.C0548l0;
import androidx.room.RoomDatabase;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.C6415t;
import kotlin.jvm.internal.Ref$BooleanRef;
import lu.InterfaceC6856e;
import p160fy.AbstractC4913c;
import p203hy.AbstractC5516a;
import p474u9.AbstractC10319z;
import p522w9.AbstractC11267qe;
import p605z5.C13005h;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ey.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4361a0 implements InterfaceC4390k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21737a = 3;

    /* JADX INFO: renamed from: b */
    public final Object f21738b;

    /* JADX INFO: renamed from: c */
    public final Object f21739c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC6856e f21740d;

    public C4361a0(InterfaceC4390k interfaceC4390k, RoomDatabase roomDatabase, Function1 function1) {
        this.f21738b = interfaceC4390k;
        this.f21739c = roomDatabase;
        this.f21740d = function1;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x010a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0168  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Type inference failed for: r10v6, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) throws Throwable {
        C4429z c4429z;
        InterfaceC4390k interfaceC4390k;
        C4420u0 c4420u0;
        C4361a0 c4361a0;
        C6415t c6415t;
        C13005h c13005h;
        InterfaceC4390k interfaceC4390k2;
        switch (this.f21737a) {
            case 0:
                if (continuation instanceof C4429z) {
                    c4429z = (C4429z) continuation;
                    int i11 = c4429z.f21945L;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c4429z.f21945L = i11 - Integer.MIN_VALUE;
                    } else {
                        c4429z = new C4429z(this, continuation);
                    }
                } else {
                    c4429z = new C4429z(this, continuation);
                }
                Object objInvoke = c4429z.f21948s;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = c4429z.f21945L;
                Unit unit = Unit.f28134a;
                if (i12 != 0) {
                    if (i12 != 1) {
                        if (i12 == 2) {
                            obj = c4429z.f21947f;
                            this = c4429z.f21946e;
                            AbstractC11267qe.m20542b(objInvoke);
                            if (!((Boolean) objInvoke).booleanValue()) {
                                ((Ref$BooleanRef) this.f21739c).f28135a = true;
                                interfaceC4390k = (InterfaceC4390k) this.f21738b;
                                c4429z.f21946e = null;
                                c4429z.f21947f = null;
                                c4429z.f21945L = 3;
                                if (interfaceC4390k.mo2071h(obj, c4429z) == enumC9174a) {
                                    return enumC9174a;
                                }
                            }
                        } else if (i12 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    AbstractC11267qe.m20542b(objInvoke);
                } else {
                    AbstractC11267qe.m20542b(objInvoke);
                    if (((Ref$BooleanRef) this.f21739c).f28135a) {
                        InterfaceC4390k interfaceC4390k3 = (InterfaceC4390k) this.f21738b;
                        c4429z.f21945L = 1;
                        if (interfaceC4390k3.mo2071h(obj, c4429z) == enumC9174a) {
                            return enumC9174a;
                        }
                    } else {
                        ?? r11 = (AbstractC9534h) this.f21740d;
                        c4429z.f21946e = this;
                        c4429z.f21947f = obj;
                        c4429z.f21945L = 2;
                        objInvoke = r11.invoke(obj, c4429z);
                        if (objInvoke == enumC9174a) {
                            return enumC9174a;
                        }
                        if (!((Boolean) objInvoke).booleanValue()) {
                            ((Ref$BooleanRef) this.f21739c).f28135a = true;
                            interfaceC4390k = (InterfaceC4390k) this.f21738b;
                            c4429z.f21946e = null;
                            c4429z.f21947f = null;
                            c4429z.f21945L = 3;
                            if (interfaceC4390k.mo2071h(obj, c4429z) == enumC9174a) {
                                return enumC9174a;
                            }
                        }
                    }
                }
                return unit;
            case 1:
                if (continuation instanceof C4420u0) {
                    c4420u0 = (C4420u0) continuation;
                    int i13 = c4420u0.f21923L;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c4420u0.f21923L = i13 - Integer.MIN_VALUE;
                    } else {
                        c4420u0 = new C4420u0(this, continuation);
                    }
                } else {
                    c4420u0 = new C4420u0(this, continuation);
                }
                Object obj2 = c4420u0.f21926s;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = c4420u0.f21923L;
                if (i14 != 0) {
                    if (i14 == 1) {
                        c6415t = c4420u0.f21925f;
                        c4361a0 = c4420u0.f21924e;
                        AbstractC11267qe.m20542b(obj2);
                    } else {
                        if (i14 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj2);
                    }
                    return Unit.f28134a;
                }
                AbstractC11267qe.m20542b(obj2);
                C6415t c6415t2 = (C6415t) this.f21739c;
                Function3 function3 = (Function3) this.f21740d;
                Object obj3 = c6415t2.f28155a;
                c4420u0.f21924e = this;
                c4420u0.f21925f = c6415t2;
                c4420u0.f21923L = 1;
                Object objInvoke2 = function3.invoke(obj3, obj, c4420u0);
                if (objInvoke2 == enumC9174a2) {
                    return enumC9174a2;
                }
                c4361a0 = this;
                c6415t = c6415t2;
                obj2 = objInvoke2;
                c6415t.f28155a = obj2;
                InterfaceC4390k interfaceC4390k4 = (InterfaceC4390k) c4361a0.f21738b;
                Object obj4 = ((C6415t) c4361a0.f21739c).f28155a;
                c4420u0.f21924e = null;
                c4420u0.f21925f = null;
                c4420u0.f21923L = 2;
                if (interfaceC4390k4.mo2071h(obj4, c4420u0) == enumC9174a2) {
                    return enumC9174a2;
                }
                return Unit.f28134a;
            case 2:
                Object objM12369c = AbstractC4913c.m12369c((CoroutineContext) this.f21739c, obj, this.f21738b, (C0548l0) this.f21740d, continuation);
                return objM12369c == EnumC9174a.COROUTINE_SUSPENDED ? objM12369c : Unit.f28134a;
            default:
                if (continuation instanceof C13005h) {
                    c13005h = (C13005h) continuation;
                    int i15 = c13005h.f48089f;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        c13005h.f48089f = i15 - Integer.MIN_VALUE;
                    } else {
                        c13005h = new C13005h(this, continuation);
                    }
                } else {
                    c13005h = new C13005h(this, continuation);
                }
                Object obj5 = c13005h.f48088e;
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i16 = c13005h.f48089f;
                if (i16 != 0) {
                    if (i16 == 1) {
                        interfaceC4390k2 = c13005h.f48090s;
                        AbstractC11267qe.m20542b(obj5);
                    } else {
                        if (i16 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj5);
                    }
                    return Unit.f28134a;
                }
                AbstractC11267qe.m20542b(obj5);
                InterfaceC4390k interfaceC4390k5 = (InterfaceC4390k) this.f21738b;
                RoomDatabase roomDatabase = (RoomDatabase) this.f21739c;
                Function1 function1 = (Function1) this.f21740d;
                c13005h.f48090s = interfaceC4390k5;
                c13005h.f48089f = 1;
                Object objM19577e = AbstractC10319z.m19577e(roomDatabase, true, false, function1, c13005h);
                if (objM19577e == enumC9174a3) {
                    return enumC9174a3;
                }
                obj5 = objM19577e;
                interfaceC4390k2 = interfaceC4390k5;
                c13005h.f48090s = null;
                c13005h.f48089f = 2;
                if (interfaceC4390k2.mo2071h(obj5, c13005h) == enumC9174a3) {
                    return enumC9174a3;
                }
                return Unit.f28134a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4361a0(Ref$BooleanRef ref$BooleanRef, InterfaceC4390k interfaceC4390k, Function2 function2) {
        this.f21739c = ref$BooleanRef;
        this.f21738b = interfaceC4390k;
        this.f21740d = (AbstractC9534h) function2;
    }

    public C4361a0(C6415t c6415t, Function3 function3, InterfaceC4390k interfaceC4390k) {
        this.f21739c = c6415t;
        this.f21740d = function3;
        this.f21738b = interfaceC4390k;
    }

    public C4361a0(InterfaceC4390k interfaceC4390k, CoroutineContext coroutineContext) {
        this.f21739c = coroutineContext;
        this.f21738b = AbstractC5516a.m13053k(coroutineContext);
        this.f21740d = new C0548l0(interfaceC4390k, (Continuation) null, 20);
    }
}
