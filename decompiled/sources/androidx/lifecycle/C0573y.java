package androidx.lifecycle;

import android.os.Looper;
import com.samsung.android.ocr.AbstractC2834b;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.AbstractC6405j;
import p085d6.C3936b;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;
import p515w.C10889a;
import p537x.C11576a;
import p537x.C11577b;
import p537x.C11578c;
import p537x.C11579d;

/* JADX INFO: renamed from: androidx.lifecycle.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0573y extends AbstractC0557q {

    /* JADX INFO: renamed from: b */
    public final boolean f2216b;

    /* JADX INFO: renamed from: c */
    public C11576a f2217c;

    /* JADX INFO: renamed from: d */
    public EnumC0555p f2218d;

    /* JADX INFO: renamed from: e */
    public final WeakReference f2219e;

    /* JADX INFO: renamed from: f */
    public int f2220f;

    /* JADX INFO: renamed from: g */
    public boolean f2221g;

    /* JADX INFO: renamed from: h */
    public boolean f2222h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f2223i;

    /* JADX INFO: renamed from: j */
    public final C4410q1 f2224j;

    public C0573y(LifecycleOwner lifecycleOwner) {
        this.f2192a = new AtomicReference(null);
        this.f2216b = true;
        this.f2217c = new C11576a();
        EnumC0555p enumC0555p = EnumC0555p.INITIALIZED;
        this.f2218d = enumC0555p;
        this.f2223i = new ArrayList();
        this.f2219e = new WeakReference(lifecycleOwner);
        this.f2224j = AbstractC4374e1.m11836c(enumC0555p);
    }

    @Override // androidx.lifecycle.AbstractC0557q
    /* JADX INFO: renamed from: a */
    public final void mo1512a(InterfaceC0569w observer) {
        InterfaceC0567v c0535g;
        LifecycleOwner lifecycleOwner;
        AbstractC6405j.m14278f(observer, "observer");
        m1530d("addObserver");
        EnumC0555p enumC0555p = this.f2218d;
        EnumC0555p initialState = EnumC0555p.DESTROYED;
        if (enumC0555p != initialState) {
            initialState = EnumC0555p.INITIALIZED;
        }
        AbstractC6405j.m14278f(initialState, "initialState");
        C0571x c0571x = new C0571x();
        HashMap map = AbstractC0518a0.f2113a;
        boolean z9 = observer instanceof InterfaceC0567v;
        boolean z11 = observer instanceof InterfaceC0529e;
        Object obj = null;
        int i11 = 1;
        if (z9 && z11) {
            c0535g = new C0535g((InterfaceC0529e) observer, (InterfaceC0567v) observer);
        } else if (z11) {
            c0535g = new C0535g((InterfaceC0529e) observer, (InterfaceC0567v) null);
        } else if (z9) {
            c0535g = (InterfaceC0567v) observer;
        } else {
            Class<?> cls = observer.getClass();
            if (AbstractC0518a0.m1485b(cls) == 2) {
                Object obj2 = AbstractC0518a0.f2114b.get(cls);
                AbstractC6405j.m14275c(obj2);
                List list = (List) obj2;
                if (list.size() == 1) {
                    AbstractC0518a0.m1484a((Constructor) list.get(0), observer);
                    throw null;
                }
                int size = list.size();
                InterfaceC0541i[] interfaceC0541iArr = new InterfaceC0541i[size];
                if (size > 0) {
                    AbstractC0518a0.m1484a((Constructor) list.get(0), observer);
                    throw null;
                }
                c0535g = new C3936b(i11, interfaceC0541iArr);
            } else {
                c0535g = new C0535g(observer);
            }
        }
        c0571x.f2214b = c0535g;
        c0571x.f2213a = initialState;
        C11576a c11576a = this.f2217c;
        C11578c c11578cMo20849e = c11576a.mo20849e(observer);
        if (c11578cMo20849e != null) {
            obj = c11578cMo20849e.f44808b;
        } else {
            HashMap map2 = c11576a.f44803e;
            C11578c c11578c = new C11578c(observer, c0571x);
            c11576a.f44817d++;
            C11578c c11578c2 = c11576a.f44815b;
            if (c11578c2 == null) {
                c11576a.f44814a = c11578c;
                c11576a.f44815b = c11578c;
            } else {
                c11578c2.f44809c = c11578c;
                c11578c.f44810d = c11578c2;
                c11576a.f44815b = c11578c;
            }
            map2.put(observer, c11578c);
        }
        if (((C0571x) obj) == null && (lifecycleOwner = (LifecycleOwner) this.f2219e.get()) != null) {
            boolean z12 = this.f2220f != 0 || this.f2221g;
            EnumC0555p enumC0555pM1529c = m1529c(observer);
            this.f2220f++;
            while (c0571x.f2213a.compareTo(enumC0555pM1529c) < 0 && this.f2217c.f44803e.containsKey(observer)) {
                EnumC0555p enumC0555p2 = c0571x.f2213a;
                ArrayList arrayList = this.f2223i;
                arrayList.add(enumC0555p2);
                C0549m c0549m = EnumC0553o.Companion;
                EnumC0555p enumC0555p3 = c0571x.f2213a;
                c0549m.getClass();
                EnumC0553o enumC0553oM1506b = C0549m.m1506b(enumC0555p3);
                if (enumC0553oM1506b == null) {
                    throw new IllegalStateException("no event up from " + c0571x.f2213a);
                }
                c0571x.m1528a(lifecycleOwner, enumC0553oM1506b);
                arrayList.remove(arrayList.size() - 1);
                enumC0555pM1529c = m1529c(observer);
            }
            if (!z12) {
                m1534h();
            }
            this.f2220f--;
        }
    }

    @Override // androidx.lifecycle.AbstractC0557q
    /* JADX INFO: renamed from: b */
    public final void mo1513b(InterfaceC0569w observer) {
        AbstractC6405j.m14278f(observer, "observer");
        m1530d("removeObserver");
        this.f2217c.mo20850f(observer);
    }

    /* JADX INFO: renamed from: c */
    public final EnumC0555p m1529c(InterfaceC0569w interfaceC0569w) {
        C0571x c0571x;
        HashMap map = this.f2217c.f44803e;
        C11578c c11578c = map.containsKey(interfaceC0569w) ? ((C11578c) map.get(interfaceC0569w)).f44810d : null;
        EnumC0555p enumC0555p = (c11578c == null || (c0571x = (C0571x) c11578c.f44808b) == null) ? null : c0571x.f2213a;
        ArrayList arrayList = this.f2223i;
        EnumC0555p enumC0555p2 = arrayList.isEmpty() ? null : (EnumC0555p) AbstractC2834b.m8491h(1, arrayList);
        EnumC0555p state1 = this.f2218d;
        AbstractC6405j.m14278f(state1, "state1");
        if (enumC0555p == null || enumC0555p.compareTo(state1) >= 0) {
            enumC0555p = state1;
        }
        return (enumC0555p2 == null || enumC0555p2.compareTo(enumC0555p) >= 0) ? enumC0555p : enumC0555p2;
    }

    /* JADX INFO: renamed from: d */
    public final void m1530d(String str) {
        if (this.f2216b) {
            C10889a.m20283a().f43423a.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(AbstractC2834b.m8493j("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1531e(EnumC0553o event) {
        AbstractC6405j.m14278f(event, "event");
        m1530d("handleLifecycleEvent");
        m1532f(event.m1508a());
    }

    /* JADX INFO: renamed from: f */
    public final void m1532f(EnumC0555p enumC0555p) {
        EnumC0555p enumC0555p2 = this.f2218d;
        if (enumC0555p2 == enumC0555p) {
            return;
        }
        if (enumC0555p2 == EnumC0555p.INITIALIZED && enumC0555p == EnumC0555p.DESTROYED) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + enumC0555p + ", but was " + this.f2218d + " in component " + this.f2219e.get()).toString());
        }
        this.f2218d = enumC0555p;
        if (this.f2221g || this.f2220f != 0) {
            this.f2222h = true;
            return;
        }
        this.f2221g = true;
        m1534h();
        this.f2221g = false;
        if (this.f2218d == EnumC0555p.DESTROYED) {
            this.f2217c = new C11576a();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m1533g(EnumC0555p state) {
        AbstractC6405j.m14278f(state, "state");
        m1530d("setCurrentState");
        m1532f(state);
    }

    /* JADX INFO: renamed from: h */
    public final void m1534h() {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.f2219e.get();
        if (lifecycleOwner == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            C11576a c11576a = this.f2217c;
            if (c11576a.f44817d != 0) {
                C11578c c11578c = c11576a.f44814a;
                AbstractC6405j.m14275c(c11578c);
                EnumC0555p enumC0555p = ((C0571x) c11578c.f44808b).f2213a;
                C11578c c11578c2 = this.f2217c.f44815b;
                AbstractC6405j.m14275c(c11578c2);
                EnumC0555p enumC0555p2 = ((C0571x) c11578c2.f44808b).f2213a;
                if (enumC0555p == enumC0555p2 && this.f2218d == enumC0555p2) {
                    break;
                }
                this.f2222h = false;
                EnumC0555p enumC0555p3 = this.f2218d;
                C11578c c11578c3 = this.f2217c.f44814a;
                AbstractC6405j.m14275c(c11578c3);
                int iCompareTo = enumC0555p3.compareTo(((C0571x) c11578c3.f44808b).f2213a);
                ArrayList arrayList = this.f2223i;
                if (iCompareTo < 0) {
                    C11576a c11576a2 = this.f2217c;
                    C11577b c11577b = new C11577b(c11576a2.f44815b, c11576a2.f44814a, 1);
                    c11576a2.f44816c.put(c11577b, Boolean.FALSE);
                    while (c11577b.hasNext() && !this.f2222h) {
                        Map.Entry entry = (Map.Entry) c11577b.next();
                        AbstractC6405j.m14277e(entry, "next()");
                        InterfaceC0569w interfaceC0569w = (InterfaceC0569w) entry.getKey();
                        C0571x c0571x = (C0571x) entry.getValue();
                        while (c0571x.f2213a.compareTo(this.f2218d) > 0 && !this.f2222h && this.f2217c.f44803e.containsKey(interfaceC0569w)) {
                            C0549m c0549m = EnumC0553o.Companion;
                            EnumC0555p enumC0555p4 = c0571x.f2213a;
                            c0549m.getClass();
                            EnumC0553o enumC0553oM1505a = C0549m.m1505a(enumC0555p4);
                            if (enumC0553oM1505a == null) {
                                throw new IllegalStateException("no event down from " + c0571x.f2213a);
                            }
                            arrayList.add(enumC0553oM1505a.m1508a());
                            c0571x.m1528a(lifecycleOwner, enumC0553oM1505a);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                C11578c c11578c4 = this.f2217c.f44815b;
                if (!this.f2222h && c11578c4 != null && this.f2218d.compareTo(((C0571x) c11578c4.f44808b).f2213a) > 0) {
                    C11576a c11576a3 = this.f2217c;
                    c11576a3.getClass();
                    C11579d c11579d = new C11579d(c11576a3);
                    c11576a3.f44816c.put(c11579d, Boolean.FALSE);
                    while (c11579d.hasNext() && !this.f2222h) {
                        Map.Entry entry2 = (Map.Entry) c11579d.next();
                        InterfaceC0569w interfaceC0569w2 = (InterfaceC0569w) entry2.getKey();
                        C0571x c0571x2 = (C0571x) entry2.getValue();
                        while (c0571x2.f2213a.compareTo(this.f2218d) < 0 && !this.f2222h && this.f2217c.f44803e.containsKey(interfaceC0569w2)) {
                            arrayList.add(c0571x2.f2213a);
                            C0549m c0549m2 = EnumC0553o.Companion;
                            EnumC0555p enumC0555p5 = c0571x2.f2213a;
                            c0549m2.getClass();
                            EnumC0553o enumC0553oM1506b = C0549m.m1506b(enumC0555p5);
                            if (enumC0553oM1506b == null) {
                                throw new IllegalStateException("no event up from " + c0571x2.f2213a);
                            }
                            c0571x2.m1528a(lifecycleOwner, enumC0553oM1506b);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f2222h = false;
        this.f2224j.setValue(this.f2218d);
    }
}
