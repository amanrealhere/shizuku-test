package p610zc;

import cd.AbstractC1654j0;
import p193hd.C5412a;
import p193hd.C5414c;

/* JADX INFO: renamed from: zc.j */
/* JADX INFO: loaded from: classes.dex */
public class C13106j extends AbstractC1654j0 {

    /* JADX INFO: renamed from: a */
    public AbstractC13102g0 f48279a = null;

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) {
        AbstractC13102g0 abstractC13102g0 = this.f48279a;
        if (abstractC13102g0 != null) {
            return abstractC13102g0.mo2771b(c5412a);
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) {
        AbstractC13102g0 abstractC13102g0 = this.f48279a;
        if (abstractC13102g0 == null) {
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
        abstractC13102g0.mo2772c(c5414c, obj);
    }

    @Override // cd.AbstractC1654j0
    /* JADX INFO: renamed from: d */
    public final AbstractC13102g0 mo3490d() {
        AbstractC13102g0 abstractC13102g0 = this.f48279a;
        if (abstractC13102g0 != null) {
            return abstractC13102g0;
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }
}
