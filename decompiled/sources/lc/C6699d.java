package lc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.TreeMap;
import p342oc.C7873u;
import p373pc.C8217b;
import p373pc.C8218c;
import p373pc.InterfaceC8220e;
import p392qc.AbstractC8564e;

/* JADX INFO: renamed from: lc.d */
/* JADX INFO: loaded from: classes.dex */
public final class C6699d extends AbstractC6708h0 {

    /* JADX INFO: renamed from: f */
    public final TreeMap f29263f;

    /* JADX INFO: renamed from: g */
    public ArrayList f29264g;

    public C6699d(C6703f c6703f) {
        super("class_defs", c6703f, 4);
        this.f29263f = new TreeMap();
        this.f29264g = null;
    }

    @Override // lc.AbstractC6698c0
    /* JADX INFO: renamed from: c */
    public final Collection mo14831c() {
        ArrayList arrayList = this.f29264g;
        return arrayList != null ? arrayList : this.f29263f.values();
    }

    @Override // lc.AbstractC6708h0
    /* JADX INFO: renamed from: k */
    public final void mo14832k() {
        TreeMap treeMap = this.f29263f;
        int size = treeMap.size();
        this.f29264g = new ArrayList(size);
        Iterator it = treeMap.keySet().iterator();
        int iM14848l = 0;
        while (it.hasNext()) {
            iM14848l = m14848l((C8218c) it.next(), iM14848l, size - iM14848l);
        }
    }

    /* JADX INFO: renamed from: l */
    public final int m14848l(C8218c c8218c, int i11, int i12) {
        C6697c c6697c = (C6697c) this.f29263f.get(c8218c);
        if (c6697c == null || c6697c.f29299a >= 0) {
            return i11;
        }
        if (i12 < 0) {
            throw new RuntimeException("class circularity with " + c8218c);
        }
        int i13 = i12 - 1;
        C7873u c7873u = c6697c.f29254d;
        if (c7873u != null) {
            i11 = m14848l(c7873u.f32748a, i11, i13);
        }
        C6706g0 c6706g0 = c6697c.f29255e;
        InterfaceC8220e interfaceC8220e = c6706g0 == null ? C8217b.f34662c : c6706g0.f29290e;
        int length = ((AbstractC8564e) interfaceC8220e).f36185b.length;
        for (int i14 = 0; i14 < length; i14++) {
            i11 = m14848l(interfaceC8220e.getType(i14), i11, i13);
        }
        c6697c.m14859g(i11);
        this.f29264g.add(c6697c);
        return i11 + 1;
    }
}
