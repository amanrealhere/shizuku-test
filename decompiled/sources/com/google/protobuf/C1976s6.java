package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: com.google.protobuf.s6 */
/* JADX INFO: loaded from: classes.dex */
public final class C1976s6 extends AbstractC1825g implements InterfaceC2024w6, RandomAccess, InterfaceC2038x8 {

    /* JADX INFO: renamed from: d */
    public static final C1976s6 f8080d = new C1976s6(new int[0], 0, false);

    /* JADX INFO: renamed from: b */
    public int[] f8081b;

    /* JADX INFO: renamed from: c */
    public int f8082c;

    public C1976s6(int[] iArr, int i11, boolean z9) {
        super(z9);
        this.f8081b = iArr;
        this.f8082c = i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        int i12;
        int iIntValue = ((Integer) obj).intValue();
        m4038e();
        if (i11 < 0 || i11 > (i12 = this.f8082c)) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Index:", ", Size:");
            sbM19444j.append(this.f8082c);
            throw new IndexOutOfBoundsException(sbM19444j.toString());
        }
        int[] iArr = this.f8081b;
        if (i12 < iArr.length) {
            System.arraycopy(iArr, i11, iArr, i11 + 1, i12 - i11);
        } else {
            int[] iArr2 = new int[((i12 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            System.arraycopy(this.f8081b, i11, iArr2, i11 + 1, this.f8082c - i11);
            this.f8081b = iArr2;
        }
        this.f8081b[i11] = iIntValue;
        this.f8082c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC1825g, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m4038e();
        Charset charset = AbstractC2048y6.f8318a;
        collection.getClass();
        if (!(collection instanceof C1976s6)) {
            return super.addAll(collection);
        }
        C1976s6 c1976s6 = (C1976s6) collection;
        int i11 = c1976s6.f8082c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f8082c;
        if (EnumC1814f0.EDITION_MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        int[] iArr = this.f8081b;
        if (i13 > iArr.length) {
            this.f8081b = Arrays.copyOf(iArr, i13);
        }
        System.arraycopy(c1976s6.f8081b, 0, this.f8081b, this.f8082c, c1976s6.f8082c);
        this.f8082c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.InterfaceC2036x6
    /* JADX INFO: renamed from: c */
    public final InterfaceC2036x6 mo4280c(int i11) {
        if (i11 >= this.f8082c) {
            return new C1976s6(Arrays.copyOf(this.f8081b, i11), this.f8082c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.AbstractC1825g, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1976s6)) {
            return super.equals(obj);
        }
        C1976s6 c1976s6 = (C1976s6) obj;
        if (this.f8082c != c1976s6.f8082c) {
            return false;
        }
        int[] iArr = c1976s6.f8081b;
        for (int i11 = 0; i11 < this.f8082c; i11++) {
            if (this.f8081b[i11] != iArr[i11]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        return Integer.valueOf(m4608k(i11));
    }

    /* JADX INFO: renamed from: h */
    public final void m4606h(int i11) {
        m4038e();
        int i12 = this.f8082c;
        int[] iArr = this.f8081b;
        if (i12 == iArr.length) {
            int[] iArr2 = new int[((i12 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i12);
            this.f8081b = iArr2;
        }
        int[] iArr3 = this.f8081b;
        int i13 = this.f8082c;
        this.f8082c = i13 + 1;
        iArr3[i13] = i11;
    }

    @Override // com.google.protobuf.AbstractC1825g, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i11 = 1;
        for (int i12 = 0; i12 < this.f8082c; i12++) {
            i11 = (i11 * 31) + this.f8081b[i12];
        }
        return i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i11 = this.f8082c;
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f8081b[i12] == iIntValue) {
                return i12;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public final void m4607j(int i11) {
        if (i11 < 0 || i11 >= this.f8082c) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Index:", ", Size:");
            sbM19444j.append(this.f8082c);
            throw new IndexOutOfBoundsException(sbM19444j.toString());
        }
    }

    /* JADX INFO: renamed from: k */
    public final int m4608k(int i11) {
        m4607j(i11);
        return this.f8081b[i11];
    }

    @Override // com.google.protobuf.AbstractC1825g, java.util.AbstractList, java.util.List
    public final Object remove(int i11) {
        m4038e();
        m4607j(i11);
        int[] iArr = this.f8081b;
        int i12 = iArr[i11];
        int i13 = this.f8082c;
        if (i11 < i13 - 1) {
            System.arraycopy(iArr, i11 + 1, iArr, i11, (i13 - i11) - 1);
        }
        this.f8082c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i12);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i11, int i12) {
        m4038e();
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f8081b;
        System.arraycopy(iArr, i12, iArr, i11, this.f8082c - i12);
        this.f8082c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m4038e();
        m4607j(i11);
        int[] iArr = this.f8081b;
        int i12 = iArr[i11];
        iArr[i11] = iIntValue;
        return Integer.valueOf(i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8082c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m4606h(((Integer) obj).intValue());
        return true;
    }
}
