package p410qz;

import c50.C1558b;
import java.io.IOException;
import java.io.InputStream;
import p036bq.C1192c;
import p474u9.AbstractC10256s6;

/* JADX INFO: renamed from: qz.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8751f0 implements InterfaceC8789s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36640a = 1;

    /* JADX INFO: renamed from: b */
    public Object f36641b;

    public /* synthetic */ C8751f0() {
    }

    @Override // p410qz.InterfaceC8789s
    /* JADX INFO: renamed from: e */
    public final InputStream mo17966e() {
        switch (this.f36640a) {
            case 0:
                return new C8772m0((C1192c) this.f36641b);
            default:
                return (C8785q1) this.f36641b;
        }
    }

    @Override // p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        switch (this.f36640a) {
            case 0:
                try {
                    return new C8748e0(AbstractC10256s6.m19524a(new C8772m0((C1192c) this.f36641b)), null);
                } catch (IOException e2) {
                    throw new C1558b(2, e2, "IOException converting stream to byte array: " + e2.getMessage());
                }
            default:
                try {
                    return mo17959l();
                } catch (IOException e11) {
                    throw new C1558b(2, e11, "IOException converting stream to byte array: " + e11.getMessage());
                }
        }
    }

    @Override // p410qz.InterfaceC8788r1
    /* JADX INFO: renamed from: l */
    public final AbstractC8792t mo17959l() {
        switch (this.f36640a) {
            case 0:
                return new C8748e0(AbstractC10256s6.m19524a(new C8772m0((C1192c) this.f36641b)), null);
            default:
                return new C8805x0(((C8785q1) this.f36641b).m18026h());
        }
    }

    public C8751f0(C1192c c1192c) {
        this.f36641b = c1192c;
    }
}
