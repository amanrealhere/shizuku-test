package lc;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import p342oc.C7872t;
import p342oc.C7873u;
import p373pc.C8218c;

/* JADX INFO: renamed from: lc.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6696b0 extends AbstractC6708h0 {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f29248f;

    /* JADX INFO: renamed from: g */
    public final Object f29249g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6696b0(C6703f c6703f, int i11) {
        super("proto_ids", c6703f, 4);
        this.f29248f = i11;
        switch (i11) {
            case 1:
                super("string_ids", c6703f, 4);
                this.f29249g = new TreeMap();
                break;
            case 2:
                super("type_ids", c6703f, 4);
                this.f29249g = new TreeMap();
                break;
            case 3:
                super(null, c6703f, 4);
                C6714m c6714m = new C6714m();
                c6714m.m14859g(0);
                this.f29249g = Collections.singletonList(c6714m);
                break;
            default:
                this.f29249g = new TreeMap();
                break;
        }
    }

    /* JADX INFO: renamed from: r */
    private final void m14830r() {
    }

    @Override // lc.AbstractC6698c0
    /* JADX INFO: renamed from: c */
    public final Collection mo14831c() {
        switch (this.f29248f) {
            case 0:
                return ((TreeMap) this.f29249g).values();
            case 1:
                return ((TreeMap) this.f29249g).values();
            case 2:
                return ((TreeMap) this.f29249g).values();
            default:
                return (List) this.f29249g;
        }
    }

    @Override // lc.AbstractC6708h0
    /* JADX INFO: renamed from: k */
    public final void mo14832k() {
        switch (this.f29248f) {
            case 0:
                Iterator it = ((TreeMap) this.f29249g).values().iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    ((C6694a0) it.next()).m14859g(i11);
                    i11++;
                }
                break;
            case 1:
                Iterator it2 = ((TreeMap) this.f29249g).values().iterator();
                int i12 = 0;
                while (it2.hasNext()) {
                    ((C6702e0) it2.next()).m14859g(i12);
                    i12++;
                }
                break;
            case 2:
                Iterator it3 = ((TreeMap) this.f29249g).values().iterator();
                int i13 = 0;
                while (it3.hasNext()) {
                    ((C6704f0) it3.next()).m14859g(i13);
                    i13++;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: l */
    public int m14833l(C7872t c7872t) {
        if (c7872t == null) {
            throw new NullPointerException("string == null");
        }
        m14843f();
        C6702e0 c6702e0 = (C6702e0) ((TreeMap) this.f29249g).get(c7872t);
        if (c6702e0 != null) {
            return c6702e0.m14857e();
        }
        throw new IllegalArgumentException("not found");
    }

    /* JADX INFO: renamed from: m */
    public int m14834m(C7873u c7873u) {
        if (c7873u != null) {
            return m14835n(c7873u.f32748a);
        }
        throw new NullPointerException("type == null");
    }

    /* JADX INFO: renamed from: n */
    public int m14835n(C8218c c8218c) {
        if (c8218c == null) {
            throw new NullPointerException("type == null");
        }
        m14843f();
        C6704f0 c6704f0 = (C6704f0) ((TreeMap) this.f29249g).get(c8218c);
        if (c6704f0 != null) {
            return c6704f0.m14857e();
        }
        throw new IllegalArgumentException("not found: " + c8218c);
    }

    /* JADX INFO: renamed from: o */
    public void m14836o(C7872t c7872t) {
        C6702e0 c6702e0 = new C6702e0(c7872t);
        TreeMap treeMap = (TreeMap) this.f29249g;
        m14844g();
        if (((C6702e0) treeMap.get(c7872t)) != null) {
            return;
        }
        treeMap.put(c7872t, c6702e0);
    }

    /* JADX INFO: renamed from: p */
    public void m14837p(C7873u c7873u) {
        TreeMap treeMap = (TreeMap) this.f29249g;
        if (c7873u == null) {
            throw new NullPointerException("type == null");
        }
        m14844g();
        C8218c c8218c = c7873u.f32748a;
        if (((C6704f0) treeMap.get(c8218c)) == null) {
            treeMap.put(c8218c, new C6704f0(c7873u));
        }
    }

    /* JADX INFO: renamed from: q */
    public void m14838q(C8218c c8218c) {
        TreeMap treeMap = (TreeMap) this.f29249g;
        if (c8218c == null) {
            throw new NullPointerException("type == null");
        }
        m14844g();
        if (((C6704f0) treeMap.get(c8218c)) == null) {
            treeMap.put(c8218c, new C6704f0(new C7873u(c8218c)));
        }
    }
}
