package p370p8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.Arrays;

/* JADX INFO: renamed from: p8.k */
/* JADX INFO: loaded from: classes.dex */
public final class C8196k extends AbstractC8203r {

    /* JADX INFO: renamed from: a */
    public final long f34618a;

    /* JADX INFO: renamed from: b */
    public final Integer f34619b;

    /* JADX INFO: renamed from: c */
    public final long f34620c;

    /* JADX INFO: renamed from: d */
    public final byte[] f34621d;

    /* JADX INFO: renamed from: e */
    public final String f34622e;

    /* JADX INFO: renamed from: f */
    public final long f34623f;

    /* JADX INFO: renamed from: g */
    public final AbstractC8207v f34624g;

    public C8196k(long j11, Integer num, long j12, byte[] bArr, String str, long j13, AbstractC8207v abstractC8207v) {
        this.f34618a = j11;
        this.f34619b = num;
        this.f34620c = j12;
        this.f34621d = bArr;
        this.f34622e = str;
        this.f34623f = j13;
        this.f34624g = abstractC8207v;
    }

    public final boolean equals(Object obj) {
        Integer num;
        String str;
        AbstractC8207v abstractC8207v;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8203r) {
            AbstractC8203r abstractC8203r = (AbstractC8203r) obj;
            C8196k c8196k = (C8196k) abstractC8203r;
            AbstractC8207v abstractC8207v2 = c8196k.f34624g;
            String str2 = c8196k.f34622e;
            Integer num2 = c8196k.f34619b;
            if (this.f34618a == c8196k.f34618a && ((num = this.f34619b) != null ? num.equals(num2) : num2 == null) && this.f34620c == c8196k.f34620c) {
                if (Arrays.equals(this.f34621d, abstractC8203r instanceof C8196k ? ((C8196k) abstractC8203r).f34621d : c8196k.f34621d) && ((str = this.f34622e) != null ? str.equals(str2) : str2 == null) && this.f34623f == c8196k.f34623f && ((abstractC8207v = this.f34624g) != null ? abstractC8207v.equals(abstractC8207v2) : abstractC8207v2 == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f34618a;
        int i11 = (((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f34619b;
        int iHashCode = (i11 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        long j12 = this.f34620c;
        int iHashCode2 = (((iHashCode ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f34621d)) * 1000003;
        String str = this.f34622e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j13 = this.f34623f;
        int i12 = (iHashCode3 ^ ((int) (j13 ^ (j13 >>> 32)))) * 1000003;
        AbstractC8207v abstractC8207v = this.f34624g;
        return i12 ^ (abstractC8207v != null ? abstractC8207v.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f34618a + ", eventCode=" + this.f34619b + ", eventUptimeMs=" + this.f34620c + ", sourceExtension=" + Arrays.toString(this.f34621d) + ", sourceExtensionJsonProto3=" + this.f34622e + ", timezoneOffsetSeconds=" + this.f34623f + ", networkConnectionInfo=" + this.f34624g + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
