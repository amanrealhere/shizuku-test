package ky;

import ec.C4223b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.InterfaceC6401f;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p021ay.C0904m;
import p021ay.InterfaceC0895j;
import p021ay.InterfaceC0898k;
import p021ay.InterfaceC0945z1;
import p203hy.AbstractC5532q;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ky.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C6461e implements InterfaceC0895j, InterfaceC6462f, InterfaceC0945z1 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f28259f = AtomicReferenceFieldUpdater.newUpdater(C6461e.class, Object.class, "state$volatile");

    /* JADX INFO: renamed from: a */
    public final CoroutineContext f28260a;

    /* JADX INFO: renamed from: c */
    public Object f28262c;
    private volatile /* synthetic */ Object state$volatile = AbstractC6464h.f28266a;

    /* JADX INFO: renamed from: b */
    public ArrayList f28261b = new ArrayList(2);

    /* JADX INFO: renamed from: d */
    public int f28263d = -1;

    /* JADX INFO: renamed from: e */
    public Object f28264e = AbstractC6464h.f28269d;

    public C6461e(CoroutineContext coroutineContext) {
        this.f28260a = coroutineContext;
    }

    @Override // p021ay.InterfaceC0895j
    /* JADX INFO: renamed from: a */
    public final void mo2341a(Throwable th2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        do {
            atomicReferenceFieldUpdater = f28259f;
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == AbstractC6464h.f28267b) {
                return;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, AbstractC6464h.f28268c));
        ArrayList arrayList = this.f28261b;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C6459c) it.next()).m14367a();
        }
        this.f28264e = AbstractC6464h.f28269d;
        this.f28261b = null;
    }

    @Override // p021ay.InterfaceC0945z1
    /* JADX INFO: renamed from: b */
    public final void mo2452b(AbstractC5532q abstractC5532q, int i11) {
        this.f28262c = abstractC5532q;
        this.f28263d = i11;
    }

    /* JADX INFO: renamed from: c */
    public final Object m14368c(AbstractC9529c abstractC9529c) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f28259f;
        Object obj = atomicReferenceFieldUpdater.get(this);
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        C6459c c6459c = (C6459c) obj;
        Object obj2 = this.f28264e;
        ArrayList<C6459c> arrayList = this.f28261b;
        if (arrayList != null) {
            for (C6459c c6459c2 : arrayList) {
                if (c6459c2 != c6459c) {
                    c6459c2.m14367a();
                }
            }
            atomicReferenceFieldUpdater.set(this, AbstractC6464h.f28267b);
            this.f28264e = AbstractC6464h.f28269d;
            this.f28261b = null;
        }
        Object objInvoke = c6459c.f28248c.invoke(c6459c.f28246a, c6459c.f28249d, obj2);
        InterfaceC6401f interfaceC6401f = c6459c.f28250e;
        return c6459c.f28249d == AbstractC6464h.f28270e ? ((Function1) interfaceC6401f).invoke(abstractC9529c) : ((Function2) interfaceC6401f).invoke(objInvoke, abstractC9529c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m14369d(AbstractC9529c abstractC9529c) {
        C6460d c6460d;
        Object obj;
        if (abstractC9529c instanceof C6460d) {
            c6460d = (C6460d) abstractC9529c;
            int i11 = c6460d.f28255H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6460d.f28255H = i11 - Integer.MIN_VALUE;
            } else {
                c6460d = new C6460d(this, abstractC9529c);
            }
        } else {
            c6460d = new C6460d(this, abstractC9529c);
        }
        Object obj2 = c6460d.f28257f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6460d.f28255H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj2);
            c6460d.f28256e = this;
            c6460d.f28255H = 1;
            C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(c6460d));
            c0904m.m2459p();
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f28259f;
                Object obj3 = atomicReferenceFieldUpdater.get(this);
                obj = Unit.f28134a;
                C4223b c4223b = AbstractC6464h.f28266a;
                if (obj3 == c4223b) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, c0904m)) {
                        c0904m.m2462t(this);
                        break;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        if (!(obj3 instanceof C6459c)) {
                            throw new IllegalStateException(("unexpected state: " + obj3).toString());
                        }
                        C6459c c6459c = (C6459c) obj3;
                        Object obj4 = this.f28264e;
                        Function3 function3 = c6459c.f28251f;
                        c0904m.mo2442v(obj, function3 != null ? (Function3) function3.invoke(this, c6459c.f28249d, obj4) : null);
                        break;
                    }
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, c4223b)) {
                        Iterator it = ((Iterable) obj3).iterator();
                        while (it.hasNext()) {
                            C6459c c6459cM14370e = m14370e(it.next());
                            AbstractC6405j.m14275c(c6459cM14370e);
                            c6459cM14370e.f28252g = null;
                            c6459cM14370e.f28253h = -1;
                            m14371f(c6459cM14370e, true);
                        }
                    }
                }
            }
            Object objM2458o = c0904m.m2458o();
            if (objM2458o == EnumC9174a.COROUTINE_SUSPENDED) {
                obj = objM2458o;
            }
            if (obj != enumC9174a) {
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj2);
            return obj2;
        }
        this = c6460d.f28256e;
        AbstractC11267qe.m20542b(obj2);
        c6460d.f28256e = null;
        c6460d.f28255H = 2;
        Object objM14368c = this.m14368c(c6460d);
        return objM14368c == enumC9174a ? enumC9174a : objM14368c;
    }

    /* JADX INFO: renamed from: e */
    public final C6459c m14370e(Object obj) {
        ArrayList arrayList = this.f28261b;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        for (Object obj3 : arrayList) {
            if (((C6459c) obj3).f28246a == obj) {
                obj2 = obj3;
                break;
            }
        }
        C6459c c6459c = (C6459c) obj2;
        if (c6459c != null) {
            return c6459c;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* JADX INFO: renamed from: f */
    public final void m14371f(C6459c c6459c, boolean z9) {
        Object obj = c6459c.f28246a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f28259f;
        if (atomicReferenceFieldUpdater.get(this) instanceof C6459c) {
            return;
        }
        if (!z9) {
            ArrayList arrayList = this.f28261b;
            AbstractC6405j.m14275c(arrayList);
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((C6459c) it.next()).f28246a == obj) {
                        throw new IllegalStateException(AbstractC0073a.m158j(obj, "Cannot use select clauses on the same object: ").toString());
                    }
                }
            }
        }
        c6459c.f28247b.invoke(obj, this, c6459c.f28249d);
        if (this.f28264e != AbstractC6464h.f28269d) {
            atomicReferenceFieldUpdater.set(this, c6459c);
            return;
        }
        if (!z9) {
            ArrayList arrayList2 = this.f28261b;
            AbstractC6405j.m14275c(arrayList2);
            arrayList2.add(c6459c);
        }
        c6459c.f28252g = this.f28262c;
        c6459c.f28253h = this.f28263d;
        this.f28262c = null;
        this.f28263d = -1;
    }

    /* JADX INFO: renamed from: g */
    public final int m14372g(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f28259f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj3 instanceof InterfaceC0898k) {
                C6459c c6459cM14370e = m14370e(obj);
                if (c6459cM14370e != null) {
                    Function3 function3 = c6459cM14370e.f28251f;
                    Function3 function4 = function3 != null ? (Function3) function3.invoke(this, c6459cM14370e.f28249d, obj2) : null;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, c6459cM14370e)) {
                        InterfaceC0898k interfaceC0898k = (InterfaceC0898k) obj3;
                        this.f28264e = obj2;
                        C4223b c4223bMo2441q = interfaceC0898k.mo2441q(Unit.f28134a, function4);
                        if (c4223bMo2441q == null) {
                            this.f28264e = AbstractC6464h.f28269d;
                            return 2;
                        }
                        interfaceC0898k.mo2444z(c4223bMo2441q);
                        return 0;
                    }
                } else {
                    continue;
                }
            } else {
                if (AbstractC6405j.m14274b(obj3, AbstractC6464h.f28267b) || (obj3 instanceof C6459c)) {
                    return 3;
                }
                if (AbstractC6405j.m14274b(obj3, AbstractC6464h.f28268c)) {
                    return 2;
                }
                if (AbstractC6405j.m14274b(obj3, AbstractC6464h.f28266a)) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, AbstractC7333p.m15779i(obj))) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                    }
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, AbstractC7332o.m15745g0((Collection) obj3, obj))) {
                        return 1;
                    }
                }
            }
        }
    }
}
