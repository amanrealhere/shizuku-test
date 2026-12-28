package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0346b1 extends AbstractC0344b implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final C0346b1 f1615d = new C0346b1(new Object[0], 0, false);

    /* JADX INFO: renamed from: b */
    public Object[] f1616b;

    /* JADX INFO: renamed from: c */
    public int f1617c;

    public C0346b1(Object[] objArr, int i11, boolean z9) {
        this.f1614a = z9;
        this.f1616b = objArr;
        this.f1617c = i11;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m898e();
        int i11 = this.f1617c;
        Object[] objArr = this.f1616b;
        if (i11 == objArr.length) {
            this.f1616b = Arrays.copyOf(objArr, ((i11 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f1616b;
        int i12 = this.f1617c;
        this.f1617c = i12 + 1;
        objArr2[i12] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m899f(int i11) {
        if (i11 < 0 || i11 >= this.f1617c) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Index:", ", Size:");
            sbM19444j.append(this.f1617c);
            throw new IndexOutOfBoundsException(sbM19444j.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        m899f(i11);
        return this.f1616b[i11];
    }

    /* JADX INFO: renamed from: h */
    public final C0346b1 m900h(int i11) {
        if (i11 >= this.f1617c) {
            return new C0346b1(Arrays.copyOf(this.f1616b, i11), this.f1617c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0344b, java.util.AbstractList, java.util.List
    public final Object remove(int i11) {
        m898e();
        m899f(i11);
        Object[] objArr = this.f1616b;
        Object obj = objArr[i11];
        int i12 = this.f1617c;
        if (i11 < i12 - 1) {
            System.arraycopy(objArr, i11 + 1, objArr, i11, (i12 - i11) - 1);
        }
        this.f1617c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        m898e();
        m899f(i11);
        Object[] objArr = this.f1616b;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1617c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        int i12;
        m898e();
        if (i11 >= 0 && i11 <= (i12 = this.f1617c)) {
            Object[] objArr = this.f1616b;
            if (i12 < objArr.length) {
                System.arraycopy(objArr, i11, objArr, i11 + 1, i12 - i11);
            } else {
                Object[] objArr2 = new Object[((i12 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i11);
                System.arraycopy(this.f1616b, i11, objArr2, i11 + 1, this.f1617c - i11);
                this.f1616b = objArr2;
            }
            this.f1616b[i11] = obj;
            this.f1617c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Index:", ", Size:");
        sbM19444j.append(this.f1617c);
        throw new IndexOutOfBoundsException(sbM19444j.toString());
    }
}
