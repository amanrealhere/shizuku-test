package p538x0;

import bv.InterfaceC1205a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import mu.AbstractC7318e;
import p080d1.C3713s;
import p516w0.C10892a;

/* JADX INFO: renamed from: x0.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11583b extends AbstractC7318e implements List, Collection, InterfaceC1205a {
    @Override // mu.AbstractC7310a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // mu.AbstractC7310a, java.util.Collection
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

    /* JADX INFO: renamed from: f */
    public abstract AbstractC11583b mo20853f(int i11, Object obj);

    /* JADX INFO: renamed from: h */
    public abstract AbstractC11583b mo20854h(Object obj);

    @Override // mu.AbstractC7318e, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: j */
    public AbstractC11583b mo20855j(Collection collection) {
        C11586e c11586eMo20856k = mo20856k();
        c11586eMo20856k.addAll(collection);
        return c11586eMo20856k.m20886h();
    }

    /* JADX INFO: renamed from: k */
    public abstract C11586e mo20856k();

    /* JADX INFO: renamed from: l */
    public abstract AbstractC11583b mo20857l(C3713s c3713s);

    @Override // mu.AbstractC7318e, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: q */
    public abstract AbstractC11583b mo20858q(int i11);

    /* JADX INFO: renamed from: r */
    public abstract AbstractC11583b mo20859r(int i11, Object obj);

    @Override // mu.AbstractC7318e, java.util.List
    public final List subList(int i11, int i12) {
        return new C10892a(this, i11, i12);
    }
}
