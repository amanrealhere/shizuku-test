package p224iv;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: iv.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5833b0 implements ParameterizedType, Type {

    /* JADX INFO: renamed from: a */
    public final Class f26352a;

    /* JADX INFO: renamed from: b */
    public final Type f26353b;

    /* JADX INFO: renamed from: c */
    public final Type[] f26354c;

    public C5833b0(Class cls, Type type, ArrayList arrayList) {
        this.f26352a = cls;
        this.f26353b = type;
        this.f26354c = (Type[]) arrayList.toArray(new Type[0]);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return AbstractC6405j.m14274b(this.f26352a, parameterizedType.getRawType()) && AbstractC6405j.m14274b(this.f26353b, parameterizedType.getOwnerType()) && Arrays.equals(this.f26354c, parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.f26354c;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f26353b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f26352a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        Class cls = this.f26352a;
        Type type = this.f26353b;
        if (type != null) {
            sb2.append(AbstractC5841f0.m13398a(type));
            sb2.append("$");
            sb2.append(cls.getSimpleName());
        } else {
            sb2.append(AbstractC5841f0.m13398a(cls));
        }
        Type[] typeArr = this.f26354c;
        if (typeArr.length != 0) {
            AbstractC7329l.m15669C(typeArr, sb2, ArcCommonLog.TAG_COMMA, "<", ">", -1, "...", C5831a0.f26351a);
        }
        return sb2.toString();
    }

    public final int hashCode() {
        int iHashCode = this.f26352a.hashCode();
        Type type = this.f26353b;
        return Arrays.hashCode(this.f26354c) ^ (iHashCode ^ (type != null ? type.hashCode() : 0));
    }

    public final String toString() {
        return getTypeName();
    }
}
