package p578y9;

import a30.C0085b;
import a30.C0087d;
import b30.C0990a;
import b30.C0992c;
import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1383r1;
import c30.C1527a;
import c30.C1529c;
import d30.C3848c;
import d30.C3855j;
import e30.C4172a;
import e30.C4174c;
import f00.C4469b;
import f00.C4478f0;
import f30.C4557a;
import f30.C4559c;
import g00.C4999c;
import g30.C5044b;
import g30.C5046d;
import h30.C5306a;
import h30.C5308c;
import i30.C5626b;
import j30.C6036a;
import j30.C6038c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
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
import o30.C7793c;
import p30.C8116a;
import p30.C8118c;
import p410qz.C8737a1;
import p410qz.C8783q;
import p410qz.C8805x0;
import p514vz.InterfaceC10888a;
import p599yz.InterfaceC12916o;
import q30.C8505c;
import r30.C8837c;
import s20.C9396f;
import s20.C9399i;
import s20.C9400j;
import s20.C9403m;
import s20.InterfaceC9395e;
import s30.C9407c;
import t30.C9712a;
import t30.C9714c;
import u20.C10014a;
import u20.C10016c;
import u30.AbstractC10023f;
import v20.C10655b;
import v20.C10657d;
import v30.C10673n;
import v30.C10676q;
import v30.C10681v;
import w20.C10924a;
import w20.C10926c;
import w40.C10930a;
import w40.C10932c;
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

