package lc;

import java.util.Collection;
import java.util.TreeMap;
import p342oc.C7860h;

/* JADX INFO: renamed from: lc.l */
/* JADX INFO: loaded from: classes.dex */
public final class C6713l extends AbstractC6721t {

    /* JADX INFO: renamed from: f */
    public final TreeMap f29297f;

    public C6713l(C6703f c6703f) {
        super("field_ids", c6703f, 4);
        this.f29297f = new TreeMap();
    }

    @Override // lc.AbstractC6698c0
    /* JADX INFO: renamed from: c */
    public final Collection mo14831c() {
        return this.f29297f.values();
    }

    /* JADX INFO: renamed from: l */
    public final int m14855l(C7860h c7860h) {
        if (c7860h == null) {
            throw new NullPointerException("ref == null");
        }
        m14843f();
        C6712k c6712k = (C6712k) this.f29297f.get(c7860h);
        if (c6712k != null) {
            return c6712k.m14857e();
        }
        throw new IllegalArgumentException("not found");
    }

    /* JADX INFO: renamed from: m */
    public final void m14856m(C7860h c7860h) {
        if (c7860h == null) {
            throw new NullPointerException("field == null");
        }
        m14844g();
        TreeMap treeMap = this.f29297f;
        if (((C6712k) treeMap.get(c7860h)) == null) {
            treeMap.put(c7860h, new C6712k(c7860h));
        }
    }
}
