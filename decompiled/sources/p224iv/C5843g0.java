package p224iv;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: iv.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5843g0 implements WildcardType, Type {

    /* JADX INFO: renamed from: c */
    public static final C5843g0 f26358c = new C5843g0(null, null);

    /* JADX INFO: renamed from: a */
    public final Type f26359a;

    /* JADX INFO: renamed from: b */
    public final Type f26360b;

    public C5843g0(Type type, Type type2) {
        this.f26359a = type;
        this.f26360b = type2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof WildcardType)) {
            return false;
        }
        WildcardType wildcardType = (WildcardType) obj;
        return Arrays.equals(getUpperBounds(), wildcardType.getUpperBounds()) && Arrays.equals(getLowerBounds(), wildcardType.getLowerBounds());
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f26360b;
        return type == null ? new Type[0] : new Type[]{type};
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        Type type = this.f26360b;
        if (type != null) {
            return "? super " + AbstractC5841f0.m13398a(type);
        }
        Type type2 = this.f26359a;
        if (type2 == null || AbstractC6405j.m14274b(type2, Object.class)) {
            return "?";
        }
        return "? extends " + AbstractC5841f0.m13398a(type2);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        Type type = this.f26359a;
        if (type == null) {
            type = Object.class;
        }
        return new Type[]{type};
    }

    public final int hashCode() {
        return Arrays.hashCode(getLowerBounds()) ^ Arrays.hashCode(getUpperBounds());
    }

    public final String toString() {
        return getTypeName();
    }
}
