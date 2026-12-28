package ac;

import p104dv.AbstractC4040a;

/* JADX INFO: renamed from: ac.w */
/* JADX INFO: loaded from: classes.dex */
public final class C0237w extends AbstractC0223i {

    /* JADX INFO: renamed from: L */
    public static final Object[] f720L;

    /* JADX INFO: renamed from: M */
    public static final C0237w f721M;

    /* JADX INFO: renamed from: H */
    public final transient int f722H;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f723d;

    /* JADX INFO: renamed from: e */
    public final transient int f724e;

    /* JADX INFO: renamed from: f */
    public final transient Object[] f725f;

    /* JADX INFO: renamed from: s */
    public final transient int f726s;

    static {
        Object[] objArr = new Object[0];
        f720L = objArr;
        f721M = new C0237w(0, 0, 0, objArr, objArr);
    }

    public C0237w(int i11, int i12, int i13, Object[] objArr, Object[] objArr2) {
        this.f723d = objArr;
        this.f724e = i11;
        this.f725f = objArr2;
        this.f726s = i12;
        this.f722H = i13;
    }

    @Override // ac.AbstractC0217c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f725f;
            if (objArr.length != 0) {
                int iM11467d = AbstractC4040a.m11467d(obj.hashCode());
                while (true) {
                    int i11 = iM11467d & this.f726s;
                    Object obj2 = objArr[i11];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iM11467d = i11 + 1;
                }
            }
        }
        return false;
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: f */
    public final int mo507f(int i11, Object[] objArr) {
        Object[] objArr2 = this.f723d;
        int i12 = this.f722H;
        System.arraycopy(objArr2, 0, objArr, i11, i12);
        return i11 + i12;
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: h */
    public final Object[] mo508h() {
        return this.f723d;
    }

    @Override // ac.AbstractC0223i, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f724e;
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: j */
    public final int mo509j() {
        return this.f722H;
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: k */
    public final int mo510k() {
        return 0;
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: l */
    public final boolean mo511l() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f722H;
    }

    @Override // ac.AbstractC0223i
    /* JADX INFO: renamed from: t */
    public final AbstractC0220f mo552t() {
        return AbstractC0220f.m520q(this.f722H, this.f723d);
    }

    @Override // ac.AbstractC0223i
    /* JADX INFO: renamed from: v */
    public final AbstractC0239y iterator() {
        return mo506e().listIterator(0);
    }
}
