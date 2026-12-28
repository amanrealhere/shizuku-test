package p578y9;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: y9.h */
/* JADX INFO: loaded from: classes.dex */
public final class C12421h extends AbstractSet {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46710a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12456j f46711b;

    public /* synthetic */ C12421h(C12456j c12456j, int i11) {
        this.f46710a = i11;
        this.f46711b = c12456j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f46710a) {
            case 0:
                this.f46711b.clear();
                break;
            default:
                this.f46711b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f46710a) {
            case 0:
                C12456j c12456j = this.f46711b;
                Map mapM21971d = c12456j.m21971d();
                if (mapM21971d != null) {
                    return mapM21971d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iM21975h = c12456j.m21975h(entry.getKey());
                    if (iM21975h != -1 && AbstractC12364de.m21889a(c12456j.m21970c()[iM21975h], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f46711b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f46710a) {
            case 0:
                C12456j c12456j = this.f46711b;
                Map mapM21971d = c12456j.m21971d();
                return mapM21971d != null ? mapM21971d.entrySet().iterator() : new C12403g(c12456j, 1);
            default:
                C12456j c12456j2 = this.f46711b;
                Map mapM21971d2 = c12456j2.m21971d();
                return mapM21971d2 != null ? mapM21971d2.keySet().iterator() : new C12403g(c12456j2, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f46710a) {
            case 0:
                C12456j c12456j = this.f46711b;
                Map mapM21971d = c12456j.m21971d();
                if (mapM21971d != null) {
                    return mapM21971d.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!c12456j.m21973f()) {
                        int iM21974g = c12456j.m21974g();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = c12456j.f46751a;
                        Objects.requireNonNull(obj2);
                        int iM22247a = AbstractC12740yd.m22247a(key, value, iM21974g, obj2, c12456j.m21968a(), c12456j.m21969b(), c12456j.m21970c());
                        if (iM22247a != -1) {
                            c12456j.m21972e(iM22247a, iM21974g);
                            c12456j.f46756f--;
                            c12456j.f46755e += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                C12456j c12456j2 = this.f46711b;
                Map mapM21971d2 = c12456j2.m21971d();
                if (mapM21971d2 != null) {
                    return mapM21971d2.keySet().remove(obj);
                }
                return c12456j2.m21977j(obj) != C12456j.f46748M;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f46710a) {
            case 0:
                break;
        }
        return this.f46711b.size();
    }
}
