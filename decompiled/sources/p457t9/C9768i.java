package p457t9;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: t9.i */
/* JADX INFO: loaded from: classes.dex */
public final class C9768i extends AbstractC9765f {

    /* JADX INFO: renamed from: c */
    public final transient C9771l f40151c;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f40152d;

    /* JADX INFO: renamed from: e */
    public final transient int f40153e;

    public C9768i(C9771l c9771l, Object[] objArr, int i11) {
        this.f40151c = c9771l;
        this.f40152d = objArr;
        this.f40153e = i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f40151c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // p457t9.AbstractC9760a
    /* JADX INFO: renamed from: e */
    public final int mo19005e(Object[] objArr) {
        AbstractC9763d c9767h = this.f40146b;
        if (c9767h == null) {
            c9767h = new C9767h(this);
            this.f40146b = c9767h;
        }
        return c9767h.mo19005e(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AbstractC9763d c9767h = this.f40146b;
        if (c9767h == null) {
            c9767h = new C9767h(this);
            this.f40146b = c9767h;
        }
        return c9767h.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f40153e;
    }
}
