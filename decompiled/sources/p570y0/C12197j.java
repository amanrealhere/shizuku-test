package p570y0;

import java.util.Iterator;
import mu.AbstractC7310a;

/* JADX INFO: renamed from: y0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C12197j extends AbstractC7310a {

    /* JADX INFO: renamed from: a */
    public final C12190c f46176a;

    public C12197j(C12190c c12190c) {
        this.f46176a = c12190c;
    }

    @Override // mu.AbstractC7310a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f46176a.containsValue(obj);
    }

    @Override // mu.AbstractC7310a
    /* JADX INFO: renamed from: e */
    public final int mo13558e() {
        C12190c c12190c = this.f46176a;
        c12190c.getClass();
        return c12190c.f46164b;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        C12198k c12198k = this.f46176a.f46163a;
        AbstractC12199l[] abstractC12199lArr = new AbstractC12199l[8];
        for (int i11 = 0; i11 < 8; i11++) {
            abstractC12199lArr[i11] = new C12200m(2);
        }
        return new C12196i(c12198k, abstractC12199lArr);
    }
}
