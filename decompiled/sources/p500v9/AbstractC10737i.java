package p500v9;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: renamed from: v9.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10737i extends AbstractCollection implements Serializable {

    /* JADX INFO: renamed from: a */
    public static final Object[] f42865a = new Object[0];

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo20066e(Object[] objArr);

    /* JADX INFO: renamed from: f */
    public int mo20070f() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: h */
    public int mo20071h() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: j */
    public Object[] mo20072j() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f42865a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int size = size();
        int length = objArr.length;
        if (length < size) {
            Object[] objArrMo20072j = mo20072j();
            if (objArrMo20072j != null) {
                return Arrays.copyOfRange(objArrMo20072j, mo20071h(), mo20070f(), objArr.getClass());
            }
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
        } else if (length > size) {
            objArr[size] = null;
        }
        mo20066e(objArr);
        return objArr;
    }
}
