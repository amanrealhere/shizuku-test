package p522w9;

import java.util.Arrays;
import p172g9.AbstractC5116s;
import p359ow.C8056e;

/* JADX INFO: renamed from: w9.og */
/* JADX INFO: loaded from: classes.dex */
public final class C11231og {

    /* JADX INFO: renamed from: a */
    public final C11045f0 f44085a;

    public /* synthetic */ C11231og(C8056e c8056e) {
        this.f44085a = (C11045f0) c8056e.f34116b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C11231og) {
            return AbstractC5116s.m12598h(this.f44085a, ((C11231og) obj).f44085a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f44085a});
    }
}
