package p233j4;

import aq.C0726b0;
import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.domain.model.CredentialRefreshResult;
import com.sec.spac.core.infra.transparency.consistency.tlog.PendingCheckpointBinding;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import np.C7608l1;
import np.C7629w;
import p099dq.AbstractC4012c;
import p292lp.C6815m0;
import p302m4.C7151c;
import p359ow.C8055d;
import p428rp.InterfaceC8966a;
import p461tq.AbstractC9837g1;
import p461tq.C9833f0;
import p461tq.C9847l0;
import p461tq.C9868w;
import p522w9.AbstractC11267qe;
import p593yq.C12832l;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: j4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C6054f extends AbstractC9534h implements Function1 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f27024e;

    /* JADX INFO: renamed from: f */
    public int f27025f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6054f(int i11, Continuation continuation, int i12) {
        super(i11, continuation);
        this.f27024e = i12;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        switch (this.f27024e) {
            case 0:
                return new C6054f(1, continuation, 0);
            case 1:
                return new C6054f(1, continuation, 1);
            case 2:
                return new C6054f(1, continuation, 2);
            case 3:
                return new C6054f(1, continuation, 3);
            case 4:
                return new C6054f(1, continuation, 4);
            case 5:
                return new C6054f(1, continuation, 5);
            case 6:
                return new C6054f(1, continuation, 6);
            default:
                return new C6054f(1, continuation, 7);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        Continuation continuation = (Continuation) obj;
        switch (this.f27024e) {
            case 0:
                C6054f c6054f = (C6054f) create(continuation);
                Unit unit = Unit.f28134a;
                c6054f.invokeSuspend(unit);
                return unit;
            case 1:
                return ((C6054f) create(continuation)).invokeSuspend(Unit.f28134a);
            case 2:
                return ((C6054f) create(continuation)).invokeSuspend(Unit.f28134a);
            case 3:
                return ((C6054f) create(continuation)).invokeSuspend(Unit.f28134a);
            case 4:
                return ((C6054f) create(continuation)).invokeSuspend(Unit.f28134a);
            case 5:
                return ((C6054f) create(continuation)).invokeSuspend(Unit.f28134a);
            case 6:
                return ((C6054f) create(continuation)).invokeSuspend(Unit.f28134a);
            default:
                return ((C6054f) create(continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0083 A[Catch: Exception -> 0x0026, TryCatch #2 {Exception -> 0x0026, blocks: (B:9:0x0021, B:38:0x0099, B:15:0x002f, B:33:0x007b, B:35:0x0083, B:28:0x006c, B:30:0x0074, B:39:0x00ab, B:40:0x00b0), top: B:175:0x0019 }] */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
    
        if (r12 == r7) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f9, code lost:
    
        if (r12.m16128m(mu.C7339v.f30921a, r11) == r0) goto L62;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM20541a;
        int i11 = this.f27024e;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f27025f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f27025f = 1;
                    throw null;
                }
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return unit;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f27025f;
                if (i13 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f27025f = 1;
                    return AbstractC9837g1.m19057b(this) == enumC9174a2 ? enumC9174a2 : unit;
                }
                if (i13 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return unit;
            case 2:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = this.f27025f;
                if (i14 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f27025f = 1;
                    return AbstractC9837g1.m19057b(this) == enumC9174a3 ? enumC9174a3 : unit;
                }
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return unit;
            case 3:
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                int i15 = this.f27025f;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                C0726b0 c0726b0 = C12832l.f47469g;
                if (c0726b0 != null) {
                    this.f27025f = 1;
                    return c0726b0.m2265r(this) == enumC9174a4 ? enumC9174a4 : unit;
                }
                AbstractC6405j.m14283k("secureInvocationClient");
                throw null;
            case 4:
                EnumC9174a enumC9174a5 = EnumC9174a.COROUTINE_SUSPENDED;
                int i16 = this.f27025f;
                if (i16 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    if (C12832l.f47459I == null) {
                        AbstractC4012c.m11454f("SpacRuntime", "Disproved-binding record unavailable: tiled log client not initialized yet", null);
                        return null;
                    }
                    C12832l c12832l = C12832l.f47463a;
                    C9847l0 c9847l0 = C12832l.f47459I;
                    if (c9847l0 == null) {
                        AbstractC6405j.m14283k("tiledLogClient");
                        throw null;
                    }
                    C7151c c7151c = c9847l0.f40381e;
                    if (c7151c == null) {
                        AbstractC4012c.m11454f("SpacRuntime", "Disproved-binding record unavailable: no checkpoint DataStore", null);
                        return null;
                    }
                    C9868w c9868w = C9868w.f40473a;
                    C9847l0 c9847l1 = C12832l.f47459I;
                    if (c9847l1 == null) {
                        AbstractC6405j.m14283k("tiledLogClient");
                        throw null;
                    }
                    String strM19074e = c9847l1.m19074e();
                    this.f27025f = 1;
                    obj = c9868w.m19079a(c7151c, strM19074e, this);
                    if (obj == enumC9174a5) {
                        return enumC9174a5;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return (Set) obj;
            case 5:
                EnumC9174a enumC9174a6 = EnumC9174a.COROUTINE_SUSPENDED;
                int i17 = this.f27025f;
                try {
                    if (i17 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        if (C12832l.f47459I == null) {
                            return null;
                        }
                        C12832l c12832l2 = C12832l.f47463a;
                        C9847l0 c9847l2 = C12832l.f47459I;
                        if (c9847l2 == null) {
                            AbstractC6405j.m14283k("tiledLogClient");
                            throw null;
                        }
                        C7151c c7151c2 = c9847l2.f40381e;
                        if (c7151c2 == null) {
                            return null;
                        }
                        C9833f0 c9833f0 = C9833f0.f40334a;
                        C9847l0 c9847l3 = C12832l.f47459I;
                        if (c9847l3 == null) {
                            AbstractC6405j.m14283k("tiledLogClient");
                            throw null;
                        }
                        String strM19074e2 = c9847l3.m19074e();
                        this.f27025f = 1;
                        obj = c9833f0.m19054a(c7151c2, strM19074e2, this);
                        if (obj == enumC9174a6) {
                            return enumC9174a6;
                        }
                    } else {
                        if (i17 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    Iterable iterable = (Iterable) obj;
                    ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(iterable, 10));
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((PendingCheckpointBinding) it.next()).getCheckpointDigest());
                    }
                    objM20541a = AbstractC7332o.m15711A0(arrayList);
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                return (Set) (objM20541a instanceof C6864m ? null : objM20541a);
            case 6:
                EnumC9174a enumC9174a7 = EnumC9174a.COROUTINE_SUSPENDED;
                int i18 = this.f27025f;
                if (i18 != 0) {
                    if (i18 == 1) {
                        AbstractC11267qe.m20542b(obj);
                    } else {
                        if (i18 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    C12832l c12832l3 = C12832l.f47463a;
                    C12832l.m22318k();
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                C7608l1 c7608l1 = C12832l.f47480r;
                if (c7608l1 == null) {
                    AbstractC6405j.m14283k("tufUpdateRepository");
                    throw null;
                }
                this.f27025f = 1;
                obj = c7608l1.m16127l(this);
                if (obj != enumC9174a7) {
                }
                return enumC9174a7;
                if (!((Boolean) obj).booleanValue()) {
                    C7608l1 c7608l2 = C12832l.f47480r;
                    if (c7608l2 == null) {
                        AbstractC6405j.m14283k("tufUpdateRepository");
                        throw null;
                    }
                    this.f27025f = 2;
                    break;
                }
                C12832l c12832l4 = C12832l.f47463a;
                C12832l.m22318k();
                return unit;
            default:
                EnumC9174a enumC9174a8 = EnumC9174a.COROUTINE_SUSPENDED;
                int i19 = this.f27025f;
                try {
                    try {
                        if (i19 == 0) {
                            AbstractC11267qe.m20542b(obj);
                            C12832l c12832l5 = C12832l.f47463a;
                            C8055d c8055dM22328x = C12832l.m22328x();
                            this.f27025f = 1;
                            obj = ((C7629w) ((InterfaceC8966a) c8055dM22328x.f34114a)).m16157m(this);
                            if (obj == enumC9174a8) {
                            }
                            return enumC9174a8;
                        }
                        if (i19 != 1) {
                            if (i19 == 2) {
                                AbstractC11267qe.m20542b(obj);
                                if (((Boolean) obj).booleanValue()) {
                                    return unit;
                                }
                                C12832l c12832l6 = C12832l.f47463a;
                                C8055d c8055dM22328x2 = C12832l.m22328x();
                                this.f27025f = 3;
                                obj = ((C7629w) ((InterfaceC8966a) c8055dM22328x2.f34114a)).m16146b(this);
                            } else {
                                if (i19 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                AbstractC11267qe.m20542b(obj);
                            }
                            break;
                        } else {
                            AbstractC11267qe.m20542b(obj);
                        }
                        AbstractC4012c.m11453e("SpacSdkBootstrapper", "Init FPT proactive refresh result: " + ((CredentialRefreshResult) obj));
                        return unit;
                        AbstractC4012c.m11453e("SpacSdkBootstrapper", "Init LTT proactive refresh result: " + ((CredentialRefreshResult) obj));
                        break;
                    } catch (Exception e2) {
                        AbstractC2834b.m8480A("Init LTT proactive refresh failed: ", e2.getMessage(), "SpacSdkBootstrapper", null);
                    }
                    C12832l c12832l7 = C12832l.f47463a;
                    this.f27025f = 2;
                    C6815m0 c6815m0 = C12832l.f47476n;
                    if (c6815m0 == null) {
                        AbstractC6405j.m14283k("tgsDataSource");
                        throw null;
                    }
                    obj = c6815m0.m15014x(this);
                    if (obj != enumC9174a8) {
                        if (((Boolean) obj).booleanValue()) {
                            return unit;
                        }
                        C12832l c12832l8 = C12832l.f47463a;
                        C8055d c8055dM22328x3 = C12832l.m22328x();
                        this.f27025f = 3;
                        obj = ((C7629w) ((InterfaceC8966a) c8055dM22328x3.f34114a)).m16146b(this);
                        break;
                    }
                    return enumC9174a8;
                } catch (Exception e11) {
                    AbstractC2834b.m8480A("Init FPT proactive refresh failed: ", e11.getMessage(), "SpacSdkBootstrapper", null);
                    return unit;
                }
        }
    }
}
