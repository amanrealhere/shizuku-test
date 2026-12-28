package kotlin.jvm.internal;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: kotlin.jvm.internal.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6404i {

    /* JADX INFO: renamed from: a */
    public static final Object[] f28148a = new Object[0];

    /* JADX INFO: renamed from: a */
    public static final Object[] m14271a(Collection collection) {
        AbstractC6405j.m14278f(collection, "collection");
        int size = collection.size();
        Object[] objArr = f28148a;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            objArrCopyOf[i11] = it.next();
            if (i12 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i13 = ((i12 * 3) + 1) >>> 1;
                if (i13 <= i12) {
                    i13 = 2147483645;
                    if (i12 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i13);
                AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
            } else if (!it.hasNext()) {
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i12);
                AbstractC6405j.m14277e(objArrCopyOf2, "copyOf(...)");
                return objArrCopyOf2;
            }
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Object[] m14272b(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        AbstractC6405j.m14278f(collection, "collection");
        objArr.getClass();
        int size = collection.size();
        int i11 = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    AbstractC6405j.m14276d(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i12 = i11 + 1;
                    objArrCopyOf[i11] = it.next();
                    if (i12 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i13 = ((i12 * 3) + 1) >>> 1;
                        if (i13 <= i12) {
                            i13 = 2147483645;
                            if (i12 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i13);
                        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf == objArr) {
                            objArr[i12] = null;
                            return objArr;
                        }
                        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i12);
                        AbstractC6405j.m14277e(objArrCopyOf2, "copyOf(...)");
                        return objArrCopyOf2;
                    }
                    i11 = i12;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }
}
