package p389q8;

import java.util.Arrays;
import p319n8.C7514b;

/* JADX INFO: renamed from: q8.e */
/* JADX INFO: loaded from: classes.dex */
public final class C8544e {

    /* JADX INFO: renamed from: a */
    public final C7514b f36136a;

    /* JADX INFO: renamed from: b */
    public final byte[] f36137b;

    public C8544e(C7514b c7514b, byte[] bArr) {
        if (c7514b == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f36136a = c7514b;
        this.f36137b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8544e)) {
            return false;
        }
        C8544e c8544e = (C8544e) obj;
        if (this.f36136a.equals(c8544e.f36136a)) {
            return Arrays.equals(this.f36137b, c8544e.f36137b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f36137b) ^ ((this.f36136a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f36136a + ", bytes=[...]}";
    }
}
