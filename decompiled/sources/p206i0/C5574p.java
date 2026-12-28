package p206i0;

import ac.C0222h;
import java.util.Comparator;
import p180h0.C5217q;
import p545x9.AbstractC11726g0;

/* JADX INFO: renamed from: i0.p */
/* JADX INFO: loaded from: classes.dex */
public final class C5574p implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25500a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0222h f25501b;

    public /* synthetic */ C5574p(C0222h c0222h, int i11) {
        this.f25500a = i11;
        this.f25501b = c0222h;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f25500a) {
            case 0:
                Object obj3 = ((C5217q) obj).f24367g;
                C0222h c0222h = this.f25501b;
                return AbstractC11726g0.m21021b(Integer.valueOf(c0222h.mo533d(obj3)), Integer.valueOf(c0222h.mo533d(((C5217q) obj2).f24367g)));
            default:
                Object obj4 = ((C5217q) obj2).f24367g;
                C0222h c0222h2 = this.f25501b;
                return AbstractC11726g0.m21021b(Integer.valueOf(c0222h2.mo533d(obj4)), Integer.valueOf(c0222h2.mo533d(((C5217q) obj).f24367g)));
        }
    }
}
