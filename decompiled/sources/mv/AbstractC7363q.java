package mv;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: mv.q */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7363q extends AbstractC7369w {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f30958e = 0;

    /* JADX INFO: renamed from: f */
    public final boolean f30959f;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AbstractC7363q(Method method, boolean z9, int i11) {
        z9 = (i11 & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z9;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        AbstractC6405j.m14277e(genericParameterTypes, "getGenericParameterTypes(...)");
        this(method, z9, genericParameterTypes);
    }

    @Override // mv.InterfaceC7353g
    public Object call(Object[] args) throws IllegalAccessException {
        AbstractC6405j.m14278f(args, "args");
        mo15795d(args);
        ((Field) this.f30965a).set(this.f30967c != null ? AbstractC7329l.m15705v(args) : null, AbstractC7329l.m15672F(args));
        return Unit.f28134a;
    }

    @Override // mv.AbstractC7369w
    /* JADX INFO: renamed from: d */
    public void mo15795d(Object[] args) {
        switch (this.f30958e) {
            case 0:
                AbstractC6405j.m14278f(args, "args");
                super.mo15795d(args);
                if (this.f30959f && AbstractC7329l.m15672F(args) == null) {
                    throw new IllegalArgumentException("null is not allowed as a value for this property.");
                }
                return;
            default:
                super.mo15795d(args);
                return;
        }
    }

    /* JADX INFO: renamed from: f */
    public Object m15796f(Object obj, Object[] args) {
        AbstractC6405j.m14278f(args, "args");
        return this.f30959f ? Unit.f28134a : ((Method) this.f30965a).invoke(obj, Arrays.copyOf(args, args.length));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC7363q(Method method, boolean z9, Type[] typeArr) {
        Type genericReturnType = method.getGenericReturnType();
        AbstractC6405j.m14277e(genericReturnType, "getGenericReturnType(...)");
        super(method, genericReturnType, z9 ? method.getDeclaringClass() : null, typeArr);
        this.f30959f = genericReturnType.equals(Void.TYPE);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC7363q(Field field, boolean z9, boolean z11) {
        Class TYPE = Void.TYPE;
        AbstractC6405j.m14277e(TYPE, "TYPE");
        Class<?> declaringClass = z11 ? field.getDeclaringClass() : null;
        Type genericType = field.getGenericType();
        AbstractC6405j.m14277e(genericType, "getGenericType(...)");
        super(field, TYPE, declaringClass, new Type[]{genericType});
        this.f30959f = z9;
    }
}
