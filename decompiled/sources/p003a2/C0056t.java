package p003a2;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.AbstractC6419x;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p021ay.C0904m;
import p021ay.InterfaceC0898k;
import p031b8.AbstractC1084g;
import p042c2.AbstractC1440j1;
import p042c2.AbstractC1442k0;
import p042c2.C1423e;
import p042c2.C1432h;
import p042c2.C1433h0;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.C1448m0;
import p042c2.C1470t1;
import p042c2.InterfaceC1441k;
import p076cs.AbstractC3539m;
import p080d1.AbstractC3690a0;
import p080d1.C3718x;
import p081d2.AbstractC3722a;
import p081d2.C3736d1;
import p081d2.C3790r;
import p108e0.C4153v0;
import p108e0.C4155w0;
import p135f1.AbstractC4520m;
import p135f1.C4509b;
import p135f1.C4511d;
import p135f1.C4514g;
import p135f1.C4516i;
import p135f1.InterfaceC4517j;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4961i;
import p163g0.AbstractC4978q0;
import p163g0.C4949d;
import p163g0.C4982s0;
import p163g0.C4986u0;
import p299m1.C7048f0;
import p299m1.InterfaceC7062n;
import p355os.AbstractC7994r;
import p355os.C7973b0;
import p364p1.C8100b;
import p450t0.C9629d;
import p450t0.C9653k1;
import p450t0.C9663o;
import p450t0.EnumC9644h1;
import p450t0.InterfaceC9631d1;
import p492v0.C10631f;
import p494v2.C10646g;
import p494v2.C10648i;
import p494v2.EnumC10649j;
import p572y2.C12253j;
import p578y9.AbstractC12378ea;
import p600z.C12958y;
import ps.C8269o;