/* JADX INFO: renamed from: y9.q0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12583q0 {
    /* JADX INFO: renamed from: a */
    public static C4478f0 m22121a(AbstractC1333b abstractC1333b) throws IOException {
        if (abstractC1333b instanceof C8837c) {
            C8837c c8837c = (C8837c) abstractC1333b;
            return new C4478f0(new C4469b(InterfaceC9395e.f38713a, new C9396f(AbstractC10023f.m19296e(c8837c.f36843b))), AbstractC1064d.m2647h(c8837c.f36845c));
        }
        if (abstractC1333b instanceof C5626b) {
            return new C4478f0(new C4469b(InterfaceC9395e.f38714b), AbstractC1064d.m2647h(((C5626b) abstractC1333b).f25689b));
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
        if (abstractC1333b instanceof C3848c) {
            C3848c c3848c = (C3848c) abstractC1333b;
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            int i11 = c3848c.f20383b;
            byteArrayOutputStream2.write((byte) (i11 >>> 24));
            byteArrayOutputStream2.write((byte) (i11 >>> 16));
            byteArrayOutputStream2.write((byte) (i11 >>> 8));
            byteArrayOutputStream2.write((byte) i11);
            try {
                byteArrayOutputStream2.write(c3848c.f20384c.m11240b());
                return new C4478f0(new C4469b(InterfaceC12916o.f47730N1), byteArrayOutputStream2.toByteArray());
            } catch (Exception e11) {
                throw new RuntimeException(e11.getMessage(), e11);
            }
        }
        if (abstractC1333b instanceof C8118c) {
            C8118c c8118c = (C8118c) abstractC1333b;
            C1383r1 c1383r1 = c8118c.f34366c;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f40982K.get((C8116a) c8118c.f220b)), AbstractC1064d.m2652m(c1383r1.f5638b, c1383r1.f5639c));
        }
        if (abstractC1333b instanceof C12994d) {
            C12994d c12994d = (C12994d) abstractC1333b;
            C1383r1 c1383r2 = c12994d.f48047c;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f41022o.get((C12992b) c12994d.f48004b)), AbstractC1064d.m2652m(c1383r2.f5638b, c1383r2.f5639c));
        }
        if (abstractC1333b instanceof C10657d) {
            C10657d c10657d = (C10657d) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f41020m.get((C10655b) c10657d.f220b)), AbstractC1064d.m2647h(c10657d.f42559c));
        }
        if (abstractC1333b instanceof C10681v) {
            C10681v c10681v = (C10681v) abstractC1333b;
            byte[] bArrM22010b = AbstractC12503la.m22010b(c10681v.f42662f);
            byte[] bArrM22010b2 = AbstractC12503la.m22010b(c10681v.f42661e);
            byte[] encoded = c10681v.getEncoded();
            return encoded.length > bArrM22010b.length + bArrM22010b2.length ? new C4478f0(new C4469b(InterfaceC10888a.f43400f), encoded) : new C4478f0(new C4469b(InterfaceC9395e.f38715c, new C9399i(c10681v.f42659c.f42637b, AbstractC10023f.m19298g(c10681v.f36843b))), new C9403m(bArrM22010b, bArrM22010b2));
        }
        if (abstractC1333b instanceof C10676q) {
            C10676q c10676q = (C10676q) abstractC1333b;
            byte[] bArr = c10676q.f42631e;
            byte[] bArr2 = c10676q.f42632f;
            byte[] bArrM22010b3 = AbstractC12503la.m22010b(bArr2);
            byte[] bArrM22010b4 = AbstractC12503la.m22010b(bArr);
            byte[] bArrM20017a = c10676q.m20017a();
            if (bArrM20017a.length > bArrM22010b3.length + bArrM22010b4.length) {
                return new C4478f0(new C4469b(InterfaceC10888a.f43401g), bArrM20017a);
            }
            C8783q c8783q = InterfaceC9395e.f38716d;
            C10673n c10673n = c10676q.f42629c;
            return new C4478f0(new C4469b(c8783q, new C9400j(c10673n.f42610c, c10673n.f42611d, AbstractC10023f.m19298g(c10676q.f36843b))), new C4999c(AbstractC12503la.m22010b(bArr2), AbstractC12503la.m22010b(bArr)));
        }
        if (abstractC1333b instanceof C12982c) {
            C12982c c12982c = (C12982c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f41014i.get((C12980a) c12982c.f48004b)), new C8805x0(AbstractC1064d.m2647h(c12982c.f47992c)));
        }
        if (abstractC1333b instanceof C7469c) {
            C7469c c7469c = (C7469c) abstractC1333b;
            byte[] bArrM2647h = AbstractC1064d.m2647h(c7469c.f31267c);
            C4469b c4469b = new C4469b((C8783q) AbstractC10023f.f41018k.get((C7467a) c7469c.f220b));
            C8737a1 c8737a1 = new C8737a1(new C8805x0(bArrM2647h));
            c8737a1.f36616c = -1;
            return new C4478f0(c4469b, c8737a1);
        }
        if (abstractC1333b instanceof C11616c) {
            C11616c c11616c = (C11616c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f41010g.get((C11614a) c11616c.f220b)), new C8805x0(AbstractC1064d.m2647h(c11616c.f44995c)));
        }
        if (abstractC1333b instanceof C6038c) {
            C6038c c6038c = (C6038c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f41024q.get((C6036a) c6038c.f220b)), AbstractC1064d.m2647h(c6038c.f26981c));
        }
        if (abstractC1333b instanceof C12262d) {
            C12262d c12262d = (C12262d) abstractC1333b;
            C12260b c12260b = (C12260b) c12262d.f220b;
            byte[] bArrM2647h2 = AbstractC1064d.m2647h(c12262d.f46483c);
            C4469b c4469b2 = new C4469b((C8783q) AbstractC10023f.f41026s.get(c12260b));
            byte[] bArr3 = new byte[bArrM2647h2.length + 1];
            bArr3[0] = (byte) c12260b.f46478b;
            System.arraycopy(bArrM2647h2, 0, bArr3, 1, bArrM2647h2.length);
            return new C4478f0(c4469b2, bArr3);
        }
        if (abstractC1333b instanceof C5046d) {
            C5046d c5046d = (C5046d) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f40978G.get((C5044b) c5046d.f220b)), AbstractC1064d.m2652m(c5046d.f23773c, c5046d.f23774d));
        }
        if (abstractC1333b instanceof C6563c) {
            C6563c c6563c = (C6563c) abstractC1333b;
            C6561a c6561a = (C6561a) c6563c.f220b;
            byte[] bArr4 = new byte[c6561a.f28725a];
            byte[] bArr5 = c6563c.f28730c;
            System.arraycopy(bArr5, 0, bArr4, 0, bArr5.length);
            byte[] bArr6 = c6563c.f28731d;
            System.arraycopy(bArr6, 0, bArr4, bArr5.length, bArr6.length);
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f41028u.get(c6561a)), new C8805x0(bArr4));
        }
        if (abstractC1333b instanceof C6566f) {
            C6566f c6566f = (C6566f) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f41030w.get((C6564d) c6566f.f220b)), new C8805x0(AbstractC1064d.m2647h(c6566f.f28744c)));
        }
        if (abstractC1333b instanceof C10926c) {
            C10926c c10926c = (C10926c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f41032y.get((C10924a) c10926c.f220b)), AbstractC1064d.m2652m(c10926c.f43547c, c10926c.f43548d));
        }
        if (abstractC1333b instanceof C4559c) {
            C4559c c4559c = (C4559c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f40980I.get((C4557a) c4559c.f220b)), AbstractC1064d.m2652m(c4559c.f22452c, c4559c.f22453d));
        }
        if (abstractC1333b instanceof C10932c) {
            C10932c c10932c = (C10932c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f40972A.get((C10930a) c10932c.f220b)), AbstractC1064d.m2647h(c10932c.f43561c));
        }
        if (abstractC1333b instanceof C1529c) {
            C1529c c1529c = (C1529c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f40974C.get((C1527a) c1529c.f220b)), AbstractC1064d.m2647h(c1529c.f6230c));
        }
        if (abstractC1333b instanceof C12273e) {
            C12273e c12273e = (C12273e) abstractC1333b;
            C12271c c12271c = (C12271c) c12273e.f220b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f40976E.get(c12271c)), new C8805x0(c12271c.f46509s != EnumC12274f.CLASSIC ? AbstractC1064d.m2652m(AbstractC1064d.m2652m(AbstractC1064d.m2652m(AbstractC1064d.m2652m(AbstractC1064d.m2652m(c12273e.f46527d, AbstractC12668ud.m22188f(c12273e.f46528e, false)), AbstractC12668ud.m22188f(c12273e.f46529f, true)), AbstractC12668ud.m22188f(c12273e.f46530s, false)), AbstractC12668ud.m22188f(c12273e.f46524H, true)), AbstractC12668ud.m22188f(c12273e.f46525L, true)) : AbstractC12668ud.m22188f(c12273e.f46526c, true)));
        }
        if (abstractC1333b instanceof C4174c) {
            C4174c c4174c = (C4174c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f40984M.get((C4172a) c4174c.f220b)), new C8805x0(AbstractC1064d.m2647h(c4174c.f21270c)));
        }
        if (abstractC1333b instanceof C8505c) {
            C8505c c8505c = (C8505c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f40986O.get(c8505c.f36068c)), new C8805x0(AbstractC1064d.m2647h(c8505c.f36067b)));
        }
        if (abstractC1333b instanceof C6323c) {
            C6323c c6323c = (C6323c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f40988Q.get((C6321a) c6323c.f220b)), new C8805x0(AbstractC1064d.m2647h(c6323c.f27943c)));
        }
        if (abstractC1333b instanceof C10016c) {
            C10016c c10016c = (C10016c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f40990S.get((C10014a) c10016c.f220b)), new C8805x0(AbstractC1064d.m2647h(c10016c.f40964c)));
        }
        if (abstractC1333b instanceof C0992c) {
            C0992c c0992c = (C0992c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f41003c0.get((C0990a) c0992c.f220b)), new C8805x0(AbstractC1064d.m2647h(c0992c.f4131c)));
        }
        if (abstractC1333b instanceof C11605c) {
            C11605c c11605c = (C11605c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f40992U.get(c11605c.f44953b)), new C8805x0(AbstractC1064d.m2647h(c11605c.f44954c)));
        }
        if (abstractC1333b instanceof C7148c) {
            C7148c c7148c = (C7148c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f40994W.get((C7146a) c7148c.f220b)), new C8805x0(AbstractC1064d.m2647h(c7148c.f30428c)));
        }
        if (abstractC1333b instanceof C9407c) {
            C9407c c9407c = (C9407c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f40996Y.get(c9407c.f38761c)), new C8805x0(AbstractC1064d.m2647h(c9407c.f38760b)));
        }
        if (abstractC1333b instanceof C0087d) {
            C0087d c0087d = (C0087d) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f40999a0.get((C0085b) c0087d.f220b)), new C8805x0(AbstractC1064d.m2647h(c0087d.f231c)));
        }
        if (abstractC1333b instanceof C5308c) {
            C5308c c5308c = (C5308c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f41011g0.get((C5306a) c5308c.f220b)), AbstractC1064d.m2647h(c5308c.f24616c));
        }
        if (abstractC1333b instanceof C9714c) {
            C9714c c9714c = (C9714c) abstractC1333b;
            return new C4478f0(new C4469b((C8783q) AbstractC10023f.f41015i0.get((C9712a) c9714c.f220b)), AbstractC1064d.m2647h(c9714c.f40099c));
        }
        if (!(abstractC1333b instanceof C7793c)) {
            throw new IOException("key parameters not recognized");
        }
        C7793c c7793c = (C7793c) abstractC1333b;
        return new C4478f0(new C4469b((C8783q) AbstractC10023f.f41007e0.get(c7793c.f32585b)), AbstractC1064d.m2652m(c7793c.f32586c, c7793c.f32587d));
    }
}
