package p610zc;

import bd.C1108d;
import cd.AbstractC1644g;
import cd.AbstractC1679r1;
import cd.C1629b;
import cd.C1630b0;
import cd.C1635d;
import cd.C1646g1;
import cd.C1647h;
import cd.C1649h1;
import cd.C1651i0;
import cd.C1656k;
import cd.C1657k0;
import cd.C1659l;
import cd.C1669o0;
import cd.C1671p;
import cd.C1690x;
import cd.C1694z;
import cd.InterfaceC1676q1;
import gd.C5130a;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import p016an.C0275a;
import p147fd.AbstractC4733f;
import p147fd.C4732e;

/* JADX INFO: renamed from: zc.l */
/* JADX INFO: loaded from: classes.dex */
public final class C13108l {

    /* JADX INFO: renamed from: q */
    public static final C13105i f48292q = C13105i.f48274d;

    /* JADX INFO: renamed from: r */
    public static final EnumC13103h f48293r = EnumC13103h.IDENTITY;

    /* JADX INFO: renamed from: s */
    public static final EnumC13098e0 f48294s = EnumC13098e0.DOUBLE;

    /* JADX INFO: renamed from: t */
    public static final EnumC13098e0 f48295t = EnumC13098e0.LAZILY_PARSED_NUMBER;

    /* JADX INFO: renamed from: u */
    public static final C0275a f48296u;

    /* JADX INFO: renamed from: v */
    public static final C1671p f48297v;

    /* JADX INFO: renamed from: w */
    public static final C13108l f48298w;

    /* JADX INFO: renamed from: x */
    public static final List f48299x;

    /* JADX INFO: renamed from: a */
    public final C1108d f48300a = C1108d.f4941c;

    /* JADX INFO: renamed from: b */
    public final EnumC13120x f48301b = EnumC13120x.DEFAULT;

    /* JADX INFO: renamed from: c */
    public EnumC13103h f48302c = f48293r;

    /* JADX INFO: renamed from: d */
    public final HashMap f48303d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final ArrayList f48304e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final ArrayList f48305f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final int f48306g = 2;

    /* JADX INFO: renamed from: h */
    public final int f48307h = 2;

    /* JADX INFO: renamed from: i */
    public boolean f48308i = false;

    /* JADX INFO: renamed from: j */
    public final boolean f48309j = true;

    /* JADX INFO: renamed from: k */
    public C13105i f48310k = f48292q;

    /* JADX INFO: renamed from: l */
    public EnumC13122z f48311l = null;

    /* JADX INFO: renamed from: m */
    public final boolean f48312m = true;

    /* JADX INFO: renamed from: n */
    public final EnumC13098e0 f48313n = f48294s;

    /* JADX INFO: renamed from: o */
    public final EnumC13098e0 f48314o = f48295t;

    /* JADX INFO: renamed from: p */
    public final ArrayDeque f48315p = new ArrayDeque();

