package p389q8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.HashMap;
import java.util.Map;
import p504vm.C10762a;

/* JADX INFO: renamed from: q8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8540a {

    /* JADX INFO: renamed from: a */
    public final String f36122a;

    /* JADX INFO: renamed from: b */
    public final Integer f36123b;

    /* JADX INFO: renamed from: c */
    public final C8544e f36124c;

    /* JADX INFO: renamed from: d */
    public final long f36125d;

    /* JADX INFO: renamed from: e */
    public final long f36126e;

    /* JADX INFO: renamed from: f */
    public final Map f36127f;

    public C8540a(String str, Integer num, C8544e c8544e, long j11, long j12, HashMap map) {
        this.f36122a = str;
        this.f36123b = num;
        this.f36124c = c8544e;
        this.f36125d = j11;
        this.f36126e = j12;
        this.f36127f = map;
    }

    /* JADX INFO: renamed from: a */
    public final String m17633a(String str) {
        String str2 = (String) this.f36127f.get(str);
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: b */
    public final int m17634b(String str) {
        String str2 = (String) this.f36127f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* JADX INFO: renamed from: c */
    public final C10762a m17635c() {
        C10762a c10762a = new C10762a(6);
        String str = this.f36122a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        c10762a.f42934b = str;
        c10762a.f42935c = this.f36123b;
        C8544e c8544e = this.f36124c;
        if (c8544e == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        c10762a.f42936d = c8544e;
        c10762a.f42937e = Long.valueOf(this.f36125d);
        c10762a.f42938f = Long.valueOf(this.f36126e);
        c10762a.f42939s = new HashMap(this.f36127f);
        return c10762a;
    }

    public final boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8540a) {
            C8540a c8540a = (C8540a) obj;
            Integer num2 = c8540a.f36123b;
            if (this.f36122a.equals(c8540a.f36122a) && ((num = this.f36123b) != null ? num.equals(num2) : num2 == null) && this.f36124c.equals(c8540a.f36124c) && this.f36125d == c8540a.f36125d && this.f36126e == c8540a.f36126e && this.f36127f.equals(c8540a.f36127f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f36122a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f36123b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f36124c.hashCode()) * 1000003;
        long j11 = this.f36125d;
        int i11 = (iHashCode2 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f36126e;
        return this.f36127f.hashCode() ^ ((i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f36122a + ", code=" + this.f36123b + ", encodedPayload=" + this.f36124c + ", eventMillis=" + this.f36125d + ", uptimeMillis=" + this.f36126e + ", autoMetadata=" + this.f36127f + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
