package p522w9;

import java.util.Arrays;
import p172g9.AbstractC5116s;
import t00.C9699a;

/* JADX INFO: renamed from: w9.qb */
/* JADX INFO: loaded from: classes.dex */
public final class C11264qb {

    /* JADX INFO: renamed from: a */
    public final EnumC11245pb f44130a;

    /* JADX INFO: renamed from: b */
    public final Integer f44131b;

    public /* synthetic */ C11264qb(C9699a c9699a) {
        this.f44130a = (EnumC11245pb) c9699a.f40026b;
        this.f44131b = (Integer) c9699a.f40027c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C11264qb)) {
            return false;
        }
        C11264qb c11264qb = (C11264qb) obj;
        return AbstractC5116s.m12598h(this.f44130a, c11264qb.f44130a) && AbstractC5116s.m12598h(this.f44131b, c11264qb.f44131b) && AbstractC5116s.m12598h(null, null) && AbstractC5116s.m12598h(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f44130a, this.f44131b, null, null});
    }
}
