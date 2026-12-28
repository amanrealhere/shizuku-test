package r00;

import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1384s;
import c10.C1398w1;
import c10.C1402y;
import c10.C1404y1;
import g00.AbstractC5006j;
import h00.AbstractC5254o;
import h00.C5248l;
import h00.InterfaceC5228b;
import h00.InterfaceC5243i0;
import i00.C5587b;
import i00.C5592g;
import java.security.SecureRandom;
import m00.AbstractC7036b;
import p522w9.AbstractC11246pc;
import q00.C8473c;
import q00.C8481k;
import q00.C8489s;

/* JADX INFO: renamed from: r00.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8819b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5228b f36772a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC5243i0 f36773b;

    /* JADX INFO: renamed from: c */
    public final short f36774c;

    /* JADX INFO: renamed from: d */
    public final C8820c f36775d;

    /* JADX INFO: renamed from: e */
    public final int f36776e;

    /* JADX INFO: renamed from: f */
    public final int f36777f;

    /* JADX INFO: renamed from: g */
    public final C1384s f36778g;

    public C8819b(short s5) {
        this.f36774c = s5;
        if (s5 == 32) {
            this.f36775d = new C8820c((short) 1);
            this.f36773b = new C5592g(0);
            this.f36776e = 32;
            this.f36777f = 32;
            C8489s c8489s = new C8489s();
            this.f36772a = c8489s;
            SecureRandom secureRandomM12722b = AbstractC5254o.m12722b();
            c8489s.f35993a = secureRandomM12722b == null ? AbstractC5254o.m12722b() : secureRandomM12722b;
            ((C5248l) AbstractC5254o.f24436e.get()).getClass();
            return;
        }
        if (s5 == 33) {
            this.f36775d = new C8820c((short) 3);
            this.f36773b = new C5592g(1);
            this.f36776e = 64;
            this.f36777f = 56;
            C8481k c8481k = new C8481k(1);
            this.f36772a = c8481k;
            SecureRandom secureRandomM12722b2 = AbstractC5254o.m12722b();
            c8481k.f35970b = secureRandomM12722b2 == null ? AbstractC5254o.m12722b() : secureRandomM12722b2;
            ((C5248l) AbstractC5254o.f24436e.get()).getClass();
            return;
        }
        switch (s5) {
            case 16:
                this.f36775d = new C8820c((short) 1);
                AbstractC5006j abstractC5006jM15242e = AbstractC7036b.m15242e("P-256");
                C1384s c1384s = new C1384s(abstractC5006jM15242e != null ? abstractC5006jM15242e.m12422d() : null);
                this.f36778g = c1384s;
                this.f36773b = new C5587b(0);
                this.f36776e = 32;
                this.f36777f = 65;
                C8473c c8473c = new C8473c(1);
                this.f36772a = c8473c;
                SecureRandom secureRandomM12722b3 = AbstractC5254o.m12722b();
                c1384s.f5643d.bitLength();
                c8473c.f35951b = secureRandomM12722b3 == null ? AbstractC5254o.m12722b() : secureRandomM12722b3;
                c8473c.f35952c = c1384s;
                AbstractC11246pc.m20524a(c1384s.f5640a);
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                return;
            case 17:
                this.f36775d = new C8820c((short) 2);
                AbstractC5006j abstractC5006jM15242e2 = AbstractC7036b.m15242e("P-384");
                C1384s c1384s2 = new C1384s(abstractC5006jM15242e2 != null ? abstractC5006jM15242e2.m12422d() : null);
                this.f36778g = c1384s2;
                this.f36773b = new C5587b(0);
                this.f36776e = 48;
                this.f36777f = 97;
                C8473c c8473c2 = new C8473c(1);
                this.f36772a = c8473c2;
                SecureRandom secureRandomM12722b4 = AbstractC5254o.m12722b();
                c1384s2.f5643d.bitLength();
                c8473c2.f35951b = secureRandomM12722b4 == null ? AbstractC5254o.m12722b() : secureRandomM12722b4;
                c8473c2.f35952c = c1384s2;
                AbstractC11246pc.m20524a(c1384s2.f5640a);
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                return;
            case 18:
                this.f36775d = new C8820c((short) 3);
                AbstractC5006j abstractC5006jM15242e3 = AbstractC7036b.m15242e("P-521");
                C1384s c1384s3 = new C1384s(abstractC5006jM15242e3 != null ? abstractC5006jM15242e3.m12422d() : null);
                this.f36778g = c1384s3;
                this.f36773b = new C5587b(0);
                this.f36776e = 64;
                this.f36777f = 133;
                C8473c c8473c3 = new C8473c(1);
                this.f36772a = c8473c3;
                SecureRandom secureRandomM12722b5 = AbstractC5254o.m12722b();
                c1384s3.f5643d.bitLength();
                c8473c3.f35951b = secureRandomM12722b5 == null ? AbstractC5254o.m12722b() : secureRandomM12722b5;
                c8473c3.f35952c = c1384s3;
                AbstractC11246pc.m20524a(c1384s3.f5640a);
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                return;
            default:
                throw new IllegalArgumentException("invalid kem id");
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m18066a(AbstractC1333b abstractC1333b) {
        short s5 = this.f36774c;
        if (s5 == 32) {
            return AbstractC1064d.m2647h(((C1398w1) abstractC1333b).f5672b);
        }
        if (s5 == 33) {
            return AbstractC1064d.m2647h(((C1404y1) abstractC1333b).f5687b);
        }
        if (s5 == 16) {
            return ((C1402y) abstractC1333b).f5684c.m13810h(false);
        }
        throw new IllegalStateException("invalid kem id");
    }
}
