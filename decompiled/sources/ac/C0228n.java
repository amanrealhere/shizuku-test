package ac;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: ac.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0228n extends AbstractC0239y {

    /* JADX INFO: renamed from: b */
    public final Object f694b;

    /* JADX INFO: renamed from: c */
    public boolean f695c;

    public C0228n(Object obj) {
        super(0);
        this.f694b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f695c;
    }

    @Override // ac.AbstractC0239y, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (this.f695c) {
            throw new NoSuchElementException();
        }
        this.f695c = true;
        return this.f694b;
    }
}
