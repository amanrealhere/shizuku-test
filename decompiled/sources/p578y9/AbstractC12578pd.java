package p578y9;

import mu.AbstractC7329l;

/* JADX INFO: renamed from: y9.pd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12578pd {
    /* JADX INFO: renamed from: a */
    public static final Object[] m22098a(Object[] objArr, int i11, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        AbstractC7329l.m15695l(0, i11, 6, objArr, objArr2);
        AbstractC7329l.m15691h(i11 + 2, i11, objArr.length, objArr, objArr2);
        objArr2[i11] = obj;
        objArr2[i11 + 1] = obj2;
        return objArr2;
    }

    /* JADX INFO: renamed from: b */
    public static final Object[] m22099b(int i11, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        AbstractC7329l.m15695l(0, i11, 6, objArr, objArr2);
        AbstractC7329l.m15691h(i11, i11 + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    /* JADX INFO: renamed from: c */
    public static final Object[] m22100c(int i11, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        AbstractC7329l.m15695l(0, i11, 6, objArr, objArr2);
        AbstractC7329l.m15691h(i11, i11 + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }

    /* JADX INFO: renamed from: d */
    public static final int m22101d(int i11, int i12) {
        return (i11 >> i12) & 31;
    }
}
