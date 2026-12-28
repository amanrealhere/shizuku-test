package p475ub;

import androidx.datastore.preferences.protobuf.C0367i1;
import java.util.AbstractSet;
import java.util.Iterator;

/* JADX INFO: renamed from: ub.q */
/* JADX INFO: loaded from: classes.dex */
public final class C10356q extends AbstractSet {

    /* JADX INFO: renamed from: a */
    public final C0367i1 f41528a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10358s f41529b;

    public C10356q(C10358s c10358s) {
        this.f41529b = c10358s;
        this.f41528a = new C0367i1(4, new C10350k(c10358s, c10358s.f41531b.f41489a));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f41529b.f41530a.clear();
        this.f41528a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C10355p(this.f41529b, this.f41528a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f41528a.size() + this.f41529b.f41530a.size();
    }
}
