package p206i0;

import java.util.Comparator;
import p180h0.C5217q;
import p545x9.AbstractC11726g0;

/* JADX INFO: renamed from: i0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C5572o implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25497a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC5579t f25498b;

    public /* synthetic */ C5572o(InterfaceC5579t interfaceC5579t, int i11) {
        this.f25497a = i11;
        this.f25498b = interfaceC5579t;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f25497a) {
            case 0:
                Object obj3 = ((C5217q) obj).f24367g;
                InterfaceC5579t interfaceC5579t = this.f25498b;
                return AbstractC11726g0.m21021b(Integer.valueOf(interfaceC5579t.mo533d(obj3)), Integer.valueOf(interfaceC5579t.mo533d(((C5217q) obj2).f24367g)));
            default:
                Object obj4 = ((C5217q) obj2).f24367g;
                InterfaceC5579t interfaceC5579t2 = this.f25498b;
                return AbstractC11726g0.m21021b(Integer.valueOf(interfaceC5579t2.mo533d(obj4)), Integer.valueOf(interfaceC5579t2.mo533d(((C5217q) obj).f24367g)));
        }
    }
}
