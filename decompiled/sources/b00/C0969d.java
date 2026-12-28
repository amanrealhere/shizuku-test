package b00;

import java.math.BigInteger;
import java.util.Arrays;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: b00.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C0969d extends AbstractC8774n {

    /* JADX INFO: renamed from: d */
    public static final byte[] f4056d = {-87, -42, -21, 69, -15, 60, 112, -126, -128, -60, -106, 123, 35, 31, 94, -83, -10, 88, -21, -92, -64, 55, 41, 29, 56, -39, 107, -16, 37, -54, 78, 23, -8, -23, 114, 13, -58, 21, -76, 58, 40, -105, 95, 11, -63, -34, -93, 100, 56, -75, 100, -22, 44, 23, -97, -48, 18, 62, 109, -72, -6, -59, 121, 4};

    /* JADX INFO: renamed from: a */
    public final C8783q f4057a;

    /* JADX INFO: renamed from: b */
    public C0967b f4058b;

    /* JADX INFO: renamed from: c */
    public byte[] f4059c = f4056d;

    public C0969d(C8783q c8783q) {
        this.f4057a = c8783q;
    }

    /* JADX INFO: renamed from: q */
    public static C0969d m2508q(Object obj) {
        C0969d c0969d;
        C0967b c0967b;
        int i11;
        if (obj instanceof C0969d) {
            return (C0969d) obj;
        }
        if (obj == null) {
            throw new IllegalArgumentException("object parse error");
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        if (abstractC8801wM18046D.mo18042F(0) instanceof C8783q) {
            c0969d = new C0969d(C8783q.m18012F(abstractC8801wM18046D.mo18042F(0)));
        } else {
            InterfaceC8753g interfaceC8753gMo18042F = abstractC8801wM18046D.mo18042F(0);
            if (interfaceC8753gMo18042F instanceof C0967b) {
                c0967b = (C0967b) interfaceC8753gMo18042F;
            } else {
                C0966a c0966a = null;
                if (interfaceC8753gMo18042F != null) {
                    AbstractC8801w abstractC8801wM18046D2 = AbstractC8801w.m18046D(interfaceC8753gMo18042F);
                    C0967b c0967b2 = new C0967b();
                    c0967b2.f4047a = BigInteger.valueOf(0L);
                    if (abstractC8801wM18046D2.mo18042F(0) instanceof AbstractC8808z) {
                        AbstractC8808z abstractC8808z = (AbstractC8808z) abstractC8801wM18046D2.mo18042F(0);
                        if (!abstractC8808z.m18060G() || abstractC8808z.f36750c != 0) {
                            throw new IllegalArgumentException("object parse error");
                        }
                        c0967b2.f4047a = C8768l.m17994B(abstractC8808z).m17999D();
                        i11 = 1;
                    } else {
                        i11 = 0;
                    }
                    InterfaceC8753g interfaceC8753gMo18042F2 = abstractC8801wM18046D2.mo18042F(i11);
                    if (interfaceC8753gMo18042F2 instanceof C0966a) {
                        c0966a = (C0966a) interfaceC8753gMo18042F2;
                    } else if (interfaceC8753gMo18042F2 != null) {
                        AbstractC8801w abstractC8801wM18046D3 = AbstractC8801w.m18046D(interfaceC8753gMo18042F2);
                        c0966a = new C0966a();
                        c0966a.f4043a = C8768l.m17994B(abstractC8801wM18046D3.mo18042F(0)).m18001F();
                        if (abstractC8801wM18046D3.mo18042F(1) instanceof C8768l) {
                            c0966a.f4044b = ((C8768l) abstractC8801wM18046D3.mo18042F(1)).m18001F();
                        } else {
                            if (!(abstractC8801wM18046D3.mo18042F(1) instanceof AbstractC8801w)) {
                                throw new IllegalArgumentException("object parse error");
                            }
                            AbstractC8801w abstractC8801wM18046D4 = AbstractC8801w.m18046D(abstractC8801wM18046D3.mo18042F(1));
                            c0966a.f4044b = C8768l.m17994B(abstractC8801wM18046D4.mo18042F(0)).m18001F();
                            c0966a.f4045c = C8768l.m17994B(abstractC8801wM18046D4.mo18042F(1)).m18001F();
                            c0966a.f4046d = C8768l.m17994B(abstractC8801wM18046D4.mo18042F(2)).m18001F();
                        }
                    }
                    c0967b2.f4048b = c0966a;
                    c0967b2.f4049c = C8768l.m17994B(abstractC8801wM18046D2.mo18042F(i11 + 1));
                    c0967b2.f4050d = AbstractC8786r.m18027B(abstractC8801wM18046D2.mo18042F(i11 + 2));
                    c0967b2.f4051e = C8768l.m17994B(abstractC8801wM18046D2.mo18042F(i11 + 3));
                    c0967b2.f4052f = AbstractC8786r.m18027B(abstractC8801wM18046D2.mo18042F(i11 + 4));
                    c0967b = c0967b2;
                } else {
                    c0967b = null;
                }
            }
            c0969d = new C0969d();
            c0969d.f4059c = f4056d;
            c0969d.f4058b = c0967b;
        }
        if (abstractC8801wM18046D.size() == 2) {
            byte[] bArr = AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(1)).f36714a;
            c0969d.f4059c = bArr;
            if (bArr.length != 64) {
                throw new IllegalArgumentException("object parse error");
            }
        }
        return c0969d;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(2);
        InterfaceC8753g interfaceC8753g = this.f4057a;
        if (interfaceC8753g == null) {
            interfaceC8753g = this.f4058b;
        }
        c8756h.m17969a(interfaceC8753g);
        if (!Arrays.equals(this.f4059c, f4056d)) {
            c8756h.m17969a(new C8805x0(this.f4059c));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
