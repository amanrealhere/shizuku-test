package bd;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;
import r50.AbstractC8887s0;

/* JADX INFO: renamed from: bd.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1110f implements ParameterizedType {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4946a = 0;

    /* JADX INFO: renamed from: b */
    public final Type f4947b;

    /* JADX INFO: renamed from: c */
    public final Type f4948c;

    /* JADX INFO: renamed from: d */
    public final Type[] f4949d;

    public C1110f(Type type, Type type2, Type[] typeArr) {
        if (type2 instanceof Class) {
            if ((type == null) != (((Class) type2).getEnclosingClass() == null)) {
                throw new IllegalArgumentException();
            }
        }
        for (Type type3 : typeArr) {
            Objects.requireNonNull(type3, "typeArgument == null");
            AbstractC8887s0.m18157d(type3);
        }
        this.f4947b = type;
        this.f4948c = type2;
        this.f4949d = (Type[]) typeArr.clone();
    }

    public final boolean equals(Object obj) {
        switch (this.f4946a) {
            case 0:
                return (obj instanceof ParameterizedType) && AbstractC1112h.m2778d(this, (ParameterizedType) obj);
            default:
                return (obj instanceof ParameterizedType) && AbstractC8887s0.m18158e(this, (ParameterizedType) obj);
        }
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        switch (this.f4946a) {
            case 0:
                break;
        }
        return (Type[]) this.f4949d.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        switch (this.f4946a) {
            case 0:
                break;
        }
        return this.f4947b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        switch (this.f4946a) {
            case 0:
                break;
        }
        return this.f4948c;
    }

    public final int hashCode() {
        switch (this.f4946a) {
            case 0:
                int iHashCode = Arrays.hashCode(this.f4949d) ^ this.f4948c.hashCode();
                Type type = this.f4947b;
                return (type != null ? type.hashCode() : 0) ^ iHashCode;
            default:
                int iHashCode2 = Arrays.hashCode(this.f4949d) ^ this.f4948c.hashCode();
                Type type2 = this.f4947b;
                return (type2 != null ? type2.hashCode() : 0) ^ iHashCode2;
        }
    }

    public final String toString() {
        switch (this.f4946a) {
            case 0:
                Type[] typeArr = this.f4949d;
                int length = typeArr.length;
                Type type = this.f4948c;
                if (length == 0) {
                    return AbstractC1112h.m2786l(type);
                }
                StringBuilder sb2 = new StringBuilder((length + 1) * 30);
                sb2.append(AbstractC1112h.m2786l(type));
                sb2.append("<");
                sb2.append(AbstractC1112h.m2786l(typeArr[0]));
                for (int i11 = 1; i11 < length; i11++) {
                    sb2.append(ArcCommonLog.TAG_COMMA);
                    sb2.append(AbstractC1112h.m2786l(typeArr[i11]));
                }
                sb2.append(">");
                return sb2.toString();
            default:
                Type[] typeArr2 = this.f4949d;
                int length2 = typeArr2.length;
                Type type2 = this.f4948c;
                if (length2 == 0) {
                    return AbstractC8887s0.m18172s(type2);
                }
                StringBuilder sb3 = new StringBuilder((typeArr2.length + 1) * 30);
                sb3.append(AbstractC8887s0.m18172s(type2));
                sb3.append("<");
                sb3.append(AbstractC8887s0.m18172s(typeArr2[0]));
                for (int i12 = 1; i12 < typeArr2.length; i12++) {
                    sb3.append(ArcCommonLog.TAG_COMMA);
                    sb3.append(AbstractC8887s0.m18172s(typeArr2[i12]));
                }
                sb3.append(">");
                return sb3.toString();
        }
    }

    public C1110f(Type type, Class cls, Type[] typeArr) {
        Objects.requireNonNull(cls);
        if (type == null && !Modifier.isStatic(cls.getModifiers()) && cls.getDeclaringClass() != null) {
            throw new IllegalArgumentException("Must specify owner type for " + cls);
        }
        this.f4947b = type == null ? null : AbstractC1112h.m2775a(type);
        this.f4948c = AbstractC1112h.m2775a(cls);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.f4949d = typeArr2;
        int length = typeArr2.length;
        for (int i11 = 0; i11 < length; i11++) {
            Objects.requireNonNull(this.f4949d[i11]);
            AbstractC1112h.m2776b(this.f4949d[i11]);
            Type[] typeArr3 = this.f4949d;
            typeArr3[i11] = AbstractC1112h.m2775a(typeArr3[i11]);
        }
    }
}
