package p475ub;

import androidx.datastore.preferences.protobuf.C0367i1;
import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: renamed from: ub.c */
/* JADX INFO: loaded from: classes.dex */
public final class C10342c extends AbstractMap implements Cloneable {

    /* JADX INFO: renamed from: a */
    public int f41483a;

    /* JADX INFO: renamed from: b */
    public Object[] f41484b;

    /* JADX INFO: renamed from: b */
    public static C10342c m19601b() {
        return new C10342c();
    }

    @Override // java.util.AbstractMap
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C10342c clone() {
        try {
            C10342c c10342c = (C10342c) super.clone();
            Object[] objArr = this.f41484b;
            if (objArr != null) {
                int length = objArr.length;
                Object[] objArr2 = new Object[length];
                c10342c.f41484b = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
            }
            return c10342c;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m19603c(Object obj) {
        int i11 = this.f41483a << 1;
        Object[] objArr = this.f41484b;
        for (int i12 = 0; i12 < i11; i12 += 2) {
            Object obj2 = objArr[i12];
            if (obj == null) {
                if (obj2 == null) {
                    return i12;
                }
            } else {
                if (obj.equals(obj2)) {
                    return i12;
                }
            }
        }
        return -2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f41483a = 0;
        this.f41484b = null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return -2 != m19603c(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        int i11 = this.f41483a << 1;
        Object[] objArr = this.f41484b;
        for (int i12 = 1; i12 < i11; i12 += 2) {
            Object obj2 = objArr[i12];
            if (obj == null) {
                if (obj2 == null) {
                    return true;
                }
            } else {
                if (obj.equals(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final Object m19604d(int i11) {
        int i12 = this.f41483a << 1;
        if (i11 < 0 || i11 >= i12) {
            return null;
        }
        int i13 = i11 + 1;
        Object obj = i13 < 0 ? null : this.f41484b[i13];
        Object[] objArr = this.f41484b;
        int i14 = (i12 - i11) - 2;
        if (i14 != 0) {
            System.arraycopy(objArr, i11 + 2, objArr, i11, i14);
        }
        this.f41483a--;
        Object[] objArr2 = this.f41484b;
        objArr2[i12 - 2] = null;
        objArr2[i12 - 1] = null;
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new C0367i1(3, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        int iM19603c = m19603c(obj) + 1;
        if (iM19603c < 0) {
            return null;
        }
        return this.f41484b[iM19603c];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int iM19603c = m19603c(obj) >> 1;
        if (iM19603c == -1) {
            iM19603c = this.f41483a;
        }
        if (iM19603c < 0) {
            throw new IndexOutOfBoundsException();
        }
        int i11 = iM19603c + 1;
        if (i11 < 0) {
            throw new IndexOutOfBoundsException();
        }
        Object[] objArr = this.f41484b;
        int i12 = i11 << 1;
        int length = objArr == null ? 0 : objArr.length;
        if (i12 > length) {
            int i13 = (length / 2) * 3;
            int i14 = i13 + 1;
            if (i14 % 2 != 0) {
                i14 = i13 + 2;
            }
            if (i14 >= i12) {
                i12 = i14;
            }
            if (i12 == 0) {
                this.f41484b = null;
            } else {
                int i15 = this.f41483a;
                if (i15 == 0 || i12 != objArr.length) {
                    Object[] objArr2 = new Object[i12];
                    this.f41484b = objArr2;
                    if (i15 != 0) {
                        System.arraycopy(objArr, 0, objArr2, 0, i15 << 1);
                    }
                }
            }
        }
        int i16 = iM19603c << 1;
        int i17 = i16 + 1;
        Object obj3 = i17 >= 0 ? this.f41484b[i17] : null;
        Object[] objArr3 = this.f41484b;
        objArr3[i16] = obj;
        objArr3[i17] = obj2;
        if (i11 > this.f41483a) {
            this.f41483a = i11;
        }
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        return m19604d(m19603c(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f41483a;
    }
}
