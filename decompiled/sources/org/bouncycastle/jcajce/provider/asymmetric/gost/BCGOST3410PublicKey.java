package org.bouncycastle.jcajce.provider.asymmetric.gost;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1370n0;
import f00.C4469b;
import f00.C4478f0;
import g20.InterfaceC5040g;
import h20.C5292i;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PublicKey;
import org.bouncycastle.jcajce.provider.asymmetric.util.GOST3410Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import p004a3.AbstractC0073a;
import p410qz.C8783q;
import p410qz.C8805x0;
import tz.C9933f;
import tz.InterfaceC9928a;

/* JADX INFO: loaded from: classes2.dex */
public class BCGOST3410PublicKey implements InterfaceC5040g, PublicKey {

    /* JADX INFO: renamed from: a */
    public BigInteger f33160a;

    /* JADX INFO: renamed from: b */
    public transient C5292i f33161b;

    public final boolean equals(Object obj) {
        if (obj instanceof BCGOST3410PublicKey) {
            BCGOST3410PublicKey bCGOST3410PublicKey = (BCGOST3410PublicKey) obj;
            if (this.f33160a.equals(bCGOST3410PublicKey.f33160a) && this.f33161b.equals(bCGOST3410PublicKey.f33161b)) {
                return true;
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
        C4478f0 c4478f0;
        C5292i c5292i = this.f33161b;
        byte[] byteArray = this.f33160a.toByteArray();
        byte[] bArr = new byte[byteArray[0] == 0 ? byteArray.length - 1 : byteArray.length];
        for (int i11 = 0; i11 != bArr.length; i11++) {
            bArr[i11] = byteArray[(byteArray.length - 1) - i11];
        }
        try {
            if (c5292i != null) {
                String str = c5292i.f24532c;
                String str2 = c5292i.f24531b;
                String str3 = c5292i.f24533d;
                c4478f0 = str3 != null ? new C4478f0(new C4469b(InterfaceC9928a.f40643k, new C9933f(new C8783q(str2), new C8783q(str), new C8783q(str3))), new C8805x0(bArr)) : new C4478f0(new C4469b(InterfaceC9928a.f40643k, new C9933f(new C8783q(str2), new C8783q(str))), new C8805x0(bArr));
            } else {
                c4478f0 = new C4478f0(new C4469b(InterfaceC9928a.f40643k), new C8805x0(bArr));
            }
            return KeyUtil.m16760c(c4478f0);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return this.f33161b.hashCode() ^ this.f33160a.hashCode();
    }

    public final String toString() {
        try {
            BigInteger bigInteger = this.f33160a;
            C1370n0 c1370n0 = (C1370n0) GOST3410Util.m16753b(this).f220b;
            StringBuilder sb2 = new StringBuilder("GOST3410 Public Key [");
            String str = AbstractC1071k.f4808a;
            AbstractC0073a.m146B(sb2, GOSTUtil.m16707a(bigInteger, c1370n0), "]", str, "                 Y: ");
            sb2.append(bigInteger.toString(16));
            sb2.append(str);
            return sb2.toString();
        } catch (InvalidKeyException e2) {
            throw AbstractC1064d.m2614B(e2, e2.getMessage());
        }
    }
}
