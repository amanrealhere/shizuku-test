package lv;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p021ay.C0875c0;

/* JADX INFO: renamed from: lv.v1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6954v1 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final C6960x1 f30011a;

    /* JADX INFO: renamed from: b */
    public final int f30012b;

    /* JADX INFO: renamed from: c */
    public final Object f30013c;

    public C6954v1(C6960x1 c6960x1, int i11, Lazy lazy) {
        this.f30011a = c6960x1;
        this.f30012b = i11;
        this.f30013c = lazy;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C6960x1 c6960x1 = this.f30011a;
        C6889c2 c6889c2 = c6960x1.f30031c;
        Type type = c6889c2 != null ? (Type) c6889c2.invoke() : null;
        if (type instanceof Class) {
            Class cls = (Class) type;
            Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
            AbstractC6405j.m14275c(componentType);
            return componentType;
        }
        boolean z9 = type instanceof GenericArrayType;
        int i11 = this.f30012b;
        if (z9) {
            if (i11 == 0) {
                Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
                AbstractC6405j.m14275c(genericComponentType);
                return genericComponentType;
            }
            throw new C0875c0("Array type has been queried for a non-0th argument: " + c6960x1);
        }
        if (!(type instanceof ParameterizedType)) {
            throw new C0875c0("Non-generic type has been queried for arguments: " + c6960x1);
        }
        Type type2 = (Type) ((List) this.f30013c.getValue()).get(i11);
        if (!(type2 instanceof WildcardType)) {
            return type2;
        }
        WildcardType wildcardType = (WildcardType) type2;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        AbstractC6405j.m14277e(lowerBounds, "getLowerBounds(...)");
        Type type3 = (Type) AbstractC7329l.m15706w(lowerBounds);
        if (type3 == null) {
            Type[] upperBounds = wildcardType.getUpperBounds();
            AbstractC6405j.m14277e(upperBounds, "getUpperBounds(...)");
            type3 = (Type) AbstractC7329l.m15705v(upperBounds);
        }
        AbstractC6405j.m14275c(type3);
        return type3;
    }
}
