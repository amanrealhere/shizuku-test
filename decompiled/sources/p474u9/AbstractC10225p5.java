package p474u9;

import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p077ct.C3540a;
import p077ct.C3548i;

/* JADX INFO: renamed from: u9.p5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10225p5 {
    /* JADX INFO: renamed from: a */
    public static final void m19488a(C3548i c3548i, C3548i other) {
        AbstractC6405j.m14278f(c3548i, "<this>");
        AbstractC6405j.m14278f(other, "other");
        for (C3540a c3540a : AbstractC7332o.m15762v0(other.m10776d().keySet())) {
            AbstractC6405j.m14276d(c3540a, "null cannot be cast to non-null type io.ktor.util.AttributeKey<kotlin.Any>");
            c3548i.m10778f(c3540a, other.m10775c(c3540a));
        }
    }
}
