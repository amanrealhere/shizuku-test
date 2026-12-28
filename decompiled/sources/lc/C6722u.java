package lc;

import java.util.TreeMap;
import p342oc.AbstractC7868p;
import p342oc.C7869q;
import p373pc.C8216a;

/* JADX INFO: renamed from: lc.u */
/* JADX INFO: loaded from: classes.dex */
public final class C6722u extends AbstractC6720s {
    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: a */
    public final void mo14818a(C6703f c6703f) {
        c6703f.f29278f.m14837p(this.f29298b);
        C6696b0 c6696b0 = c6703f.f29277e;
        AbstractC7868p abstractC7868p = this.f29304c;
        c6696b0.m14836o(abstractC7868p.f32738b.f32741a);
        C6696b0 c6696b1 = c6703f.f29279g;
        C8216a c8216a = ((C7869q) abstractC7868p).f32739c;
        TreeMap treeMap = (TreeMap) c6696b1.f29249g;
        if (c8216a == null) {
            throw new NullPointerException("prototype == null");
        }
        c6696b1.m14844g();
        if (((C6694a0) treeMap.get(c8216a)) == null) {
            treeMap.put(c8216a, new C6694a0(c8216a));
        }
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: b */
    public final EnumC6718q mo14819b() {
        return EnumC6718q.TYPE_METHOD_ID_ITEM;
    }

    @Override // lc.AbstractC6720s
    /* JADX INFO: renamed from: h */
    public final int mo14853h(C6703f c6703f) {
        C6696b0 c6696b0 = c6703f.f29279g;
        C8216a c8216a = ((C7869q) this.f29304c).f32739c;
        if (c8216a == null) {
            c6696b0.getClass();
            throw new NullPointerException("prototype == null");
        }
        c6696b0.m14843f();
        C6694a0 c6694a0 = (C6694a0) ((TreeMap) c6696b0.f29249g).get(c8216a);
        if (c6694a0 != null) {
            return c6694a0.m14857e();
        }
        throw new IllegalArgumentException("not found");
    }

    @Override // lc.AbstractC6720s
    /* JADX INFO: renamed from: i */
    public final String mo14854i() {
        return "proto_idx";
    }
}
