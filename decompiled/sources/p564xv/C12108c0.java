package p564xv;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.TypeVariable;
import java.util.Collection;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p294lw.InterfaceC6968b;
import p489uw.C10470c;
import p578y9.AbstractC12506ld;

/* JADX INFO: renamed from: xv.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12108c0 extends AbstractC12126s implements InterfaceC6968b {

    /* JADX INFO: renamed from: a */
    public final TypeVariable f46036a;

    public C12108c0(TypeVariable typeVariable) {
        AbstractC6405j.m14278f(typeVariable, "typeVariable");
        this.f46036a = typeVariable;
    }

    @Override // p294lw.InterfaceC6968b
    /* JADX INFO: renamed from: a */
    public final C12111e mo15116a(C10470c fqName) {
        Annotation[] declaredAnnotations;
        AbstractC6405j.m14278f(fqName, "fqName");
        TypeVariable typeVariable = this.f46036a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        if (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) {
            return null;
        }
        return AbstractC12506ld.m22021a(declaredAnnotations, fqName);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12108c0) {
            return AbstractC6405j.m14274b(this.f46036a, ((C12108c0) obj).f46036a);
        }
        return false;
    }

    @Override // p294lw.InterfaceC6968b
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        TypeVariable typeVariable = this.f46036a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        return (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) ? C7339v.f30921a : AbstractC12506ld.m22022b(declaredAnnotations);
    }

    public final int hashCode() {
        return this.f46036a.hashCode();
    }

    public final String toString() {
        return C12108c0.class.getName() + ": " + this.f46036a;
    }
}
