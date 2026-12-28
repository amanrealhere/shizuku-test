package ac;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p312n1.C7441d;
import p430rr.C9116u3;
import p578y9.C12582q;
import p578y9.InterfaceC12455ig;

/* JADX INFO: renamed from: ac.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0230p extends AbstractList implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f698a = 0;

    /* JADX INFO: renamed from: b */
    public final List f699b;

    /* JADX INFO: renamed from: c */
    public final Object f700c;

    public C0230p(List list, InterfaceC12455ig interfaceC12455ig) {
        list.getClass();
        this.f699b = list;
        this.f700c = interfaceC12455ig;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        switch (this.f698a) {
            case 0:
                C7441d c7441d = (C7441d) this.f700c;
                Object obj = ((ArrayList) this.f699b).get(i11);
                c7441d.getClass();
                return ((C9116u3) obj).f37759a;
            default:
                return ((InterfaceC12455ig) this.f700c).mo11426m(this.f699b.get(i11));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        switch (this.f698a) {
            case 0:
                return ((ArrayList) this.f699b).isEmpty();
            default:
                return this.f699b.isEmpty();
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        switch (this.f698a) {
            case 0:
                break;
        }
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i11) {
        switch (this.f698a) {
            case 0:
                return new C0229o(this, ((ArrayList) this.f699b).listIterator(i11));
            default:
                return new C12582q(this, this.f699b.listIterator(i11), 0);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i11) {
        switch (this.f698a) {
            case 0:
                C7441d c7441d = (C7441d) this.f700c;
                Object objRemove = ((ArrayList) this.f699b).remove(i11);
                c7441d.getClass();
                return ((C9116u3) objRemove).f37759a;
            default:
                return ((InterfaceC12455ig) this.f700c).mo11426m(this.f699b.remove(i11));
        }
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i11, int i12) {
        switch (this.f698a) {
            case 0:
                ((ArrayList) this.f699b).subList(i11, i12).clear();
                break;
            default:
                this.f699b.subList(i11, i12).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.f698a) {
            case 0:
                return ((ArrayList) this.f699b).size();
            default:
                return this.f699b.size();
        }
    }

    public C0230p(ArrayList arrayList, C7441d c7441d) {
        this.f699b = arrayList;
        this.f700c = c7441d;
    }
}
