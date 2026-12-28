package bd;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Objects;
import r50.AbstractC8887s0;

/* JADX INFO: renamed from: bd.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1111g implements WildcardType {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4950a;

    /* JADX INFO: renamed from: b */
    public final Type f4951b;

    /* JADX INFO: renamed from: c */
    public final Type f4952c;

    public C1111g(Type[] typeArr, Type[] typeArr2, int i11) {
        this.f4950a = i11;
        switch (i11) {
            case 1:
                if (typeArr2.length > 1) {
                    throw new IllegalArgumentException();
                }
                if (typeArr.length != 1) {
                    throw new IllegalArgumentException();
                }
                if (typeArr2.length != 1) {
                    typeArr[0].getClass();
                    AbstractC8887s0.m18157d(typeArr[0]);
                    this.f4952c = null;
                    this.f4951b = typeArr[0];
                    return;
                }
                typeArr2[0].getClass();
                AbstractC8887s0.m18157d(typeArr2[0]);
                if (typeArr[0] != Object.class) {
                    throw new IllegalArgumentException();
                }
                this.f4952c = typeArr2[0];
                this.f4951b = Object.class;
                return;
            default:
                if (typeArr2.length > 1) {
                    throw new IllegalArgumentException("At most one lower bound is supported");
                }
                if (typeArr.length != 1) {
                    throw new IllegalArgumentException("Exactly one upper bound must be specified");
                }
                if (typeArr2.length != 1) {
                    Objects.requireNonNull(typeArr[0]);
                    AbstractC1112h.m2776b(typeArr[0]);
                    this.f4952c = null;
                    this.f4951b = AbstractC1112h.m2775a(typeArr[0]);
                    return;
                }
                Objects.requireNonNull(typeArr2[0]);
                AbstractC1112h.m2776b(typeArr2[0]);
                if (typeArr[0] != Object.class) {
                    throw new IllegalArgumentException("When lower bound is specified, upper bound must be Object");
                }
                this.f4952c = AbstractC1112h.m2775a(typeArr2[0]);
                this.f4951b = Object.class;
                return;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f4950a) {
            case 0:
                return (obj instanceof WildcardType) && AbstractC1112h.m2778d(this, (WildcardType) obj);
            default:
                return (obj instanceof WildcardType) && AbstractC8887s0.m18158e(this, (WildcardType) obj);
        }
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        switch (this.f4950a) {
            case 0:
                Type type = this.f4952c;
                return type != null ? new Type[]{type} : AbstractC1112h.f4953a;
            default:
                Type type2 = this.f4952c;
                return type2 != null ? new Type[]{type2} : AbstractC8887s0.f37037a;
        }
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        switch (this.f4950a) {
            case 0:
                return new Type[]{this.f4951b};
            default:
                return new Type[]{this.f4951b};
        }
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        switch (this.f4950a) {
            case 0:
                Type type = this.f4952c;
                iHashCode = type != null ? type.hashCode() + 31 : 1;
                iHashCode2 = this.f4951b.hashCode();
                break;
            default:
                Type type2 = this.f4952c;
                iHashCode = type2 != null ? type2.hashCode() + 31 : 1;
                iHashCode2 = this.f4951b.hashCode();
                break;
        }
        return (iHashCode2 + 31) ^ iHashCode;
    }

    public final String toString() {
        switch (this.f4950a) {
            case 0:
                Type type = this.f4952c;
                if (type != null) {
                    return "? super " + AbstractC1112h.m2786l(type);
                }
                Type type2 = this.f4951b;
                if (type2 == Object.class) {
                    return "?";
                }
                return "? extends " + AbstractC1112h.m2786l(type2);
            default:
                Type type3 = this.f4952c;
                if (type3 != null) {
                    return "? super " + AbstractC8887s0.m18172s(type3);
                }
                Type type4 = this.f4951b;
                if (type4 == Object.class) {
                    return "?";
                }
                return "? extends " + AbstractC8887s0.m18172s(type4);
        }
    }
}
