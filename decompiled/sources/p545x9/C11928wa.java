package p545x9;

import java.util.Iterator;
import java.util.Map;
import p474u9.C10077c;

/* JADX INFO: renamed from: x9.wa */
/* JADX INFO: loaded from: classes.dex */
public final class C11928wa extends AbstractC11892ta {

    /* JADX INFO: renamed from: c */
    public final transient C10077c f45482c;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f45483d;

    /* JADX INFO: renamed from: e */
    public final transient int f45484e = 1;

    public C11928wa(C10077c c10077c, Object[] objArr) {
        this.f45482c = c10077c;
        this.f45483d = objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f45482c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // p545x9.AbstractC11783k9
    /* JADX INFO: renamed from: e */
    public final int mo21093e(Object[] objArr) {
        AbstractC11880sa c11916va = this.f45460b;
        if (c11916va == null) {
            c11916va = new C11916va(this);
            this.f45460b = c11916va;
        }
        return c11916va.mo21093e(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AbstractC11880sa c11916va = this.f45460b;
        if (c11916va == null) {
            c11916va = new C11916va(this);
            this.f45460b = c11916va;
        }
        return c11916va.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f45484e;
    }
}
