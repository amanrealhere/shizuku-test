package p578y9;

import a30.C0085b;
import a30.C0086c;
import b30.C0990a;
import b30.C0991b;
import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c30.C1527a;
import c30.C1528b;
import d30.C3847b;
import d30.C3848c;
import e30.C4172a;
import e30.C4173b;
import f00.C4469b;
import f30.C4557a;
import f30.C4558b;
import f30.C4559c;
import g30.C5044b;
import g30.C5045c;
import g30.C5046d;
import h30.C5306a;
import h30.C5307b;
import i30.C5625a;
import j30.C6036a;
import j30.C6037b;
import java.io.IOException;
import java.util.HashMap;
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
import o30.C7791a;
import o30.C7792b;
import p004a3.AbstractC0073a;
import p30.C8116a;
import p30.C8117b;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;
import p514vz.InterfaceC10888a;
import p536wz.InterfaceC11575d;
import p599yz.C12918q;
import p599yz.InterfaceC12916o;
import q00.AbstractC8471a;
import q30.C8503a;
import q30.C8504b;
import r30.C8836b;
import s20.C9391a;
import s20.C9392b;
import s20.C9393c;
import s20.C9396f;
import s20.C9397g;
import s20.C9398h;
import s20.C9399i;
import s20.C9400j;
import s20.C9401k;
import s20.C9402l;
import s20.InterfaceC9395e;
import s30.C9405a;
import s30.C9406b;
import sz.InterfaceC9589a;
import t30.C9712a;
import t30.C9713b;
import u20.C10014a;
import u20.C10015b;
import u30.AbstractC10023f;
import u30.C10018a;
import v20.C10655b;
import v20.C10656c;
import v30.C10660a;
import v30.C10661b;
import v30.C10673n;
import v30.C10674o;
import v30.C10675p;
import v30.C10678s;
import v30.C10679t;
import v30.C10680u;
import w20.C10924a;
import w20.C10925b;
import w40.C10930a;
import w40.C10931b;
import x20.C11603a;
import x20.C11604b;
import x40.C11614a;
import x40.C11615b;
import y20.C12260b;
import y20.C12261c;
import y40.C12271c;
import y40.C12272d;
import z20.C12980a;
import z20.C12981b;
import z40.C12992b;
import z40.C12993c;

