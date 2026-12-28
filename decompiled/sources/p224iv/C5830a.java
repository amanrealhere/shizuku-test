package p224iv;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: iv.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5830a implements GenericArrayType, Type {

    /* JADX INFO: renamed from: a */
    public final Type f26350a;

    public C5830a(Type elementType) {
        AbstractC6405j.m14278f(elementType, "elementType");
        this.f26350a = elementType;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            return AbstractC6405j.m14274b(this.f26350a, ((GenericArrayType) obj).getGenericComponentType());
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f26350a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return AbstractC5841f0.m13398a(this.f26350a) + "[]";
    }

    public final int hashCode() {
        return this.f26350a.hashCode();
    }

    public final String toString() {
        return getTypeName();
    }
}
