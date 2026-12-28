package nu;

import bv.InterfaceC1206b;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import p024b1.C0974d;
import p570y0.AbstractC12199l;
import p570y0.C12194g;
import p570y0.C12200m;

/* JADX INFO: renamed from: nu.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C7659i extends AbstractCollection implements Collection, InterfaceC1206b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32103a;

    /* JADX INFO: renamed from: b */
    public final Object f32104b;

    public /* synthetic */ C7659i(int i11, Object obj) {
        this.f32103a = i11;
        this.f32104b = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f32103a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection elements) {
        switch (this.f32103a) {
            case 0:
                AbstractC6405j.m14278f(elements, "elements");
                throw new UnsupportedOperationException();
            default:
                return super.addAll(elements);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f32103a) {
            case 0:
                ((C7657g) this.f32104b).clear();
                break;
            default:
                ((C0974d) this.f32104b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f32103a) {
            case 0:
                return ((C7657g) this.f32104b).containsValue(obj);
            default:
                return ((C0974d) this.f32104b).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f32103a) {
            case 0:
                return ((C7657g) this.f32104b).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f32103a) {
            case 0:
                C7657g c7657g = (C7657g) this.f32104b;
                c7657g.getClass();
                return new C7655e(c7657g, 2);
            default:
                C0974d c0974d = (C0974d) this.f32104b;
                AbstractC12199l[] abstractC12199lArr = new AbstractC12199l[8];
                for (int i11 = 0; i11 < 8; i11++) {
                    abstractC12199lArr[i11] = new C12200m(2);
                }
                return new C12194g(c0974d, abstractC12199lArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f32103a) {
            case 0:
                C7657g c7657g = (C7657g) this.f32104b;
                c7657g.m16187c();
                int iM16193i = c7657g.m16193i(obj);
                if (iM16193i < 0) {
                    return false;
                }
                c7657g.m16196l(iM16193i);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection elements) {
        switch (this.f32103a) {
            case 0:
                AbstractC6405j.m14278f(elements, "elements");
                ((C7657g) this.f32104b).m16187c();
                break;
        }
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection elements) {
        switch (this.f32103a) {
            case 0:
                AbstractC6405j.m14278f(elements, "elements");
                ((C7657g) this.f32104b).m16187c();
                break;
        }
        return super.retainAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f32103a) {
            case 0:
                return ((C7657g) this.f32104b).f32089L;
            default:
                C0974d c0974d = (C0974d) this.f32104b;
                c0974d.getClass();
                return c0974d.f4106e;
        }
    }
}
