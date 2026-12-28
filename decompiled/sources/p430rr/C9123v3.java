package p430rr;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0230p;
import ac.C0231q;
import dz.AbstractC4080c;
import io.grpc.internal.PickFirstLoadBalancerProvider;
import java.net.SocketAddress;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import p180h0.C5201a;
import p312n1.C7441d;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8652o0;
import p403qr.AbstractC8675w;
import p403qr.C8606a;
import p403qr.C8640k0;
import p403qr.C8643l0;
import p403qr.C8646m0;
import p403qr.C8648n;
import p403qr.C8649n0;
import p403qr.C8668t1;
import p403qr.C8672v;
import p403qr.EnumC8645m;
import p403qr.InterfaceC8655p0;
import p403qr.RunnableC8683y1;
import p578y9.AbstractC12580pf;
import q00.C8473c;

/* JADX INFO: renamed from: rr.v3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9123v3 extends AbstractC8618d {

    /* JADX INFO: renamed from: x */
    public static final Logger f37868x = Logger.getLogger(C9123v3.class.getName());

    /* JADX INFO: renamed from: y */
    public static final boolean f37869y;

    /* JADX INFO: renamed from: j */
    public final boolean f37870j;

    /* JADX INFO: renamed from: k */
    public final AbstractC8618d f37871k;

    /* JADX INFO: renamed from: l */
    public final HashMap f37872l;

    /* JADX INFO: renamed from: m */
    public final C5201a f37873m;

    /* JADX INFO: renamed from: n */
    public int f37874n;

    /* JADX INFO: renamed from: o */
    public boolean f37875o;

    /* JADX INFO: renamed from: p */
    public C8473c f37876p;

    /* JADX INFO: renamed from: q */
    public EnumC8645m f37877q;

    /* JADX INFO: renamed from: r */
    public EnumC8645m f37878r;

    /* JADX INFO: renamed from: s */
    public boolean f37879s;

    /* JADX INFO: renamed from: t */
    public final C9035j f37880t;

    /* JADX INFO: renamed from: u */
    public C9126w0 f37881u;

    /* JADX INFO: renamed from: v */
    public C8473c f37882v;

    /* JADX INFO: renamed from: w */
    public final boolean f37883w;

    static {
        Logger logger = AbstractC9023h1.f37425a;
        f37869y = AbstractC8675w.m17843a("GRPC_EXPERIMENTAL_PF_WEIGHTED_SHUFFLING", true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public C9123v3(AbstractC8618d abstractC8618d) {
        boolean z9;
        Logger logger = AbstractC9023h1.f37425a;
        if (AbstractC8675w.m17843a("GRPC_SERIALIZE_RETRIES", false)) {
            z9 = false;
        } else {
            boolean z11 = PickFirstLoadBalancerProvider.f25851k;
            if (AbstractC8675w.m17843a("GRPC_PF_USE_HAPPY_EYEBALLS", false)) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        this.f37870j = z9;
        this.f37872l = new HashMap();
        C0216b c0216b = AbstractC0220f.f671b;
        C0231q c0231q = C0231q.f701e;
        C5201a c5201a = new C5201a(4);
        c5201a.f24284b = 0;
        c5201a.f24285c = z9;
        c5201a.m12671o(c0231q);
        this.f37873m = c5201a;
        this.f37874n = 0;
        this.f37875o = true;
        this.f37876p = null;
        EnumC8645m enumC8645m = EnumC8645m.IDLE;
        this.f37877q = enumC8645m;
        this.f37878r = enumC8645m;
        this.f37879s = true;
        this.f37880t = new C9035j(6);
        this.f37882v = null;
        this.f37883w = AbstractC8675w.m17843a("GRPC_SERIALIZE_RETRIES", false);
        this.f37871k = abstractC8618d;
    }

    /* JADX INFO: renamed from: Q */
    public static AbstractList m18433Q(List list, Random random) {
        if (!f37869y) {
            ArrayList arrayList = new ArrayList(list);
            Collections.shuffle(arrayList, random);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C8672v c8672v = (C8672v) it.next();
            Long l11 = (Long) c8672v.f36470b.f36291a.get(C8672v.f36468g);
            if (l11 == null) {
                l11 = 1L;
            }
            arrayList2.add(new C9116u3(c8672v, Math.pow(random.nextDouble(), 1.0d / l11.longValue())));
        }
        Collections.sort(arrayList2, Collections.reverseOrder());
        return new C0230p(arrayList2, new C7441d(16));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0092  */
    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: G */
    public final void mo17701G() {
        C5201a c5201a = this.f37873m;
        if (c5201a.m12668h() && this.f37877q != EnumC8645m.SHUTDOWN && this.f37882v == null) {
            SocketAddress socketAddressM12666e = c5201a.m12666e();
            HashMap map = this.f37872l;
            C9109t3 c9109t3 = (C9109t3) map.get(socketAddressM12666e);
            boolean z9 = this.f37883w;
            if (c9109t3 == null) {
                if (!c5201a.m12668h()) {
                    throw new IllegalStateException("Index is off the end of the address group list");
                }
                C8606a c8606a = ((C9088q3) ((List) c5201a.f24286d).get(c5201a.f24284b)).f37689a;
                C9081p3 c9081p3 = new C9081p3(this);
                C8640k0 c8640k0 = new C8640k0();
                c8640k0.f36392b = C8606a.f36290b;
                c8640k0.f36393c = C8640k0.f36390d;
                c8640k0.m17779c(AbstractC4080c.m11523a(new C8672v(socketAddressM12666e, c8606a)));
                c8640k0.m17777a(AbstractC8618d.f36339e, c9081p3);
                c8640k0.m17777a(AbstractC8618d.f36340f, Boolean.valueOf(z9));
                AbstractC8618d abstractC8618dMo17708i = this.f37871k.mo17708i(c8640k0.m17778b());
                if (abstractC8618dMo17708i == null) {
                    f37868x.warning("Was not able to create subchannel for " + socketAddressM12666e);
                    throw new IllegalStateException("Can't create subchannel");
                }
                final C9109t3 c9109t4 = new C9109t3(abstractC8618dMo17708i, EnumC8645m.IDLE);
                c9081p3.f37660b = c9109t4;
                map.put(socketAddressM12666e, c9109t4);
                C8606a attributes = abstractC8618dMo17708i.getAttributes();
                if (this.f37879s) {
                    c9109t4.f37735d = C8648n.m17816a(EnumC8645m.READY);
                } else {
                    if (attributes.f36291a.get(AbstractC8618d.f36341g) == null) {
                        c9109t4.f37735d = C8648n.m17816a(EnumC8645m.READY);
                    }
                }
                abstractC8618dMo17708i.mo17704L(new InterfaceC8655p0() { // from class: rr.m3
                    @Override // p403qr.InterfaceC8655p0
                    /* JADX INFO: renamed from: a */
                    public final void mo17819a(C8648n c8648n) {
                        C9123v3 c9123v3 = this.f37593a;
                        AbstractC8618d abstractC8618d = c9123v3.f37871k;
                        C5201a c5201a2 = c9123v3.f37873m;
                        EnumC8645m enumC8645m = c8648n.f36413a;
                        HashMap map2 = c9123v3.f37872l;
                        C9109t3 c9109t5 = c9109t4;
                        AbstractC8618d abstractC8618d2 = c9109t5.f37732a;
                        if (c9109t5 == map2.get((SocketAddress) abstractC8618d2.m17709j().f36469a.get(0)) && enumC8645m != EnumC8645m.SHUTDOWN) {
                            EnumC8645m enumC8645m2 = EnumC8645m.IDLE;
                            if (enumC8645m == enumC8645m2 && c9109t5.f37733b == EnumC8645m.READY) {
                                abstractC8618d.mo17700E();
                            }
                            C9109t3.m18409a(c9109t5, enumC8645m);
                            EnumC8645m enumC8645m3 = c9123v3.f37877q;
                            EnumC8645m enumC8645m4 = EnumC8645m.TRANSIENT_FAILURE;
                            if (enumC8645m3 == enumC8645m4 || c9123v3.f37878r == enumC8645m4) {
                                if (enumC8645m == EnumC8645m.CONNECTING) {
                                    return;
                                }
                                if (enumC8645m == enumC8645m2) {
                                    c9123v3.mo17701G();
                                    return;
                                }
                            }
                            int i11 = AbstractC9067n3.f37627a[enumC8645m.ordinal()];
                            if (i11 == 1) {
                                c5201a2.f24284b = 0;
                                c9123v3.f37877q = enumC8645m2;
                                c9123v3.mo17706N(enumC8645m2, new C9102s3(c9123v3, c9123v3));
                                return;
                            }
                            if (i11 == 2) {
                                EnumC8645m enumC8645m5 = EnumC8645m.CONNECTING;
                                c9123v3.f37877q = enumC8645m5;
                                if ((!c9123v3.f37870j && !c5201a2.m12668h()) || (c5201a2.m12668h() && !map2.containsKey(c5201a2.m12666e()))) {
                                    c5201a2.m12669m((SocketAddress) abstractC8618d2.m17709j().f36469a.get(0));
                                }
                                c9123v3.mo17706N(enumC8645m5, new C8643l0(C8646m0.m17813b("pick_first: attempting to connect")));
                                return;
                            }
                            if (i11 == 3) {
                                C8473c c8473c = c9123v3.f37882v;
                                if (c8473c != null) {
                                    c8473c.m17574i();
                                    c9123v3.f37882v = null;
                                }
                                c9123v3.f37881u = null;
                                C8473c c8473c2 = c9123v3.f37876p;
                                if (c8473c2 != null) {
                                    c8473c2.m17574i();
                                    c9123v3.f37876p = null;
                                }
                                for (C9109t3 c9109t6 : map2.values()) {
                                    if (!c9109t6.f37732a.equals(abstractC8618d2)) {
                                        c9109t6.f37732a.mo17702I();
                                    }
                                }
                                map2.clear();
                                EnumC8645m enumC8645m6 = EnumC8645m.READY;
                                C9109t3.m18409a(c9109t5, enumC8645m6);
                                map2.put((SocketAddress) abstractC8618d2.m17709j().f36469a.get(0), c9109t5);
                                c5201a2.m12669m((SocketAddress) abstractC8618d2.m17709j().f36469a.get(0));
                                c9123v3.f37877q = enumC8645m6;
                                c9123v3.m18437S(c9109t5);
                                return;
                            }
                            if (i11 != 4) {
                                throw new IllegalArgumentException("Unsupported state:" + enumC8645m);
                            }
                            if (c5201a2.m12668h() && map2.get(c5201a2.m12666e()) == c9109t5) {
                                if (c5201a2.m12667f()) {
                                    C8473c c8473c3 = c9123v3.f37876p;
                                    if (c8473c3 != null) {
                                        c8473c3.m17574i();
                                        c9123v3.f37876p = null;
                                    }
                                    c9123v3.mo17701G();
                                } else if (map2.size() >= ((List) c5201a2.f24286d).size()) {
                                    c9123v3.m18434O();
                                } else {
                                    c5201a2.f24284b = 0;
                                    c9123v3.mo17701G();
                                }
                            }
                            if (map2.size() < ((List) c5201a2.f24286d).size()) {
                                return;
                            }
                            Iterator it = map2.values().iterator();
                            while (it.hasNext()) {
                                if (!((C9109t3) it.next()).f37734c) {
                                    return;
                                }
                            }
                            EnumC8645m enumC8645m7 = EnumC8645m.TRANSIENT_FAILURE;
                            c9123v3.f37877q = enumC8645m7;
                            c9123v3.mo17706N(enumC8645m7, new C8643l0(C8646m0.m17812a(c8648n.f36414b)));
                            int i12 = c9123v3.f37874n + 1;
                            c9123v3.f37874n = i12;
                            if (i12 >= ((List) c5201a2.f24286d).size() || c9123v3.f37875o) {
                                c9123v3.f37875o = false;
                                c9123v3.f37874n = 0;
                                abstractC8618d.mo17700E();
                            }
                        }
                    }
                });
                c9109t3 = c9109t4;
            }
            AbstractC8618d abstractC8618d = c9109t3.f37732a;
            int i11 = AbstractC9067n3.f37627a[c9109t3.f37733b.ordinal()];
            if (i11 == 1) {
                abstractC8618d.mo17701G();
                C9109t3.m18409a(c9109t3, EnumC8645m.CONNECTING);
                m18435P();
            } else {
                if (i11 == 2) {
                    m18435P();
                    return;
                }
                if (i11 != 4) {
                    return;
                }
                if (!z9) {
                    c5201a.m12667f();
                    mo17701G();
                } else if (!c5201a.m12668h()) {
                    m18434O();
                } else {
                    abstractC8618d.mo17701G();
                    C9109t3.m18409a(c9109t3, EnumC8645m.CONNECTING);
                }
            }
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: I */
    public final void mo17702I() {
        Level level = Level.FINE;
        HashMap map = this.f37872l;
        f37868x.log(level, "Shutting down, currently have {} subchannels created", Integer.valueOf(map.size()));
        EnumC8645m enumC8645m = EnumC8645m.SHUTDOWN;
        this.f37877q = enumC8645m;
        this.f37878r = enumC8645m;
        C8473c c8473c = this.f37876p;
        if (c8473c != null) {
            c8473c.m17574i();
            this.f37876p = null;
        }
        C8473c c8473c2 = this.f37882v;
        if (c8473c2 != null) {
            c8473c2.m17574i();
            this.f37882v = null;
        }
        this.f37881u = null;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((C9109t3) it.next()).f37732a.mo17702I();
        }
        map.clear();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: N */
    public final void mo17706N(EnumC8645m enumC8645m, AbstractC8652o0 abstractC8652o0) {
        if (enumC8645m == this.f37878r && (enumC8645m == EnumC8645m.IDLE || enumC8645m == EnumC8645m.CONNECTING)) {
            return;
        }
        this.f37878r = enumC8645m;
        this.f37871k.mo17706N(enumC8645m, abstractC8652o0);
    }

    /* JADX INFO: renamed from: O */
    public final void m18434O() {
        if (this.f37883w && this.f37882v == null) {
            if (this.f37881u == null) {
                this.f37880t.getClass();
                this.f37881u = C9035j.m18357d();
            }
            long jM18438a = this.f37881u.m18438a();
            AbstractC8618d abstractC8618d = this.f37871k;
            this.f37882v = abstractC8618d.mo17715p().m17847c(new RunnableC9074o3(this, 0), jM18438a, TimeUnit.NANOSECONDS, abstractC8618d.mo17713n());
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m18435P() {
        if (this.f37870j) {
            C8473c c8473c = this.f37876p;
            if (c8473c != null) {
                RunnableC8683y1 runnableC8683y1 = (RunnableC8683y1) c8473c.f35952c;
                if (!runnableC8683y1.f36490c && !runnableC8683y1.f36489b) {
                    return;
                }
            }
            AbstractC8618d abstractC8618d = this.f37871k;
            this.f37876p = abstractC8618d.mo17715p().m17847c(new RunnableC9074o3(this, 1), 250L, TimeUnit.MILLISECONDS, abstractC8618d.mo17713n());
        }
    }

    /* JADX INFO: renamed from: R */
    public final boolean m18436R(AbstractC0220f abstractC0220f) {
        HashMap map = this.f37872l;
        HashSet<SocketAddress> hashSet = new HashSet(map.keySet());
        HashSet hashSet2 = new HashSet();
        C0216b c0216bListIterator = abstractC0220f.listIterator(0);
        while (c0216bListIterator.hasNext()) {
            hashSet2.addAll(((C8672v) c0216bListIterator.next()).f36469a);
        }
        for (SocketAddress socketAddress : hashSet) {
            if (!hashSet2.contains(socketAddress)) {
                ((C9109t3) map.remove(socketAddress)).f37732a.mo17702I();
            }
        }
        return hashSet.isEmpty();
    }

    /* JADX INFO: renamed from: S */
    public final void m18437S(C9109t3 c9109t3) {
        C8648n c8648n;
        EnumC8645m enumC8645m;
        EnumC8645m enumC8645m2 = c9109t3.f37733b;
        EnumC8645m enumC8645m3 = EnumC8645m.READY;
        if (enumC8645m2 != enumC8645m3) {
            return;
        }
        if (this.f37879s || (enumC8645m = (c8648n = c9109t3.f37735d).f36413a) == enumC8645m3) {
            AbstractC8618d abstractC8618d = c9109t3.f37732a;
            AbstractC12580pf.m22112i(abstractC8618d, "subchannel");
            mo17706N(enumC8645m3, new C8643l0(new C8646m0(abstractC8618d, C8668t1.f36449e, false)));
            return;
        }
        EnumC8645m enumC8645m4 = EnumC8645m.TRANSIENT_FAILURE;
        if (enumC8645m == enumC8645m4) {
            mo17706N(enumC8645m4, new C8643l0(C8646m0.m17812a(c8648n.f36414b)));
        } else if (this.f37878r != enumC8645m4) {
            mo17706N(enumC8645m, new C8643l0(C8646m0.m17813b("health check state: " + c9109t3.f37735d.f36413a)));
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: f */
    public final C8668t1 mo17707f(C8649n0 c8649n0) {
        if (this.f37877q == EnumC8645m.SHUTDOWN) {
            return C8668t1.f36455k.m17841h("Already shut down");
        }
        C8606a c8606a = c8649n0.f36416b;
        List<C8672v> list = c8649n0.f36415a;
        Boolean bool = (Boolean) c8606a.f36291a.get(AbstractC8618d.f36342h);
        this.f37879s = bool == null || !bool.booleanValue();
        if (list.isEmpty()) {
            C8668t1 c8668t1M17841h = C8668t1.f36457m.m17841h("NameResolver returned no usable address. addrs=" + list + ", attrs=" + c8606a);
            mo17716r(c8668t1M17841h);
            return c8668t1M17841h;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C8672v) it.next()) == null) {
                C8668t1 c8668t1M17841h2 = C8668t1.f36457m.m17841h("NameResolver returned address list with null endpoint. addrs=" + list + ", attrs=" + c8606a);
                mo17716r(c8668t1M17841h2);
                return c8668t1M17841h2;
            }
        }
        this.f37875o = true;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (C8672v c8672v : list) {
            ArrayList arrayList2 = new ArrayList();
            for (SocketAddress socketAddress : c8672v.f36469a) {
                if (hashSet.add(socketAddress)) {
                    arrayList2.add(socketAddress);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new C8672v(arrayList2, c8672v.f36470b));
            }
        }
        Object obj = c8649n0.f36417c;
        AbstractList abstractListM18433Q = arrayList;
        if (obj instanceof C9095r3) {
            Boolean bool2 = ((C9095r3) obj).f37709a;
            abstractListM18433Q = arrayList;
            if (bool2 != null) {
                abstractListM18433Q = arrayList;
                if (bool2.booleanValue()) {
                    abstractListM18433Q = m18433Q(arrayList, new Random());
                }
            }
        }
        AbstractC0220f abstractC0220fM522s = AbstractC0220f.m522s(abstractListM18433Q);
        EnumC8645m enumC8645m = this.f37877q;
        EnumC8645m enumC8645m2 = EnumC8645m.READY;
        C5201a c5201a = this.f37873m;
        if (enumC8645m == enumC8645m2 || (enumC8645m == EnumC8645m.CONNECTING && (!this.f37870j || c5201a.m12668h()))) {
            SocketAddress socketAddressM12666e = c5201a.m12666e();
            c5201a.m12671o(abstractC0220fM522s);
            if (c5201a.m12669m(socketAddressM12666e)) {
                AbstractC8618d abstractC8618d = ((C9109t3) this.f37872l.get(socketAddressM12666e)).f37732a;
                if (!c5201a.m12668h()) {
                    throw new IllegalStateException("Index is past the end of the address group list");
                }
                C9088q3 c9088q3 = (C9088q3) ((List) c5201a.f24286d).get(c5201a.f24284b);
                abstractC8618d.mo17705M(Collections.singletonList(new C8672v(c9088q3.f37690b, c9088q3.f37689a)));
                m18436R(abstractC0220fM522s);
                return C8668t1.f36449e;
            }
        } else {
            c5201a.m12671o(abstractC0220fM522s);
        }
        if (m18436R(abstractC0220fM522s)) {
            EnumC8645m enumC8645m3 = EnumC8645m.CONNECTING;
            this.f37877q = enumC8645m3;
            mo17706N(enumC8645m3, new C8643l0(C8646m0.m17813b("pick_first: address list updated")));
        }
        EnumC8645m enumC8645m4 = this.f37877q;
        if (enumC8645m4 == enumC8645m2) {
            EnumC8645m enumC8645m5 = EnumC8645m.IDLE;
            this.f37877q = enumC8645m5;
            mo17706N(enumC8645m5, new C9102s3(this, this));
        } else if (enumC8645m4 == EnumC8645m.CONNECTING || enumC8645m4 == EnumC8645m.TRANSIENT_FAILURE) {
            C8473c c8473c = this.f37876p;
            if (c8473c != null) {
                c8473c.m17574i();
                this.f37876p = null;
            }
            mo17701G();
        }
        return C8668t1.f36449e;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: r */
    public final void mo17716r(C8668t1 c8668t1) {
        if (this.f37877q == EnumC8645m.SHUTDOWN) {
            return;
        }
        HashMap map = this.f37872l;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((C9109t3) it.next()).f37732a.mo17702I();
        }
        map.clear();
        C0216b c0216b = AbstractC0220f.f671b;
        this.f37873m.m12671o(C0231q.f701e);
        EnumC8645m enumC8645m = EnumC8645m.TRANSIENT_FAILURE;
        this.f37877q = enumC8645m;
        mo17706N(enumC8645m, new C8643l0(C8646m0.m17812a(c8668t1)));
    }
}
