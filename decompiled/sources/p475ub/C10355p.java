package p475ub;

import androidx.datastore.preferences.protobuf.C0367i1;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: ub.p */
/* JADX INFO: loaded from: classes.dex */
public final class C10355p implements Iterator {

    /* JADX INFO: renamed from: a */
    public boolean f41525a;

    /* JADX INFO: renamed from: b */
    public final C10349j f41526b;

    /* JADX INFO: renamed from: c */
    public final Iterator f41527c;

    public C10355p(C10358s c10358s, C0367i1 c0367i1) {
        this.f41526b = new C10349j((C10350k) c0367i1.f1671b);
        this.f41527c = c10358s.f41530a.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f41526b.hasNext() || this.f41527c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f41525a) {
            C10349j c10349j = this.f41526b;
            if (c10349j.hasNext()) {
                return (Map.Entry) c10349j.next();
            }
            this.f41525a = true;
        }
        return (Map.Entry) this.f41527c.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f41525a) {
            this.f41527c.remove();
        }
        this.f41526b.remove();
    }
}
