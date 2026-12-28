package p299m1;

import android.graphics.Shader;
import p403qr.C8626f1;

/* JADX INFO: renamed from: m1.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7056j0 extends AbstractC7044d0 {

    /* JADX INFO: renamed from: b */
    public final long f30196b;

    public C7056j0(long j11) {
        this.f30196b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7056j0) {
            return C7064p.m15307c(this.f30196b, ((C7056j0) obj).f30196b);
        }
        return false;
    }

    public final int hashCode() {
        int i11 = C7064p.f30211h;
        return Long.hashCode(this.f30196b);
    }

    @Override // p299m1.AbstractC7044d0
    /* JADX INFO: renamed from: i */
    public final void mo15284i(float f11, long j11, C8626f1 c8626f1) {
        c8626f1.m17734s(1.0f);
        long jM15306b = this.f30196b;
        if (f11 != 1.0f) {
            jM15306b = C7064p.m15306b(jM15306b, C7064p.m15308d(jM15306b) * f11);
        }
        c8626f1.m17736u(jM15306b);
        if (((Shader) c8626f1.f36355c) != null) {
            c8626f1.m17738w(null);
        }
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) C7064p.m15313i(this.f30196b)) + ')';
    }
}
