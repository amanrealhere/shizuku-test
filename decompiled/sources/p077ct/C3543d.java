package p077ct;

import as.C0770b;
import ca.C1603a;
import io.ktor.utils.p222io.C5743c0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ls.AbstractC6835b;
import p154fs.AbstractC4859j;
import p154fs.AbstractC4874t;
import p154fs.C4849e;
import p268kt.C6437b;
import p317n6.AbstractC7491a;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11430zd;
import p566xx.AbstractC12151a;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ct.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C3543d extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f19347H;

    /* JADX INFO: renamed from: L */
    public int f19348L;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f19349e;

    /* JADX INFO: renamed from: f */
    public int f19350f;

    /* JADX INFO: renamed from: s */
    public Object f19351s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3543d(int i11, Continuation continuation) {
        super(i11, continuation);
        this.f19349e = 2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f19349e) {
            case 0:
                return new C3543d((C5743c0) this.f19351s, (byte[]) this.f19347H, this.f19348L, continuation, 0);
            case 1:
                return new C3543d((C5743c0) this.f19351s, (byte[]) this.f19347H, this.f19348L, continuation, 1);
            default:
                C3543d c3543d = new C3543d(2, continuation);
                c3543d.f19347H = obj;
                return c3543d;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f19349e) {
            case 0:
                return ((C3543d) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C3543d) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C3543d) create((AbstractC6835b) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00db  */
    /* JADX WARN: Code duplicated, block: B:42:0x00df A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f6  */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        AbstractC6835b abstractC6835b;
        int i11;
        Object objM16034a;
        AbstractC6835b abstractC6835bM2298e;
        AbstractC6835b abstractC6835b2;
        int i12;
        AbstractC6835b abstractC6835b3;
        String str;
        Throwable c1603a;
        switch (this.f19349e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f19350f;
                if (i13 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C5743c0 c5743c0 = (C5743c0) this.f19351s;
                    byte[] bArr = (byte[]) this.f19347H;
                    int i14 = this.f19348L;
                    this.f19350f = 1;
                    if (c5743c0.m13325n0(bArr, 0, i14, this) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i15 = this.f19350f;
                if (i15 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C5743c0 c5743c1 = (C5743c0) this.f19351s;
                    byte[] bArr2 = (byte[]) this.f19347H;
                    int i16 = this.f19348L;
                    this.f19350f = 1;
                    if (c5743c1.m13325n0(bArr2, 0, i16, this) == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            default:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i17 = this.f19348L;
                Unit unit = Unit.f28134a;
                try {
                    if (i17 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        abstractC6835b = (AbstractC6835b) this.f19347H;
                        if (((Boolean) abstractC6835b.mo2303b().getAttributes().m10775c(AbstractC4874t.f23283b)).booleanValue()) {
                            i11 = abstractC6835b.mo2307g().f33924a;
                            C0770b c0770bMo2303b = abstractC6835b.mo2303b();
                            if (i11 >= 300 && !c0770bMo2303b.getAttributes().m10774b(AbstractC4859j.f23242a)) {
                                this.f19347H = abstractC6835b;
                                this.f19350f = i11;
                                this.f19348L = 1;
                                objM16034a = AbstractC7491a.m16034a(c0770bMo2303b, this);
                                if (objM16034a == enumC9174a3) {
                                    return enumC9174a3;
                                }
                            }
                        } else {
                            AbstractC4859j.f23243b.mo12798d("Skipping default response validation for " + abstractC6835b.mo2303b().m2297c().mo2302s());
                        }
                        return unit;
                    }
                    if (i17 != 1) {
                        if (i17 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i12 = this.f19350f;
                        abstractC6835b3 = (AbstractC6835b) this.f19351s;
                        abstractC6835b2 = (AbstractC6835b) this.f19347H;
                        try {
                            AbstractC11267qe.m20542b(obj);
                            str = (String) obj;
                            break;
                        } catch (C6437b unused) {
                            str = "<body failed decoding>";
                        }
                        if (300 > i12 && i12 < 400) {
                            c1603a = new C4849e(abstractC6835b3, str, 1);
                        } else if (400 > i12 && i12 < 500) {
                            c1603a = new C4849e(abstractC6835b3, str, 0);
                        } else if (500 <= i12 || i12 >= 600) {
                            c1603a = new C1603a(abstractC6835b3, str);
                        } else {
                            c1603a = new C4849e(abstractC6835b3, str, 2);
                        }
                        AbstractC4859j.f23243b.mo12798d("Default response validation for " + abstractC6835b2.mo2303b().m2297c().mo2302s() + " failed with " + c1603a);
                        throw c1603a;
                    }
                    i11 = this.f19350f;
                    AbstractC6835b abstractC6835b4 = (AbstractC6835b) this.f19347H;
                    AbstractC11267qe.m20542b(obj);
                    objM16034a = obj;
                    abstractC6835b = abstractC6835b4;
                    this.f19347H = abstractC6835b;
                    this.f19351s = abstractC6835bM2298e;
                    this.f19350f = i11;
                    this.f19348L = 2;
                    Object objM20689a = AbstractC11430zd.m20689a(abstractC6835bM2298e, AbstractC12151a.f46090a, this);
                    if (objM20689a == enumC9174a3) {
                        return enumC9174a3;
                    }
                    AbstractC6835b abstractC6835b5 = abstractC6835b;
                    obj = objM20689a;
                    abstractC6835b2 = abstractC6835b5;
                    i12 = i11;
                    abstractC6835b3 = abstractC6835bM2298e;
                    str = (String) obj;
                    if (300 > i12) {
                        if (400 > i12) {
                            if (500 <= i12) {
                                c1603a = new C1603a(abstractC6835b3, str);
                            } else {
                                c1603a = new C1603a(abstractC6835b3, str);
                            }
                        } else if (500 <= i12) {
                            c1603a = new C1603a(abstractC6835b3, str);
                        } else {
                            c1603a = new C1603a(abstractC6835b3, str);
                        }
                    } else if (400 > i12) {
                        if (500 <= i12) {
                            c1603a = new C1603a(abstractC6835b3, str);
                        } else {
                            c1603a = new C1603a(abstractC6835b3, str);
                        }
                    } else if (500 <= i12) {
                        c1603a = new C1603a(abstractC6835b3, str);
                    } else {
                        c1603a = new C1603a(abstractC6835b3, str);
                    }
                    AbstractC4859j.f23243b.mo12798d("Default response validation for " + abstractC6835b2.mo2303b().m2297c().mo2302s() + " failed with " + c1603a);
                    throw c1603a;
                } catch (C6437b unused2) {
                    abstractC6835b2 = abstractC6835b;
                    i12 = i11;
                    abstractC6835b3 = abstractC6835bM2298e;
                    str = "<body failed decoding>";
                }
                C0770b c0770b = (C0770b) objM16034a;
                c0770b.getAttributes().m10778f(AbstractC4859j.f23242a, unit);
                abstractC6835bM2298e = c0770b.m2298e();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3543d(C5743c0 c5743c0, byte[] bArr, int i11, Continuation continuation, int i12) {
        super(2, continuation);
        this.f19349e = i12;
        this.f19351s = c5743c0;
        this.f19347H = bArr;
        this.f19348L = i11;
    }
}
