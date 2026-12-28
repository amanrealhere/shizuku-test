package cz;

import java.net.SocketTimeoutException;
import p004a3.AbstractC0073a;
import p227iz.C5904e;

/* JADX INFO: renamed from: cz.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C3617z extends C5904e {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C3586a0 f19556m;

    public C3617z(C3586a0 c3586a0) {
        this.f19556m = c3586a0;
    }

    @Override // p227iz.C5904e
    /* JADX INFO: renamed from: j */
    public final void mo10858j() {
        this.f19556m.m10807e(EnumC3589c.CANCEL);
        C3610s c3610s = this.f19556m.f19418b;
        synchronized (c3610s) {
            long j11 = c3610s.f19510Z;
            long j12 = c3610s.f19509Y;
            if (j11 < j12) {
                return;
            }
            c3610s.f19509Y = j12 + 1;
            c3610s.f19507V1 = System.nanoTime() + ((long) 1000000000);
            c3610s.f19503H.m22386c(new C3608q(0, c3610s, AbstractC0073a.m167s(new StringBuilder(), c3610s.f19513c, " ping")), 0L);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m10859k() {
        if (m13502i()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
