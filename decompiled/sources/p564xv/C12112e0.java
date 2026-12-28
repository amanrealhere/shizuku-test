package p564xv;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.C7339v;
import p294lw.InterfaceC6970d;

/* JADX INFO: renamed from: xv.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12112e0 extends AbstractC12106b0 implements InterfaceC6970d {

    /* JADX INFO: renamed from: a */
    public final WildcardType f46046a;

    public C12112e0(WildcardType wildcardType) {
        this.f46046a = wildcardType;
    }

    @Override // p564xv.AbstractC12106b0
    /* JADX INFO: renamed from: b */
    public final Type mo21541b() {
        return this.f46046a;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC12106b0 m21547c() {
        WildcardType wildcardType = this.f46046a;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + wildcardType);
        }
        if (lowerBounds.length == 1) {
            Object objM15674H = AbstractC7329l.m15674H(lowerBounds);
            AbstractC6405j.m14277e(objM15674H, "single(...)");
            Type type = (Type) objM15674H;
            boolean z9 = type instanceof Class;
            if (z9) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new C12133z(cls);
                }
            }
            if ((type instanceof GenericArrayType) || (z9 && ((Class) type).isArray())) {
                return new C12116i(type);
            }
            return type instanceof WildcardType ? new C12112e0((WildcardType) type) : new C12124q(type);
        }
        if (upperBounds.length != 1) {
            return null;
        }
        Type type2 = (Type) AbstractC7329l.m15674H(upperBounds);
        if (AbstractC6405j.m14274b(type2, Object.class)) {
            return null;
        }
        AbstractC6405j.m14275c(type2);
        boolean z11 = type2 instanceof Class;
        if (z11) {
            Class cls2 = (Class) type2;
            if (cls2.isPrimitive()) {
                return new C12133z(cls2);
            }
        }
        if ((type2 instanceof GenericArrayType) || (z11 && ((Class) type2).isArray())) {
            return new C12116i(type2);
        }
        return type2 instanceof WildcardType ? new C12112e0((WildcardType) type2) : new C12124q(type2);
    }

    @Override // p294lw.InterfaceC6968b
    public final Collection getAnnotations() {
        return C7339v.f30921a;
    }
}
