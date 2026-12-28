package p370p8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.ArrayList;

/* JADX INFO: renamed from: p8.l */
/* JADX INFO: loaded from: classes.dex */
public final class C8197l extends AbstractC8204s {

    /* JADX INFO: renamed from: a */
    public final long f34625a;

    /* JADX INFO: renamed from: b */
    public final long f34626b;

    /* JADX INFO: renamed from: c */
    public final C8195j f34627c;

    /* JADX INFO: renamed from: d */
    public final Integer f34628d;

    /* JADX INFO: renamed from: e */
    public final String f34629e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f34630f;

    /* JADX INFO: renamed from: g */
    public final EnumC8208w f34631g;

    public C8197l(long j11, long j12, C8195j c8195j, Integer num, String str, ArrayList arrayList, EnumC8208w enumC8208w) {
        this.f34625a = j11;
        this.f34626b = j12;
        this.f34627c = c8195j;
        this.f34628d = num;
        this.f34629e = str;
        this.f34630f = arrayList;
        this.f34631g = enumC8208w;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC8204s)) {
            return false;
        }
        C8197l c8197l = (C8197l) ((AbstractC8204s) obj);
        EnumC8208w enumC8208w = c8197l.f34631g;
        ArrayList arrayList = c8197l.f34630f;
        String str = c8197l.f34629e;
        Integer num = c8197l.f34628d;
        C8195j c8195j = c8197l.f34627c;
        if (this.f34625a != c8197l.f34625a || this.f34626b != c8197l.f34626b || !this.f34627c.equals(c8195j)) {
            return false;
        }
        Integer num2 = this.f34628d;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        String str2 = this.f34629e;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (!this.f34630f.equals(arrayList)) {
            return false;
        }
        EnumC8208w enumC8208w2 = this.f34631g;
        if (enumC8208w2 == null) {
            return enumC8208w == null;
        }
        return enumC8208w2.equals(enumC8208w);
    }

    public final int hashCode() {
        long j11 = this.f34625a;
        long j12 = this.f34626b;
        int iHashCode = (((((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003) ^ this.f34627c.hashCode()) * 1000003;
        Integer num = this.f34628d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f34629e;
        int iHashCode3 = (((iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f34630f.hashCode()) * 1000003;
        EnumC8208w enumC8208w = this.f34631g;
        return iHashCode3 ^ (enumC8208w != null ? enumC8208w.hashCode() : 0);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f34625a + ", requestUptimeMs=" + this.f34626b + ", clientInfo=" + this.f34627c + ", logSource=" + this.f34628d + ", logSourceName=" + this.f34629e + ", logEvents=" + this.f34630f + ", qosTier=" + this.f34631g + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
