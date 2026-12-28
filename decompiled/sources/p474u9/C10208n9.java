package p474u9;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: u9.n9 */
/* JADX INFO: loaded from: classes.dex */
public final class C10208n9 extends AbstractC10175k9 {

    /* JADX INFO: renamed from: c */
    public final transient C10077c f41260c;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f41261d;

    /* JADX INFO: renamed from: e */
    public final transient int f41262e = 1;

    public C10208n9(C10077c c10077c, Object[] objArr) {
        this.f41260c = c10077c;
        this.f41261d = objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f41260c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // p474u9.AbstractC10131g9
    /* JADX INFO: renamed from: e */
    public final int mo19320e(Object[] objArr) {
        AbstractC10164j9 c10197m9 = this.f41237b;
        if (c10197m9 == null) {
            c10197m9 = new C10197m9(this);
            this.f41237b = c10197m9;
        }
        return c10197m9.mo19320e(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AbstractC10164j9 c10197m9 = this.f41237b;
        if (c10197m9 == null) {
            c10197m9 = new C10197m9(this);
            this.f41237b = c10197m9;
        }
        return c10197m9.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f41262e;
    }
}