/* JADX INFO: renamed from: a2.t */
/* JADX INFO: loaded from: classes.dex */
public final class C0056t extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f109b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f110c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0056t(int i11, Object obj) {
        super(2);
        this.f109b = i11;
        this.f110c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x009c A[Catch: all -> 0x008f, LOOP:0: B:15:0x0057->B:32:0x009c, LOOP_END, TryCatch #0 {all -> 0x008f, blocks: (B:8:0x0034, B:10:0x0044, B:12:0x004a, B:15:0x0057, B:17:0x0067, B:19:0x0073, B:21:0x007c, B:23:0x0085, B:28:0x0091, B:29:0x0094, B:32:0x009c, B:42:0x00c1, B:33:0x009f, B:34:0x00a5, B:36:0x00ab, B:38:0x00b3, B:41:0x00bd), top: B:166:0x0034 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r1v12, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.lang.Object, kotlin.jvm.functions.Function3, kotlin.jvm.internal.k] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        Collection collectionM15744f0;
        InterfaceC0898k interfaceC0898kM18815t = null;
        int i11 = 1;
        switch (this.f109b) {
            case 0:
                C9663o c9663o = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    List list = (List) this.f110c;
                    int size = list.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        Function2 function2 = (Function2) list.get(i12);
                        int i13 = c9663o.f39893P;
                        InterfaceC1441k.f5830g.getClass();
                        C1435i c1435i = C1438j.f5800c;
                        c9663o.m18846T();
                        if (c9663o.f39892O) {
                            c9663o.m18867l(c1435i);
                        } else {
                            c9663o.m18858c0();
                        }
                        C1432h c1432h = C1438j.f5804g;
                        if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i13))) {
                            AbstractC0073a.m173y(i13, c9663o, i13, c1432h);
                        }
                        function2.invoke(c9663o, 0);
                        c9663o.m18871p(true);
                    }
                }
                return Unit.f28134a;
            case 1:
                InterfaceC7062n interfaceC7062n = (InterfaceC7062n) obj;
                C8100b c8100b = (C8100b) obj2;
                AbstractC1440j1 abstractC1440j1 = (AbstractC1440j1) this.f110c;
                C1433h0 c1433h0 = abstractC1440j1.f5812X;
                if (c1433h0.m3151F()) {
                    C1470t1 snapshotObserver = ((C3790r) AbstractC1442k0.m3248a(c1433h0)).getSnapshotObserver();
                    C7048f0 c7048f0 = AbstractC1440j1.f5807w2;
                    snapshotObserver.m3304a(abstractC1440j1, C1423e.f5716e, new C1448m0(abstractC1440j1, interfaceC7062n, c8100b, i11));
                    abstractC1440j1.f5828u2 = false;
                } else {
                    abstractC1440j1.f5828u2 = true;
                }
                return Unit.f28134a;
            case 2:
                String key = (String) obj;
                List values = (List) obj2;
                ?? r1 = (AbstractC6406k) this.f110c;
                AbstractC6405j.m14278f(key, "key");
                AbstractC6405j.m14278f(values, "values");
                List list2 = AbstractC7994r.f33901a;
                if (!"Content-Length".equals(key) && !"Content-Type".equals(key)) {
                    if (AbstractC3539m.f19332a.contains(key)) {
                        Iterator it = values.iterator();
                        while (it.hasNext()) {
                            r1.invoke(key, (String) it.next());
                        }
                    } else {
                        r1.invoke(key, AbstractC7332o.m15727O(values, "Cookie".equals(key) ? "; " : ",", null, null, null, 62));
                    }
                }
                return Unit.f28134a;
            case 3:
                String name = (String) obj;
                List values2 = (List) obj2;
                AbstractC6405j.m14278f(name, "name");
                AbstractC6405j.m14278f(values2, "values");
                ((AbstractC1084g) this.f110c).mo2546I(name, values2);
                return Unit.f28134a;
            case 4:
                Collection collection = (Set) obj;
                C3718x c3718x = (C3718x) this.f110c;
                AtomicReference atomicReference = c3718x.f19890b;
                do {
                    obj3 = atomicReference.get();
                    if (obj3 == null) {
                        collectionM15744f0 = collection;
                    } else if (obj3 instanceof Set) {
                        collectionM15744f0 = AbstractC7333p.m15780j(obj3, collection);
                    } else {
                        if (!(obj3 instanceof List)) {
                            C9629d.m18779t("Unexpected notification");
                            throw null;
                        }
                        collectionM15744f0 = AbstractC7332o.m15744f0((Collection) obj3, AbstractC7333p.m15779i(collection));
                    }
                } while (!atomicReference.compareAndSet(obj3, collectionM15744f0));
                if (C3718x.m11003a(c3718x)) {
                    c3718x.f19889a.invoke(new C0069z0(11, c3718x));
                }
                return Unit.f28134a;
            case 5:
                C9663o c9663o2 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o2.m18879x()) {
                    c9663o2.m18838L();
                } else {
                    ((AbstractC3722a) this.f110c).mo11007a(c9663o2, 0);
                }
                return Unit.f28134a;
            case 6:
                ((Number) obj2).intValue();
                ((C3736d1) this.f110c).mo11007a((C9663o) obj, C9629d.m18758P(1));
                return Unit.f28134a;
            case 7:
                float fFloatValue = ((Number) obj).floatValue();
                float fFloatValue2 = ((Number) obj2).floatValue();
                C4155w0 c4155w0 = (C4155w0) this.f110c;
                AbstractC0878d0.m2345C(c4155w0.m11933j0(), null, null, new C4153v0(c4155w0, fFloatValue, fFloatValue2, null), 3);
                return Boolean.TRUE;
            case 8:
                InterfaceC4519l interfaceC4519l = (InterfaceC4519l) obj;
                InterfaceC4519l interfaceC4519lM11935b = (InterfaceC4517j) obj2;
                C9663o c9663o3 = (C9663o) this.f110c;
                if (interfaceC4519lM11935b instanceof C4514g) {
                    ?? r5 = ((C4514g) interfaceC4519lM11935b).f22165c;
                    AbstractC6419x.m14300e(3, r5);
                    interfaceC4519lM11935b = AbstractC4520m.m11935b((InterfaceC4519l) r5.invoke(C4516i.f22167a, c9663o3, 0), c9663o3);
                }
                return interfaceC4519l.mo11932d(interfaceC4519lM11935b);
            case 9:
                return new C10646g(((C4511d) this.f110c).m11929a(0L, ((C10648i) obj).f42528a, (EnumC10649j) obj2));
            case 10:
                return new C10646g(AbstractC12378ea.m21897a(((C4509b) this.f110c).m11928a(0, (int) (((C10648i) obj).f42528a >> 32), (EnumC10649j) obj2), 0));
            case 11:
                String key2 = (String) obj;
                String value = (String) obj2;
                AbstractC6405j.m14278f(key2, "key");
                AbstractC6405j.m14278f(value, "value");
                List list3 = AbstractC7994r.f33901a;
                if (!key2.equals("Content-Length") && !key2.equals("Expect")) {
                    ((C8269o) this.f110c).m17368a(key2, value);
                }
                return Unit.f28134a;
            case 12:
                String key3 = (String) obj;
                List values3 = (List) obj2;
                AbstractC6405j.m14278f(key3, "key");
                AbstractC6405j.m14278f(values3, "values");
                ((C7973b0) this.f110c).f33857i.mo2546I(key3, values3);
                return Unit.f28134a;
            case 13:
                C9663o c9663o4 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o4.m18879x()) {
                    c9663o4.m18838L();
                } else {
                    C4949d c4949d = AbstractC4961i.f23487b;
                    Function3 function3 = (Function3) this.f110c;
                    C4516i c4516i = C4516i.f22167a;
                    C4982s0 c4982s0M12409a = AbstractC4978q0.m12409a(c4949d, c9663o4, 54);
                    int i14 = c9663o4.f39893P;
                    InterfaceC9631d1 interfaceC9631d1M18868m = c9663o4.m18868m();
                    InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(c4516i, c9663o4);
                    InterfaceC1441k.f5830g.getClass();
                    C1435i c1435i2 = C1438j.f5799b;
                    c9663o4.m18846T();
                    if (c9663o4.f39892O) {
                        c9663o4.m18867l(c1435i2);
                    } else {
                        c9663o4.m18858c0();
                    }
                    C9629d.m18755M(c4982s0M12409a, C1438j.f5803f, c9663o4);
                    C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o4);
                    C1432h c1432h2 = C1438j.f5804g;
                    if (c9663o4.f39892O || !AbstractC6405j.m14274b(c9663o4.m18834G(), Integer.valueOf(i14))) {
                        AbstractC0073a.m173y(i14, c9663o4, i14, c1432h2);
                    }
                    C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o4);
                    function3.invoke(C4986u0.f23553a, c9663o4, 6);
                    c9663o4.m18871p(true);
                }
                return Unit.f28134a;
            case 14:
                Set set = (Set) obj;
                C9653k1 c9653k1 = (C9653k1) this.f110c;
                synchronized (c9653k1.f39838b) {
                    try {
                        if (((EnumC9644h1) c9653k1.f39854r.getValue()).compareTo(EnumC9644h1.Idle) >= 0) {
                            C12958y c12958y = c9653k1.f39843g;
                            if (set instanceof C10631f) {
                                C12958y c12958y2 = ((C10631f) set).f42468a;
                                Object[] objArr = c12958y2.f47928b;
                                long[] jArr = c12958y2.f47927a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i15 = 0;
                                    while (true) {
                                        long j11 = jArr[i15];
                                        if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i16 = 8 - ((~(i15 - length)) >>> 31);
                                            for (int i17 = 0; i17 < i16; i17++) {
                                                if ((255 & j11) < 128) {
                                                    Object obj4 = objArr[(i15 << 3) + i17];
                                                    if (!(obj4 instanceof AbstractC3690a0) || ((AbstractC3690a0) obj4).m10916b(1)) {
                                                        c12958y.m22495a(obj4);
                                                    }
                                                }
                                                j11 >>= 8;
                                            }
                                            if (i16 == 8) {
                                                if (i15 != length) {
                                                    i15++;
                                                }
                                            }
                                        } else if (i15 != length) {
                                            i15++;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj5 : set) {
                                    if (!(obj5 instanceof AbstractC3690a0) || ((AbstractC3690a0) obj5).m10916b(1)) {
                                        c12958y.m22495a(obj5);
                                    }
                                }
                            }
                            interfaceC0898kM18815t = c9653k1.m18815t();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (interfaceC0898kM18815t != null) {
                    ((C0904m) interfaceC0898kM18815t).resumeWith(Unit.f28134a);
                }
                return Unit.f28134a;
            default:
                ((Number) obj2).intValue();
                ((C12253j) this.f110c).mo11007a((C9663o) obj, C9629d.m18758P(1));
                return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0056t(AbstractC3722a abstractC3722a, int i11, int i12) {
        super(2);
        this.f109b = i12;
        this.f110c = abstractC3722a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0056t(Function2 function2) {
        super(2);
        this.f109b = 2;
        this.f110c = (AbstractC6406k) function2;
    }
}
