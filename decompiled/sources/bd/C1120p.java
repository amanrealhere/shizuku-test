package bd;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: bd.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1120p extends AbstractC1122r {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Method f4981b;

    public C1120p(Method method) {
        this.f4981b = method;
    }

    @Override // bd.AbstractC1122r
    /* JADX INFO: renamed from: a */
    public final boolean mo2796a(Object obj, AccessibleObject accessibleObject) {
        try {
            return ((Boolean) this.f4981b.invoke(accessibleObject, obj)).booleanValue();
        } catch (Exception e2) {
            throw new RuntimeException("Failed invoking canAccess", e2);
        }
    }
}
