package p578y9;

import java.util.Iterator;

/* JADX INFO: renamed from: y9.a0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12296a0 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Iterator f46599a;

    public AbstractC12296a0(Iterator it) {
        it.getClass();
        this.f46599a = it;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo21834a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f46599a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return mo21834a(this.f46599a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f46599a.remove();
    }
}
