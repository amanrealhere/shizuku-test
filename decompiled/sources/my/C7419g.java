package my;

import ec.C4223b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import ky.C6461e;
import ky.InterfaceC6462f;
import p021ay.AbstractC0878d0;
import p021ay.C0901l;
import p021ay.C0904m;
import p021ay.InterfaceC0898k;
import p021ay.InterfaceC0945z1;
import p203hy.AbstractC5516a;
import p203hy.AbstractC5532q;
import p545x9.AbstractC11698d8;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: my.g */
/* JADX INFO: loaded from: classes2.dex */
public class C7419g {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f31046c = AtomicReferenceFieldUpdater.newUpdater(C7419g.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f31047d = AtomicLongFieldUpdater.newUpdater(C7419g.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f31048e = AtomicReferenceFieldUpdater.newUpdater(C7419g.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f31049f = AtomicLongFieldUpdater.newUpdater(C7419g.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f31050s = AtomicIntegerFieldUpdater.newUpdater(C7419g.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a */
    public final int f31051a;

    /* JADX INFO: renamed from: b */
    public final C0901l f31052b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public C7419g(int i11) {
        this.f31051a = i11;
        if (i11 <= 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "The number of acquired permits should be in 0..").toString());
        }
        C7422j c7422j = new C7422j(0L, null, 2);
        this.head$volatile = c7422j;
        this.tail$volatile = c7422j;
        this._availablePermits$volatile = i11;
        this.f31052b = new C0901l(5, this);
    }

    /* JADX INFO: renamed from: b */
    public final Object m15946b(AbstractC9529c abstractC9529c) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i11;
        do {
            atomicIntegerFieldUpdater = f31050s;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i11 = this.f31051a;
        } while (andDecrement > i11);
        Unit unit = Unit.f28134a;
        if (andDecrement <= 0) {
            C0904m c0904mM2380v = AbstractC0878d0.m2380v(AbstractC11698d8.m20977b(abstractC9529c));
            try {
                if (!m15947c(c0904mM2380v)) {
                    while (true) {
                        int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                        if (andDecrement2 <= i11) {
                            if (andDecrement2 > 0) {
                                c0904mM2380v.mo2442v(unit, this.f31052b);
                                break;
                            }
                            if (m15947c(c0904mM2380v)) {
                                break;
                            }
                        }
                    }
                }
                Object objM2458o = c0904mM2380v.m2458o();
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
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
        }
        return unit;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m15947c(InterfaceC0945z1 interfaceC0945z1) {
        Object objM13044b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31048e;
        C7422j c7422j = (C7422j) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f31049f.getAndIncrement(this);
        C7417e c7417e = C7417e.f31044a;
        long j11 = andIncrement / ((long) AbstractC7421i.f31058f);
        loop0: while (true) {
            objM13044b = AbstractC5516a.m13044b(c7422j, j11, c7417e);
            if (!AbstractC5516a.m13047e(objM13044b)) {
                AbstractC5532q abstractC5532qM13045c = AbstractC5516a.m13045c(objM13044b);
                while (true) {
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
        C7422j c7422j2 = (C7422j) AbstractC5516a.m13045c(objM13044b);
        AtomicReferenceArray atomicReferenceArray = c7422j2.f31059e;
        int i11 = (int) (andIncrement % ((long) AbstractC7421i.f31058f));
        if (atomicReferenceArray.compareAndSet(i11, null, interfaceC0945z1)) {
            interfaceC0945z1.mo2452b(c7422j2, i11);
            return true;
        }
        if (!atomicReferenceArray.compareAndSet(i11, AbstractC7421i.f31054b, AbstractC7421i.f31055c)) {
            return false;
        }
        ((InterfaceC0898k) interfaceC0945z1).mo2442v(Unit.f28134a, this.f31052b);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m15948e() {
        int i11;
        Object objM13044b;
        int i12;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f31050s;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i13 = this.f31051a;
            if (andIncrement >= i13) {
                do {
                    i11 = atomicIntegerFieldUpdater.get(this);
                    if (i11 <= i13) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, i13));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i13).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31046c;
            C7422j c7422j = (C7422j) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f31047d.getAndIncrement(this);
            long j11 = andIncrement2 / ((long) AbstractC7421i.f31058f);
            C7418f c7418f = C7418f.f31045a;
            while (true) {
                objM13044b = AbstractC5516a.m13044b(c7422j, j11, c7418f);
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
            C7422j c7422j2 = (C7422j) AbstractC5516a.m13045c(objM13044b);
            AtomicReferenceArray atomicReferenceArray = c7422j2.f31059e;
            c7422j2.m13055b();
            i12 = 0;
            if (c7422j2.f25396c <= j11) {
                int i14 = (int) (andIncrement2 % ((long) AbstractC7421i.f31058f));
                Object andSet = atomicReferenceArray.getAndSet(i14, AbstractC7421i.f31054b);
                if (andSet == null) {
                    int i15 = AbstractC7421i.f31053a;
                    while (true) {
                        if (i12 >= i15) {
                            i12 = !atomicReferenceArray.compareAndSet(i14, AbstractC7421i.f31054b, AbstractC7421i.f31056d) ? 1 : 0;
                            break;
                        } else {
                            if (atomicReferenceArray.get(i14) == AbstractC7421i.f31055c) {
                                i12 = 1;
                                break;
                            }
                            i12++;
                        }
                    }
                } else if (andSet != AbstractC7421i.f31057e) {
                    boolean z9 = andSet instanceof InterfaceC0898k;
                    Unit unit = Unit.f28134a;
                    if (z9) {
                        InterfaceC0898k interfaceC0898k = (InterfaceC0898k) andSet;
                        C4223b c4223bMo2441q = interfaceC0898k.mo2441q(unit, this.f31052b);
                        if (c4223bMo2441q != null) {
                            interfaceC0898k.mo2444z(c4223bMo2441q);
                            i12 = 1;
                            break;
                            break;
                        }
                    } else {
                        if (!(andSet instanceof InterfaceC6462f)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        if (((C6461e) ((InterfaceC6462f) andSet)).m14372g(this, unit) == 0) {
                            i12 = 1;
                            break;
                            break;
                        }
                    }
                }
            }
        } while (i12 == 0);
    }
}
