package mu;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: mu.s */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7336s extends AbstractC7335r {
    /* JADX INFO: renamed from: q */
    public static void m15787q(List list, Comparator comparator) {
        AbstractC6405j.m14278f(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
