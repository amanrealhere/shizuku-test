package p410qz;

import c50.C1558b;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: qz.j1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8764j1 implements InterfaceC8744d {

    /* JADX INFO: renamed from: a */
    public final C8785q1 f36661a;

    /* JADX INFO: renamed from: b */
    public int f36662b = 0;

    public C8764j1(C8785q1 c8785q1) {
        this.f36661a = c8785q1;
    }

    @Override // p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        try {
            return mo17959l();
        } catch (IOException e2) {
            throw new C1558b(2, e2, "IOException converting stream to byte array: " + e2.getMessage());
        }
    }

    @Override // p410qz.InterfaceC8744d
    /* JADX INFO: renamed from: j */
    public final InputStream mo17957j() throws IOException {
        C8785q1 c8785q1 = this.f36661a;
        int iM18024d = c8785q1.m18024d();
        if (iM18024d < 1) {
            throw new IllegalStateException("content octets cannot be empty");
        }
        int i11 = c8785q1.read();
        this.f36662b = i11;
        if (i11 > 0) {
            if (iM18024d < 2) {
                throw new IllegalStateException("zero length data with non-zero pad bits");
            }
            if (i11 > 7) {
                throw new IllegalStateException("pad bits cannot be greater than 7 or less than 0");
            }
        }
        return c8785q1;
    }

    @Override // p410qz.InterfaceC8744d
    /* JADX INFO: renamed from: k */
    public final int mo17958k() {
        return this.f36662b;
    }

    @Override // p410qz.InterfaceC8788r1
    /* JADX INFO: renamed from: l */
    public final AbstractC8792t mo17959l() {
        return AbstractC8741c.m17952B(this.f36661a.m18026h());
    }
}
