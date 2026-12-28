package p564xv;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p294lw.InterfaceC6970d;

/* JADX INFO: renamed from: xv.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C12116i extends AbstractC12106b0 implements InterfaceC6970d {

    /* JADX INFO: renamed from: a */
    public final Type f46050a;

    /* JADX INFO: renamed from: b */
    public final AbstractC12106b0 f46051b;

    /* JADX INFO: renamed from: c */
    public final C7339v f46052c;

    /* JADX WARN: Multi-variable type inference failed */
    public C12116i(Type type) {
        AbstractC12106b0 c12133z;
        AbstractC12106b0 c12133z2;
        this.f46050a = type;
        if (!(type instanceof GenericArrayType)) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (cls.isArray()) {
                    Class<?> componentType = cls.getComponentType();
                    AbstractC6405j.m14277e(componentType, "getComponentType(...)");
                    c12133z = componentType.isPrimitive() ? new C12133z(componentType) : ((componentType instanceof GenericArrayType) || componentType.isArray()) ? new C12116i(componentType) : componentType instanceof WildcardType ? new C12112e0((WildcardType) componentType) : new C12124q(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + type.getClass() + "): " + type);
        }
        Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        AbstractC6405j.m14277e(genericComponentType, "getGenericComponentType(...)");
        boolean z9 = genericComponentType instanceof Class;
        if (z9) {
            Class cls2 = (Class) genericComponentType;
            c12133z2 = cls2.isPrimitive() ? new C12133z(cls2) : c12133z2;
            this.f46051b = c12133z2;
            this.f46052c = C7339v.f30921a;
        }
        c12133z = ((genericComponentType instanceof GenericArrayType) || (z9 && ((Class) genericComponentType).isArray())) ? new C12116i(genericComponentType) : genericComponentType instanceof WildcardType ? new C12112e0((WildcardType) genericComponentType) : new C12124q(genericComponentType);
        c12133z2 = c12133z;
        this.f46051b = c12133z2;
        this.f46052c = C7339v.f30921a;
    }

    @Override // p564xv.AbstractC12106b0
    /* JADX INFO: renamed from: b */
    public final Type mo21541b() {
        return this.f46050a;
    }

    @Override // p294lw.InterfaceC6968b
    public final Collection getAnnotations() {
        return this.f46052c;
    }
}
