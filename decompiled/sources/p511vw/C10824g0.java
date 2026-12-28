package p511vw;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p442s7.C9421h;

/* JADX INFO: renamed from: vw.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10824g0 extends AbstractList implements RandomAccess, InterfaceC10845v {

    /* JADX INFO: renamed from: a */
    public final C10844u f43148a;

    public C10824g0(C10844u c10844u) {
        this.f43148a = c10844u;
    }

    @Override // p511vw.InterfaceC10845v
    /* JADX INFO: renamed from: b */
    public final List mo20192b() {
        return Collections.unmodifiableList(this.f43148a.f43170a);
    }

    @Override // p511vw.InterfaceC10845v
    /* JADX INFO: renamed from: d */
    public final C10824g0 mo20193d() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        return (String) this.f43148a.get(i11);
    }

    @Override // p511vw.InterfaceC10845v
    /* JADX INFO: renamed from: i */
    public final void mo20194i(C10846w c10846w) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        C9421h c9421h = new C9421h();
        c9421h.f38798b = this.f43148a.iterator();
        return c9421h;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i11) {
        C10822f0 c10822f0 = new C10822f0();
        c10822f0.f43145a = this.f43148a.listIterator(i11);
        return c10822f0;
    }

    @Override // p511vw.InterfaceC10845v
    /* JADX INFO: renamed from: o */
    public final AbstractC10817d mo20195o(int i11) {
        return this.f43148a.mo20195o(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43148a.size();
    }
}
