package md;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
import p037bu.RunnableC1203a;

/* JADX INFO: renamed from: md.l */
/* JADX INFO: loaded from: classes.dex */
public final class C7257l extends PhantomReference {

    /* JADX INFO: renamed from: a */
    public final Set f30733a;

    /* JADX INFO: renamed from: b */
    public final RunnableC1203a f30734b;

    public /* synthetic */ C7257l(C7246a c7246a, ReferenceQueue referenceQueue, Set set, RunnableC1203a runnableC1203a) {
        super(c7246a, referenceQueue);
        this.f30733a = set;
        this.f30734b = runnableC1203a;
    }
}
