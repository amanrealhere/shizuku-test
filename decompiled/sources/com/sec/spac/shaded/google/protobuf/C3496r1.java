package com.sec.spac.shaded.google.protobuf;

import androidx.datastore.preferences.protobuf.C0367i1;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.r1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3496r1 extends AbstractMap {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f19268f = 0;

    /* JADX INFO: renamed from: d */
    public volatile C0367i1 f19272d;

    /* JADX INFO: renamed from: c */
    public boolean f19271c = false;

    /* JADX INFO: renamed from: a */
    public Object[] f19269a = null;

    /* JADX INFO: renamed from: b */
    public int f19270b = 0;

    /* JADX INFO: renamed from: e */
    public volatile boolean f19273e = true;

    /* JADX INFO: renamed from: a */
    public final void m10726a() {
        int i11 = this.f19270b - 1;
        if (i11 < 0) {
            return;
        }
        AbstractC2834b.m8509z(this.f19269a[i11 >>> 1]);
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final void m10727b() {
        if (this.f19271c) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10728c(int i11) {
        Object[] objArr = this.f19269a;
        if (objArr == null || objArr.length == 0) {
            this.f19269a = new Object[Math.max(16, i11)];
            return;
        }
        if (i11 > objArr.length) {
            if (!this.f19273e) {
                m10729d();
                if (i11 <= this.f19269a.length) {
                    return;
                }
            }
            Object[] objArr2 = this.f19269a;
            int length = objArr2.length;
            int i12 = length + (length >> 1);
            if (i12 - i11 >= 0) {
                i11 = i12;
            }
            if (i11 - 2147483639 > 0) {
                i11 = 2147483639;
            }
            this.f19269a = Arrays.copyOf(objArr2, i11);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m10727b();
        if (this.f19270b != 0) {
            this.f19269a = null;
            this.f19270b = 0;
            this.f19273e = true;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
        m10729d();
        m10726a();
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m10729d() {
        if (this.f19271c || this.f19273e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f19273e) {
                    return;
                }
                int i11 = this.f19270b;
                if (i11 <= 1) {
                    return;
                }
                int i12 = 0;
                Arrays.sort(this.f19269a, 0, i11);
                int i13 = 0;
                while (true) {
                    int i14 = this.f19270b;
                    if (i12 >= i14) {
                        if (i13 < i14) {
                            this.f19270b = i13;
                            Object[] objArr = this.f19269a;
                            Arrays.fill(objArr, i13, objArr.length, (Object) null);
                        }
                        this.f19273e = true;
                        return;
                    }
                    Object[] objArr2 = this.f19269a;
                    AbstractC2834b.m8509z(objArr2[i12]);
                    if (i13 > 0) {
                        AbstractC2834b.m8509z(objArr2[i13 - 1]);
                        throw null;
                    }
                    objArr2[i13] = null;
                    i13++;
                    i12++;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC3488p1 m10730e() {
        m10729d();
        if (this.f19270b <= 0) {
            throw new ArrayIndexOutOfBoundsException(0);
        }
        AbstractC2834b.m8509z(this.f19269a[0]);
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        m10729d();
        if (this.f19272d == null) {
            this.f19272d = new C0367i1(2, this);
        }
        return this.f19272d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3496r1)) {
            return super.equals(obj);
        }
        C3496r1 c3496r1 = (C3496r1) obj;
        m10729d();
        int i11 = this.f19270b;
        c3496r1.m10729d();
        if (i11 != c3496r1.f19270b) {
            return false;
        }
        Object[] objArr = this.f19269a;
        Object[] objArr2 = c3496r1.f19269a;
        for (int i12 = 0; i12 < i11; i12++) {
            if (!objArr[i12].equals(objArr2[i12])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
        m10729d();
        m10726a();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        m10729d();
        int i11 = this.f19270b;
        int iHashCode = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            iHashCode += this.f19269a[i12].hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return this.f19270b == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj != null) {
            throw new ClassCastException();
        }
        m10727b();
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m10727b();
        if (map instanceof C3496r1) {
            C3496r1 c3496r1 = (C3496r1) map;
            m10728c(this.f19270b + c3496r1.f19270b);
            int i11 = this.f19270b;
            if (i11 < c3496r1.f19270b + i11) {
                throw AbstractC0073a.m154f(c3496r1.f19269a[0]);
            }
            return;
        }
        m10728c(map.size() + this.f19270b);
        Iterator it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                throw new ClassCastException();
            }
            entry.getValue();
            m10727b();
            throw null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m10727b();
        m10729d();
        if (obj != null) {
            throw new ClassCastException();
        }
        m10726a();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        m10729d();
        return this.f19270b;
    }
}
