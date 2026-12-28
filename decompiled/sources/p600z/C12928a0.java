package p600z;

import bv.InterfaceC1205a;
import bv.InterfaceC1210f;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6404i;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p534wx.C11560h;

/* JADX INFO: renamed from: z.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12928a0 implements InterfaceC1210f, Set, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final C12958y f47838a;

    /* JADX INFO: renamed from: b */
    public final C12958y f47839b;

    public C12928a0(C12958y c12958y) {
        this.f47838a = c12958y;
        this.f47839b = c12958y;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.f47839b.m22495a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        C12958y c12958y = this.f47839b;
        c12958y.getClass();
        int i11 = c12958y.f47930d;
        for (Object obj : elements) {
            c12958y.f47928b[c12958y.m22498d(obj)] = obj;
        }
        return i11 != c12958y.f47930d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f47839b.m22496b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f47838a.m22497c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!this.f47838a.m22497c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return AbstractC6405j.m14274b(this.f47838a, ((C12928a0) obj).f47838a);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.f47838a.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f47838a.m22501g();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C11560h(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f47839b.m22504j(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection elements) {
        int iNumberOfTrailingZeros;
        AbstractC6405j.m14278f(elements, "elements");
        C12958y c12958y = this.f47839b;
        c12958y.getClass();
        int i11 = c12958y.f47930d;
        Iterator it = elements.iterator();
        while (true) {
            int i12 = 1;
            int i13 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int iHashCode = (next != null ? next.hashCode() : 0) * (-862048943);
            int i14 = iHashCode ^ (iHashCode << 16);
            int i15 = i14 & 127;
            int i16 = c12958y.f47929c;
            int i17 = (i14 >>> 7) & i16;
            while (true) {
                long[] jArr = c12958y.f47927a;
                int i18 = i17 >> 3;
                int i19 = (i17 & 7) << 3;
                long j11 = ((jArr[i18 + i12] << (64 - i19)) & ((-i19) >> 63)) | (jArr[i18] >>> i19);
                long j12 = (((long) i15) * 72340172838076673L) ^ j11;
                long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L);
                while (j13 != 0) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i17) & i16;
                    int i21 = i12;
                    if (AbstractC6405j.m14274b(c12958y.f47928b[iNumberOfTrailingZeros], next)) {
                        break;
                    }
                    j13 &= j13 - 1;
                    i12 = i21;
                }
                int i22 = i12;
                if ((j11 & ((~j11) << 6) & (-9187201950435737472L)) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i13 += 8;
                i17 = (i17 + i13) & i16;
                i12 = i22;
            }
            if (iNumberOfTrailingZeros >= 0) {
                c12958y.m22505k(iNumberOfTrailingZeros);
            }
        }
        return i11 != c12958y.f47930d;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0059 A[LOOP:0: B:5:0x001b->B:17:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x005c A[EDGE_INSN: B:24:0x005c->B:18:0x005c BREAK  A[LOOP:0: B:5:0x001b->B:17:0x0059], SYNTHETIC] */
    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        C12958y c12958y = this.f47839b;
        c12958y.getClass();
        Object[] objArr = c12958y.f47928b;
        int i11 = c12958y.f47930d;
        long[] jArr = c12958y.f47927a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i12 = 0;
            while (true) {
                long j11 = jArr[i12];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i12 != length) {
                        break;
                        break;
                    }
                    i12++;
                } else {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((255 & j11) < 128) {
                            int i15 = (i12 << 3) + i14;
                            if (!AbstractC7332o.m15710A(elements, objArr[i15])) {
                                c12958y.m22505k(i15);
                            }
                        }
                        j11 >>= 8;
                    }
                    if (i13 != 8) {
                        break;
                    }
                    if (i12 != length) {
                        break;
                    }
                    i12++;
                }
            }
        }
        return i11 != c12958y.f47930d;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f47838a.f47930d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return AbstractC6404i.m14271a(this);
    }

    public final String toString() {
        return this.f47838a.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] array) {
        AbstractC6405j.m14278f(array, "array");
        return AbstractC6404i.m14272b(this, array);
    }
}
