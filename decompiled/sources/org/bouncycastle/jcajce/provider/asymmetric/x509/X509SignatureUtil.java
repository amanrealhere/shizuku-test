package org.bouncycastle.jcajce.provider.asymmetric.x509;

import b50.AbstractC1064d;
import b50.AbstractC1068h;
import c50.AbstractC1559c;
import d20.AbstractC3823c;
import f00.C4469b;
import f00.C4499r;
import g00.InterfaceC5009m;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;
import java.util.HashMap;
import o10.InterfaceC7769a;
import p004a3.AbstractC0073a;
import p410qz.AbstractC8786r;
import p410qz.C8783q;
import p410qz.C8799v0;
import p410qz.InterfaceC8753g;
import p599yz.C12923v;
import p599yz.InterfaceC12916o;
import w10.InterfaceC10920b;

/* JADX INFO: loaded from: classes2.dex */
class X509SignatureUtil {

    /* JADX INFO: renamed from: a */
    public static final HashMap f33377a;

    static {
        HashMap map = new HashMap();
        f33377a = map;
        map.put(InterfaceC7769a.f32526c, "Ed25519");
        map.put(InterfaceC7769a.f32527d, "Ed448");
        map.put(InterfaceC10920b.f43527g, "SHA1withDSA");
        map.put(InterfaceC5009m.f23636p0, "SHA1withDSA");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m16791a(C4469b c4469b, C4469b c4469b2) {
        C8783q c8783q = c4469b.f21996a;
        InterfaceC8753g interfaceC8753g = c4469b.f21997b;
        C8783q c8783q2 = c4469b2.f21996a;
        InterfaceC8753g interfaceC8753g2 = c4469b2.f21997b;
        if (!c8783q.m18033x(c8783q2)) {
            return false;
        }
        if (AbstractC1068h.m2669c("org.bouncycastle.x509.allow_absent_equiv_NULL") && m16795e(interfaceC8753g) && m16795e(interfaceC8753g2)) {
            return true;
        }
        return AbstractC1064d.m2641b(interfaceC8753g, interfaceC8753g2);
    }

    /* JADX INFO: renamed from: b */
    public static String m16792b(C8783q c8783q) {
        String strM11179a = AbstractC3823c.m11179a(c8783q);
        int iIndexOf = strM11179a.indexOf(45);
        if (iIndexOf <= 0 || strM11179a.startsWith("SHA3")) {
            return strM11179a;
        }
        return strM11179a.substring(0, iIndexOf) + strM11179a.substring(iIndexOf + 1);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m16793c(C4499r c4499r, String str) {
        C8783q c8783qM18016L;
        AbstractC8786r abstractC8786rM11918r;
        if (str == null || (c8783qM18016L = C8783q.m18016L(str)) == null || (abstractC8786rM11918r = C4499r.m11918r(c4499r, c8783qM18016L)) == null) {
            return null;
        }
        try {
            return abstractC8786rM11918r.getEncoded();
        } catch (Exception e2) {
            throw AbstractC1064d.m2614B(e2, "error parsing " + e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m16794d(C4469b c4469b) {
        String strM16796f;
        String strM16796f2;
        StringBuilder sb2;
        String strM16792b;
        String str;
        C8783q c8783q = c4469b.f21996a;
        InterfaceC8753g interfaceC8753g = c4469b.f21997b;
        if (!m16795e(interfaceC8753g)) {
            if (InterfaceC12916o.f47745V0.m18033x(c8783q)) {
                C12923v c12923vM22415q = C12923v.m22415q(interfaceC8753g);
                sb2 = new StringBuilder();
                strM16792b = m16792b(c12923vM22415q.f47818a.f21996a);
                str = "withRSAandMGF1";
            } else if (InterfaceC5009m.f23605D.m18033x(c8783q)) {
                C4469b c4469bM11870q = C4469b.m11870q(interfaceC8753g);
                sb2 = new StringBuilder();
                strM16792b = m16792b(c4469bM11870q.f21996a);
                str = "withECDSA";
            }
            return AbstractC0073a.m167s(sb2, strM16792b, str);
        }
        String str2 = (String) f33377a.get(c8783q);
        if (str2 != null) {
            return str2;
        }
        Provider provider = Security.getProvider("BC");
        if (provider != null && (strM16796f2 = m16796f(provider, c8783q)) != null) {
            return strM16796f2;
        }
        Provider[] providers = Security.getProviders();
        for (int i11 = 0; i11 != providers.length; i11++) {
            Provider provider2 = providers[i11];
            if (provider != provider2 && (strM16796f = m16796f(provider2, c8783q)) != null) {
                return strM16796f;
            }
        }
        return c8783q.m18019E();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m16795e(InterfaceC8753g interfaceC8753g) {
        return interfaceC8753g == null || C8799v0.f36735b.m18032w(interfaceC8753g);
    }

    /* JADX INFO: renamed from: f */
    public static String m16796f(Provider provider, C8783q c8783q) {
        String property = provider.getProperty("Alg.Alias.Signature." + c8783q);
        if (property != null) {
            return property;
        }
        String property2 = provider.getProperty("Alg.Alias.Signature.OID." + c8783q);
        if (property2 != null) {
            return property2;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static void m16797g(byte[] bArr, StringBuilder sb2, String str) {
        int length = bArr.length;
        sb2.append("            Signature: ");
        if (length <= 20) {
            sb2.append(AbstractC1559c.m3440e(0, bArr.length, bArr));
            sb2.append(str);
            return;
        }
        sb2.append(AbstractC1559c.m3440e(0, 20, bArr));
        sb2.append(str);
        int i11 = 20;
        while (i11 < bArr.length) {
            int length2 = bArr.length - 20;
            sb2.append("                       ");
            sb2.append(i11 < length2 ? AbstractC1559c.m3440e(i11, 20, bArr) : AbstractC1559c.m3440e(i11, bArr.length - i11, bArr));
            sb2.append(str);
            i11 += 20;
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m16798h(Signature signature, InterfaceC8753g interfaceC8753g) throws NoSuchAlgorithmException, SignatureException {
        if (m16795e(interfaceC8753g)) {
            return;
        }
        String algorithm = signature.getAlgorithm();
        AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(algorithm, signature.getProvider());
        try {
            algorithmParameters.init(interfaceC8753g.mo2505f().getEncoded());
            if (algorithm.endsWith("MGF1")) {
                try {
                    signature.setParameter(algorithmParameters.getParameterSpec(PSSParameterSpec.class));
                } catch (GeneralSecurityException e2) {
                    throw new SignatureException("Exception extracting parameters: " + e2.getMessage());
                }
            }
        } catch (IOException e11) {
            throw new SignatureException("IOException decoding parameters: " + e11.getMessage());
        }
    }
}
