package p492v0;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7333p;

/* JADX INFO: renamed from: v0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C10629d implements RandomAccess {

    /* JADX INFO: renamed from: a */
    public Object[] f42455a;

    /* JADX INFO: renamed from: b */
    public C10626a f42456b;

    /* JADX INFO: renamed from: c */
    public int f42457c = 0;

    public C10629d(Object[] objArr) {
        this.f42455a = objArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m19929a(int i11, Object obj) {
        m19937j(this.f42457c + 1);
        Object[] objArr = this.f42455a;
        int i12 = this.f42457c;
        if (i11 != i12) {
            AbstractC7329l.m15691h(i11 + 1, i11, i12, objArr, objArr);
        }
        objArr[i11] = obj;
        this.f42457c++;
    }

    /* JADX INFO: renamed from: b */
    public final void m19930b(Object obj) {
        m19937j(this.f42457c + 1);
        Object[] objArr = this.f42455a;
        int i11 = this.f42457c;
        objArr[i11] = obj;
        this.f42457c = i11 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m19931d(int i11, List list) {
        if (list.isEmpty()) {
            return;
        }
        m19937j(list.size() + this.f42457c);
        Object[] objArr = this.f42455a;
        if (i11 != this.f42457c) {
            AbstractC7329l.m15691h(list.size() + i11, i11, this.f42457c, objArr, objArr);
        }
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            objArr[i11 + i12] = list.get(i12);
        }
        this.f42457c = list.size() + this.f42457c;
    }

    /* JADX INFO: renamed from: e */
    public final void m19932e(int i11, C10629d c10629d) {
        if (c10629d.m19939l()) {
            return;
        }
        m19937j(this.f42457c + c10629d.f42457c);
        Object[] objArr = this.f42455a;
        int i12 = this.f42457c;
        if (i11 != i12) {
            AbstractC7329l.m15691h(c10629d.f42457c + i11, i11, i12, objArr, objArr);
        }
        AbstractC7329l.m15691h(i11, 0, c10629d.f42457c, c10629d.f42455a, objArr);
        this.f42457c += c10629d.f42457c;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m19933f(int i11, Collection collection) {
        int i12 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        m19937j(collection.size() + this.f42457c);
        Object[] objArr = this.f42455a;
        if (i11 != this.f42457c) {
            AbstractC7329l.m15691h(collection.size() + i11, i11, this.f42457c, objArr, objArr);
        }
        for (Object obj : collection) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            objArr[i12 + i11] = obj;
            i12 = i13;
        }
        this.f42457c = collection.size() + this.f42457c;
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final List m19934g() {
        C10626a c10626a = this.f42456b;
        if (c10626a != null) {
            return c10626a;
        }
        C10626a c10626a2 = new C10626a(this);
        this.f42456b = c10626a2;
        return c10626a2;
    }

    /* JADX INFO: renamed from: h */
    public final void m19935h() {
        Object[] objArr = this.f42455a;
        int i11 = this.f42457c;
        while (true) {
            i11--;
            if (-1 >= i11) {
                this.f42457c = 0;
                return;
            }
            objArr[i11] = null;
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m19936i(Object obj) {
        int i11 = this.f42457c - 1;
        if (i11 >= 0) {
            for (int i12 = 0; !AbstractC6405j.m14274b(this.f42455a[i12], obj); i12++) {
                if (i12 != i11) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final void m19937j(int i11) {
        Object[] objArr = this.f42455a;
        if (objArr.length < i11) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i11, objArr.length * 2));
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
            this.f42455a = objArrCopyOf;
        }
    }

    /* JADX INFO: renamed from: k */
    public final int m19938k(Object obj) {
        int i11 = this.f42457c;
        if (i11 <= 0) {
            return -1;
        }
        Object[] objArr = this.f42455a;
        int i12 = 0;
        while (!AbstractC6405j.m14274b(obj, objArr[i12])) {
            i12++;
            if (i12 >= i11) {
                return -1;
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m19939l() {
        return this.f42457c == 0;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m19940m() {
        return this.f42457c != 0;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m19941n(Object obj) {
        int iM19938k = m19938k(obj);
        if (iM19938k < 0) {
            return false;
        }
        m19942o(iM19938k);
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final Object m19942o(int i11) {
        Object[] objArr = this.f42455a;
        Object obj = objArr[i11];
        int i12 = this.f42457c;
        if (i11 != i12 - 1) {
            AbstractC7329l.m15691h(i11, i11 + 1, i12, objArr, objArr);
        }
        int i13 = this.f42457c - 1;
        this.f42457c = i13;
        objArr[i13] = null;
        return obj;
    }

    /* JADX INFO: renamed from: p */
    public final void m19943p(int i11, int i12) {
        if (i12 > i11) {
            int i13 = this.f42457c;
            if (i12 < i13) {
                Object[] objArr = this.f42455a;
                AbstractC7329l.m15691h(i11, i12, i13, objArr, objArr);
            }
            int i14 = this.f42457c;
            int i15 = i14 - (i12 - i11);
            int i16 = i14 - 1;
            if (i15 <= i16) {
                int i17 = i15;
                while (true) {
                    this.f42455a[i17] = null;
                    if (i17 == i16) {
                        break;
                    } else {
                        i17++;
                    }
                }
            }
            this.f42457c = i15;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m19944q(Comparator comparator) {
        Arrays.sort(this.f42455a, 0, this.f42457c, comparator);
    }
}
