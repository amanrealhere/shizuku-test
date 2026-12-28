package p522w9;

import java.util.Iterator;
import java.util.Map;
import p474u9.C10077c;

/* JADX INFO: renamed from: w9.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11083h0 extends AbstractC11007d0 {

    /* JADX INFO: renamed from: c */
    public final transient C10077c f43883c;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f43884d;

    /* JADX INFO: renamed from: e */
    public final transient int f43885e = 1;

    public C11083h0(C10077c c10077c, Object[] objArr) {
        this.f43883c = c10077c;
        this.f43884d = objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f43883c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // p522w9.AbstractC11398y
    /* JADX INFO: renamed from: e */
    public final int mo20346e(int i11, Object[] objArr) {
        AbstractC10988c0 c11064g0 = this.f43778b;
        if (c11064g0 == null) {
            c11064g0 = new C11064g0(this);
            this.f43778b = c11064g0;
        }
        return c11064g0.mo20346e(i11, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AbstractC10988c0 c11064g0 = this.f43778b;
        if (c11064g0 == null) {
            c11064g0 = new C11064g0(this);
            this.f43778b = c11064g0;
        }
        return c11064g0.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f43885e;
    }
}
