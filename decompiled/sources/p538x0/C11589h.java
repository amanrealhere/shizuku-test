package p538x0;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p000a.AbstractC0000a;
import p080d1.C3713s;

/* JADX INFO: renamed from: x0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C11589h extends AbstractC11583b {

    /* JADX INFO: renamed from: b */
    public static final C11589h f44840b = new C11589h(new Object[0]);

    /* JADX INFO: renamed from: a */
    public final Object[] f44841a;

    public C11589h(Object[] objArr) {
        this.f44841a = objArr;
    }

    @Override // mu.AbstractC7310a
    /* JADX INFO: renamed from: e */
    public final int mo13558e() {
        return this.f44841a.length;
    }

    @Override // p538x0.AbstractC11583b
    /* JADX INFO: renamed from: f */
    public final AbstractC11583b mo20853f(int i11, Object obj) {
        Object[] objArr = this.f44841a;
        AbstractC0000a.m1b(i11, objArr.length);
        if (i11 == objArr.length) {
            return mo20854h(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            AbstractC7329l.m15695l(0, i11, 6, objArr, objArr2);
            AbstractC7329l.m15691h(i11 + 1, i11, objArr.length, objArr, objArr2);
            objArr2[i11] = obj;
            return new C11589h(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, size)");
        AbstractC7329l.m15691h(i11 + 1, i11, objArr.length - 1, objArr, objArrCopyOf);
        objArrCopyOf[i11] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new C11585d(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC0000a.m0a(i11, mo13558e());
        return this.f44841a[i11];
    }

    @Override // p538x0.AbstractC11583b
    /* JADX INFO: renamed from: h */
    public final AbstractC11583b mo20854h(Object obj) {
        Object[] objArr = this.f44841a;
        if (objArr.length >= 32) {
            Object[] objArr2 = new Object[32];
            objArr2[0] = obj;
            return new C11585d(objArr, objArr2, objArr.length + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[objArr.length] = obj;
        return new C11589h(objArrCopyOf);
    }

    @Override // mu.AbstractC7318e, java.util.List
    public final int indexOf(Object obj) {
        return AbstractC7329l.m15667A(obj, this.f44841a);
    }

    @Override // p538x0.AbstractC11583b
    /* JADX INFO: renamed from: j */
    public final AbstractC11583b mo20855j(Collection collection) {
        Object[] objArr = this.f44841a;
        if (collection.size() + objArr.length > 32) {
            C11586e c11586eMo20856k = mo20856k();
            c11586eMo20856k.addAll(collection);
            return c11586eMo20856k.m20886h();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new C11589h(objArrCopyOf);
    }

    @Override // p538x0.AbstractC11583b
    /* JADX INFO: renamed from: k */
    public final C11586e mo20856k() {
        return new C11586e(this, null, this.f44841a, 0);
    }

    @Override // p538x0.AbstractC11583b
    /* JADX INFO: renamed from: l */
    public final AbstractC11583b mo20857l(C3713s c3713s) {
        Object[] objArr = this.f44841a;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z9 = false;
        for (int i11 = 0; i11 < length2; i11++) {
            Object obj = objArr[i11];
            if (((Boolean) c3713s.invoke(obj)).booleanValue()) {
                if (!z9) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, size)");
                    z9 = true;
                    length = i11;
                }
            } else if (z9) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? f44840b : new C11589h(AbstractC7329l.m15698o(0, length, objArrCopyOf));
    }

    @Override // mu.AbstractC7318e, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f44841a;
        AbstractC6405j.m14278f(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i11 = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i11 >= 0) {
                        length = i11;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i12 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i12 < 0) {
                        break;
                    }
                    length2 = i12;
                }
            }
        }
        return -1;
    }

    @Override // mu.AbstractC7318e, java.util.List
    public final ListIterator listIterator(int i11) {
        Object[] objArr = this.f44841a;
        AbstractC0000a.m1b(i11, objArr.length);
        return new C11584c(i11, objArr.length, objArr);
    }

    @Override // p538x0.AbstractC11583b
    /* JADX INFO: renamed from: q */
    public final AbstractC11583b mo20858q(int i11) {
        Object[] objArr = this.f44841a;
        AbstractC0000a.m0a(i11, objArr.length);
        if (objArr.length == 1) {
            return f44840b;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
        AbstractC7329l.m15691h(i11, i11 + 1, objArr.length, objArr, objArrCopyOf);
        return new C11589h(objArrCopyOf);
    }

    @Override // p538x0.AbstractC11583b
    /* JADX INFO: renamed from: r */
    public final AbstractC11583b mo20859r(int i11, Object obj) {
        Object[] objArr = this.f44841a;
        AbstractC0000a.m0a(i11, objArr.length);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i11] = obj;
        return new C11589h(objArrCopyOf);
    }
}
