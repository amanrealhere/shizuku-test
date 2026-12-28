package org.bouncycastle.jcajce.provider.asymmetric.gost;

import b50.AbstractC1062b;
import b50.AbstractC1064d;
import c10.C1370n0;
import f00.C4469b;
import g20.InterfaceC5040g;
import g20.InterfaceC5041h;
import h20.C5292i;
import h20.C5294k;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.asymmetric.util.GOST3410Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p410qz.AbstractC8804x;
import p410qz.C8783q;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;
import p599yz.C12918q;
import tz.C9933f;
import tz.InterfaceC9928a;

/* JADX INFO: loaded from: classes2.dex */
public class BCGOST3410PrivateKey implements InterfaceC5041h, InterfaceC5040g, PrivateKey {

    /* JADX INFO: renamed from: a */
    public BigInteger f33157a;

    /* JADX INFO: renamed from: b */
    public transient C5292i f33158b;

    /* JADX INFO: renamed from: c */
    public transient PKCS12BagAttributeCarrierImpl f33159c;

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: c */
    public final InterfaceC8753g mo12515c(C8783q c8783q) {
        return this.f33159c.mo12515c(c8783q);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: d */
    public final void mo12516d(C8783q c8783q, InterfaceC8753g interfaceC8753g) {
        this.f33159c.mo12516d(c8783q, interfaceC8753g);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: e */
    public final Enumeration mo12517e() {
        return this.f33159c.f33319b.elements();
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        C5292i c5292i = this.f33158b;
        if (obj instanceof BCGOST3410PrivateKey) {
            BCGOST3410PrivateKey bCGOST3410PrivateKey = (BCGOST3410PrivateKey) obj;
            C5292i c5292i2 = bCGOST3410PrivateKey.f33158b;
            int iMax = Math.max((c5292i.f24530a.f24539b.bitLength() + 7) / 8, (c5292i2.f24530a.f24539b.bitLength() + 7) / 8);
            if (c5292i.f24530a.equals(c5292i2.f24530a)) {
                String str = c5292i.f24532c;
                String str2 = c5292i2.f24532c;
                if (str == str2) {
                    zEquals = true;
                } else {
                    zEquals = str == null ? false : str.equals(str2);
                }
                if (zEquals) {
                    String str3 = c5292i.f24533d;
                    String str4 = c5292i2.f24533d;
                    if (str3 == str4) {
                        zEquals2 = true;
                    } else {
                        zEquals2 = str3 == null ? false : str3.equals(str4);
                    }
                    if (zEquals2 && AbstractC1062b.m2603a(iMax, this.f33157a, bCGOST3410PrivateKey.f33157a)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "GOST3410";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        C5292i c5292i = this.f33158b;
        byte[] byteArray = this.f33157a.toByteArray();
        byte[] bArr = new byte[byteArray[0] == 0 ? byteArray.length - 1 : byteArray.length];
        for (int i11 = 0; i11 != bArr.length; i11++) {
            bArr[i11] = byteArray[(byteArray.length - 1) - i11];
        }
        try {
            return (c5292i != null ? new C12918q(new C4469b(InterfaceC9928a.f40643k, new C9933f(new C8783q(c5292i.f24531b), new C8783q(c5292i.f24532c))), new C8805x0(bArr), (AbstractC8804x) null, (byte[]) null) : new C12918q(new C4469b(InterfaceC9928a.f40643k), new C8805x0(bArr), (AbstractC8804x) null, (byte[]) null)).m18007m("DER");
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        C5292i c5292i = this.f33158b;
        BigInteger bigInteger = this.f33157a;
        C5294k c5294k = c5292i.f24530a;
        return c5294k.f24540c.modPow(bigInteger, c5294k.f24538a).hashCode() ^ c5292i.hashCode();
    }

    public final String toString() {
        try {
            return GOSTUtil.m16708b(this.f33157a, (C1370n0) GOST3410Util.m16752a(this).f220b);
        } catch (InvalidKeyException e2) {
            throw AbstractC1064d.m2614B(e2, e2.getMessage());
        }
    }
}
