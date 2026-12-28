package mv;

import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: mv.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C7368v extends AbstractC7363q {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f30964g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7368v(int i11, int i12, Method method, boolean z9) {
        super(method, z9, i11);
        this.f30964g = i12;
    }

    @Override // mv.AbstractC7363q, mv.InterfaceC7353g
    public final Object call(Object[] args) {
        switch (this.f30964g) {
            case 0:
                AbstractC6405j.m14278f(args, "args");
                mo15795d(args);
                return m15796f(args[0], args.length <= 1 ? new Object[0] : AbstractC7329l.m15698o(1, args.length, args));
            case 1:
                AbstractC6405j.m14278f(args, "args");
                mo15795d(args);
                m15797e(AbstractC7329l.m15706w(args));
                return m15796f(null, args.length <= 1 ? new Object[0] : AbstractC7329l.m15698o(1, args.length, args));
            default:
                AbstractC6405j.m14278f(args, "args");
                mo15795d(args);
                return m15796f(null, args);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7368v(Method method) {
        super(method, false, 6);
        this.f30964g = 0;
        AbstractC6405j.m14278f(method, "method");
    }
}
