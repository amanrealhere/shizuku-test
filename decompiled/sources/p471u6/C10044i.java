package p471u6;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.List;
import mu.AbstractC7332o;

/* JADX INFO: renamed from: u6.i */
/* JADX INFO: loaded from: classes.dex */
public final class C10044i {

    /* JADX INFO: renamed from: a */
    public final Object f41084a;

    public C10044i(List list) {
        this.f41084a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C10044i.class.equals(obj.getClass())) {
            return false;
        }
        return this.f41084a.equals(((C10044i) obj).f41084a);
    }

    public final int hashCode() {
        return this.f41084a.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Iterable, java.lang.Object] */
    public final String toString() {
        return AbstractC7332o.m15727O(this.f41084a, ArcCommonLog.TAG_COMMA, "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
