package io.ktor.client.engine.cio;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5795l0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6413r;
import kotlinx.coroutines.CoroutineScope;
import ms.AbstractC7305b;
import ms.C7306c;
import p115e8.C4208e;
import p233j4.C6048d;
import p233j4.C6058g0;
import p233j4.C6089w;
import p233j4.C6093y;
import p233j4.InterfaceC6062i0;
import p267ks.C6432e;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11320tb;
import p522w9.AbstractC11337ua;
import p522w9.AbstractC11355va;
import rs.AbstractC9152d;
import rs.AbstractC9153e;
import rs.AbstractC9154f;
import rs.C9155g;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: io.ktor.client.engine.cio.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C5732t extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ boolean f25996H;

    /* JADX INFO: renamed from: L */
    public Object f25997L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Object f25998M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ Object f25999Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ Object f26000X;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f26001e = 1;

    /* JADX INFO: renamed from: f */
    public int f26002f;

    /* JADX INFO: renamed from: s */
    public Object f26003s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5732t(C6413r c6413r, C6093y c6093y, Object obj, boolean z9, Continuation continuation) {
        super(2, continuation);
        this.f25998M = c6413r;
        this.f25999Q = c6093y;
        this.f26000X = obj;
        this.f25996H = z9;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f26001e) {
            case 0:
                return new C5732t((C6432e) this.f25997L, (InterfaceC5793k0) this.f25998M, (C5795l0) this.f26000X, (InterfaceC5793k0) this.f25999Q, this.f25996H, continuation);
            default:
                C5732t c5732t = new C5732t((C6413r) this.f25998M, (C6093y) this.f25999Q, this.f26000X, this.f25996H, continuation);
                c5732t.f26003s = obj;
                return c5732t;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f26001e) {
            case 0:
                return ((C5732t) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C5732t) create((C6058g0) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01b8 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x007d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x0088  */
    /* JADX WARN: Code duplicated, block: B:58:0x010e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    /* JADX WARN: Code duplicated, block: B:63:0x011a  */
    /* JADX WARN: Code duplicated, block: B:65:0x011d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0168  */
    /* JADX WARN: Code duplicated, block: B:85:0x016f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0184  */
    /* JADX WARN: Code duplicated, block: B:92:0x018c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0190  */
    /* JADX WARN: Code duplicated, block: B:97:0x0193  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v8, types: [rs.g] */
    /* JADX WARN: Type inference failed for: r2v1, types: [io.ktor.utils.io.k0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [io.ktor.utils.io.k0] */
    /* JADX WARN: Type inference failed for: r2v7, types: [io.ktor.utils.io.c0] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th2;
        Throwable th3;
        Unit unit;
        Throwable thM13337u;
        Throwable thM13337u2;
        C6058g0 c6058g0;
        C6413r c6413r;
        int iHashCode;
        switch (this.f26001e) {
            case 0:
                InterfaceC5793k0 interfaceC5793k0 = (InterfaceC5793k0) this.f25999Q;
                C5795l0 c5795l0 = (C5795l0) this.f26000X;
                ?? r5 = (InterfaceC5793k0) this.f25998M;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f26002f;
                Unit unit2 = Unit.f28134a;
                boolean z9 = this.f25996H;
                try {
                    switch (i11) {
                        case 0:
                            AbstractC11267qe.m20542b(obj);
                            AbstractC9154f abstractC9154f = ((C6432e) this.f25997L).f28195d;
                            if (abstractC9154f instanceof C7306c) {
                                ((C5743c0) r5).m13334s(1);
                                if (c5795l0 != null) {
                                    c5795l0.f26206b.mo13305b(null);
                                }
                                if (c5795l0 != null) {
                                    this.f26003s = unit2;
                                    this.f26002f = 1;
                                    if (c5795l0.f26205a.mo2426l(this) == enumC9174a) {
                                        return enumC9174a;
                                    }
                                }
                                unit = unit2;
                                thM13337u = ((C5743c0) interfaceC5793k0).m13337u();
                                if (thM13337u != null) {
                                    Throwable thM15621b = AbstractC7305b.m15621b(thM13337u);
                                    th3 = thM15621b instanceof CancellationException ? null : thM15621b;
                                    if (th3 != null) {
                                        throw th3;
                                    }
                                }
                                if (z9) {
                                    return unit;
                                }
                                AbstractC11355va.m20601a(interfaceC5793k0);
                                return unit;
                            }
                            if (abstractC9154f instanceof AbstractC9152d) {
                                byte[] bArrMo12335e = ((AbstractC9152d) abstractC9154f).mo12335e();
                                this.f26002f = 2;
                                if (AbstractC11355va.m20602b(r5, bArrMo12335e, this) == enumC9174a) {
                                    return enumC9174a;
                                }
                            } else if (abstractC9154f instanceof AbstractC9153e) {
                                InterfaceC5753h0 interfaceC5753h0Mo2903e = ((AbstractC9153e) abstractC9154f).mo2903e();
                                this.f26002f = 3;
                                if (AbstractC11337ua.m20580b(interfaceC5753h0Mo2903e, r5, Long.MAX_VALUE, this) == enumC9174a) {
                                    return enumC9174a;
                                }
                            } else if (abstractC9154f instanceof C9155g) {
                                this.f26002f = 4;
                                if (((C9155g) abstractC9154f).m18450e(r5, this) == enumC9174a) {
                                    return enumC9174a;
                                }
                            }
                            r5 = (C5743c0) r5;
                            r5.m13334s(1);
                            if (c5795l0 != null) {
                                c5795l0.f26206b.mo13305b(null);
                            }
                            if (c5795l0 != null) {
                                this.f26002f = 5;
                                if (c5795l0.f26205a.mo2426l(this) == enumC9174a) {
                                    return enumC9174a;
                                }
                            }
                            thM13337u2 = ((C5743c0) interfaceC5793k0).m13337u();
                            if (thM13337u2 != null) {
                                Throwable thM15621b2 = AbstractC7305b.m15621b(thM13337u2);
                                th3 = thM15621b2 instanceof CancellationException ? null : thM15621b2;
                                if (th3 != null) {
                                    throw th3;
                                }
                            }
                            if (z9) {
                                AbstractC11355va.m20601a(interfaceC5793k0);
                            }
                            return unit2;
                        case 1:
                            unit2 = (Unit) this.f26003s;
                            AbstractC11267qe.m20542b(obj);
                            unit = unit2;
                            thM13337u = ((C5743c0) interfaceC5793k0).m13337u();
                            if (thM13337u != null) {
                                Throwable thM15621b3 = AbstractC7305b.m15621b(thM13337u);
                                if (thM15621b3 instanceof CancellationException) {
                                }
                                if (th3 != null) {
                                    throw th3;
                                }
                            }
                            if (z9) {
                                return unit;
                            }
                            AbstractC11355va.m20601a(interfaceC5793k0);
                            return unit;
                        case 2:
                        case 3:
                        case 4:
                            AbstractC11267qe.m20542b(obj);
                            r5 = (C5743c0) r5;
                            r5.m13334s(1);
                            if (c5795l0 != null) {
                                c5795l0.f26206b.mo13305b(null);
                            }
                            if (c5795l0 != null) {
                                this.f26002f = 5;
                                if (c5795l0.f26205a.mo2426l(this) == enumC9174a) {
                                    return enumC9174a;
                                }
                            }
                            thM13337u2 = ((C5743c0) interfaceC5793k0).m13337u();
                            if (thM13337u2 != null) {
                                Throwable thM15621b4 = AbstractC7305b.m15621b(thM13337u2);
                                if (thM15621b4 instanceof CancellationException) {
                                }
                                if (th3 != null) {
                                    throw th3;
                                }
                            }
                            if (z9) {
                                AbstractC11355va.m20601a(interfaceC5793k0);
                            }
                            return unit2;
                        case 5:
                            AbstractC11267qe.m20542b(obj);
                            thM13337u2 = ((C5743c0) interfaceC5793k0).m13337u();
                            if (thM13337u2 != null) {
                                Throwable thM15621b5 = AbstractC7305b.m15621b(thM13337u2);
                                if (thM15621b5 instanceof CancellationException) {
                                }
                                if (th3 != null) {
                                    throw th3;
                                }
                            }
                            if (z9) {
                                AbstractC11355va.m20601a(interfaceC5793k0);
                            }
                            return unit2;
                        case 6:
                            th2 = (Throwable) this.f26003s;
                            AbstractC11267qe.m20542b(obj);
                            th = th2;
                            Throwable thM13337u3 = ((C5743c0) interfaceC5793k0).m13337u();
                            if (thM13337u3 != null) {
                                Throwable thM15621b6 = AbstractC7305b.m15621b(thM13337u3);
                                th3 = thM15621b6 instanceof CancellationException ? null : thM15621b6;
                                if (th3 != null) {
                                    throw th3;
                                }
                            }
                            if (z9) {
                                AbstractC11355va.m20601a(interfaceC5793k0);
                            }
                            throw th;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th4) {
                    try {
                        r5.mo13305b(th4);
                        throw th4;
                    } catch (Throwable th5) {
                        th = th5;
                        ((C5743c0) r5).m13334s(1);
                        if (c5795l0 != null) {
                            c5795l0.f26206b.mo13305b(null);
                        }
                        if (c5795l0 != null) {
                            this.f26003s = th;
                            this.f26002f = 6;
                            if (c5795l0.f26205a.mo2426l(this) == enumC9174a) {
                                return enumC9174a;
                            }
                            th2 = th;
                        }
                    }
                }
                break;
            default:
                C6093y c6093y = (C6093y) this.f25999Q;
                C6413r c6413r2 = (C6413r) this.f25998M;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f26002f;
                Unit unit3 = Unit.f28134a;
                Object obj2 = this.f26000X;
                if (i12 != 0) {
                    if (i12 == 1) {
                        c6413r = (C6413r) this.f25997L;
                        c6058g0 = (C6058g0) this.f26003s;
                        AbstractC11267qe.m20542b(obj);
                    } else {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    if (this.f25996H) {
                        C4208e c4208e = c6093y.f27167h;
                        if (obj2 != null) {
                            iHashCode = obj2.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        c4208e.m11671c0(new C6048d(iHashCode, c6413r2.f28153a, obj2));
                    }
                    return unit3;
                }
                AbstractC11267qe.m20542b(obj);
                C6058g0 c6058g1 = (C6058g0) this.f26003s;
                InterfaceC6062i0 interfaceC6062i0M13871h = c6093y.m13871h();
                this.f26003s = c6058g1;
                this.f25997L = c6413r2;
                this.f26002f = 1;
                Object objMo13851a = interfaceC6062i0M13871h.mo13851a(this);
                if (objMo13851a == enumC9174a2) {
                    return enumC9174a2;
                }
                c6058g0 = c6058g1;
                obj = objMo13851a;
                c6413r = c6413r2;
                c6413r.f28153a = ((Number) obj).intValue();
                this.f26003s = null;
                this.f25997L = null;
                this.f26002f = 2;
                if (c6058g0.f26984c.get()) {
                    throw new IllegalStateException("This scope has already been closed.");
                }
                Object objM20568a = AbstractC11320tb.m20568a(c6058g0.f26982a, new C6089w(c6058g0, obj2, null), this);
                if (objM20568a != enumC9174a2) {
                    objM20568a = unit3;
                }
                if (objM20568a == enumC9174a2) {
                    return enumC9174a2;
                }
                if (this.f25996H) {
                    C4208e c4208e2 = c6093y.f27167h;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    c4208e2.m11671c0(new C6048d(iHashCode, c6413r2.f28153a, obj2));
                }
                return unit3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5732t(C6432e c6432e, InterfaceC5793k0 interfaceC5793k0, C5795l0 c5795l0, InterfaceC5793k0 interfaceC5793k1, boolean z9, Continuation continuation) {
        super(2, continuation);
        this.f25997L = c6432e;
        this.f25998M = interfaceC5793k0;
        this.f26000X = c5795l0;
        this.f25999Q = interfaceC5793k1;
        this.f25996H = z9;
    }
}
