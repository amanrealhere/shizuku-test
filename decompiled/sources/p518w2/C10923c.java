package p518w2;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import p500v9.C10736h;

/* JADX INFO: renamed from: w2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C10923c implements InterfaceC10921a {

    /* JADX INFO: renamed from: a */
    public final float[] f43533a;

    /* JADX INFO: renamed from: b */
    public final float[] f43534b;

    public C10923c(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.f43533a = fArr;
        this.f43534b = fArr2;
    }

    @Override // p518w2.InterfaceC10921a
    /* JADX INFO: renamed from: a */
    public final float mo19977a(float f11) {
        return C10736h.m20069c(f11, this.f43534b, this.f43533a);
    }

    @Override // p518w2.InterfaceC10921a
    /* JADX INFO: renamed from: b */
    public final float mo19978b(float f11) {
        return C10736h.m20069c(f11, this.f43533a, this.f43534b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C10923c)) {
            return false;
        }
        C10923c c10923c = (C10923c) obj;
        return Arrays.equals(this.f43533a, c10923c.f43533a) && Arrays.equals(this.f43534b, c10923c.f43534b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f43534b) + (Arrays.hashCode(this.f43533a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.f43533a);
        AbstractC6405j.m14277e(string, "toString(this)");
        sb2.append(string);
        sb2.append(", toDpValues=");
        String string2 = Arrays.toString(this.f43534b);
        AbstractC6405j.m14277e(string2, "toString(this)");
        sb2.append(string2);
        sb2.append('}');
        return sb2.toString();
    }
}