/* JADX INFO: renamed from: y9.o0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12547o0 {
    /* JADX INFO: renamed from: a */
    public static AbstractC1333b m22078a(C12918q c12918q) throws IOException {
        C5046d c5046d;
        AbstractC8786r abstractC8786rM19295d;
        AbstractC8786r abstractC8786rM19295d2;
        if (c12918q == null) {
            throw new IllegalArgumentException("keyInfo array null");
        }
        AbstractC8741c abstractC8741c = c12918q.f47793e;
        C4469b c4469b = c12918q.f47790b;
        C8783q c8783q = c4469b.f21996a;
        InterfaceC8753g interfaceC8753g = c4469b.f21997b;
        if (c8783q.m18033x(InterfaceC9395e.f38713a)) {
            return new C8836b(AbstractC10023f.m19297f(C9396f.m18533q(interfaceC8753g)), AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (c8783q.m18033x(InterfaceC9395e.f38714b)) {
            byte[] bArr = AbstractC8786r.m18027B(c12918q.m22411s()).f36714a;
            int length = bArr.length / 2;
            short[] sArr = new short[length];
            for (int i11 = 0; i11 != length; i11++) {
                sArr[i11] = AbstractC1064d.m2627O(i11 * 2, bArr);
            }
            return new C5625a(sArr);
        }
        if (c8783q.m18033x(InterfaceC12916o.f47730N1)) {
            AbstractC8786r abstractC8786rM18027B = (C8805x0) c12918q.m22410r();
            byte[] bArr2 = abstractC8786rM18027B.f36714a;
            if (bArr2.length != 64 && (abstractC8786rM19295d2 = AbstractC10023f.m19295d(bArr2)) != null) {
                abstractC8786rM18027B = AbstractC8786r.m18027B(abstractC8786rM19295d2);
            }
            byte[] bArr3 = abstractC8786rM18027B.f36714a;
            if (abstractC8741c == null) {
                return C3847b.m11229a(AbstractC1064d.m2659t(4, bArr3.length, bArr3));
            }
            byte[] bArrM17955E = abstractC8741c.m17955E();
            C3847b c3847bM11229a = C3847b.m11229a(AbstractC1064d.m2659t(4, bArr3.length, bArr3));
            C3848c.m11231a(bArrM17955E);
            c3847bM11229a.getClass();
            return c3847bM11229a;
        }
        C9398h c9398h = null;
        C9391a c9391a = null;
        C5046d c5046d2 = null;
        if (c8783q.m18021I(InterfaceC9589a.f39531j) || c8783q.m18021I(InterfaceC9589a.f39435U)) {
            C12992b c12992b = (C12992b) AbstractC10023f.f41023p.get(c8783q);
            AbstractC8792t abstractC8792tM22411s = c12918q.m22411s();
            if (!(abstractC8792tM22411s instanceof AbstractC8801w)) {
                return new C12993c(c12992b, AbstractC8786r.m18027B(abstractC8792tM22411s).f36714a);
            }
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8792tM22411s);
            C9397g c9397g = new C9397g();
            int iM18002H = C8768l.m17994B(abstractC8801wM18046D.mo18042F(0)).m18002H();
            c9397g.f38719a = iM18002H;
            if (iM18002H != 0) {
                throw new IllegalArgumentException("unrecognized version");
            }
            c9397g.f38720b = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(1)).f36714a);
            c9397g.f38721c = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(2)).f36714a);
            if (abstractC8801wM18046D.size() == 4) {
                InterfaceC8753g interfaceC8753gMo18042F = abstractC8801wM18046D.mo18042F(3);
                if (interfaceC8753gMo18042F instanceof C9398h) {
                    c9398h = (C9398h) interfaceC8753gMo18042F;
                } else if (interfaceC8753gMo18042F != null) {
                    AbstractC8801w abstractC8801wM18046D2 = AbstractC8801w.m18046D(interfaceC8753gMo18042F);
                    c9398h = new C9398h();
                    c9398h.f38723a = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D2.mo18042F(0)).f36714a);
                    c9398h.f38724b = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D2.mo18042F(1)).f36714a);
                }
                c9397g.f38722d = c9398h;
            }
            C9398h c9398h2 = c9397g.f38722d;
            return new C12993c(c12992b, AbstractC1064d.m2647h(c9397g.f38720b), AbstractC1064d.m2647h(c9397g.f38721c), AbstractC1064d.m2647h(c9398h2.f38723a), AbstractC1064d.m2647h(c9398h2.f38724b));
        }
        HashMap map = AbstractC10023f.f40983L;
        if (map.containsKey(c8783q)) {
            C8116a c8116a = (C8116a) map.get(c8783q);
            AbstractC8786r abstractC8786rM22410r = c12918q.m22410r();
            int iM12096b = c8116a.f34363a.m12096b() * 4;
            AbstractC8786r abstractC8786rM18027B2 = (C8805x0) abstractC8786rM22410r;
            byte[] bArr4 = abstractC8786rM18027B2.f36714a;
            if (bArr4.length != iM12096b && (abstractC8786rM19295d = AbstractC10023f.m19295d(bArr4)) != null) {
                abstractC8786rM18027B2 = AbstractC8786r.m18027B(abstractC8786rM19295d);
            }
            return new C8117b(c8116a, abstractC8786rM18027B2.f36714a);
        }
        if (c8783q.m18021I(InterfaceC9589a.f39520h0)) {
            return new C11615b((C11614a) AbstractC10023f.f41012h.get(c8783q), AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (c8783q.m18021I(InterfaceC9589a.f39394N0)) {
            AbstractC8792t abstractC8792tM22411s2 = c12918q.m22411s();
            if (abstractC8792tM22411s2 != null) {
                AbstractC8801w abstractC8801wM18046D3 = AbstractC8801w.m18046D(abstractC8792tM22411s2);
                c9391a = new C9391a();
                int iM18002H2 = C8768l.m17994B(abstractC8801wM18046D3.mo18042F(0)).m18002H();
                c9391a.f38699a = iM18002H2;
                if (iM18002H2 != 0) {
                    throw new IllegalArgumentException("unrecognized version");
                }
                c9391a.f38700b = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D3.mo18042F(1)).f36714a);
                c9391a.f38701c = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D3.mo18042F(2)).f36714a);
                c9391a.f38702d = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D3.mo18042F(3)).f36714a);
                c9391a.f38703e = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D3.mo18042F(4)).f36714a);
                c9391a.f38704f = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D3.mo18042F(5)).f36714a);
                if (abstractC8801wM18046D3.size() == 7) {
                    c9391a.f38705s = C9392b.m18531q(abstractC8801wM18046D3.mo18042F(6));
                }
            }
            return new C10656c((C10655b) AbstractC10023f.f41021n.get(c8783q), AbstractC1064d.m2647h(c9391a.f38700b), AbstractC1064d.m2647h(c9391a.f38701c), AbstractC1064d.m2647h(c9391a.f38702d), AbstractC1064d.m2647h(c9391a.f38703e), AbstractC1064d.m2647h(c9391a.f38704f));
        }
        if (c8783q.m18021I(InterfaceC9589a.f39460Y0)) {
            byte[] bArr5 = AbstractC8786r.m18027B(c12918q.m22411s()).f36714a;
            C12980a c12980a = (C12980a) AbstractC10023f.f41016j.get(c8783q);
            C12981b c12981b = new C12981b(c12980a, true);
            if (bArr5.length != c12980a.f47990a.f232a) {
                throw new IllegalArgumentException("'privateKey' has invalid length");
            }
            c12981b.f47991c = AbstractC1064d.m2647h(bArr5);
            return c12981b;
        }
        if (c8783q.m18021I(InterfaceC9589a.f39508f1)) {
            byte[] bArr6 = AbstractC8786r.m18027B(c12918q.m22411s()).f36714a;
            C7467a c7467a = (C7467a) AbstractC10023f.f41019l.get(c8783q);
            C7468b c7468b = new C7468b(c7467a, true);
            if (bArr6.length != c7467a.f31265a.f1922c) {
                throw new IllegalArgumentException("'privateKey' has invalid length");
            }
            c7468b.f31266c = AbstractC1064d.m2647h(bArr6);
            return c7468b;
        }
        if (c8783q.m18021I(InterfaceC9589a.f39623y1)) {
            return new C6037b((C6036a) AbstractC10023f.f41025r.get(c8783q), AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (c8783q.m18033x(InterfaceC11575d.f44740R0) || c8783q.m18033x(InterfaceC11575d.f44742S0) || c8783q.m18033x(InterfaceC11575d.f44744T0)) {
            C8805x0 c8805x0 = (C8805x0) c12918q.m22410r();
            byte[] bArr7 = c8805x0.f36714a;
            Object objM18046D = c8805x0;
            if (bArr7.length != 64) {
                AbstractC8792t abstractC8792tM19294c = AbstractC10023f.m19294c(bArr7);
                if (abstractC8792tM19294c instanceof AbstractC8786r) {
                    objM18046D = AbstractC8786r.m18027B(abstractC8792tM19294c);
                } else {
                    objM18046D = c8805x0;
                    if (abstractC8792tM19294c instanceof AbstractC8801w) {
                        objM18046D = AbstractC8801w.m18046D(abstractC8792tM19294c);
                    }
                }
            }
            C5044b c5044b = (C5044b) AbstractC10023f.f40979H.get(c8783q);
            if (abstractC8741c != null) {
                try {
                    AbstractC8792t abstractC8792tM18030y = AbstractC8792t.m18030y(abstractC8741c.m17955E());
                    if (abstractC8792tM18030y instanceof AbstractC8801w) {
                        AbstractC8801w abstractC8801wM18046D4 = AbstractC8801w.m18046D(abstractC8792tM18030y);
                        c5046d = new C5046d(c5044b, AbstractC8786r.m18027B(abstractC8801wM18046D4.mo18042F(0)).f36714a, AbstractC8786r.m18027B(abstractC8801wM18046D4.mo18042F(1)).f36714a);
                    } else {
                        c5046d = new C5046d(c5044b, AbstractC8786r.m18027B(abstractC8792tM18030y).f36714a);
                    }
                    c5046d2 = c5046d;
                } catch (Exception unused) {
                    c5046d2 = new C5046d(c5044b, abstractC8741c.m17955E());
                }
            }
            if (objM18046D instanceof AbstractC8786r) {
                return new C5045c(c5044b, ((AbstractC8786r) objM18046D).f36714a, c5046d2);
            }
            if (!(objM18046D instanceof AbstractC8801w)) {
                throw new IllegalArgumentException(AbstractC0073a.m167s(new StringBuilder("invalid "), c5044b.f23764a, " private key"));
            }
            AbstractC8801w abstractC8801w = (AbstractC8801w) objM18046D;
            byte[] bArr8 = AbstractC8786r.m18027B(abstractC8801w.mo18042F(0)).f36714a;
            byte[] bArr9 = AbstractC8786r.m18027B(abstractC8801w.mo18042F(1)).f36714a;
            C5045c c5045c = new C5045c(c5044b, bArr8, c5046d2);
            if (AbstractC1064d.m2657r(c5045c.getEncoded(), bArr9)) {
                return c5045c;
            }
            throw new IllegalArgumentException(AbstractC0073a.m167s(new StringBuilder("inconsistent "), c5044b.f23764a, " private key"));
        }
        if (c8783q.m18021I(InterfaceC9589a.f39365I1)) {
            AbstractC8801w abstractC8801wM18046D5 = AbstractC8801w.m18046D(c12918q.m22411s());
            return new C6562b((C6561a) AbstractC10023f.f41029v.get(c8783q), AbstractC8786r.m18027B(abstractC8801wM18046D5.mo18042F(0)).f36714a, AbstractC8786r.m18027B(abstractC8801wM18046D5.mo18042F(1)).f36714a, AbstractC8786r.m18027B(abstractC8801wM18046D5.mo18042F(2)).f36714a, AbstractC8786r.m18027B(abstractC8801wM18046D5.mo18042F(3)).f36714a);
        }
        if (c8783q.m18021I(InterfaceC9589a.f39407P1)) {
            AbstractC8801w abstractC8801wM18046D6 = AbstractC8801w.m18046D(c12918q.m22411s());
            return new C6565e((C6564d) AbstractC10023f.f41031x.get(c8783q), AbstractC8786r.m18027B(abstractC8801wM18046D6.mo18042F(0)).f36714a, AbstractC8786r.m18027B(abstractC8801wM18046D6.mo18042F(1)).f36714a, AbstractC8786r.m18027B(abstractC8801wM18046D6.mo18042F(2)).f36714a, AbstractC8786r.m18027B(abstractC8801wM18046D6.mo18042F(3)).f36714a, AbstractC8786r.m18027B(abstractC8801wM18046D6.mo18042F(4)).f36714a);
        }
        HashMap map2 = AbstractC10023f.f40981J;
        if (map2.containsKey(c8783q)) {
            C8805x0 c8805x1 = (C8805x0) c12918q.m22410r();
            byte[] bArr10 = c8805x1.f36714a;
            Object objM18046D2 = c8805x1;
            if (bArr10.length != 32) {
                AbstractC8792t abstractC8792tM19294c2 = AbstractC10023f.m19294c(bArr10);
                if (abstractC8792tM19294c2 instanceof AbstractC8786r) {
                    objM18046D2 = AbstractC8786r.m18027B(abstractC8792tM19294c2);
                } else {
                    objM18046D2 = c8805x1;
                    if (abstractC8792tM19294c2 instanceof AbstractC8801w) {
                        objM18046D2 = AbstractC8801w.m18046D(abstractC8792tM19294c2);
                    }
                }
            }
            C4557a c4557a = (C4557a) map2.get(c8783q);
            C4559c c4559cM19286b = abstractC8741c != null ? C10018a.m19286b(c4557a, abstractC8741c) : null;
            if (objM18046D2 instanceof AbstractC8786r) {
                return new C4558b(c4557a, ((AbstractC8786r) objM18046D2).f36714a, c4559cM19286b);
            }
            if (!(objM18046D2 instanceof AbstractC8801w)) {
                throw new IllegalArgumentException(AbstractC0073a.m167s(new StringBuilder("invalid "), c4557a.f22442b, " private key"));
            }
            AbstractC8801w abstractC8801w2 = (AbstractC8801w) objM18046D2;
            byte[] bArr11 = AbstractC8786r.m18027B(abstractC8801w2.mo18042F(0)).f36714a;
            byte[] bArr12 = AbstractC8786r.m18027B(abstractC8801w2.mo18042F(1)).f36714a;
            C4558b c4558b = new C4558b(c4557a, bArr11, c4559cM19286b);
            if (AbstractC1064d.m2657r(c4558b.getEncoded(), bArr12)) {
                return c4558b;
            }
            throw new IllegalArgumentException(AbstractC0073a.m167s(new StringBuilder("inconsistent "), c4557a.f22442b, " private key"));
        }
        if (c8783q.m18033x(InterfaceC9589a.f39322B0) || c8783q.m18033x(InterfaceC9589a.f39328C0) || c8783q.m18033x(InterfaceC9589a.f39334D0)) {
            AbstractC8792t abstractC8792tM22411s3 = c12918q.m22411s();
            C10924a c10924a = (C10924a) AbstractC10023f.f41033z.get(c8783q);
            if (!(abstractC8792tM22411s3 instanceof AbstractC8801w)) {
                if (!(abstractC8792tM22411s3 instanceof C8805x0)) {
                    throw new IOException("not supported");
                }
                byte[] bArr13 = AbstractC8786r.m18027B(abstractC8792tM22411s3).f36714a;
                return abstractC8741c != null ? new C10925b(c10924a, bArr13, C10018a.m19287c(c10924a, abstractC8741c)) : new C10925b(c10924a, bArr13, null);
            }
            AbstractC8801w abstractC8801wM18046D7 = AbstractC8801w.m18046D(abstractC8792tM22411s3);
            int iM18002H3 = C8768l.m17994B(abstractC8801wM18046D7.mo18042F(0)).m18002H();
            if (iM18002H3 == 0) {
                return abstractC8741c != null ? new C10925b(c10924a, AbstractC8741c.m17953D(abstractC8801wM18046D7.mo18042F(1)).m17955E(), AbstractC8741c.m17953D(abstractC8801wM18046D7.mo18042F(2)).m17955E(), AbstractC8741c.m17953D(abstractC8801wM18046D7.mo18042F(3)).m17955E(), AbstractC8741c.m17953D(abstractC8801wM18046D7.mo18042F(4)).m17955E(), AbstractC8741c.m17953D(abstractC8801wM18046D7.mo18042F(5)).m17955E(), AbstractC8741c.m17953D(abstractC8801wM18046D7.mo18042F(6)).m17955E(), AbstractC1064d.m2647h(C10018a.m19287c(c10924a, abstractC8741c).f43548d)) : new C10925b(c10924a, AbstractC8741c.m17953D(abstractC8801wM18046D7.mo18042F(1)).m17955E(), AbstractC8741c.m17953D(abstractC8801wM18046D7.mo18042F(2)).m17955E(), AbstractC8741c.m17953D(abstractC8801wM18046D7.mo18042F(3)).m17955E(), AbstractC8741c.m17953D(abstractC8801wM18046D7.mo18042F(4)).m17955E(), AbstractC8741c.m17953D(abstractC8801wM18046D7.mo18042F(5)).m17955E(), AbstractC8741c.m17953D(abstractC8801wM18046D7.mo18042F(6)).m17955E(), null);
            }
            throw new IOException(AbstractC8471a.m17545f(iM18002H3, "unknown private key version: "));
        }
        if (c8783q.m18033x(InterfaceC9589a.f39622y0) || c8783q.m18033x(InterfaceC9589a.f39628z0)) {
            C9393c c9393cM18532q = C9393c.m18532q(c12918q.m22411s());
            return new C12261c((C12260b) AbstractC10023f.f41027t.get(c8783q), AbstractC1064d.m2647h(c9393cM18532q.f38708b), AbstractC1064d.m2647h(c9393cM18532q.f38709c), AbstractC1064d.m2647h(c9393cM18532q.f38710d), c9393cM18532q.f38711e.f38712a);
        }
        if (c8783q.m18033x(InterfaceC9589a.f39610w0) || c8783q.m18033x(InterfaceC9589a.f39616x0)) {
            C9393c c9393cM18532q2 = C9393c.m18532q(c12918q.m22411s());
            return new C12261c((C12260b) AbstractC10023f.f41027t.get(c8783q), AbstractC1064d.m2647h(c9393cM18532q2.f38708b), AbstractC1064d.m2647h(c9393cM18532q2.f38709c), AbstractC1064d.m2647h(c9393cM18532q2.f38710d), c9393cM18532q2.f38711e.f38712a);
        }
        if (c8783q.m18021I(InterfaceC9589a.f39449W1)) {
            byte[] bArr14 = AbstractC8786r.m18027B(c12918q.m22411s()).f36714a;
            C10930a c10930a = (C10930a) AbstractC10023f.f40973B.get(c8783q);
            int i12 = c10930a.f43557b;
            int i13 = c10930a.f43557b;
            byte[] bArrM2659t = AbstractC1064d.m2659t(0, (i12 + 7) / 8, bArr14);
            byte[] bArrM2659t2 = AbstractC1064d.m2659t((i13 + 7) / 8, ((i13 + 7) / 8) * 2, bArr14);
            byte[] bArrM2659t3 = AbstractC1064d.m2659t(((i13 + 7) / 8) * 2, bArr14.length, bArr14);
            C10931b c10931b = new C10931b(c10930a, true);
            c10931b.f43558c = AbstractC1064d.m2647h(bArrM2659t);
            c10931b.f43559d = AbstractC1064d.m2647h(bArrM2659t2);
            c10931b.f43560e = AbstractC1064d.m2647h(bArrM2659t3);
            return c10931b;
        }
        if (c8783q.m18021I(InterfaceC9589a.f39474a2)) {
            return new C1528b((C1527a) AbstractC10023f.f40975D.get(c8783q), AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (c8783q.m18021I(InterfaceC9589a.f39340E0)) {
            return new C12272d((C12271c) AbstractC10023f.f40977F.get(c8783q), AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (c8783q.m18033x(InterfaceC9395e.f38715c)) {
            C9399i c9399i = interfaceC8753g instanceof C9399i ? (C9399i) interfaceC8753g : interfaceC8753g != null ? new C9399i(AbstractC8801w.m18046D(interfaceC8753g)) : null;
            C8783q c8783q2 = c9399i.f38727c.f21996a;
            AbstractC8792t abstractC8792tM22411s4 = c12918q.m22411s();
            C9402l c9402l = abstractC8792tM22411s4 != null ? new C9402l(AbstractC8801w.m18046D(abstractC8792tM22411s4)) : null;
            try {
                C10679t c10679t = new C10679t(new C10678s(c9399i.f38726b, AbstractC10023f.m19292a(c8783q2)));
                int i14 = c9402l.f38742b;
                byte[] bArr15 = c9402l.f38740H;
                c10679t.f42650e = i14;
                c10679t.f42646a = AbstractC12503la.m22010b(AbstractC1064d.m2647h(c9402l.f38743c));
                c10679t.f42647b = AbstractC12503la.m22010b(AbstractC1064d.m2647h(c9402l.f38744d));
                c10679t.f42648c = AbstractC12503la.m22010b(AbstractC1064d.m2647h(c9402l.f38745e));
                c10679t.f42649d = AbstractC12503la.m22010b(AbstractC1064d.m2647h(c9402l.f38746f));
                if (c9402l.f38741a != 0) {
                    c10679t.f42651f = c9402l.f38747s;
                }
                if (AbstractC1064d.m2647h(bArr15) != null) {
                    C10660a c10660a = (C10660a) AbstractC12503la.m22013e(AbstractC1064d.m2647h(bArr15), C10660a.class);
                    c10660a.getClass();
                    c10679t.f42645L = new C10660a(c10660a, c8783q2, -1);
                }
                if (c10679t.f42652s == null && (c10679t.f42648c == null || c10679t.f42646a == null)) {
                    throw new IllegalStateException("publicSeed or secretKeySeed is null");
                }
                return new C10680u(c10679t);
            } catch (ClassNotFoundException e2) {
                throw AbstractC1064d.m2620H(e2, "ClassNotFoundException processing BDS state: " + e2.getMessage());
            }
        }
        if (c8783q.m18033x(InterfaceC9395e.f38716d)) {
            C9400j c9400j = interfaceC8753g instanceof C9400j ? (C9400j) interfaceC8753g : interfaceC8753g != null ? new C9400j(AbstractC8801w.m18046D(interfaceC8753g)) : null;
            C8783q c8783q3 = c9400j.f38731d.f21996a;
            try {
                AbstractC8792t abstractC8792tM22411s5 = c12918q.m22411s();
                C9401k c9401k = abstractC8792tM22411s5 != null ? new C9401k(AbstractC8801w.m18046D(abstractC8792tM22411s5)) : null;
                int i15 = c9400j.f38729b;
                C10674o c10674o = new C10674o(new C10673n(i15, c9400j.f38730c, AbstractC10023f.m19292a(c8783q3)));
                long j11 = c9401k.f38734b;
                byte[] bArr16 = c9401k.f38732H;
                c10674o.f42613b = j11;
                c10674o.f42615d = AbstractC12503la.m22010b(AbstractC1064d.m2647h(c9401k.f38736d));
                c10674o.f42616e = AbstractC12503la.m22010b(AbstractC1064d.m2647h(c9401k.f38737e));
                c10674o.f42617f = AbstractC12503la.m22010b(AbstractC1064d.m2647h(c9401k.f38738f));
                c10674o.f42618g = AbstractC12503la.m22010b(AbstractC1064d.m2647h(c9401k.f38739s));
                if (c9401k.f38733a != 0) {
                    c10674o.f42614c = c9401k.f38735c;
                }
                if (AbstractC1064d.m2647h(bArr16) != null) {
                    C10661b c10661bM20006a = ((C10661b) AbstractC12503la.m22013e(AbstractC1064d.m2647h(bArr16), C10661b.class)).m20006a(-1, c8783q3);
                    if (c10661bM20006a.f42573b == 0) {
                        c10674o.f42619h = new C10661b(c10661bM20006a, (1 << i15) - 1);
                    } else {
                        c10674o.f42619h = c10661bM20006a;
                    }
                }
                return new C10675p(c10674o);
            } catch (ClassNotFoundException e11) {
                throw AbstractC1064d.m2620H(e11, "ClassNotFoundException processing BDS state: " + e11.getMessage());
            }
        }
        if (c8783q.m18033x(InterfaceC10888a.f43400f)) {
            byte[] bArr17 = AbstractC8786r.m18027B(c12918q.m22411s()).f36714a;
            if (bArr17.length < 4) {
                throw new IOException("XMSS private key data too short");
            }
            int iM2643d = AbstractC1064d.m2643d(0, bArr17);
            C10678s c10678s = (C10678s) C10678s.f42635i.get(Integer.valueOf(iM2643d));
            if (c10678s == null) {
                throw new IOException(AbstractC8471a.m17545f(iM2643d, "unknown XMSS private key OID: "));
            }
            try {
                C10679t c10679t2 = new C10679t(c10678s);
                c10679t2.f42652s = AbstractC12503la.m22010b(AbstractC1064d.m2659t(4, bArr17.length, bArr17));
                return new C10680u(c10679t2);
            } catch (IllegalArgumentException e12) {
                throw new IOException("malformed XMSS private key: " + e12.getMessage());
            }
        }
        if (c8783q.m18033x(InterfaceC10888a.f43401g)) {
            byte[] bArr18 = AbstractC8786r.m18027B(c12918q.m22411s()).f36714a;
            if (bArr18.length < 4) {
                throw new IOException("XMSSMT private key data too short");
            }
            int iM2643d2 = AbstractC1064d.m2643d(0, bArr18);
            C10673n c10673n = (C10673n) C10673n.f42607e.get(Integer.valueOf(iM2643d2));
            if (c10673n == null) {
                throw new IOException(AbstractC8471a.m17545f(iM2643d2, "unknown XMSSMT private key OID: "));
            }
            try {
                C10674o c10674o2 = new C10674o(c10673n);
                c10674o2.f42620i = AbstractC12503la.m22010b(AbstractC1064d.m2659t(4, bArr18.length, bArr18));
                c10674o2.f42621j = c10673n.f42609b;
                return new C10675p(c10674o2);
            } catch (IllegalArgumentException e13) {
                throw new IOException("malformed XMSSMT private key: " + e13.getMessage());
            }
        }
        if (InterfaceC9589a.f39502e2.m18033x(c8783q) || InterfaceC9589a.f39509f2.m18033x(c8783q) || InterfaceC9589a.f39516g2.m18033x(c8783q) || InterfaceC9589a.f39522h2.m18033x(c8783q)) {
            return new C4173b((C4172a) AbstractC10023f.f40985N.get(c8783q), AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (c8783q.m18021I(InterfaceC9589a.f39528i2)) {
            return new C8504b((C8503a) AbstractC10023f.f40987P.get(c8783q), AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (c8783q.m18021I(InterfaceC9589a.f39614w4)) {
            byte[] bArr19 = AbstractC8786r.m18027B(c12918q.m22411s()).f36714a;
            return new C0991b((C0990a) AbstractC10023f.f41005d0.get(c8783q), bArr19, bArr19.length);
        }
        HashMap map3 = AbstractC10023f.f41013h0;
        if (map3.containsKey(c8783q)) {
            return new C5307b((C5306a) map3.get(c8783q), c12918q.m22410r().f36714a);
        }
        HashMap map4 = AbstractC10023f.f41017j0;
        if (map4.containsKey(c8783q)) {
            return new C9713b((C9712a) map4.get(c8783q), c12918q.m22410r().f36714a);
        }
        HashMap map5 = AbstractC10023f.f41009f0;
        if (map5.containsKey(c8783q)) {
            return new C7792b((C7791a) map5.get(c8783q), c12918q.m22410r().f36714a);
        }
        if (c8783q.m18021I(InterfaceC9589a.f39590s4)) {
            return new C6322b((C6321a) AbstractC10023f.f40989R.get(c8783q), AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (c8783q.m18021I(InterfaceC9589a.f39470Z4)) {
            return new C10015b((C10014a) AbstractC10023f.f40991T.get(c8783q), AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (c8783q.m18021I(InterfaceC9589a.f39482b3)) {
            return new C11604b((C11603a) AbstractC10023f.f40993V.get(c8783q), AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (c8783q.m18021I(InterfaceC9589a.f39392M4)) {
            return new C7147b((C7146a) AbstractC10023f.f40995X.get(c8783q), AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (c8783q.m18021I(InterfaceC9589a.f39542k4)) {
            return new C9406b((C9405a) AbstractC10023f.f40997Z.get(c8783q), AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (c8783q.m18021I(InterfaceC9589a.f39566o4)) {
            return new C0086c((C0085b) AbstractC10023f.f41001b0.get(c8783q), AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        throw new RuntimeException("algorithm identifier in private key not recognised");
    }
}
