package nu;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7324h;

/* JADX INFO: renamed from: nu.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C7660j extends AbstractC7324h implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final C7660j f32105b;

    /* JADX INFO: renamed from: a */
    public final C7657g f32106a;

    static {
        C7657g c7657g = C7657g.f32087Z;
        f32105b = new C7660j(C7657g.f32087Z);
    }

    public C7660j(C7657g backing) {
        AbstractC6405j.m14278f(backing, "backing");
        this.f32106a = backing;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.f32106a.m16185a(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        this.f32106a.m16187c();
        return super.addAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f32106a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f32106a.containsKey(obj);
    }

    @Override // mu.AbstractC7324h
    /* JADX INFO: renamed from: e */
    public final int mo15652e() {
        return this.f32106a.f32089L;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f32106a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        C7657g c7657g = this.f32106a;
        c7657g.getClass();
        return new C7655e(c7657g, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        C7657g c7657g = this.f32106a;
        c7657g.m16187c();
        int iM16192h = c7657g.m16192h(obj);
        if (iM16192h < 0) {
            return false;
        }
        c7657g.m16196l(iM16192h);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        this.f32106a.m16187c();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        this.f32106a.m16187c();
        return super.retainAll(elements);
    }

    public C7660j() {
        this(new C7657g());
    }
}
