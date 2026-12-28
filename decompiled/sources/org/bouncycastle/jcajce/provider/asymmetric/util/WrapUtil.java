package org.bouncycastle.jcajce.provider.asymmetric.util;

import b50.AbstractC1064d;
import c10.C1388t0;
import c20.C1502n;
import f00.C4469b;
import h00.InterfaceC5255o0;
import java.security.InvalidKeyException;
import o00.C7716a;
import o00.C7722d;
import o00.C7726f;
import o00.C7756u;
import o00.C7759x;
import o00.C7760y;

/* JADX INFO: loaded from: classes2.dex */
public class WrapUtil {
    /* JADX INFO: renamed from: a */
    public static InterfaceC5255o0 m16762a(C1502n c1502n, byte[] bArr) {
        InterfaceC5255o0 interfaceC5255o0M16764c = m16764c((String) c1502n.f6032b);
        if (((C4469b) c1502n.f6033c) == null) {
            interfaceC5255o0M16764c.mo12725a(false, new C1388t0(0, Math.min(32, bArr.length), bArr));
            return interfaceC5255o0M16764c;
        }
        interfaceC5255o0M16764c.mo12725a(false, new C1388t0(0, 32, m16765d(c1502n, bArr)));
        return interfaceC5255o0M16764c;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC5255o0 m16763b(C1502n c1502n, byte[] bArr) {
        InterfaceC5255o0 interfaceC5255o0M16764c = m16764c((String) c1502n.f6032b);
        if (((C4469b) c1502n.f6033c) != null) {
            interfaceC5255o0M16764c.mo12725a(true, new C1388t0(0, 32, m16765d(c1502n, bArr)));
            return interfaceC5255o0M16764c;
        }
        byte[] bArrM2659t = AbstractC1064d.m2659t(0, Math.min(32, bArr.length), bArr);
        interfaceC5255o0M16764c.mo12725a(true, new C1388t0(0, bArrM2659t.length, bArrM2659t));
        return interfaceC5255o0M16764c;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC5255o0 m16764c(String str) {
        if (str.equalsIgnoreCase("AESWRAP") || str.equalsIgnoreCase("AES")) {
            return new C7759x(C7716a.m16260e());
        }
        if (str.equalsIgnoreCase("ARIA")) {
            return new C7759x(new C7722d());
        }
        if (str.equalsIgnoreCase("Camellia")) {
            return new C7759x(new C7726f(1));
        }
        if (str.equalsIgnoreCase("SEED")) {
            return new C7759x(new C7756u(1, false));
        }
        if (str.equalsIgnoreCase("AES-KWP")) {
            return new C7760y(C7716a.m16260e(), 0);
        }
        if (str.equalsIgnoreCase("Camellia-KWP")) {
            return new C7760y(new C7726f(1), 0);
        }
        if (str.equalsIgnoreCase("ARIA-KWP")) {
            return new C7760y(new C7722d(), 0);
        }
        throw new UnsupportedOperationException("unknown key algorithm: ".concat(str));
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m16765d(C1502n c1502n, byte[] bArr) throws InvalidKeyException {
        try {
            return KdfUtil.m16757c((C4469b) c1502n.f6033c, bArr, AbstractC1064d.m2647h((byte[]) c1502n.f6034d));
        } catch (IllegalArgumentException e2) {
            throw new InvalidKeyException(e2.getMessage());
        }
    }
}
