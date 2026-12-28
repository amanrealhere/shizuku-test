package p410qz;

import b50.AbstractC1064d;
import c50.C1558b;
import java.io.IOException;
import p036bq.C1192c;
import p233j4.C6095z;

/* JADX INFO: renamed from: qz.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8757h0 implements InterfaceC8753g, InterfaceC8788r1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36651a;

    /* JADX INFO: renamed from: b */
    public C1192c f36652b;

    public /* synthetic */ C8757h0(int i11) {
        this.f36651a = i11;
    }

    /* JADX INFO: renamed from: a */
    public static C8784q0 m17972a(C1192c c1192c) throws C6095z {
        C8773m1 c8773m1 = new C8773m1(c1192c.m2884q());
        c8773m1.f36688c = -1;
        try {
            return new C8784q0(c8773m1, 1);
        } catch (IllegalArgumentException e2) {
            throw new C6095z(1, e2, "corrupted stream detected");
        }
    }

    @Override // p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        switch (this.f36651a) {
            case 0:
                try {
                    return new C8754g0(this.f36652b.m2884q());
                } catch (IOException e2) {
                    throw AbstractC1064d.m2614B(e2, e2.getMessage());
                }
            case 1:
                try {
                    return new C8760i0(this.f36652b.m2884q(), false);
                } catch (IOException e11) {
                    throw new C1558b(2, e11, e11.getMessage());
                }
            case 2:
                try {
                    return m17972a(this.f36652b);
                } catch (IOException e12) {
                    throw new C1558b(2, e12, "unable to get DER object");
                } catch (IllegalArgumentException e13) {
                    throw new C1558b(2, e13, "unable to get DER object");
                }
            case 3:
                try {
                    return mo17959l();
                } catch (IOException e14) {
                    throw AbstractC1064d.m2614B(e14, e14.getMessage());
                }
            default:
                try {
                    return mo17959l();
                } catch (IOException e15) {
                    throw new C1558b(2, e15, e15.getMessage());
                }
        }
    }

    @Override // p410qz.InterfaceC8788r1
    /* JADX INFO: renamed from: l */
    public final AbstractC8792t mo17959l() throws IOException {
        switch (this.f36651a) {
            case 0:
                return new C8754g0(this.f36652b.m2884q());
            case 1:
                return new C8760i0(this.f36652b.m2884q(), false);
            case 2:
                return m17972a(this.f36652b);
            case 3:
                return AbstractC8767k1.m17993a(this.f36652b.m2884q());
            default:
                C8756h c8756hM2884q = this.f36652b.m2884q();
                C8773m1 c8773m1 = AbstractC8767k1.f36670a;
                if (c8756hM2884q.f36649b < 1) {
                    return AbstractC8767k1.f36671b;
                }
                C8776n1 c8776n1 = new C8776n1(c8756hM2884q, false);
                c8776n1.f36691d = -1;
                return c8776n1;
        }
    }

    public C8757h0(C1192c c1192c) {
        this.f36651a = 2;
        this.f36652b = c1192c;
    }
}
