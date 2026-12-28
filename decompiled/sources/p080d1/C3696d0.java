package p080d1;

import bv.InterfaceC1207c;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.AbstractC6404i;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6413r;
import p200hv.C5478g;
import p450t0.C9629d;
import p522w9.AbstractC11346v1;
import p538x0.AbstractC11583b;
import p538x0.C11586e;

/* JADX INFO: renamed from: d1.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3696d0 implements List, InterfaceC1207c {

    /* JADX INFO: renamed from: a */
    public final C3714t f19810a;

    /* JADX INFO: renamed from: b */
    public final int f19811b;

    /* JADX INFO: renamed from: c */
    public int f19812c;

    /* JADX INFO: renamed from: d */
    public int f19813d;

    public C3696d0(C3714t c3714t, int i11, int i12) {
        this.f19810a = c3714t;
        this.f19811b = i11;
        this.f19812c = c3714t.m10987k();
        this.f19813d = i12 - i11;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        m10941e();
        int i11 = this.f19811b + this.f19813d;
        C3714t c3714t = this.f19810a;
        c3714t.add(i11, obj);
        this.f19813d++;
        this.f19812c = c3714t.m10987k();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.f19813d, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i11;
        AbstractC11583b abstractC11583b;
        AbstractC3702h abstractC3702hM10970k;
        boolean z9;
        if (this.f19813d > 0) {
            m10941e();
            C3714t c3714t = this.f19810a;
            int i12 = this.f19811b;
            int i13 = this.f19813d + i12;
            do {
                Object obj = AbstractC3715u.f19874a;
                synchronized (obj) {
                    C3711q c3711q = c3714t.f19873a;
                    AbstractC6405j.m14276d(c3711q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    C3711q c3711q2 = (C3711q) AbstractC3709o.m10968i(c3711q);
                    i11 = c3711q2.f19866d;
                    abstractC11583b = c3711q2.f19865c;
                }
                AbstractC6405j.m14275c(abstractC11583b);
                C11586e c11586eMo20856k = abstractC11583b.mo20856k();
                c11586eMo20856k.subList(i12, i13).clear();
                AbstractC11583b abstractC11583bM20886h = c11586eMo20856k.m20886h();
                if (AbstractC6405j.m14274b(abstractC11583bM20886h, abstractC11583b)) {
                    break;
                }
                C3711q c3711q3 = c3714t.f19873a;
                AbstractC6405j.m14276d(c3711q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                synchronized (AbstractC3709o.f19855b) {
                    abstractC3702hM10970k = AbstractC3709o.m10970k();
                    C3711q c3711q4 = (C3711q) AbstractC3709o.m10982w(c3711q3, c3714t, abstractC3702hM10970k);
                    synchronized (obj) {
                        int i14 = c3711q4.f19866d;
                        if (i14 == i11) {
                            c3711q4.f19865c = abstractC11583bM20886h;
                            c3711q4.f19866d = i14 + 1;
                            z9 = true;
                            c3711q4.f19867e++;
                        } else {
                            z9 = false;
                        }
                    }
                }
                AbstractC3709o.m10973n(abstractC3702hM10970k, c3714t);
            } while (!z9);
            this.f19813d = 0;
            this.f19812c = this.f19810a.m10987k();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m10941e() {
        if (this.f19810a.m10987k() != this.f19812c) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List
    public final Object get(int i11) {
        m10941e();
        AbstractC3715u.m10989a(i11, this.f19813d);
        return this.f19810a.get(this.f19811b + i11);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        m10941e();
        int i11 = this.f19813d;
        int i12 = this.f19811b;
        Iterator it = AbstractC11346v1.m20600g(i12, i11 + i12).iterator();
        while (it.hasNext()) {
            int iNextInt = ((C5478g) it).nextInt();
            if (AbstractC6405j.m14274b(obj, this.f19810a.get(iNextInt))) {
                return iNextInt - i12;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f19813d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        m10941e();
        int i11 = this.f19813d;
        int i12 = this.f19811b;
        for (int i13 = (i11 + i12) - 1; i13 >= i12; i13--) {
            if (AbstractC6405j.m14274b(obj, this.f19810a.get(i13))) {
                return i13 - i12;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z9 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z9) {
                    z9 = true;
                }
            }
            return z9;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i11;
        AbstractC11583b abstractC11583b;
        AbstractC3702h abstractC3702hM10970k;
        boolean z9;
        m10941e();
        C3714t c3714t = this.f19810a;
        int i12 = this.f19811b;
        int i13 = this.f19813d + i12;
        int size = c3714t.size();
        do {
            Object obj = AbstractC3715u.f19874a;
            synchronized (obj) {
                C3711q c3711q = c3714t.f19873a;
                AbstractC6405j.m14276d(c3711q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C3711q c3711q2 = (C3711q) AbstractC3709o.m10968i(c3711q);
                i11 = c3711q2.f19866d;
                abstractC11583b = c3711q2.f19865c;
            }
            AbstractC6405j.m14275c(abstractC11583b);
            C11586e c11586eMo20856k = abstractC11583b.mo20856k();
            c11586eMo20856k.subList(i12, i13).retainAll(collection);
            AbstractC11583b abstractC11583bM20886h = c11586eMo20856k.m20886h();
            if (AbstractC6405j.m14274b(abstractC11583bM20886h, abstractC11583b)) {
                break;
            }
            C3711q c3711q3 = c3714t.f19873a;
            AbstractC6405j.m14276d(c3711q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC3709o.f19855b) {
                abstractC3702hM10970k = AbstractC3709o.m10970k();
                C3711q c3711q4 = (C3711q) AbstractC3709o.m10982w(c3711q3, c3714t, abstractC3702hM10970k);
                synchronized (obj) {
                    int i14 = c3711q4.f19866d;
                    if (i14 == i11) {
                        c3711q4.f19865c = abstractC11583bM20886h;
                        c3711q4.f19866d = i14 + 1;
                        c3711q4.f19867e++;
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                }
            }
            AbstractC3709o.m10973n(abstractC3702hM10970k, c3714t);
        } while (!z9);
        int size2 = size - c3714t.size();
        if (size2 > 0) {
            this.f19812c = this.f19810a.m10987k();
            this.f19813d -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i11, Object obj) {
        AbstractC3715u.m10989a(i11, this.f19813d);
        m10941e();
        int i12 = i11 + this.f19811b;
        C3714t c3714t = this.f19810a;
        Object obj2 = c3714t.set(i12, obj);
        this.f19812c = c3714t.m10987k();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f19813d;
    }

    @Override // java.util.List
    public final List subList(int i11, int i12) {
        if (!(i11 >= 0 && i11 <= i12 && i12 <= this.f19813d)) {
            C9629d.m18756N("fromIndex or toIndex are out of bounds");
            throw null;
        }
        m10941e();
        int i13 = this.f19811b;
        return new C3696d0(this.f19810a, i11 + i13, i12 + i13);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC6404i.m14271a(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i11) {
        m10941e();
        C6413r c6413r = new C6413r();
        c6413r.f28153a = i11 - 1;
        return new C3694c0(c6413r, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC6404i.m14272b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i11, Collection collection) {
        m10941e();
        int i12 = i11 + this.f19811b;
        C3714t c3714t = this.f19810a;
        boolean zAddAll = c3714t.addAll(i12, collection);
        if (zAddAll) {
            this.f19813d = collection.size() + this.f19813d;
            this.f19812c = c3714t.m10987k();
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object remove(int i11) {
        m10941e();
        int i12 = this.f19811b + i11;
        C3714t c3714t = this.f19810a;
        Object objRemove = c3714t.remove(i12);
        this.f19813d--;
        this.f19812c = c3714t.m10987k();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i11, Object obj) {
        m10941e();
        int i12 = this.f19811b + i11;
        C3714t c3714t = this.f19810a;
        c3714t.add(i12, obj);
        this.f19813d++;
        this.f19812c = c3714t.m10987k();
    }
}
