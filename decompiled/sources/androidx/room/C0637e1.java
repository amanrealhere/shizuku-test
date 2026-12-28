package androidx.room;

import android.content.Context;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6413r;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import np.C7612n0;
import np.C7629w;
import p021ay.AbstractC0878d0;
import p021ay.C0919r;
import p035bp.C1189f;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p042c2.C1437i1;
import p079d0.C3629b0;
import p079d0.C3675v;
import p099dq.AbstractC4012c;
import p126ep.C4288c;
import p126ep.EnumC4287b;
import p131ey.C4371d1;
import p131ey.C4427y;
import p160fy.C4931u;
import p203hy.C5518c;
import p229j0.C5973d;
import p229j0.C5974e;
import p229j0.InterfaceC5970a;
import p233j4.C6054f;
import p257k3.AbstractC6317a;
import p292lp.C6831y;
import p302m4.C7151c;
import p376pp.AbstractC8244c;
import p382q0.C8462x2;
import p457t9.C9781v;
import p461tq.AbstractC9837g1;
import p461tq.C9844k;
import p461tq.C9847l0;
import p461tq.C9872y;
import p517w1.C10918w;
import p522w9.AbstractC11267qe;
import p559xq.C12077q;
import p593yq.C12832l;
import p593yq.C12833m;
import p593yq.C12846z;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: androidx.room.e1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0637e1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f3147e;

    /* JADX INFO: renamed from: f */
    public int f3148f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f3149s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0637e1(Object obj, Continuation continuation, int i11) {
        super(2, continuation);
        this.f3147e = i11;
        this.f3149s = obj;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f3147e) {
            case 0:
                return new C0637e1((C0667o1) this.f3149s, continuation, 0);
            case 1:
                return new C0637e1((C3675v) this.f3149s, continuation, 1);
            case 2:
                return new C0637e1((C3629b0) this.f3149s, continuation, 2);
            case 3:
                return new C0637e1((C4427y) this.f3149s, continuation, 3);
            case 4:
                return new C0637e1((C7629w) this.f3149s, continuation, 4);
            case 5:
                return new C0637e1((C8462x2) this.f3149s, continuation, 5);
            case 6:
                return new C0637e1((C6831y) this.f3149s, continuation, 6);
            case 7:
                return new C0637e1((Function1) this.f3149s, continuation, 7);
            case 8:
                return new C0637e1((C9847l0) this.f3149s, continuation, 8);
            case 9:
                return new C0637e1((C10918w) this.f3149s, continuation, 9);
            case 10:
                return new C0637e1((Context) this.f3149s, continuation, 10);
            case 11:
                return new C0637e1((C1189f) this.f3149s, continuation, 11);
            case 12:
                return new C0637e1((C6054f) this.f3149s, continuation, 12);
            case 13:
                return new C0637e1((C5518c) this.f3149s, continuation, 13);
            case 14:
                return new C0637e1((C6415t) this.f3149s, continuation, 14);
            default:
                return new C0637e1((C0919r) this.f3149s, continuation, 15);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f3147e) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
        }
        return ((C0637e1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:155:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:156:0x0201  */
    /* JADX WARN: Code duplicated, block: B:159:0x0206  */
    /* JADX WARN: Code duplicated, block: B:160:0x021c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x021e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0223  */
    /* JADX WARN: Code duplicated, block: B:165:0x0228  */
    /* JADX WARN: Code duplicated, block: B:250:0x0375  */
    /* JADX WARN: Instruction removed from duplicated block: B:159:0x0206, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r9v59, types: [kotlin.jvm.internal.t] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objMo13679h0;
        C4288c c4288c;
        EnumC4287b enumC4287bM11758c;
        EnumC4287b enumC4287bM11758c2;
        Object obj2;
        InterfaceC5970a c5974e = null;
        int i11 = 1;
        switch (this.f3147e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f3148f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C0667o1 c0667o1 = (C0667o1) this.f3149s;
                    this.f3148f = 1;
                    if (c0667o1.m2084f(this) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f3148f;
                if (i13 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C6413r c6413r = new C6413r();
                    C6413r c6413r2 = new C6413r();
                    C6413r c6413r3 = new C6413r();
                    C3675v c3675v = (C3675v) this.f3149s;
                    C4371d1 c4371d1 = c3675v.f19754Z.f21987a;
                    C0643g1 c0643g1 = new C0643g1(c6413r, c6413r2, c6413r3, c3675v, 2);
                    this.f3148f = 1;
                    c4371d1.getClass();
                    if (C4371d1.m11818n(c4371d1, c0643g1, this) == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 2:
                Unit unit = Unit.f28134a;
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = this.f3148f;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                C3629b0 c3629b0 = (C3629b0) this.f3149s;
                this.f3148f = 1;
                if (c3629b0.f22174a.f22173Y) {
                    AbstractC1440j1 abstractC1440j1M3136u = AbstractC1426f.m3136u(c3629b0);
                    if (c3629b0.f22174a.f22173Y && (c5974e = (InterfaceC5970a) AbstractC1426f.m3125j(c3629b0, C5973d.f26805h2)) == null) {
                        c5974e = new C5974e(c3629b0);
                    }
                    if (c5974e == null || (objMo13679h0 = c5974e.mo13679h0(abstractC1440j1M3136u, new C1437i1(abstractC1440j1M3136u, i11), this)) != enumC9174a3) {
                        objMo13679h0 = unit;
                    }
                } else {
                    objMo13679h0 = unit;
                }
                return objMo13679h0 == enumC9174a3 ? enumC9174a3 : unit;
            case 3:
                Unit unit2 = Unit.f28134a;
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                int i15 = this.f3148f;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit2;
                }
                AbstractC11267qe.m20542b(obj);
                C4427y c4427y = (C4427y) this.f3149s;
                this.f3148f = 1;
                Object objMo2086c = c4427y.mo2086c(C4931u.f23414a, this);
                if (objMo2086c != enumC9174a4) {
                    objMo2086c = unit2;
                }
                return objMo2086c == enumC9174a4 ? enumC9174a4 : unit2;
            case 4:
                EnumC9174a enumC9174a5 = EnumC9174a.COROUTINE_SUSPENDED;
                int i16 = this.f3148f;
                try {
                    if (i16 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        C7629w c7629w = (C7629w) this.f3149s;
                        this.f3148f = 1;
                        if (c7629w.m16157m(this) == enumC9174a5) {
                            return enumC9174a5;
                        }
                    } else {
                        if (i16 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    break;
                } catch (Exception e2) {
                    AbstractC6317a.m14177u("Failed to refresh LTT in background: ", e2.getMessage(), "AuthRepositoryImpl", null);
                }
                return Unit.f28134a;
            case 5:
                EnumC9174a enumC9174a6 = EnumC9174a.COROUTINE_SUSPENDED;
                int i17 = this.f3148f;
                if (i17 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C6413r c6413r4 = new C6413r();
                    C8462x2 c8462x2 = (C8462x2) this.f3149s;
                    C4371d1 c4371d2 = c8462x2.f35898Z.f21987a;
                    C0665o c0665o = new C0665o(7, c6413r4, c8462x2);
                    this.f3148f = 1;
                    c4371d2.getClass();
                    if (C4371d1.m11818n(c4371d2, c0665o, this) == enumC9174a6) {
                        return enumC9174a6;
                    }
                } else {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 6:
                EnumC9174a enumC9174a7 = EnumC9174a.COROUTINE_SUSPENDED;
                int i18 = this.f3148f;
                if (i18 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C6831y c6831y = (C6831y) this.f3149s;
                    this.f3148f = 1;
                    if (c6831y.invoke(this) == enumC9174a7) {
                        return enumC9174a7;
                    }
                } else {
                    if (i18 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 7:
                EnumC9174a enumC9174a8 = EnumC9174a.COROUTINE_SUSPENDED;
                int i19 = this.f3148f;
                if (i19 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f3148f = 1;
                    if (AbstractC0878d0.m2373o(16L, this) == enumC9174a8) {
                        return enumC9174a8;
                    }
                } else {
                    if (i19 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return ((Function1) this.f3149s).invoke(new Long(System.nanoTime()));
            case 8:
                EnumC9174a enumC9174a9 = EnumC9174a.COROUTINE_SUSPENDED;
                int i21 = this.f3148f;
                if (i21 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C9847l0 c9847l0 = (C9847l0) this.f3149s;
                    C7151c c7151c = c9847l0.f40381e;
                    if (c7151c != null) {
                        C9844k c9844k = C9844k.f40375a;
                        String strM19074e = c9847l0.m19074e();
                        this.f3148f = 1;
                        if (C9844k.m19060d(c7151c, strM19074e, System.currentTimeMillis(), this) == enumC9174a9) {
                            return enumC9174a9;
                        }
                    }
                    return Unit.f28134a;
                }
                if (i21 == 1) {
                    AbstractC11267qe.m20542b(obj);
                } else {
                    if (i21 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                c4288c = (C4288c) obj;
                if (c4288c != null) {
                    enumC4287bM11758c = c4288c.m11758c();
                } else {
                    enumC4287bM11758c = null;
                }
                if (enumC4287bM11758c == EnumC4287b.DEGRADED) {
                    AbstractC4012c.m11452d("InclusionVerifier", "Consistency verification degraded; grace ends at " + c4288c.m11757b(), null);
                } else {
                    if (c4288c != null) {
                        enumC4287bM11758c2 = c4288c.m11758c();
                    } else {
                        enumC4287bM11758c2 = null;
                    }
                    if (enumC4287bM11758c2 == EnumC4287b.ENFORCEMENT) {
                        AbstractC4012c.m11452d("InclusionVerifier", "Consistency verification in enforcement after grace period", null);
                    }
                }
                return Unit.f28134a;
                this.f3148f = 2;
                C9872y c9872y = AbstractC9837g1.f40347a;
                obj = AbstractC9837g1.m19058c(System.currentTimeMillis(), this);
                if (obj == enumC9174a9) {
                    return enumC9174a9;
                }
                c4288c = (C4288c) obj;
                if (c4288c != null) {
                    enumC4287bM11758c = c4288c.m11758c();
                } else {
                    enumC4287bM11758c = null;
                }
                if (enumC4287bM11758c == EnumC4287b.DEGRADED) {
                    AbstractC4012c.m11452d("InclusionVerifier", "Consistency verification degraded; grace ends at " + c4288c.m11757b(), null);
                } else {
                    if (c4288c != null) {
                        enumC4287bM11758c2 = c4288c.m11758c();
                    } else {
                        enumC4287bM11758c2 = null;
                    }
                    if (enumC4287bM11758c2 == EnumC4287b.ENFORCEMENT) {
                        AbstractC4012c.m11452d("InclusionVerifier", "Consistency verification in enforcement after grace period", null);
                    }
                }
                return Unit.f28134a;
            case 9:
                EnumC9174a enumC9174a10 = EnumC9174a.COROUTINE_SUSPENDED;
                int i22 = this.f3148f;
                if (i22 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C10918w c10918w = (C10918w) this.f3149s;
                    ?? r1 = c10918w.f43512h2;
                    this.f3148f = 1;
                    if (r1.invoke(c10918w, this) == enumC9174a10) {
                        return enumC9174a10;
                    }
                } else {
                    if (i22 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 10:
                EnumC9174a enumC9174a11 = EnumC9174a.COROUTINE_SUSPENDED;
                int i23 = this.f3148f;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                C9781v c9781v = C12077q.f45972e;
                Context applicationContext = ((Context) this.f3149s).getApplicationContext();
                AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
                this.f3148f = 1;
                Object objM19016b = c9781v.m19016b(applicationContext, this);
                return objM19016b == enumC9174a11 ? enumC9174a11 : objM19016b;
            case 11:
                EnumC9174a enumC9174a12 = EnumC9174a.COROUTINE_SUSPENDED;
                int i24 = this.f3148f;
                if (i24 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C7612n0 c7612n0 = C12832l.f47481s;
                    if (c7612n0 == null) {
                        AbstractC6405j.m14283k("spacTransparencyReportRepository");
                        throw null;
                    }
                    C1189f c1189f = (C1189f) this.f3149s;
                    this.f3148f = 1;
                    if (c7612n0.m16136a(c1189f, this) == enumC9174a12) {
                        return enumC9174a12;
                    }
                } else {
                    if (i24 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 12:
                EnumC9174a enumC9174a13 = EnumC9174a.COROUTINE_SUSPENDED;
                int i25 = this.f3148f;
                if (i25 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C6054f c6054f = (C6054f) this.f3149s;
                    this.f3148f = 1;
                    if (c6054f.invoke(this) == enumC9174a13) {
                        return enumC9174a13;
                    }
                } else {
                    if (i25 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 13:
                EnumC9174a enumC9174a14 = EnumC9174a.COROUTINE_SUSPENDED;
                int i26 = this.f3148f;
                if (i26 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C12846z c12846z = C12846z.f47539a;
                    C5518c c5518c = (C5518c) this.f3149s;
                    this.f3148f = 1;
                    if (c12846z.m22343j(c5518c, this) == enumC9174a14) {
                        return enumC9174a14;
                    }
                } else {
                    if (i26 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 14:
                EnumC9174a enumC9174a15 = EnumC9174a.COROUTINE_SUSPENDED;
                int i27 = this.f3148f;
                try {
                    try {
                        if (i27 == 0) {
                            AbstractC11267qe.m20542b(obj);
                            C12846z c12846z2 = C12846z.f47539a;
                            this.f3148f = 1;
                            if (c12846z2.m22342i(this) == enumC9174a15) {
                                return enumC9174a15;
                            }
                        } else {
                            if (i27 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC11267qe.m20542b(obj);
                        }
                        obj2 = C12846z.f47544f;
                        this = (C6415t) this.f3149s;
                        synchronized (obj2) {
                            try {
                                C12833m c12833m = C12846z.f47546h;
                                Object obj3 = this.f28155a;
                                if (obj3 == null) {
                                    AbstractC6405j.m14283k(ExtensionConst.VALUE_SCS_OP_REFRESH);
                                    throw null;
                                }
                                if (c12833m == ((C12833m) obj3)) {
                                    C12846z.f47546h = null;
                                }
                                return Unit.f28134a;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        Object obj4 = C12846z.f47544f;
                        C6415t c6415t = (C6415t) this.f3149s;
                        synchronized (obj4) {
                            C12833m c12833m2 = C12846z.f47546h;
                            Object obj5 = c6415t.f28155a;
                            if (obj5 == null) {
                                AbstractC6405j.m14283k(ExtensionConst.VALUE_SCS_OP_REFRESH);
                                throw null;
                            }
                            if (c12833m2 != ((C12833m) obj5)) {
                                throw th3;
                            }
                            C12846z.f47546h = null;
                            throw th3;
                        }
                    }
                } catch (CancellationException e11) {
                    throw e11;
                } catch (AbstractC8244c e12) {
                    AbstractC4012c.m11454f("SpacSdkBootstrapper", "Background policy refresh failed: " + e12.getMessage(), null);
                    obj2 = C12846z.f47544f;
                    C6415t c6415t2 = (C6415t) this.f3149s;
                    synchronized (obj2) {
                        C12833m c12833m3 = C12846z.f47546h;
                        Object obj6 = c6415t2.f28155a;
                        if (obj6 == null) {
                            AbstractC6405j.m14283k(ExtensionConst.VALUE_SCS_OP_REFRESH);
                            throw null;
                        }
                        if (c12833m3 == ((C12833m) obj6)) {
                            C12846z.f47546h = null;
                        }
                    }
                }
                break;
            default:
                EnumC9174a enumC9174a16 = EnumC9174a.COROUTINE_SUSPENDED;
                int i28 = this.f3148f;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                C0919r c0919r = (C0919r) this.f3149s;
                this.f3148f = 1;
                Object objM2433u = c0919r.m2433u(this);
                return objM2433u == enumC9174a16 ? enumC9174a16 : objM2433u;
        }
    }
}
