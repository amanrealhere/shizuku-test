package p475ub;

import ac.C0225k;
import java.util.Iterator;

/* JADX INFO: renamed from: ub.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10339a0 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f41478a;

    public C10339a0(Object obj) {
        this.f41478a = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0225k(this);
    }
}
