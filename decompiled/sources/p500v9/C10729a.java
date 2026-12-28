package p500v9;

import java.util.Iterator;
import java.util.Map;
import p474u9.C10077c;

/* JADX INFO: renamed from: v9.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10729a extends AbstractC10741m {

    /* JADX INFO: renamed from: c */
    public final transient C10077c f42852c;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f42853d;

    /* JADX INFO: renamed from: e */
    public final transient int f42854e = 1;

    public C10729a(C10077c c10077c, Object[] objArr) {
        this.f42852c = c10077c;
        this.f42853d = objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f42852c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // p500v9.AbstractC10737i
    /* JADX INFO: renamed from: e */
    public final int mo20066e(Object[] objArr) {
        return m20076k().mo20066e(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return m20076k().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f42854e;
    }
}
