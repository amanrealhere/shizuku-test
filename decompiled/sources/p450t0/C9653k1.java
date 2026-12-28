package p450t0;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Job;
import mu.AbstractC7332o;
import mu.AbstractC7337t;
import mu.C7339v;
import p003a2.C0069z0;
import p021ay.C0873b1;
import p021ay.C0904m;
import p021ay.C0940y;
import p021ay.InterfaceC0898k;
import p024b1.C0972b;
import p040c0.C1275f;
import p077ct.C3542c;
import p080d1.AbstractC3702h;
import p080d1.AbstractC3709o;
import p080d1.C3695d;
import p080d1.C3703i;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;
import p334o2.C7774e;
import p492v0.C10629d;
import p492v0.C10631f;
import p600z.C12958y;
import p601z0.C12961b;
import r50.C8886s;

/* JADX INFO: renamed from: t0.k1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9653k1 extends AbstractC9669q {

    /* JADX INFO: renamed from: v */
    public static final C4410q1 f39835v = AbstractC4374e1.m11836c(C12961b.f47946d);

    /* JADX INFO: renamed from: w */
    public static final AtomicReference f39836w = new AtomicReference(Boolean.FALSE);

    /* JADX INFO: renamed from: a */
    public final C9639g f39837a;

    /* JADX INFO: renamed from: b */
    public final Object f39838b;

    /* JADX INFO: renamed from: c */
    public Job f39839c;

    /* JADX INFO: renamed from: d */
    public Throwable f39840d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f39841e;

    /* JADX INFO: renamed from: f */
    public Object f39842f;

    /* JADX INFO: renamed from: g */
    public C12958y f39843g;

    /* JADX INFO: renamed from: h */
    public final C10629d f39844h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f39845i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f39846j;

    /* JADX INFO: renamed from: k */
    public final LinkedHashMap f39847k;

    /* JADX INFO: renamed from: l */
    public final LinkedHashMap f39848l;

    /* JADX INFO: renamed from: m */
    public ArrayList f39849m;

    /* JADX INFO: renamed from: n */
    public LinkedHashSet f39850n;

    /* JADX INFO: renamed from: o */
    public C0904m f39851o;

    /* JADX INFO: renamed from: p */
    public C8886s f39852p;

    /* JADX INFO: renamed from: q */
    public boolean f39853q;

    /* JADX INFO: renamed from: r */
    public final C4410q1 f39854r;

    /* JADX INFO: renamed from: s */
    public final C0873b1 f39855s;

    /* JADX INFO: renamed from: t */
    public final CoroutineContext f39856t;

    /* JADX INFO: renamed from: u */
    public final C9664o0 f39857u;

    public C9653k1(CoroutineContext coroutineContext) {
        C9639g c9639g = new C9639g(new C0069z0(25, this));
        this.f39837a = c9639g;
        this.f39838b = new Object();
        this.f39841e = new ArrayList();
        this.f39843g = new C12958y();
        this.f39844h = new C10629d(new C9675s[16]);
        this.f39845i = new ArrayList();
        this.f39846j = new ArrayList();
        this.f39847k = new LinkedHashMap();
        this.f39848l = new LinkedHashMap();
        this.f39854r = AbstractC4374e1.m11836c(EnumC9644h1.Inactive);
        C0873b1 c0873b1 = new C0873b1((Job) coroutineContext.mo2090U(C0940y.f3999b));
        c0873b1.mo2405J(new C7774e(4, this));
        this.f39855s = c0873b1;
        this.f39856t = coroutineContext.mo2091j(c9639g).mo2091j(c0873b1);
        this.f39857u = new C9664o0(8);
    }

    /* JADX INFO: renamed from: p */
    public static final C9675s m18799p(C9653k1 c9653k1, C9675s c9675s, C12958y c12958y) {
        LinkedHashSet linkedHashSet;
        C3695d c3695dMo10920B;
        if (!c9675s.f39993i2.f39882E && !c9675s.f39994j2 && ((linkedHashSet = c9653k1.f39850n) == null || !linkedHashSet.contains(c9675s))) {
            C7774e c7774e = new C7774e(5, c9675s);
            C3542c c3542c = new C3542c(27, c9675s, c12958y);
            AbstractC3702h abstractC3702hM10970k = AbstractC3709o.m10970k();
            C3695d c3695d = abstractC3702hM10970k instanceof C3695d ? (C3695d) abstractC3702hM10970k : null;
            if (c3695d == null || (c3695dMo10920B = c3695d.mo10920B(c7774e, c3542c)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC3702h abstractC3702hM10950j = c3695dMo10920B.m10950j();
                if (c12958y != null) {
                    try {
                        if (c12958y.m22502h()) {
                            C1275f c1275f = new C1275f(10, c12958y, c9675s);
                            C9663o c9663o = c9675s.f39993i2;
                            if (c9663o.f39882E) {
                                C9629d.m18778s("Preparing a composition while composing is not supported");
                                throw null;
                            }
                            c9663o.f39882E = true;
                            try {
                                c1275f.invoke();
                                c9663o.f39882E = false;
                            } catch (Throwable th2) {
                                c9663o.f39882E = false;
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        AbstractC3702h.m10948p(abstractC3702hM10950j);
                        throw th3;
                    }
                }
                boolean zM18959t = c9675s.m18959t();
                AbstractC3702h.m10948p(abstractC3702hM10950j);
                m18801r(c3695dMo10920B);
                if (zM18959t) {
                    return c9675s;
                }
            } catch (Throwable th4) {
                m18801r(c3695dMo10920B);
                throw th4;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m18800q(C9653k1 c9653k1) {
        List listM18818w;
        synchronized (c9653k1.f39838b) {
            boolean z9 = true;
            if (c9653k1.f39843g.m22501g()) {
                if (!c9653k1.f39844h.m19940m() && !c9653k1.m18816u()) {
                    z9 = false;
                }
                return z9;
            }
            C10631f c10631f = new C10631f(c9653k1.f39843g);
            c9653k1.f39843g = new C12958y();
            synchronized (c9653k1.f39838b) {
                listM18818w = c9653k1.m18818w();
            }
            try {
                int size = listM18818w.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((C9675s) listM18818w.get(i11)).m18960u(c10631f);
                    if (((EnumC9644h1) c9653k1.f39854r.getValue()).compareTo(EnumC9644h1.ShuttingDown) <= 0) {
                        break;
                    }
                }
                synchronized (c9653k1.f39838b) {
                    c9653k1.f39843g = new C12958y();
                }
                synchronized (c9653k1.f39838b) {
                    if (c9653k1.m18815t() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    if (!c9653k1.f39844h.m19940m() && !c9653k1.m18816u()) {
                        z9 = false;
                    }
                }
                return z9;
            } catch (Throwable th2) {
                synchronized (c9653k1.f39838b) {
                    C12958y c12958y = c9653k1.f39843g;
                    c12958y.getClass();
                    for (Object obj : c10631f) {
                        c12958y.f47928b[c12958y.m22498d(obj)] = obj;
                    }
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m18801r(C3695d c3695d) {
        try {
            if (c3695d.mo10926v() instanceof C3703i) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            c3695d.mo10921c();
        } catch (Throwable th2) {
            c3695d.mo10921c();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: x */
    public static final void m18802x(ArrayList arrayList, C9653k1 c9653k1, C9675s c9675s) {
        arrayList.clear();
        synchronized (c9653k1.f39838b) {
            Iterator it = c9653k1.f39846j.iterator();
            if (it.hasNext()) {
                ((AbstractC9673r0) it.next()).getClass();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m18803A(C9675s c9675s) {
        ArrayList arrayList = this.f39849m;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f39849m = arrayList;
        }
        if (!arrayList.contains(c9675s)) {
            arrayList.add(c9675s);
        }
        this.f39841e.remove(c9675s);
        this.f39842f = null;
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: a */
    public final void mo18804a(C9675s c9675s, C0972b c0972b) throws Exception {
        C3695d c3695dMo10920B;
        boolean z9 = c9675s.f39993i2.f39882E;
        try {
            C7774e c7774e = new C7774e(5, c9675s);
            C3542c c3542c = new C3542c(27, c9675s, null);
            AbstractC3702h abstractC3702hM10970k = AbstractC3709o.m10970k();
            C3695d c3695d = abstractC3702hM10970k instanceof C3695d ? (C3695d) abstractC3702hM10970k : null;
            if (c3695d == null || (c3695dMo10920B = c3695d.mo10920B(c7774e, c3542c)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC3702h abstractC3702hM10950j = c3695dMo10920B.m10950j();
                try {
                    c9675s.m18948i(c0972b);
                    AbstractC3702h.m10948p(abstractC3702hM10950j);
                    m18801r(c3695dMo10920B);
                    if (!z9) {
                        AbstractC3709o.m10970k().mo10924m();
                    }
                    synchronized (this.f39838b) {
                        if (((EnumC9644h1) this.f39854r.getValue()).compareTo(EnumC9644h1.ShuttingDown) > 0 && !m18818w().contains(c9675s)) {
                            this.f39841e.add(c9675s);
                            this.f39842f = null;
                        }
                    }
                    try {
                        synchronized (this.f39838b) {
                            ArrayList arrayList = this.f39846j;
                            if (arrayList.size() > 0) {
                                ((AbstractC9673r0) arrayList.get(0)).getClass();
                                throw null;
                            }
                        }
                        try {
                            c9675s.m18943d();
                            c9675s.m18945f();
                            if (z9) {
                                return;
                            }
                            AbstractC3709o.m10970k().mo10924m();
                        } catch (Exception e2) {
                            m18820z(e2, null);
                        }
                    } catch (Exception e11) {
                        m18820z(e11, c9675s);
                    }
                } catch (Throwable th2) {
                    AbstractC3702h.m10948p(abstractC3702hM10950j);
                    throw th2;
                }
            } catch (Throwable th3) {
                m18801r(c3695dMo10920B);
                throw th3;
            }
        } catch (Exception e12) {
            m18820z(e12, c9675s);
        }
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: c */
    public final boolean mo18805c() {
        return ((Boolean) f39836w.get()).booleanValue();
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: d */
    public final boolean mo18806d() {
        return false;
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: e */
    public final boolean mo18807e() {
        return false;
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: g */
    public final int mo18808g() {
        return 1000;
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: h */
    public final CoroutineContext mo18809h() {
        return this.f39856t;
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: i */
    public final void mo18810i(C9675s c9675s) {
        InterfaceC0898k interfaceC0898kM18815t;
        synchronized (this.f39838b) {
            if (this.f39844h.m19936i(c9675s)) {
                interfaceC0898kM18815t = null;
            } else {
                this.f39844h.m19930b(c9675s);
                interfaceC0898kM18815t = m18815t();
            }
        }
        if (interfaceC0898kM18815t != null) {
            ((C0904m) interfaceC0898kM18815t).resumeWith(Unit.f28134a);
        }
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: j */
    public final void mo18811j(Set set) {
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: l */
    public final void mo18812l(C9675s c9675s) {
        synchronized (this.f39838b) {
            try {
                LinkedHashSet linkedHashSet = this.f39850n;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f39850n = linkedHashSet;
                }
                linkedHashSet.add(c9675s);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: o */
    public final void mo18813o(C9675s c9675s) {
        synchronized (this.f39838b) {
            this.f39841e.remove(c9675s);
            this.f39842f = null;
            this.f39844h.m19941n(c9675s);
            this.f39845i.remove(c9675s);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m18814s() {
        synchronized (this.f39838b) {
            if (((EnumC9644h1) this.f39854r.getValue()).compareTo(EnumC9644h1.Idle) >= 0) {
                this.f39854r.setValue(EnumC9644h1.ShuttingDown);
            }
        }
        this.f39855s.mo2419e(null);
    }

    /* JADX INFO: renamed from: t */
    public final InterfaceC0898k m18815t() {
        EnumC9644h1 enumC9644h1;
        C4410q1 c4410q1 = this.f39854r;
        int iCompareTo = ((EnumC9644h1) c4410q1.getValue()).compareTo(EnumC9644h1.ShuttingDown);
        ArrayList arrayList = this.f39846j;
        ArrayList arrayList2 = this.f39845i;
        C10629d c10629d = this.f39844h;
        if (iCompareTo <= 0) {
            this.f39841e.clear();
            this.f39842f = C7339v.f30921a;
            this.f39843g = new C12958y();
            c10629d.m19935h();
            arrayList2.clear();
            arrayList.clear();
            this.f39849m = null;
            C0904m c0904m = this.f39851o;
            if (c0904m != null) {
                c0904m.mo2443w(null);
            }
            this.f39851o = null;
            this.f39852p = null;
            return null;
        }
        if (this.f39852p != null) {
            enumC9644h1 = EnumC9644h1.Inactive;
        } else if (this.f39839c == null) {
            this.f39843g = new C12958y();
            c10629d.m19935h();
            enumC9644h1 = m18816u() ? EnumC9644h1.InactivePendingWork : EnumC9644h1.Inactive;
        } else {
            enumC9644h1 = (c10629d.m19940m() || this.f39843g.m22502h() || !arrayList2.isEmpty() || !arrayList.isEmpty() || m18816u()) ? EnumC9644h1.PendingWork : EnumC9644h1.Idle;
        }
        c4410q1.setValue(enumC9644h1);
        if (enumC9644h1 != EnumC9644h1.PendingWork) {
            return null;
        }
        C0904m c0904m2 = this.f39851o;
        this.f39851o = null;
        return c0904m2;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m18816u() {
        return (this.f39853q || this.f39837a.f39790f.get() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m18817v() {
        boolean z9;
        synchronized (this.f39838b) {
            z9 = this.f39843g.m22502h() || this.f39844h.m19940m() || m18816u();
        }
        return z9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX INFO: renamed from: w */
    public final List m18818w() {
        Object obj = this.f39842f;
        ?? r1 = obj;
        if (obj == null) {
            ArrayList arrayList = this.f39841e;
            Object arrayList2 = arrayList.isEmpty() ? C7339v.f30921a : new ArrayList(arrayList);
            this.f39842f = arrayList2;
            r1 = arrayList2;
        }
        return r1;
    }

    /* JADX INFO: renamed from: y */
    public final List m18819y(List list, C12958y c12958y) {
        C3695d c3695dMo10920B;
        ArrayList arrayList;
        Object obj;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Object obj2 = list.get(i12);
            ((AbstractC9673r0) obj2).getClass();
            Object arrayList2 = map.get(null);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(null, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj2);
        }
        for (Map.Entry entry : map.entrySet()) {
            C9675s c9675s = (C9675s) entry.getKey();
            List list2 = (List) entry.getValue();
            C9629d.m18753K(!c9675s.f39993i2.f39882E);
            C7774e c7774e = new C7774e(5, c9675s);
            C3542c c3542c = new C3542c(27, c9675s, c12958y);
            AbstractC3702h abstractC3702hM10970k = AbstractC3709o.m10970k();
            Object obj3 = null;
            C3695d c3695d = abstractC3702hM10970k instanceof C3695d ? (C3695d) abstractC3702hM10970k : null;
            if (c3695d == null || (c3695dMo10920B = c3695d.mo10920B(c7774e, c3542c)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC3702h abstractC3702hM10950j = c3695dMo10920B.m10950j();
                try {
                    synchronized (this.f39838b) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        int i13 = i11;
                        while (i13 < size2) {
                            AbstractC9673r0 abstractC9673r0 = (AbstractC9673r0) list2.get(i13);
                            LinkedHashMap linkedHashMap = this.f39847k;
                            abstractC9673r0.getClass();
                            List list3 = (List) linkedHashMap.get(obj3);
                            if (list3 == null) {
                                obj3 = null;
                                obj = null;
                            } else {
                                if (list3.isEmpty()) {
                                    throw new NoSuchElementException("List is empty.");
                                }
                                Object objRemove = list3.remove(i11);
                                if (list3.isEmpty()) {
                                    obj3 = null;
                                    linkedHashMap.remove(null);
                                } else {
                                    obj3 = null;
                                }
                                obj = objRemove;
                            }
                            arrayList.add(new Pair(abstractC9673r0, obj));
                            i13++;
                            i11 = 0;
                        }
                    }
                    int size3 = arrayList.size();
                    for (int i14 = 0; i14 < size3; i14++) {
                        if (((Pair) arrayList.get(i14)).f28132b != null) {
                            int size4 = arrayList.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                if (((Pair) arrayList.get(i15)).f28132b == null) {
                                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                                    int size5 = arrayList.size();
                                    for (int i16 = 0; i16 < size5; i16++) {
                                        Pair pair = (Pair) arrayList.get(i16);
                                        if (pair.f28132b == null) {
                                        }
                                    }
                                    synchronized (this.f39838b) {
                                        AbstractC7337t.m15788r(this.f39846j, arrayList3);
                                    }
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i17 = 0; i17 < size6; i17++) {
                                        Object obj4 = arrayList.get(i17);
                                        if (((Pair) obj4).f28132b != null) {
                                            arrayList4.add(obj4);
                                        }
                                    }
                                    arrayList = arrayList4;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    c9675s.m18954o(arrayList);
                    AbstractC3702h.m10948p(abstractC3702hM10950j);
                    m18801r(c3695dMo10920B);
                    i11 = 0;
                } catch (Throwable th2) {
                    AbstractC3702h.m10948p(abstractC3702hM10950j);
                    throw th2;
                }
            } catch (Throwable th3) {
                m18801r(c3695dMo10920B);
                throw th3;
            }
        }
        return AbstractC7332o.m15762v0(map.keySet());
    }

    /* JADX INFO: renamed from: z */
    public final void m18820z(Exception exc, C9675s c9675s) throws Exception {
        if (!((Boolean) f39836w.get()).booleanValue() || (exc instanceof C9651k)) {
            synchronized (this.f39838b) {
                C8886s c8886s = this.f39852p;
                if (c8886s != null) {
                    throw ((Exception) c8886s.f37036a);
                }
                this.f39852p = new C8886s(exc);
            }
            throw exc;
        }
        synchronized (this.f39838b) {
            try {
                int i11 = AbstractC9621b.f39748b;
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", exc);
                this.f39845i.clear();
                this.f39844h.m19935h();
                this.f39843g = new C12958y();
                this.f39846j.clear();
                this.f39847k.clear();
                this.f39848l.clear();
                this.f39852p = new C8886s(exc);
                if (c9675s != null) {
                    m18803A(c9675s);
                }
                m18815t();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
