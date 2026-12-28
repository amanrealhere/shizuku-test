package p559xq;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xq.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C12065e {

    /* JADX INFO: renamed from: a */
    public final String f45917a;

    /* JADX INFO: renamed from: b */
    public final String f45918b;

    public C12065e(String str, String keyId) {
        AbstractC6405j.m14278f(keyId, "keyId");
        this.f45917a = str;
        this.f45918b = keyId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12065e)) {
            return false;
        }
        C12065e c12065e = (C12065e) obj;
        return AbstractC6405j.m14274b(this.f45917a, c12065e.f45917a) && AbstractC6405j.m14274b(this.f45918b, c12065e.f45918b);
    }

    public final int hashCode() {
        return this.f45918b.hashCode() + (this.f45917a.hashCode() * 31);
    }

    public final String toString() {
        return AbstractC2834b.m8494k("OhttpGatewayKey(publicKey=", this.f45917a, ", keyId=", this.f45918b, ")");
    }
}
