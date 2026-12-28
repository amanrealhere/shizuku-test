package y10;

import b50.InterfaceC1069i;
import f00.C4498q;
import java.math.BigInteger;
import java.security.cert.CRL;
import java.security.cert.CRLSelector;
import java.security.cert.X509CRL;
import java.util.Arrays;
import n00.C7437b;
import p410qz.AbstractC8786r;
import p410qz.C8768l;

/* JADX INFO: renamed from: y10.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C12237j implements InterfaceC1069i {

    /* JADX INFO: renamed from: a */
    public final CRLSelector f46422a;

    /* JADX INFO: renamed from: b */
    public final boolean f46423b;

    /* JADX INFO: renamed from: c */
    public final boolean f46424c;

    /* JADX INFO: renamed from: d */
    public final BigInteger f46425d;

    /* JADX INFO: renamed from: e */
    public final byte[] f46426e;

    /* JADX INFO: renamed from: f */
    public final boolean f46427f;

    public C12237j(C7437b c7437b) {
        this.f46422a = (CRLSelector) c7437b.f31128d;
        this.f46423b = c7437b.f31125a;
        this.f46424c = c7437b.f31126b;
        this.f46425d = (BigInteger) c7437b.f31129e;
        this.f46426e = (byte[]) c7437b.f31130f;
        this.f46427f = c7437b.f31127c;
    }

    public final Object clone() {
        return this;
    }

    @Override // b50.InterfaceC1069i
    /* JADX INFO: renamed from: match, reason: merged with bridge method [inline-methods] */
    public final boolean mo2672y(CRL crl) {
        boolean z9 = crl instanceof X509CRL;
        CRLSelector cRLSelector = this.f46422a;
        if (!z9) {
            return cRLSelector.match(crl);
        }
        X509CRL x509crl = (X509CRL) crl;
        try {
            byte[] extensionValue = x509crl.getExtensionValue(C4498q.f22099M.m18019E());
            C8768l c8768lM17994B = extensionValue != null ? C8768l.m17994B(AbstractC8786r.m18027B(extensionValue).f36714a) : null;
            if (c8768lM17994B == null) {
                if (this.f46423b) {
                    return false;
                }
            } else {
                if (this.f46424c) {
                    return false;
                }
                BigInteger bigInteger = this.f46425d;
                if (bigInteger != null && c8768lM17994B.m17998C().compareTo(bigInteger) == 1) {
                    return false;
                }
            }
            if (this.f46427f) {
                byte[] extensionValue2 = x509crl.getExtensionValue(C4498q.f22100Q.m18019E());
                byte[] bArr = this.f46426e;
                if (bArr == null) {
                    if (extensionValue2 != null) {
                        return false;
                    }
                } else if (!Arrays.equals(extensionValue2, bArr)) {
                    return false;
                }
            }
            return cRLSelector.match(crl);
        } catch (Exception unused) {
            return false;
        }
    }
}
