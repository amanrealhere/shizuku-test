package p522w9;

import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.AbstractC7332o;

/* JADX INFO: renamed from: w9.yf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11414yf {
    /* JADX INFO: renamed from: a */
    public static final Object m20683a(Set set, Enum r5, Enum r11, Enum r12, boolean z9) {
        Enum r1;
        if (!z9) {
            if (r12 != null) {
                set = AbstractC7332o.m15711A0(AbstractC7325h0.m15658f(set, r12));
            }
            return AbstractC7332o.m15750l0(set);
        }
        if (set.contains(r5)) {
            r1 = r5;
        } else {
            r1 = set.contains(r11) ? r11 : null;
        }
        if (AbstractC6405j.m14274b(r1, r5) && AbstractC6405j.m14274b(r12, r11)) {
            return null;
        }
        return r12 == null ? r1 : r12;
    }
}
