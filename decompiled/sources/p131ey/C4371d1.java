package p131ey;

import androidx.fragment.app.C0436e0;
import ec.C4223b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import mu.C7339v;
import p021ay.C0892i;
import p021ay.C0904m;
import p021ay.C0940y;
import p106dy.EnumC4052c;
import p160fy.AbstractC4912b;
import p160fy.AbstractC4913c;
import p160fy.AbstractC4914d;
import p160fy.InterfaceC4929s;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;

/* JADX INFO: renamed from: ey.d1 */
/* JADX INFO: loaded from: classes2.dex */
public class C4371d1 extends AbstractC4912b implements InterfaceC4422v0, InterfaceC4387j, InterfaceC4929s {

    /* JADX INFO: renamed from: H */
    public Object[] f21772H;

    /* JADX INFO: renamed from: L */
    public long f21773L;

    /* JADX INFO: renamed from: M */
    public long f21774M;

    /* JADX INFO: renamed from: Q */
    public int f21775Q;

    /* JADX INFO: renamed from: X */
    public int f21776X;

    /* JADX INFO: renamed from: e */
    public final int f21777e;

    /* JADX INFO: renamed from: f */
    public final int f21778f;

    /* JADX INFO: renamed from: s */
    public final EnumC4052c f21779s;

