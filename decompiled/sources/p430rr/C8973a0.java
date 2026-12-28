package p430rr;

import java.util.Objects;
import p403qr.C8606a;
import p403qr.C8607a0;

/* JADX INFO: renamed from: rr.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8973a0 {

    /* JADX INFO: renamed from: a */
    public String f37299a;

    /* JADX INFO: renamed from: b */
    public C8606a f37300b;

    /* JADX INFO: renamed from: c */
    public C8607a0 f37301c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8973a0)) {
            return false;
        }
        C8973a0 c8973a0 = (C8973a0) obj;
        return this.f37299a.equals(c8973a0.f37299a) && this.f37300b.equals(c8973a0.f37300b) && Objects.equals(this.f37301c, c8973a0.f37301c);
    }

    public final int hashCode() {
        return Objects.hash(this.f37299a, this.f37300b, null, this.f37301c);
    }
}
