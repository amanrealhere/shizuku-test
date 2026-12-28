package nu;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7324h;

/* JADX INFO: renamed from: nu.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C7658h extends AbstractC7324h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32101a;

    /* JADX INFO: renamed from: b */
    public final C7657g f32102b;

    public /* synthetic */ C7658h(C7657g c7657g, int i11) {
        this.f32101a = i11;
        this.f32102b = c7657g;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f32101a) {
            case 0:
                Map.Entry element = (Map.Entry) obj;
                AbstractC6405j.m14278f(element, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        switch (this.f32101a) {
            case 0:
                AbstractC6405j.m14278f(elements, "elements");
                throw new UnsupportedOperationException();
            default:
                AbstractC6405j.m14278f(elements, "elements");
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f32101a) {
            case 0:
                this.f32102b.clear();
                break;
            default:
                this.f32102b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f32101a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                return this.f32102b.m16190f((Map.Entry) obj);
            default:
                return this.f32102b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection elements) {
        switch (this.f32101a) {
            case 0:
                AbstractC6405j.m14278f(elements, "elements");
                return this.f32102b.m16189e(elements);
            default:
                return super.containsAll(elements);
        }
    }

    @Override // mu.AbstractC7324h
    /* JADX INFO: renamed from: e */
    public final int mo15652e() {
        switch (this.f32101a) {
            case 0:
                break;
        }
        return this.f32102b.f32089L;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f32101a) {
            case 0:
                break;
        }
        return this.f32102b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f32101a) {
            case 0:
                C7657g c7657g = this.f32102b;
                c7657g.getClass();
                return new C7655e(c7657g, 0);
            default:
                C7657g c7657g2 = this.f32102b;
                c7657g2.getClass();
                return new C7655e(c7657g2, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f32101a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                C7657g c7657g = this.f32102b;
                c7657g.getClass();
                c7657g.m16187c();
                int iM16192h = c7657g.m16192h(entry.getKey());
                if (iM16192h < 0) {
                    return false;
                }
                Object[] objArr = c7657g.f32095b;
                AbstractC6405j.m14275c(objArr);
                if (!AbstractC6405j.m14274b(objArr[iM16192h], entry.getValue())) {
                    return false;
                }
                c7657g.m16196l(iM16192h);
                return true;
            default:
                C7657g c7657g2 = this.f32102b;
                c7657g2.m16187c();
                int iM16192h2 = c7657g2.m16192h(obj);
                if (iM16192h2 < 0) {
                    return false;
                }
                c7657g2.m16196l(iM16192h2);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        switch (this.f32101a) {
            case 0:
                AbstractC6405j.m14278f(elements, "elements");
                this.f32102b.m16187c();
                break;
            default:
                AbstractC6405j.m14278f(elements, "elements");
                this.f32102b.m16187c();
                break;
        }
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        switch (this.f32101a) {
            case 0:
                AbstractC6405j.m14278f(elements, "elements");
                this.f32102b.m16187c();
                break;
            default:
                AbstractC6405j.m14278f(elements, "elements");
                this.f32102b.m16187c();
                break;
        }
        return super.retainAll(elements);
    }
}
