package p410qz;

import c50.C1558b;
import java.io.IOException;
import java.io.InputStream;
import p036bq.C1192c;
import p474u9.AbstractC10256s6;

/* JADX INFO: renamed from: qz.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8742c0 implements InterfaceC8744d {

    /* JADX INFO: renamed from: a */
    public final C1192c f36627a;

    /* JADX INFO: renamed from: b */
    public C8769l0 f36628b;

    public C8742c0(C1192c c1192c) {
        this.f36627a = c1192c;
    }

    /* JADX INFO: renamed from: a */
    public static C8739b0 m17960a(C1192c c1192c) {
        C8769l0 c8769l0 = new C8769l0(c1192c);
        return new C8739b0(AbstractC10256s6.m19524a(c8769l0), c8769l0.f36681c);
    }

    @Override // p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        try {
            return m17960a(this.f36627a);
        } catch (IOException e2) {
            throw new C1558b(2, e2, "IOException converting stream to byte array: " + e2.getMessage());
        }
    }

    @Override // p410qz.InterfaceC8744d
    /* JADX INFO: renamed from: j */
    public final InputStream mo17957j() {
        C8769l0 c8769l0 = new C8769l0(this.f36627a);
        this.f36628b = c8769l0;
        return c8769l0;
    }

    @Override // p410qz.InterfaceC8744d
    /* JADX INFO: renamed from: k */
    public final int mo17958k() {
        return this.f36628b.f36681c;
    }

    @Override // p410qz.InterfaceC8788r1
    /* JADX INFO: renamed from: l */
    public final AbstractC8792t mo17959l() {
        return m17960a(this.f36627a);
    }
}
