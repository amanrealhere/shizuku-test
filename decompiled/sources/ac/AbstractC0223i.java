package ac;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import p104dv.AbstractC4040a;
import p578y9.AbstractC12580pf;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ac.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0223i extends AbstractC0217c implements Set {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f679c = 0;

    /* JADX INFO: renamed from: b */
    public transient AbstractC0220f f680b;

    /* JADX INFO: renamed from: q */
    public static int m549q(int i11) {
        int iMax = Math.max(i11, 2);
        if (iMax >= 751619276) {
            AbstractC12580pf.m22108e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: r */
    public static AbstractC0223i m550r(int i11, Object... objArr) {
        if (i11 == 0) {
            return C0237w.f721M;
        }
        if (i11 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new C0238x(obj);
        }
        int iM549q = m549q(i11);
        Object[] objArr2 = new Object[iM549q];
        int i12 = iM549q - 1;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < i11; i15++) {
            Object obj2 = objArr[i15];
            if (obj2 == null) {
                throw new NullPointerException(AbstractC8471a.m17545f(i15, "at index "));
            }
            int iHashCode = obj2.hashCode();
            int iM11467d = AbstractC4040a.m11467d(iHashCode);
            while (true) {
                int i16 = iM11467d & i12;
                Object obj3 = objArr2[i16];
                if (obj3 == null) {
                    objArr[i14] = obj2;
                    objArr2[i16] = obj2;
                    i13 += iHashCode;
                    i14++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iM11467d++;
            }
        }
        Arrays.fill(objArr, i14, i11, (Object) null);
        if (i14 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new C0238x(obj4);
        }
        if (m549q(i14) < iM549q / 2) {
            return m550r(i14, objArr);
        }
        int length = objArr.length;
        if (i14 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i14);
        }
        return new C0237w(i13, i12, i14, objArr, objArr2);
    }

    /* JADX INFO: renamed from: s */
    public static AbstractC0223i m551s(Collection collection) {
        if ((collection instanceof AbstractC0223i) && !(collection instanceof SortedSet)) {
            AbstractC0223i abstractC0223i = (AbstractC0223i) collection;
            if (!abstractC0223i.mo511l()) {
                return abstractC0223i;
            }
        }
        Object[] array = collection.toArray();
        return m550r(array.length, array);
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: e */
    public AbstractC0220f mo506e() {
        AbstractC0220f abstractC0220f = this.f680b;
        if (abstractC0220f != null) {
            return abstractC0220f;
        }
        AbstractC0220f abstractC0220fMo552t = mo552t();
        this.f680b = abstractC0220fMo552t;
        return abstractC0220fMo552t;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC0223i) && (this instanceof C0237w) && (((AbstractC0223i) obj) instanceof C0237w) && hashCode() != obj.hashCode()) {
            return false;
        }
        if (this != obj) {
            if (obj instanceof Set) {
                Set set = (Set) obj;
                try {
                    if (size() != set.size() || !containsAll(set)) {
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator it = iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i11 = ~(~(i11 + (next != null ? next.hashCode() : 0)));
        }
        return i11;
    }

    /* JADX INFO: renamed from: t */
    public AbstractC0220f mo552t() {
        Object[] array = toArray(AbstractC0217c.f664a);
        C0216b c0216b = AbstractC0220f.f671b;
        return AbstractC0220f.m520q(array.length, array);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC0239y iterator();
}
