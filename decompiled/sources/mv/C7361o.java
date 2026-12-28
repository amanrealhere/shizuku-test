package mv;

import java.lang.reflect.Field;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: mv.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C7361o extends AbstractC7363q implements InterfaceC7352f {
    @Override // mv.AbstractC7363q, mv.InterfaceC7353g
    public final Object call(Object[] args) throws IllegalAccessException {
        AbstractC6405j.m14278f(args, "args");
        mo15795d(args);
        ((Field) this.f30965a).set(null, AbstractC7329l.m15672F(args));
        return Unit.f28134a;
    }
}