    public C4371d1(int i11, int i12, EnumC4052c enumC4052c) {
        this.f21777e = i11;
        this.f21778f = i12;
        this.f21779s = enumC4052c;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0081 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x0079, B:34:0x0081, B:38:0x0094, B:41:0x009b, B:42:0x009f, B:43:0x00a0, B:22:0x004b), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0094 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x0079, B:34:0x0081, B:38:0x0094, B:41:0x009b, B:42:0x009f, B:43:0x00a0, B:22:0x004b), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ae, code lost:
    
        if (r10 == r1) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v4, types: [ey.k] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [fy.b] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [ey.d1] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [ey.k] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [fy.d] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [ey.f1] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [ey.f1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00ae -> B:16:0x0034). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EnumC9174a m11818n(C4371d1 c4371d1, InterfaceC4390k interfaceC4390k, Continuation continuation) throws Throwable {
        C4368c1 c4368c1;
        ?? r5;
        ?? r11;
        C4371d1 c4371d2;
        Job job;
        Job job2;
        ?? r12;
        Object objM11831v;
        ?? r13;
        ?? r14;
        ?? r15;
        ?? r16;
        ?? r17;
        ?? r18;
        if (continuation instanceof C4368c1) {
            c4368c1 = (C4368c1) continuation;
            int i11 = c4368c1.f21763Q;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4368c1.f21763Q = i11 - Integer.MIN_VALUE;
            } else {
                c4368c1 = new C4368c1(c4371d1, continuation);
            }
        } else {
            c4368c1 = new C4368c1(c4371d1, continuation);
        }
        Object obj = c4368c1.f21761L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4368c1.f21763Q;
        try {
            try {
                if (i12 != 0) {
                    if (i12 == 1) {
                        interfaceC4390k = c4368c1.f21766s;
                        InterfaceC4390k interfaceC4390k2 = c4368c1.f21765f;
                        C4371d1 c4371d3 = c4368c1.f21764e;
                        try {
                            AbstractC11267qe.m20542b(obj);
                            r11 = interfaceC4390k2;
                            c4371d2 = c4371d3;
                            interfaceC4390k = interfaceC4390k;
                        } catch (Throwable th2) {
                            th = th2;
                            r5 = c4371d3;
                            r5.m12366k(interfaceC4390k);
                            throw th;
                        }
                    } else {
                        if (i12 == 2) {
                            job2 = c4368c1.f21760H;
                            C4377f1 c4377f1 = c4368c1.f21766s;
                            InterfaceC4390k interfaceC4390k3 = c4368c1.f21765f;
                            C4371d1 c4371d4 = c4368c1.f21764e;
                            AbstractC11267qe.m20542b(obj);
                            r12 = interfaceC4390k3;
                            r5 = c4371d4;
                            interfaceC4390k = c4377f1;
                            do {
                                objM11831v = r5.m11831v(interfaceC4390k);
                                if (objM11831v != AbstractC4374e1.f21785a) {
                                    if (job2 != null && !job2.mo2415a()) {
                                        throw job2.mo2432t();
                                    }
                                    c4368c1.f21764e = r5;
                                    c4368c1.f21765f = r12;
                                    c4368c1.f21766s = interfaceC4390k;
                                    c4368c1.f21760H = job2;
                                    c4368c1.f21763Q = 3;
                                    Object objMo2071h = r12.mo2071h(objM11831v, c4368c1);
                                    r18 = r12;
                                    r17 = r5;
                                    r16 = interfaceC4390k;
                                } else {
                                    c4368c1.f21764e = r5;
                                    c4368c1.f21765f = r12;
                                    c4368c1.f21766s = interfaceC4390k;
                                    c4368c1.f21760H = job2;
                                    c4368c1.f21763Q = 2;
                                }
                            } while (r5.m11822l(interfaceC4390k, c4368c1) != enumC9174a);
                            return enumC9174a;
                        }
                        if (i12 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        job2 = c4368c1.f21760H;
                        C4377f1 c4377f2 = c4368c1.f21766s;
                        InterfaceC4390k interfaceC4390k4 = c4368c1.f21765f;
                        C4371d1 c4371d5 = c4368c1.f21764e;
                        AbstractC11267qe.m20542b(obj);
                        r18 = interfaceC4390k4;
                        r17 = c4371d5;
                        r16 = c4377f2;
                    }
                    r13 = r18;
                    job = job2;
                    r15 = r17;
                    r14 = r16;
                    r5 = r15;
                    job2 = job;
                    r12 = r13;
                    interfaceC4390k = r14;
                    do {
                        objM11831v = r5.m11831v(interfaceC4390k);
                        if (objM11831v != AbstractC4374e1.f21785a) {
                            if (job2 != null) {
                                throw job2.mo2432t();
                            }
                            c4368c1.f21764e = r5;
                            c4368c1.f21765f = r12;
                            c4368c1.f21766s = interfaceC4390k;
                            c4368c1.f21760H = job2;
                            c4368c1.f21763Q = 3;
                            Object objMo2071h2 = r12.mo2071h(objM11831v, c4368c1);
                            r18 = r12;
                            r17 = r5;
                            r16 = interfaceC4390k;
                        } else {
                            c4368c1.f21764e = r5;
                            c4368c1.f21765f = r12;
                            c4368c1.f21766s = interfaceC4390k;
                            c4368c1.f21760H = job2;
                            c4368c1.f21763Q = 2;
                        }
                    } while (r5.m11822l(interfaceC4390k, c4368c1) != enumC9174a);
                    return enumC9174a;
                }
                AbstractC11267qe.m20542b(obj);
                r11 = interfaceC4390k;
                interfaceC4390k = (C4377f1) c4371d1.m12364f();
                c4371d2 = c4371d1;
                job = (Job) c4368c1.getContext().mo2090U(C0940y.f3999b);
                r15 = c4371d2;
                r14 = interfaceC4390k;
                r13 = r11;
                r5 = r15;
                job2 = job;
                r12 = r13;
                interfaceC4390k = r14;
                do {
                    objM11831v = r5.m11831v(interfaceC4390k);
                    if (objM11831v != AbstractC4374e1.f21785a) {
                        if (job2 != null) {
                            throw job2.mo2432t();
                        }
                        c4368c1.f21764e = r5;
                        c4368c1.f21765f = r12;
                        c4368c1.f21766s = interfaceC4390k;
                        c4368c1.f21760H = job2;
                        c4368c1.f21763Q = 3;
                        Object objMo2071h3 = r12.mo2071h(objM11831v, c4368c1);
                        r18 = r12;
                        r17 = r5;
                        r16 = interfaceC4390k;
                    } else {
                        c4368c1.f21764e = r5;
                        c4368c1.f21765f = r12;
                        c4368c1.f21766s = interfaceC4390k;
                        c4368c1.f21760H = job2;
                        c4368c1.f21763Q = 2;
                    }
                } while (r5.m11822l(interfaceC4390k, c4368c1) != enumC9174a);
                return enumC9174a;
            } catch (Throwable th3) {
                r5 = c4371d2;
                th = th3;
                r5.m12366k(interfaceC4390k);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // p131ey.InterfaceC4430z0
    /* JADX INFO: renamed from: a */
    public final List mo4801a() {
        synchronized (this) {
            int iM11827r = (int) ((m11827r() + ((long) this.f21775Q)) - this.f21773L);
            if (iM11827r == 0) {
                return C7339v.f30921a;
            }
            ArrayList arrayList = new ArrayList(iM11827r);
            Object[] objArr = this.f21772H;
            AbstractC6405j.m14275c(objArr);
            for (int i11 = 0; i11 < iM11827r; i11++) {
                arrayList.add(objArr[((int) (this.f21773L + ((long) i11))) & (objArr.length - 1)]);
            }
            return arrayList;
        }
    }

    @Override // p160fy.InterfaceC4929s
    /* JADX INFO: renamed from: b */
    public final InterfaceC4387j mo11819b(CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        return AbstractC4374e1.m11851r(this, coroutineContext, i11, enumC4052c);
    }

    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        return m11818n(this, interfaceC4390k, continuation);
    }

    @Override // p131ey.InterfaceC4422v0
    /* JADX INFO: renamed from: d */
    public final void mo4802d() throws Throwable {
        C4371d1 c4371d1;
        synchronized (this) {
            try {
                c4371d1 = this;
                try {
                    c4371d1.m11832w(m11827r() + ((long) this.f21775Q), this.f21774M, m11827r() + ((long) this.f21775Q), m11827r() + ((long) this.f21775Q) + ((long) this.f21776X));
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                c4371d1 = this;
            }
        }
    }

    @Override // p131ey.InterfaceC4422v0
    /* JADX INFO: renamed from: e */
    public final boolean mo4803e(Object obj) {
        int i11;
        boolean z9;
        Continuation[] continuationArrM11826q = AbstractC4913c.f23363a;
        synchronized (this) {
            if (m11829t(obj)) {
                continuationArrM11826q = m11826q(continuationArrM11826q);
                z9 = true;
            } else {
                z9 = false;
            }
        }
        for (Continuation continuation : continuationArrM11826q) {
            if (continuation != null) {
                continuation.resumeWith(Unit.f28134a);
            }
        }
        return z9;
    }

    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) throws Throwable {
        C4371d1 c4371d1;
        Throwable th2;
        Continuation[] continuationArrM11826q;
        C4362a1 c4362a1;
        if (mo4803e(obj)) {
            return Unit.f28134a;
        }
        C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(continuation));
        c0904m.m2459p();
        Continuation[] continuationArrM11826q2 = AbstractC4913c.f23363a;
        synchronized (this) {
            try {
                if (m11829t(obj)) {
                    try {
                        c0904m.resumeWith(Unit.f28134a);
                        continuationArrM11826q = m11826q(continuationArrM11826q2);
                        c4362a1 = null;
                        c4371d1 = this;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c4371d1 = this;
                        throw th2;
                    }
                } else {
                    try {
                        c4371d1 = this;
                        try {
                            C4362a1 c4362a2 = new C4362a1(c4371d1, m11827r() + ((long) (this.f21775Q + this.f21776X)), obj, c0904m);
                            c4371d1.m11825p(c4362a2);
                            c4371d1.f21776X++;
                            if (c4371d1.f21778f == 0) {
                                continuationArrM11826q2 = c4371d1.m11826q(continuationArrM11826q2);
                            }
                            continuationArrM11826q = continuationArrM11826q2;
                            c4362a1 = c4362a2;
                        } catch (Throwable th4) {
                            th = th4;
                            th2 = th;
                            throw th2;
                        }
                    } catch (Throwable th5) {
                        c4371d1 = this;
                        th2 = th5;
                        throw th2;
                    }
                }
                if (c4362a1 != null) {
                    c0904m.m2462t(new C0892i(2, c4362a1));
                }
                for (Continuation continuation2 : continuationArrM11826q) {
                    if (continuation2 != null) {
                        continuation2.resumeWith(Unit.f28134a);
                    }
                }
                Object objM2458o = c0904m.m2458o();
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (objM2458o != enumC9174a) {
                    objM2458o = Unit.f28134a;
                }
                return objM2458o == enumC9174a ? objM2458o : Unit.f28134a;
            } catch (Throwable th6) {
                th = th6;
                c4371d1 = this;
            }
        }
    }

    @Override // p160fy.AbstractC4912b
    /* JADX INFO: renamed from: i */
    public final AbstractC4914d mo11820i() {
        C4377f1 c4377f1 = new C4377f1();
        c4377f1.f21794a = -1L;
        return c4377f1;
    }

    @Override // p160fy.AbstractC4912b
    /* JADX INFO: renamed from: j */
    public final AbstractC4914d[] mo11821j() {
        return new C4377f1[2];
    }

    /* JADX INFO: renamed from: l */
    public final Object m11822l(C4377f1 c4377f1, C4368c1 c4368c1) {
        C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(c4368c1));
        c0904m.m2459p();
        synchronized (this) {
            try {
                if (m11830u(c4377f1) < 0) {
                    c4377f1.f21795b = c0904m;
                } else {
                    c0904m.resumeWith(Unit.f28134a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Object objM2458o = c0904m.m2458o();
        return objM2458o == EnumC9174a.COROUTINE_SUSPENDED ? objM2458o : Unit.f28134a;
    }

    /* JADX INFO: renamed from: m */
    public final void m11823m() {
        if (this.f21778f != 0 || this.f21776X > 1) {
            Object[] objArr = this.f21772H;
            AbstractC6405j.m14275c(objArr);
            while (this.f21776X > 0) {
                long jM11827r = m11827r();
                int i11 = this.f21775Q;
                int i12 = this.f21776X;
                if (objArr[((int) ((jM11827r + ((long) (i11 + i12))) - 1)) & (objArr.length - 1)] != AbstractC4374e1.f21785a) {
                    return;
                }
                this.f21776X = i12 - 1;
                AbstractC4374e1.m11838e(objArr, m11827r() + ((long) (this.f21775Q + this.f21776X)), null);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m11824o() {
        AbstractC4914d[] abstractC4914dArr;
        Object[] objArr = this.f21772H;
        AbstractC6405j.m14275c(objArr);
        AbstractC4374e1.m11838e(objArr, m11827r(), null);
        this.f21775Q--;
        long jM11827r = m11827r() + 1;
        if (this.f21773L < jM11827r) {
            this.f21773L = jM11827r;
        }
        if (this.f21774M < jM11827r) {
            if (this.f23360b != 0 && (abstractC4914dArr = this.f23359a) != null) {
                for (AbstractC4914d abstractC4914d : abstractC4914dArr) {
                    if (abstractC4914d != null) {
                        C4377f1 c4377f1 = (C4377f1) abstractC4914d;
                        long j11 = c4377f1.f21794a;
                        if (j11 >= 0 && j11 < jM11827r) {
                            c4377f1.f21794a = jM11827r;
                        }
                    }
                }
            }
            this.f21774M = jM11827r;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m11825p(Object obj) {
        int i11 = this.f21775Q + this.f21776X;
        Object[] objArrM11828s = this.f21772H;
        if (objArrM11828s == null) {
            objArrM11828s = m11828s(0, 2, null);
        } else if (i11 >= objArrM11828s.length) {
            objArrM11828s = m11828s(i11, objArrM11828s.length * 2, objArrM11828s);
        }
        AbstractC4374e1.m11838e(objArrM11828s, m11827r() + ((long) i11), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX INFO: renamed from: q */
    public final Continuation[] m11826q(Continuation[] continuationArr) {
        AbstractC4914d[] abstractC4914dArr;
        C4377f1 c4377f1;
        C0904m c0904m;
        int length = continuationArr.length;
        if (this.f23360b != 0 && (abstractC4914dArr = this.f23359a) != null) {
            int length2 = abstractC4914dArr.length;
            int i11 = 0;
            continuationArr = continuationArr;
            while (i11 < length2) {
                AbstractC4914d abstractC4914d = abstractC4914dArr[i11];
                if (abstractC4914d != null && (c0904m = (c4377f1 = (C4377f1) abstractC4914d).f21795b) != null && m11830u(c4377f1) >= 0) {
                    int length3 = continuationArr.length;
                    continuationArr = continuationArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) continuationArr, Math.max(2, continuationArr.length * 2));
                        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
                        continuationArr = objArrCopyOf;
                    }
                    ((Continuation[]) continuationArr)[length] = c0904m;
                    c4377f1.f21795b = null;
                    length++;
                }
                i11++;
                continuationArr = continuationArr;
            }
        }
        return (Continuation[]) continuationArr;
    }

    /* JADX INFO: renamed from: r */
    public final long m11827r() {
        return Math.min(this.f21774M, this.f21773L);
    }

    /* JADX INFO: renamed from: s */
    public final Object[] m11828s(int i11, int i12, Object[] objArr) {
        if (i12 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i12];
        this.f21772H = objArr2;
        if (objArr != null) {
            long jM11827r = m11827r();
            for (int i13 = 0; i13 < i11; i13++) {
                long j11 = ((long) i13) + jM11827r;
                AbstractC4374e1.m11838e(objArr2, j11, objArr[((int) j11) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX INFO: renamed from: t */
    public final boolean m11829t(Object obj) {
        int i11;
        long jM11827r;
        long j11;
        int i12 = this.f23360b;
        int i13 = this.f21777e;
        if (i12 != 0) {
            int i14 = this.f21775Q;
            int i15 = this.f21778f;
            if (i14 < i15 || this.f21774M > this.f21773L) {
                m11825p(obj);
                i11 = this.f21775Q + 1;
                this.f21775Q = i11;
                if (i11 > i15) {
                    m11824o();
                }
                jM11827r = m11827r() + ((long) this.f21775Q);
                j11 = this.f21773L;
                if (((int) (jM11827r - j11)) > i13) {
                    m11832w(1 + j11, this.f21774M, m11827r() + ((long) this.f21775Q), m11827r() + ((long) this.f21775Q) + ((long) this.f21776X));
                }
            } else {
                int i16 = AbstractC4365b1.f21753a[this.f21779s.ordinal()];
                if (i16 == 1) {
                    return false;
                }
                if (i16 != 2) {
                    if (i16 != 3) {
                        throw new C0436e0(7);
                    }
                    m11825p(obj);
                    i11 = this.f21775Q + 1;
                    this.f21775Q = i11;
                    if (i11 > i15) {
                        m11824o();
                    }
                    jM11827r = m11827r() + ((long) this.f21775Q);
                    j11 = this.f21773L;
                    if (((int) (jM11827r - j11)) > i13) {
                        m11832w(1 + j11, this.f21774M, m11827r() + ((long) this.f21775Q), m11827r() + ((long) this.f21775Q) + ((long) this.f21776X));
                    }
                }
            }
        } else if (i13 != 0) {
            m11825p(obj);
            int i17 = this.f21775Q + 1;
            this.f21775Q = i17;
            if (i17 > i13) {
                m11824o();
            }
            this.f21774M = m11827r() + ((long) this.f21775Q);
            return true;
        }
        return true;
    }

    /* JADX INFO: renamed from: u */
    public final long m11830u(C4377f1 c4377f1) {
        long j11 = c4377f1.f21794a;
        if (j11 >= m11827r() + ((long) this.f21775Q) && (this.f21778f > 0 || j11 > m11827r() || this.f21776X == 0)) {
            return -1L;
        }
        return j11;
    }

    /* JADX INFO: renamed from: v */
    public final Object m11831v(C4377f1 c4377f1) {
        Object obj;
        Continuation[] continuationArrM11833x = AbstractC4913c.f23363a;
        synchronized (this) {
            try {
                long jM11830u = m11830u(c4377f1);
                if (jM11830u < 0) {
                    obj = AbstractC4374e1.f21785a;
                } else {
                    long j11 = c4377f1.f21794a;
                    Object[] objArr = this.f21772H;
                    AbstractC6405j.m14275c(objArr);
                    Object obj2 = objArr[((int) jM11830u) & (objArr.length - 1)];
                    if (obj2 instanceof C4362a1) {
                        obj2 = ((C4362a1) obj2).f21743c;
                    }
                    c4377f1.f21794a = jM11830u + 1;
                    Object obj3 = obj2;
                    continuationArrM11833x = m11833x(j11);
                    obj = obj3;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Continuation continuation : continuationArrM11833x) {
            if (continuation != null) {
                continuation.resumeWith(Unit.f28134a);
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: w */
    public final void m11832w(long j11, long j12, long j13, long j14) {
        long jMin = Math.min(j12, j11);
        for (long jM11827r = m11827r(); jM11827r < jMin; jM11827r++) {
            Object[] objArr = this.f21772H;
            AbstractC6405j.m14275c(objArr);
            AbstractC4374e1.m11838e(objArr, jM11827r, null);
        }
        this.f21773L = j11;
        this.f21774M = j12;
        this.f21775Q = (int) (j13 - jMin);
        this.f21776X = (int) (j14 - j13);
    }

    /* JADX INFO: renamed from: x */
    public final Continuation[] m11833x(long j11) {
        long j12;
        long j13;
        Continuation[] continuationArr;
        Continuation[] continuationArr2;
        AbstractC4914d[] abstractC4914dArr;
        C4223b c4223b = AbstractC4374e1.f21785a;
        Continuation[] continuationArr3 = AbstractC4913c.f23363a;
        if (j11 <= this.f21774M) {
            long jM11827r = m11827r();
            long j14 = ((long) this.f21775Q) + jM11827r;
            int i11 = this.f21778f;
            if (i11 == 0 && this.f21776X > 0) {
                j14++;
            }
            int i12 = 0;
            if (this.f23360b != 0 && (abstractC4914dArr = this.f23359a) != null) {
                for (AbstractC4914d abstractC4914d : abstractC4914dArr) {
                    if (abstractC4914d != null) {
                        long j15 = ((C4377f1) abstractC4914d).f21794a;
                        if (j15 >= 0 && j15 < j14) {
                            j14 = j15;
                        }
                    }
                }
            }
            if (j14 > this.f21774M) {
                long jM11827r2 = m11827r() + ((long) this.f21775Q);
                int iMin = this.f23360b > 0 ? Math.min(this.f21776X, i11 - ((int) (jM11827r2 - j14))) : this.f21776X;
                long j16 = ((long) this.f21776X) + jM11827r2;
                if (iMin > 0) {
                    j13 = 1;
                    Object[] objArr = this.f21772H;
                    AbstractC6405j.m14275c(objArr);
                    Continuation[] continuationArr4 = new Continuation[iMin];
                    long j17 = jM11827r2;
                    while (true) {
                        if (jM11827r2 >= j16) {
                            continuationArr2 = continuationArr4;
                            j12 = j14;
                            break;
                        }
                        continuationArr2 = continuationArr4;
                        Object obj = objArr[(objArr.length - 1) & ((int) jM11827r2)];
                        if (obj != c4223b) {
                            AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                            C4362a1 c4362a1 = (C4362a1) obj;
                            int i13 = i12 + 1;
                            j12 = j14;
                            continuationArr2[i12] = c4362a1.f21744d;
                            AbstractC4374e1.m11838e(objArr, jM11827r2, c4223b);
                            AbstractC4374e1.m11838e(objArr, j17, c4362a1.f21743c);
                            j17++;
                            if (i13 >= iMin) {
                                break;
                            }
                            i12 = i13;
                        } else {
                            j12 = j14;
                        }
                        jM11827r2++;
                        continuationArr4 = continuationArr2;
                        j14 = j12;
                    }
                    jM11827r2 = j17;
                    continuationArr = continuationArr2;
                } else {
                    j12 = j14;
                    j13 = 1;
                    continuationArr = continuationArr3;
                }
                int i14 = (int) (jM11827r2 - jM11827r);
                long j18 = this.f23360b == 0 ? jM11827r2 : j12;
                long jMax = Math.max(this.f21773L, jM11827r2 - ((long) Math.min(this.f21777e, i14)));
                if (i11 == 0 && jMax < j16) {
                    Object[] objArr2 = this.f21772H;
                    AbstractC6405j.m14275c(objArr2);
                    if (AbstractC6405j.m14274b(objArr2[((int) jMax) & (objArr2.length - 1)], c4223b)) {
                        jM11827r2 += j13;
                        jMax += j13;
                    }
                }
                m11832w(jMax, j18, jM11827r2, j16);
                m11823m();
                return continuationArr.length == 0 ? continuationArr : m11826q(continuationArr);
            }
        }
        return continuationArr3;
    }
}
