package bd;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: bd.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1116l extends AbstractSet {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4961a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1118n f4962b;

    public /* synthetic */ C1116l(C1118n c1118n, int i11) {
        this.f4961a = i11;
        this.f4962b = c1118n;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f4961a) {
            case 0:
                this.f4962b.clear();
                break;
            default:
                this.f4962b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        C1117m c1117mM2790a;
        switch (this.f4961a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                C1118n c1118n = this.f4962b;
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                C1117m c1117m = null;
                if (key != null) {
                    try {
                        c1117mM2790a = c1118n.m2790a(key, false);
                    } catch (ClassCastException unused) {
                        c1117mM2790a = null;
                    }
                    break;
                } else {
                    c1117mM2790a = null;
                }
                if (c1117mM2790a != null && Objects.equals(c1117mM2790a.f4963H, entry.getValue())) {
                    c1117m = c1117mM2790a;
                }
                return c1117m != null;
            default:
                return this.f4962b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f4961a) {
            case 0:
                return new C1115k(this.f4962b, 0);
            default:
                return new C1115k(this.f4962b, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        C1117m c1117mM2790a;
        switch (this.f4961a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                C1118n c1118n = this.f4962b;
                C1117m c1117m = null;
                if (key != null) {
                    try {
                        c1117mM2790a = c1118n.m2790a(key, false);
                    } catch (ClassCastException unused) {
                        c1117mM2790a = null;
                    }
                    break;
                } else {
                    c1117mM2790a = null;
                }
                if (c1117mM2790a != null && Objects.equals(c1117mM2790a.f4963H, entry.getValue())) {
                    c1117m = c1117mM2790a;
                }
                if (c1117m == null) {
                    return false;
                }
                c1118n.m2792c(c1117m, true);
                return true;
            default:
                C1118n c1118n2 = this.f4962b;
                C1117m c1117mM2790a2 = null;
                if (obj != null) {
                    try {
                        c1117mM2790a2 = c1118n2.m2790a(obj, false);
                        break;
                    } catch (ClassCastException unused2) {
                    }
                }
                if (c1117mM2790a2 != null) {
                    c1118n2.m2792c(c1117mM2790a2, true);
                }
                return c1117mM2790a2 != null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f4961a) {
            case 0:
                break;
        }
        return this.f4962b.f4977d;
    }
}
