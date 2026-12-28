package p355os;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: os.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7979e0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public static final C7979e0 f33870b = new C7979e0(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Pair it = (Pair) obj;
        AbstractC6405j.m14278f(it, "it");
        String str = (String) it.f28131a;
        Object obj2 = it.f28132b;
        if (obj2 == null) {
            return str;
        }
        return str + '=' + String.valueOf(obj2);
    }
}
