package bd;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;
import r50.AbstractC8887s0;

/* JADX INFO: renamed from: bd.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1109e implements GenericArrayType {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4944a;

    /* JADX INFO: renamed from: b */
    public final Type f4945b;

    public C1109e(int i11, Type type) {
        this.f4944a = i11;
        switch (i11) {
            case 1:
                this.f4945b = type;
                break;
            default:
                Objects.requireNonNull(type);
                this.f4945b = AbstractC1112h.m2775a(type);
                break;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f4944a) {
            case 0:
                return (obj instanceof GenericArrayType) && AbstractC1112h.m2778d(this, (GenericArrayType) obj);
            default:
                return (obj instanceof GenericArrayType) && AbstractC8887s0.m18158e(this, (GenericArrayType) obj);
        }
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        switch (this.f4944a) {
            case 0:
                break;
        }
        return this.f4945b;
    }

    public final int hashCode() {
        switch (this.f4944a) {
            case 0:
                break;
        }
        return this.f4945b.hashCode();
    }

    public final String toString() {
        switch (this.f4944a) {
            case 0:
                return AbstractC1112h.m2786l(this.f4945b) + "[]";
            default:
                return AbstractC8887s0.m18172s(this.f4945b) + "[]";
        }
    }
}
