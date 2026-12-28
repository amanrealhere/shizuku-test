package p042c2;

import bv.InterfaceC1205a;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6404i;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p135f1.AbstractC4518k;

/* JADX INFO: renamed from: c2.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1465s implements List, InterfaceC1205a {

    /* JADX INFO: renamed from: d */
    public int f5907d;

    /* JADX INFO: renamed from: a */
    public Object[] f5904a = new Object[16];

    /* JADX INFO: renamed from: b */
    public long[] f5905b = new long[16];

    /* JADX INFO: renamed from: c */
    public int f5906c = -1;

    /* JADX INFO: renamed from: e */
    public boolean f5908e = true;

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i11, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i11, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f5906c = -1;
        m3294h();
        this.f5908e = true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof AbstractC4518k) && indexOf((AbstractC4518k) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((AbstractC4518k) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final long m3292e() {
        long jM3116a = AbstractC1426f.m3116a(Float.POSITIVE_INFINITY, false);
        int i11 = this.f5906c + 1;
        int iM15778h = AbstractC7333p.m15778h(this);
        if (i11 <= iM15778h) {
            while (true) {
                long j11 = this.f5905b[i11];
                if (AbstractC1426f.m3123h(j11, jM3116a) < 0) {
                    jM3116a = j11;
                }
                if (Float.intBitsToFloat((int) (jM3116a >> 32)) < 0.0f && ((int) (SeslTokenColorPrimitives.basic_token_gray_white & jM3116a)) != 0) {
                    return jM3116a;
                }
                if (i11 != iM15778h) {
                    i11++;
                }
            }
        }
        return jM3116a;
    }

    /* JADX INFO: renamed from: f */
    public final void m3293f(AbstractC4518k abstractC4518k, float f11, boolean z9, Function0 function0) {
        int i11 = this.f5906c;
        int i12 = i11 + 1;
        this.f5906c = i12;
        Object[] objArr = this.f5904a;
        if (i12 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
            this.f5904a = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.f5905b, length);
            AbstractC6405j.m14277e(jArrCopyOf, "copyOf(this, newSize)");
            this.f5905b = jArrCopyOf;
        }
        Object[] objArr2 = this.f5904a;
        int i13 = this.f5906c;
        objArr2[i13] = abstractC4518k;
        this.f5905b[i13] = AbstractC1426f.m3116a(f11, z9);
        m3294h();
        function0.invoke();
        this.f5906c = i11;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        Object obj = this.f5904a[i11];
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (AbstractC4518k) obj;
    }

    /* JADX INFO: renamed from: h */
    public final void m3294h() {
        int i11 = this.f5906c + 1;
        int iM15778h = AbstractC7333p.m15778h(this);
        if (i11 <= iM15778h) {
            while (true) {
                this.f5904a[i11] = null;
                if (i11 == iM15778h) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        this.f5907d = this.f5906c + 1;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof AbstractC4518k)) {
            return -1;
        }
        AbstractC4518k abstractC4518k = (AbstractC4518k) obj;
        int iM15778h = AbstractC7333p.m15778h(this);
        if (iM15778h >= 0) {
            int i11 = 0;
            while (!AbstractC6405j.m14274b(this.f5904a[i11], abstractC4518k)) {
                if (i11 != iM15778h) {
                    i11++;
                }
            }
            return i11;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f5907d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1459q(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof AbstractC4518k)) {
            return -1;
        }
        AbstractC4518k abstractC4518k = (AbstractC4518k) obj;
        for (int iM15778h = AbstractC7333p.m15778h(this); -1 < iM15778h; iM15778h--) {
            if (AbstractC6405j.m14274b(this.f5904a[iM15778h], abstractC4518k)) {
                return iM15778h;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C1459q(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i11) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i11, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f5907d;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i11, int i12) {
        return new C1462r(this, i11, i12);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC6404i.m14271a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i11) {
        return new C1459q(this, i11, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC6404i.m14272b(this, objArr);
    }
}
