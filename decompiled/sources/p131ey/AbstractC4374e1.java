package p131ey;

import androidx.lifecycle.C0559r;
import androidx.room.C0668p;
import at.C0778c;
import com.google.protobuf.EnumC1814f0;
import ec.C4223b;
import java.io.Serializable;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import p021ay.C0940y;
import p086d7.C3952j;
import p106dy.C4056e;
import p106dy.C4064m;
import p106dy.EnumC4052c;
import p106dy.InterfaceC4051b0;
import p160fy.AbstractC4913c;
import p160fy.AbstractC4915e;
import p160fy.C4910a;
import p160fy.C4917g;
import p160fy.C4919i;
import p160fy.C4922l;
import p160fy.C4931u;
import p160fy.InterfaceC4929s;
import p233j4.C6071n;
import p403qr.C8626f1;
import p405qu.C8703g;
import p474u9.AbstractC10063a7;
import p522w9.AbstractC11229oe;
import p522w9.AbstractC11267qe;
import p605z5.C13006i;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ey.e1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4374e1 {

    /* JADX INFO: renamed from: a */
    public static final C4223b f21785a = new C4223b("NO_VALUE", 1);

    /* JADX INFO: renamed from: b */
    public static final C4223b f21786b = new C4223b("NONE", 1);

    /* JADX INFO: renamed from: c */
    public static final C4223b f21787c = new C4223b("PENDING", 1);

    /* JADX INFO: renamed from: a */
    public static final C4371d1 m11834a(int i11, int i12, EnumC4052c enumC4052c) {
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "replay cannot be negative, but was ").toString());
        }
        if (i12 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "extraBufferCapacity cannot be negative, but was ").toString());
        }
        if (i11 <= 0 && i12 <= 0 && enumC4052c != EnumC4052c.SUSPEND) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + enumC4052c).toString());
        }
        int i13 = i12 + i11;
        if (i13 < 0) {
            i13 = EnumC1814f0.EDITION_MAX_VALUE;
        }
        return new C4371d1(i11, i13, enumC4052c);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C4371d1 m11835b(int i11, int i12, EnumC4052c enumC4052c, int i13) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        if ((i13 & 4) != 0) {
            enumC4052c = EnumC4052c.SUSPEND;
        }
        return m11834a(i11, i12, enumC4052c);
    }

    /* JADX INFO: renamed from: c */
    public static final C4410q1 m11836c(Object obj) {
        if (obj == null) {
            obj = AbstractC4913c.f23364b;
        }
        return new C4410q1(obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m11837d(C4416s1 c4416s1, C6071n c6071n, Throwable th2, AbstractC9529c abstractC9529c) {
        C4405p c4405p;
        if (abstractC9529c instanceof C4405p) {
            c4405p = (C4405p) abstractC9529c;
            int i11 = c4405p.f21869s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4405p.f21869s = i11 - Integer.MIN_VALUE;
            } else {
                c4405p = new C4405p(abstractC9529c);
            }
        } else {
            c4405p = new C4405p(abstractC9529c);
        }
        Object obj = c4405p.f21868f;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4405p.f21869s;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                c4405p.f21867e = th2;
                c4405p.f21869s = 1;
                if (c6071n.invoke(c4416s1, th2, c4405p) == obj2) {
                    return obj2;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th2 = c4405p.f21867e;
                AbstractC11267qe.m20542b(obj);
            }
            return Unit.f28134a;
        } catch (Throwable th3) {
            if (th2 != null && th2 != th3) {
                AbstractC11229oe.m20518a(th3, th2);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m11838e(Object[] objArr, long j11, Object obj) {
        objArr[((int) j11) & (objArr.length - 1)] = obj;
    }

    /* JADX INFO: renamed from: f */
    public static final C4428y0 m11839f(InterfaceC4424w0 interfaceC4424w0) {
        return new C4428y0(interfaceC4424w0, null);
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC4387j m11840g(InterfaceC4387j interfaceC4387j, int i11) {
        EnumC4052c enumC4052c = EnumC4052c.SUSPEND;
        if (i11 < 0 && i11 != -2 && i11 != -1) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
        }
        if (i11 == -1) {
            enumC4052c = EnumC4052c.DROP_OLDEST;
            i11 = 0;
        }
        return interfaceC4387j instanceof InterfaceC4929s ? AbstractC4913c.m12368b((InterfaceC4929s) interfaceC4387j, null, i11, enumC4052c, 1) : new C4919i(i11, enumC4052c, interfaceC4387j, C8703g.f36530a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public static final Serializable m11841h(C13006i c13006i, InterfaceC4390k interfaceC4390k, AbstractC9529c abstractC9529c) throws Throwable {
        C4417t c4417t;
        C6415t c6415t;
        Job job;
        CancellationException cancellationExceptionMo2432t;
        if (abstractC9529c instanceof C4417t) {
            c4417t = (C4417t) abstractC9529c;
            int i11 = c4417t.f21911s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4417t.f21911s = i11 - Integer.MIN_VALUE;
            } else {
                c4417t = new C4417t(abstractC9529c);
            }
        } else {
            c4417t = new C4417t(abstractC9529c);
        }
        Object obj = c4417t.f21910f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4417t.f21911s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C6415t c6415t2 = new C6415t();
            try {
                InterfaceC4390k c4378g = new C4378g(interfaceC4390k, c6415t2);
                c4417t.f21909e = c6415t2;
                c4417t.f21911s = 1;
                if (c13006i.mo2086c(c4378g, c4417t) == enumC9174a) {
                    return enumC9174a;
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                c6415t = c6415t2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6415t = c4417t.f21909e;
            try {
                AbstractC11267qe.m20542b(obj);
                return null;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        Throwable th4 = (Throwable) c6415t.f28155a;
        if ((th4 != null && th4.equals(th)) || ((job = (Job) c4417t.getContext().mo2090U(C0940y.f3999b)) != null && job.isCancelled() && (cancellationExceptionMo2432t = job.mo2432t()) != null && cancellationExceptionMo2432t.equals(th))) {
            throw th;
        }
        if (th4 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            AbstractC11229oe.m20518a(th4, th);
            throw th4;
        }
        AbstractC11229oe.m20518a(th, th4);
        throw th;
    }

    /* JADX INFO: renamed from: i */
    public static final Object m11842i(InterfaceC4387j interfaceC4387j, Function2 function2, AbstractC9534h abstractC9534h) {
        int i11 = AbstractC4385i0.f21810a;
        Object objMo2086c = m11840g(new C4922l(new C4382h0(function2, null), interfaceC4387j, C8703g.f36530a, -2, EnumC4052c.SUSPEND), 0).mo2086c(C4931u.f23414a, abstractC9534h);
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        Unit unit = Unit.f28134a;
        if (objMo2086c != enumC9174a) {
            objMo2086c = unit;
        }
        return objMo2086c == enumC9174a ? objMo2086c : unit;
    }

    /* JADX INFO: renamed from: j */
    public static final C8626f1 m11843j(InterfaceC4387j interfaceC4387j) {
        Channel.f28166D0.getClass();
        int i11 = C4064m.f20953b;
        if (1 >= i11) {
            i11 = 1;
        }
        int i12 = i11 - 1;
        if (interfaceC4387j instanceof AbstractC4915e) {
            AbstractC4915e abstractC4915e = (AbstractC4915e) interfaceC4387j;
            EnumC4052c enumC4052c = abstractC4915e.f23369c;
            InterfaceC4387j interfaceC4387jMo11816j = abstractC4915e.mo11816j();
            if (interfaceC4387jMo11816j != null) {
                int i13 = abstractC4915e.f23368b;
                if (i13 != -3 && i13 != -2 && i13 != 0) {
                    i12 = i13;
                } else if (enumC4052c != EnumC4052c.SUSPEND || i13 == 0) {
                    i12 = 0;
                }
                return new C8626f1(i12, enumC4052c, interfaceC4387jMo11816j, abstractC4915e.f23367a);
            }
        }
        return new C8626f1(i12, EnumC4052c.SUSPEND, interfaceC4387j, C8703g.f36530a);
    }

    /* JADX INFO: renamed from: k */
    public static final InterfaceC4387j m11844k(InterfaceC4387j interfaceC4387j) {
        return ((interfaceC4387j instanceof InterfaceC4404o1) || (interfaceC4387j instanceof C4381h)) ? interfaceC4387j : new C4381h(interfaceC4387j);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #1 {all -> 0x0034, blocks: (B:13:0x002e, B:25:0x0055, B:29:0x006a, B:31:0x0072, B:20:0x0046, B:24:0x0051), top: B:47:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0084, code lost:
    
        if (r2.mo2071h(r9, r0) == r1) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0084 -> B:14:0x0031). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m11845l(InterfaceC4390k interfaceC4390k, InterfaceC4051b0 interfaceC4051b0, boolean z9, Continuation continuation) throws Throwable {
        C4396m c4396m;
        C4056e it;
        C4056e c4056e;
        InterfaceC4390k interfaceC4390k2;
        Object objM11475a;
        if (continuation instanceof C4396m) {
            c4396m = (C4396m) continuation;
            int i11 = c4396m.f21836M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4396m.f21836M = i11 - Integer.MIN_VALUE;
            } else {
                c4396m = new C4396m(continuation);
            }
        } else {
            c4396m = new C4396m(continuation);
        }
        Object obj = c4396m.f21835L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4396m.f21836M;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                if (interfaceC4390k instanceof C4416s1) {
                    throw ((C4416s1) interfaceC4390k).f21908a;
                }
                it = interfaceC4051b0.iterator();
                c4396m.f21837e = interfaceC4390k;
                c4396m.f21838f = interfaceC4051b0;
                c4396m.f21839s = it;
                c4396m.f21834H = z9;
                c4396m.f21836M = 1;
                objM11475a = it.m11475a(c4396m);
                if (objM11475a == enumC9174a) {
                    interfaceC4390k2 = interfaceC4390k;
                    c4056e = it;
                    obj = objM11475a;
                    if (!((Boolean) obj).booleanValue()) {
                        if (z9) {
                            interfaceC4051b0.mo11468e(null);
                        }
                        return Unit.f28134a;
                    }
                    Object objM11476c = c4056e.m11476c();
                    c4396m.f21837e = interfaceC4390k2;
                    c4396m.f21838f = interfaceC4051b0;
                    c4396m.f21839s = c4056e;
                    c4396m.f21834H = z9;
                    c4396m.f21836M = 2;
                }
                return enumC9174a;
            }
            if (i12 == 1) {
                z9 = c4396m.f21834H;
                c4056e = c4396m.f21839s;
                interfaceC4051b0 = c4396m.f21838f;
                interfaceC4390k2 = c4396m.f21837e;
                AbstractC11267qe.m20542b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    if (z9) {
                        interfaceC4051b0.mo11468e(null);
                    }
                    return Unit.f28134a;
                }
                Object objM11476c2 = c4056e.m11476c();
                c4396m.f21837e = interfaceC4390k2;
                c4396m.f21838f = interfaceC4051b0;
                c4396m.f21839s = c4056e;
                c4396m.f21834H = z9;
                c4396m.f21836M = 2;
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z9 = c4396m.f21834H;
                c4056e = c4396m.f21839s;
                interfaceC4051b0 = c4396m.f21838f;
                interfaceC4390k2 = c4396m.f21837e;
                AbstractC11267qe.m20542b(obj);
            }
            it = c4056e;
            interfaceC4390k = interfaceC4390k2;
            c4396m.f21837e = interfaceC4390k;
            c4396m.f21838f = interfaceC4051b0;
            c4396m.f21839s = it;
            c4396m.f21834H = z9;
            c4396m.f21836M = 1;
            objM11475a = it.m11475a(c4396m);
            if (objM11475a == enumC9174a) {
                interfaceC4390k2 = interfaceC4390k;
                c4056e = it;
                obj = objM11475a;
                if (!((Boolean) obj).booleanValue()) {
                    if (z9) {
                        interfaceC4051b0.mo11468e(null);
                    }
                    return Unit.f28134a;
                }
                Object objM11476c3 = c4056e.m11476c();
                c4396m.f21837e = interfaceC4390k2;
                c4396m.f21838f = interfaceC4051b0;
                c4396m.f21839s = c4056e;
                c4396m.f21834H = z9;
                c4396m.f21836M = 2;
            }
            return enumC9174a;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                if (z9) {
                    AbstractC10063a7.m19324a(interfaceC4051b0, th2);
                }
                throw th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: m */
    public static final Object m11846m(InterfaceC4387j interfaceC4387j, AbstractC9529c abstractC9529c) {
        C4397m0 c4397m0;
        C6415t c6415t;
        C4910a e2;
        C4388j0 c4388j0;
        C4223b c4223b = AbstractC4913c.f23364b;
        if (abstractC9529c instanceof C4397m0) {
            c4397m0 = (C4397m0) abstractC9529c;
            int i11 = c4397m0.f21840H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4397m0.f21840H = i11 - Integer.MIN_VALUE;
            } else {
                c4397m0 = new C4397m0(abstractC9529c);
            }
        } else {
            c4397m0 = new C4397m0(abstractC9529c);
        }
        Object obj = c4397m0.f21843s;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4397m0.f21840H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C6415t c6415t2 = new C6415t();
            c6415t2.f28155a = c4223b;
            C4388j0 c4388j1 = new C4388j0(c6415t2, 0);
            try {
                c4397m0.f21841e = c6415t2;
                c4397m0.f21842f = c4388j1;
                c4397m0.f21840H = 1;
                if (interfaceC4387j.mo2086c(c4388j1, c4397m0) == obj2) {
                    return obj2;
                }
                c6415t = c6415t2;
            } catch (C4910a e11) {
                c6415t = c6415t2;
                e2 = e11;
                c4388j0 = c4388j1;
                if (e2.f23358a != c4388j0) {
                    throw e2;
                }
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4388j0 = c4397m0.f21842f;
            c6415t = c4397m0.f21841e;
            try {
                AbstractC11267qe.m20542b(obj);
            } catch (C4910a e12) {
                e2 = e12;
                if (e2.f23358a != c4388j0) {
                    throw e2;
                }
            }
        }
        Object obj3 = c6415t.f28155a;
        if (obj3 != c4223b) {
            return obj3;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r6v0, types: [ey.j, ey.o1] */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.StringBuilder] */
    /* JADX INFO: renamed from: n */
    public static final Object m11847n(InterfaceC4404o1 interfaceC4404o1, Function2 function2, AbstractC9529c abstractC9529c) {
        C4400n0 c4400n0;
        ?? r1;
        C6415t c6415t;
        C4910a e2;
        C4394l0 c4394l0;
        ?? r5;
        C4223b c4223b = AbstractC4913c.f23364b;
        if (abstractC9529c instanceof C4400n0) {
            c4400n0 = (C4400n0) abstractC9529c;
            int i11 = c4400n0.f21850L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4400n0.f21850L = i11 - Integer.MIN_VALUE;
            } else {
                c4400n0 = new C4400n0(abstractC9529c);
            }
        } else {
            c4400n0 = new C4400n0(abstractC9529c);
        }
        Object obj = c4400n0.f21849H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4400n0.f21850L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C6415t c6415t2 = new C6415t();
            c6415t2.f28155a = c4223b;
            C4394l0 c4394l1 = new C4394l0(function2, c6415t2, 0);
            try {
                c4400n0.f21851e = (AbstractC9534h) function2;
                c4400n0.f21852f = c6415t2;
                c4400n0.f21853s = c4394l1;
                c4400n0.f21850L = 1;
                if (interfaceC4404o1.mo2086c(c4394l1, c4400n0) == enumC9174a) {
                    return enumC9174a;
                }
                r5 = function2;
                c6415t = c6415t2;
            } catch (C4910a e11) {
                r1 = function2;
                c6415t = c6415t2;
                e2 = e11;
                c4394l0 = c4394l1;
                r5 = r1;
                if (e2.f23358a != c4394l0) {
                    throw e2;
                }
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4394l0 = c4400n0.f21853s;
            c6415t = c4400n0.f21852f;
            r1 = (Function2) c4400n0.f21851e;
            try {
                AbstractC11267qe.m20542b(obj);
                r5 = r1;
            } catch (C4910a e12) {
                e2 = e12;
                r5 = r1;
                if (e2.f23358a != c4394l0) {
                    throw e2;
                }
            }
        }
        Object obj2 = c6415t.f28155a;
        if (obj2 != c4223b) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + r5);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o */
    public static final Object m11848o(C0778c c0778c, C0559r c0559r, AbstractC9529c abstractC9529c) {
        C4409q0 c4409q0;
        C6415t c6415t;
        C4910a e2;
        C4394l0 c4394l0;
        if (abstractC9529c instanceof C4409q0) {
            c4409q0 = (C4409q0) abstractC9529c;
            int i11 = c4409q0.f21887H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4409q0.f21887H = i11 - Integer.MIN_VALUE;
            } else {
                c4409q0 = new C4409q0(abstractC9529c);
            }
        } else {
            c4409q0 = new C4409q0(abstractC9529c);
        }
        Object obj = c4409q0.f21890s;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4409q0.f21887H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C6415t c6415t2 = new C6415t();
            C4394l0 c4394l1 = new C4394l0(c0559r, c6415t2, 1);
            try {
                c4409q0.f21888e = c6415t2;
                c4409q0.f21889f = c4394l1;
                c4409q0.f21887H = 1;
                if (c0778c.mo2086c(c4394l1, c4409q0) == obj2) {
                    return obj2;
                }
                c6415t = c6415t2;
            } catch (C4910a e11) {
                c6415t = c6415t2;
                e2 = e11;
                c4394l0 = c4394l1;
                if (e2.f23358a != c4394l0) {
                    throw e2;
                }
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4394l0 = c4409q0.f21889f;
            c6415t = c4409q0.f21888e;
            try {
                AbstractC11267qe.m20542b(obj);
            } catch (C4910a e12) {
                e2 = e12;
                if (e2.f23358a != c4394l0) {
                    throw e2;
                }
            }
        }
        return c6415t.f28155a;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: p */
    public static final Object m11849p(InterfaceC4387j interfaceC4387j, AbstractC9529c abstractC9529c) {
        C4406p0 c4406p0;
        C6415t c6415t;
        C4910a e2;
        C4388j0 c4388j0;
        if (abstractC9529c instanceof C4406p0) {
            c4406p0 = (C4406p0) abstractC9529c;
            int i11 = c4406p0.f21870H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4406p0.f21870H = i11 - Integer.MIN_VALUE;
            } else {
                c4406p0 = new C4406p0(abstractC9529c);
            }
        } else {
            c4406p0 = new C4406p0(abstractC9529c);
        }
        Object obj = c4406p0.f21873s;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4406p0.f21870H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C6415t c6415t2 = new C6415t();
            C4388j0 c4388j1 = new C4388j0(c6415t2, 1);
            try {
                c4406p0.f21871e = c6415t2;
                c4406p0.f21872f = c4388j1;
                c4406p0.f21870H = 1;
                if (interfaceC4387j.mo2086c(c4388j1, c4406p0) == obj2) {
                    return obj2;
                }
                c6415t = c6415t2;
            } catch (C4910a e11) {
                c6415t = c6415t2;
                e2 = e11;
                c4388j0 = c4388j1;
                if (e2.f23358a != c4388j0) {
                    throw e2;
                }
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4388j0 = c4406p0.f21872f;
            c6415t = c4406p0.f21871e;
            try {
                AbstractC11267qe.m20542b(obj);
            } catch (C4910a e12) {
                e2 = e12;
                if (e2.f23358a != c4388j0) {
                    throw e2;
                }
            }
        }
        return c6415t.f28155a;
    }

    /* JADX INFO: renamed from: q */
    public static final InterfaceC4387j m11850q(C3952j c3952j, int i11, Function2 function2) {
        int i12 = AbstractC4385i0.f21810a;
        C0668p c0668p = new C0668p(c3952j, function2);
        if (i11 <= 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Expected positive concurrency level, but had ").toString());
        }
        if (i11 == 1) {
            return new C3952j(3, c0668p);
        }
        return new C4917g(c0668p, i11, C8703g.f36530a, -2, EnumC4052c.SUSPEND);
    }

    /* JADX INFO: renamed from: r */
    public static final InterfaceC4387j m11851r(InterfaceC4430z0 interfaceC4430z0, CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        return ((i11 == 0 || i11 == -3) && enumC4052c == EnumC4052c.SUSPEND) ? interfaceC4430z0 : new C4919i(i11, enumC4052c, interfaceC4430z0, coroutineContext);
    }
}
