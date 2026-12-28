package ac;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: ac.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0227m implements Iterator {

    /* JADX INFO: renamed from: a */
    public Iterator f690a;

    /* JADX INFO: renamed from: b */
    public Iterator f691b;

    /* JADX INFO: renamed from: c */
    public Iterator f692c;

    /* JADX INFO: renamed from: d */
    public ArrayDeque f693d;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        while (true) {
            Iterator it2 = this.f691b;
            it2.getClass();
            if (it2.hasNext()) {
                return true;
            }
            while (true) {
                Iterator it3 = this.f692c;
                if (it3 != null && it3.hasNext()) {
                    it = this.f692c;
                    break;
                }
                ArrayDeque arrayDeque = this.f693d;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    it = null;
                    break;
                }
                this.f692c = (Iterator) this.f693d.removeFirst();
            }
            this.f692c = it;
            if (it == null) {
                return false;
            }
            Iterator it4 = (Iterator) it.next();
            this.f691b = it4;
            if (it4 instanceof C0227m) {
                C0227m c0227m = (C0227m) it4;
                this.f691b = c0227m.f691b;
                if (this.f693d == null) {
                    this.f693d = new ArrayDeque();
                }
                this.f693d.addFirst(this.f692c);
                if (c0227m.f693d != null) {
                    while (!c0227m.f693d.isEmpty()) {
                        this.f693d.addFirst((Iterator) c0227m.f693d.removeLast());
                    }
                }
                this.f692c = c0227m.f692c;
            }
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Iterator it = this.f691b;
        this.f690a = it;
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        Iterator it = this.f690a;
        if (it == null) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        it.remove();
        this.f690a = null;
    }
}
