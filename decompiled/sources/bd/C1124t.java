package bd;

import java.lang.reflect.Method;
import p016an.C0275a;

/* JADX INFO: renamed from: bd.t */
/* JADX INFO: loaded from: classes.dex */
public final class C1124t extends AbstractC1128x {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Method f4985b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f4986c;

    public C1124t(Method method, Object obj) {
        this.f4985b = method;
        this.f4986c = obj;
    }

    @Override // bd.AbstractC1128x
    /* JADX INFO: renamed from: a */
    public final Object mo2797a(Class cls) {
        String strM579g = C0275a.m579g(cls);
        if (strM579g != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strM579g));
        }
        return this.f4985b.invoke(this.f4986c, cls);
    }
}
