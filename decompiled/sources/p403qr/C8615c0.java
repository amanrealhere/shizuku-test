package p403qr;

import androidx.fragment.app.C0468m0;
import java.util.Objects;
import p430rr.C9127w1;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8615c0 {

    /* JADX INFO: renamed from: a */
    public final String f36313a;

    /* JADX INFO: renamed from: b */
    public final EnumC8611b0 f36314b;

    /* JADX INFO: renamed from: c */
    public final long f36315c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC8625f0 f36316d;

    public C8615c0(String str, EnumC8611b0 enumC8611b0, long j11, C9127w1 c9127w1) {
        this.f36313a = str;
        AbstractC12580pf.m22112i(enumC8611b0, "severity");
        this.f36314b = enumC8611b0;
        this.f36315c = j11;
        this.f36316d = c9127w1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8615c0)) {
            return false;
        }
        C8615c0 c8615c0 = (C8615c0) obj;
        return Objects.equals(this.f36313a, c8615c0.f36313a) && Objects.equals(this.f36314b, c8615c0.f36314b) && this.f36315c == c8615c0.f36315c && Objects.equals(this.f36316d, c8615c0.f36316d);
    }

    public final int hashCode() {
        return Objects.hash(this.f36313a, this.f36314b, Long.valueOf(this.f36315c), null, this.f36316d);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f36313a, "description");
        c0468m0M22073b.m1372j(this.f36314b, "severity");
        c0468m0M22073b.m1368f(this.f36315c, "timestampNanos");
        c0468m0M22073b.m1372j(null, "channelRef");
        c0468m0M22073b.m1372j(this.f36316d, "subchannelRef");
        return c0468m0M22073b.toString();
    }
}
