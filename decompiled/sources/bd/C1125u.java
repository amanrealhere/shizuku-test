package bd;

import java.lang.reflect.Method;
import p016an.C0275a;

/* JADX INFO: renamed from: bd.u */
/* JADX INFO: loaded from: classes.dex */
public final class C1125u extends AbstractC1128x {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Method f4987b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f4988c;

    public C1125u(Method method, int i11) {
        this.f4987b = method;
        this.f4988c = i11;
    }

    @Override // bd.AbstractC1128x
    /* JADX INFO: renamed from: a */
    public final Object mo2797a(Class cls) {
        String strM579g = C0275a.m579g(cls);
        if (strM579g != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strM579g));
        }
        return this.f4987b.invoke(null, cls, Integer.valueOf(this.f4988c));
    }
}
