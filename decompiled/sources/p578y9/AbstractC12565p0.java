package p578y9;

import a30.C0085b;
import a30.C0086c;
import b30.C0990a;
import b30.C0991b;
import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1383r1;
import c30.C1527a;
import c30.C1528b;
import d30.C3847b;
import d30.C3854i;
import e30.C4172a;
import e30.C4173b;
import f00.C4469b;
import f30.C4557a;
import f30.C4558b;
import g30.C5044b;
import g30.C5045c;
import h30.C5306a;
import h30.C5307b;
import i30.C5625a;
import j30.C6036a;
import j30.C6037b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import k30.C6321a;
import k30.C6322b;
import l30.C6561a;
import l30.C6562b;
import l30.C6564d;
import l30.C6565e;
import m30.C7146a;
import m30.C7147b;
import n30.C7467a;
import n30.C7468b;
import o30.C7792b;
import p30.C8116a;
import p30.C8117b;
import p410qz.AbstractC8804x;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8783q;
import p410qz.C8805x0;
import p514vz.InterfaceC10888a;
import p599yz.C12918q;
import p599yz.InterfaceC12916o;
import q30.C8504b;
import r30.C8836b;
import s20.C9391a;
import s20.C9392b;
import s20.C9393c;
import s20.C9394d;
import s20.C9396f;
import s20.C9399i;
import s20.C9400j;
import s20.C9401k;
import s20.C9402l;
import s20.InterfaceC9395e;
import s30.C9406b;
import t30.C9712a;
import t30.C9713b;
import u20.C10014a;
import u20.C10015b;
import u30.AbstractC10023f;
import v20.C10655b;
import v20.C10656c;
import v30.C10660a;
import v30.C10661b;
import v30.C10663d;
import v30.C10664e;
import v30.C10673n;
import v30.C10675p;
import v30.C10678s;
import v30.C10680u;
import w20.C10924a;
import w20.C10925b;
import w40.C10930a;
import w40.C10931b;
import x20.C11604b;
import x40.C11614a;
import x40.C11615b;
import y20.C12260b;
import y20.C12261c;
import y40.C12271c;
import y40.C12272d;
import y40.EnumC12274f;
import z20.C12980a;
import z20.C12981b;
import z40.C12992b;
import z40.C12993c;

