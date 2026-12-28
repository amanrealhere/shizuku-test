package lc;

import java.util.Collection;
import java.util.TreeMap;
import p342oc.C7869q;

/* JADX INFO: renamed from: lc.v */
/* JADX INFO: loaded from: classes.dex */
public final class C6723v extends AbstractC6721t {

    /* JADX INFO: renamed from: f */
    public final TreeMap f29305f;

    public C6723v(C6703f c6703f) {
        super("method_ids", c6703f, 4);
        this.f29305f = new TreeMap();
    }

    @Override // lc.AbstractC6698c0
    /* JADX INFO: renamed from: c */
    public final Collection mo14831c() {
        return this.f29305f.values();
    }

    /* JADX INFO: renamed from: l */
    public final int m14863l(C7869q c7869q) {
        if (c7869q == null) {
            throw new NullPointerException("ref == null");
        }
        m14843f();
        C6722u c6722u = (C6722u) this.f29305f.get(c7869q);
        if (c6722u != null) {
            return c6722u.m14857e();
        }
        throw new IllegalArgumentException("not found");
    }

    /* JADX INFO: renamed from: m */
    public final void m14864m(C7869q c7869q) {
        if (c7869q == null) {
            throw new NullPointerException("method == null");
        }
        m14844g();
        TreeMap treeMap = this.f29305f;
        if (((C6722u) treeMap.get(c7869q)) == null) {
            treeMap.put(c7869q, new C6722u(c7869q));
        }
    }
}
