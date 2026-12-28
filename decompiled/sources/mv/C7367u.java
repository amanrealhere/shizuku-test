package mv;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p086d7.C3953k;

/* JADX INFO: renamed from: mv.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C7367u extends AbstractC7363q implements InterfaceC7352f {

    /* JADX INFO: renamed from: g */
    public final Object[] f30963g;

    /* JADX WARN: Illegal instructions before constructor call */
    public C7367u(Method method, Object[] boundReceiverComponents) {
        AbstractC6405j.m14278f(method, "method");
        AbstractC6405j.m14278f(boundReceiverComponents, "boundReceiverComponents");
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        AbstractC6405j.m14277e(genericParameterTypes, "getGenericParameterTypes(...)");
        super(method, false, (Type[]) AbstractC7329l.m15699p(boundReceiverComponents.length, genericParameterTypes).toArray(new Type[0]));
        this.f30963g = boundReceiverComponents;
    }

    @Override // mv.AbstractC7363q, mv.InterfaceC7353g
    public final Object call(Object[] args) {
        AbstractC6405j.m14278f(args, "args");
        mo15795d(args);
        C3953k c3953k = new C3953k(2);
        c3953k.m11380b(this.f30963g);
        c3953k.m11380b(args);
        ArrayList arrayList = c3953k.f20573a;
        return m15796f(null, arrayList.toArray(new Object[arrayList.size()]));
    }
}
