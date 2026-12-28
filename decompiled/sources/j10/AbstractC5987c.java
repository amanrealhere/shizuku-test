package j10;

import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1332a1;
import c10.C1334b0;
import c10.C1335b1;
import c10.C1339d;
import c10.C1342e;
import c10.C1358j0;
import c10.C1361k0;
import c10.C1368m1;
import c10.C1371n1;
import c10.C1372o;
import c10.C1375p;
import c10.C1380q1;
import c10.C1384s;
import c10.C1386s1;
import c10.C1387t;
import c10.C1395v1;
import c10.C1396w;
import c10.C1397w0;
import c10.C1399x;
import c10.C1400x0;
import c10.C1401x1;
import c10.C1405z;
import f00.C4469b;
import f00.C4487k;
import g00.C5003g;
import g00.C5005i;
import g00.C5007k;
import g00.InterfaceC5009m;
import j20.C6014q;
import java.io.IOException;
import java.math.BigInteger;
import java.util.HashSet;
import o10.InterfaceC7769a;
import p410qz.AbstractC8804x;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8768l;
import p410qz.C8778o0;
import p410qz.C8783q;
import p410qz.C8799v0;
import p410qz.C8805x0;
import p599yz.C12918q;
import p599yz.C12921t;
import p599yz.InterfaceC12916o;
import p625zz.C13228a;
import tz.C9933f;
import tz.InterfaceC9928a;
import x10.InterfaceC11602a;

