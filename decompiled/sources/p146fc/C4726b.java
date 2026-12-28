package p146fc;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: fc.b */
/* JADX INFO: loaded from: classes.dex */
public final class C4726b extends AbstractList implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: a */
    public final int[] f23063a;

    /* JADX INFO: renamed from: b */
    public final int f23064b;

    /* JADX INFO: renamed from: c */
    public final int f23065c;

    public C4726b(int i11, int i12, int[] iArr) {
        this.f23063a = iArr;
        this.f23064b = i11;
        this.f23065c = i12;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i11 = this.f23064b;
        while (i11 < this.f23065c) {
            if (this.f23063a[i11] == iIntValue) {
                if (i11 != -1) {
                    return true;
                }
                return false;
            }
            i11++;
        }
        i11 = -1;
        if (i11 != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4726b)) {
            return super.equals(obj);
        }
        C4726b c4726b = (C4726b) obj;
        int size = size();
        if (c4726b.size() != size) {
            return false;
        }
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f23063a[this.f23064b + i11] != c4726b.f23063a[c4726b.f23064b + i11]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        AbstractC12580pf.m22111h(i11, size());
        return Integer.valueOf(this.f23063a[this.f23064b + i11]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iHashCode = 1;
        for (int i11 = this.f23064b; i11 < this.f23065c; i11++) {
            iHashCode = (iHashCode * 31) + Integer.hashCode(this.f23063a[i11]);
        }
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i11 = this.f23064b;
            int i12 = i11;
            while (i12 < this.f23065c) {
                if (this.f23063a[i12] != iIntValue) {
                    i12++;
                } else if (i12 >= 0) {
                    return i12 - i11;
                }
            }
            i12 = -1;
            if (i12 >= 0) {
                return i12 - i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i11;
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i12 = this.f23065c;
            do {
                i12--;
                i11 = this.f23064b;
                if (i12 < i11) {
                    i12 = -1;
                    break;
                }
            } while (this.f23063a[i12] != iIntValue);
            if (i12 >= 0) {
                return i12 - i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        Integer num = (Integer) obj;
        AbstractC12580pf.m22111h(i11, size());
        int i12 = this.f23064b + i11;
        int[] iArr = this.f23063a;
        int i13 = iArr[i12];
        num.getClass();
        iArr[i12] = num.intValue();
        return Integer.valueOf(i13);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f23065c - this.f23064b;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public final Spliterator spliterator() {
        return Spliterators.spliterator(this.f23063a, this.f23064b, this.f23065c, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i11, int i12) {
        AbstractC12580pf.m22114k(i11, i12, size());
        if (i11 == i12) {
            return Collections.EMPTY_LIST;
        }
        int i13 = this.f23064b;
        return new C4726b(i11 + i13, i13 + i12, this.f23063a);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(size() * 5);
        sb2.append('[');
        int[] iArr = this.f23063a;
        int i11 = this.f23064b;
        sb2.append(iArr[i11]);
        while (true) {
            i11++;
            if (i11 >= this.f23065c) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(ArcCommonLog.TAG_COMMA);
            sb2.append(iArr[i11]);
        }
    }
}
