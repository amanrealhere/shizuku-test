package aw;

import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7332o;

/* JADX INFO: renamed from: aw.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C0848s {

    /* JADX INFO: renamed from: a */
    public final String f3846a;

    /* JADX INFO: renamed from: b */
    public final Map f3847b;

    public C0848s(String className, Map map) {
        AbstractC6405j.m14278f(className, "className");
        this.f3846a = className;
        this.f3847b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0848s)) {
            return false;
        }
        C0848s c0848s = (C0848s) obj;
        return AbstractC6405j.m14274b(this.f3846a, c0848s.f3846a) && AbstractC6405j.m14274b(this.f3847b, c0848s.f3847b);
    }

    public final int hashCode() {
        return this.f3847b.hashCode() + (this.f3846a.hashCode() * 31);
    }

    public final String toString() {
        return Log.TAG_SEPARATOR + this.f3846a + '(' + AbstractC7332o.m15727O(AbstractC7313b0.m15643j(this.f3847b), null, null, null, C0846r.f3840a, 31) + ')';
    }
}
