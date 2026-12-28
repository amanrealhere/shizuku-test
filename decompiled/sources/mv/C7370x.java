package mv;

import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;

/* JADX INFO: renamed from: mv.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C7370x extends AbstractC7372z implements InterfaceC7352f {

    /* JADX INFO: renamed from: d */
    public final Object f30969d;

    public C7370x(Method method, Object obj) {
        super(method, C7339v.f30921a);
        this.f30969d = obj;
    }

    @Override // mv.InterfaceC7353g
    public final Object call(Object[] args) {
        AbstractC6405j.m14278f(args, "args");
        m15798d(args);
        return this.f30970a.invoke(this.f30969d, Arrays.copyOf(args, args.length));
    }
}
