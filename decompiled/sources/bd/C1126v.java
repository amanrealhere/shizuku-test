package bd;

import java.lang.reflect.Method;
import p016an.C0275a;

/* JADX INFO: renamed from: bd.v */
/* JADX INFO: loaded from: classes.dex */
public final class C1126v extends AbstractC1128x {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Method f4989b;

    public C1126v(Method method) {
        this.f4989b = method;
    }

    @Override // bd.AbstractC1128x
    /* JADX INFO: renamed from: a */
    public final Object mo2797a(Class cls) {
        String strM579g = C0275a.m579g(cls);
        if (strM579g != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strM579g));
        }
        return this.f4989b.invoke(null, cls, Object.class);
    }
}
