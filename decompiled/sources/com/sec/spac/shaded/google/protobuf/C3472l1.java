package com.sec.spac.shaded.google.protobuf;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.l1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3472l1 extends AbstractC3430b implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final Object[] f19238d;

    /* JADX INFO: renamed from: e */
    public static final C3472l1 f19239e;

    /* JADX INFO: renamed from: b */
    public Object[] f19240b;

    /* JADX INFO: renamed from: c */
    public int f19241c;

    static {
        Object[] objArr = new Object[0];
        f19238d = objArr;
        f19239e = new C3472l1(objArr, 0, false);
    }

    public C3472l1(Object[] objArr, int i11, boolean z9) {
        super(z9);
        this.f19240b = objArr;
        this.f19241c = i11;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m10440e();
        int i11 = this.f19241c;
        Object[] objArr = this.f19240b;
        if (i11 == objArr.length) {
            this.f19240b = Arrays.copyOf(this.f19240b, AbstractC2834b.m8486c(objArr.length, 3, 2, 1, 10));
        }
        Object[] objArr2 = this.f19240b;
        int i12 = this.f19241c;
        this.f19241c = i12 + 1;
        objArr2[i12] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3483o0
    /* JADX INFO: renamed from: c */
    public final InterfaceC3483o0 mo10585c(int i11) {
        if (i11 >= this.f19241c) {
            return new C3472l1(i11 == 0 ? f19238d : Arrays.copyOf(this.f19240b, i11), this.f19241c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3430b, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int i11 = this.f19241c;
        if (i11 != list.size()) {
            return false;
        }
        if (!(obj instanceof C3472l1)) {
            for (int i12 = 0; i12 < i11; i12++) {
                if (!this.f19240b[i12].equals(list.get(i12))) {
                    return false;
                }
            }
            return true;
        }
        C3472l1 c3472l1 = (C3472l1) obj;
        for (int i13 = 0; i13 < i11; i13++) {
            if (!this.f19240b[i13].equals(c3472l1.f19240b[i13])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m10639f(int i11) {
        if (i11 < 0 || i11 >= this.f19241c) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Index:", ", Size:");
            sbM19444j.append(this.f19241c);
            throw new IndexOutOfBoundsException(sbM19444j.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        m10639f(i11);
        return this.f19240b[i11];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i11 = this.f19241c;
        int iHashCode = 1;
        for (int i12 = 0; i12 < i11; i12++) {
            iHashCode = (iHashCode * 31) + this.f19240b[i12].hashCode();
        }
        return iHashCode;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3430b, java.util.AbstractList, java.util.List
    public final Object remove(int i11) {
        m10440e();
        m10639f(i11);
        Object[] objArr = this.f19240b;
        Object obj = objArr[i11];
        int i12 = this.f19241c;
        if (i11 < i12 - 1) {
            System.arraycopy(objArr, i11 + 1, objArr, i11, (i12 - i11) - 1);
        }
        this.f19241c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        m10440e();
        m10639f(i11);
        Object[] objArr = this.f19240b;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19241c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        int i12;
        m10440e();
        if (i11 >= 0 && i11 <= (i12 = this.f19241c)) {
            Object[] objArr = this.f19240b;
            if (i12 < objArr.length) {
                System.arraycopy(objArr, i11, objArr, i11 + 1, i12 - i11);
            } else {
                Object[] objArr2 = new Object[AbstractC2834b.m8486c(objArr.length, 3, 2, 1, 10)];
                System.arraycopy(this.f19240b, 0, objArr2, 0, i11);
                System.arraycopy(this.f19240b, i11, objArr2, i11 + 1, this.f19241c - i11);
                this.f19240b = objArr2;
            }
            this.f19240b[i11] = obj;
            this.f19241c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Index:", ", Size:");
        sbM19444j.append(this.f19241c);
        throw new IndexOutOfBoundsException(sbM19444j.toString());
    }
}
