package p545x9;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import pw.C8307g1;
import rw.C9249k;

/* JADX INFO: renamed from: x9.g8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11734g8 {
    /* JADX INFO: renamed from: a */
    public static C9249k m21033a(C8307g1 table) {
        AbstractC6405j.m14278f(table, "table");
        if (table.f35025b.size() == 0) {
            return C9249k.f38171b;
        }
        List list = table.f35025b;
        AbstractC6405j.m14277e(list, "getRequirementList(...)");
        return new C9249k(list);
    }
}
