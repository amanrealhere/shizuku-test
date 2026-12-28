package p492v0;

import bv.InterfaceC1205a;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: v0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C10628c implements ListIterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final Object f42453a;

    /* JADX INFO: renamed from: b */
    public int f42454b;

    public C10628c(int i11, List list) {
        this.f42453a = list;
        this.f42454b = i11;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f42453a.add(this.f42454b, obj);
        this.f42454b++;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f42454b < this.f42453a.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f42454b > 0;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i11 = this.f42454b;
        this.f42454b = i11 + 1;
        return this.f42453a.get(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f42454b;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final Object previous() {
        int i11 = this.f42454b - 1;
        this.f42454b = i11;
        return this.f42453a.get(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f42454b - 1;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i11 = this.f42454b - 1;
        this.f42454b = i11;
        this.f42453a.remove(i11);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f42453a.set(this.f42454b, obj);
    }
}
