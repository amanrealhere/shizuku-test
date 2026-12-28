package mv;

import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: mv.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C7364r extends AbstractC7363q implements InterfaceC7352f {

    /* JADX INFO: renamed from: g */
    public final Object f30960g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7364r(Method method, Object obj) {
        super(method, false, 4);
        AbstractC6405j.m14278f(method, "method");
        this.f30960g = obj;
    }

    @Override // mv.AbstractC7363q, mv.InterfaceC7353g
    public final Object call(Object[] args) {
        AbstractC6405j.m14278f(args, "args");
        mo15795d(args);
        return m15796f(this.f30960g, args);
    }
}
