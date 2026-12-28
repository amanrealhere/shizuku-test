package p106dy;

import ec.C4223b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import kotlinx.coroutines.channels.Channel;
import ky.C6461e;
import ky.EnumC6465i;
import ky.InterfaceC6462f;
import mu.AbstractC7333p;
import p021ay.AbstractC0878d0;
import p021ay.C0904m;
import p021ay.InterfaceC0898k;
import p021ay.InterfaceC0945z1;
import p160fy.C4927q;
import p203hy.AbstractC5516a;
import p203hy.AbstractC5517b;
import p203hy.AbstractC5532q;
import p203hy.AbstractC5533r;
import p271kx.C6455o;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import p566xx.AbstractC12165o;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dy.j */
/* JADX INFO: loaded from: classes2.dex */
public class C4061j implements Channel {
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a */
    public final int f20931a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicLongFieldUpdater f20925b = AtomicLongFieldUpdater.newUpdater(C4061j.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicLongFieldUpdater f20926c = AtomicLongFieldUpdater.newUpdater(C4061j.class, "receivers$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f20927d = AtomicLongFieldUpdater.newUpdater(C4061j.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicLongFieldUpdater f20928e = AtomicLongFieldUpdater.newUpdater(C4061j.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20929f = AtomicReferenceFieldUpdater.newUpdater(C4061j.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20930s = AtomicReferenceFieldUpdater.newUpdater(C4061j.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20922H = AtomicReferenceFieldUpdater.newUpdater(C4061j.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: L */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20923L = AtomicReferenceFieldUpdater.newUpdater(C4061j.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: M */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20924M = AtomicReferenceFieldUpdater.newUpdater(C4061j.class, Object.class, "closeHandler$volatile");

    public C4061j(int i11) {
        this.f20931a = i11;
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        C4069r c4069r = AbstractC4063l.f20933a;
        this.bufferEnd$volatile = i11 != 0 ? i11 != Integer.MAX_VALUE ? i11 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f20927d.get(this);
        C4069r c4069r2 = new C4069r(0L, null, this, 3);
        this.sendSegment$volatile = c4069r2;
        this.receiveSegment$volatile = c4069r2;
        if (m11506z()) {
            c4069r2 = AbstractC4063l.f20933a;
            AbstractC6405j.m14276d(c4069r2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = c4069r2;
        this._closeCause$volatile = AbstractC4063l.f20951s;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: D */
    public static Object m11477D(C4061j c4061j, AbstractC9529c abstractC9529c) {
        C4059h c4059h;
        C4069r c4069r;
        if (abstractC9529c instanceof C4059h) {
            c4059h = (C4059h) abstractC9529c;
            int i11 = c4059h.f20918s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4059h.f20918s = i11 - Integer.MIN_VALUE;
            } else {
                c4059h = new C4059h(c4061j, abstractC9529c);
            }
        } else {
            c4059h = new C4059h(c4061j, abstractC9529c);
        }
        C4059h c4059h2 = c4059h;
        Object obj = c4059h2.f20916e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4059h2.f20918s;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return ((C4068q) obj).f20957a;
        }
        AbstractC11267qe.m20542b(obj);
        C4069r c4069r2 = (C4069r) f20930s.get(c4061j);
        while (!c4061j.m11503w()) {
            long andIncrement = f20926c.getAndIncrement(c4061j);
            long j11 = AbstractC4063l.f20934b;
            long j12 = andIncrement / j11;
            int i13 = (int) (andIncrement % j11);
            if (c4069r2.f25396c != j12) {
                C4069r c4069rM11497p = c4061j.m11497p(j12, c4069r2);
                if (c4069rM11497p == null) {
                    continue;
                } else {
                    c4069r = c4069rM11497p;
                }
            } else {
                c4069r = c4069r2;
            }
            C4061j c4061j2 = c4061j;
            Object objM11489I = c4061j2.m11489I(c4069r, i13, andIncrement, null);
            if (objM11489I == AbstractC4063l.f20945m) {
                throw new IllegalStateException("unexpected");
            }
            if (objM11489I != AbstractC4063l.f20947o) {
                if (objM11489I != AbstractC4063l.f20946n) {
                    c4069r.m13055b();
                    return objM11489I;
                }
                c4059h2.f20918s = 1;
                Object objM11485E = c4061j2.m11485E(c4069r, i13, andIncrement, c4059h2);
                return objM11485E == enumC9174a ? enumC9174a : objM11485E;
            }
            if (andIncrement < c4061j2.m11501t()) {
                c4069r.m13055b();
            }
            c4061j = c4061j2;
            c4069r2 = c4069r;
        }
        return new C4066o(c4061j.m11498q());
    }

    /* JADX INFO: renamed from: a */
    public static final C4069r m11478a(C4061j c4061j, long j11, C4069r c4069r) {
        Object objM13044b;
        C4061j c4061j2;
        C4069r c4069r2 = AbstractC4063l.f20933a;
        C4062k c4062k = C4062k.f20932a;
        loop0: while (true) {
            objM13044b = AbstractC5516a.m13044b(c4069r, j11, c4062k);
            if (!AbstractC5516a.m13047e(objM13044b)) {
                AbstractC5532q abstractC5532qM13045c = AbstractC5516a.m13045c(objM13044b);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f20929f;
                    AbstractC5532q abstractC5532q = (AbstractC5532q) atomicReferenceFieldUpdater.get(c4061j);
                    if (abstractC5532q.f25396c >= abstractC5532qM13045c.f25396c) {
                        break loop0;
                    }
                    if (!abstractC5532qM13045c.m13078j()) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater.compareAndSet(c4061j, abstractC5532q, abstractC5532qM13045c)) {
                        if (!abstractC5532q.m13076f()) {
                            break loop0;
                        }
                        abstractC5532q.m13058e();
                        break loop0;
                    }
                    if (abstractC5532qM13045c.m13076f()) {
                        abstractC5532qM13045c.m13058e();
                    }
                }
            } else {
                break;
            }
        }
        boolean zM13047e = AbstractC5516a.m13047e(objM13044b);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f20926c;
        if (zM13047e) {
            c4061j.m11504x();
            if (c4069r.f25396c * ((long) AbstractC4063l.f20934b) < atomicLongFieldUpdater.get(c4061j)) {
                c4069r.m13055b();
                return null;
            }
        } else {
            C4069r c4069r3 = (C4069r) AbstractC5516a.m13045c(objM13044b);
            long j12 = c4069r3.f25396c;
            if (j12 <= j11) {
                return c4069r3;
            }
            long j13 = ((long) AbstractC4063l.f20934b) * j12;
            while (true) {
                long j14 = f20925b.get(c4061j);
                long j15 = 1152921504606846975L & j14;
                if (j15 >= j13) {
                    c4061j2 = c4061j;
                    break;
                }
                c4061j2 = c4061j;
                if (f20925b.compareAndSet(c4061j2, j14, (((long) ((int) (j14 >> 60))) << 60) + j15)) {
                    break;
                }
                c4061j = c4061j2;
            }
            if (j12 * ((long) AbstractC4063l.f20934b) < atomicLongFieldUpdater.get(c4061j2)) {
                c4069r3.m13055b();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final void m11479d(C4061j c4061j, Object obj, C0904m c0904m) {
        c0904m.resumeWith(AbstractC11267qe.m20541a(c4061j.m11500s()));
    }

    /* JADX INFO: renamed from: h */
    public static final int m11480h(C4061j c4061j, C4069r c4069r, int i11, Object obj, long j11, Object obj2, boolean z9) {
        c4069r.m11516n(i11, obj);
        if (z9) {
            return c4061j.m11490J(c4069r, i11, obj, j11, obj2, z9);
        }
        Object objM11514l = c4069r.m11514l(i11);
        if (objM11514l == null) {
            if (c4061j.m11492j(j11)) {
                if (c4069r.m11513k(i11, null, AbstractC4063l.f20936d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (c4069r.m11513k(i11, null, obj2)) {
                    return 2;
                }
            }
        } else if (objM11514l instanceof InterfaceC0945z1) {
            c4069r.m11516n(i11, null);
            if (c4061j.m11487G(objM11514l, obj)) {
                c4069r.m11517o(i11, AbstractC4063l.f20941i);
                return 0;
            }
            C4223b c4223b = AbstractC4063l.f20943k;
            if (c4069r.f20959f.getAndSet((i11 * 2) + 1, c4223b) == c4223b) {
                return 5;
            }
            c4069r.m11515m(i11, true);
            return 5;
        }
        return c4061j.m11490J(c4069r, i11, obj, j11, obj2, z9);
    }

    /* JADX INFO: renamed from: u */
    public static void m11481u(C4061j c4061j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f20928e;
        if ((atomicLongFieldUpdater.addAndGet(c4061j, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(c4061j) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m11482A(long j11, C4069r c4069r) {
        C4069r c4069r2;
        C4069r c4069r3;
        while (c4069r.f25396c < j11 && (c4069r3 = (C4069r) c4069r.m13056c()) != null) {
            c4069r = c4069r3;
        }
        while (true) {
            if (!c4069r.mo13057d() || (c4069r2 = (C4069r) c4069r.m13056c()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f20922H;
                    AbstractC5532q abstractC5532q = (AbstractC5532q) atomicReferenceFieldUpdater.get(this);
                    if (abstractC5532q.f25396c >= c4069r.f25396c) {
                        return;
                    }
                    if (!c4069r.m13078j()) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC5532q, c4069r)) {
                        if (abstractC5532q.m13076f()) {
                            abstractC5532q.m13058e();
                            return;
                        }
                        return;
                    } else if (c4069r.m13076f()) {
                        c4069r.m13058e();
                    }
                }
            } else {
                c4069r = c4069r2;
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final Object m11483B(Object obj, Continuation continuation) {
        C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(continuation));
        c0904m.m2459p();
        c0904m.resumeWith(AbstractC11267qe.m20541a(m11500s()));
        Object objM2458o = c0904m.m2458o();
        return objM2458o == EnumC9174a.COROUTINE_SUSPENDED ? objM2458o : Unit.f28134a;
    }

    /* JADX INFO: renamed from: C */
    public final Object m11484C(AbstractC9529c abstractC9529c) throws Throwable {
        C4069r c4069r;
        Throwable th2;
        C4069r c4069r2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f20930s;
        C4069r c4069r3 = (C4069r) atomicReferenceFieldUpdater.get(this);
        while (!this.m11503w()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f20926c;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j11 = AbstractC4063l.f20934b;
            long j12 = andIncrement / j11;
            int i11 = (int) (andIncrement % j11);
            if (c4069r3.f25396c != j12) {
                C4069r c4069rM11497p = this.m11497p(j12, c4069r3);
                if (c4069rM11497p == null) {
                    continue;
                } else {
                    c4069r = c4069rM11497p;
                }
            } else {
                c4069r = c4069r3;
            }
            C4061j c4061j = this;
            Object objM11489I = c4061j.m11489I(c4069r, i11, andIncrement, null);
            C4223b c4223b = AbstractC4063l.f20945m;
            if (objM11489I == c4223b) {
                throw new IllegalStateException("unexpected");
            }
            C4223b c4223b2 = AbstractC4063l.f20947o;
            if (objM11489I == c4223b2) {
                if (andIncrement < c4061j.m11501t()) {
                    c4069r.m13055b();
                }
                this = c4061j;
                c4069r3 = c4069r;
            } else {
                if (objM11489I != AbstractC4063l.f20946n) {
                    c4069r.m13055b();
                    return objM11489I;
                }
                C0904m c0904mM2380v = AbstractC0878d0.m2380v(AbstractC11698d8.m20977b(abstractC9529c));
                try {
                    Object objM11489I2 = c4061j.m11489I(c4069r, i11, andIncrement, c0904mM2380v);
                    if (objM11489I2 != c4223b) {
                        if (objM11489I2 == c4223b2) {
                            if (andIncrement < c4061j.m11501t()) {
                                c4069r.m13055b();
                            }
                            C4069r c4069r4 = (C4069r) atomicReferenceFieldUpdater.get(c4061j);
                            while (true) {
                                if (c4061j.m11503w()) {
                                    c0904mM2380v.resumeWith(AbstractC11267qe.m20541a(c4061j.m11499r()));
                                    break;
                                }
                                C0904m c0904m = c0904mM2380v;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(c4061j);
                                    long j13 = AbstractC4063l.f20934b;
                                    long j14 = andIncrement2 / j13;
                                    int i12 = (int) (andIncrement2 % j13);
                                    if (c4069r4.f25396c != j14) {
                                        try {
                                            C4069r c4069rM11497p2 = c4061j.m11497p(j14, c4069r4);
                                            if (c4069rM11497p2 == null) {
                                                c0904mM2380v = c0904m;
                                            } else {
                                                c4069r2 = c4069rM11497p2;
                                            }
                                        } catch (Throwable th3) {
                                            th2 = th3;
                                            c0904mM2380v = c0904m;
                                            c0904mM2380v.m2448A();
                                            throw th2;
                                        }
                                    } else {
                                        c4069r2 = c4069r4;
                                    }
                                    C4061j c4061j2 = c4061j;
                                    objM11489I2 = c4061j2.m11489I(c4069r2, i12, andIncrement2, c0904m);
                                    c4061j = c4061j2;
                                    C4069r c4069r5 = c4069r2;
                                    c0904mM2380v = c0904m;
                                    if (objM11489I2 == AbstractC4063l.f20945m) {
                                        c0904mM2380v.mo2452b(c4069r5, i12);
                                        break;
                                    }
                                    if (objM11489I2 == AbstractC4063l.f20947o) {
                                        if (andIncrement2 < c4061j.m11501t()) {
                                            c4069r5.m13055b();
                                        }
                                        c4069r4 = c4069r5;
                                    } else {
                                        if (objM11489I2 == AbstractC4063l.f20946n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c4069r5.m13055b();
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    c0904mM2380v = c0904m;
                                    th2 = th;
                                    c0904mM2380v.m2448A();
                                    throw th2;
                                }
                            }
                        } else {
                            c4069r.m13055b();
                        }
                        c0904mM2380v.mo2442v(objM11489I2, null);
                        break;
                    }
                    c0904mM2380v.mo2452b(c4069r, i11);
                    Object objM2458o = c0904mM2380v.m2458o();
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    return objM2458o;
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        }
        Throwable thM11499r = this.m11499r();
        int i13 = AbstractC5533r.f25397a;
        throw thM11499r;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: E */
    public final Object m11485E(C4069r c4069r, int i11, long j11, AbstractC9529c abstractC9529c) {
        C4060i c4060i;
        C4068q c4068q;
        C4069r c4069r2;
        if (abstractC9529c instanceof C4060i) {
            c4060i = (C4060i) abstractC9529c;
            int i12 = c4060i.f20921s;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c4060i.f20921s = i12 - Integer.MIN_VALUE;
            } else {
                c4060i = new C4060i(this, abstractC9529c);
            }
        } else {
            c4060i = new C4060i(this, abstractC9529c);
        }
        Object objM2458o = c4060i.f20919e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c4060i.f20921s;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(objM2458o);
            c4060i.f20921s = 1;
            C0904m c0904mM2380v = AbstractC0878d0.m2380v(AbstractC11698d8.m20977b(c4060i));
            try {
                C4049a0 c4049a0 = new C4049a0(c0904mM2380v);
                Object objM11489I = m11489I(c4069r, i11, j11, c4049a0);
                if (objM11489I != AbstractC4063l.f20945m) {
                    if (objM11489I == AbstractC4063l.f20947o) {
                        if (j11 < m11501t()) {
                            c4069r.m13055b();
                        }
                        C4069r c4069r3 = (C4069r) f20930s.get(this);
                        while (true) {
                            if (m11503w()) {
                                c0904mM2380v.resumeWith(new C4068q(new C4066o(m11498q())));
                                break;
                            }
                            long andIncrement = f20926c.getAndIncrement(this);
                            long j12 = AbstractC4063l.f20934b;
                            long j13 = andIncrement / j12;
                            int i14 = (int) (andIncrement % j12);
                            if (c4069r3.f25396c != j13) {
                                C4069r c4069rM11497p = m11497p(j13, c4069r3);
                                if (c4069rM11497p != null) {
                                    c4069r2 = c4069rM11497p;
                                }
                            } else {
                                c4069r2 = c4069r3;
                            }
                            Object objM11489I2 = m11489I(c4069r2, i14, andIncrement, c4049a0);
                            C4069r c4069r4 = c4069r2;
                            if (objM11489I2 == AbstractC4063l.f20945m) {
                                c4049a0.mo2452b(c4069r4, i14);
                                break;
                            }
                            if (objM11489I2 == AbstractC4063l.f20947o) {
                                if (andIncrement < m11501t()) {
                                    c4069r4.m13055b();
                                }
                                c4069r3 = c4069r4;
                            } else {
                                if (objM11489I2 == AbstractC4063l.f20946n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                c4069r4.m13055b();
                                c4068q = new C4068q(objM11489I2);
                            }
                        }
                    } else {
                        c4069r.m13055b();
                        c4068q = new C4068q(objM11489I);
                    }
                    c0904mM2380v.mo2442v(c4068q, null);
                    break;
                }
                c4049a0.mo2452b(c4069r, i11);
                objM2458o = c0904mM2380v.m2458o();
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                if (objM2458o == enumC9174a) {
                    return enumC9174a;
                }
            } catch (Throwable th2) {
                c0904mM2380v.m2448A();
                throw th2;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM2458o);
        }
        return ((C4068q) objM2458o).f20957a;
    }

    /* JADX INFO: renamed from: F */
    public final void m11486F(InterfaceC0945z1 interfaceC0945z1, boolean z9) {
        if (interfaceC0945z1 instanceof InterfaceC0898k) {
            ((Continuation) interfaceC0945z1).resumeWith(AbstractC11267qe.m20541a(z9 ? m11499r() : m11500s()));
            return;
        }
        if (interfaceC0945z1 instanceof C4049a0) {
            ((C4049a0) interfaceC0945z1).f20909a.resumeWith(new C4068q(new C4066o(m11498q())));
            return;
        }
        if (!(interfaceC0945z1 instanceof C4056e)) {
            if (interfaceC0945z1 instanceof InterfaceC6462f) {
                ((C6461e) ((InterfaceC6462f) interfaceC0945z1)).m14372g(this, AbstractC4063l.f20944l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + interfaceC0945z1).toString());
            }
        }
        C4056e c4056e = (C4056e) interfaceC0945z1;
        C0904m c0904m = c4056e.f20912b;
        AbstractC6405j.m14275c(c0904m);
        c4056e.f20912b = null;
        c4056e.f20911a = AbstractC4063l.f20944l;
        Throwable thM11498q = c4056e.f20913c.m11498q();
        if (thM11498q == null) {
            c0904m.resumeWith(Boolean.FALSE);
        } else {
            c0904m.resumeWith(AbstractC11267qe.m20541a(thM11498q));
        }
    }

    /* JADX INFO: renamed from: G */
    public final boolean m11487G(Object obj, Object obj2) {
        if (obj instanceof InterfaceC6462f) {
            return ((C6461e) ((InterfaceC6462f) obj)).m14372g(this, obj2) == 0;
        }
        if (obj instanceof C4049a0) {
            return AbstractC4063l.m11507a(((C4049a0) obj).f20909a, new C4068q(obj2), null);
        }
        if (!(obj instanceof C4056e)) {
            if (obj instanceof InterfaceC0898k) {
                return AbstractC4063l.m11507a((InterfaceC0898k) obj, obj2, null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        C4056e c4056e = (C4056e) obj;
        C0904m c0904m = c4056e.f20912b;
        AbstractC6405j.m14275c(c0904m);
        c4056e.f20912b = null;
        c4056e.f20911a = obj2;
        Boolean bool = Boolean.TRUE;
        c4056e.f20913c.getClass();
        return AbstractC4063l.m11507a(c0904m, bool, null);
    }

    /* JADX INFO: renamed from: H */
    public final boolean m11488H(Object obj, C4069r c4069r, int i11) {
        EnumC6465i enumC6465i;
        boolean z9 = obj instanceof InterfaceC0898k;
        Unit unit = Unit.f28134a;
        if (z9) {
            return AbstractC4063l.m11507a((InterfaceC0898k) obj, unit, null);
        }
        if (!(obj instanceof InterfaceC6462f)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        int iM14372g = ((C6461e) obj).m14372g(this, unit);
        if (iM14372g == 0) {
            enumC6465i = EnumC6465i.SUCCESSFUL;
        } else if (iM14372g == 1) {
            enumC6465i = EnumC6465i.REREGISTER;
        } else if (iM14372g == 2) {
            enumC6465i = EnumC6465i.CANCELLED;
        } else {
            if (iM14372g != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + iM14372g).toString());
            }
            enumC6465i = EnumC6465i.ALREADY_SELECTED;
        }
        if (enumC6465i == EnumC6465i.REREGISTER) {
            c4069r.m11516n(i11, null);
        }
        return enumC6465i == EnumC6465i.SUCCESSFUL;
    }

    /* JADX INFO: renamed from: I */
    public final Object m11489I(C4069r c4069r, int i11, long j11, Object obj) {
        Object objM11514l = c4069r.m11514l(i11);
        AtomicReferenceArray atomicReferenceArray = c4069r.f20959f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f20925b;
        if (objM11514l == null) {
            if (j11 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return AbstractC4063l.f20946n;
                }
                if (c4069r.m11513k(i11, objM11514l, obj)) {
                    m11496o();
                    return AbstractC4063l.f20945m;
                }
            }
        } else if (objM11514l == AbstractC4063l.f20936d && c4069r.m11513k(i11, objM11514l, AbstractC4063l.f20941i)) {
            m11496o();
            Object obj2 = atomicReferenceArray.get(i11 * 2);
            c4069r.m11516n(i11, null);
            return obj2;
        }
        while (true) {
            Object objM11514l2 = c4069r.m11514l(i11);
            if (objM11514l2 == null || objM11514l2 == AbstractC4063l.f20937e) {
                if (j11 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (c4069r.m11513k(i11, objM11514l2, AbstractC4063l.f20940h)) {
                        m11496o();
                        return AbstractC4063l.f20947o;
                    }
                } else {
                    if (obj == null) {
                        return AbstractC4063l.f20946n;
                    }
                    if (c4069r.m11513k(i11, objM11514l2, obj)) {
                        m11496o();
                        return AbstractC4063l.f20945m;
                    }
                }
            } else {
                if (objM11514l2 != AbstractC4063l.f20936d) {
                    C4223b c4223b = AbstractC4063l.f20942j;
                    if (objM11514l2 != c4223b && objM11514l2 != AbstractC4063l.f20940h) {
                        if (objM11514l2 == AbstractC4063l.f20944l) {
                            m11496o();
                            return AbstractC4063l.f20947o;
                        }
                        if (objM11514l2 != AbstractC4063l.f20939g && c4069r.m11513k(i11, objM11514l2, AbstractC4063l.f20938f)) {
                            boolean z9 = objM11514l2 instanceof C4055d0;
                            if (z9) {
                                objM11514l2 = ((C4055d0) objM11514l2).f20910a;
                            }
                            if (m11488H(objM11514l2, c4069r, i11)) {
                                c4069r.m11517o(i11, AbstractC4063l.f20941i);
                                m11496o();
                                Object obj3 = atomicReferenceArray.get(i11 * 2);
                                c4069r.m11516n(i11, null);
                                return obj3;
                            }
                            c4069r.m11517o(i11, c4223b);
                            c4069r.m13077i();
                            if (z9) {
                                m11496o();
                            }
                            return AbstractC4063l.f20947o;
                        }
                    }
                    return AbstractC4063l.f20947o;
                }
                if (c4069r.m11513k(i11, objM11514l2, AbstractC4063l.f20941i)) {
                    m11496o();
                    Object obj4 = atomicReferenceArray.get(i11 * 2);
                    c4069r.m11516n(i11, null);
                    return obj4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final int m11490J(C4069r c4069r, int i11, Object obj, long j11, Object obj2, boolean z9) {
        while (true) {
            Object objM11514l = c4069r.m11514l(i11);
            if (objM11514l == null) {
                if (!m11492j(j11) || z9) {
                    if (z9) {
                        if (c4069r.m11513k(i11, null, AbstractC4063l.f20942j)) {
                            c4069r.m13077i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (c4069r.m11513k(i11, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (c4069r.m11513k(i11, null, AbstractC4063l.f20936d)) {
                    break;
                }
            } else {
                if (objM11514l != AbstractC4063l.f20937e) {
                    C4223b c4223b = AbstractC4063l.f20943k;
                    if (objM11514l == c4223b) {
                        c4069r.m11516n(i11, null);
                        return 5;
                    }
                    if (objM11514l == AbstractC4063l.f20940h) {
                        c4069r.m11516n(i11, null);
                        return 5;
                    }
                    if (objM11514l == AbstractC4063l.f20944l) {
                        c4069r.m11516n(i11, null);
                        m11504x();
                        return 4;
                    }
                    c4069r.m11516n(i11, null);
                    if (objM11514l instanceof C4055d0) {
                        objM11514l = ((C4055d0) objM11514l).f20910a;
                    }
                    if (m11487G(objM11514l, obj)) {
                        c4069r.m11517o(i11, AbstractC4063l.f20941i);
                        return 0;
                    }
                    if (c4069r.f20959f.getAndSet((i11 * 2) + 1, c4223b) != c4223b) {
                        c4069r.m11515m(i11, true);
                    }
                    return 5;
                }
                if (c4069r.m11513k(i11, objM11514l, AbstractC4063l.f20936d)) {
                    break;
                }
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: K */
    public final void m11491K(long j11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        C4061j c4061j = this;
        if (c4061j.m11506z()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = f20927d;
            if (atomicLongFieldUpdater.get(c4061j) > j11) {
                break;
            } else {
                c4061j = this;
            }
        }
        int i11 = AbstractC4063l.f20935c;
        int i12 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f20928e;
            if (i12 < i11) {
                long j12 = atomicLongFieldUpdater.get(c4061j);
                if (j12 == (4611686018427387903L & atomicLongFieldUpdater2.get(c4061j)) && j12 == atomicLongFieldUpdater.get(c4061j)) {
                    return;
                } else {
                    i12++;
                }
            } else {
                while (true) {
                    long j13 = atomicLongFieldUpdater2.get(c4061j);
                    if (atomicLongFieldUpdater2.compareAndSet(c4061j, j13, (j13 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        c4061j = this;
                    }
                }
                while (true) {
                    long j14 = atomicLongFieldUpdater.get(c4061j);
                    long j15 = atomicLongFieldUpdater2.get(c4061j);
                    long j16 = j15 & 4611686018427387903L;
                    boolean z9 = (j15 & 4611686018427387904L) != 0;
                    if (j14 == j16 && j14 == atomicLongFieldUpdater.get(c4061j)) {
                        break;
                    }
                    if (z9) {
                        c4061j = this;
                    } else {
                        c4061j = this;
                        atomicLongFieldUpdater2.compareAndSet(c4061j, j15, 4611686018427387904L + j16);
                    }
                }
                while (true) {
                    long j17 = atomicLongFieldUpdater2.get(c4061j);
                    if (atomicLongFieldUpdater2.compareAndSet(c4061j, j17, j17 & 4611686018427387903L)) {
                        return;
                    } else {
                        c4061j = this;
                    }
                }
            }
        }
    }

    @Override // p106dy.InterfaceC4053c0
    /* JADX INFO: renamed from: b */
    public final boolean mo11472b(Throwable th2) {
        return m11493l(th2, false);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x007d A[SYNTHETIC] */
    @Override // p106dy.InterfaceC4053c0
    /* JADX INFO: renamed from: c */
    public Object mo11473c(Object obj) {
        int iM11480h;
        Unit unit;
        InterfaceC0945z1 interfaceC0945z1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f20925b;
        long j11 = atomicLongFieldUpdater.get(this);
        boolean z9 = false;
        long j12 = 1152921504606846975L;
        boolean z11 = m11502v(j11, false) ? false : !m11492j(j11 & 1152921504606846975L);
        C4067p c4067p = C4068q.f20956b;
        if (z11) {
            return c4067p;
        }
        Object obj2 = AbstractC4063l.f20942j;
        C4069r c4069r = (C4069r) f20929f.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j13 = andIncrement & j12;
            boolean zM11502v = m11502v(andIncrement, z9);
            int i11 = AbstractC4063l.f20934b;
            long j14 = i11;
            long j15 = j13 / j14;
            int i12 = (int) (j13 % j14);
            if (c4069r.f25396c == j15) {
                iM11480h = m11480h(this, c4069r, i12, obj, j13, obj2, zM11502v);
                unit = Unit.f28134a;
                if (iM11480h != 0) {
                    c4069r.m13055b();
                    return unit;
                }
                if (iM11480h != 1) {
                    return unit;
                }
                if (iM11480h != 2) {
                    if (zM11502v) {
                        c4069r.m13077i();
                        return new C4066o(m11500s());
                    }
                    if (obj2 instanceof InterfaceC0945z1) {
                        interfaceC0945z1 = (InterfaceC0945z1) obj2;
                    } else {
                        interfaceC0945z1 = null;
                    }
                    if (interfaceC0945z1 != null) {
                        interfaceC0945z1.mo2452b(c4069r, i12 + i11);
                    }
                    c4069r.m13077i();
                    return c4067p;
                }
                if (iM11480h != 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iM11480h != 4) {
                    if (j13 < f20926c.get(this)) {
                        c4069r.m13055b();
                    }
                    return new C4066o(m11500s());
                }
                if (iM11480h == 5) {
                    c4069r.m13055b();
                }
                z9 = false;
            } else {
                C4069r c4069rM11478a = m11478a(this, j15, c4069r);
                if (c4069rM11478a != null) {
                    c4069r = c4069rM11478a;
                    iM11480h = m11480h(this, c4069r, i12, obj, j13, obj2, zM11502v);
                    unit = Unit.f28134a;
                    if (iM11480h != 0) {
                        c4069r.m13055b();
                        return unit;
                    }
                    if (iM11480h != 1) {
                        return unit;
                    }
                    if (iM11480h != 2) {
                        if (zM11502v) {
                            c4069r.m13077i();
                            return new C4066o(m11500s());
                        }
                        if (obj2 instanceof InterfaceC0945z1) {
                            interfaceC0945z1 = (InterfaceC0945z1) obj2;
                        } else {
                            interfaceC0945z1 = null;
                        }
                        if (interfaceC0945z1 != null) {
                            interfaceC0945z1.mo2452b(c4069r, i12 + i11);
                        }
                        c4069r.m13077i();
                        return c4067p;
                    }
                    if (iM11480h != 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iM11480h != 4) {
                        if (j13 < f20926c.get(this)) {
                            c4069r.m13055b();
                        }
                        return new C4066o(m11500s());
                    }
                    if (iM11480h == 5) {
                        c4069r.m13055b();
                    }
                    z9 = false;
                } else {
                    if (zM11502v) {
                        return new C4066o(m11500s());
                    }
                    z9 = false;
                }
            }
            j12 = 1152921504606846975L;
        }
    }

    @Override // p106dy.InterfaceC4051b0
    /* JADX INFO: renamed from: e */
    public final void mo11468e(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        m11493l(cancellationException, true);
    }

    @Override // p106dy.InterfaceC4051b0
    /* JADX INFO: renamed from: f */
    public final C6455o mo11469f() {
        AbstractC6419x.m14300e(3, C4057f.f20914a);
        AbstractC6419x.m14300e(3, C4058g.f20915a);
        return new C6455o(this, (AbstractC4054d) null);
    }

    @Override // p106dy.InterfaceC4051b0
    /* JADX INFO: renamed from: g */
    public final Object mo11470g(C4927q c4927q) {
        return m11477D(this, c4927q);
    }

    @Override // p106dy.InterfaceC4051b0
    /* JADX INFO: renamed from: i */
    public final Object mo11471i() {
        C4069r c4069r;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f20926c;
        long j11 = atomicLongFieldUpdater.get(this);
        long j12 = f20925b.get(this);
        if (m11502v(j12, true)) {
            return new C4066o(m11498q());
        }
        long j13 = j12 & 1152921504606846975L;
        C4067p c4067p = C4068q.f20956b;
        if (j11 >= j13) {
            return c4067p;
        }
        Object obj = AbstractC4063l.f20943k;
        C4069r c4069r2 = (C4069r) f20930s.get(this);
        while (!this.m11503w()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j14 = AbstractC4063l.f20934b;
            long j15 = andIncrement / j14;
            int i11 = (int) (andIncrement % j14);
            if (c4069r2.f25396c != j15) {
                C4069r c4069rM11497p = this.m11497p(j15, c4069r2);
                if (c4069rM11497p == null) {
                    continue;
                } else {
                    c4069r = c4069rM11497p;
                }
            } else {
                c4069r = c4069r2;
            }
            C4061j c4061j = this;
            Object objM11489I = c4061j.m11489I(c4069r, i11, andIncrement, obj);
            c4069r2 = c4069r;
            if (objM11489I == AbstractC4063l.f20945m) {
                InterfaceC0945z1 interfaceC0945z1 = obj instanceof InterfaceC0945z1 ? (InterfaceC0945z1) obj : null;
                if (interfaceC0945z1 != null) {
                    interfaceC0945z1.mo2452b(c4069r2, i11);
                }
                c4061j.m11491K(andIncrement);
                c4069r2.m13077i();
                return c4067p;
            }
            if (objM11489I != AbstractC4063l.f20947o) {
                if (objM11489I == AbstractC4063l.f20946n) {
                    throw new IllegalStateException("unexpected");
                }
                c4069r2.m13055b();
                return objM11489I;
            }
            if (andIncrement < c4061j.m11501t()) {
                c4069r2.m13055b();
            }
            this = c4061j;
        }
        return new C4066o(this.m11498q());
    }

    @Override // p106dy.InterfaceC4051b0
    public final C4056e iterator() {
        return new C4056e(this);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m11492j(long j11) {
        return j11 < f20927d.get(this) || j11 < f20926c.get(this) + ((long) this.f20931a);
    }

    /* JADX WARN: Code duplicated, block: B:85:0x014c  */
    /* JADX WARN: Code duplicated, block: B:87:0x014f A[RETURN] */
    @Override // p106dy.InterfaceC4053c0
    /* JADX INFO: renamed from: k */
    public Object mo11474k(Object obj, Continuation continuation) {
        Unit unit;
        Object objM2458o;
        EnumC9174a enumC9174a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f20929f;
        C4069r c4069r = (C4069r) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f20925b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j11 = andIncrement & 1152921504606846975L;
            boolean zM11502v = m11502v(andIncrement, false);
            int i11 = AbstractC4063l.f20934b;
            long j12 = i11;
            long j13 = j11 / j12;
            int i12 = (int) (j11 % j12);
            long j14 = c4069r.f25396c;
            unit = Unit.f28134a;
            if (j14 != j13) {
                C4069r c4069rM11478a = m11478a(this, j13, c4069r);
                if (c4069rM11478a != null) {
                    c4069r = c4069rM11478a;
                } else if (zM11502v) {
                    Object objM11483B = m11483B(obj, continuation);
                    if (objM11483B == EnumC9174a.COROUTINE_SUSPENDED) {
                        return objM11483B;
                    }
                }
            }
            int iM11480h = m11480h(this, c4069r, i12, obj, j11, null, zM11502v);
            if (iM11480h == 0) {
                c4069r.m13055b();
                return unit;
            }
            if (iM11480h != 1) {
                if (iM11480h == 2) {
                    if (!zM11502v) {
                        break;
                    }
                    c4069r.m13077i();
                    Object objM11483B2 = m11483B(obj, continuation);
                    if (objM11483B2 == EnumC9174a.COROUTINE_SUSPENDED) {
                        return objM11483B2;
                    }
                } else {
                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = f20926c;
                    if (iM11480h == 3) {
                        C0904m c0904mM2380v = AbstractC0878d0.m2380v(AbstractC11698d8.m20977b(continuation));
                        try {
                            int iM11480h2 = m11480h(this, c4069r, i12, obj, j11, c0904mM2380v, false);
                            if (iM11480h2 != 0) {
                                if (iM11480h2 != 1) {
                                    if (iM11480h2 != 2) {
                                        if (iM11480h2 != 4) {
                                            String str = "unexpected";
                                            if (iM11480h2 != 5) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            c4069r.m13055b();
                                            C4069r c4069r2 = (C4069r) atomicReferenceFieldUpdater.get(this);
                                            while (true) {
                                                long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                                long j15 = andIncrement2 & 1152921504606846975L;
                                                boolean zM11502v2 = m11502v(andIncrement2, false);
                                                int i13 = AbstractC4063l.f20934b;
                                                str = str;
                                                long j16 = i13;
                                                atomicLongFieldUpdater2 = atomicLongFieldUpdater2;
                                                long j17 = j15 / j16;
                                                int i14 = (int) (j15 % j16);
                                                if (c4069r2.f25396c != j17) {
                                                    C4069r c4069rM11478a2 = m11478a(this, j17, c4069r2);
                                                    if (c4069rM11478a2 != null) {
                                                        c4069r2 = c4069rM11478a2;
                                                    } else if (zM11502v2) {
                                                    }
                                                }
                                                int iM11480h3 = m11480h(this, c4069r2, i14, obj, j15, c0904mM2380v, zM11502v2);
                                                if (iM11480h3 == 0) {
                                                    c4069r2.m13055b();
                                                } else if (iM11480h3 != 1) {
                                                    if (iM11480h3 == 2) {
                                                        if (!zM11502v2) {
                                                            c0904mM2380v.mo2452b(c4069r2, i14 + i13);
                                                            break;
                                                        }
                                                        c4069r2.m13077i();
                                                    } else {
                                                        if (iM11480h3 == 3) {
                                                            throw new IllegalStateException(str);
                                                        }
                                                        if (iM11480h3 != 4) {
                                                            if (iM11480h3 == 5) {
                                                                c4069r2.m13055b();
                                                            }
                                                        } else if (j15 < atomicLongFieldUpdater2.get(this)) {
                                                            c4069r2.m13055b();
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (j11 < atomicLongFieldUpdater2.get(this)) {
                                            c4069r.m13055b();
                                        }
                                        m11479d(this, obj, c0904mM2380v);
                                        break;
                                    } else {
                                        c0904mM2380v.mo2452b(c4069r, i12 + i11);
                                    }
                                }
                                objM2458o = c0904mM2380v.m2458o();
                                enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                                if (objM2458o != enumC9174a) {
                                    objM2458o = unit;
                                }
                                if (objM2458o == enumC9174a) {
                                    return objM2458o;
                                }
                            } else {
                                c4069r.m13055b();
                            }
                            c0904mM2380v.resumeWith(unit);
                            objM2458o = c0904mM2380v.m2458o();
                            enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                            if (objM2458o != enumC9174a) {
                                objM2458o = unit;
                            }
                            if (objM2458o == enumC9174a) {
                                return objM2458o;
                            }
                        } catch (Throwable th2) {
                            c0904mM2380v.m2448A();
                            throw th2;
                        }
                    } else if (iM11480h == 4) {
                        if (j11 < atomicLongFieldUpdater2.get(this)) {
                            c4069r.m13055b();
                        }
                        Object objM11483B3 = m11483B(obj, continuation);
                        if (objM11483B3 == EnumC9174a.COROUTINE_SUSPENDED) {
                            return objM11483B3;
                        }
                    } else if (iM11480h == 5) {
                        c4069r.m13055b();
                    }
                }
            } else {
                break;
            }
        }
        return unit;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m11493l(Throwable th2, boolean z9) {
        C4061j c4061j;
        long j11;
        long j12;
        long j13;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        long j14;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f20925b;
        if (!z9) {
            c4061j = this;
            break;
        }
        while (true) {
            long j15 = atomicLongFieldUpdater.get(this);
            if (((int) (j15 >> 60)) != 0) {
                c4061j = this;
                break;
            }
            C4069r c4069r = AbstractC4063l.f20933a;
            c4061j = this;
            if (atomicLongFieldUpdater.compareAndSet(c4061j, j15, (j15 & 1152921504606846975L) + (((long) 1) << 60))) {
                break;
            }
            this = c4061j;
        }
        boolean zCompareAndSet = f20923L.compareAndSet(c4061j, AbstractC4063l.f20951s, th2);
        if (z9) {
            do {
                j14 = atomicLongFieldUpdater.get(c4061j);
            } while (!atomicLongFieldUpdater.compareAndSet(c4061j, j14, (j14 & 1152921504606846975L) + (((long) 3) << 60)));
        } else {
            do {
                j11 = atomicLongFieldUpdater.get(c4061j);
                int i11 = (int) (j11 >> 60);
                if (i11 == 0) {
                    j12 = j11 & 1152921504606846975L;
                    j13 = 2;
                } else {
                    if (i11 != 1) {
                        break;
                    }
                    j12 = j11 & 1152921504606846975L;
                    j13 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(c4061j, j11, (j13 << 60) + j12));
        }
        c4061j.m11504x();
        if (zCompareAndSet) {
            do {
                atomicReferenceFieldUpdater = f20924M;
                obj = atomicReferenceFieldUpdater.get(c4061j);
            } while (!atomicReferenceFieldUpdater.compareAndSet(c4061j, obj, obj == null ? AbstractC4063l.f20949q : AbstractC4063l.f20950r));
            if (obj != null) {
                AbstractC6419x.m14300e(1, obj);
                ((Function1) obj).invoke(c4061j.m11498q());
            }
        }
        return zCompareAndSet;
    }

    /* JADX INFO: renamed from: m */
    public final C4069r m11494m(long j11) {
        Object objM13048f;
        long j12;
        Object obj = f20922H.get(this);
        C4069r c4069r = (C4069r) f20929f.get(this);
        if (c4069r.f25396c > ((C4069r) obj).f25396c) {
            obj = c4069r;
        }
        C4069r c4069r2 = (C4069r) f20930s.get(this);
        if (c4069r2.f25396c > ((C4069r) obj).f25396c) {
            obj = c4069r2;
        }
        AbstractC5517b abstractC5517b = (AbstractC5517b) obj;
        while (true) {
            abstractC5517b.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC5517b.f25362a;
            Object obj2 = atomicReferenceFieldUpdater.get(abstractC5517b);
            C4223b c4223b = AbstractC5516a.f25355a;
            objM13048f = null;
            if (obj2 == c4223b) {
                break;
            }
            AbstractC5517b abstractC5517b2 = (AbstractC5517b) obj2;
            if (abstractC5517b2 == null) {
                if (atomicReferenceFieldUpdater.compareAndSet(abstractC5517b, null, c4223b)) {
                    break;
                }
            } else {
                abstractC5517b = abstractC5517b2;
            }
        }
        C4069r c4069r3 = (C4069r) abstractC5517b;
        if (mo11505y()) {
            C4069r c4069r4 = c4069r3;
            loop1: while (true) {
                int i11 = AbstractC4063l.f20934b - 1;
                while (true) {
                    if (-1 < i11) {
                        j12 = (c4069r4.f25396c * ((long) AbstractC4063l.f20934b)) + ((long) i11);
                        if (j12 >= f20926c.get(this)) {
                            while (true) {
                                Object objM11514l = c4069r4.m11514l(i11);
                                if (objM11514l != null && objM11514l != AbstractC4063l.f20937e) {
                                    if (objM11514l != AbstractC4063l.f20936d) {
                                        break;
                                    }
                                    break loop1;
                                }
                                if (c4069r4.m11513k(i11, objM11514l, AbstractC4063l.f20944l)) {
                                    c4069r4.m13077i();
                                    break;
                                }
                            }
                            i11--;
                        }
                    } else {
                        c4069r4 = (C4069r) ((AbstractC5517b) AbstractC5517b.f25363b.get(c4069r4));
                        if (c4069r4 == null) {
                        }
                    }
                    j12 = -1;
                    break;
                }
            }
            if (j12 != -1) {
                m11495n(j12);
            }
        }
        loop4: for (C4069r c4069r5 = c4069r3; c4069r5 != null; c4069r5 = (C4069r) ((AbstractC5517b) AbstractC5517b.f25363b.get(c4069r5))) {
            for (int i12 = AbstractC4063l.f20934b - 1; -1 < i12; i12--) {
                if ((c4069r5.f25396c * ((long) AbstractC4063l.f20934b)) + ((long) i12) < j11) {
                    break loop4;
                }
                while (true) {
                    Object objM11514l2 = c4069r5.m11514l(i12);
                    if (objM11514l2 != null && objM11514l2 != AbstractC4063l.f20937e) {
                        if (!(objM11514l2 instanceof C4055d0)) {
                            if (!(objM11514l2 instanceof InterfaceC0945z1)) {
                                break;
                            }
                            if (c4069r5.m11513k(i12, objM11514l2, AbstractC4063l.f20944l)) {
                                objM13048f = AbstractC5516a.m13048f(objM13048f, objM11514l2);
                                c4069r5.m11515m(i12, true);
                                break;
                            }
                        } else {
                            if (c4069r5.m11513k(i12, objM11514l2, AbstractC4063l.f20944l)) {
                                objM13048f = AbstractC5516a.m13048f(objM13048f, ((C4055d0) objM11514l2).f20910a);
                                c4069r5.m11515m(i12, true);
                                break;
                            }
                        }
                    } else {
                        if (c4069r5.m11513k(i12, objM11514l2, AbstractC4063l.f20944l)) {
                            c4069r5.m13077i();
                            break;
                        }
                    }
                }
            }
        }
        if (objM13048f != null) {
            if (!(objM13048f instanceof ArrayList)) {
                m11486F((InterfaceC0945z1) objM13048f, true);
                return c4069r3;
            }
            ArrayList arrayList = (ArrayList) objM13048f;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m11486F((InterfaceC0945z1) arrayList.get(size), true);
            }
        }
        return c4069r3;
    }

    /* JADX INFO: renamed from: n */
    public final void m11495n(long j11) {
        C4069r c4069r = (C4069r) f20930s.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f20926c;
            long j12 = atomicLongFieldUpdater.get(this);
            if (j11 < Math.max(((long) this.f20931a) + j12, f20927d.get(this))) {
                return;
            }
            this = this;
            if (atomicLongFieldUpdater.compareAndSet(this, j12, 1 + j12)) {
                long j13 = AbstractC4063l.f20934b;
                long j14 = j12 / j13;
                int i11 = (int) (j12 % j13);
                if (c4069r.f25396c != j14) {
                    C4069r c4069rM11497p = this.m11497p(j14, c4069r);
                    if (c4069rM11497p != null) {
                        c4069r = c4069rM11497p;
                    }
                }
                C4069r c4069r2 = c4069r;
                if (this.m11489I(c4069r2, i11, j12, null) != AbstractC4063l.f20947o || j12 < this.m11501t()) {
                    c4069r2.m13055b();
                }
                c4069r = c4069r2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m11496o() {
        Object objM13044b;
        if (m11506z()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f20922H;
        C4069r c4069r = (C4069r) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f20927d.getAndIncrement(this);
            long j11 = andIncrement / ((long) AbstractC4063l.f20934b);
            if (m11501t() <= andIncrement) {
                if (c4069r.f25396c < j11 && c4069r.m13056c() != null) {
                    m11482A(j11, c4069r);
                }
                m11481u(this);
                return;
            }
            if (c4069r.f25396c != j11) {
                C4062k c4062k = C4062k.f20932a;
                while (true) {
                    objM13044b = AbstractC5516a.m13044b(c4069r, j11, c4062k);
                    if (!AbstractC5516a.m13047e(objM13044b)) {
                        AbstractC5532q abstractC5532qM13045c = AbstractC5516a.m13045c(objM13044b);
                        while (true) {
                            AbstractC5532q abstractC5532q = (AbstractC5532q) atomicReferenceFieldUpdater.get(this);
                            if (abstractC5532q.f25396c >= abstractC5532qM13045c.f25396c) {
                                break;
                            }
                            if (!abstractC5532qM13045c.m13078j()) {
                                break;
                            }
                            if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC5532q, abstractC5532qM13045c)) {
                                if (!abstractC5532q.m13076f()) {
                                    break;
                                }
                                abstractC5532q.m13058e();
                                break;
                            } else if (abstractC5532qM13045c.m13076f()) {
                                abstractC5532qM13045c.m13058e();
                            }
                        }
                    } else {
                        break;
                    }
                }
                C4069r c4069r2 = null;
                if (AbstractC5516a.m13047e(objM13044b)) {
                    m11504x();
                    m11482A(j11, c4069r);
                    m11481u(this);
                } else {
                    C4069r c4069r3 = (C4069r) AbstractC5516a.m13045c(objM13044b);
                    long j12 = c4069r3.f25396c;
                    if (j12 > j11) {
                        long j13 = j12 * ((long) AbstractC4063l.f20934b);
                        if (f20927d.compareAndSet(this, 1 + andIncrement, j13)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f20928e;
                            if ((atomicLongFieldUpdater.addAndGet(this, j13 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            m11481u(this);
                        }
                    } else {
                        c4069r2 = c4069r3;
                    }
                }
                if (c4069r2 == null) {
                    continue;
                } else {
                    c4069r = c4069r2;
                }
            }
            int i11 = (int) (andIncrement % ((long) AbstractC4063l.f20934b));
            Object objM11514l = c4069r.m11514l(i11);
            boolean z9 = objM11514l instanceof InterfaceC0945z1;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f20926c;
            if (!z9 || andIncrement < atomicLongFieldUpdater2.get(this) || !c4069r.m11513k(i11, objM11514l, AbstractC4063l.f20939g)) {
                while (true) {
                    Object objM11514l2 = c4069r.m11514l(i11);
                    if (objM11514l2 instanceof InterfaceC0945z1) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (c4069r.m11513k(i11, objM11514l2, new C4055d0((InterfaceC0945z1) objM11514l2))) {
                                m11481u(this);
                                return;
                            }
                        } else if (c4069r.m11513k(i11, objM11514l2, AbstractC4063l.f20939g)) {
                            if (!m11488H(objM11514l2, c4069r, i11)) {
                                c4069r.m11517o(i11, AbstractC4063l.f20942j);
                                c4069r.m13077i();
                                break;
                            } else {
                                c4069r.m11517o(i11, AbstractC4063l.f20936d);
                                m11481u(this);
                                return;
                            }
                        }
                    } else {
                        if (objM11514l2 == AbstractC4063l.f20942j) {
                            break;
                        }
                        if (objM11514l2 == null) {
                            if (c4069r.m11513k(i11, objM11514l2, AbstractC4063l.f20937e)) {
                                m11481u(this);
                                return;
                            }
                        } else if (objM11514l2 == AbstractC4063l.f20936d || objM11514l2 == AbstractC4063l.f20940h || objM11514l2 == AbstractC4063l.f20941i || objM11514l2 == AbstractC4063l.f20943k || objM11514l2 == AbstractC4063l.f20944l) {
                            m11481u(this);
                            return;
                        } else if (objM11514l2 != AbstractC4063l.f20938f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objM11514l2).toString());
                        }
                    }
                }
                m11481u(this);
            } else if (m11488H(objM11514l, c4069r, i11)) {
                c4069r.m11517o(i11, AbstractC4063l.f20936d);
                m11481u(this);
                return;
            } else {
                c4069r.m11517o(i11, AbstractC4063l.f20942j);
                c4069r.m13077i();
                m11481u(this);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final C4069r m11497p(long j11, C4069r c4069r) {
        Object objM13044b;
        C4061j c4061j;
        C4069r c4069r2 = AbstractC4063l.f20933a;
        C4062k c4062k = C4062k.f20932a;
        loop0: while (true) {
            objM13044b = AbstractC5516a.m13044b(c4069r, j11, c4062k);
            if (!AbstractC5516a.m13047e(objM13044b)) {
                AbstractC5532q abstractC5532qM13045c = AbstractC5516a.m13045c(objM13044b);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f20930s;
                    AbstractC5532q abstractC5532q = (AbstractC5532q) atomicReferenceFieldUpdater.get(this);
                    if (abstractC5532q.f25396c >= abstractC5532qM13045c.f25396c) {
                        break loop0;
                    }
                    if (!abstractC5532qM13045c.m13078j()) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC5532q, abstractC5532qM13045c)) {
                        if (!abstractC5532q.m13076f()) {
                            break loop0;
                        }
                        abstractC5532q.m13058e();
                        break loop0;
                    }
                    if (abstractC5532qM13045c.m13076f()) {
                        abstractC5532qM13045c.m13058e();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC5516a.m13047e(objM13044b)) {
            m11504x();
            if (c4069r.f25396c * ((long) AbstractC4063l.f20934b) < m11501t()) {
                c4069r.m13055b();
                return null;
            }
        } else {
            C4069r c4069r3 = (C4069r) AbstractC5516a.m13045c(objM13044b);
            long j12 = c4069r3.f25396c;
            if (!m11506z() && j11 <= f20927d.get(this) / ((long) AbstractC4063l.f20934b)) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f20922H;
                    AbstractC5532q abstractC5532q2 = (AbstractC5532q) atomicReferenceFieldUpdater2.get(this);
                    if (abstractC5532q2.f25396c >= j12 || !c4069r3.m13078j()) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, abstractC5532q2, c4069r3)) {
                        if (!abstractC5532q2.m13076f()) {
                            break;
                        }
                        abstractC5532q2.m13058e();
                        break;
                    }
                    if (c4069r3.m13076f()) {
                        c4069r3.m13058e();
                    }
                }
            }
            if (j12 <= j11) {
                return c4069r3;
            }
            long j13 = j12 * ((long) AbstractC4063l.f20934b);
            while (true) {
                long j14 = f20926c.get(this);
                if (j14 >= j13) {
                    c4061j = this;
                    break;
                }
                c4061j = this;
                if (f20926c.compareAndSet(c4061j, j14, j13)) {
                    break;
                }
                this = c4061j;
            }
            if (j12 * ((long) AbstractC4063l.f20934b) < c4061j.m11501t()) {
                c4069r3.m13055b();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public final Throwable m11498q() {
        return (Throwable) f20923L.get(this);
    }

    /* JADX INFO: renamed from: r */
    public final Throwable m11499r() {
        Throwable thM11498q = m11498q();
        return thM11498q == null ? new C4070s("Channel was closed") : thM11498q;
    }

    /* JADX INFO: renamed from: s */
    public final Throwable m11500s() {
        Throwable thM11498q = m11498q();
        return thM11498q == null ? new C4071t("Channel was closed") : thM11498q;
    }

    /* JADX INFO: renamed from: t */
    public final long m11501t() {
        return f20925b.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i11 = (int) (f20925b.get(this) >> 60);
        if (i11 == 2) {
            sb2.append("closed,");
        } else if (i11 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.f20931a + ',');
        sb2.append("data=[");
        int i12 = 0;
        List listM15780j = AbstractC7333p.m15780j(f20930s.get(this), f20929f.get(this), f20922H.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM15780j) {
            if (((C4069r) obj) != AbstractC4063l.f20933a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j11 = ((C4069r) next).f25396c;
            do {
                Object next2 = it.next();
                long j12 = ((C4069r) next2).f25396c;
                if (j11 > j12) {
                    next = next2;
                    j11 = j12;
                }
            } while (it.hasNext());
        }
        C4069r c4069r = (C4069r) next;
        long j13 = f20926c.get(this);
        long jM11501t = m11501t();
        loop2: while (true) {
            int i13 = AbstractC4063l.f20934b;
            for (int i14 = i12; i14 < i13; i14++) {
                long j14 = (c4069r.f25396c * ((long) AbstractC4063l.f20934b)) + ((long) i14);
                if (j14 >= jM11501t && j14 >= j13) {
                    break loop2;
                }
                Object objM11514l = c4069r.m11514l(i14);
                Object obj2 = c4069r.f20959f.get(i14 * 2);
                if (objM11514l instanceof InterfaceC0898k) {
                    string = (j14 >= j13 || j14 < jM11501t) ? (j14 >= jM11501t || j14 < j13) ? "cont" : "send" : "receive";
                } else if (objM11514l instanceof InterfaceC6462f) {
                    string = (j14 >= j13 || j14 < jM11501t) ? (j14 >= jM11501t || j14 < j13) ? "select" : "onSend" : "onReceive";
                } else if (objM11514l instanceof C4049a0) {
                    string = "receiveCatching";
                } else if (objM11514l instanceof C4055d0) {
                    string = "EB(" + objM11514l + ')';
                } else if (AbstractC6405j.m14274b(objM11514l, AbstractC4063l.f20938f) || AbstractC6405j.m14274b(objM11514l, AbstractC4063l.f20939g)) {
                    string = "resuming_sender";
                } else {
                    if (objM11514l != null && !objM11514l.equals(AbstractC4063l.f20937e) && !objM11514l.equals(AbstractC4063l.f20941i) && !objM11514l.equals(AbstractC4063l.f20940h) && !objM11514l.equals(AbstractC4063l.f20943k) && !objM11514l.equals(AbstractC4063l.f20942j) && !objM11514l.equals(AbstractC4063l.f20944l)) {
                        string = objM11514l.toString();
                    }
                }
                if (obj2 != null) {
                    sb2.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb2.append(string + ',');
                }
            }
            c4069r = (C4069r) c4069r.m13056c();
            if (c4069r == null) {
                break;
            }
            i12 = 0;
        }
        if (AbstractC12165o.m21649D(sb2) == ',') {
            AbstractC6405j.m14277e(sb2.deleteCharAt(sb2.length() - 1), "deleteCharAt(...)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: v */
    public final boolean m11502v(long j11, boolean z9) {
        int i11 = (int) (j11 >> 60);
        if (i11 != 0 && i11 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f20926c;
            if (i11 == 2) {
                m11494m(1152921504606846975L & j11);
                if (z9) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f20930s;
                        C4069r c4069rM11497p = (C4069r) atomicReferenceFieldUpdater.get(this);
                        long j12 = atomicLongFieldUpdater.get(this);
                        if (m11501t() <= j12) {
                            break;
                        }
                        long j13 = AbstractC4063l.f20934b;
                        long j14 = j12 / j13;
                        if (c4069rM11497p.f25396c != j14 && (c4069rM11497p = m11497p(j14, c4069rM11497p)) == null) {
                            if (((C4069r) atomicReferenceFieldUpdater.get(this)).f25396c < j14) {
                                break;
                            }
                        } else {
                            c4069rM11497p.m13055b();
                            int i12 = (int) (j12 % j13);
                            while (true) {
                                Object objM11514l = c4069rM11497p.m11514l(i12);
                                if (objM11514l != null && objM11514l != AbstractC4063l.f20937e) {
                                    if (objM11514l != AbstractC4063l.f20936d && (objM11514l == AbstractC4063l.f20942j || objM11514l == AbstractC4063l.f20944l || objM11514l == AbstractC4063l.f20941i || objM11514l == AbstractC4063l.f20940h || (objM11514l != AbstractC4063l.f20939g && (objM11514l == AbstractC4063l.f20938f || j12 != atomicLongFieldUpdater.get(this))))) {
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                    }
                                } else if (c4069rM11497p.m11513k(i12, objM11514l, AbstractC4063l.f20940h)) {
                                    m11496o();
                                    break;
                                }
                            }
                            f20926c.compareAndSet(this, j12, j12 + 1);
                        }
                    }
                }
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException(AbstractC8471a.m17545f(i11, "unexpected close status: ").toString());
                }
                C4069r c4069rM11494m = m11494m(1152921504606846975L & j11);
                Object objM13048f = null;
                loop0: do {
                    for (int i13 = AbstractC4063l.f20934b - 1; -1 < i13; i13--) {
                        long j15 = (c4069rM11494m.f25396c * ((long) AbstractC4063l.f20934b)) + ((long) i13);
                        while (true) {
                            Object objM11514l2 = c4069rM11494m.m11514l(i13);
                            if (objM11514l2 == AbstractC4063l.f20941i) {
                                break loop0;
                            }
                            if (objM11514l2 != AbstractC4063l.f20936d) {
                                if (objM11514l2 != AbstractC4063l.f20937e && objM11514l2 != null) {
                                    if (!(objM11514l2 instanceof InterfaceC0945z1) && !(objM11514l2 instanceof C4055d0)) {
                                        C4223b c4223b = AbstractC4063l.f20939g;
                                        if (objM11514l2 == c4223b || objM11514l2 == AbstractC4063l.f20938f) {
                                            break loop0;
                                        }
                                        if (objM11514l2 != c4223b) {
                                            break;
                                        }
                                    } else {
                                        if (j15 < atomicLongFieldUpdater.get(this)) {
                                            break loop0;
                                        }
                                        InterfaceC0945z1 interfaceC0945z1 = objM11514l2 instanceof C4055d0 ? ((C4055d0) objM11514l2).f20910a : (InterfaceC0945z1) objM11514l2;
                                        if (c4069rM11494m.m11513k(i13, objM11514l2, AbstractC4063l.f20944l)) {
                                            objM13048f = AbstractC5516a.m13048f(objM13048f, interfaceC0945z1);
                                            c4069rM11494m.m11516n(i13, null);
                                            c4069rM11494m.m13077i();
                                            break;
                                        }
                                    }
                                } else {
                                    if (c4069rM11494m.m11513k(i13, objM11514l2, AbstractC4063l.f20944l)) {
                                        c4069rM11494m.m13077i();
                                        break;
                                    }
                                }
                            } else {
                                if (j15 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (c4069rM11494m.m11513k(i13, objM11514l2, AbstractC4063l.f20944l)) {
                                    c4069rM11494m.m11516n(i13, null);
                                    c4069rM11494m.m13077i();
                                    break;
                                }
                            }
                        }
                    }
                    c4069rM11494m = (C4069r) ((AbstractC5517b) AbstractC5517b.f25363b.get(c4069rM11494m));
                } while (c4069rM11494m != null);
                if (objM13048f != null) {
                    if (objM13048f instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objM13048f;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            m11486F((InterfaceC0945z1) arrayList.get(size), false);
                        }
                    } else {
                        m11486F((InterfaceC0945z1) objM13048f, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m11503w() {
        return m11502v(f20925b.get(this), true);
    }

    /* JADX INFO: renamed from: x */
    public final boolean m11504x() {
        return m11502v(f20925b.get(this), false);
    }

    /* JADX INFO: renamed from: y */
    public boolean mo11505y() {
        return false;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m11506z() {
        long j11 = f20927d.get(this);
        return j11 == 0 || j11 == Long.MAX_VALUE;
    }
}
