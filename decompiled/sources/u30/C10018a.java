package u30;

import a30.C0085b;
import a30.C0087d;
import b30.C0990a;
import b30.C0992c;
import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c30.C1527a;
import c30.C1529c;
import d30.C3848c;
import e30.C4172a;
import e30.C4174c;
import f00.C4469b;
import f00.C4478f0;
import f30.C4557a;
import f30.C4559c;
import g30.C5044b;
import g30.C5046d;
import h30.C5306a;
import h30.C5308c;
import i30.C5626b;
import j30.C6036a;
import j30.C6038c;
import java.lang.reflect.Array;
import k30.C6321a;
import k30.C6323c;
import l30.C6561a;
import l30.C6563c;
import l30.C6564d;
import l30.C6566f;
import m30.C7146a;
import m30.C7148c;
import n30.C7467a;
import n30.C7469c;
import o30.C7791a;
import o30.C7793c;
import p30.C8116a;
import p30.C8118c;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p578y9.AbstractC12668ud;
import q30.C8503a;
import q30.C8505c;
import r30.C8837c;
import s20.C9392b;
import s20.C9396f;
import s30.C9405a;
import s30.C9407c;
import u20.C10014a;
import u20.C10016c;
import v20.C10655b;
import v20.C10657d;
import w20.C10924a;
import w20.C10926c;
import w40.C10930a;
import w40.C10932c;
import x20.C11603a;
import x20.C11605c;
import x40.C11614a;
import x40.C11616c;
import y20.C12260b;
import y20.C12262d;
import y40.C12271c;
import y40.C12273e;
import y40.EnumC12274f;
import z20.C12980a;
import z20.C12982c;
import z40.C12992b;
import z40.C12994d;

