package p545x9;

import kotlin.jvm.internal.AbstractC6405j;
import sv.C9543i;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: x9.e9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11711e9 {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC9542h m20985a(InterfaceC9542h first, InterfaceC9542h second) {
        AbstractC6405j.m14278f(first, "first");
        AbstractC6405j.m14278f(second, "second");
        if (first.isEmpty()) {
            return second;
        }
        return second.isEmpty() ? first : new C9543i(new InterfaceC9542h[]{first, second});
    }
}
