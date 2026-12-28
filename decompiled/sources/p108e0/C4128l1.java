package p108e0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p382q0.C8386e2;
import p382q0.C8418m2;
import p517w1.C10904i;
import p517w1.C10909n;
import p517w1.C10916u;
import p517w1.EnumC10903h;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9533g;

/* JADX INFO: renamed from: e0.l1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4128l1 extends AbstractC9533g implements Function2 {

    /* JADX INFO: renamed from: H */
    public C6415t f21122H;

    /* JADX INFO: renamed from: L */
    public long f21123L;

    /* JADX INFO: renamed from: M */
    public int f21124M;

    /* JADX INFO: renamed from: Q */
    public /* synthetic */ Object f21125Q;

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ C4127l0 f21126V1;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ CoroutineScope f21127X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ Function3 f21128Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ C8386e2 f21129Z;

    /* JADX INFO: renamed from: f */
    public Object f21130f;

    /* JADX INFO: renamed from: s */
    public Object f21131s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4128l1(CoroutineScope coroutineScope, Function3 function3, C8386e2 c8386e2, C4127l0 c4127l0, Continuation continuation) {
        super(2, continuation);
        this.f21127X = coroutineScope;
        this.f21128Y = function3;
        this.f21129Z = c8386e2;
        this.f21126V1 = c4127l0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C4128l1 c4128l1 = new C4128l1(this.f21127X, this.f21128Y, this.f21129Z, this.f21126V1, continuation);
        c4128l1.f21125Q = obj;
        return c4128l1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4128l1) create((C10916u) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0143  */
    /* JADX WARN: Code duplicated, block: B:43:0x0155  */
    /* JADX WARN: Code duplicated, block: B:47:0x017b  */
    /* JADX WARN: Code duplicated, block: B:48:0x017c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0183 A[Catch: i -> 0x019e, TryCatch #2 {i -> 0x019e, blocks: (B:49:0x017d, B:51:0x0183, B:52:0x018e, B:45:0x0163), top: B:69:0x0163 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x018e A[Catch: i -> 0x019e, TRY_LEAVE, TryCatch #2 {i -> 0x019e, blocks: (B:49:0x017d, B:51:0x0183, B:52:0x018e, B:45:0x0163), top: B:69:0x0163 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01bf  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x009d, code lost:
    
        if (r12.m20306e(r4, r1, r21) == r9) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c3, code lost:
    
        if (p108e0.AbstractC4134n1.m11560a(r3, r21) == r9) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01af, code lost:
    
        if (p108e0.AbstractC4134n1.m11560a(r6, r21) == r9) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14, types: [kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v2, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Object, kotlin.jvm.internal.t] */
    /* JADX WARN: Type inference failed for: r14v5, types: [kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r14v9 */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C10916u c10916u;
        int i11;
        Object objM11561b;
        C10916u c10916u2;
        C10909n c10909n;
        ?? r14;
        C6415t c6415t;
        long j11;
        Object objM20306e;
        C6415t c6415t2;
        int i12;
        ?? r15;
        Object obj2;
        Object obj3;
        ?? r16;
        C10916u c10916u3;
        C4127l0 c4127l0;
        C6415t c6415t3;
        C10916u c10916u4;
        ?? r17;
        C8386e2 c8386e2 = this.f21129Z;
        C8418m2 c8418m2 = c8386e2.f35553c;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = this.f21124M;
        CoroutineScope coroutineScope = this.f21127X;
        Function3 function3 = this.f21128Y;
        C4127l0 c4127l1 = this.f21126V1;
        switch (i13) {
            case 0:
                AbstractC11267qe.m20542b(obj);
                c10916u = (C10916u) this.f21125Q;
                this.f21125Q = c10916u;
                this.f21124M = 1;
                i11 = 3;
                objM11561b = AbstractC4134n1.m11561b(c10916u, (2 & 1) != 0, EnumC10903h.Main, this);
                if (objM11561b != enumC9174a) {
                    c10916u2 = c10916u;
                    c10909n = (C10909n) objM11561b;
                    c10909n.m20299a();
                    AbstractC0878d0.m2345C(coroutineScope, null, null, new C4113g1(c4127l1, null, 1), i11);
                    if (function3 != AbstractC4134n1.f21141a) {
                        c4127l1 = c4127l1;
                        C4122j1 c4122j1 = new C4122j1(function3, c4127l1, c10909n, null, 0);
                        r14 = 0;
                        AbstractC0878d0.m2345C(coroutineScope, null, null, c4122j1, i11);
                    } else {
                        r14 = 0;
                        c4127l1 = c4127l1;
                    }
                    c6415t = new C6415t();
                    j11 = 4611686018427387903L;
                    try {
                        C4125k1 c4125k1 = new C4125k1(2, r14);
                        this.f21125Q = c10916u2;
                        this.f21130f = c10909n;
                        this.f21131s = c6415t;
                        this.f21122H = c6415t;
                        this.f21123L = 4611686018427387903L;
                        this.f21124M = 2;
                        objM20306e = c10916u2.m20306e(4611686018427387903L, c4125k1, this);
                        if (objM20306e != enumC9174a) {
                            c6415t2 = c6415t;
                            r15 = r14;
                            c6415t2.f28155a = objM20306e;
                            obj2 = c6415t.f28155a;
                            if (obj2 == null) {
                                AbstractC0878d0.m2345C(coroutineScope, r15, r15, new C4116h1(c4127l1, r15, 3), 3);
                            } else {
                                ((C10909n) obj2).m20299a();
                                AbstractC0878d0.m2345C(coroutineScope, r15, r15, new C4116h1(c4127l1, r15, 4), 3);
                            }
                            obj3 = c6415t.f28155a;
                            if (obj3 != null) {
                                c8418m2.m17511a(0.0f);
                                c8418m2.f35706j.invoke();
                            }
                            return Unit.f28134a;
                        }
                    } catch (C10904i unused) {
                        this.f21125Q = c10916u2;
                        this.f21130f = c6415t;
                        this.f21131s = r14;
                        this.f21122H = r14;
                        this.f21123L = j11;
                        i12 = 3;
                        this.f21124M = 3;
                        r16 = r14;
                    }
                    break;
                }
                return enumC9174a;
            case 1:
                c10916u = (C10916u) this.f21125Q;
                AbstractC11267qe.m20542b(obj);
                objM11561b = obj;
                i11 = 3;
                c10916u2 = c10916u;
                c10909n = (C10909n) objM11561b;
                c10909n.m20299a();
                AbstractC0878d0.m2345C(coroutineScope, null, null, new C4113g1(c4127l1, null, 1), i11);
                if (function3 != AbstractC4134n1.f21141a) {
                    c4127l1 = c4127l1;
                    C4122j1 c4122j2 = new C4122j1(function3, c4127l1, c10909n, null, 0);
                    r14 = 0;
                    AbstractC0878d0.m2345C(coroutineScope, null, null, c4122j2, i11);
                } else {
                    r14 = 0;
                    c4127l1 = c4127l1;
                }
                c6415t = new C6415t();
                j11 = 4611686018427387903L;
                C4125k1 c4125k2 = new C4125k1(2, r14);
                this.f21125Q = c10916u2;
                this.f21130f = c10909n;
                this.f21131s = c6415t;
                this.f21122H = c6415t;
                this.f21123L = 4611686018427387903L;
                this.f21124M = 2;
                objM20306e = c10916u2.m20306e(4611686018427387903L, c4125k2, this);
                if (objM20306e != enumC9174a) {
                    return enumC9174a;
                }
                c6415t2 = c6415t;
                r15 = r14;
                c6415t2.f28155a = objM20306e;
                obj2 = c6415t.f28155a;
                if (obj2 == null) {
                    AbstractC0878d0.m2345C(coroutineScope, r15, r15, new C4116h1(c4127l1, r15, 3), 3);
                } else {
                    ((C10909n) obj2).m20299a();
                    AbstractC0878d0.m2345C(coroutineScope, r15, r15, new C4116h1(c4127l1, r15, 4), 3);
                }
                obj3 = c6415t.f28155a;
                if (obj3 != null) {
                    c8418m2.m17511a(0.0f);
                    c8418m2.f35706j.invoke();
                }
                return Unit.f28134a;
            case 2:
                long j12 = this.f21123L;
                c6415t2 = this.f21122H;
                C6415t c6415t4 = (C6415t) this.f21131s;
                c10916u2 = (C10916u) this.f21125Q;
                try {
                    AbstractC11267qe.m20542b(obj);
                    c4127l1 = c4127l1;
                    r15 = 0;
                    objM20306e = obj;
                    c6415t = c6415t4;
                    c6415t2.f28155a = objM20306e;
                    obj2 = c6415t.f28155a;
                    if (obj2 == null) {
                        AbstractC0878d0.m2345C(coroutineScope, r15, r15, new C4116h1(c4127l1, r15, 3), 3);
                    } else {
                        ((C10909n) obj2).m20299a();
                        AbstractC0878d0.m2345C(coroutineScope, r15, r15, new C4116h1(c4127l1, r15, 4), 3);
                    }
                } catch (C10904i unused2) {
                    c4127l1 = c4127l1;
                    r14 = 0;
                    c6415t = c6415t4;
                    j11 = j12;
                    this.f21125Q = c10916u2;
                    this.f21130f = c6415t;
                    this.f21131s = r14;
                    this.f21122H = r14;
                    this.f21123L = j11;
                    i12 = 3;
                    this.f21124M = 3;
                    r16 = r14;
                    break;
                }
                obj3 = c6415t.f28155a;
                if (obj3 != null) {
                    c8418m2.m17511a(0.0f);
                    c8418m2.f35706j.invoke();
                }
                return Unit.f28134a;
            case 3:
                c6415t = (C6415t) this.f21130f;
                AbstractC11267qe.m20542b(obj);
                i12 = 3;
                r16 = 0;
                AbstractC0878d0.m2345C(coroutineScope, r16, r16, new C4116h1(c4127l1, r16, 5), i12);
                obj3 = c6415t.f28155a;
                if (obj3 != null) {
                    c8418m2.m17511a(0.0f);
                    c8418m2.f35706j.invoke();
                }
                return Unit.f28134a;
            case 4:
                long j13 = this.f21123L;
                C6415t c6415t5 = (C6415t) this.f21130f;
                C10916u c10916u5 = (C10916u) this.f21125Q;
                AbstractC11267qe.m20542b(obj);
                C10909n c10909n2 = (C10909n) obj;
                if (c10909n2 != null) {
                    AbstractC0878d0.m2345C(coroutineScope, null, null, new C4113g1(c4127l1, null, 2), 3);
                    if (function3 != AbstractC4134n1.f21141a) {
                        AbstractC0878d0.m2345C(coroutineScope, null, null, new C4122j1(function3, c4127l1, c10909n2, null, 1), 3);
                    }
                    try {
                        c10916u3 = c10916u5;
                        c4127l0 = c4127l1;
                        try {
                            C4119i1 c4119i1 = new C4119i1(this.f21127X, c8386e2, c6415t5, c4127l0, null, 1);
                            this.f21125Q = c10916u3;
                            this.f21130f = c6415t5;
                            this.f21131s = c10909n2;
                            this.f21124M = 5;
                        } catch (C10904i unused3) {
                            c6415t3 = c6415t5;
                            c10916u4 = c10916u3;
                            long j14 = ((C10909n) c6415t3.f28155a).f43472c;
                            c8418m2.m17511a(0.0f);
                            c8418m2.f35706j.invoke();
                            r17 = 0;
                            this.f21125Q = null;
                            this.f21130f = null;
                            this.f21131s = null;
                            this.f21124M = 6;
                        }
                    } catch (C10904i unused4) {
                        c10916u3 = c10916u5;
                        c4127l0 = c4127l1;
                    }
                    break;
                } else {
                    long j15 = ((C10909n) c6415t5.f28155a).f43472c;
                    c8418m2.m17511a(0.0f);
                    c8418m2.f35706j.invoke();
                }
                return Unit.f28134a;
            case 5:
                c6415t3 = (C6415t) this.f21130f;
                c10916u4 = (C10916u) this.f21125Q;
                try {
                    AbstractC11267qe.m20542b(obj);
                    break;
                } catch (C10904i unused5) {
                    c4127l0 = c4127l1;
                    long j16 = ((C10909n) c6415t3.f28155a).f43472c;
                    c8418m2.m17511a(0.0f);
                    c8418m2.f35706j.invoke();
                    r17 = 0;
                    this.f21125Q = null;
                    this.f21130f = null;
                    this.f21131s = null;
                    this.f21124M = 6;
                    break;
                }
                return Unit.f28134a;
            case 6:
                AbstractC11267qe.m20542b(obj);
                r17 = 0;
                c4127l0 = c4127l1;
                AbstractC0878d0.m2345C(coroutineScope, r17, r17, new C4116h1(c4127l0, r17, 2), 3);
                return Unit.f28134a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
