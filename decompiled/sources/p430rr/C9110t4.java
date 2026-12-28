package p430rr;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.t4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9110t4 {

    /* JADX INFO: renamed from: a */
    public final boolean f37736a;

    /* JADX INFO: renamed from: b */
    public final List f37737b;

    /* JADX INFO: renamed from: c */
    public final Collection f37738c;

    /* JADX INFO: renamed from: d */
    public final Collection f37739d;

    /* JADX INFO: renamed from: e */
    public final int f37740e;

    /* JADX INFO: renamed from: f */
    public final C9124v4 f37741f;

    /* JADX INFO: renamed from: g */
    public final boolean f37742g;

    /* JADX INFO: renamed from: h */
    public final boolean f37743h;

    public C9110t4(List list, Collection collection, Collection collection2, C9124v4 c9124v4, boolean z9, boolean z11, boolean z12, int i11) {
        this.f37737b = list;
        AbstractC12580pf.m22112i(collection, "drainedSubstreams");
        this.f37738c = collection;
        this.f37741f = c9124v4;
        this.f37739d = collection2;
        this.f37742g = z9;
        this.f37736a = z11;
        this.f37743h = z12;
        this.f37740e = i11;
        AbstractC12580pf.m22117n("passThrough should imply buffer is null", !z11 || list == null);
        AbstractC12580pf.m22117n("passThrough should imply winningSubstream != null", (z11 && c9124v4 == null) ? false : true);
        AbstractC12580pf.m22117n("passThrough should imply winningSubstream is drained", !z11 || (collection.size() == 1 && collection.contains(c9124v4)) || (collection.size() == 0 && c9124v4.f37885b));
        AbstractC12580pf.m22117n("cancelled should imply committed", (z9 && c9124v4 == null) ? false : true);
    }

    /* JADX INFO: renamed from: a */
    public final C9110t4 m18410a(C9124v4 c9124v4) {
        Collection collectionUnmodifiableCollection;
        AbstractC12580pf.m22117n("hedging frozen", !this.f37743h);
        AbstractC12580pf.m22117n("already committed", this.f37741f == null);
        Collection collection = this.f37739d;
        if (collection == null) {
            collectionUnmodifiableCollection = Collections.singleton(c9124v4);
        } else {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.add(c9124v4);
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
        }
        return new C9110t4(this.f37737b, this.f37738c, collectionUnmodifiableCollection, this.f37741f, this.f37742g, this.f37736a, this.f37743h, this.f37740e + 1);
    }

    /* JADX INFO: renamed from: b */
    public final C9110t4 m18411b(C9124v4 c9124v4) {
        ArrayList arrayList = new ArrayList(this.f37739d);
        arrayList.remove(c9124v4);
        return new C9110t4(this.f37737b, this.f37738c, Collections.unmodifiableCollection(arrayList), this.f37741f, this.f37742g, this.f37736a, this.f37743h, this.f37740e);
    }

    /* JADX INFO: renamed from: c */
    public final C9110t4 m18412c(C9124v4 c9124v4, C9124v4 c9124v5) {
        ArrayList arrayList = new ArrayList(this.f37739d);
        arrayList.remove(c9124v4);
        arrayList.add(c9124v5);
        return new C9110t4(this.f37737b, this.f37738c, Collections.unmodifiableCollection(arrayList), this.f37741f, this.f37742g, this.f37736a, this.f37743h, this.f37740e);
    }

    /* JADX INFO: renamed from: d */
    public final C9110t4 m18413d(C9124v4 c9124v4) {
        c9124v4.f37885b = true;
        Collection collection = this.f37738c;
        if (!collection.contains(c9124v4)) {
            return this;
        }
        ArrayList arrayList = new ArrayList(collection);
        arrayList.remove(c9124v4);
        return new C9110t4(this.f37737b, Collections.unmodifiableCollection(arrayList), this.f37739d, this.f37741f, this.f37742g, this.f37736a, this.f37743h, this.f37740e);
    }

    /* JADX INFO: renamed from: e */
    public final C9110t4 m18414e(C9124v4 c9124v4) {
        List list;
        AbstractC12580pf.m22117n("Already passThrough", !this.f37736a);
        boolean z9 = c9124v4.f37885b;
        Collection collectionUnmodifiableCollection = this.f37738c;
        if (!z9) {
            if (collectionUnmodifiableCollection.isEmpty()) {
                collectionUnmodifiableCollection = Collections.singletonList(c9124v4);
            } else {
                ArrayList arrayList = new ArrayList(collectionUnmodifiableCollection);
                arrayList.add(c9124v4);
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
        }
        Collection collection = collectionUnmodifiableCollection;
        C9124v4 c9124v5 = this.f37741f;
        boolean z11 = c9124v5 != null;
        if (z11) {
            AbstractC12580pf.m22117n("Another RPC attempt has already committed", c9124v5 == c9124v4);
            list = null;
        } else {
            list = this.f37737b;
        }
        return new C9110t4(list, collection, this.f37739d, this.f37741f, this.f37742g, z11, this.f37743h, this.f37740e);
    }
}
