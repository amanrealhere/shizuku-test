package p430rr;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import io.grpc.Metadata;
import java.util.Objects;
import p316n5.C7480a;
import p403qr.C8610b;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.a4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8977a4 {

    /* JADX INFO: renamed from: a */
    public final C8610b f37308a;

    /* JADX INFO: renamed from: b */
    public final Metadata f37309b;

    /* JADX INFO: renamed from: c */
    public final C7480a f37310c;

    /* JADX INFO: renamed from: d */
    public final C9035j f37311d;

    public C8977a4(C7480a c7480a, Metadata metadata, C8610b c8610b, C9035j c9035j) {
        AbstractC12580pf.m22112i(c7480a, "method");
        this.f37310c = c7480a;
        AbstractC12580pf.m22112i(metadata, Contract.HEADERS);
        this.f37309b = metadata;
        AbstractC12580pf.m22112i(c8610b, "callOptions");
        this.f37308a = c8610b;
        AbstractC12580pf.m22112i(c9035j, "pickDetailsConsumer");
        this.f37311d = c9035j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8977a4.class == obj.getClass()) {
            C8977a4 c8977a4 = (C8977a4) obj;
            if (Objects.equals(this.f37308a, c8977a4.f37308a) && Objects.equals(this.f37309b, c8977a4.f37309b) && Objects.equals(this.f37310c, c8977a4.f37310c) && Objects.equals(this.f37311d, c8977a4.f37311d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f37308a, this.f37309b, this.f37310c, this.f37311d);
    }

    public final String toString() {
        return "[method=" + this.f37310c + " headers=" + this.f37309b + " callOptions=" + this.f37308a + "]";
    }
}