/* JADX INFO: renamed from: y9.p0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12565p0 {
    /* JADX INFO: renamed from: a */
    public static C12918q m22087a(AbstractC1333b abstractC1333b, AbstractC8804x abstractC8804x) throws IOException {
        if (abstractC1333b instanceof C8836b) {
            C8836b c8836b = (C8836b) abstractC1333b;
            return new C12918q(new C4469b(InterfaceC9395e.f38713a, new C9396f(AbstractC10023f.m19296e(c8836b.f36843b))), new C8805x0(AbstractC1064d.m2647h(c8836b.f36844c)), (AbstractC8804x) null, (byte[]) null);
        }
        if (abstractC1333b instanceof C5625a) {
            C4469b c4469b = new C4469b(InterfaceC9395e.f38714b);
            short[] sArrM2650k = AbstractC1064d.m2650k(((C5625a) abstractC1333b).f25688b);
            byte[] bArr = new byte[sArrM2650k.length * 2];
            for (int i11 = 0; i11 != sArrM2650k.length; i11++) {
                AbstractC1064d.m2635W(sArrM2650k[i11], bArr, i11 * 2);
            }
            return new C12918q(c4469b, new C8805x0(bArr), (AbstractC8804x) null, (byte[]) null);
        }
        if (abstractC1333b instanceof C3854i) {
            C3854i c3854i = (C3854i) abstractC1333b;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte b9 = (byte) 0;
            byteArrayOutputStream.write(b9);
            byte b11 = (byte) 0;
            byteArrayOutputStream.write(b11);
            byte b12 = (byte) 0;
            byteArrayOutputStream.write(b12);
            byte b13 = (byte) 1;
            byteArrayOutputStream.write(b13);
            try {
                byteArrayOutputStream.write(c3854i.getEncoded());
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                byteArrayOutputStream2.write(b9);
                byteArrayOutputStream2.write(b11);
                byteArrayOutputStream2.write(b12);
                byteArrayOutputStream2.write(b13);
                try {
                    byteArrayOutputStream2.write(c3854i.m11238f().m11240b());
                    return new C12918q(new C4469b(InterfaceC12916o.f47730N1), new C8805x0(byteArray), abstractC8804x, byteArrayOutputStream2.toByteArray());
                } catch (Exception e2) {
                    throw new RuntimeException(e2.getMessage(), e2);
                }
            } catch (Exception e11) {
                throw new RuntimeException(e11.getMessage(), e11);
            }
        }
        if (abstractC1333b instanceof C3847b) {
            C3847b c3847b = (C3847b) abstractC1333b;
            int i12 = c3847b.f20377b;
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            byte b14 = (byte) (i12 >>> 24);
            byteArrayOutputStream3.write(b14);
            byte b15 = (byte) (i12 >>> 16);
            byteArrayOutputStream3.write(b15);
            byte b16 = (byte) (i12 >>> 8);
            byteArrayOutputStream3.write(b16);
            byte b17 = (byte) i12;
            byteArrayOutputStream3.write(b17);
            try {
                byteArrayOutputStream3.write(c3847b.getEncoded());
                byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                byteArrayOutputStream4.write(b14);
                byteArrayOutputStream4.write(b15);
                byteArrayOutputStream4.write(b16);
                byteArrayOutputStream4.write(b17);
                try {
                    byteArrayOutputStream4.write(c3847b.m11230b().f20384c.m11240b());
                    return new C12918q(new C4469b(InterfaceC12916o.f47730N1), new C8805x0(byteArray2), abstractC8804x, byteArrayOutputStream4.toByteArray());
                } catch (Exception e12) {
                    throw new RuntimeException(e12.getMessage(), e12);
                }
            } catch (Exception e13) {
                throw new RuntimeException(e13.getMessage(), e13);
            }
        }
        if (abstractC1333b instanceof C12993c) {
            C12993c c12993c = (C12993c) abstractC1333b;
            C4469b c4469b2 = new C4469b((C8783q) AbstractC10023f.f41022o.get((C12992b) c12993c.f48004b));
            C8805x0 c8805x0 = new C8805x0(c12993c.getEncoded());
            C1383r1 c1383r1 = c12993c.f48046d;
            return new C12918q(c4469b2, c8805x0, abstractC8804x, AbstractC1064d.m2652m(c1383r1.f5638b, c1383r1.f5639c));
        }
        if (abstractC1333b instanceof C8117b) {
            C8117b c8117b = (C8117b) abstractC1333b;
            C4469b c4469b3 = new C4469b((C8783q) AbstractC10023f.f40982K.get((C8116a) c8117b.f220b));
            C1383r1 c1383r2 = c8117b.f34364c;
            byte[] bArr2 = c1383r2.f5638b;
            byte[] bArr3 = c1383r2.f5639c;
            C1383r1 c1383r3 = c8117b.f34365d;
            return new C12918q(c4469b3, AbstractC1064d.m2655p(new byte[][]{bArr2, bArr3, c1383r3.f5638b, c1383r3.f5639c}), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C11615b) {
            C11615b c11615b = (C11615b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f41010g.get((C11614a) c11615b.f220b)), new C8805x0(AbstractC1064d.m2647h(c11615b.f44994c)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C10656c) {
            C10656c c10656c = (C10656c) abstractC1333b;
            C10655b c10655b = (C10655b) c10656c.f220b;
            byte[] bArr4 = c10656c.f42558c;
            C4469b c4469b4 = new C4469b((C8783q) AbstractC10023f.f41020m.get(c10655b));
            C9392b c9392b = new C9392b(c10656c.m19994a());
            byte[] bArrM2659t = AbstractC1064d.m2659t(0, 32, bArr4);
            byte[] bArrM2659t2 = AbstractC1064d.m2659t(32, 40, bArr4);
            byte[] bArrM2659t3 = AbstractC1064d.m2659t(40, (c10655b.f42556b * 2) + 40, bArr4);
            byte[] bArrM2659t4 = AbstractC1064d.m2659t((c10655b.f42556b * 2) + 40, bArr4.length - 32, bArr4);
            byte[] bArrM2659t5 = AbstractC1064d.m2659t(bArr4.length - 32, bArr4.length, bArr4);
            C9391a c9391a = new C9391a();
            c9391a.f38699a = 0;
            c9391a.f38700b = AbstractC1064d.m2647h(bArrM2659t);
            c9391a.f38701c = AbstractC1064d.m2647h(bArrM2659t2);
            c9391a.f38702d = AbstractC1064d.m2647h(bArrM2659t3);
            c9391a.f38703e = AbstractC1064d.m2647h(bArrM2659t4);
            c9391a.f38704f = AbstractC1064d.m2647h(bArrM2659t5);
            c9391a.f38705s = c9392b;
            return new C12918q(c4469b4, c9391a, abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C10680u) {
            C10680u c10680u = (C10680u) abstractC1333b;
            C10678s c10678s = c10680u.f42654c;
            int i13 = c10678s.f42637b;
            C10664e c10664e = c10678s.f42636a;
            if ((c10664e != null ? c10664e.f42584a : 0) != 0) {
                return new C12918q(new C4469b(InterfaceC10888a.f43400f), new C8805x0(AbstractC1064d.m2652m(AbstractC1064d.m2617E(c10664e != null ? c10664e.f42584a : 0), c10680u.getEncoded())), abstractC8804x, (byte[]) null);
            }
            C4469b c4469b5 = new C4469b(InterfaceC9395e.f38715c, new C9399i(i13, AbstractC10023f.m19298g(c10680u.f36843b)));
            byte[] encoded = c10680u.getEncoded();
            int i14 = c10678s.f42642g;
            int iM22009a = (int) AbstractC12503la.m22009a(4, encoded);
            if (!AbstractC12503la.m22015g(i13, iM22009a)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            byte[] bArrM22014f = AbstractC12503la.m22014f(4, i14, encoded);
            int i15 = 4 + i14;
            byte[] bArrM22014f2 = AbstractC12503la.m22014f(i15, i14, encoded);
            int i16 = i15 + i14;
            byte[] bArrM22014f3 = AbstractC12503la.m22014f(i16, i14, encoded);
            int i17 = i16 + i14;
            byte[] bArrM22014f4 = AbstractC12503la.m22014f(i17, i14, encoded);
            int i18 = i17 + i14;
            byte[] bArrM22014f5 = AbstractC12503la.m22014f(i18, encoded.length - i18, encoded);
            try {
                int i19 = ((C10660a) AbstractC12503la.m22013e(bArrM22014f5, C10660a.class)).f42564M;
                return new C12918q(c4469b5, i19 != (1 << i13) - 1 ? new C9402l(iM22009a, bArrM22014f, bArrM22014f2, bArrM22014f3, bArrM22014f4, bArrM22014f5, i19) : new C9402l(iM22009a, bArrM22014f, bArrM22014f2, bArrM22014f3, bArrM22014f4, bArrM22014f5), abstractC8804x, (byte[]) null);
            } catch (ClassNotFoundException e14) {
                throw AbstractC1064d.m2620H(e14, "cannot parse BDS: " + e14.getMessage());
            }
        }
        if (abstractC1333b instanceof C10675p) {
            C10675p c10675p = (C10675p) abstractC1333b;
            C10673n c10673n = c10675p.f42624c;
            int i21 = c10673n.f42610c;
            C10663d c10663d = c10673n.f42608a;
            if ((c10663d != null ? c10663d.f42581a : 0) != 0) {
                return new C12918q(new C4469b(InterfaceC10888a.f43401g), new C8805x0(AbstractC1064d.m2652m(AbstractC1064d.m2617E(c10663d != null ? c10663d.f42581a : 0), c10675p.getEncoded())), abstractC8804x, (byte[]) null);
            }
            C4469b c4469b6 = new C4469b(InterfaceC9395e.f38716d, new C9400j(i21, c10673n.f42611d, AbstractC10023f.m19298g(c10675p.f36843b)));
            byte[] encoded2 = c10675p.getEncoded();
            int i22 = c10673n.f42609b.f42642g;
            int i23 = (i21 + 7) / 8;
            long jM22009a = (int) AbstractC12503la.m22009a(i23, encoded2);
            if (!AbstractC12503la.m22015g(i21, jM22009a)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            byte[] bArrM22014f6 = AbstractC12503la.m22014f(i23, i22, encoded2);
            int i24 = i23 + i22;
            byte[] bArrM22014f7 = AbstractC12503la.m22014f(i24, i22, encoded2);
            int i25 = i24 + i22;
            byte[] bArrM22014f8 = AbstractC12503la.m22014f(i25, i22, encoded2);
            int i26 = i25 + i22;
            byte[] bArrM22014f9 = AbstractC12503la.m22014f(i26, i22, encoded2);
            int i27 = i26 + i22;
            byte[] bArrM22014f10 = AbstractC12503la.m22014f(i27, encoded2.length - i27, encoded2);
            try {
                long j11 = ((C10661b) AbstractC12503la.m22013e(bArrM22014f10, C10661b.class)).f42573b;
                return new C12918q(c4469b6, j11 != (1 << i21) - 1 ? new C9401k(jM22009a, bArrM22014f6, bArrM22014f7, bArrM22014f8, bArrM22014f9, bArrM22014f10, j11) : new C9401k(jM22009a, bArrM22014f6, bArrM22014f7, bArrM22014f8, bArrM22014f9, bArrM22014f10), abstractC8804x, (byte[]) null);
            } catch (ClassNotFoundException e15) {
                throw AbstractC1064d.m2620H(e15, "cannot parse BDSStateMap: " + e15.getMessage());
            }
        }
        if (abstractC1333b instanceof C12981b) {
            C12981b c12981b = (C12981b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f41014i.get((C12980a) c12981b.f48004b)), new C8805x0(AbstractC1064d.m2647h(c12981b.f47991c)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C7468b) {
            C7468b c7468b = (C7468b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f41018k.get((C7467a) c7468b.f220b)), new C8805x0(AbstractC1064d.m2647h(c7468b.f31266c)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C6037b) {
            C6037b c6037b = (C6037b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f41024q.get((C6036a) c6037b.f220b)), new C8805x0(AbstractC1064d.m2647h(c6037b.f26980c)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C12261c) {
            C12261c c12261c = (C12261c) abstractC1333b;
            C4469b c4469b7 = new C4469b((C8783q) AbstractC10023f.f41026s.get((C12260b) c12261c.f220b));
            C9394d c9394d = new C9394d(c12261c.m21794a());
            byte[] bArrM2647h = AbstractC1064d.m2647h(c12261c.f46480d);
            byte[] bArrM2647h2 = AbstractC1064d.m2647h(c12261c.f46481e);
            byte[] bArrM2647h3 = AbstractC1064d.m2647h(c12261c.f46482f);
            C9393c c9393c = new C9393c();
            c9393c.f38707a = 0;
            c9393c.f38708b = bArrM2647h;
            c9393c.f38709c = bArrM2647h2;
            c9393c.f38710d = bArrM2647h3;
            c9393c.f38711e = c9394d;
            return new C12918q(c4469b7, c9393c, abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C5045c) {
            C5045c c5045c = (C5045c) abstractC1333b;
            byte[] bArr5 = c5045c.f23766H;
            C4469b c4469b8 = new C4469b((C8783q) AbstractC10023f.f40978G.get((C5044b) c5045c.f220b));
            int i28 = c5045c.f23767L;
            if (i28 == 1) {
                return new C12918q(c4469b8, new C8746d1(2, 128, 0, new C8805x0(AbstractC1064d.m2647h(bArr5))), abstractC8804x, (byte[]) null);
            }
            if (i28 == 2) {
                return new C12918q(c4469b8, new C8805x0(c5045c.getEncoded()), abstractC8804x, (byte[]) null);
            }
            C8737a1 c8737a1 = new C8737a1(new C8805x0(AbstractC1064d.m2647h(bArr5)), new C8805x0(c5045c.getEncoded()));
            c8737a1.f36616c = -1;
            return new C12918q(c4469b8, c8737a1, abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C6562b) {
            C6562b c6562b = (C6562b) abstractC1333b;
            C8756h c8756h = new C8756h();
            c8756h.m17969a(new C8805x0(AbstractC1064d.m2647h(c6562b.f28726c)));
            c8756h.m17969a(new C8805x0(AbstractC1064d.m2647h(c6562b.f28727d)));
            c8756h.m17969a(new C8805x0(AbstractC1064d.m2647h(c6562b.f28728e)));
            c8756h.m17969a(new C8805x0(AbstractC1064d.m2647h(c6562b.f28729f)));
            C4469b c4469b9 = new C4469b((C8783q) AbstractC10023f.f41028u.get((C6561a) c6562b.f220b));
            C8737a1 c8737a2 = new C8737a1(c8756h);
            c8737a2.f36616c = -1;
            return new C12918q(c4469b9, c8737a2, abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C6565e) {
            C6565e c6565e = (C6565e) abstractC1333b;
            C8756h c8756h2 = new C8756h();
            c8756h2.m17969a(new C8805x0(AbstractC1064d.m2647h(c6565e.f28739c)));
            c8756h2.m17969a(new C8805x0(AbstractC1064d.m2647h(c6565e.f28740d)));
            c8756h2.m17969a(new C8805x0(AbstractC1064d.m2647h(c6565e.f28741e)));
            c8756h2.m17969a(new C8805x0(AbstractC1064d.m2647h(c6565e.f28742f)));
            c8756h2.m17969a(new C8805x0(AbstractC1064d.m2647h(c6565e.f28743s)));
            C4469b c4469b10 = new C4469b((C8783q) AbstractC10023f.f41030w.get((C6564d) c6565e.f220b));
            C8737a1 c8737a3 = new C8737a1(c8756h2);
            c8737a3.f36616c = -1;
            return new C12918q(c4469b10, c8737a3, abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C4558b) {
            C4558b c4558b = (C4558b) abstractC1333b;
            byte[] bArr6 = c4558b.f22445M;
            C4469b c4469b11 = new C4469b((C8783q) AbstractC10023f.f40980I.get((C4557a) c4558b.f220b));
            int i29 = c4558b.f22446Q;
            if (i29 == 1) {
                return new C12918q(c4469b11, new C8746d1(2, 128, 0, new C8805x0(AbstractC1064d.m2647h(bArr6))), abstractC8804x, (byte[]) null);
            }
            if (i29 == 2) {
                return new C12918q(c4469b11, new C8805x0(c4558b.getEncoded()), abstractC8804x, (byte[]) null);
            }
            C8737a1 c8737a4 = new C8737a1(new C8805x0(AbstractC1064d.m2647h(bArr6)), new C8805x0(c4558b.getEncoded()));
            c8737a4.f36616c = -1;
            return new C12918q(c4469b11, c8737a4, abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C10925b) {
            C10925b c10925b = (C10925b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f41032y.get((C10924a) c10925b.f220b)), new C8805x0(AbstractC1064d.m2655p(new byte[][]{c10925b.f43542c, c10925b.f43543d, c10925b.f43544e, c10925b.f43545f, c10925b.f43546s, c10925b.f43540H})), abstractC8804x, AbstractC1064d.m2652m(AbstractC1064d.m2647h(c10925b.f43542c), AbstractC1064d.m2647h(c10925b.f43541L)));
        }
        if (abstractC1333b instanceof C10931b) {
            C10931b c10931b = (C10931b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f40972A.get((C10930a) c10931b.f220b)), new C8805x0(AbstractC1064d.m2653n(c10931b.f43558c, c10931b.f43559d, c10931b.f43560e)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C1528b) {
            C1528b c1528b = (C1528b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f40974C.get((C1527a) c1528b.f220b)), new C8805x0(AbstractC1064d.m2647h(c1528b.f6229c)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C12272d) {
            C12272d c12272d = (C12272d) abstractC1333b;
            C12271c c12271c = (C12271c) c12272d.f220b;
            C4469b c4469b12 = new C4469b((C8783q) AbstractC10023f.f40976E.get(c12271c));
            byte[] bArr7 = c12272d.f46518c;
            byte[] bArr8 = c12272d.f46514V1;
            EnumC12274f enumC12274f = c12271c.f46509s;
            EnumC12274f enumC12274f2 = EnumC12274f.COMPRESSED;
            return new C12918q(c4469b12, new C8805x0(enumC12274f == enumC12274f2 ? AbstractC1064d.m2652m(bArr8, bArr7) : AbstractC1064d.m2652m(enumC12274f == enumC12274f2 ? AbstractC1064d.m2652m(bArr8, bArr7) : AbstractC1064d.m2652m(AbstractC1064d.m2652m(AbstractC1064d.m2652m(AbstractC1064d.m2652m(AbstractC1064d.m2652m(AbstractC1064d.m2652m(AbstractC1064d.m2652m(AbstractC1064d.m2652m(AbstractC1064d.m2652m(AbstractC1064d.m2652m(AbstractC1064d.m2652m(bArr7, AbstractC12668ud.m22187e(c12272d.f46519d)), AbstractC12668ud.m22187e(c12272d.f46520e)), AbstractC12668ud.m22187e(c12272d.f46523s)), AbstractC12668ud.m22187e(c12272d.f46521f)), AbstractC12668ud.m22188f(c12272d.f46510H, true)), AbstractC12668ud.m22188f(c12272d.f46511L, false)), AbstractC12668ud.m22188f(c12272d.f46512M, true)), AbstractC12668ud.m22188f(c12272d.f46513Q, false)), AbstractC12668ud.m22188f(c12272d.f46515X, false)), AbstractC12668ud.m22188f(c12272d.f46516Y, true)), AbstractC12668ud.m22188f(c12272d.f46517Z, false)), c12272d.f46522h2)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C4173b) {
            C4173b c4173b = (C4173b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f40984M.get((C4172a) c4173b.f220b)), new C8805x0(AbstractC1064d.m2647h(c4173b.f21269c)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C8504b) {
            C8504b c8504b = (C8504b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f40986O.get(c8504b.f36066c)), new C8805x0(AbstractC1064d.m2647h(c8504b.f36065b)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C6322b) {
            C6322b c6322b = (C6322b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f40988Q.get((C6321a) c6322b.f220b)), new C8805x0(AbstractC1064d.m2647h(c6322b.f27942c)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C10015b) {
            C10015b c10015b = (C10015b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f40990S.get((C10014a) c10015b.f220b)), new C8805x0(AbstractC1064d.m2647h(c10015b.f40963c)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C11604b) {
            C11604b c11604b = (C11604b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f40992U.get(c11604b.f44951b)), new C8805x0(AbstractC1064d.m2647h(c11604b.f44952c)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C7147b) {
            C7147b c7147b = (C7147b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f40994W.get((C7146a) c7147b.f220b)), new C8805x0(AbstractC1064d.m2647h(c7147b.f30427c)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C9406b) {
            C9406b c9406b = (C9406b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f40996Y.get(c9406b.f38759c)), new C8805x0(AbstractC1064d.m2647h(c9406b.f38758b)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C0086c) {
            C0086c c0086c = (C0086c) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f40999a0.get((C0085b) c0086c.f220b)), new C8805x0(AbstractC1064d.m2647h(c0086c.f230c)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C0991b) {
            C0991b c0991b = (C0991b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f41003c0.get((C0990a) c0991b.f220b)), new C8805x0(AbstractC1064d.m2647h(c0991b.f4130c)), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C5307b) {
            C5307b c5307b = (C5307b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f41011g0.get((C5306a) c5307b.f220b)), AbstractC1064d.m2647h(c5307b.f24615c), abstractC8804x, (byte[]) null);
        }
        if (abstractC1333b instanceof C9713b) {
            C9713b c9713b = (C9713b) abstractC1333b;
            return new C12918q(new C4469b((C8783q) AbstractC10023f.f41015i0.get((C9712a) c9713b.f220b)), AbstractC1064d.m2647h(c9713b.f40098c), abstractC8804x, (byte[]) null);
        }
        if (!(abstractC1333b instanceof C7792b)) {
            throw new IOException("key parameters not recognized");
        }
        C7792b c7792b = (C7792b) abstractC1333b;
        return new C12918q(new C4469b((C8783q) AbstractC10023f.f41007e0.get(c7792b.f32579b)), c7792b.getEncoded(), abstractC8804x, (byte[]) null);
    }
}
