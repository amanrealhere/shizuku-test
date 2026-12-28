package ps;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: ps.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C8260f extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public static final C8260f f34806b = new C8260f(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Pair it = (Pair) obj;
        AbstractC6405j.m14278f(it, "it");
        return Integer.valueOf(((String) it.f28131a).length());
    }
}
