package mv;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: mv.m */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7359m extends AbstractC7369w {
    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC7359m(Field field, boolean z9) {
        Type genericType = field.getGenericType();
        AbstractC6405j.m14277e(genericType, "getGenericType(...)");
        super(field, genericType, z9 ? field.getDeclaringClass() : null, new Type[0]);
    }

    @Override // mv.InterfaceC7353g
    public Object call(Object[] args) {
        AbstractC6405j.m14278f(args, "args");
        mo15795d(args);
        return ((Field) this.f30965a).get(this.f30967c != null ? AbstractC7329l.m15705v(args) : null);
    }
}
