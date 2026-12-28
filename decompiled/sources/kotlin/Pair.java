package kotlin;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.Serializable;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
public final class Pair implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Object f28131a;

    /* JADX INFO: renamed from: b */
    public final Object f28132b;

    public Pair(Object obj, Object obj2) {
        this.f28131a = obj;
        this.f28132b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return AbstractC6405j.m14274b(this.f28131a, pair.f28131a) && AbstractC6405j.m14274b(this.f28132b, pair.f28132b);
    }

    public final int hashCode() {
        Object obj = this.f28131a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f28132b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f28131a + ArcCommonLog.TAG_COMMA + this.f28132b + ')';
    }
}
