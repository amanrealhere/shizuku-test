package mv;

import java.lang.reflect.Field;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: mv.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C7360n extends AbstractC7363q implements InterfaceC7352f {

    /* JADX INFO: renamed from: g */
    public final Object f30956g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7360n(Field field, boolean z9, Object obj) {
        super(field, z9, false);
        AbstractC6405j.m14278f(field, "field");
        this.f30956g = obj;
    }

    @Override // mv.AbstractC7363q, mv.InterfaceC7353g
    public final Object call(Object[] args) throws IllegalAccessException {
        AbstractC6405j.m14278f(args, "args");
        mo15795d(args);
        ((Field) this.f30965a).set(this.f30956g, AbstractC7329l.m15705v(args));
        return Unit.f28134a;
    }
}
