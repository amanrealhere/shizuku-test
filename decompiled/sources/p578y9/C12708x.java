package p578y9;

import java.util.Iterator;
import java.util.Map;
import p474u9.C10077c;

/* JADX INFO: renamed from: y9.x */
/* JADX INFO: loaded from: classes.dex */
public final class C12708x extends AbstractC12564p {

    /* JADX INFO: renamed from: c */
    public final transient C10077c f47139c;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f47140d;

    /* JADX INFO: renamed from: e */
    public final transient int f47141e = 1;

    public C12708x(C10077c c10077c, Object[] objArr) {
        this.f47139c = c10077c;
        this.f47140d = objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f47139c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // p578y9.AbstractC12474k
    /* JADX INFO: renamed from: e */
    public final int mo21987e(Object[] objArr) {
        AbstractC12546o c12690w = this.f46877b;
        if (c12690w == null) {
            c12690w = new C12690w(this);
            this.f46877b = c12690w;
        }
        return c12690w.mo21987e(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AbstractC12546o c12690w = this.f46877b;
        if (c12690w == null) {
            c12690w = new C12690w(this);
            this.f46877b = c12690w;
        }
        return c12690w.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f47141e;
    }
}
