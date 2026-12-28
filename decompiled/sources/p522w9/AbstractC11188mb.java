package p522w9;

import b50.AbstractC1071k;
import c10.AbstractC1333b;
import c10.C1331a0;
import c10.C1368m1;
import c10.C1372o;
import c10.C1378q;
import c10.C1384s;
import c10.C1396w;
import c10.C1402y;
import g00.C5005i;
import j10.AbstractC5991g;
import j10.C5990f;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import java.io.ByteArrayOutputStream;
import p004a3.AbstractC0073a;
import p403qr.C8642l;
import p410qz.C8783q;
import p536wz.AbstractC11574c;

/* JADX INFO: renamed from: w9.mb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11188mb {
    /* JADX INFO: renamed from: a */
    public static byte[] m20486a(AbstractC1333b abstractC1333b) {
        C8642l c8642l;
        C8642l c8642l2;
        Object obj;
        if (abstractC1333b == null) {
            throw new IllegalArgumentException("cipherParameters was null.");
        }
        if (!(abstractC1333b instanceof C1368m1)) {
            if (abstractC1333b instanceof C1402y) {
                C1402y c1402y = (C1402y) abstractC1333b;
                C1384s c1384s = c1402y.f5659b;
                c8642l2 = new C8642l((byte) 0, 21);
                String strM13705a = AbstractC5991g.m13705a(c1384s);
                if (strM13705a == null) {
                    throw new IllegalArgumentException("unable to derive ssh curve name for ".concat(c1384s.f5640a.getClass().getName()));
                }
                c8642l2.m17801V(AbstractC1071k.m2676d("ecdsa-sha2-".concat(strM13705a)));
                c8642l2.m17801V(AbstractC1071k.m2676d(strM13705a));
                c8642l2.m17801V(c1402y.f5684c.m13810h(false));
            } else if (abstractC1333b instanceof C1378q) {
                C1378q c1378q = (C1378q) abstractC1333b;
                C1372o c1372o = (C1372o) c1378q.f220b;
                c8642l2 = new C8642l((byte) 0, 21);
                c8642l2.m17801V(AbstractC1071k.m2676d("ssh-dss"));
                c8642l2.m17800U(c1372o.f5585c);
                c8642l2.m17800U(c1372o.f5584b);
                c8642l2.m17800U(c1372o.f5583a);
                c8642l2.m17800U(c1378q.f5599c);
            } else {
                if (!(abstractC1333b instanceof C1331a0)) {
                    throw new IllegalArgumentException("unable to convert " + abstractC1333b.getClass().getName() + " to public key");
                }
                c8642l = new C8642l((byte) 0, 21);
                c8642l.m17801V(AbstractC1071k.m2676d("ssh-ed25519"));
                c8642l.m17801V(((C1331a0) abstractC1333b).getEncoded());
            }
            obj = c8642l2.f36396b;
            return ((ByteArrayOutputStream) obj).toByteArray();
        }
        if (abstractC1333b.f5474a) {
            throw new IllegalArgumentException("RSAKeyParamaters was for encryption");
        }
        C1368m1 c1368m1 = (C1368m1) abstractC1333b;
        c8642l = new C8642l((byte) 0, 21);
        c8642l.m17801V(AbstractC1071k.m2676d("ssh-rsa"));
        c8642l.m17800U(c1368m1.f5572c);
        c8642l.m17800U(c1368m1.f5571b);
        obj = c8642l.f36396b;
        return ((ByteArrayOutputStream) obj).toByteArray();
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC1333b m20487b(byte[] bArr) {
        AbstractC1333b c1331a0;
        C5990f c5990f = new C5990f(bArr, 0);
        String strM13703c = c5990f.m13703c();
        if ("ssh-rsa".equals(strM13703c)) {
            c1331a0 = new C1368m1(false, c5990f.m13701a(), c5990f.m13701a(), false);
        } else if ("ssh-dss".equals(strM13703c)) {
            c1331a0 = new C1378q(c5990f.m13701a(), new C1372o(c5990f.m13701a(), c5990f.m13701a(), c5990f.m13701a()));
        } else if (strM13703c.startsWith("ecdsa")) {
            String strM13703c2 = c5990f.m13703c();
            C8783q c8783q = (C8783q) AbstractC5991g.f26841b.get(strM13703c2);
            C5005i c5005iM20848b = AbstractC11574c.m20848b(c8783q);
            if (c5005iM20848b == null) {
                throw new IllegalStateException(AbstractC0073a.m162n("unable to find curve for ", strM13703c, " using curve name ", strM13703c2));
            }
            AbstractC6013p abstractC6013pM13765g = c5005iM20848b.f23591b.f23586a.m13765g(c5990f.m13702b());
            C1396w c1396w = new C1396w(c5005iM20848b);
            c1396w.f5662s = c8783q;
            c1331a0 = new C1402y(abstractC6013pM13765g, c1396w);
        } else if (strM13703c.equals("sk-ecdsa-sha2-nistp256@openssh.com")) {
            String strM13703c3 = c5990f.m13703c();
            C8783q c8783q2 = (C8783q) AbstractC5991g.f26841b.get(strM13703c3);
            C5005i c5005iM20848b2 = AbstractC11574c.m20848b(c8783q2);
            if (c5005iM20848b2 == null) {
                throw new IllegalStateException(AbstractC0073a.m162n("unable to find curve for ", strM13703c, " using curve name ", strM13703c3));
            }
            AbstractC6005h abstractC6005h = c5005iM20848b2.f23591b.f23586a;
            byte[] bArrM13702b = c5990f.m13702b();
            c5990f.m13703c();
            AbstractC6013p abstractC6013pM13765g2 = abstractC6005h.m13765g(bArrM13702b);
            C1396w c1396w2 = new C1396w(c5005iM20848b2);
            c1396w2.f5662s = c8783q2;
            c1331a0 = new C1402y(abstractC6013pM13765g2, c1396w2);
        } else if ("ssh-ed25519".equals(strM13703c)) {
            byte[] bArrM13702b2 = c5990f.m13702b();
            if (bArrM13702b2.length != 32) {
                throw new IllegalStateException("public key value of wrong length");
            }
            c1331a0 = new C1331a0(bArrM13702b2, 0);
        } else if ("sk-ssh-ed25519@openssh.com".equals(strM13703c)) {
            byte[] bArrM13702b3 = c5990f.m13702b();
            if (bArrM13702b3.length != 32) {
                throw new IllegalStateException("public key value of wrong length");
            }
            c5990f.m13703c();
            c1331a0 = new C1331a0(bArrM13702b3, 0);
        } else {
            c1331a0 = null;
        }
        if (c1331a0 == null) {
            throw new IllegalArgumentException("unable to parse key");
        }
        if (c5990f.f26838a >= bArr.length) {
            return c1331a0;
        }
        throw new IllegalArgumentException("decoded key has trailing data");
    }
}
