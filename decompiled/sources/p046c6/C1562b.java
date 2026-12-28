package p046c6;

import androidx.room.EnumC0628b1;
import androidx.room.InterfaceC0631c1;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;
import p605z5.InterfaceC13000c0;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: c6.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1562b extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f6375H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ boolean f6376L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ boolean f6377M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ RoomDatabase f6378Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ Function1 f6379X;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f6380e;

    /* JADX INFO: renamed from: f */
    public EnumC0628b1 f6381f;

    /* JADX INFO: renamed from: s */
    public int f6382s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1562b(boolean z9, boolean z11, RoomDatabase roomDatabase, Continuation continuation, Function1 function1, int i11) {
        super(2, continuation);
        this.f6380e = i11;
        this.f6376L = z9;
        this.f6377M = z11;
        this.f6378Q = roomDatabase;
        this.f6379X = function1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f6380e) {
            case 0:
                C1562b c1562b = new C1562b(this.f6376L, this.f6377M, this.f6378Q, continuation, this.f6379X, 0);
                c1562b.f6375H = obj;
                return c1562b;
            default:
                C1562b c1562b2 = new C1562b(this.f6376L, this.f6377M, this.f6378Q, continuation, this.f6379X, 1);
                c1562b2.f6375H = obj;
                return c1562b2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC0631c1 interfaceC0631c1 = (InterfaceC0631c1) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f6380e) {
            case 0:
                break;
        }
        return ((C1562b) create(interfaceC0631c1, continuation)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:84:0x0180  */
    /* JADX WARN: Code duplicated, block: B:87:0x018b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0195  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC0628b1 enumC0628b1;
        InterfaceC0631c1 interfaceC0631c1;
        EnumC0628b1 enumC0628b2;
        InterfaceC0631c1 interfaceC0631c2;
        InterfaceC0631c1 interfaceC0631c3;
        Boolean boolMo2063c;
        Object obj2;
        EnumC0628b1 enumC0628b3;
        InterfaceC0631c1 interfaceC0631c4;
        EnumC0628b1 enumC0628b4;
        InterfaceC0631c1 interfaceC0631c5;
        InterfaceC0631c1 interfaceC0631c6;
        Boolean boolMo2063c2;
        Object obj3;
        switch (this.f6380e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f6382s;
                Function1 function1 = this.f6379X;
                RoomDatabase roomDatabase = this.f6378Q;
                boolean z9 = this.f6377M;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    InterfaceC0631c1 interfaceC0631c7 = (InterfaceC0631c1) this.f6375H;
                    if (!this.f6376L) {
                        AbstractC6405j.m14276d(interfaceC0631c7, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                        return function1.invoke(((InterfaceC13000c0) interfaceC0631c7).mo22519d());
                    }
                    enumC0628b1 = z9 ? EnumC0628b1.DEFERRED : EnumC0628b1.IMMEDIATE;
                    if (z9) {
                        EnumC0628b1 enumC0628b5 = enumC0628b1;
                        interfaceC0631c1 = interfaceC0631c7;
                        enumC0628b2 = enumC0628b5;
                    } else {
                        this.f6375H = interfaceC0631c7;
                        this.f6381f = enumC0628b1;
                        this.f6382s = 1;
                        Boolean boolMo2063c3 = interfaceC0631c7.mo2063c(this);
                        if (boolMo2063c3 == enumC9174a) {
                            return enumC9174a;
                        }
                        interfaceC0631c2 = interfaceC0631c7;
                        obj = boolMo2063c3;
                    }
                    C1561a c1561a = new C1561a(function1, 0, null);
                    this.f6375H = interfaceC0631c1;
                    this.f6381f = null;
                    this.f6382s = 3;
                    obj = interfaceC0631c1.mo2062b(enumC0628b2, c1561a, this);
                    if (obj == enumC9174a) {
                        return enumC9174a;
                    }
                    if (!z9) {
                        return obj;
                    }
                    this.f6375H = obj;
                    this.f6382s = 4;
                    boolMo2063c = interfaceC0631c1.mo2063c(this);
                    if (boolMo2063c == enumC9174a) {
                        return enumC9174a;
                    }
                    obj2 = obj;
                    obj = boolMo2063c;
                    if (((Boolean) obj).booleanValue()) {
                        return obj2;
                    }
                    InvalidationTracker invalidationTracker = roomDatabase.getInvalidationTracker();
                    invalidationTracker.f3103c.m2083e(invalidationTracker.f3106f, invalidationTracker.f3107g);
                    return obj2;
                }
                if (i11 == 1) {
                    enumC0628b1 = this.f6381f;
                    interfaceC0631c2 = (InterfaceC0631c1) this.f6375H;
                    AbstractC11267qe.m20542b(obj);
                } else if (i11 == 2) {
                    enumC0628b1 = this.f6381f;
                    interfaceC0631c3 = (InterfaceC0631c1) this.f6375H;
                    AbstractC11267qe.m20542b(obj);
                    enumC0628b2 = enumC0628b1;
                    interfaceC0631c1 = interfaceC0631c3;
                    C1561a c1561a2 = new C1561a(function1, 0, null);
                    this.f6375H = interfaceC0631c1;
                    this.f6381f = null;
                    this.f6382s = 3;
                    obj = interfaceC0631c1.mo2062b(enumC0628b2, c1561a2, this);
                    if (obj == enumC9174a) {
                        return enumC9174a;
                    }
                    if (!z9) {
                        return obj;
                    }
                    this.f6375H = obj;
                    this.f6382s = 4;
                    boolMo2063c = interfaceC0631c1.mo2063c(this);
                    if (boolMo2063c == enumC9174a) {
                        return enumC9174a;
                    }
                    obj2 = obj;
                    obj = boolMo2063c;
                } else if (i11 == 3) {
                    interfaceC0631c1 = (InterfaceC0631c1) this.f6375H;
                    AbstractC11267qe.m20542b(obj);
                    if (!z9) {
                        return obj;
                    }
                    this.f6375H = obj;
                    this.f6382s = 4;
                    boolMo2063c = interfaceC0631c1.mo2063c(this);
                    if (boolMo2063c == enumC9174a) {
                        return enumC9174a;
                    }
                    obj2 = obj;
                    obj = boolMo2063c;
                } else {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj4 = this.f6375H;
                    AbstractC11267qe.m20542b(obj);
                    obj2 = obj4;
                }
                if (((Boolean) obj).booleanValue()) {
                    return obj2;
                }
                InvalidationTracker invalidationTracker2 = roomDatabase.getInvalidationTracker();
                invalidationTracker2.f3103c.m2083e(invalidationTracker2.f3106f, invalidationTracker2.f3107g);
                return obj2;
                if (((Boolean) obj).booleanValue()) {
                    enumC0628b2 = enumC0628b1;
                    interfaceC0631c1 = interfaceC0631c2;
                } else {
                    InvalidationTracker invalidationTracker3 = roomDatabase.getInvalidationTracker();
                    this.f6375H = interfaceC0631c2;
                    this.f6381f = enumC0628b1;
                    this.f6382s = 2;
                    if (invalidationTracker3.m2046a(this) == enumC9174a) {
                        return enumC9174a;
                    }
                    interfaceC0631c3 = interfaceC0631c2;
                    enumC0628b2 = enumC0628b1;
                    interfaceC0631c1 = interfaceC0631c3;
                }
                C1561a c1561a3 = new C1561a(function1, 0, null);
                this.f6375H = interfaceC0631c1;
                this.f6381f = null;
                this.f6382s = 3;
                obj = interfaceC0631c1.mo2062b(enumC0628b2, c1561a3, this);
                if (obj == enumC9174a) {
                    return enumC9174a;
                }
                if (!z9) {
                    return obj;
                }
                this.f6375H = obj;
                this.f6382s = 4;
                boolMo2063c = interfaceC0631c1.mo2063c(this);
                if (boolMo2063c == enumC9174a) {
                    return enumC9174a;
                }
                obj2 = obj;
                obj = boolMo2063c;
                if (((Boolean) obj).booleanValue()) {
                    return obj2;
                }
                InvalidationTracker invalidationTracker4 = roomDatabase.getInvalidationTracker();
                invalidationTracker4.f3103c.m2083e(invalidationTracker4.f3106f, invalidationTracker4.f3107g);
                return obj2;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f6382s;
                Function1 function2 = this.f6379X;
                RoomDatabase roomDatabase2 = this.f6378Q;
                boolean z11 = this.f6377M;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    InterfaceC0631c1 interfaceC0631c8 = (InterfaceC0631c1) this.f6375H;
                    if (!this.f6376L) {
                        AbstractC6405j.m14276d(interfaceC0631c8, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                        return function2.invoke(((InterfaceC13000c0) interfaceC0631c8).mo22519d());
                    }
                    enumC0628b3 = z11 ? EnumC0628b1.DEFERRED : EnumC0628b1.IMMEDIATE;
                    if (z11) {
                        EnumC0628b1 enumC0628b6 = enumC0628b3;
                        interfaceC0631c4 = interfaceC0631c8;
                        enumC0628b4 = enumC0628b6;
                    } else {
                        this.f6375H = interfaceC0631c8;
                        this.f6381f = enumC0628b3;
                        this.f6382s = 1;
                        Boolean boolMo2063c4 = interfaceC0631c8.mo2063c(this);
                        if (boolMo2063c4 == enumC9174a2) {
                            return enumC9174a2;
                        }
                        interfaceC0631c5 = interfaceC0631c8;
                        obj = boolMo2063c4;
                    }
                    C1561a c1561a4 = new C1561a(function2, 1, null);
                    this.f6375H = interfaceC0631c4;
                    this.f6381f = null;
                    this.f6382s = 3;
                    obj = interfaceC0631c4.mo2062b(enumC0628b4, c1561a4, this);
                    if (obj == enumC9174a2) {
                        return enumC9174a2;
                    }
                    if (!z11) {
                        return obj;
                    }
                    this.f6375H = obj;
                    this.f6382s = 4;
                    boolMo2063c2 = interfaceC0631c4.mo2063c(this);
                    if (boolMo2063c2 == enumC9174a2) {
                        return enumC9174a2;
                    }
                    obj3 = obj;
                    obj = boolMo2063c2;
                    if (((Boolean) obj).booleanValue()) {
                        return obj3;
                    }
                    InvalidationTracker invalidationTracker5 = roomDatabase2.getInvalidationTracker();
                    invalidationTracker5.f3103c.m2083e(invalidationTracker5.f3106f, invalidationTracker5.f3107g);
                    return obj3;
                }
                if (i12 == 1) {
                    enumC0628b3 = this.f6381f;
                    interfaceC0631c5 = (InterfaceC0631c1) this.f6375H;
                    AbstractC11267qe.m20542b(obj);
                } else if (i12 == 2) {
                    enumC0628b3 = this.f6381f;
                    interfaceC0631c6 = (InterfaceC0631c1) this.f6375H;
                    AbstractC11267qe.m20542b(obj);
                    enumC0628b4 = enumC0628b3;
                    interfaceC0631c4 = interfaceC0631c6;
                    C1561a c1561a5 = new C1561a(function2, 1, null);
                    this.f6375H = interfaceC0631c4;
                    this.f6381f = null;
                    this.f6382s = 3;
                    obj = interfaceC0631c4.mo2062b(enumC0628b4, c1561a5, this);
                    if (obj == enumC9174a2) {
                        return enumC9174a2;
                    }
                    if (!z11) {
                        return obj;
                    }
                    this.f6375H = obj;
                    this.f6382s = 4;
                    boolMo2063c2 = interfaceC0631c4.mo2063c(this);
                    if (boolMo2063c2 == enumC9174a2) {
                        return enumC9174a2;
                    }
                    obj3 = obj;
                    obj = boolMo2063c2;
                } else if (i12 == 3) {
                    interfaceC0631c4 = (InterfaceC0631c1) this.f6375H;
                    AbstractC11267qe.m20542b(obj);
                    if (!z11) {
                        return obj;
                    }
                    this.f6375H = obj;
                    this.f6382s = 4;
                    boolMo2063c2 = interfaceC0631c4.mo2063c(this);
                    if (boolMo2063c2 == enumC9174a2) {
                        return enumC9174a2;
                    }
                    obj3 = obj;
                    obj = boolMo2063c2;
                } else {
                    if (i12 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj5 = this.f6375H;
                    AbstractC11267qe.m20542b(obj);
                    obj3 = obj5;
                }
                if (((Boolean) obj).booleanValue()) {
                    return obj3;
                }
                InvalidationTracker invalidationTracker6 = roomDatabase2.getInvalidationTracker();
                invalidationTracker6.f3103c.m2083e(invalidationTracker6.f3106f, invalidationTracker6.f3107g);
                return obj3;
                if (((Boolean) obj).booleanValue()) {
                    enumC0628b4 = enumC0628b3;
                    interfaceC0631c4 = interfaceC0631c5;
                } else {
                    InvalidationTracker invalidationTracker7 = roomDatabase2.getInvalidationTracker();
                    this.f6375H = interfaceC0631c5;
                    this.f6381f = enumC0628b3;
                    this.f6382s = 2;
                    if (invalidationTracker7.m2046a(this) == enumC9174a2) {
                        return enumC9174a2;
                    }
                    interfaceC0631c6 = interfaceC0631c5;
                    enumC0628b4 = enumC0628b3;
                    interfaceC0631c4 = interfaceC0631c6;
                }
                C1561a c1561a6 = new C1561a(function2, 1, null);
                this.f6375H = interfaceC0631c4;
                this.f6381f = null;
                this.f6382s = 3;
                obj = interfaceC0631c4.mo2062b(enumC0628b4, c1561a6, this);
                if (obj == enumC9174a2) {
                    return enumC9174a2;
                }
                if (!z11) {
                    return obj;
                }
                this.f6375H = obj;
                this.f6382s = 4;
                boolMo2063c2 = interfaceC0631c4.mo2063c(this);
                if (boolMo2063c2 == enumC9174a2) {
                    return enumC9174a2;
                }
                obj3 = obj;
                obj = boolMo2063c2;
                if (((Boolean) obj).booleanValue()) {
                    return obj3;
                }
                InvalidationTracker invalidationTracker8 = roomDatabase2.getInvalidationTracker();
                invalidationTracker8.f3103c.m2083e(invalidationTracker8.f3106f, invalidationTracker8.f3107g);
                return obj3;
        }
    }
}
