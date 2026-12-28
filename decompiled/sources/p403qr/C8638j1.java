package p403qr;

import androidx.fragment.app.C0468m0;
import java.util.Collections;
import java.util.Objects;
import p306m8.C7238b;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.j1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8638j1 {

    /* JADX INFO: renamed from: a */
    public final C8674v1 f36385a;

    /* JADX INFO: renamed from: b */
    public final C8606a f36386b;

    /* JADX INFO: renamed from: c */
    public final C8635i1 f36387c;

    public C8638j1(C8674v1 c8674v1, C8606a c8606a, C8635i1 c8635i1) {
        this.f36385a = c8674v1;
        AbstractC12580pf.m22112i(c8606a, "attributes");
        this.f36386b = c8606a;
        this.f36387c = c8635i1;
    }

    /* JADX INFO: renamed from: a */
    public static C7238b m17776a() {
        C7238b c7238b = new C7238b(14, false);
        c7238b.f30697b = new C8674v1(null, Collections.EMPTY_LIST);
        c7238b.f30698c = C8606a.f36290b;
        return c7238b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8638j1)) {
            return false;
        }
        C8638j1 c8638j1 = (C8638j1) obj;
        return Objects.equals(this.f36385a, c8638j1.f36385a) && Objects.equals(this.f36386b, c8638j1.f36386b) && Objects.equals(this.f36387c, c8638j1.f36387c);
    }

    public final int hashCode() {
        return Objects.hash(this.f36385a, this.f36386b, this.f36387c);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f36385a.toString(), "addressesOrError");
        c0468m0M22073b.m1372j(this.f36386b, "attributes");
        c0468m0M22073b.m1372j(this.f36387c, "serviceConfigOrError");
        return c0468m0M22073b.toString();
    }
}
