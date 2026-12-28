package p046c6;

import androidx.room.C0666o0;
import androidx.room.EnumC0628b1;
import androidx.room.InterfaceC0631c1;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: c6.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1566f extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f6400H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ RoomDatabase f6401L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Function1 f6402M;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f6403e;

    /* JADX INFO: renamed from: f */
    public EnumC0628b1 f6404f;

    /* JADX INFO: renamed from: s */
    public int f6405s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1566f(RoomDatabase roomDatabase, Continuation continuation, Function1 function1, int i11) {
        super(2, continuation);
        this.f6403e = i11;
        this.f6401L = roomDatabase;
        this.f6402M = function1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f6403e) {
            case 0:
                C1566f c1566f = new C1566f(this.f6401L, continuation, this.f6402M, 0);
                c1566f.f6400H = obj;
                return c1566f;
            default:
                C1566f c1566f2 = new C1566f(this.f6401L, continuation, this.f6402M, 1);
                c1566f2.f6400H = obj;
                return c1566f2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC0631c1 interfaceC0631c1 = (InterfaceC0631c1) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f6403e) {
            case 0:
                break;
        }
        return ((C1566f) create(interfaceC0631c1, continuation)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009b A[PHI: r1 r11
      0x009b: PHI (r1v20 androidx.room.c1) = (r1v17 androidx.room.c1), (r1v25 androidx.room.c1) binds: [B:32:0x0098, B:16:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r11v36 java.lang.Object) = (r11v33 java.lang.Object), (r11v0 java.lang.Object) binds: [B:32:0x0098, B:16:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:73:0x0157 A[PHI: r1 r11
      0x0157: PHI (r1v7 androidx.room.c1) = (r1v4 androidx.room.c1), (r1v12 androidx.room.c1) binds: [B:71:0x0154, B:55:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x0157: PHI (r11v14 java.lang.Object) = (r11v11 java.lang.Object), (r11v0 java.lang.Object) binds: [B:71:0x0154, B:55:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0163  */
    /* JADX WARN: Code duplicated, block: B:79:0x016e  */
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
        switch (this.f6403e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f6405s;
                RoomDatabase roomDatabase = this.f6401L;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    InterfaceC0631c1 interfaceC0631c7 = (InterfaceC0631c1) this.f6400H;
                    enumC0628b1 = EnumC0628b1.IMMEDIATE;
                    this.f6400H = interfaceC0631c7;
                    this.f6404f = enumC0628b1;
                    this.f6405s = 1;
                    Boolean boolMo2063c3 = interfaceC0631c7.mo2063c(this);
                    if (boolMo2063c3 != enumC9174a) {
                        interfaceC0631c1 = interfaceC0631c7;
                        obj = boolMo2063c3;
                    }
                    return enumC9174a;
                }
                if (i11 == 1) {
                    enumC0628b1 = this.f6404f;
                    interfaceC0631c1 = (InterfaceC0631c1) this.f6400H;
                    AbstractC11267qe.m20542b(obj);
                } else {
                    if (i11 == 2) {
                        enumC0628b1 = this.f6404f;
                        interfaceC0631c3 = (InterfaceC0631c1) this.f6400H;
                        AbstractC11267qe.m20542b(obj);
                        enumC0628b2 = enumC0628b1;
                        interfaceC0631c2 = interfaceC0631c3;
                        C0666o0 c0666o0 = new C0666o0(this.f6402M, 1, null);
                        this.f6400H = interfaceC0631c2;
                        this.f6404f = null;
                        this.f6405s = 3;
                        obj = interfaceC0631c2.mo2062b(enumC0628b2, c0666o0, this);
                        if (obj != enumC9174a) {
                            this.f6400H = obj;
                            this.f6405s = 4;
                            boolMo2063c = interfaceC0631c2.mo2063c(this);
                            if (boolMo2063c != enumC9174a) {
                                Object obj4 = obj;
                                obj = boolMo2063c;
                                obj2 = obj4;
                            }
                        }
                        return enumC9174a;
                    }
                    if (i11 == 3) {
                        interfaceC0631c2 = (InterfaceC0631c1) this.f6400H;
                        AbstractC11267qe.m20542b(obj);
                        this.f6400H = obj;
                        this.f6405s = 4;
                        boolMo2063c = interfaceC0631c2.mo2063c(this);
                        if (boolMo2063c != enumC9174a) {
                            Object obj5 = obj;
                            obj = boolMo2063c;
                            obj2 = obj5;
                        }
                        return enumC9174a;
                    }
                    if (i11 != 4) {
                        if (i11 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                        return obj;
                    }
                    obj2 = this.f6400H;
                    AbstractC11267qe.m20542b(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    InvalidationTracker invalidationTracker = roomDatabase.getInvalidationTracker();
                    invalidationTracker.f3103c.m2083e(invalidationTracker.f3106f, invalidationTracker.f3107g);
                }
                return obj2;
                if (((Boolean) obj).booleanValue()) {
                    enumC0628b2 = enumC0628b1;
                    interfaceC0631c2 = interfaceC0631c1;
                    C0666o0 c0666o1 = new C0666o0(this.f6402M, 1, null);
                    this.f6400H = interfaceC0631c2;
                    this.f6404f = null;
                    this.f6405s = 3;
                    obj = interfaceC0631c2.mo2062b(enumC0628b2, c0666o1, this);
                    if (obj != enumC9174a) {
                        this.f6400H = obj;
                        this.f6405s = 4;
                        boolMo2063c = interfaceC0631c2.mo2063c(this);
                        if (boolMo2063c != enumC9174a) {
                            Object obj6 = obj;
                            obj = boolMo2063c;
                            obj2 = obj6;
                            if (!((Boolean) obj).booleanValue()) {
                                InvalidationTracker invalidationTracker2 = roomDatabase.getInvalidationTracker();
                                invalidationTracker2.f3103c.m2083e(invalidationTracker2.f3106f, invalidationTracker2.f3107g);
                            }
                            return obj2;
                        }
                    }
                } else {
                    InvalidationTracker invalidationTracker3 = roomDatabase.getInvalidationTracker();
                    this.f6400H = interfaceC0631c1;
                    this.f6404f = enumC0628b1;
                    this.f6405s = 2;
                    if (invalidationTracker3.m2046a(this) != enumC9174a) {
                        interfaceC0631c3 = interfaceC0631c1;
                        enumC0628b2 = enumC0628b1;
                        interfaceC0631c2 = interfaceC0631c3;
                        C0666o0 c0666o2 = new C0666o0(this.f6402M, 1, null);
                        this.f6400H = interfaceC0631c2;
                        this.f6404f = null;
                        this.f6405s = 3;
                        obj = interfaceC0631c2.mo2062b(enumC0628b2, c0666o2, this);
                        if (obj != enumC9174a) {
                            this.f6400H = obj;
                            this.f6405s = 4;
                            boolMo2063c = interfaceC0631c2.mo2063c(this);
                            if (boolMo2063c != enumC9174a) {
                                Object obj7 = obj;
                                obj = boolMo2063c;
                                obj2 = obj7;
                                if (!((Boolean) obj).booleanValue()) {
                                    InvalidationTracker invalidationTracker4 = roomDatabase.getInvalidationTracker();
                                    invalidationTracker4.f3103c.m2083e(invalidationTracker4.f3106f, invalidationTracker4.f3107g);
                                }
                                return obj2;
                            }
                        }
                    }
                }
                return enumC9174a;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f6405s;
                RoomDatabase roomDatabase2 = this.f6401L;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    InterfaceC0631c1 interfaceC0631c8 = (InterfaceC0631c1) this.f6400H;
                    enumC0628b3 = EnumC0628b1.IMMEDIATE;
                    this.f6400H = interfaceC0631c8;
                    this.f6404f = enumC0628b3;
                    this.f6405s = 1;
                    Boolean boolMo2063c4 = interfaceC0631c8.mo2063c(this);
                    if (boolMo2063c4 != enumC9174a2) {
                        interfaceC0631c4 = interfaceC0631c8;
                        obj = boolMo2063c4;
                    }
                    return enumC9174a2;
                }
                if (i12 == 1) {
                    enumC0628b3 = this.f6404f;
                    interfaceC0631c4 = (InterfaceC0631c1) this.f6400H;
                    AbstractC11267qe.m20542b(obj);
                } else {
                    if (i12 == 2) {
                        enumC0628b3 = this.f6404f;
                        interfaceC0631c6 = (InterfaceC0631c1) this.f6400H;
                        AbstractC11267qe.m20542b(obj);
                        enumC0628b4 = enumC0628b3;
                        interfaceC0631c5 = interfaceC0631c6;
                        C0666o0 c0666o3 = new C0666o0(this.f6402M, 2, null);
                        this.f6400H = interfaceC0631c5;
                        this.f6404f = null;
                        this.f6405s = 3;
                        obj = interfaceC0631c5.mo2062b(enumC0628b4, c0666o3, this);
                        if (obj != enumC9174a2) {
                            this.f6400H = obj;
                            this.f6405s = 4;
                            boolMo2063c2 = interfaceC0631c5.mo2063c(this);
                            if (boolMo2063c2 != enumC9174a2) {
                                Object obj8 = obj;
                                obj = boolMo2063c2;
                                obj3 = obj8;
                            }
                        }
                        return enumC9174a2;
                    }
                    if (i12 == 3) {
                        interfaceC0631c5 = (InterfaceC0631c1) this.f6400H;
                        AbstractC11267qe.m20542b(obj);
                        this.f6400H = obj;
                        this.f6405s = 4;
                        boolMo2063c2 = interfaceC0631c5.mo2063c(this);
                        if (boolMo2063c2 != enumC9174a2) {
                            Object obj9 = obj;
                            obj = boolMo2063c2;
                            obj3 = obj9;
                        }
                        return enumC9174a2;
                    }
                    if (i12 != 4) {
                        if (i12 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                        return obj;
                    }
                    obj3 = this.f6400H;
                    AbstractC11267qe.m20542b(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    InvalidationTracker invalidationTracker5 = roomDatabase2.getInvalidationTracker();
                    invalidationTracker5.f3103c.m2083e(invalidationTracker5.f3106f, invalidationTracker5.f3107g);
                }
                return obj3;
                if (((Boolean) obj).booleanValue()) {
                    enumC0628b4 = enumC0628b3;
                    interfaceC0631c5 = interfaceC0631c4;
                    C0666o0 c0666o4 = new C0666o0(this.f6402M, 2, null);
                    this.f6400H = interfaceC0631c5;
                    this.f6404f = null;
                    this.f6405s = 3;
                    obj = interfaceC0631c5.mo2062b(enumC0628b4, c0666o4, this);
                    if (obj != enumC9174a2) {
                        this.f6400H = obj;
                        this.f6405s = 4;
                        boolMo2063c2 = interfaceC0631c5.mo2063c(this);
                        if (boolMo2063c2 != enumC9174a2) {
                            Object obj10 = obj;
                            obj = boolMo2063c2;
                            obj3 = obj10;
                            if (!((Boolean) obj).booleanValue()) {
                                InvalidationTracker invalidationTracker6 = roomDatabase2.getInvalidationTracker();
                                invalidationTracker6.f3103c.m2083e(invalidationTracker6.f3106f, invalidationTracker6.f3107g);
                            }
                            return obj3;
                        }
                    }
                } else {
                    InvalidationTracker invalidationTracker7 = roomDatabase2.getInvalidationTracker();
                    this.f6400H = interfaceC0631c4;
                    this.f6404f = enumC0628b3;
                    this.f6405s = 2;
                    if (invalidationTracker7.m2046a(this) != enumC9174a2) {
                        interfaceC0631c6 = interfaceC0631c4;
                        enumC0628b4 = enumC0628b3;
                        interfaceC0631c5 = interfaceC0631c6;
                        C0666o0 c0666o5 = new C0666o0(this.f6402M, 2, null);
                        this.f6400H = interfaceC0631c5;
                        this.f6404f = null;
                        this.f6405s = 3;
                        obj = interfaceC0631c5.mo2062b(enumC0628b4, c0666o5, this);
                        if (obj != enumC9174a2) {
                            this.f6400H = obj;
                            this.f6405s = 4;
                            boolMo2063c2 = interfaceC0631c5.mo2063c(this);
                            if (boolMo2063c2 != enumC9174a2) {
                                Object obj11 = obj;
                                obj = boolMo2063c2;
                                obj3 = obj11;
                                if (!((Boolean) obj).booleanValue()) {
                                    InvalidationTracker invalidationTracker8 = roomDatabase2.getInvalidationTracker();
                                    invalidationTracker8.f3103c.m2083e(invalidationTracker8.f3106f, invalidationTracker8.f3107g);
                                }
                                return obj3;
                            }
                        }
                    }
                }
                return enumC9174a2;
        }
    }
}
