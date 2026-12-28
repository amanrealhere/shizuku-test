package p410qz;

import java.io.IOException;
import p036bq.C1192c;

/* JADX INFO: renamed from: qz.p1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8782p1 extends C8766k0 {

    /* JADX INFO: renamed from: d */
    public final boolean f36697d;

    public C8782p1(int i11, int i12, boolean z9, C1192c c1192c) {
        super(i11, i12, c1192c);
        this.f36697d = z9;
    }

    @Override // p410qz.C8766k0, p410qz.InterfaceC8788r1
    /* JADX INFO: renamed from: l */
    public final AbstractC8792t mo17959l() throws IOException {
        boolean z9 = this.f36697d;
        C1192c c1192c = this.f36669c;
        int i11 = this.f36667a;
        int i12 = this.f36668b;
        if (!z9) {
            return new C8779o1(4, i11, i12, new C8805x0(((C8785q1) ((AbstractC8800v1) c1192c.f5076e)).m18026h()));
        }
        C8756h c8756hM2884q = c1192c.m2884q();
        return c8756hM2884q.f36649b == 1 ? new C8779o1(3, i11, i12, c8756hM2884q.m17970c(0)) : new C8779o1(4, i11, i12, AbstractC8767k1.m17993a(c8756hM2884q));
    }
}
