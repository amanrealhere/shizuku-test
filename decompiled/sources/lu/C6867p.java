package lu;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.Serializable;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: lu.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C6867p implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Object f29838a;

    /* JADX INFO: renamed from: b */
    public final Object f29839b;

    /* JADX INFO: renamed from: c */
    public final Object f29840c;

    public C6867p(Object obj, Object obj2, Object obj3) {
        this.f29838a = obj;
        this.f29839b = obj2;
        this.f29840c = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6867p)) {
            return false;
        }
        C6867p c6867p = (C6867p) obj;
        return AbstractC6405j.m14274b(this.f29838a, c6867p.f29838a) && AbstractC6405j.m14274b(this.f29839b, c6867p.f29839b) && AbstractC6405j.m14274b(this.f29840c, c6867p.f29840c);
    }

    public final int hashCode() {
        Object obj = this.f29838a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f29839b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f29840c;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f29838a + ArcCommonLog.TAG_COMMA + this.f29839b + ArcCommonLog.TAG_COMMA + this.f29840c + ')';
    }
}
