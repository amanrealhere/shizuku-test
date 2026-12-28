package org.bouncycastle.jcajce.provider.asymmetric.p353ec;

import com.samsung.android.ocr.AbstractC2834b;
import g00.C5003g;
import g00.C5005i;
import g00.C5007k;
import h20.C5287d;
import h20.C5288e;
import j20.AbstractC6005h;
import java.io.IOException;
import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p410qz.AbstractC8792t;
import p410qz.C8783q;
import p522w9.AbstractC11327u0;

/* JADX INFO: loaded from: classes2.dex */
public class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {

    /* JADX INFO: renamed from: a */
    public ECParameterSpec f32953a;

    /* JADX INFO: renamed from: b */
    public String f32954b;

    @Override // java.security.AlgorithmParametersSpi
    public final byte[] engineGetEncoded() {
        return engineGetEncoded("ASN.1");
    }

    @Override // java.security.AlgorithmParametersSpi
    public final AlgorithmParameterSpec engineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        C8783q c8783qM20577f;
        if (ECParameterSpec.class.isAssignableFrom(cls) || cls == AlgorithmParameterSpec.class) {
            return this.f32953a;
        }
        if (ECGenParameterSpec.class.isAssignableFrom(cls)) {
            String str = this.f32954b;
            if (str != null) {
                C8783q c8783qM16747g = ECUtil.m16747g(str);
                return c8783qM16747g != null ? new ECGenParameterSpec(c8783qM16747g.m18019E()) : new ECGenParameterSpec(this.f32954b);
            }
            C5288e c5288eM16735f = EC5Util.m16735f(this.f32953a);
            Enumeration enumerationM20576e = AbstractC11327u0.m20576e();
            while (true) {
                if (!enumerationM20576e.hasMoreElements()) {
                    c8783qM20577f = null;
                    break;
                }
                String str2 = (String) enumerationM20576e.nextElement();
                C5005i c5005iM20573b = AbstractC11327u0.m20573b(str2);
                if (c5005iM20573b.f23593d.equals(c5288eM16735f.f24524d) && c5005iM20573b.f23594e.equals(c5288eM16735f.f24525e) && c5005iM20573b.f23591b.f23586a.m13766i(c5288eM16735f.f24521a) && c5005iM20573b.f23592c.m12423q().m13807d(c5288eM16735f.f24523c)) {
                    c8783qM20577f = AbstractC11327u0.m20577f(str2);
                    break;
                }
            }
            if (c8783qM20577f != null) {
                return new ECGenParameterSpec(c8783qM20577f.m18019E());
            }
        }
        throw new InvalidParameterSpecException("EC AlgorithmParameters cannot convert to ".concat(cls.getName()));
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        if (!(algorithmParameterSpec instanceof ECGenParameterSpec)) {
            if (!(algorithmParameterSpec instanceof ECParameterSpec)) {
                throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: ".concat(algorithmParameterSpec.getClass().getName()));
            }
            this.f32954b = algorithmParameterSpec instanceof C5287d ? ((C5287d) algorithmParameterSpec).f24520a : null;
            this.f32953a = (ECParameterSpec) algorithmParameterSpec;
            return;
        }
        ECGenParameterSpec eCGenParameterSpec = (ECGenParameterSpec) algorithmParameterSpec;
        C5005i c5005iM16678d = ECUtils.m16678d(eCGenParameterSpec.getName(), BouncyCastleProvider.f33728c);
        if (c5005iM16678d == null) {
            throw new InvalidParameterSpecException("EC curve name not recognized: " + eCGenParameterSpec.getName());
        }
        this.f32954b = eCGenParameterSpec.getName();
        ECParameterSpec eCParameterSpecM16738i = EC5Util.m16738i(c5005iM16678d);
        this.f32953a = new C5287d(this.f32954b, eCParameterSpecM16738i.getCurve(), eCParameterSpecM16738i.getGenerator(), eCParameterSpecM16738i.getOrder(), BigInteger.valueOf(eCParameterSpecM16738i.getCofactor()));
    }

    @Override // java.security.AlgorithmParametersSpi
    public final String engineToString() {
        return "EC Parameters";
    }

    @Override // java.security.AlgorithmParametersSpi
    public final byte[] engineGetEncoded(String str) throws IOException {
        C5003g c5003g;
        if (str != null && !str.equals("ASN.1")) {
            throw new IOException(AbstractC2834b.m8492i("Unknown parameters format in AlgorithmParameters object: ", str));
        }
        ECParameterSpec eCParameterSpec = this.f32953a;
        if (eCParameterSpec == null) {
            c5003g = new C5003g();
        } else {
            String str2 = this.f32954b;
            if (str2 != null) {
                c5003g = new C5003g(ECUtil.m16747g(str2));
            } else {
                C5288e c5288eM16735f = EC5Util.m16735f(eCParameterSpec);
                c5003g = new C5003g(new C5005i(c5288eM16735f.f24521a, new C5007k(c5288eM16735f.f24523c, false), c5288eM16735f.f24524d, c5288eM16735f.f24525e, c5288eM16735f.f24522b));
            }
        }
        return c5003g.getEncoded();
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(byte[] bArr) throws IOException {
        engineInit(bArr, "ASN.1");
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(byte[] bArr, String str) throws IOException {
        if (str != null && !str.equals("ASN.1")) {
            throw new IOException(AbstractC2834b.m8492i("Unknown encoded parameters format in AlgorithmParameters object: ", str));
        }
        C5003g c5003gM12418q = C5003g.m12418q(bArr);
        AbstractC6005h abstractC6005hM16739j = EC5Util.m16739j(BouncyCastleProvider.f33728c, c5003gM12418q);
        AbstractC8792t abstractC8792t = c5003gM12418q.f23585a;
        if (abstractC8792t instanceof C8783q) {
            C8783q c8783qM18012F = C8783q.m18012F(abstractC8792t);
            String strM20575d = AbstractC11327u0.m20575d(c8783qM18012F);
            this.f32954b = strM20575d;
            if (strM20575d == null) {
                this.f32954b = c8783qM18012F.m18019E();
            }
        }
        this.f32953a = EC5Util.m16737h(c5003gM12418q, abstractC6005hM16739j);
    }
}