/* JADX INFO: renamed from: u30.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10018a extends AbstractC10019b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40966a;

    public /* synthetic */ C10018a(int i11) {
        this.f40966a = i11;
    }

    /* JADX INFO: renamed from: b */
    public static C4559c m19286b(C4557a c4557a, AbstractC8741c abstractC8741c) {
        try {
            AbstractC8792t abstractC8792tM18030y = AbstractC8792t.m18030y(abstractC8741c.m17955E());
            if (!(abstractC8792tM18030y instanceof AbstractC8801w)) {
                return new C4559c(c4557a, AbstractC8786r.m18027B(abstractC8792tM18030y).f36714a);
            }
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8792tM18030y);
            return new C4559c(c4557a, AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(0)).f36714a, AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(1)).f36714a);
        } catch (Exception unused) {
            return new C4559c(c4557a, abstractC8741c.m17955E());
        }
    }

    /* JADX INFO: renamed from: c */
    public static C10926c m19287c(C10924a c10924a, AbstractC8741c abstractC8741c) {
        try {
            AbstractC8792t abstractC8792tM18030y = AbstractC8792t.m18030y(abstractC8741c.m17955E());
            if (!(abstractC8792tM18030y instanceof AbstractC8801w)) {
                return new C10926c(c10924a, AbstractC8786r.m18027B(abstractC8792tM18030y).f36714a);
            }
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8792tM18030y);
            return new C10926c(c10924a, AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(0)).f36714a, AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(1)).f36714a);
        } catch (Exception unused) {
            return new C10926c(c10924a, abstractC8741c.m17955E());
        }
    }

    @Override // u30.AbstractC10019b
    /* JADX INFO: renamed from: a */
    public final AbstractC1333b mo19288a(C4478f0 c4478f0) {
        switch (this.f40966a) {
            case 0:
                return new C10016c((C10014a) AbstractC10023f.f40991T.get(c4478f0.f22022a.f21996a), AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a);
            case 1:
                try {
                    return new C10932c((C10930a) AbstractC10023f.f40973B.get(c4478f0.f22022a.f21996a), AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a);
                } catch (Exception unused) {
                    return new C10932c((C10930a) AbstractC10023f.f40973B.get(c4478f0.f22022a.f21996a), c4478f0.f22023b.m17955E());
                }
            case 2:
                try {
                    return new C10657d((C10655b) AbstractC10023f.f41021n.get(c4478f0.f22022a.f21996a), AbstractC1064d.m2647h(C9392b.m18531q(c4478f0.m11896r()).f38706a));
                } catch (Exception unused2) {
                    return new C10657d((C10655b) AbstractC10023f.f41021n.get(c4478f0.f22022a.f21996a), c4478f0.f22023b.m17955E());
                }
            case 3:
                return m19287c((C10924a) AbstractC10023f.f41033z.get(c4478f0.f22022a.f21996a), c4478f0.f22023b);
            case 4:
                return new C11605c((C11603a) AbstractC10023f.f40993V.get(c4478f0.f22022a.f21996a), AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a);
            case 5:
                byte[] bArrM17955E = c4478f0.f22023b.m17955E();
                return new C12262d((C12260b) AbstractC10023f.f41027t.get(c4478f0.f22022a.f21996a), AbstractC1064d.m2659t(1, bArrM17955E.length, bArrM17955E));
            case 6:
                byte[] bArr = AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a;
                C12980a c12980a = (C12980a) AbstractC10023f.f41016j.get(c4478f0.f22022a.f21996a);
                C12982c c12982c = new C12982c(c12980a, false);
                if (bArr.length != c12980a.f47990a.f233b) {
                    throw new IllegalArgumentException("'publicKey' has invalid length");
                }
                c12982c.f47992c = AbstractC1064d.m2647h(bArr);
                return c12982c;
            case 7:
                try {
                    return new C1529c((C1527a) AbstractC10023f.f40975D.get(c4478f0.f22022a.f21996a), AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a);
                } catch (Exception unused3) {
                    return new C1529c((C1527a) AbstractC10023f.f40975D.get(c4478f0.f22022a.f21996a), c4478f0.f22023b.m17955E());
                }
            case 8:
                return new C0087d((C0085b) AbstractC10023f.f41001b0.get(c4478f0.f22022a.f21996a), AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a);
            case 9:
                byte[] bArr2 = AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a;
                return new C0992c((C0990a) AbstractC10023f.f41005d0.get(c4478f0.f22022a.f21996a), bArr2, bArr2.length);
            case 10:
                byte[] bArrM17955E2 = c4478f0.f22023b.m17955E();
                AbstractC8786r abstractC8786r = (AbstractC8786r) AbstractC10023f.m19294c(bArrM17955E2);
                return abstractC8786r != null ? C3848c.m11231a(abstractC8786r.f36714a) : C3848c.m11231a(bArrM17955E2);
            case 11:
                return m19286b((C4557a) AbstractC10023f.f40981J.get(c4478f0.f22022a.f21996a), c4478f0.f22023b);
            case 12:
                return new C5046d((C5044b) AbstractC10023f.f40979H.get(c4478f0.f22022a.f21996a), c4478f0.f22023b.m17955E());
            case 13:
                return new C5308c((C5306a) AbstractC10023f.f41013h0.get(c4478f0.f22022a.f21996a), c4478f0.f22023b.m17955E());
            case 14:
                return new C4174c((C4172a) AbstractC10023f.f40985N.get(c4478f0.f22022a.f21996a), AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a);
            case 15:
                return new C5626b(c4478f0.f22023b.m17954C());
            case 16:
                return new C6563c((C6561a) AbstractC10023f.f41029v.get(c4478f0.f22022a.f21996a), AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a);
            case 17:
                return new C6323c((C6321a) AbstractC10023f.f40989R.get(c4478f0.f22022a.f21996a), AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a);
            case 18:
                AbstractC8741c abstractC8741c = c4478f0.f22023b;
                C4469b c4469b = c4478f0.f22022a;
                byte[] bArrM17955E3 = abstractC8741c.m17955E();
                AbstractC8786r abstractC8786rM19295d = AbstractC10023f.m19295d(bArrM17955E3);
                return abstractC8786rM19295d != null ? new C6038c((C6036a) AbstractC10023f.f41025r.get(c4469b.f21996a), abstractC8786rM19295d.f36714a) : new C6038c((C6036a) AbstractC10023f.f41025r.get(c4469b.f21996a), bArrM17955E3);
            case 19:
                return new C11616c((C11614a) AbstractC10023f.f41012h.get(c4478f0.f22022a.f21996a), AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a);
            case 20:
                return new C7148c((C7146a) AbstractC10023f.f40995X.get(c4478f0.f22022a.f21996a), AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a);
            case 21:
                byte[] bArr3 = AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a;
                C12271c c12271c = (C12271c) AbstractC10023f.f40977F.get(c4478f0.f22022a.f21996a);
                C12273e c12273e = new C12273e(false, c12271c);
                int i11 = c12271c.f46505c;
                int i12 = c12271c.f46504b;
                int i13 = c12271c.f46507e;
                int i14 = c12271c.f46506d;
                EnumC12274f enumC12274f = c12271c.f46509s;
                EnumC12274f enumC12274f2 = EnumC12274f.CLASSIC;
                Class cls = Short.TYPE;
                if (enumC12274f == enumC12274f2) {
                    c12273e.f46526c = (short[][][]) Array.newInstance((Class<?>) cls, i13, i14, i14);
                    int i15 = 0;
                    for (int i16 = 0; i16 < i14; i16++) {
                        for (int i17 = 0; i17 < i14; i17++) {
                            for (int i18 = 0; i18 < i13; i18++) {
                                short[][][] sArr = c12273e.f46526c;
                                if (i16 > i17) {
                                    sArr[i18][i16][i17] = 0;
                                } else {
                                    sArr[i18][i16][i17] = (short) (bArr3[i15] & 255);
                                    i15++;
                                }
                            }
                        }
                    }
                } else {
                    c12273e.f46527d = AbstractC1064d.m2659t(0, 32, bArr3);
                    short[][][] sArr2 = (short[][][]) Array.newInstance((Class<?>) cls, i12, c12271c.f46503a, i11);
                    c12273e.f46528e = sArr2;
                    short[][][] sArr3 = (short[][][]) Array.newInstance((Class<?>) cls, i12, i12, i12);
                    c12273e.f46529f = sArr3;
                    short[][][] sArr4 = (short[][][]) Array.newInstance((Class<?>) cls, i12, i12, i11);
                    c12273e.f46530s = sArr4;
                    short[][][] sArr5 = (short[][][]) Array.newInstance((Class<?>) cls, i12, i11, i11);
                    c12273e.f46524H = sArr5;
                    short[][][] sArr6 = (short[][][]) Array.newInstance((Class<?>) cls, i11, i11, i11);
                    c12273e.f46525L = sArr6;
                    int iM22190h = AbstractC12668ud.m22190h(sArr2, bArr3, 32, false) + 32;
                    int iM22190h2 = AbstractC12668ud.m22190h(sArr3, bArr3, iM22190h, true) + iM22190h;
                    int iM22190h3 = AbstractC12668ud.m22190h(sArr4, bArr3, iM22190h2, false) + iM22190h2;
                    int iM22190h4 = AbstractC12668ud.m22190h(sArr5, bArr3, iM22190h3, true) + iM22190h3;
                    if (AbstractC12668ud.m22190h(sArr6, bArr3, iM22190h4, true) + iM22190h4 != bArr3.length) {
                        throw new IllegalArgumentException("unparsed data in key encoding");
                    }
                }
                return c12273e;
            case 22:
                return new C7469c((C7467a) AbstractC10023f.f41019l.get(c4478f0.f22022a.f21996a), AbstractC8786r.m18027B(AbstractC8801w.m18046D(c4478f0.m11896r()).mo18042F(0)).f36714a);
            case 23:
                return new C7793c((C7791a) AbstractC10023f.f41009f0.get(c4478f0.f22022a.f21996a), c4478f0.f22023b.m17955E());
            case 24:
                try {
                    byte[] bArr4 = AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a;
                    return new C8118c((C8116a) AbstractC10023f.f40983L.get(c4478f0.f22022a.f21996a), AbstractC1064d.m2659t(4, bArr4.length, bArr4));
                } catch (Exception unused4) {
                    return new C8118c((C8116a) AbstractC10023f.f40983L.get(c4478f0.f22022a.f21996a), c4478f0.f22023b.m17955E());
                }
            case 25:
                return new C6566f((C6564d) AbstractC10023f.f41031x.get(c4478f0.f22022a.f21996a), AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a);
            case 26:
                return new C8837c(AbstractC10023f.m19297f(C9396f.m18533q(c4478f0.f22022a.f21997b)), c4478f0.f22023b.m17954C());
            case 27:
                try {
                    byte[] bArr5 = AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a;
                    return new C12994d((C12992b) AbstractC10023f.f41023p.get(c4478f0.f22022a.f21996a), AbstractC1064d.m2659t(4, bArr5.length, bArr5));
                } catch (Exception unused5) {
                    return new C12994d((C12992b) AbstractC10023f.f41023p.get(c4478f0.f22022a.f21996a), c4478f0.f22023b.m17955E());
                }
            case 28:
                return new C9407c((C9405a) AbstractC10023f.f40997Z.get(c4478f0.f22022a.f21996a), AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a);
            default:
                return new C8505c((C8503a) AbstractC10023f.f40987P.get(c4478f0.f22022a.f21996a), AbstractC8786r.m18027B(c4478f0.m11896r()).f36714a);
        }
    }

    public /* synthetic */ C10018a(boolean z9) {
        this.f40966a = 4;
    }
}
