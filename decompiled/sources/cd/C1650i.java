package cd;

import gd.C5130a;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.InterfaceC13104h0;

/* JADX INFO: renamed from: cd.i */
/* JADX INFO: loaded from: classes.dex */
public class C1650i implements InterfaceC13104h0 {
    @Override // p610zc.InterfaceC13104h0
    /* JADX INFO: renamed from: a */
    public final AbstractC13102g0 mo2773a(C13107k c13107k, C5130a c5130a) {
        Class rawType = c5130a.getRawType();
        if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
            return null;
        }
        if (!rawType.isEnum()) {
            rawType = rawType.getSuperclass();
        }
        return new C1653j(rawType);
    }
}