/* JADX INFO: renamed from: j10.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5987c {

    /* JADX INFO: renamed from: a */
    public static final HashSet f26835a;

    static {
        HashSet hashSet = new HashSet(5);
        f26835a = hashSet;
        hashSet.add(InterfaceC9928a.f40651s);
        hashSet.add(InterfaceC9928a.f40652t);
        hashSet.add(InterfaceC9928a.f40653u);
        hashSet.add(InterfaceC9928a.f40654v);
        hashSet.add(InterfaceC9928a.f40655w);
    }

    /* JADX INFO: renamed from: a */
    public static C12918q m13697a(AbstractC1333b abstractC1333b, AbstractC8804x abstractC8804x) {
        C5003g c5003g;
        int iBitLength;
        C8783q c8783q;
        if (abstractC1333b instanceof C1368m1) {
            C1371n1 c1371n1 = (C1371n1) abstractC1333b;
            return new C12918q(new C4469b(InterfaceC12916o.f47729N0, C8799v0.f36735b), new C12921t(c1371n1.f5571b, c1371n1.f5580e, c1371n1.f5572c, c1371n1.f5581f, c1371n1.f5582s, c1371n1.f5577H, c1371n1.f5578L, c1371n1.f5579M), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C1375p) {
            C1375p c1375p = (C1375p) abstractC1333b;
            C1372o c1372o = (C1372o) c1375p.f220b;
            return new C12918q(new C4469b(InterfaceC5009m.f23635o0, new C4487k(c1372o.f5585c, c1372o.f5584b, c1372o.f5583a)), new C8768l(c1375p.f5589c), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C1399x) {
            C1399x c1399x = (C1399x) abstractC1333b;
            BigInteger bigInteger = c1399x.f5673c;
            C1384s c1384s = c1399x.f5659b;
            if (c1384s == null) {
                c5003g = new C5003g();
                iBitLength = bigInteger.bitLength();
            } else {
                BigInteger bigInteger2 = c1384s.f5643d;
                if (c1384s instanceof C1387t) {
                    C1387t c1387t = (C1387t) c1384s;
                    C8783q c8783q2 = c1387t.f5650H;
                    C9933f c9933f = new C9933f(c8783q2, c1387t.f5651L, c1387t.f5652M);
                    boolean zContains = f26835a.contains(c8783q2);
                    int i11 = 32;
                    if (zContains) {
                        c8783q = InterfaceC9928a.f40644l;
                    } else {
                        boolean z9 = bigInteger.bitLength() > 256;
                        C8783q c8783q3 = z9 ? InterfaceC11602a.f44923f : InterfaceC11602a.f44922e;
                        i11 = z9 ? 64 : 32;
                        c8783q = c8783q3;
                    }
                    byte[] bArr = new byte[i11];
                    byte[] byteArray = bigInteger.toByteArray();
                    if (byteArray.length < i11) {
                        byte[] bArr2 = new byte[i11];
                        System.arraycopy(byteArray, 0, bArr2, i11 - byteArray.length, byteArray.length);
                        byteArray = bArr2;
                    }
                    for (int i12 = 0; i12 != i11; i12++) {
                        bArr[i12] = byteArray[(byteArray.length - 1) - i12];
                    }
                    return new C12918q(new C4469b(c8783q, c9933f), new C8805x0(bArr), (AbstractC8804x) null, (byte[]) null);
                }
                c5003g = c1384s instanceof C1396w ? new C5003g(((C1396w) c1384s).f5662s) : new C5003g(new C5005i(c1384s.f5640a, new C5007k(c1384s.f5642c, false), c1384s.f5643d, c1384s.f5644e, AbstractC1064d.m2647h(c1384s.f5641b)));
                iBitLength = bigInteger2.bitLength();
            }
            return new C12918q(new C4469b(InterfaceC5009m.f23604C, c5003g), new C13228a(iBitLength, bigInteger, new C8778o0(new C6014q(0).m13743w(c1384s.f5642c, bigInteger).m13810h(false), 0), c5003g), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C1400x0) {
            C1400x0 c1400x0 = (C1400x0) abstractC1333b;
            byte[] bArr3 = c1400x0.f5676M;
            C4469b c4469b = new C4469b((C8783q) AbstractC5993i.f26849e.get((C1397w0) c1400x0.f220b));
            int i13 = c1400x0.f5677Q;
            if (i13 == 1) {
                return new C12918q(c4469b, new C8746d1(2, 128, 0, new C8805x0(AbstractC1064d.m2647h(bArr3))), abstractC8804x, (byte[]) null);
            }
            if (i13 == 2) {
                return new C12918q(c4469b, new C8805x0(c1400x0.getEncoded()), abstractC8804x, (byte[]) null);
            }
            C8737a1 c8737a1 = new C8737a1(new C8805x0(AbstractC1064d.m2647h(bArr3)), new C8805x0(c1400x0.getEncoded()));
            c8737a1.f36616c = -1;
            return new C12918q(c4469b, c8737a1, abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C1335b1) {
            C1335b1 c1335b1 = (C1335b1) abstractC1333b;
            byte[] bArr4 = c1335b1.f5477H;
            C4469b c4469b2 = new C4469b((C8783q) AbstractC5993i.f26845a.get((C1332a1) c1335b1.f220b));
            int i14 = c1335b1.f5478L;
            if (i14 == 1) {
                return new C12918q(c4469b2, new C8746d1(2, 128, 0, new C8805x0(AbstractC1064d.m2647h(bArr4))), abstractC8804x, (byte[]) null);
            }
            if (i14 == 2) {
                return new C12918q(c4469b2, new C8805x0(c1335b1.getEncoded()), abstractC8804x, (byte[]) null);
            }
            C8737a1 c8737a2 = new C8737a1(new C8805x0(AbstractC1064d.m2647h(bArr4)), new C8805x0(c1335b1.getEncoded()));
            c8737a2.f36616c = -1;
            return new C12918q(c4469b2, c8737a2, abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C1342e) {
            C1342e c1342e = (C1342e) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC5993i.f26853i.get((C1339d) c1342e.f220b)), new C8805x0(AbstractC1064d.m2647h(c1342e.f5513c)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C1361k0) {
            C1361k0 c1361k0 = (C1361k0) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC5993i.f26847c.get((C1358j0) c1361k0.f220b)), new C8805x0(AbstractC1064d.m2647h(c1361k0.f5558c)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C1386s1) {
            C1386s1 c1386s1 = (C1386s1) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC5993i.f26851g.get((C1380q1) c1386s1.f220b)), c1386s1.getEncoded(), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C1401x1) {
            C1401x1 c1401x1 = (C1401x1) abstractC1333b;
            return new C12918q(new C4469b(InterfaceC7769a.f32525b), new C8805x0(AbstractC1064d.m2647h(c1401x1.f5683b)), abstractC8804x, AbstractC1064d.m2647h(c1401x1.m3063a().f5687b));
        }
        if (abstractC1333b instanceof C1395v1) {
            C1395v1 c1395v1 = (C1395v1) abstractC1333b;
            return new C12918q(new C4469b(InterfaceC7769a.f32524a), new C8805x0(AbstractC1064d.m2647h(c1395v1.f5661b)), abstractC8804x, AbstractC1064d.m2647h(c1395v1.m3061a().f5672b));
        }
        if (abstractC1333b instanceof C1334b0) {
            C1334b0 c1334b0 = (C1334b0) abstractC1333b;
            return new C12918q(new C4469b(InterfaceC7769a.f32527d), new C8805x0(AbstractC1064d.m2647h(c1334b0.f5475b)), abstractC8804x, c1334b0.m3044a().getEncoded());
        }
        if (!(abstractC1333b instanceof C1405z)) {
            throw new IOException("key parameters not recognized");
        }
        C1405z c1405z = (C1405z) abstractC1333b;
        return new C12918q(new C4469b(InterfaceC7769a.f32526c), new C8805x0(AbstractC1064d.m2647h(c1405z.f5688b)), abstractC8804x, c1405z.m3064a().getEncoded());
    }
}
