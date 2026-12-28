package p605z5;

import androidx.sqlite.SQLiteConnection;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p004a3.C0080h;
import p021ay.AbstractC0878d0;
import p144fa.C4698e;
import p203hy.C5535t;
import p233j4.C6078q0;
import p292lp.C6803g0;
import p457t9.C9781v;
import p474u9.AbstractC10184l7;
import p522w9.AbstractC11229oe;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11960z6;
import p578y9.AbstractC12543ne;
import p578y9.AbstractC12561oe;
import p597yx.C12896a;
import p597yx.EnumC12898c;
import ru.EnumC9174a;

/* JADX INFO: renamed from: z5.e */
/* JADX INFO: loaded from: classes.dex */
public final class C13002e implements InterfaceC12997b {

    /* JADX INFO: renamed from: a */
    public final C13017t f48074a;

    /* JADX INFO: renamed from: b */
    public final C13017t f48075b;

    /* JADX INFO: renamed from: c */
    public final C9781v f48076c;

    /* JADX INFO: renamed from: d */
    public final ThreadLocal f48077d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f48078e;

    /* JADX INFO: renamed from: f */
    public final long f48079f;

    /* JADX INFO: renamed from: s */
    public final int f48080s;

    public C13002e(C0080h c0080h) {
        this.f48076c = new C9781v();
        this.f48077d = new ThreadLocal();
        int i11 = C12896a.f47662d;
        EnumC12898c unit = EnumC12898c.SECONDS;
        AbstractC6405j.m14278f(unit, "unit");
        this.f48079f = unit.compareTo(unit) <= 0 ? AbstractC12543ne.m22069d(AbstractC12561oe.m22085b(30, unit, EnumC12898c.NANOSECONDS)) : AbstractC12543ne.m22071f(30, unit);
        this.f48080s = 2;
        C13017t c13017t = new C13017t(1, new C6078q0(23, c0080h));
        this.f48074a = c13017t;
        this.f48075b = c13017t;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f48078e) {
            return;
        }
        this.f48078e = true;
        this.f48074a.m22527c();
        this.f48075b.m22527c();
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0140  */
    /* JADX WARN: Code duplicated, block: B:71:0x014c A[Catch: all -> 0x01aa, TRY_LEAVE, TryCatch #3 {all -> 0x01aa, blocks: (B:64:0x0123, B:69:0x0141, B:71:0x014c, B:86:0x01ae, B:87:0x01b5), top: B:113:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0181  */
    /* JADX WARN: Code duplicated, block: B:77:0x0189  */
    /* JADX WARN: Code duplicated, block: B:79:0x018d  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x019a  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ae A[Catch: all -> 0x01aa, TRY_ENTER, TryCatch #3 {all -> 0x01aa, blocks: (B:64:0x0123, B:69:0x0141, B:71:0x014c, B:86:0x01ae, B:87:0x01b5), top: B:113:0x0123 }] */
    @Override // p605z5.InterfaceC12997b
    /* JADX INFO: renamed from: q */
    public final Object mo22518q(boolean z9, Function2 function2, Continuation continuation) throws Throwable {
        C13001d c13001d;
        C6415t c6415t;
        Throwable th2;
        C13017t c13017t;
        Function2 function3;
        CoroutineContext context;
        C9781v c9781v;
        C13017t c13017t2;
        C6415t c6415t2;
        boolean z11;
        Object obj;
        C6415t c6415t3;
        C12998b0 c12998b0;
        boolean z12 = z9;
        if (continuation instanceof C13001d) {
            c13001d = (C13001d) continuation;
            int i11 = c13001d.f48070Z;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c13001d.f48070Z = i11 - Integer.MIN_VALUE;
            } else {
                c13001d = new C13001d(this, continuation);
            }
        } else {
            c13001d = new C13001d(this, continuation);
        }
        Object objM2355M = c13001d.f48068X;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c13001d.f48070Z;
        Continuation continuation2 = null;
        if (i12 != 0) {
            if (i12 == 1) {
                AbstractC11267qe.m20542b(objM2355M);
                return objM2355M;
            }
            if (i12 == 2) {
                AbstractC11267qe.m20542b(objM2355M);
                return objM2355M;
            }
            if (i12 == 3) {
                z12 = c13001d.f48071e;
                c9781v = c13001d.f48067Q;
                C6415t c6415t4 = c13001d.f48066M;
                context = c13001d.f48065L;
                C6415t c6415t5 = c13001d.f48064H;
                c13017t2 = (C13017t) c13001d.f48073s;
                function3 = (Function2) c13001d.f48072f;
                try {
                    AbstractC11267qe.m20542b(objM2355M);
                    c6415t2 = c6415t4;
                    c6415t = c6415t5;
                    try {
                        C13004g c13004g = (C13004g) objM2355M;
                        c13004g.getClass();
                        AbstractC6405j.m14278f(context, "context");
                        c13004g.f48084c = context;
                        c13004g.f48085d = new Throwable();
                        if (this.f48074a == this.f48075b && z12) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        c6415t2.f28155a = new C12998b0(c9781v, c13004g, z11);
                        obj = c6415t.f28155a;
                        if (obj != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        C12998b0 c12998b1 = (C12998b0) obj;
                        C12995a c12995a = new C12995a(this.f48076c, c12998b1);
                        ThreadLocal threadLocal = this.f48077d;
                        AbstractC6405j.m14278f(threadLocal, "<this>");
                        CoroutineContext coroutineContextM21366c = AbstractC11960z6.m21366c(new C5535t(c12998b1, threadLocal), c12995a);
                        C6803g0 c6803g0 = new C6803g0(function3, c6415t, null, 12);
                        c13001d.f48072f = c13017t2;
                        c13001d.f48073s = c6415t;
                        c13001d.f48064H = null;
                        c13001d.f48065L = null;
                        c13001d.f48066M = null;
                        c13001d.f48067Q = null;
                        c13001d.f48070Z = 4;
                        objM2355M = AbstractC0878d0.m2355M(coroutineContextM21366c, c6803g0, c13001d);
                        if (objM2355M != enumC9174a) {
                            c6415t3 = c6415t;
                            c13017t = c13017t2;
                        }
                        return enumC9174a;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c13017t = c13017t2;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    c6415t = c6415t5;
                    c13017t = c13017t2;
                    throw th2;
                }
            }
            if (i12 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6415t3 = (C6415t) c13001d.f48073s;
            c13017t = (C13017t) c13001d.f48072f;
            try {
                AbstractC11267qe.m20542b(objM2355M);
            } catch (Throwable th5) {
                c6415t = c6415t3;
                th2 = th5;
            }
            c12998b0 = (C12998b0) c6415t3.f28155a;
            if (c12998b0 != null) {
                if (!c12998b0.f48060e) {
                    c12998b0.f48060e = true;
                    if (c12998b0.f48057b.f48082a.inTransaction()) {
                        AbstractC10184l7.m19463a("ROLLBACK TRANSACTION", c12998b0.f48057b);
                    }
                }
                C13004g c13004g2 = c12998b0.f48057b;
                c13004g2.f48084c = null;
                c13004g2.f48085d = null;
                c13017t.m22529e(c13004g2);
            }
            return objM2355M;
        }
        AbstractC11267qe.m20542b(objM2355M);
        if (this.f48078e) {
            AbstractC10184l7.m19464b(21, "Connection pool is closed");
            throw null;
        }
        C12998b0 c12998b2 = (C12998b0) this.f48077d.get();
        if (c12998b2 == null) {
            C12995a c12995a2 = (C12995a) c13001d.getContext().mo2090U(this.f48076c);
            c12998b2 = c12995a2 != null ? c12995a2.f48049b : null;
        }
        if (c12998b2 == null) {
            C13017t c13017t3 = z12 ? this.f48074a : this.f48075b;
            c6415t = new C6415t();
            try {
                CoroutineContext context2 = c13001d.getContext();
                C9781v c9781v2 = this.f48076c;
                long j11 = this.f48079f;
                C4698e c4698e = new C4698e(this, z12, 1);
                c13001d.f48072f = function2;
                c13001d.f48073s = c13017t3;
                c13001d.f48064H = c6415t;
                c13001d.f48065L = context2;
                c13001d.f48066M = c6415t;
                c13001d.f48067Q = c9781v2;
                c13001d.f48071e = z12;
                c13001d.f48070Z = 3;
                Object objM22526b = c13017t3.m22526b(j11, c4698e, c13001d);
                if (objM22526b != enumC9174a) {
                    function3 = function2;
                    context = context2;
                    c9781v = c9781v2;
                    c13017t2 = c13017t3;
                    objM2355M = objM22526b;
                    c6415t2 = c6415t;
                    C13004g c13004g3 = (C13004g) objM2355M;
                    c13004g3.getClass();
                    AbstractC6405j.m14278f(context, "context");
                    c13004g3.f48084c = context;
                    c13004g3.f48085d = new Throwable();
                    if (this.f48074a == this.f48075b) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    c6415t2.f28155a = new C12998b0(c9781v, c13004g3, z11);
                    obj = c6415t.f28155a;
                    if (obj != null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    C12998b0 c12998b3 = (C12998b0) obj;
                    C12995a c12995a3 = new C12995a(this.f48076c, c12998b3);
                    ThreadLocal threadLocal2 = this.f48077d;
                    AbstractC6405j.m14278f(threadLocal2, "<this>");
                    CoroutineContext coroutineContextM21366c2 = AbstractC11960z6.m21366c(new C5535t(c12998b3, threadLocal2), c12995a3);
                    C6803g0 c6803g1 = new C6803g0(function3, c6415t, null, 12);
                    c13001d.f48072f = c13017t2;
                    c13001d.f48073s = c6415t;
                    c13001d.f48064H = null;
                    c13001d.f48065L = null;
                    c13001d.f48066M = null;
                    c13001d.f48067Q = null;
                    c13001d.f48070Z = 4;
                    objM2355M = AbstractC0878d0.m2355M(coroutineContextM21366c2, c6803g1, c13001d);
                    if (objM2355M != enumC9174a) {
                        c6415t3 = c6415t;
                        c13017t = c13017t2;
                        c12998b0 = (C12998b0) c6415t3.f28155a;
                        if (c12998b0 != null) {
                            if (!c12998b0.f48060e) {
                                c12998b0.f48060e = true;
                                if (c12998b0.f48057b.f48082a.inTransaction()) {
                                    AbstractC10184l7.m19463a("ROLLBACK TRANSACTION", c12998b0.f48057b);
                                }
                            }
                            C13004g c13004g4 = c12998b0.f48057b;
                            c13004g4.f48084c = null;
                            c13004g4.f48085d = null;
                            c13017t.m22529e(c13004g4);
                        }
                        return objM2355M;
                    }
                }
            } catch (Throwable th6) {
                th2 = th6;
                c13017t = c13017t3;
            }
        } else {
            if (!z12 && c12998b2.f48058c) {
                AbstractC10184l7.m19464b(1, "Cannot upgrade connection from reader to writer");
                throw null;
            }
            if (c13001d.getContext().mo2090U(this.f48076c) == null) {
                C12995a c12995a4 = new C12995a(this.f48076c, c12998b2);
                ThreadLocal threadLocal3 = this.f48077d;
                AbstractC6405j.m14278f(threadLocal3, "<this>");
                CoroutineContext coroutineContextM21366c3 = AbstractC11960z6.m21366c(new C5535t(c12998b2, threadLocal3), c12995a4);
                C6803g0 c6803g2 = new C6803g0(function2, c12998b2, continuation2, 11);
                c13001d.f48070Z = 1;
                Object objM2355M2 = AbstractC0878d0.m2355M(coroutineContextM21366c3, c6803g2, c13001d);
                if (objM2355M2 != enumC9174a) {
                    return objM2355M2;
                }
            } else {
                c13001d.f48070Z = 2;
                Object objInvoke = function2.invoke(c12998b2, c13001d);
                if (objInvoke != enumC9174a) {
                    return objInvoke;
                }
            }
        }
        return enumC9174a;
        try {
            throw th2;
        } catch (Throwable th7) {
            try {
                C12998b0 c12998b4 = (C12998b0) c6415t.f28155a;
                if (c12998b4 == null) {
                    throw th7;
                }
                if (!c12998b4.f48060e) {
                    c12998b4.f48060e = true;
                    if (c12998b4.f48057b.f48082a.inTransaction()) {
                        AbstractC10184l7.m19463a("ROLLBACK TRANSACTION", c12998b4.f48057b);
                    }
                }
                C13004g c13004g5 = c12998b4.f48057b;
                c13004g5.f48084c = null;
                c13004g5.f48085d = null;
                c13017t.m22529e(c13004g5);
                throw th7;
            } catch (Throwable th8) {
                AbstractC11229oe.m20518a(th2, th8);
                throw th7;
            }
        }
    }

    public C13002e(final C0080h c0080h, final String fileName, int i11) {
        long jM22071f;
        AbstractC6405j.m14278f(fileName, "fileName");
        this.f48076c = new C9781v();
        this.f48077d = new ThreadLocal();
        int i12 = C12896a.f47662d;
        EnumC12898c unit = EnumC12898c.SECONDS;
        AbstractC6405j.m14278f(unit, "unit");
        if (unit.compareTo(unit) <= 0) {
            jM22071f = AbstractC12543ne.m22069d(AbstractC12561oe.m22085b(30, unit, EnumC12898c.NANOSECONDS));
        } else {
            jM22071f = AbstractC12543ne.m22071f(30, unit);
        }
        this.f48079f = jM22071f;
        this.f48080s = 2;
        if (i11 > 0) {
            final int i13 = 0;
            this.f48074a = new C13017t(i11, new Function0() { // from class: z5.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i13) {
                        case 0:
                            SQLiteConnection sQLiteConnectionMo276j = c0080h.mo276j(fileName);
                            AbstractC10184l7.m19463a("PRAGMA query_only = 1", sQLiteConnectionMo276j);
                            return sQLiteConnectionMo276j;
                        default:
                            return c0080h.mo276j(fileName);
                    }
                }
            });
            final int i14 = 1;
            this.f48075b = new C13017t(1, new Function0() { // from class: z5.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i14) {
                        case 0:
                            SQLiteConnection sQLiteConnectionMo276j = c0080h.mo276j(fileName);
                            AbstractC10184l7.m19463a("PRAGMA query_only = 1", sQLiteConnectionMo276j);
                            return sQLiteConnectionMo276j;
                        default:
                            return c0080h.mo276j(fileName);
                    }
                }
            });
            return;
        }
        throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
    }
}