    static {
        C0275a c0275a = new C0275a(Collections.EMPTY_MAP, true, Collections.EMPTY_LIST);
        f48296u = c0275a;
        C1671p c1671p = new C1671p(c0275a);
        f48297v = c1671p;
        C13108l c13108l = new C13108l();
        f48298w = c13108l;
        f48299x = c13108l.m22582a(c0275a, c1671p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static List m22581b(AbstractCollection abstractCollection) {
        if (abstractCollection.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        if (abstractCollection.size() == 1) {
            return Collections.singletonList(abstractCollection instanceof List ? ((List) abstractCollection).get(0) : abstractCollection.iterator().next());
        }
        return Collections.unmodifiableList(Arrays.asList(abstractCollection.toArray()));
    }

    /* JADX INFO: renamed from: a */
    public final List m22582a(C0275a c0275a, C1671p c1671p) {
        C1690x c1690x;
        C1646g1 c1646g1;
        C1646g1 c1646g2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(AbstractC1679r1.f6672E);
        EnumC13098e0 enumC13098e0 = EnumC13098e0.DOUBLE;
        int i11 = 1;
        EnumC13098e0 enumC13098e1 = this.f48313n;
        if (enumC13098e1 == enumC13098e0) {
            c1690x = C1630b0.f6580c;
        } else {
            C1690x c1690x2 = C1630b0.f6580c;
            c1690x = new C1690x(1, enumC13098e1);
        }
        arrayList.add(c1690x);
        arrayList.add(this.f48300a);
        ArrayList arrayList2 = this.f48304e;
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            Collections.reverse(arrayList3);
            arrayList.addAll(arrayList3);
        }
        ArrayList arrayList4 = this.f48305f;
        if (!arrayList4.isEmpty()) {
            ArrayList arrayList5 = new ArrayList(arrayList4);
            Collections.reverse(arrayList5);
            arrayList.addAll(arrayList5);
        }
        boolean z9 = AbstractC4733f.f23074a;
        int i12 = 0;
        C1659l.b bVar = null;
        int i13 = this.f48306g;
        int i14 = this.f48307h;
        if (i13 != 2 || i14 != 2) {
            C1646g1 c1646g3 = new C1646g1(i12, Date.class, new C1647h(AbstractC1644g.f6599b, i13, i14));
            if (z9) {
                C4732e c4732e = AbstractC4733f.f23076c;
                c4732e.getClass();
                c1646g2 = new C1646g1(i12, c4732e.f6600a, new C1647h(c4732e, i13, i14));
                C4732e c4732e2 = AbstractC4733f.f23075b;
                c4732e2.getClass();
                c1646g1 = new C1646g1(i12, c4732e2.f6600a, new C1647h(c4732e2, i13, i14));
            } else {
                c1646g1 = null;
                c1646g2 = null;
            }
            arrayList.add(c1646g3);
            if (z9) {
                arrayList.add(c1646g2);
                arrayList.add(c1646g1);
            }
        }
        arrayList.add(AbstractC1679r1.f6694u);
        arrayList.add(AbstractC1679r1.f6680g);
        arrayList.add(AbstractC1679r1.f6677d);
        arrayList.add(AbstractC1679r1.f6678e);
        arrayList.add(AbstractC1679r1.f6679f);
        AbstractC13102g0 abstractC13102g0Mo22598a = this.f48301b.mo22598a();
        arrayList.add(new C1649h1(Long.TYPE, Long.class, abstractC13102g0Mo22598a));
        arrayList.add(new C1649h1(Double.TYPE, Double.class, this.f48308i ? AbstractC1679r1.f6688o : AbstractC1679r1.f6689p));
        arrayList.add(new C1649h1(Float.TYPE, Float.class, this.f48308i ? AbstractC1679r1.f6686m : AbstractC1679r1.f6687n));
        EnumC13098e0 enumC13098e2 = EnumC13098e0.LAZILY_PARSED_NUMBER;
        EnumC13098e0 enumC13098e3 = this.f48314o;
        arrayList.add(enumC13098e3 == enumC13098e2 ? C1694z.f6715b : new C1690x(0, new C1694z(enumC13098e3)));
        arrayList.add(AbstractC1679r1.f6681h);
        arrayList.add(AbstractC1679r1.f6682i);
        Objects.requireNonNull(abstractC13102g0Mo22598a);
        arrayList.add(new C1646g1(i12, AtomicLong.class, new C1669o0(abstractC13102g0Mo22598a, 1).m22565a()));
        arrayList.add(new C1646g1(i12, AtomicLongArray.class, new C1669o0(abstractC13102g0Mo22598a, 0).m22565a()));
        arrayList.add(AbstractC1679r1.f6683j);
        arrayList.add(AbstractC1679r1.f6690q);
        arrayList.add(AbstractC1679r1.f6695v);
        arrayList.add(AbstractC1679r1.f6696w);
        arrayList.add(AbstractC1679r1.f6691r);
        arrayList.add(AbstractC1679r1.f6692s);
        arrayList.add(AbstractC1679r1.f6693t);
        arrayList.add(AbstractC1679r1.f6697x);
        arrayList.add(AbstractC1679r1.f6698y);
        arrayList.add(AbstractC1679r1.f6668A);
        arrayList.add(AbstractC1679r1.f6669B);
        arrayList.add(AbstractC1679r1.f6671D);
        arrayList.add(AbstractC1679r1.f6699z);
        arrayList.add(AbstractC1679r1.f6675b);
        arrayList.add(C1647h.f6607c);
        arrayList.add(AbstractC1679r1.f6670C);
        try {
            C1656k c1656k = C1659l.f6633a;
            ((C1659l) ((InterfaceC1676q1) C1659l.class.getDeclaredConstructor(null).newInstance(null))).getClass();
            bVar = C1659l.f6642j;
        } catch (LinkageError | ReflectiveOperationException unused) {
        }
        if (bVar != null) {
            arrayList.add(bVar);
        }
        arrayList.addAll(AbstractC4733f.f23077d);
        arrayList.add(C1629b.f6577c);
        arrayList.add(AbstractC1679r1.f6674a);
        arrayList.add(new C1635d(c0275a, i12));
        arrayList.add(new C1635d(c0275a, i11));
        arrayList.add(c1671p);
        arrayList.add(AbstractC1679r1.f6673F);
        arrayList.add(new C1651i0(c0275a, this.f48302c, this.f48300a, c1671p, m22581b(this.f48315p)));
        arrayList.trimToSize();
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final void m22583c(Class cls, InterfaceC13110n interfaceC13110n) {
        Objects.requireNonNull(interfaceC13110n);
        if (cls == Object.class) {
            throw new IllegalArgumentException("Cannot override built-in adapter for " + cls);
        }
        C5130a<?> c5130a = C5130a.get((Type) cls);
        C1657k0 c1657k0 = new C1657k0(interfaceC13110n, c5130a, c5130a.getType() == c5130a.getRawType());
        ArrayList arrayList = this.f48304e;
        arrayList.add(c1657k0);
        if (interfaceC13110n instanceof AbstractC13102g0) {
            C1646g1 c1646g1 = AbstractC1679r1.f6674a;
            arrayList.add(new C1646g1(2, C5130a.get((Type) cls), (AbstractC13102g0) interfaceC13110n));
        }
    }
}
