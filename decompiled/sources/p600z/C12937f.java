package p600z;

import bv.InterfaceC1206b;
import bv.InterfaceC1210f;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import p001a0.AbstractC0001a;

/* JADX INFO: renamed from: z.f */
/* JADX INFO: loaded from: classes.dex */
public final class C12937f implements Collection, Set, InterfaceC1206b, InterfaceC1210f {

    /* JADX INFO: renamed from: a */
    public int[] f47853a = AbstractC0001a.f0a;

    /* JADX INFO: renamed from: b */
    public Object[] f47854b = AbstractC0001a.f2c;

    /* JADX INFO: renamed from: c */
    public int f47855c;

    public C12937f(Object obj) {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i11;
        int iM22441a;
        int i12 = this.f47855c;
        if (obj == null) {
            iM22441a = AbstractC12946m.m22441a(this, null, 0);
            i11 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i11 = iHashCode;
            iM22441a = AbstractC12946m.m22441a(this, obj, iHashCode);
        }
        if (iM22441a >= 0) {
            return false;
        }
        int i13 = ~iM22441a;
        int[] iArr = this.f47853a;
        if (i12 >= iArr.length) {
            int i14 = 8;
            if (i12 >= 8) {
                i14 = (i12 >> 1) + i12;
            } else if (i12 < 4) {
                i14 = 4;
            }
            Object[] objArr = this.f47854b;
            int[] iArr2 = new int[i14];
            this.f47853a = iArr2;
            this.f47854b = new Object[i14];
            if (i12 != this.f47855c) {
                throw new ConcurrentModificationException();
            }
            if (iArr2.length != 0) {
                AbstractC7329l.m15696m(0, iArr.length, iArr, iArr2, 6);
                AbstractC7329l.m15695l(0, objArr.length, 6, objArr, this.f47854b);
            }
        }
        if (i13 < i12) {
            int[] iArr3 = this.f47853a;
            int i15 = i13 + 1;
            AbstractC7329l.m15692i(i15, i13, iArr3, iArr3, i12);
            Object[] objArr2 = this.f47854b;
            AbstractC7329l.m15691h(i15, i13, i12, objArr2, objArr2);
        }
        int i16 = this.f47855c;
        if (i12 == i16) {
            int[] iArr4 = this.f47853a;
            if (i13 < iArr4.length) {
                iArr4[i13] = i11;
                this.f47854b[i13] = obj;
                this.f47855c = i16 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        int size = elements.size() + this.f47855c;
        int i11 = this.f47855c;
        int[] iArr = this.f47853a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f47854b;
            int[] iArr2 = new int[size];
            this.f47853a = iArr2;
            this.f47854b = new Object[size];
            if (i11 > 0) {
                AbstractC7329l.m15696m(0, i11, iArr, iArr2, 6);
                AbstractC7329l.m15695l(0, this.f47855c, 6, objArr, this.f47854b);
            }
        }
        if (this.f47855c != i11) {
            throw new ConcurrentModificationException();
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f47855c != 0) {
            this.f47853a = AbstractC0001a.f0a;
            this.f47854b = AbstractC0001a.f2c;
            this.f47855c = 0;
        }
        if (this.f47855c != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? AbstractC12946m.m22441a(this, null, 0) : AbstractC12946m.m22441a(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final Object m22426e(int i11) {
        int i12 = this.f47855c;
        Object[] objArr = this.f47854b;
        Object obj = objArr[i11];
        if (i12 <= 1) {
            clear();
            return obj;
        }
        int i13 = i12 - 1;
        int[] iArr = this.f47853a;
        if (iArr.length <= 8 || i12 >= iArr.length / 3) {
            if (i11 < i13) {
                int i14 = i11 + 1;
                AbstractC7329l.m15692i(i11, i14, iArr, iArr, i12);
                Object[] objArr2 = this.f47854b;
                AbstractC7329l.m15691h(i11, i14, i12, objArr2, objArr2);
            }
            this.f47854b[i13] = null;
        } else {
            int i15 = i12 > 8 ? i12 + (i12 >> 1) : 8;
            int[] iArr2 = new int[i15];
            this.f47853a = iArr2;
            this.f47854b = new Object[i15];
            if (i11 > 0) {
                AbstractC7329l.m15696m(0, i11, iArr, iArr2, 6);
                AbstractC7329l.m15695l(0, i11, 6, objArr, this.f47854b);
            }
            if (i11 < i13) {
                int i16 = i11 + 1;
                AbstractC7329l.m15692i(i11, i16, iArr, this.f47853a, i12);
                AbstractC7329l.m15691h(i11, i16, i12, objArr, this.f47854b);
            }
        }
        if (i12 != this.f47855c) {
            throw new ConcurrentModificationException();
        }
        this.f47855c = i13;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f47855c != ((Set) obj).size()) {
            return false;
        }
        try {
            int i11 = this.f47855c;
            for (int i12 = 0; i12 < i11; i12++) {
                if (!((Set) obj).contains(this.f47854b[i12])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f47853a;
        int i11 = this.f47855c;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 += iArr[i13];
        }
        return i12;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f47855c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C12927a(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iM22441a = obj == null ? AbstractC12946m.m22441a(this, null, 0) : AbstractC12946m.m22441a(this, obj, obj.hashCode());
        if (iM22441a < 0) {
            return false;
        }
        m22426e(iM22441a);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        Iterator it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        boolean z9 = false;
        for (int i11 = this.f47855c - 1; -1 < i11; i11--) {
            if (!AbstractC7332o.m15710A(elements, this.f47854b[i11])) {
                m22426e(i11);
                z9 = true;
            }
        }
        return z9;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f47855c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return AbstractC7329l.m15698o(0, this.f47855c, this.f47854b);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f47855c * 14);
        sb2.append('{');
        int i11 = this.f47855c;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            Object obj = this.f47854b[i12];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] array) {
        AbstractC6405j.m14278f(array, "array");
        int i11 = this.f47855c;
        if (array.length < i11) {
            array = (Object[]) Array.newInstance(array.getClass().getComponentType(), i11);
        } else if (array.length > i11) {
            array[i11] = null;
        }
        AbstractC7329l.m15691h(0, 0, this.f47855c, this.f47854b, array);
        return array;
    }
}
