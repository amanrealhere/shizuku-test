package mv;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: mv.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C7371y extends AbstractC7372z {
    @Override // mv.InterfaceC7353g
    public final Object call(Object[] args) {
        AbstractC6405j.m14278f(args, "args");
        m15798d(args);
        Object obj = args[0];
        Object[] objArrM15698o = args.length <= 1 ? new Object[0] : AbstractC7329l.m15698o(1, args.length, args);
        return this.f30970a.invoke(obj, Arrays.copyOf(objArrM15698o, objArrM15698o.length));
    }
}
