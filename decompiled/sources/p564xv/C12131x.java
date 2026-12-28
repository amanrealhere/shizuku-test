package p564xv;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p294lw.InterfaceC6971e;

/* JADX INFO: renamed from: xv.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C12131x extends AbstractC12130w implements InterfaceC6971e {

    /* JADX INFO: renamed from: a */
    public final Method f46066a;

    public C12131x(Method member) {
        AbstractC6405j.m14278f(member, "member");
        this.f46066a = member;
    }

    @Override // p564xv.AbstractC12130w
    /* JADX INFO: renamed from: b */
    public final Member mo21539b() {
        return this.f46066a;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC12106b0 m21560f() {
        Type genericReturnType = this.f46066a.getGenericReturnType();
        AbstractC6405j.m14277e(genericReturnType, "getGenericReturnType(...)");
        boolean z9 = genericReturnType instanceof Class;
        if (z9) {
            Class cls = (Class) genericReturnType;
            if (cls.isPrimitive()) {
                return new C12133z(cls);
            }
        }
        if ((genericReturnType instanceof GenericArrayType) || (z9 && ((Class) genericReturnType).isArray())) {
            return new C12116i(genericReturnType);
        }
        return genericReturnType instanceof WildcardType ? new C12112e0((WildcardType) genericReturnType) : new C12124q(genericReturnType);
    }

    /* JADX INFO: renamed from: g */
    public final List m21561g() {
        Method method = this.f46066a;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        AbstractC6405j.m14277e(genericParameterTypes, "getGenericParameterTypes(...)");
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        AbstractC6405j.m14277e(parameterAnnotations, "getParameterAnnotations(...)");
        return m21558d(genericParameterTypes, parameterAnnotations, method.isVarArgs());
    }

    @Override // p294lw.InterfaceC6971e
    public final ArrayList getTypeParameters() {
        TypeVariable<Method>[] typeParameters = this.f46066a.getTypeParameters();
        AbstractC6405j.m14277e(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new C12108c0(typeVariable));
        }
        return arrayList;
    }
}
