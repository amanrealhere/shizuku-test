package cd;

import gd.C5130a;
import java.util.Date;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.InterfaceC13104h0;

/* JADX INFO: renamed from: cd.e */
/* JADX INFO: loaded from: classes.dex */
public class C1638e implements InterfaceC13104h0 {
    @Override // p610zc.InterfaceC13104h0
    /* JADX INFO: renamed from: a */
    public final AbstractC13102g0 mo2773a(C13107k c13107k, C5130a c5130a) {
        if (c5130a.getRawType() == Date.class) {
            return new C1647h(AbstractC1644g.f6599b, 2, 2);
        }
        return null;
    }

    public final String toString() {
        return "DefaultDateTypeAdapter#DEFAULT_STYLE_FACTORY";
    }
}
