package p410qz;

import c50.C1558b;
import java.io.IOException;
import p036bq.C1192c;

/* JADX INFO: renamed from: qz.k0 */
/* JADX INFO: loaded from: classes2.dex */
public class C8766k0 implements InterfaceC8753g, InterfaceC8788r1 {

    /* JADX INFO: renamed from: a */
    public final int f36667a;

    /* JADX INFO: renamed from: b */
    public final int f36668b;

    /* JADX INFO: renamed from: c */
    public final C1192c f36669c;

    public C8766k0(int i11, int i12, C1192c c1192c) {
        this.f36667a = i11;
        this.f36668b = i12;
        this.f36669c = c1192c;
    }

    @Override // p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        try {
            return mo17959l();
        } catch (IOException e2) {
            throw new C1558b(e2.getMessage());
        }
    }

    @Override // p410qz.InterfaceC8788r1
    /* JADX INFO: renamed from: l */
    public AbstractC8792t mo17959l() {
        return this.f36669c.m2882n(this.f36667a, this.f36668b);
    }
}
