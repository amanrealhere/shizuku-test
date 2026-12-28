package p594yr;

import ac.C0216b;
import ac.C0224j;
import ac.C0226l;
import ac.C0227m;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import dz.AbstractC4088k;
import io.grpc.internal.PickFirstLoadBalancerProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import p306m8.C7238b;
import p403qr.AbstractC8618d;
import p403qr.C8606a;
import p403qr.C8643l0;
import p403qr.C8646m0;
import p403qr.C8649n0;
import p403qr.C8668t1;
import p403qr.C8672v;
import p403qr.EnumC8645m;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: yr.k */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12860k extends AbstractC8618d {

    /* JADX INFO: renamed from: o */
    public static final Logger f47582o = Logger.getLogger(AbstractC12860k.class.getName());

    /* JADX INFO: renamed from: p */
    public static final int f47583p = new Random().nextInt();

    /* JADX INFO: renamed from: k */
    public final AbstractC8618d f47585k;

    /* JADX INFO: renamed from: l */
    public boolean f47586l;

    /* JADX INFO: renamed from: n */
    public EnumC8645m f47588n;

    /* JADX INFO: renamed from: j */
    public ArrayList f47584j = new ArrayList(0);

    /* JADX INFO: renamed from: m */
    public final PickFirstLoadBalancerProvider f47587m = new PickFirstLoadBalancerProvider();

    public AbstractC12860k(AbstractC8618d abstractC8618d) {
        this.f47585k = abstractC8618d;
        f47582o.log(Level.FINE, "Created");
    }

    /* JADX INFO: renamed from: O */
    public static LinkedHashMap m22355O(C8649n0 c8649n0) {
        List<C8672v> list = c8649n0.f36415a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC4088k.m11529a(list.size()));
        for (C8672v c8672v : list) {
            C7238b c7238bM17817a = c8649n0.m17817a();
            c7238bM17817a.f30697b = Collections.singletonList(c8672v);
            C8606a c8606a = C8606a.f36290b;
            Boolean bool = Boolean.TRUE;
            IdentityHashMap identityHashMap = new IdentityHashMap(c8606a.f36291a.size() + 1);
            identityHashMap.putAll(c8606a.f36291a);
            identityHashMap.put(AbstractC8618d.f36342h, bool);
            c7238bM17817a.f30698c = new C8606a(identityHashMap);
            c7238bM17817a.f30699d = null;
            linkedHashMap.put(new C12859j(c8672v), c7238bM17817a.m15558j());
        }
        return linkedHashMap;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: I */
    public final void mo17702I() {
        Level level = Level.FINE;
        Logger logger = f47582o;
        logger.log(level, "Shutdown");
        for (C12848a0 c12848a0 : this.f47584j) {
            c12848a0.f47549b.mo17702I();
            c12848a0.f47550c = EnumC8645m.SHUTDOWN;
            logger.log(Level.FINE, "Child balancer {0} deleted", c12848a0.f47548a);
        }
        this.f47584j.clear();
    }

    /* JADX INFO: renamed from: P */
    public final C8668t1 m22356P(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC4088k.m11529a(this.f47584j.size()));
        for (C12848a0 c12848a0 : this.f47584j) {
            linkedHashMap2.put(c12848a0.f47548a, c12848a0);
        }
        C8668t1 c8668t1 = C8668t1.f36449e;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            C12848a0 c12848a1 = (C12848a0) linkedHashMap2.remove(entry.getKey());
            if (c12848a1 == null) {
                C12852c0 c12852c0 = (C12852c0) this;
                c12848a1 = new C12848a0(c12852c0, entry.getKey(), c12852c0.f47587m);
            }
            arrayList.add(c12848a1);
        }
        int size = arrayList.isEmpty() ? 0 : (int) ((((long) f47583p) & SeslTokenColorPrimitives.basic_token_gray_white) % (SeslTokenColorPrimitives.basic_token_gray_white & ((long) arrayList.size())));
        AbstractC12580pf.m22108e(size >= 0, "number to skip cannot be negative");
        C0224j c0224j = new C0224j(arrayList, size, 0);
        AbstractC12580pf.m22108e(size >= 0, "limit is negative");
        Iterable[] iterableArr = {c0224j, new C0224j(arrayList, size, 1)};
        for (int i11 = 0; i11 < 2; i11++) {
            iterableArr[i11].getClass();
        }
        C0216b c0216b = new C0216b(iterableArr.length, iterableArr);
        C0227m c0227m = new C0227m();
        c0227m.f691b = C0226l.f688e;
        c0227m.f692c = c0216b;
        while (c0227m.hasNext()) {
            C12848a0 c12848a2 = (C12848a0) c0227m.next();
            C8649n0 c8649n0 = (C8649n0) linkedHashMap.get(c12848a2.f47548a);
            if (c8649n0 != null) {
                C8668t1 c8668t1Mo17707f = c12848a2.f47549b.mo17707f(c8649n0);
                if (!c8668t1Mo17707f.m17839f()) {
                    c8668t1 = c8668t1Mo17707f;
                }
            }
        }
        this.f47584j = arrayList;
        mo22350Q();
        for (C12848a0 c12848a3 : linkedHashMap2.values()) {
            c12848a3.f47549b.mo17702I();
            c12848a3.f47550c = EnumC8645m.SHUTDOWN;
            f47582o.log(Level.FINE, "Child balancer {0} deleted", c12848a3.f47548a);
        }
        return c8668t1;
    }

    /* JADX INFO: renamed from: Q */
    public abstract void mo22350Q();

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: f */
    public final C8668t1 mo17707f(C8649n0 c8649n0) {
        f47582o.log(Level.FINE, "Received resolution result: {0}", c8649n0);
        try {
            this.f47586l = true;
            LinkedHashMap linkedHashMapM22355O = m22355O(c8649n0);
            if (!linkedHashMapM22355O.isEmpty()) {
                return m22356P(linkedHashMapM22355O);
            }
            C8668t1 c8668t1M17841h = C8668t1.f36457m.m17841h("NameResolver returned no usable address. " + c8649n0);
            mo17716r(c8668t1M17841h);
            return c8668t1M17841h;
        } finally {
            this.f47586l = false;
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: r */
    public final void mo17716r(C8668t1 c8668t1) {
        if (this.f47588n != EnumC8645m.READY) {
            this.f47585k.mo17706N(EnumC8645m.TRANSIENT_FAILURE, new C8643l0(C8646m0.m17812a(c8668t1)));
        }
    }
}
