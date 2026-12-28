package p461tq;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p099dq.AbstractC4012c;
import p126ep.C4288c;
import p126ep.EnumC4286a;
import p126ep.EnumC4287b;
import p302m4.C7151c;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11346v1;
import p559xq.AbstractC12075o;
import p559xq.C12069i;
import p578y9.AbstractC12584q1;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.g1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9837g1 {

    /* JADX INFO: renamed from: a */
    public static final C9872y f40347a = new C9872y(TimeUnit.MINUTES.toMillis(5));

    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f1, code lost:
    
        if (r3 == r5) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19056a(long j11, C9825c1 c9825c1, C9828d1 c9828d1, AbstractC9529c abstractC9529c) {
        C9831e1 c9831e1;
        C9828d1 c9828d2;
        Function2 function2;
        ?? r1;
        long j12 = j11;
        Function2 function3 = c9825c1;
        if (abstractC9529c instanceof C9831e1) {
            c9831e1 = (C9831e1) abstractC9529c;
            int i11 = c9831e1.f40327M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9831e1.f40327M = i11 - Integer.MIN_VALUE;
            } else {
                c9831e1 = new C9831e1(abstractC9529c);
            }
        } else {
            c9831e1 = new C9831e1(abstractC9529c);
        }
        Object objInvoke = c9831e1.f40326L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c9831e1.f40327M;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objInvoke);
            Long l11 = new Long(j12);
            c9831e1.f40329f = function3;
            c9828d2 = c9828d1;
            c9831e1.f40330s = c9828d2;
            c9831e1.f40328e = j12;
            c9831e1.f40327M = 1;
            objInvoke = function3.invoke(l11, c9831e1);
            if (objInvoke != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            j12 = c9831e1.f40328e;
            C9828d1 c9828d3 = c9831e1.f40330s;
            Function2 function4 = c9831e1.f40329f;
            AbstractC11267qe.m20542b(objInvoke);
            c9828d2 = c9828d3;
            function3 = function4;
        } else if (i12 == 2) {
            int i13 = c9831e1.f40325H;
            function2 = c9831e1.f40329f;
            AbstractC11267qe.m20542b(objInvoke);
            r1 = i13;
            if (r1 == 0) {
                return Boolean.TRUE;
            }
            Long l12 = new Long(System.currentTimeMillis());
            c9831e1.f40329f = null;
            c9831e1.f40327M = 3;
            objInvoke = function2.invoke(l12, c9831e1);
        } else {
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objInvoke);
        }
        C4288c c4288c = (C4288c) objInvoke;
        if (c4288c == null) {
            AbstractC4012c.m11454f("TiledLogConsistencyGate", "Transparency verification denied: tiled log client / checkpoint store unavailable", null);
            return Boolean.FALSE;
        }
        C9844k c9844k = C9844k.f40375a;
        return Boolean.valueOf(c4288c.m11758c() != EnumC4287b.ENFORCEMENT);
        C4288c c4288c2 = (C4288c) objInvoke;
        if (c4288c2 == null) {
            AbstractC4012c.m11454f("TiledLogConsistencyGate", "Transparency verification denied: tiled log client / checkpoint store unavailable", null);
            return Boolean.FALSE;
        }
        if (c4288c2.m11758c() == EnumC4287b.HEALTHY) {
            return Boolean.TRUE;
        }
        ?? r14 = c4288c2.m11758c() == EnumC4287b.ENFORCEMENT ? 1 : 0;
        if (r14 != 0) {
            EnumC4286a enumC4286aM11756a = c4288c2.m11756a();
            enumC4286aM11756a.getClass();
            if (enumC4286aM11756a == EnumC4286a.BINDING_DISPROVED || enumC4286aM11756a == EnumC4286a.CONSISTENCY_PROOF_DISPROVED) {
                AbstractC4012c.m11454f("TiledLogConsistencyGate", "Transparency verification denied: sticky failure kind " + c4288c2.m11756a() + " cannot be healed by an expedited check", null);
                return Boolean.FALSE;
            }
        }
        Long l13 = new Long(j12);
        Boolean boolValueOf = Boolean.valueOf((boolean) r14);
        c9831e1.f40329f = function3;
        c9831e1.f40330s = null;
        c9831e1.f40325H = r14;
        c9831e1.f40327M = 2;
        if (c9828d2.invoke(l13, boolValueOf, c9831e1) != enumC9174a) {
            function2 = function3;
            r1 = r14;
            if (r1 == 0) {
                return Boolean.TRUE;
            }
            Long l14 = new Long(System.currentTimeMillis());
            c9831e1.f40329f = null;
            c9831e1.f40327M = 3;
            objInvoke = function2.invoke(l14, c9831e1);
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b9 A[Catch: Exception -> 0x0037, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0037, blocks: (B:14:0x0032, B:52:0x00af, B:56:0x00b9, B:49:0x00a4), top: B:66:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x00b9, please report this as an issue */
    /* JADX INFO: renamed from: b */
    public static final Object m19057b(AbstractC9529c abstractC9529c) {
        C9834f1 c9834f1;
        C9847l0 c9847l0;
        Exception exc;
        C7151c c7151c;
        C9847l0 c9847l1;
        String strM19074e;
        int i11;
        int i12;
        if (abstractC9529c instanceof C9834f1) {
            c9834f1 = (C9834f1) abstractC9529c;
            int i13 = c9834f1.f40339s;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c9834f1.f40339s = i13 - Integer.MIN_VALUE;
            } else {
                c9834f1 = new C9834f1(abstractC9529c);
            }
        } else {
            c9834f1 = new C9834f1(abstractC9529c);
        }
        C9834f1 c9834f2 = c9834f1;
        Object objM19097p = c9834f2.f40338f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i14 = c9834f2.f40339s;
        Unit unit = Unit.f28134a;
        try {
            if (i14 != 0) {
                if (i14 == 1) {
                    C9847l0 c9847l2 = c9834f2.f40337e;
                    try {
                        AbstractC11267qe.m20542b(objM19097p);
                        c9847l0 = c9847l2;
                    } catch (Exception e2) {
                        exc = e2;
                        c9847l0 = c9847l2;
                        AbstractC2834b.m8480A("Expedited consistency check failed: ", exc.getMessage(), "TiledLogConsistencyGate", null);
                        c7151c = c9847l0.f40381e;
                        if (c7151c != null) {
                            try {
                                strM19074e = c9847l0.m19074e();
                                c9834f2.f40337e = c9847l0;
                                c9834f2.f40339s = 2;
                                if (AbstractC9875z0.m19083b(c7151c, strM19074e, exc, System.currentTimeMillis(), c9834f2) == enumC9174a) {
                                    return enumC9174a;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                c9847l1 = c9847l0;
                                AbstractC2834b.m8480A("Failed to record expedited-check failure: ", e.getMessage(), "TiledLogConsistencyGate", null);
                            }
                        }
                    }
                } else if (i14 == 2) {
                    c9847l1 = c9834f2.f40337e;
                    try {
                        AbstractC11267qe.m20542b(objM19097p);
                    } catch (Exception e12) {
                        e = e12;
                        AbstractC2834b.m8480A("Failed to record expedited-check failure: ", e.getMessage(), "TiledLogConsistencyGate", null);
                    }
                    c9834f2.f40337e = null;
                    c9834f2.f40339s = 3;
                    objM19097p = AbstractC9875z0.m19097p(c9847l1, c9834f2);
                    if (objM19097p == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i14 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(objM19097p);
                }
                C9836g0 c9836g0 = (C9836g0) objM19097p;
                i11 = c9836g0.f40343a;
                i12 = c9836g0.f40344b;
                if (i11 <= 0 || i12 > 0) {
                    AbstractC4012c.m11453e("TiledLogConsistencyGate", "Expedited drain: proven=" + i11 + " disproved=" + i12);
                }
                return unit;
            }
            AbstractC11267qe.m20542b(objM19097p);
            c9847l0 = AbstractC12584q1.f46888a;
            if (c9847l0 == null) {
                return unit;
            }
            try {
                c9834f2.f40337e = c9847l0;
                c9834f2.f40339s = 1;
                if (AbstractC9875z0.m19088g(c9847l0, c9834f2) == enumC9174a) {
                    return enumC9174a;
                }
            } catch (Exception e13) {
                exc = e13;
                AbstractC2834b.m8480A("Expedited consistency check failed: ", exc.getMessage(), "TiledLogConsistencyGate", null);
                c7151c = c9847l0.f40381e;
                if (c7151c != null) {
                    strM19074e = c9847l0.m19074e();
                    c9834f2.f40337e = c9847l0;
                    c9834f2.f40339s = 2;
                    if (AbstractC9875z0.m19083b(c7151c, strM19074e, exc, System.currentTimeMillis(), c9834f2) == enumC9174a) {
                        return enumC9174a;
                    }
                }
            }
            AbstractC4012c.m11453e("TiledLogConsistencyGate", "Expedited consistency check succeeded; trusted checkpoint refreshed");
            c9847l1 = c9847l0;
            c9834f2.f40337e = null;
            c9834f2.f40339s = 3;
            objM19097p = AbstractC9875z0.m19097p(c9847l1, c9834f2);
            if (objM19097p == enumC9174a) {
                return enumC9174a;
            }
            C9836g0 c9836g1 = (C9836g0) objM19097p;
            i11 = c9836g1.f40343a;
            i12 = c9836g1.f40344b;
            if (i11 <= 0) {
                AbstractC4012c.m11453e("TiledLogConsistencyGate", "Expedited drain: proven=" + i11 + " disproved=" + i12);
            } else {
                AbstractC4012c.m11453e("TiledLogConsistencyGate", "Expedited drain: proven=" + i11 + " disproved=" + i12);
            }
        } catch (Exception e14) {
            AbstractC2834b.m8480A("Expedited pending-binding drain failed: ", e14.getMessage(), "TiledLogConsistencyGate", null);
        }
        return unit;
    }

    /* JADX INFO: renamed from: c */
    public static final Object m19058c(long j11, AbstractC9529c abstractC9529c) {
        C9847l0 c9847l0 = AbstractC12584q1.f46888a;
        if (c9847l0 == null) {
            return null;
        }
        if (c9847l0 == null) {
            throw new IllegalStateException("TiledLogClient not initialized — load transparency config from TUF first");
        }
        C7151c c7151c = c9847l0.f40381e;
        if (c7151c == null) {
            return null;
        }
        C9844k c9844k = C9844k.f40375a;
        String strM19074e = c9847l0.m19074e();
        TimeUnit timeUnit = TimeUnit.DAYS;
        C12069i c12069i = AbstractC12075o.f45965a;
        return c9844k.m19067b(c7151c, strM19074e, timeUnit.toMillis(AbstractC11346v1.m20597d(7L, 1L, 30L)), j11, TimeUnit.HOURS.toMillis(AbstractC11346v1.m20597d(24L, 1L, 24L)), abstractC9529c);
    }
}
