package p080d1;

import bv.InterfaceC1205a;
import java.util.ListIterator;
import kotlin.jvm.internal.C6413r;

/* JADX INFO: renamed from: d1.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3694c0 implements ListIterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6413r f19798a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3696d0 f19799b;

    public C3694c0(C6413r c6413r, C3696d0 c3696d0) {
        this.f19798a = c6413r;
        this.f19799b = c3696d0;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f19798a.f28153a < this.f19799b.f19813d - 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f19798a.f28153a >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        C6413r c6413r = this.f19798a;
        int i11 = c6413r.f28153a + 1;
        C3696d0 c3696d0 = this.f19799b;
        AbstractC3715u.m10989a(i11, c3696d0.f19813d);
        c6413r.f28153a = i11;
        return c3696d0.get(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f19798a.f28153a + 1;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        C6413r c6413r = this.f19798a;
        int i11 = c6413r.f28153a;
        C3696d0 c3696d0 = this.f19799b;
        AbstractC3715u.m10989a(i11, c3696d0.f19813d);
        c6413r.f28153a = i11 - 1;
        return c3696d0.get(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f19798a.f28153a;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }
}
