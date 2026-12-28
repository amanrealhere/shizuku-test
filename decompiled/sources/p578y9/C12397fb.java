package p578y9;

import java.util.Arrays;
import p172g9.AbstractC5116s;
import t00.C9699a;

/* JADX INFO: renamed from: y9.fb */
/* JADX INFO: loaded from: classes.dex */
public final class C12397fb {

    /* JADX INFO: renamed from: a */
    public final EnumC12379eb f46678a;

    /* JADX INFO: renamed from: b */
    public final Integer f46679b;

    public /* synthetic */ C12397fb(C9699a c9699a) {
        this.f46678a = (EnumC12379eb) c9699a.f40026b;
        this.f46679b = (Integer) c9699a.f40027c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C12397fb)) {
            return false;
        }
        C12397fb c12397fb = (C12397fb) obj;
        return AbstractC5116s.m12598h(this.f46678a, c12397fb.f46678a) && AbstractC5116s.m12598h(this.f46679b, c12397fb.f46679b) && AbstractC5116s.m12598h(null, null) && AbstractC5116s.m12598h(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f46678a, this.f46679b, null, null});
    }
}
