package mu;

import com.google.protobuf.EnumC1814f0;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11287rf;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: mu.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C7328k extends AbstractC7322g {

    /* JADX INFO: renamed from: d */
    public static final Object[] f30913d = new Object[0];

    /* JADX INFO: renamed from: a */
    public int f30914a;

    /* JADX INFO: renamed from: b */
    public Object[] f30915b;

    /* JADX INFO: renamed from: c */
    public int f30916c;

    public C7328k() {
        this.f30915b = f30913d;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        int length;
        int i12 = this.f30916c;
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
        }
        if (i11 == i12) {
            addLast(obj);
            return;
        }
        if (i11 == 0) {
            addFirst(obj);
            return;
        }
        m15666s();
        m15661j(this.f30916c + 1);
        int iM15665r = m15665r(this.f30914a + i11);
        int i13 = this.f30916c;
        if (i11 < ((i13 + 1) >> 1)) {
            if (iM15665r == 0) {
                Object[] objArr = this.f30915b;
                AbstractC6405j.m14278f(objArr, "<this>");
                iM15665r = objArr.length;
            }
            int i14 = iM15665r - 1;
            int i15 = this.f30914a;
            if (i15 == 0) {
                Object[] objArr2 = this.f30915b;
                AbstractC6405j.m14278f(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i15 - 1;
            }
            int i16 = this.f30914a;
            if (i14 >= i16) {
                Object[] objArr3 = this.f30915b;
                objArr3[length] = objArr3[i16];
                AbstractC7329l.m15691h(i16, i16 + 1, i14 + 1, objArr3, objArr3);
            } else {
                Object[] objArr4 = this.f30915b;
                AbstractC7329l.m15691h(i16 - 1, i16, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f30915b;
                objArr5[objArr5.length - 1] = objArr5[0];
                AbstractC7329l.m15691h(0, 1, i14 + 1, objArr5, objArr5);
            }
            this.f30915b[i14] = obj;
            this.f30914a = length;
        } else {
            int iM15665r2 = m15665r(i13 + this.f30914a);
            if (iM15665r < iM15665r2) {
                Object[] objArr6 = this.f30915b;
                AbstractC7329l.m15691h(iM15665r + 1, iM15665r, iM15665r2, objArr6, objArr6);
            } else {
                Object[] objArr7 = this.f30915b;
                AbstractC7329l.m15691h(1, 0, iM15665r2, objArr7, objArr7);
                Object[] objArr8 = this.f30915b;
                objArr8[0] = objArr8[objArr8.length - 1];
                AbstractC7329l.m15691h(iM15665r + 1, iM15665r, objArr8.length - 1, objArr8, objArr8);
            }
            this.f30915b[iM15665r] = obj;
        }
        this.f30916c++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i11, Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        int i12 = this.f30916c;
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
        }
        if (elements.isEmpty()) {
            return false;
        }
        if (i11 == this.f30916c) {
            return addAll(elements);
        }
        m15666s();
        m15661j(elements.size() + this.f30916c);
        int iM15665r = m15665r(this.f30916c + this.f30914a);
        int iM15665r2 = m15665r(this.f30914a + i11);
        int size = elements.size();
        if (i11 >= ((this.f30916c + 1) >> 1)) {
            int i13 = iM15665r2 + size;
            if (iM15665r2 < iM15665r) {
                int i14 = size + iM15665r;
                Object[] objArr = this.f30915b;
                if (i14 <= objArr.length) {
                    AbstractC7329l.m15691h(i13, iM15665r2, iM15665r, objArr, objArr);
                } else if (i13 >= objArr.length) {
                    AbstractC7329l.m15691h(i13 - objArr.length, iM15665r2, iM15665r, objArr, objArr);
                } else {
                    int length = iM15665r - (i14 - objArr.length);
                    AbstractC7329l.m15691h(0, length, iM15665r, objArr, objArr);
                    Object[] objArr2 = this.f30915b;
                    AbstractC7329l.m15691h(i13, iM15665r2, length, objArr2, objArr2);
                }
            } else {
                Object[] objArr3 = this.f30915b;
                AbstractC7329l.m15691h(size, 0, iM15665r, objArr3, objArr3);
                Object[] objArr4 = this.f30915b;
                if (i13 >= objArr4.length) {
                    AbstractC7329l.m15691h(i13 - objArr4.length, iM15665r2, objArr4.length, objArr4, objArr4);
                } else {
                    AbstractC7329l.m15691h(0, objArr4.length - size, objArr4.length, objArr4, objArr4);
                    Object[] objArr5 = this.f30915b;
                    AbstractC7329l.m15691h(i13, iM15665r2, objArr5.length - size, objArr5, objArr5);
                }
            }
            m15660h(iM15665r2, elements);
            return true;
        }
        int i15 = this.f30914a;
        int length2 = i15 - size;
        if (iM15665r2 < i15) {
            Object[] objArr6 = this.f30915b;
            AbstractC7329l.m15691h(length2, i15, objArr6.length, objArr6, objArr6);
            if (size >= iM15665r2) {
                Object[] objArr7 = this.f30915b;
                AbstractC7329l.m15691h(objArr7.length - size, 0, iM15665r2, objArr7, objArr7);
            } else {
                Object[] objArr8 = this.f30915b;
                AbstractC7329l.m15691h(objArr8.length - size, 0, size, objArr8, objArr8);
                Object[] objArr9 = this.f30915b;
                AbstractC7329l.m15691h(0, size, iM15665r2, objArr9, objArr9);
            }
        } else if (length2 >= 0) {
            Object[] objArr10 = this.f30915b;
            AbstractC7329l.m15691h(length2, i15, iM15665r2, objArr10, objArr10);
        } else {
            Object[] objArr11 = this.f30915b;
            length2 += objArr11.length;
            int i16 = iM15665r2 - i15;
            int length3 = objArr11.length - length2;
            if (length3 >= i16) {
                AbstractC7329l.m15691h(length2, i15, iM15665r2, objArr11, objArr11);
            } else {
                AbstractC7329l.m15691h(length2, i15, i15 + length3, objArr11, objArr11);
                Object[] objArr12 = this.f30915b;
                AbstractC7329l.m15691h(0, this.f30914a + length3, iM15665r2, objArr12, objArr12);
            }
        }
        this.f30914a = length2;
        m15660h(m15663l(iM15665r2 - size), elements);
        return true;
    }

    public final void addFirst(Object obj) {
        m15666s();
        m15661j(this.f30916c + 1);
        int length = this.f30914a;
        if (length == 0) {
            Object[] objArr = this.f30915b;
            AbstractC6405j.m14278f(objArr, "<this>");
            length = objArr.length;
        }
        int i11 = length - 1;
        this.f30914a = i11;
        this.f30915b[i11] = obj;
        this.f30916c++;
    }

    public final void addLast(Object obj) {
        m15666s();
        m15661j(mo15650e() + 1);
        this.f30915b[m15665r(mo15650e() + this.f30914a)] = obj;
        this.f30916c = mo15650e() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            m15666s();
            m15664q(this.f30914a, m15665r(mo15650e() + this.f30914a));
        }
        this.f30914a = 0;
        this.f30916c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // mu.AbstractC7322g
    /* JADX INFO: renamed from: e */
    public final int mo15650e() {
        return this.f30916c;
    }

    @Override // mu.AbstractC7322g
    /* JADX INFO: renamed from: f */
    public final Object mo15651f(int i11) {
        int i12 = this.f30916c;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
        }
        if (i11 == AbstractC7333p.m15778h(this)) {
            return removeLast();
        }
        if (i11 == 0) {
            return removeFirst();
        }
        m15666s();
        int iM15665r = m15665r(this.f30914a + i11);
        Object[] objArr = this.f30915b;
        Object obj = objArr[iM15665r];
        if (i11 < (this.f30916c >> 1)) {
            int i13 = this.f30914a;
            if (iM15665r >= i13) {
                AbstractC7329l.m15691h(i13 + 1, i13, iM15665r, objArr, objArr);
            } else {
                AbstractC7329l.m15691h(1, 0, iM15665r, objArr, objArr);
                Object[] objArr2 = this.f30915b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i14 = this.f30914a;
                AbstractC7329l.m15691h(i14 + 1, i14, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f30915b;
            int i15 = this.f30914a;
            objArr3[i15] = null;
            this.f30914a = m15662k(i15);
        } else {
            int iM15665r2 = m15665r(AbstractC7333p.m15778h(this) + this.f30914a);
            if (iM15665r <= iM15665r2) {
                Object[] objArr4 = this.f30915b;
                AbstractC7329l.m15691h(iM15665r, iM15665r + 1, iM15665r2 + 1, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f30915b;
                AbstractC7329l.m15691h(iM15665r, iM15665r + 1, objArr5.length, objArr5, objArr5);
                Object[] objArr6 = this.f30915b;
                objArr6[objArr6.length - 1] = objArr6[0];
                AbstractC7329l.m15691h(0, 1, iM15665r2 + 1, objArr6, objArr6);
            }
            this.f30915b[iM15665r2] = null;
        }
        this.f30916c--;
        return obj;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f30915b[this.f30914a];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        int iMo15650e = mo15650e();
        if (i11 < 0 || i11 >= iMo15650e) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, iMo15650e, "index: ", ", size: "));
        }
        return this.f30915b[m15665r(this.f30914a + i11)];
    }

    /* JADX INFO: renamed from: h */
    public final void m15660h(int i11, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f30915b.length;
        while (i11 < length && it.hasNext()) {
            this.f30915b[i11] = it.next();
            i11++;
        }
        int i12 = this.f30914a;
        for (int i13 = 0; i13 < i12 && it.hasNext(); i13++) {
            this.f30915b[i13] = it.next();
        }
        this.f30916c = collection.size() + this.f30916c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i11;
        int iM15665r = m15665r(mo15650e() + this.f30914a);
        int length = this.f30914a;
        if (length < iM15665r) {
            while (length < iM15665r) {
                if (AbstractC6405j.m14274b(obj, this.f30915b[length])) {
                    i11 = this.f30914a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM15665r) {
            return -1;
        }
        int length2 = this.f30915b.length;
        while (length < length2) {
            if (AbstractC6405j.m14274b(obj, this.f30915b[length])) {
                i11 = this.f30914a;
            } else {
                length++;
            }
        }
        for (int i12 = 0; i12 < iM15665r; i12++) {
            if (AbstractC6405j.m14274b(obj, this.f30915b[i12])) {
                length = i12 + this.f30915b.length;
                i11 = this.f30914a;
            }
        }
        return -1;
        return length - i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return mo15650e() == 0;
    }

    /* JADX INFO: renamed from: j */
    public final void m15661j(int i11) {
        if (i11 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f30915b;
        if (i11 <= objArr.length) {
            return;
        }
        if (objArr == f30913d) {
            if (i11 < 10) {
                i11 = 10;
            }
            this.f30915b = new Object[i11];
            return;
        }
        int length = objArr.length;
        int i12 = length + (length >> 1);
        if (i12 - i11 < 0) {
            i12 = i11;
        }
        if (i12 - 2147483639 > 0) {
            i12 = i11 > 2147483639 ? EnumC1814f0.EDITION_MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i12];
        AbstractC7329l.m15691h(0, this.f30914a, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f30915b;
        int length2 = objArr3.length;
        int i13 = this.f30914a;
        AbstractC7329l.m15691h(length2 - i13, 0, i13, objArr3, objArr2);
        this.f30914a = 0;
        this.f30915b = objArr2;
    }

    /* JADX INFO: renamed from: k */
    public final int m15662k(int i11) {
        Object[] objArr = this.f30915b;
        AbstractC6405j.m14278f(objArr, "<this>");
        if (i11 == objArr.length - 1) {
            return 0;
        }
        return i11 + 1;
    }

    /* JADX INFO: renamed from: l */
    public final int m15663l(int i11) {
        return i11 < 0 ? i11 + this.f30915b.length : i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i11;
        int iM15665r = m15665r(this.f30916c + this.f30914a);
        int i12 = this.f30914a;
        if (i12 < iM15665r) {
            length = iM15665r - 1;
            if (i12 <= length) {
                while (!AbstractC6405j.m14274b(obj, this.f30915b[length])) {
                    if (length != i12) {
                        length--;
                    }
                }
                i11 = this.f30914a;
                return length - i11;
            }
            return -1;
        }
        if (i12 > iM15665r) {
            for (int i13 = iM15665r - 1; -1 < i13; i13--) {
                if (AbstractC6405j.m14274b(obj, this.f30915b[i13])) {
                    length = i13 + this.f30915b.length;
                    i11 = this.f30914a;
                    return length - i11;
                }
            }
            Object[] objArr = this.f30915b;
            AbstractC6405j.m14278f(objArr, "<this>");
            length = objArr.length - 1;
            int i14 = this.f30914a;
            if (i14 <= length) {
                while (!AbstractC6405j.m14274b(obj, this.f30915b[length])) {
                    if (length != i14) {
                        length--;
                    }
                }
                i11 = this.f30914a;
                return length - i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    public final void m15664q(int i11, int i12) {
        if (i11 < i12) {
            AbstractC7329l.m15700q(i11, i12, null, this.f30915b);
            return;
        }
        Object[] objArr = this.f30915b;
        AbstractC7329l.m15700q(i11, objArr.length, null, objArr);
        AbstractC7329l.m15700q(0, i12, null, this.f30915b);
    }

    /* JADX INFO: renamed from: r */
    public final int m15665r(int i11) {
        Object[] objArr = this.f30915b;
        return i11 >= objArr.length ? i11 - objArr.length : i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        mo15651f(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        int iM15665r;
        AbstractC6405j.m14278f(elements, "elements");
        boolean z9 = false;
        z9 = false;
        z9 = false;
        if (!isEmpty() && this.f30915b.length != 0) {
            int iM15665r2 = m15665r(mo15650e() + this.f30914a);
            int i11 = this.f30914a;
            if (i11 < iM15665r2) {
                iM15665r = i11;
                while (i11 < iM15665r2) {
                    Object obj = this.f30915b[i11];
                    if (elements.contains(obj)) {
                        z9 = true;
                    } else {
                        this.f30915b[iM15665r] = obj;
                        iM15665r++;
                    }
                    i11++;
                }
                AbstractC7329l.m15700q(iM15665r, iM15665r2, null, this.f30915b);
            } else {
                int length = this.f30915b.length;
                boolean z11 = false;
                int i12 = i11;
                while (i11 < length) {
                    Object[] objArr = this.f30915b;
                    Object obj2 = objArr[i11];
                    objArr[i11] = null;
                    if (elements.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f30915b[i12] = obj2;
                        i12++;
                    }
                    i11++;
                }
                iM15665r = m15665r(i12);
                for (int i13 = 0; i13 < iM15665r2; i13++) {
                    Object[] objArr2 = this.f30915b;
                    Object obj3 = objArr2[i13];
                    objArr2[i13] = null;
                    if (elements.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f30915b[iM15665r] = obj3;
                        iM15665r = m15662k(iM15665r);
                    }
                }
                z9 = z11;
            }
            if (z9) {
                m15666s();
                this.f30916c = m15663l(iM15665r - this.f30914a);
            }
        }
        return z9;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m15666s();
        Object[] objArr = this.f30915b;
        int i11 = this.f30914a;
        Object obj = objArr[i11];
        objArr[i11] = null;
        this.f30914a = m15662k(i11);
        this.f30916c = mo15650e() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m15666s();
        int iM15665r = m15665r(AbstractC7333p.m15778h(this) + this.f30914a);
        Object[] objArr = this.f30915b;
        Object obj = objArr[iM15665r];
        objArr[iM15665r] = null;
        this.f30916c = mo15650e() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i11, int i12) {
        AbstractC11287rf.m20551b(i11, i12, this.f30916c);
        int i13 = i12 - i11;
        if (i13 == 0) {
            return;
        }
        if (i13 == this.f30916c) {
            clear();
            return;
        }
        if (i13 == 1) {
            mo15651f(i11);
            return;
        }
        m15666s();
        if (i11 < this.f30916c - i12) {
            int iM15665r = m15665r(this.f30914a + (i11 - 1));
            int iM15665r2 = m15665r(this.f30914a + (i12 - 1));
            while (i11 > 0) {
                int i14 = iM15665r + 1;
                int iMin = Math.min(i11, Math.min(i14, iM15665r2 + 1));
                Object[] objArr = this.f30915b;
                int i15 = iM15665r2 - iMin;
                int i16 = iM15665r - iMin;
                AbstractC7329l.m15691h(i15 + 1, i16 + 1, i14, objArr, objArr);
                iM15665r = m15663l(i16);
                iM15665r2 = m15663l(i15);
                i11 -= iMin;
            }
            int iM15665r3 = m15665r(this.f30914a + i13);
            m15664q(this.f30914a, iM15665r3);
            this.f30914a = iM15665r3;
        } else {
            int iM15665r4 = m15665r(this.f30914a + i12);
            int iM15665r5 = m15665r(this.f30914a + i11);
            int i17 = this.f30916c;
            while (true) {
                i17 -= i12;
                if (i17 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f30915b;
                i12 = Math.min(i17, Math.min(objArr2.length - iM15665r4, objArr2.length - iM15665r5));
                Object[] objArr3 = this.f30915b;
                int i18 = iM15665r4 + i12;
                AbstractC7329l.m15691h(iM15665r5, iM15665r4, i18, objArr3, objArr3);
                iM15665r4 = m15665r(i18);
                iM15665r5 = m15665r(iM15665r5 + i12);
            }
            int iM15665r6 = m15665r(this.f30916c + this.f30914a);
            m15664q(m15663l(iM15665r6 - i13), iM15665r6);
        }
        this.f30916c -= i13;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        int iM15665r;
        AbstractC6405j.m14278f(elements, "elements");
        boolean z9 = false;
        z9 = false;
        z9 = false;
        if (!isEmpty() && this.f30915b.length != 0) {
            int iM15665r2 = m15665r(mo15650e() + this.f30914a);
            int i11 = this.f30914a;
            if (i11 < iM15665r2) {
                iM15665r = i11;
                while (i11 < iM15665r2) {
                    Object obj = this.f30915b[i11];
                    if (elements.contains(obj)) {
                        this.f30915b[iM15665r] = obj;
                        iM15665r++;
                    } else {
                        z9 = true;
                    }
                    i11++;
                }
                AbstractC7329l.m15700q(iM15665r, iM15665r2, null, this.f30915b);
            } else {
                int length = this.f30915b.length;
                boolean z11 = false;
                int i12 = i11;
                while (i11 < length) {
                    Object[] objArr = this.f30915b;
                    Object obj2 = objArr[i11];
                    objArr[i11] = null;
                    if (elements.contains(obj2)) {
                        this.f30915b[i12] = obj2;
                        i12++;
                    } else {
                        z11 = true;
                    }
                    i11++;
                }
                iM15665r = m15665r(i12);
                for (int i13 = 0; i13 < iM15665r2; i13++) {
                    Object[] objArr2 = this.f30915b;
                    Object obj3 = objArr2[i13];
                    objArr2[i13] = null;
                    if (elements.contains(obj3)) {
                        this.f30915b[iM15665r] = obj3;
                        iM15665r = m15662k(iM15665r);
                    } else {
                        z11 = true;
                    }
                }
                z9 = z11;
            }
            if (z9) {
                m15666s();
                this.f30916c = m15663l(iM15665r - this.f30914a);
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: s */
    public final void m15666s() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        int iMo15650e = mo15650e();
        if (i11 < 0 || i11 >= iMo15650e) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, iMo15650e, "index: ", ", size: "));
        }
        int iM15665r = m15665r(this.f30914a + i11);
        Object[] objArr = this.f30915b;
        Object obj2 = objArr[iM15665r];
        objArr[iM15665r] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[mo15650e()]);
    }

    public C7328k(int i11) {
        Object[] objArr;
        if (i11 == 0) {
            objArr = f30913d;
        } else if (i11 > 0) {
            objArr = new Object[i11];
        } else {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Illegal Capacity: "));
        }
        this.f30915b = objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        AbstractC6405j.m14278f(array, "array");
        int length = array.length;
        int i11 = this.f30916c;
        if (length < i11) {
            Object objNewInstance = Array.newInstance(array.getClass().getComponentType(), i11);
            AbstractC6405j.m14276d(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (Object[]) objNewInstance;
        }
        int iM15665r = m15665r(this.f30916c + this.f30914a);
        int i12 = this.f30914a;
        if (i12 < iM15665r) {
            AbstractC7329l.m15695l(i12, iM15665r, 2, this.f30915b, array);
        } else if (!isEmpty()) {
            Object[] objArr = this.f30915b;
            AbstractC7329l.m15691h(0, this.f30914a, objArr.length, objArr, array);
            Object[] objArr2 = this.f30915b;
            AbstractC7329l.m15691h(objArr2.length - this.f30914a, 0, iM15665r, objArr2, array);
        }
        int i13 = this.f30916c;
        if (i13 < array.length) {
            array[i13] = null;
        }
        return array;
    }

    public C7328k(Collection collection) {
        Object[] array = collection.toArray(new Object[0]);
        this.f30915b = array;
        this.f30916c = array.length;
        if (array.length == 0) {
            this.f30915b = f30913d;
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        m15666s();
        m15661j(elements.size() + mo15650e());
        m15660h(m15665r(mo15650e() + this.f30914a), elements);
        return true;
    }
}
