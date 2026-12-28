package mv;

import java.lang.reflect.Field;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: mv.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C7356j extends AbstractC7359m implements InterfaceC7352f {

    /* JADX INFO: renamed from: e */
    public final Object f30954e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7356j(Object obj, Field field) {
        super(field, false);
        AbstractC6405j.m14278f(field, "field");
        this.f30954e = obj;
    }

    @Override // mv.AbstractC7359m, mv.InterfaceC7353g
    public final Object call(Object[] args) {
        AbstractC6405j.m14278f(args, "args");
        mo15795d(args);
        return ((Field) this.f30965a).get(this.f30954e);
    }
}
