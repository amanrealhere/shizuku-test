package p490ux;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.RandomAccess;
import p474u9.AbstractC10177l0;
import p475ub.C10340b;

/* JADX INFO: renamed from: ux.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C10482e extends AbstractList implements RandomAccess {

    /* JADX INFO: renamed from: a */
    public int f41933a;

    /* JADX INFO: renamed from: b */
    public Object f41934b;

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m19778e(int i11) {
        String str = (i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6 || i11 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6 || i11 == 7) ? 2 : 3];
        switch (i11) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i11 == 2 || i11 == 3) {
            objArr[1] = "iterator";
        } else if (i11 == 5 || i11 == 6 || i11 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i11) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 2 && i11 != 3 && i11 != 5 && i11 != 6 && i11 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        int i11 = this.f41933a;
        if (i11 == 0) {
            this.f41934b = obj;
        } else if (i11 == 1) {
            this.f41934b = new Object[]{this.f41934b, obj};
        } else {
            Object[] objArr = (Object[]) this.f41934b;
            int length = objArr.length;
            if (i11 >= length) {
                int i12 = ((length * 3) / 2) + 1;
                int i13 = i11 + 1;
                if (i12 < i13) {
                    i12 = i13;
                }
                Object[] objArr2 = new Object[i12];
                this.f41934b = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f41933a] = obj;
        }
        this.f41933a++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f41934b = null;
        this.f41933a = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        int i12;
        if (i11 >= 0 && i11 < (i12 = this.f41933a)) {
            return i12 == 1 ? this.f41934b : ((Object[]) this.f41934b)[i11];
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Index: ", ", Size: ");
        sbM19444j.append(this.f41933a);
        throw new IndexOutOfBoundsException(sbM19444j.toString());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        int i11 = this.f41933a;
        if (i11 == 0) {
            return C10481d.f41932a;
        }
        if (i11 == 1) {
            return new C10340b(this);
        }
        Iterator it = super.iterator();
        if (it != null) {
            return it;
        }
        m19778e(3);
        throw null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i11) {
        int i12;
        Object obj;
        if (i11 < 0 || i11 >= (i12 = this.f41933a)) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Index: ", ", Size: ");
            sbM19444j.append(this.f41933a);
            throw new IndexOutOfBoundsException(sbM19444j.toString());
        }
        if (i12 == 1) {
            obj = this.f41934b;
            this.f41934b = null;
        } else {
            Object[] objArr = (Object[]) this.f41934b;
            Object obj2 = objArr[i11];
            if (i12 == 2) {
                this.f41934b = objArr[1 - i11];
            } else {
                int i13 = (i12 - i11) - 1;
                if (i13 > 0) {
                    System.arraycopy(objArr, i11 + 1, objArr, i11, i13);
                }
                objArr[this.f41933a - 1] = null;
            }
            obj = obj2;
        }
        this.f41933a--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        int i12;
        if (i11 < 0 || i11 >= (i12 = this.f41933a)) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Index: ", ", Size: ");
            sbM19444j.append(this.f41933a);
            throw new IndexOutOfBoundsException(sbM19444j.toString());
        }
        if (i12 == 1) {
            Object obj2 = this.f41934b;
            this.f41934b = obj;
            return obj2;
        }
        Object[] objArr = (Object[]) this.f41934b;
        Object obj3 = objArr[i11];
        objArr[i11] = obj;
        return obj3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f41933a;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        int i11 = this.f41933a;
        if (i11 >= 2) {
            Arrays.sort((Object[]) this.f41934b, 0, i11, comparator);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        if (objArr == null) {
            m19778e(4);
            throw null;
        }
        int length = objArr.length;
        int i11 = this.f41933a;
        if (i11 == 1) {
            if (length == 0) {
                Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), 1);
                objArr2[0] = this.f41934b;
                return objArr2;
            }
            objArr[0] = this.f41934b;
        } else {
            if (length < i11) {
                Object[] objArrCopyOf = Arrays.copyOf((Object[]) this.f41934b, i11, objArr.getClass());
                if (objArrCopyOf != null) {
                    return objArrCopyOf;
                }
                m19778e(6);
                throw null;
            }
            if (i11 != 0) {
                System.arraycopy(this.f41934b, 0, objArr, 0, i11);
            }
        }
        int i12 = this.f41933a;
        if (length > i12) {
            objArr[i12] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        int i12;
        if (i11 >= 0 && i11 <= (i12 = this.f41933a)) {
            if (i12 == 0) {
                this.f41934b = obj;
            } else if (i12 == 1 && i11 == 0) {
                this.f41934b = new Object[]{obj, this.f41934b};
            } else {
                Object[] objArr = new Object[i12 + 1];
                if (i12 == 1) {
                    objArr[0] = this.f41934b;
                } else {
                    Object[] objArr2 = (Object[]) this.f41934b;
                    System.arraycopy(objArr2, 0, objArr, 0, i11);
                    System.arraycopy(objArr2, i11, objArr, i11 + 1, this.f41933a - i11);
                }
                objArr[i11] = obj;
                this.f41934b = objArr;
            }
            this.f41933a++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Index: ", ", Size: ");
        sbM19444j.append(this.f41933a);
        throw new IndexOutOfBoundsException(sbM19444j.toString());
    }
}
