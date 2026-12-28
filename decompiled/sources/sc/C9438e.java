package sc;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p430rr.RunnableC9043k0;
import p545x9.AbstractC11914v8;
import p545x9.AbstractC11926w8;
import p548xc.InterfaceC12015a;
import p548xc.InterfaceC12016b;
import p581yc.InterfaceC12799a;

/* JADX INFO: renamed from: sc.e */
/* JADX INFO: loaded from: classes.dex */
public final class C9438e extends AbstractC11914v8 {

    /* JADX INFO: renamed from: d */
    public final C9443j f38846d;

    /* JADX INFO: renamed from: a */
    public final HashMap f38843a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f38844b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f38845c = new HashMap();

    /* JADX INFO: renamed from: e */
    public final AtomicReference f38847e = new AtomicReference();

    public C9438e(Executor executor, ArrayList arrayList, ArrayList arrayList2) {
        C9443j c9443j = new C9443j(executor);
        this.f38846d = c9443j;
        ArrayList<C9434a> arrayList3 = new ArrayList();
        arrayList3.add(C9434a.m18595b(c9443j, C9443j.class, InterfaceC12016b.class, InterfaceC12015a.class));
        arrayList3.add(C9434a.m18595b(this, C9438e.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C9434a c9434a = (C9434a) it.next();
            if (c9434a != null) {
                arrayList3.add(c9434a);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((InterfaceC12799a) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(componentRegistrar.mo3816a());
                        it3.remove();
                    }
                } catch (C9444k e2) {
                    it3.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e2);
                }
            }
            if (this.f38843a.isEmpty()) {
                AbstractC11926w8.m21313a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.f38843a.keySet());
                arrayList6.addAll(arrayList3);
                AbstractC11926w8.m21313a(arrayList6);
            }
            for (final C9434a c9434a2 : arrayList3) {
                this.f38843a.put(c9434a2, new C9445l(new InterfaceC12799a(this, c9434a2) { // from class: sc.c

                    /* JADX INFO: renamed from: a */
                    public final C9438e f38838a;

                    /* JADX INFO: renamed from: b */
                    public final C9434a f38839b;

                    {
                        this.f38838a = this;
                        this.f38839b = c9434a2;
                    }

                    @Override // p581yc.InterfaceC12799a
                    public final Object get() {
                        C9434a c9434a3 = this.f38839b;
                        return c9434a3.f38836d.mo11427w(new C9450q(c9434a3, this.f38838a));
                    }
                }));
            }
            arrayList5.addAll(m18600g(arrayList3));
            arrayList5.addAll(m18601h());
            m18599f();
        }
        Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            ((Runnable) it4.next()).run();
        }
        Boolean bool = (Boolean) this.f38847e.get();
        if (bool != null) {
            m18598e(this.f38843a, bool.booleanValue());
        }
    }

    @Override // p545x9.AbstractC11914v8
    /* JADX INFO: renamed from: b */
    public final synchronized InterfaceC12799a mo18596b(Class cls) {
        return (InterfaceC12799a) this.f38844b.get(cls);
    }

    @Override // p545x9.AbstractC11914v8
    /* JADX INFO: renamed from: d */
    public final synchronized InterfaceC12799a mo18597d(Class cls) {
        C9446m c9446m = (C9446m) this.f38845c.get(cls);
        if (c9446m != null) {
            return c9446m;
        }
        return C9437d.f38840b;
    }

    /* JADX INFO: renamed from: e */
    public final void m18598e(HashMap map, boolean z9) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            C9434a c9434a = (C9434a) entry.getKey();
            c9434a.getClass();
        }
        C9443j c9443j = this.f38846d;
        synchronized (c9443j) {
            try {
                arrayDeque = c9443j.f38856a;
                if (arrayDeque != null) {
                    c9443j.f38856a = null;
                } else {
                    arrayDeque = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw AbstractC2834b.m8490g(it);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m18599f() {
        for (C9434a c9434a : this.f38843a.keySet()) {
            for (C9441h c9441h : c9434a.f38834b) {
                if (c9441h.f38854b == 2 && !this.f38845c.containsKey(c9441h.f38853a)) {
                    HashMap map = this.f38845c;
                    Class cls = c9441h.f38853a;
                    Set set = Collections.EMPTY_SET;
                    C9446m c9446m = new C9446m();
                    c9446m.f38862b = null;
                    c9446m.f38861a = Collections.newSetFromMap(new ConcurrentHashMap());
                    c9446m.f38861a.addAll(set);
                    map.put(cls, c9446m);
                } else if (this.f38844b.containsKey(c9441h.f38853a)) {
                    continue;
                } else {
                    int i11 = c9441h.f38854b;
                    if (i11 == 1) {
                        throw new C9442i("Unsatisfied dependency for component " + c9434a + ": " + c9441h.f38853a, 12);
                    }
                    if (i11 != 2) {
                        HashMap map2 = this.f38844b;
                        Class cls2 = c9441h.f38853a;
                        C9447n c9447n = C9447n.f38863a;
                        C9437d c9437d = C9437d.f38841c;
                        C9448o c9448o = new C9448o();
                        c9448o.f38864a = c9447n;
                        c9448o.f38865b = c9437d;
                        map2.put(cls2, c9448o);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final ArrayList m18600g(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C9434a c9434a = (C9434a) it.next();
            if (c9434a.f38835c == 0) {
                InterfaceC12799a interfaceC12799a = (InterfaceC12799a) this.f38843a.get(c9434a);
                for (Class cls : c9434a.f38833a) {
                    HashMap map = this.f38844b;
                    if (map.containsKey(cls)) {
                        arrayList2.add(new RunnableC9043k0(19, (C9448o) ((InterfaceC12799a) map.get(cls)), interfaceC12799a, false));
                    } else {
                        map.put(cls, interfaceC12799a);
                    }
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: h */
    public final ArrayList m18601h() {
        HashMap map = this.f38845c;
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : this.f38843a.entrySet()) {
            C9434a c9434a = (C9434a) entry.getKey();
            if (c9434a.f38835c != 0) {
                InterfaceC12799a interfaceC12799a = (InterfaceC12799a) entry.getValue();
                for (Class cls : c9434a.f38833a) {
                    if (!map2.containsKey(cls)) {
                        map2.put(cls, new HashSet());
                    }
                    ((Set) map2.get(cls)).add(interfaceC12799a);
                }
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (map.containsKey(entry2.getKey())) {
                C9446m c9446m = (C9446m) map.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new RunnableC9043k0(20, c9446m, (InterfaceC12799a) it.next(), false));
                }
            } else {
                Class cls2 = (Class) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                C9446m c9446m2 = new C9446m();
                c9446m2.f38862b = null;
                c9446m2.f38861a = Collections.newSetFromMap(new ConcurrentHashMap());
                c9446m2.f38861a.addAll(set);
                map.put(cls2, c9446m2);
            }
        }
        return arrayList;
    }
}
