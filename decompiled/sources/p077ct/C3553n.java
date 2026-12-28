package p077ct;

import bv.InterfaceC1210f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6404i;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import mu.AbstractC7333p;

/* JADX INFO: renamed from: ct.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C3553n implements Set, InterfaceC1210f {

    /* JADX INFO: renamed from: a */
    public final Set f19369a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6406k f19370b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6406k f19371c;

    /* JADX INFO: renamed from: d */
    public final int f19372d;

    /* JADX WARN: Multi-variable type inference failed */
    public C3553n(Set delegate, Function1 function1, Function1 function2) {
        AbstractC6405j.m14278f(delegate, "delegate");
        this.f19369a = delegate;
        this.f19370b = (AbstractC6406k) function1;
        this.f19371c = (AbstractC6406k) function2;
        this.f19372d = delegate.size();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.f19369a.add(this.f19371c.invoke(obj));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        return this.f19369a.addAll(m10779e(elements));
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f19369a.clear();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f19369a.contains(this.f19371c.invoke(obj));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        return this.f19369a.containsAll(m10779e(elements));
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    /* JADX INFO: renamed from: e */
    public final ArrayList m10779e(Collection collection) {
        Collection collection2 = collection;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(collection2, 10));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f19371c.invoke(it.next()));
        }
        return arrayList;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Set)) {
            return false;
        }
        ArrayList arrayListM10780f = m10780f(this.f19369a);
        return ((Set) obj).containsAll(arrayListM10780f) && arrayListM10780f.containsAll((Collection) obj);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    /* JADX INFO: renamed from: f */
    public final ArrayList m10780f(Collection collection) {
        AbstractC6405j.m14278f(collection, "<this>");
        Collection collection2 = collection;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(collection2, 10));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f19370b.invoke(it.next()));
        }
        return arrayList;
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.f19369a.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f19369a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C3552m(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f19369a.remove(this.f19371c.invoke(obj));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        return this.f19369a.removeAll(m10779e(elements));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        return this.f19369a.retainAll(m10779e(elements));
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f19372d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return AbstractC6404i.m14271a(this);
    }

    public final String toString() {
        return m10780f(this.f19369a).toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] array) {
        AbstractC6405j.m14278f(array, "array");
        return AbstractC6404i.m14272b(this, array);
    }
}
