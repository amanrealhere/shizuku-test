package androidx.room;

import kn.AbstractC6381g;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: androidx.room.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0657l0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ boolean f3220H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ String[] f3221L;

    /* JADX INFO: renamed from: e */
    public int f3222e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f3223f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ RoomDatabase f3224s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0657l0(RoomDatabase roomDatabase, boolean z9, String[] strArr, Continuation continuation) {
        super(2, continuation);
        this.f3224s = roomDatabase;
        this.f3220H = z9;
        this.f3221L = strArr;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C0657l0 c0657l0 = new C0657l0(this.f3224s, this.f3220H, this.f3221L, continuation);
        c0657l0.f3223f = obj;
        return c0657l0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0657l0) create((InterfaceC0631c1) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005f  */
    /* JADX WARN: Code duplicated, block: B:21:0x006f A[PHI: r1
      0x006f: PHI (r1v7 androidx.room.c1) = (r1v4 androidx.room.c1), (r1v4 androidx.room.c1), (r1v9 androidx.room.c1) binds: [B:17:0x005d, B:19:0x006c, B:10:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0086 A[PHI: r1
      0x0086: PHI (r1v10 androidx.room.c1) = (r1v7 androidx.room.c1), (r1v12 androidx.room.c1) binds: [B:22:0x0083, B:9:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0092 A[PHI: r1 r9
      0x0092: PHI (r1v13 androidx.room.c1) = (r1v10 androidx.room.c1), (r1v15 androidx.room.c1) binds: [B:25:0x008f, B:8:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r9v13 java.lang.Object) = (r9v12 java.lang.Object), (r9v0 java.lang.Object) binds: [B:25:0x008f, B:8:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a8 A[PHI: r1
      0x00a8: PHI (r1v16 androidx.room.c1) = (r1v13 androidx.room.c1), (r1v18 androidx.room.c1) binds: [B:30:0x00a5, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b3, code lost:
    
        if (kn.AbstractC6381g.m14241a(r1, "VACUUM", r8) == r0) goto L34;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC0631c1 interfaceC0631c1;
        InvalidationTracker invalidationTracker;
        EnumC0628b1 enumC0628b1;
        C0654k0 c0654k0;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f3222e;
        RoomDatabase roomDatabase = this.f3224s;
        switch (i11) {
            case 0:
                AbstractC11267qe.m20542b(obj);
                InterfaceC0631c1 interfaceC0631c2 = (InterfaceC0631c1) this.f3223f;
                this.f3223f = interfaceC0631c2;
                this.f3222e = 1;
                Boolean boolMo2063c = interfaceC0631c2.mo2063c(this);
                if (boolMo2063c != enumC9174a) {
                    interfaceC0631c1 = interfaceC0631c2;
                    obj = boolMo2063c;
                    if (((Boolean) obj).booleanValue()) {
                        enumC0628b1 = EnumC0628b1.IMMEDIATE;
                        c0654k0 = new C0654k0(this.f3220H, this.f3221L, null);
                        this.f3223f = interfaceC0631c1;
                        this.f3222e = 3;
                        if (interfaceC0631c1.mo2062b(enumC0628b1, c0654k0, this) != enumC9174a) {
                            this.f3223f = interfaceC0631c1;
                            this.f3222e = 4;
                            obj = interfaceC0631c1.mo2063c(this);
                            if (obj != enumC9174a) {
                                if (!((Boolean) obj).booleanValue()) {
                                    this.f3223f = interfaceC0631c1;
                                    this.f3222e = 5;
                                    if (AbstractC6381g.m14241a(interfaceC0631c1, "PRAGMA wal_checkpoint(FULL)", this) != enumC9174a) {
                                        this.f3223f = null;
                                        this.f3222e = 6;
                                    }
                                    break;
                                }
                                return Unit.f28134a;
                            }
                        }
                    } else {
                        invalidationTracker = roomDatabase.getInvalidationTracker();
                        this.f3223f = interfaceC0631c1;
                        this.f3222e = 2;
                        if (invalidationTracker.m2046a(this) != enumC9174a) {
                            enumC0628b1 = EnumC0628b1.IMMEDIATE;
                            c0654k0 = new C0654k0(this.f3220H, this.f3221L, null);
                            this.f3223f = interfaceC0631c1;
                            this.f3222e = 3;
                            if (interfaceC0631c1.mo2062b(enumC0628b1, c0654k0, this) != enumC9174a) {
                                this.f3223f = interfaceC0631c1;
                                this.f3222e = 4;
                                obj = interfaceC0631c1.mo2063c(this);
                                if (obj != enumC9174a) {
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.f3223f = interfaceC0631c1;
                                        this.f3222e = 5;
                                        if (AbstractC6381g.m14241a(interfaceC0631c1, "PRAGMA wal_checkpoint(FULL)", this) != enumC9174a) {
                                            this.f3223f = null;
                                            this.f3222e = 6;
                                        }
                                        break;
                                    }
                                    return Unit.f28134a;
                                }
                            }
                        }
                    }
                }
                return enumC9174a;
            case 1:
                interfaceC0631c1 = (InterfaceC0631c1) this.f3223f;
                AbstractC11267qe.m20542b(obj);
                if (((Boolean) obj).booleanValue()) {
                    invalidationTracker = roomDatabase.getInvalidationTracker();
                    this.f3223f = interfaceC0631c1;
                    this.f3222e = 2;
                    if (invalidationTracker.m2046a(this) != enumC9174a) {
                        enumC0628b1 = EnumC0628b1.IMMEDIATE;
                        c0654k0 = new C0654k0(this.f3220H, this.f3221L, null);
                        this.f3223f = interfaceC0631c1;
                        this.f3222e = 3;
                        if (interfaceC0631c1.mo2062b(enumC0628b1, c0654k0, this) != enumC9174a) {
                            this.f3223f = interfaceC0631c1;
                            this.f3222e = 4;
                            obj = interfaceC0631c1.mo2063c(this);
                            if (obj != enumC9174a) {
                                if (!((Boolean) obj).booleanValue()) {
                                    this.f3223f = interfaceC0631c1;
                                    this.f3222e = 5;
                                    if (AbstractC6381g.m14241a(interfaceC0631c1, "PRAGMA wal_checkpoint(FULL)", this) != enumC9174a) {
                                        this.f3223f = null;
                                        this.f3222e = 6;
                                    }
                                    break;
                                }
                                return Unit.f28134a;
                            }
                        }
                    }
                } else {
                    enumC0628b1 = EnumC0628b1.IMMEDIATE;
                    c0654k0 = new C0654k0(this.f3220H, this.f3221L, null);
                    this.f3223f = interfaceC0631c1;
                    this.f3222e = 3;
                    if (interfaceC0631c1.mo2062b(enumC0628b1, c0654k0, this) != enumC9174a) {
                        this.f3223f = interfaceC0631c1;
                        this.f3222e = 4;
                        obj = interfaceC0631c1.mo2063c(this);
                        if (obj != enumC9174a) {
                            if (!((Boolean) obj).booleanValue()) {
                                this.f3223f = interfaceC0631c1;
                                this.f3222e = 5;
                                if (AbstractC6381g.m14241a(interfaceC0631c1, "PRAGMA wal_checkpoint(FULL)", this) != enumC9174a) {
                                    this.f3223f = null;
                                    this.f3222e = 6;
                                }
                                break;
                            }
                            return Unit.f28134a;
                        }
                    }
                }
                return enumC9174a;
            case 2:
                interfaceC0631c1 = (InterfaceC0631c1) this.f3223f;
                AbstractC11267qe.m20542b(obj);
                enumC0628b1 = EnumC0628b1.IMMEDIATE;
                c0654k0 = new C0654k0(this.f3220H, this.f3221L, null);
                this.f3223f = interfaceC0631c1;
                this.f3222e = 3;
                if (interfaceC0631c1.mo2062b(enumC0628b1, c0654k0, this) != enumC9174a) {
                    this.f3223f = interfaceC0631c1;
                    this.f3222e = 4;
                    obj = interfaceC0631c1.mo2063c(this);
                    if (obj != enumC9174a) {
                        if (!((Boolean) obj).booleanValue()) {
                            this.f3223f = interfaceC0631c1;
                            this.f3222e = 5;
                            if (AbstractC6381g.m14241a(interfaceC0631c1, "PRAGMA wal_checkpoint(FULL)", this) != enumC9174a) {
                                this.f3223f = null;
                                this.f3222e = 6;
                            }
                            break;
                        }
                        return Unit.f28134a;
                    }
                }
                return enumC9174a;
            case 3:
                interfaceC0631c1 = (InterfaceC0631c1) this.f3223f;
                AbstractC11267qe.m20542b(obj);
                this.f3223f = interfaceC0631c1;
                this.f3222e = 4;
                obj = interfaceC0631c1.mo2063c(this);
                if (obj != enumC9174a) {
                    if (!((Boolean) obj).booleanValue()) {
                        this.f3223f = interfaceC0631c1;
                        this.f3222e = 5;
                        if (AbstractC6381g.m14241a(interfaceC0631c1, "PRAGMA wal_checkpoint(FULL)", this) != enumC9174a) {
                            this.f3223f = null;
                            this.f3222e = 6;
                        }
                        break;
                    }
                    return Unit.f28134a;
                }
                return enumC9174a;
            case 4:
                interfaceC0631c1 = (InterfaceC0631c1) this.f3223f;
                AbstractC11267qe.m20542b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    this.f3223f = interfaceC0631c1;
                    this.f3222e = 5;
                    if (AbstractC6381g.m14241a(interfaceC0631c1, "PRAGMA wal_checkpoint(FULL)", this) != enumC9174a) {
                        this.f3223f = null;
                        this.f3222e = 6;
                        break;
                    }
                    return enumC9174a;
                }
                return Unit.f28134a;
            case 5:
                interfaceC0631c1 = (InterfaceC0631c1) this.f3223f;
                AbstractC11267qe.m20542b(obj);
                this.f3223f = null;
                this.f3222e = 6;
                break;
            case 6:
                AbstractC11267qe.m20542b(obj);
                InvalidationTracker invalidationTracker2 = roomDatabase.getInvalidationTracker();
                invalidationTracker2.f3103c.m2083e(invalidationTracker2.f3106f, invalidationTracker2.f3107g);
                return Unit.f28134a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
