package p522w9;

import ac.C0222h;
import android.os.SystemClock;
import com.google.protobuf.EnumC1814f0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import md.EnumC7258m;
import p334o2.C7783n;
import p430rr.RunnableC8972a;
import p504vm.C10762a;
import p522w9.C11150kb;
import p522w9.C11195n;
import p578y9.C12385f;
import p578y9.C12456j;
import p578y9.C12491kg;
import p578y9.C12638t1;
import p578y9.EnumC12684vb;
import p611zd.C13123a;
import r50.C8886s;
import td.C9790e;

/* JADX INFO: renamed from: w9.ug */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC11343ug implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44212a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f44213b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f44214c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Enum f44215d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f44216e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f44217f;

    public /* synthetic */ RunnableC11343ug(Object obj, Enum r5, Object obj2, long j11, Object obj3, int i11) {
        this.f44212a = i11;
        this.f44214c = obj;
        this.f44215d = r5;
        this.f44216e = obj2;
        this.f44213b = j11;
        this.f44217f = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f44212a) {
            case 0:
                final C11379wg c11379wg = (C11379wg) this.f44214c;
                final EnumC11095hc enumC11095hc = (EnumC11095hc) this.f44215d;
                C11381x0 c11381x0 = (C11381x0) this.f44216e;
                final C7783n c7783n = (C7783n) this.f44217f;
                HashMap map = c11379wg.f44252j;
                if (!map.containsKey(enumC11095hc)) {
                    map.put(enumC11095hc, new C11252q());
                }
                C11252q c11252q = (C11252q) map.get(enumC11095hc);
                Long lValueOf = Long.valueOf(this.f44213b);
                C11380x c11380x = c11252q.f44102c;
                Collection collection = (Collection) c11380x.get(c11381x0);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(lValueOf)) {
                        throw new AssertionError("New Collection violated the Collection spec");
                    }
                    c11380x.put(c11381x0, arrayList);
                } else {
                    collection.add(lValueOf);
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (c11379wg.m20639d(enumC11095hc, jElapsedRealtime)) {
                    c11379wg.f44251i.put(enumC11095hc, Long.valueOf(jElapsedRealtime));
                    EnumC7258m.zza.execute(new Runnable() { // from class: w9.tg
                        @Override // java.lang.Runnable
                        public final void run() {
                            C11379wg c11379wg2 = c11379wg;
                            HashMap map2 = c11379wg2.f44252j;
                            EnumC11095hc enumC11095hc2 = enumC11095hc;
                            C11252q c11252q2 = (C11252q) map2.get(enumC11095hc2);
                            if (c11252q2 != null) {
                                for (Object obj : (C11082h) c11252q2.m20521b()) {
                                    Object arrayList2 = (Collection) c11252q2.f44102c.get(obj);
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList(3);
                                    }
                                    List list = (List) arrayList2;
                                    ArrayList arrayList3 = new ArrayList(list instanceof RandomAccess ? new C11157l(c11252q2, obj, list, null) : new C11195n(c11252q2, obj, list, (C11195n) null));
                                    Collections.sort(arrayList3);
                                    C11150kb c11150kb = new C11150kb();
                                    Iterator it = arrayList3.iterator();
                                    long jLongValue = 0;
                                    while (it.hasNext()) {
                                        jLongValue += ((Long) it.next()).longValue();
                                    }
                                    c11150kb.f43980c = Long.valueOf((jLongValue / ((long) arrayList3.size())) & Long.MAX_VALUE);
                                    c11150kb.f43978a = Long.valueOf(C11379wg.m20636a(arrayList3, 100.0d) & Long.MAX_VALUE);
                                    c11150kb.f43983f = Long.valueOf(C11379wg.m20636a(arrayList3, 75.0d) & Long.MAX_VALUE);
                                    c11150kb.f43982e = Long.valueOf(C11379wg.m20636a(arrayList3, 50.0d) & Long.MAX_VALUE);
                                    c11150kb.f43981d = Long.valueOf(C11379wg.m20636a(arrayList3, 25.0d) & Long.MAX_VALUE);
                                    c11150kb.f43979b = Long.valueOf(C11379wg.m20636a(arrayList3, 0.0d) & Long.MAX_VALUE);
                                    C11169lb c11169lb = new C11169lb(c11150kb);
                                    int size = arrayList3.size();
                                    C9790e c9790e = (C9790e) c7783n.f32546a;
                                    C11381x0 c11381x1 = (C11381x0) obj;
                                    C10762a c10762a = new C10762a(10);
                                    c10762a.f42936d = c9790e.f40191j ? EnumC11057fc.TYPE_THICK : EnumC11057fc.TYPE_THIN;
                                    C11272r0 c11272r0 = new C11272r0();
                                    c11272r0.f44139b = Integer.valueOf(size & EnumC1814f0.EDITION_MAX_VALUE);
                                    c11272r0.f44138a = c11381x1;
                                    c11272r0.f44140c = c11169lb;
                                    c10762a.f42939s = new C11399y0(c11272r0);
                                    EnumC7258m.zza.execute(new RunnableC8972a((Object) c11379wg2, (Object) new C0222h(c10762a, 0), (Enum) enumC11095hc2, c11379wg2.m20638c(), 5));
                                }
                                map2.remove(enumC11095hc2);
                            }
                        }
                    });
                    return;
                }
                return;
            default:
                final C12491kg c12491kg = (C12491kg) this.f44214c;
                final EnumC12684vb enumC12684vb = (EnumC12684vb) this.f44215d;
                C12638t1 c12638t1 = (C12638t1) this.f44216e;
                final C8886s c8886s = (C8886s) this.f44217f;
                HashMap map2 = c12491kg.f46805j;
                if (!map2.containsKey(enumC12684vb)) {
                    C12456j c12456j = new C12456j();
                    C12385f c12385f = new C12385f();
                    if (!c12456j.isEmpty()) {
                        throw new IllegalArgumentException();
                    }
                    c12385f.f46669c = c12456j;
                    map2.put(enumC12684vb, c12385f);
                }
                C12385f c12385f2 = (C12385f) map2.get(enumC12684vb);
                Long lValueOf2 = Long.valueOf(this.f44213b);
                C12456j c12456j2 = c12385f2.f46669c;
                Collection collection2 = (Collection) c12456j2.get(c12638t1);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(lValueOf2)) {
                        throw new AssertionError("New Collection violated the Collection spec");
                    }
                    c12456j2.put(c12638t1, arrayList2);
                } else {
                    collection2.add(lValueOf2);
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                if (c12491kg.m22004d(enumC12684vb, jElapsedRealtime2)) {
                    c12491kg.f46804i.put(enumC12684vb, Long.valueOf(jElapsedRealtime2));
                    EnumC7258m.zza.execute(new Runnable() { // from class: y9.hg
                        @Override // java.lang.Runnable
                        public final void run() {
                            C12491kg c12491kg2 = c12491kg;
                            HashMap map3 = c12491kg2.f46805j;
                            EnumC12684vb enumC12684vb2 = enumC12684vb;
                            C12385f c12385f3 = (C12385f) map3.get(enumC12684vb2);
                            if (c12385f3 != null) {
                                C12456j c12456j3 = c12385f3.f46669c;
                                C12295a c12295a = c12385f3.f46658a;
                                if (c12295a == null) {
                                    c12295a = new C12295a(c12385f3, c12456j3);
                                    c12385f3.f46658a = c12295a;
                                }
                                for (Object obj : c12295a) {
                                    Object arrayList3 = (Collection) c12456j3.get(obj);
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList(3);
                                    }
                                    List list = (List) arrayList3;
                                    ArrayList arrayList4 = new ArrayList(list instanceof RandomAccess ? new C12331c(c12385f3, obj, list, null) : new C11195n(c12385f3, obj, list, (C11195n) null));
                                    Collections.sort(arrayList4);
                                    C11150kb c11150kb = new C11150kb();
                                    Iterator it = arrayList4.iterator();
                                    long jLongValue = 0;
                                    while (it.hasNext()) {
                                        jLongValue += ((Long) it.next()).longValue();
                                    }
                                    c11150kb.f43980c = Long.valueOf((jLongValue / ((long) arrayList4.size())) & Long.MAX_VALUE);
                                    c11150kb.f43978a = Long.valueOf(C12491kg.m22001a(arrayList4, 100.0d) & Long.MAX_VALUE);
                                    c11150kb.f43983f = Long.valueOf(C12491kg.m22001a(arrayList4, 75.0d) & Long.MAX_VALUE);
                                    c11150kb.f43982e = Long.valueOf(C12491kg.m22001a(arrayList4, 50.0d) & Long.MAX_VALUE);
                                    c11150kb.f43981d = Long.valueOf(C12491kg.m22001a(arrayList4, 25.0d) & Long.MAX_VALUE);
                                    c11150kb.f43979b = Long.valueOf(C12491kg.m22001a(arrayList4, 0.0d) & Long.MAX_VALUE);
                                    C12307ab c12307ab = new C12307ab(c11150kb);
                                    int size = arrayList4.size();
                                    C13123a c13123a = (C13123a) c8886s.f37036a;
                                    C12638t1 c12638t2 = (C12638t1) obj;
                                    C10762a c10762a = new C10762a(11);
                                    c10762a.f42936d = c13123a.f48325h.mo565g() ? EnumC12648tb.TYPE_THICK : EnumC12648tb.TYPE_THIN;
                                    C12422h0 c12422h0 = new C12422h0();
                                    c12422h0.f46714b = Integer.valueOf(size & EnumC1814f0.EDITION_MAX_VALUE);
                                    c12422h0.f46713a = c12638t2;
                                    c12422h0.f46715c = c12307ab;
                                    c10762a.f42939s = new C12656u1(c12422h0);
                                    EnumC7258m.zza.execute(new RunnableC8972a((Object) c12491kg2, (Object) new C0222h(c10762a, 0, (byte) 0), (Enum) enumC12684vb2, c12491kg2.m22003c(), 7));
                                }
                                map3.remove(enumC12684vb2);
                            }
                        }
                    });
                    return;
                }
                return;
        }
    }
}
