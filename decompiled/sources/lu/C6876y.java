package lu;

import bv.InterfaceC1205a;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6404i;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3905q0;

/* JADX INFO: renamed from: lu.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C6876y implements Collection, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final short[] f29849a;

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x001d A[RETURN] */
    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof C6875x)) {
            return false;
        }
        short s5 = ((C6875x) obj).f29848a;
        short[] sArr = this.f29849a;
        int length = sArr.length;
        int i11 = 0;
        while (i11 < length) {
            if (s5 == sArr[i11]) {
                if (i11 >= 0) {
                    return true;
                }
                return false;
            }
            i11++;
        }
        i11 = -1;
        if (i11 >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        Collection collection = elements;
        if (!collection.isEmpty()) {
            for (Object obj : collection) {
                if (obj instanceof C6875x) {
                    short s5 = ((C6875x) obj).f29848a;
                    short[] sArr = this.f29849a;
                    int length = sArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            i11 = -1;
                            break;
                        }
                        if (s5 == sArr[i11]) {
                            break;
                        }
                        i11++;
                    }
                    if (i11 >= 0) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof C6876y) {
            return AbstractC6405j.m14274b(this.f29849a, ((C6876y) obj).f29849a);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return Arrays.hashCode(this.f29849a);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f29849a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C3905q0(5, this.f29849a);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f29849a.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return AbstractC6404i.m14271a(this);
    }

    public final String toString() {
        return "UShortArray(storage=" + Arrays.toString(this.f29849a) + ')';
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] array) {
        AbstractC6405j.m14278f(array, "array");
        return AbstractC6404i.m14272b(this, array);
    }
}
