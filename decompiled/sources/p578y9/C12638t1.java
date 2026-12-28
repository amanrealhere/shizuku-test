package p578y9;

import java.util.Arrays;
import p172g9.AbstractC5116s;

/* JADX INFO: renamed from: y9.t1 */
/* JADX INFO: loaded from: classes.dex */
public final class C12638t1 {

    /* JADX INFO: renamed from: a */
    public final EnumC12666ub f47054a;

    /* JADX INFO: renamed from: b */
    public final Boolean f47055b;

    /* JADX INFO: renamed from: c */
    public final C12669ue f47056c;

    public /* synthetic */ C12638t1(C12422h0 c12422h0) {
        this.f47054a = (EnumC12666ub) c12422h0.f46713a;
        this.f47055b = (Boolean) c12422h0.f46714b;
        this.f47056c = (C12669ue) c12422h0.f46715c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C12638t1)) {
            return false;
        }
        C12638t1 c12638t1 = (C12638t1) obj;
        return AbstractC5116s.m12598h(this.f47054a, c12638t1.f47054a) && AbstractC5116s.m12598h(null, null) && AbstractC5116s.m12598h(this.f47055b, c12638t1.f47055b) && AbstractC5116s.m12598h(null, null) && AbstractC5116s.m12598h(this.f47056c, c12638t1.f47056c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f47054a, null, this.f47055b, null, this.f47056c});
    }
}
