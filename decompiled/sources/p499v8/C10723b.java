package p499v8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.HashMap;
import p319n8.EnumC7515c;
import p577y8.InterfaceC12294a;

/* JADX INFO: renamed from: v8.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10723b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12294a f42833a;

    /* JADX INFO: renamed from: b */
    public final HashMap f42834b;

    public C10723b(InterfaceC12294a interfaceC12294a, HashMap map) {
        this.f42833a = interfaceC12294a;
        this.f42834b = map;
    }

    /* JADX INFO: renamed from: a */
    public final long m20060a(EnumC7515c enumC7515c, long j11, int i11) {
        long jMo12872a = j11 - this.f42833a.mo12872a();
        C10724c c10724c = (C10724c) this.f42834b.get(enumC7515c);
        long j12 = c10724c.f42835a;
        int i12 = i11 - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i12) * j12 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j12 > 1 ? j12 : 2L) * ((long) i12)))), jMo12872a), c10724c.f42836b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10723b)) {
            return false;
        }
        C10723b c10723b = (C10723b) obj;
        return this.f42833a.equals(c10723b.f42833a) && this.f42834b.equals(c10723b.f42834b);
    }

    public final int hashCode() {
        return this.f42834b.hashCode() ^ ((this.f42833a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f42833a + ", values=" + this.f42834b + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
