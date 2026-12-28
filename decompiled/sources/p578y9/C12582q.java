package p578y9;

import ac.C0230p;
import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: renamed from: y9.q */
/* JADX INFO: loaded from: classes.dex */
public final class C12582q extends AbstractC12296a0 implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f46886b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractList f46887c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12582q(AbstractList abstractList, ListIterator listIterator, int i11) {
        super(listIterator);
        this.f46886b = i11;
        this.f46887c = abstractList;
    }

    @Override // p578y9.AbstractC12296a0
    /* JADX INFO: renamed from: a */
    public final Object mo21834a(Object obj) {
        switch (this.f46886b) {
            case 0:
                return ((InterfaceC12455ig) ((C0230p) this.f46887c).f700c).mo11426m(obj);
            default:
                return ((C12600r) this.f46887c).f46899b.mo11426m(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f46599a).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f46599a).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return mo21834a(((ListIterator) this.f46599a).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f46599a).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
