package p545x9;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0934w;
import p405qu.C8703g;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;

/* JADX INFO: renamed from: x9.z6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11960z6 {
    /* JADX INFO: renamed from: a */
    public static InterfaceC8701e m21364a(InterfaceC8701e interfaceC8701e, InterfaceC8702f key) {
        AbstractC6405j.m14278f(key, "key");
        if (AbstractC6405j.m14274b(interfaceC8701e.getKey(), key)) {
            return interfaceC8701e;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static CoroutineContext m21365b(InterfaceC8701e interfaceC8701e, InterfaceC8702f key) {
        AbstractC6405j.m14278f(key, "key");
        return AbstractC6405j.m14274b(interfaceC8701e.getKey(), key) ? C8703g.f36530a : interfaceC8701e;
    }

    /* JADX INFO: renamed from: c */
    public static CoroutineContext m21366c(CoroutineContext context, InterfaceC8701e interfaceC8701e) {
        AbstractC6405j.m14278f(context, "context");
        return context == C8703g.f36530a ? interfaceC8701e : (CoroutineContext) context.mo2089P(interfaceC8701e, new C0934w(26));
    }
}
