package j10;

import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1331a0;
import c10.C1332a1;
import c10.C1337c0;
import c10.C1338c1;
import c10.C1339d;
import c10.C1345f;
import c10.C1358j0;
import c10.C1364l0;
import c10.C1368m1;
import c10.C1372o;
import c10.C1378q;
import c10.C1380q1;
import c10.C1384s;
import c10.C1387t;
import c10.C1389t1;
import c10.C1396w;
import c10.C1397w0;
import c10.C1398w1;
import c10.C1402y;
import c10.C1403y0;
import c10.C1404y1;
import d30.C3848c;
import d30.C3855j;
import f00.C4469b;
import f00.C4478f0;
import f00.C4487k;
import g00.C5003g;
import g00.C5005i;
import g00.C5007k;
import g00.InterfaceC5009m;
import j20.AbstractC6013p;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.HashSet;
import o10.InterfaceC7769a;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.C8799v0;
import p410qz.C8805x0;
import p599yz.C12922u;
import p599yz.InterfaceC12916o;
import tz.C9933f;
import tz.InterfaceC9928a;
import x10.InterfaceC11602a;

/* JADX INFO: renamed from: j10.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5992h {

    /* JADX INFO: renamed from: a */
    public static final HashSet f26844a;

    static {
        HashSet hashSet = new HashSet(5);
        f26844a = hashSet;
        hashSet.add(InterfaceC9928a.f40651s);
        hashSet.add(InterfaceC9928a.f40652t);
        hashSet.add(InterfaceC9928a.f40653u);
        hashSet.add(InterfaceC9928a.f40654v);
        hashSet.add(InterfaceC9928a.f40655w);
    }

    /* JADX INFO: renamed from: a */
    public static C4478f0 m13706a(AbstractC1333b abstractC1333b) throws IOException {
        C5003g c5003g;
        C8783q c8783q;
        if (abstractC1333b instanceof C1368m1) {
            C1368m1 c1368m1 = (C1368m1) abstractC1333b;
            return new C4478f0(new C4469b(InterfaceC12916o.f47729N0, C8799v0.f36735b), new C12922u(c1368m1.f5571b, c1368m1.f5572c));
        }
        if (abstractC1333b instanceof C1403y0) {
            C1403y0 c1403y0 = (C1403y0) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC5993i.f26849e.get((C1397w0) c1403y0.f220b)), c1403y0.getEncoded());
        }
        if (abstractC1333b instanceof C1338c1) {
            C1338c1 c1338c1 = (C1338c1) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC5993i.f26845a.get((C1332a1) c1338c1.f220b)), c1338c1.getEncoded());
        }
        if (abstractC1333b instanceof C1345f) {
            C1345f c1345f = (C1345f) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC5993i.f26853i.get((C1339d) c1345f.f220b)), AbstractC1064d.m2647h(c1345f.f5517c));
        }
        if (abstractC1333b instanceof C1364l0) {
            C1364l0 c1364l0 = (C1364l0) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC5993i.f26847c.get((C1358j0) c1364l0.f220b)), AbstractC1064d.m2647h(c1364l0.f5564c));
        }
        if (abstractC1333b instanceof C1389t1) {
            C1389t1 c1389t1 = (C1389t1) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC5993i.f26851g.get((C1380q1) c1389t1.f220b)), AbstractC1064d.m2652m(c1389t1.f5654c, c1389t1.f5655d));
        }
        if (abstractC1333b instanceof C1378q) {
            C1378q c1378q = (C1378q) abstractC1333b;
            C1372o c1372o = (C1372o) c1378q.f220b;
            return new C4478f0(new C4469b(InterfaceC5009m.f23635o0, c1372o != null ? new C4487k(c1372o.f5585c, c1372o.f5584b, c1372o.f5583a) : null), new C8768l(c1378q.f5599c));
        }
        if (abstractC1333b instanceof C1402y) {
            C1402y c1402y = (C1402y) abstractC1333b;
            AbstractC6013p abstractC6013p = c1402y.f5684c;
            C1384s c1384s = c1402y.f5659b;
            if (c1384s == null) {
                c5003g = new C5003g();
            } else {
                if (c1384s instanceof C1387t) {
                    C1387t c1387t = (C1387t) c1384s;
                    abstractC6013p.m13806b();
                    BigInteger bigIntegerMo13729L = abstractC6013p.f26912b.mo13729L();
                    BigInteger bigIntegerMo13729L2 = abstractC6013p.m13808e().mo13729L();
                    C8783q c8783q2 = c1387t.f5650H;
                    C9933f c9933f = new C9933f(c8783q2, c1387t.f5651L);
                    boolean zContains = f26844a.contains(c8783q2);
                    int i11 = 32;
                    int i12 = 64;
                    if (zContains) {
                        c8783q = InterfaceC9928a.f40644l;
                    } else if (bigIntegerMo13729L.bitLength() > 256) {
                        c8783q = InterfaceC11602a.f44923f;
                        i12 = 128;
                        i11 = 64;
                    } else {
                        c8783q = InterfaceC11602a.f44922e;
                    }
                    byte[] bArr = new byte[i12];
                    int i13 = i12 / 2;
                    m13707b(i13, 0, bigIntegerMo13729L, bArr);
                    m13707b(i13, i11, bigIntegerMo13729L2, bArr);
                    try {
                        return new C4478f0(new C4469b(c8783q, c9933f), new C8805x0(bArr));
                    } catch (IOException unused) {
                        return null;
                    }
                }
                c5003g = c1384s instanceof C1396w ? new C5003g(((C1396w) c1384s).f5662s) : new C5003g(new C5005i(c1384s.f5640a, new C5007k(c1384s.f5642c, false), c1384s.f5643d, c1384s.f5644e, AbstractC1064d.m2647h(c1384s.f5641b)));
            }
            return new C4478f0(new C4469b(InterfaceC5009m.f23604C, c5003g), abstractC6013p.m13810h(false));
        }
        if (abstractC1333b instanceof C1404y1) {
            return new C4478f0(new C4469b(InterfaceC7769a.f32525b), AbstractC1064d.m2647h(((C1404y1) abstractC1333b).f5687b));
        }
        if (abstractC1333b instanceof C1398w1) {
            return new C4478f0(new C4469b(InterfaceC7769a.f32524a), AbstractC1064d.m2647h(((C1398w1) abstractC1333b).f5672b));
        }
        if (abstractC1333b instanceof C1337c0) {
            return new C4478f0(new C4469b(InterfaceC7769a.f32527d), ((C1337c0) abstractC1333b).getEncoded());
        }
        if (abstractC1333b instanceof C1331a0) {
            return new C4478f0(new C4469b(InterfaceC7769a.f32526c), ((C1331a0) abstractC1333b).getEncoded());
        }
        if (abstractC1333b instanceof C3855j) {
            C3855j c3855j = (C3855j) abstractC1333b;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write((byte) 0);
            byteArrayOutputStream.write((byte) 0);
            byteArrayOutputStream.write((byte) 0);
            byteArrayOutputStream.write((byte) 1);
            try {
                byteArrayOutputStream.write(c3855j.m11240b());
                return new C4478f0(new C4469b(InterfaceC12916o.f47730N1), byteArrayOutputStream.toByteArray());
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage(), e2);
            }
        }
        if (!(abstractC1333b instanceof C3848c)) {
            throw new IOException("key parameters not recognized");
        }
        C3848c c3848c = (C3848c) abstractC1333b;
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        int i14 = c3848c.f20383b;
        byteArrayOutputStream2.write((byte) (i14 >>> 24));
        byteArrayOutputStream2.write((byte) (i14 >>> 16));
        byteArrayOutputStream2.write((byte) (i14 >>> 8));
        byteArrayOutputStream2.write((byte) i14);
        try {
            byteArrayOutputStream2.write(c3848c.f20384c.m11240b());
            return new C4478f0(new C4469b(InterfaceC12916o.f47730N1), byteArrayOutputStream2.toByteArray());
        } catch (Exception e11) {
            throw new RuntimeException(e11.getMessage(), e11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m13707b(int i11, int i12, BigInteger bigInteger, byte[] bArr) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(byteArray, 0, bArr2, i11 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i13 = 0; i13 != i11; i13++) {
            bArr[i12 + i13] = byteArray[(byteArray.length - 1) - i13];
        }
    }
}
