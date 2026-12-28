package org.bouncycastle.jcajce.provider.asymmetric.util;

import b50.AbstractC1064d;
import c10.C1379q0;
import c10.C1385s0;
import c20.AbstractC1500l;
import com.samsung.android.ocr.AbstractC2834b;
import f00.C4469b;
import g00.InterfaceC5009m;
import h00.InterfaceC5263v;
import l00.C6479c0;
import l00.C6481d0;
import l00.C6485f0;
import l00.C6489h0;
import p306m8.C7238b;
import p403qr.C8626f1;
import p410qz.AbstractC8786r;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import p536wz.InterfaceC11575d;
import p599yz.InterfaceC12916o;
import q00.C8483m;
import x00.C11593c;

/* JADX INFO: loaded from: classes2.dex */
public class KdfUtil {
    /* JADX INFO: renamed from: a */
    public static InterfaceC5263v m16755a(C8783q c8783q) {
        if (c8783q.m18033x(InterfaceC11575d.f44751a)) {
            return new C6479c0();
        }
        if (c8783q.m18033x(InterfaceC11575d.f44755c)) {
            return new C6485f0();
        }
        if (c8783q.m18033x(InterfaceC11575d.f44771k)) {
            return new C6489h0(128);
        }
        if (c8783q.m18033x(InterfaceC11575d.f44773l)) {
            return new C6489h0(256);
        }
        throw new IllegalArgumentException(AbstractC2834b.m8495l("unrecognized digest OID: ", c8783q));
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m16756b(AbstractC1500l abstractC1500l, byte[] bArr) {
        byte[] bArrM16757c;
        try {
            if (abstractC1500l == null) {
                int length = bArr.length;
                bArrM16757c = new byte[length];
                System.arraycopy(bArr, 0, bArrM16757c, 0, length);
            } else {
                bArrM16757c = m16757c((C4469b) abstractC1500l.f6033c, bArr, AbstractC1064d.m2647h((byte[]) abstractC1500l.f6034d));
            }
            AbstractC1064d.m2646g(bArr);
            return bArrM16757c;
        } catch (Throwable th2) {
            AbstractC1064d.m2646g(bArr);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m16757c(C4469b c4469b, byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[32];
        if (c4469b == null) {
            System.arraycopy(bArr, 0, bArr3, 0, 32);
            return bArr3;
        }
        InterfaceC8753g interfaceC8753g = c4469b.f21997b;
        C8783q c8783q = c4469b.f21996a;
        if (InterfaceC5009m.f23641u0.m18033x(c8783q)) {
            C7238b c7238b = new C7238b(m16755a(C4469b.m11870q(interfaceC8753g).f21996a));
            c7238b.mo535f(new C1385s0(bArr, bArr2));
            c7238b.mo537h(32, bArr3);
            return bArr3;
        }
        if (InterfaceC5009m.f23642v0.m18033x(c8783q)) {
            C8626f1 c8626f1 = new C8626f1(m16755a(C4469b.m11870q(interfaceC8753g).f21996a));
            c8626f1.mo535f(new C1385s0(bArr, bArr2));
            c8626f1.mo537h(32, bArr3);
            return bArr3;
        }
        if (InterfaceC12916o.f47740S1.m18033x(c8783q)) {
            if (interfaceC8753g != null) {
                throw new IllegalStateException("HDKF parameter support not added");
            }
            C8483m c8483m = new C8483m(new C6479c0());
            c8483m.mo535f(new C1379q0(bArr, false, null, bArr2));
            c8483m.mo537h(32, bArr3);
            return bArr3;
        }
        if (InterfaceC12916o.f47742T1.m18033x(c8783q)) {
            if (interfaceC8753g != null) {
                throw new IllegalStateException("HDKF parameter support not added");
            }
            C8483m c8483m2 = new C8483m(new C6481d0());
            c8483m2.mo535f(new C1379q0(bArr, false, null, bArr2));
            c8483m2.mo537h(32, bArr3);
            return bArr3;
        }
        if (InterfaceC12916o.f47744U1.m18033x(c8783q)) {
            if (interfaceC8753g != null) {
                throw new IllegalStateException("HDKF parameter support not added");
            }
            C8483m c8483m3 = new C8483m(new C6485f0());
            c8483m3.mo535f(new C1379q0(bArr, false, null, bArr2));
            c8483m3.mo537h(32, bArr3);
            return bArr3;
        }
        if (InterfaceC11575d.f44789t.m18033x(c8783q)) {
            byte[] bArr4 = new byte[0];
            if (interfaceC8753g != null) {
                bArr4 = AbstractC8786r.m18027B(interfaceC8753g).f36714a;
            }
            C11593c c11593c = new C11593c(128, bArr4);
            int length = bArr.length;
            byte[] bArr5 = new byte[length];
            System.arraycopy(bArr, 0, bArr5, 0, length);
            byte[] bArrM2647h = AbstractC1064d.m2647h(bArr5);
            c11593c.f44861d = bArrM2647h;
            if (bArrM2647h.length > 255) {
                throw new IllegalArgumentException("key length must be between 0 and 2040 bits");
            }
            c11593c.f44862e = true;
            c11593c.reset();
            c11593c.mo311e(0, bArr2.length, bArr2);
            c11593c.mo12729h(0, 32, bArr3);
            return bArr3;
        }
        if (!InterfaceC11575d.f44791u.m18033x(c8783q)) {
            if (!InterfaceC11575d.f44773l.m18033x(c8783q)) {
                throw new IllegalArgumentException(AbstractC2834b.m8495l("Unrecognized KDF: ", c8783q));
            }
            C6489h0 c6489h0 = new C6489h0(256);
            c6489h0.m14448k(0, bArr.length, bArr);
            c6489h0.m14448k(0, bArr2.length, bArr2);
            c6489h0.mo12729h(0, 32, bArr3);
            return bArr3;
        }
        byte[] bArr6 = new byte[0];
        if (interfaceC8753g != null) {
            bArr6 = AbstractC8786r.m18027B(interfaceC8753g).f36714a;
        }
        C11593c c11593c2 = new C11593c(256, bArr6);
        int length2 = bArr.length;
        byte[] bArr7 = new byte[length2];
        System.arraycopy(bArr, 0, bArr7, 0, length2);
        byte[] bArrM2647h2 = AbstractC1064d.m2647h(bArr7);
        c11593c2.f44861d = bArrM2647h2;
        if (bArrM2647h2.length > 255) {
            throw new IllegalArgumentException("key length must be between 0 and 2040 bits");
        }
        c11593c2.f44862e = true;
        c11593c2.reset();
        c11593c2.mo311e(0, bArr2.length, bArr2);
        c11593c2.mo12729h(0, 32, bArr3);
        return bArr3;
    }
}
