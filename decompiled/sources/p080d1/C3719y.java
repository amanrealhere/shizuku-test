package p080d1;

import bv.InterfaceC1205a;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* JADX INFO: renamed from: d1.y */
/* JADX INFO: loaded from: classes.dex */
public final class C3719y implements ListIterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final C3714t f19898a;

    /* JADX INFO: renamed from: b */
    public int f19899b;

    /* JADX INFO: renamed from: c */
    public int f19900c = -1;

    /* JADX INFO: renamed from: d */
    public int f19901d;

    public C3719y(C3714t c3714t, int i11) {
        this.f19898a = c3714t;
        this.f19899b = i11 - 1;
        this.f19901d = c3714t.m10987k();
    }

    /* JADX INFO: renamed from: a */
    public final void m11004a() {
        if (this.f19898a.m10987k() != this.f19901d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        m11004a();
        int i11 = this.f19899b + 1;
        C3714t c3714t = this.f19898a;
        c3714t.add(i11, obj);
        this.f19900c = -1;
        this.f19899b++;
        this.f19901d = c3714t.m10987k();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f19899b < this.f19898a.size() - 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f19899b >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        m11004a();
        int i11 = this.f19899b + 1;
        this.f19900c = i11;
        C3714t c3714t = this.f19898a;
        AbstractC3715u.m10989a(i11, c3714t.size());
        Object obj = c3714t.get(i11);
        this.f19899b = i11;
        return obj;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f19899b + 1;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        m11004a();
        int i11 = this.f19899b;
        C3714t c3714t = this.f19898a;
        AbstractC3715u.m10989a(i11, c3714t.size());
        int i12 = this.f19899b;
        this.f19900c = i12;
        Object obj = c3714t.get(i12);
        this.f19899b--;
        return obj;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f19899b;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        m11004a();
        int i11 = this.f19899b;
        C3714t c3714t = this.f19898a;
        c3714t.remove(i11);
        this.f19899b--;
        this.f19900c = -1;
        this.f19901d = c3714t.m10987k();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        m11004a();
        int i11 = this.f19900c;
        if (i11 < 0) {
            throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
        }
        C3714t c3714t = this.f19898a;
        c3714t.set(i11, obj);
        this.f19901d = c3714t.m10987k();
    }
}
