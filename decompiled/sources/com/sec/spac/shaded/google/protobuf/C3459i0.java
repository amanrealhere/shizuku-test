package com.sec.spac.shaded.google.protobuf;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3459i0 extends AbstractC3430b implements InterfaceC3471l0, RandomAccess, InterfaceC3460i1 {

    /* JADX INFO: renamed from: d */
    public static final int[] f19213d;

    /* JADX INFO: renamed from: e */
    public static final C3459i0 f19214e;

    /* JADX INFO: renamed from: b */
    public int[] f19215b;

    /* JADX INFO: renamed from: c */
    public int f19216c;

    static {
        int[] iArr = new int[0];
        f19213d = iArr;
        f19214e = new C3459i0(iArr, 0, false);
    }

    public C3459i0(int[] iArr, int i11, boolean z9) {
        super(z9);
        this.f19215b = iArr;
        this.f19216c = i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        int i12;
        int iIntValue = ((Integer) obj).intValue();
        m10440e();
        if (i11 < 0 || i11 > (i12 = this.f19216c)) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Index:", ", Size:");
            sbM19444j.append(this.f19216c);
            throw new IndexOutOfBoundsException(sbM19444j.toString());
        }
        int[] iArr = this.f19215b;
        if (i12 < iArr.length) {
            System.arraycopy(iArr, i11, iArr, i11 + 1, i12 - i11);
        } else {
            int[] iArr2 = new int[AbstractC2834b.m8486c(iArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f19215b, 0, iArr2, 0, i11);
            System.arraycopy(this.f19215b, i11, iArr2, i11 + 1, this.f19216c - i11);
            this.f19215b = iArr2;
        }
        this.f19215b[i11] = iIntValue;
        this.f19216c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3430b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m10440e();
        byte[] bArr = AbstractC3487p0.f19263a;
        collection.getClass();
        if (!(collection instanceof C3459i0)) {
            return super.addAll(collection);
        }
        C3459i0 c3459i0 = (C3459i0) collection;
        int i11 = c3459i0.f19216c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f19216c;
        if (EnumC1814f0.EDITION_MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        int[] iArr = this.f19215b;
        if (i13 > iArr.length) {
            this.f19215b = Arrays.copyOf(iArr, i13);
        }
        System.arraycopy(c3459i0.f19215b, 0, this.f19215b, this.f19216c, c3459i0.f19216c);
        this.f19216c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3483o0
    /* JADX INFO: renamed from: c */
    public final InterfaceC3483o0 mo10585c(int i11) {
        if (i11 >= this.f19216c) {
            return new C3459i0(i11 == 0 ? f19213d : Arrays.copyOf(this.f19215b, i11), this.f19216c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3430b, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3459i0)) {
            return super.equals(obj);
        }
        C3459i0 c3459i0 = (C3459i0) obj;
        if (this.f19216c != c3459i0.f19216c) {
            return false;
        }
        int[] iArr = c3459i0.f19215b;
        for (int i11 = 0; i11 < this.f19216c; i11++) {
            if (this.f19215b[i11] != iArr[i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m10586f(int i11) {
        m10440e();
        int i12 = this.f19216c;
        int[] iArr = this.f19215b;
        if (i12 == iArr.length) {
            int[] iArr2 = new int[AbstractC2834b.m8486c(iArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f19215b, 0, iArr2, 0, this.f19216c);
            this.f19215b = iArr2;
        }
        int[] iArr3 = this.f19215b;
        int i13 = this.f19216c;
        this.f19216c = i13 + 1;
        iArr3[i13] = i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        return Integer.valueOf(m10588j(i11));
    }

    /* JADX INFO: renamed from: h */
    public final void m10587h(int i11) {
        if (i11 < 0 || i11 >= this.f19216c) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Index:", ", Size:");
            sbM19444j.append(this.f19216c);
            throw new IndexOutOfBoundsException(sbM19444j.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i11 = 1;
        for (int i12 = 0; i12 < this.f19216c; i12++) {
            i11 = (i11 * 31) + this.f19215b[i12];
        }
        return i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i11 = this.f19216c;
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f19215b[i12] == iIntValue) {
                return i12;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public final int m10588j(int i11) {
        m10587h(i11);
        return this.f19215b[i11];
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3430b, java.util.AbstractList, java.util.List
    public final Object remove(int i11) {
        m10440e();
        m10587h(i11);
        int[] iArr = this.f19215b;
        int i12 = iArr[i11];
        int i13 = this.f19216c;
        if (i11 < i13 - 1) {
            System.arraycopy(iArr, i11 + 1, iArr, i11, (i13 - i11) - 1);
        }
        this.f19216c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i12);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i11, int i12) {
        m10440e();
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f19215b;
        System.arraycopy(iArr, i12, iArr, i11, this.f19216c - i12);
        this.f19216c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m10440e();
        m10587h(i11);
        int[] iArr = this.f19215b;
        int i12 = iArr[i11];
        iArr[i11] = iIntValue;
        return Integer.valueOf(i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19216c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m10586f(((Integer) obj).intValue());
        return true;
    }
}
