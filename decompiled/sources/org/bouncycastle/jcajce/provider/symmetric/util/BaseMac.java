package org.bouncycastle.jcajce.provider.symmetric.util;

import b50.AbstractC1064d;
import c10.C1330a;
import c10.C1344e1;
import c10.C1356i1;
import c10.C1388t0;
import c20.C1489a;
import com.samsung.android.security.keystore.AttestationUtils;
import h00.AbstractC5233d0;
import h00.InterfaceC5227a0;
import h00.InterfaceC5238g;
import java.security.AccessController;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.MacSpi;
import javax.crypto.SecretKey;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import q00.AbstractC8471a;
import x00.C11592b;
import y10.C12233f;

/* JADX INFO: loaded from: classes2.dex */
public class BaseMac extends MacSpi implements PBE {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5227a0 f33667a;

    public BaseMac(InterfaceC5227a0 interfaceC5227a0) {
        this.f33667a = interfaceC5227a0;
    }

    @Override // javax.crypto.MacSpi
    public final byte[] engineDoFinal() {
        InterfaceC5227a0 interfaceC5227a0 = this.f33667a;
        byte[] bArr = new byte[interfaceC5227a0.mo314k()];
        interfaceC5227a0.mo309c(0, bArr);
        return bArr;
    }

    @Override // javax.crypto.MacSpi
    public final int engineGetMacLength() {
        return this.f33667a.mo314k();
    }

    @Override // javax.crypto.MacSpi
    public final void engineInit(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        int i11;
        InterfaceC5238g interfaceC5238gMo12687d;
        if (key == null) {
            throw new InvalidKeyException("key is null");
        }
        boolean z9 = key instanceof C12233f;
        InterfaceC5227a0 interfaceC5227a0 = this.f33667a;
        if (z9) {
            try {
                SecretKey secretKey = (SecretKey) key;
                try {
                    PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
                    if ((secretKey instanceof PBEKey) && pBEParameterSpec == null) {
                        PBEKey pBEKey = (PBEKey) secretKey;
                        pBEParameterSpec = new PBEParameterSpec(pBEKey.getSalt(), pBEKey.getIterationCount());
                    }
                    int i12 = 256;
                    if (interfaceC5227a0.mo308b().startsWith("GOST")) {
                        i11 = 6;
                    } else {
                        if (!(interfaceC5227a0 instanceof C11592b) || interfaceC5227a0.mo308b().startsWith("SHA-1")) {
                            i11 = 1;
                        } else if (interfaceC5227a0.mo308b().startsWith("SHA-224")) {
                            i11 = 7;
                            i12 = 224;
                        } else if (interfaceC5227a0.mo308b().startsWith(AttestationUtils.PUBKEY_DIGEST_ALGORITHM)) {
                            i11 = 4;
                        } else if (interfaceC5227a0.mo308b().startsWith("SHA-384")) {
                            i11 = 8;
                            i12 = 384;
                        } else if (interfaceC5227a0.mo308b().startsWith("SHA-512")) {
                            i11 = 9;
                            i12 = 512;
                        } else {
                            if (!interfaceC5227a0.mo308b().startsWith("RIPEMD160")) {
                                throw new InvalidAlgorithmParameterException("no PKCS12 mapping for HMAC: " + interfaceC5227a0.mo308b());
                            }
                            i11 = 2;
                        }
                        i12 = 160;
                    }
                    AbstractC5233d0 abstractC5233d0M16909b = PBE.Util.m16909b(2, i11);
                    byte[] encoded = secretKey.getEncoded();
                    abstractC5233d0M16909b.m12704u(pBEParameterSpec.getIterationCount(), secretKey.getEncoded(), pBEParameterSpec.getSalt());
                    interfaceC5238gMo12687d = abstractC5233d0M16909b.mo12687d(i12);
                    for (int i13 = 0; i13 != encoded.length; i13++) {
                        encoded[i13] = 0;
                    }
                } catch (Exception unused) {
                    throw new InvalidAlgorithmParameterException("PKCS12 requires a PBEParameterSpec");
                }
            } catch (Exception unused2) {
                throw new InvalidKeyException("PKCS12 requires a SecretKey/PBEKey");
            }
        } else if (key instanceof BCPBEKey) {
            BCPBEKey bCPBEKey = (BCPBEKey) key;
            InterfaceC5238g interfaceC5238g = bCPBEKey.f33633Q;
            BCPBEKey.m16885a(bCPBEKey);
            if (interfaceC5238g != null) {
                BCPBEKey.m16885a(bCPBEKey);
                interfaceC5238gMo12687d = interfaceC5238g;
            } else {
                if (!(algorithmParameterSpec instanceof PBEParameterSpec)) {
                    throw new InvalidAlgorithmParameterException("PBE requires PBE parameters to be set.");
                }
                PBEParameterSpec pBEParameterSpec2 = (PBEParameterSpec) algorithmParameterSpec;
                int i14 = bCPBEKey.f33637d;
                BCPBEKey.m16885a(bCPBEKey);
                int i15 = bCPBEKey.f33638e;
                BCPBEKey.m16885a(bCPBEKey);
                AbstractC5233d0 abstractC5233d0M16909b2 = PBE.Util.m16909b(i14, i15);
                abstractC5233d0M16909b2.m12704u(pBEParameterSpec2.getIterationCount(), bCPBEKey.getEncoded(), pBEParameterSpec2.getSalt());
                int i16 = bCPBEKey.f33639f;
                BCPBEKey.m16885a(bCPBEKey);
                interfaceC5238gMo12687d = abstractC5233d0M16909b2.mo12687d(i16);
            }
        } else {
            if (algorithmParameterSpec instanceof PBEParameterSpec) {
                throw new InvalidAlgorithmParameterException("inappropriate parameter type: ".concat(algorithmParameterSpec.getClass().getName()));
            }
            interfaceC5238gMo12687d = new C1388t0(key.getEncoded());
        }
        C1388t0 c1388t0 = interfaceC5238gMo12687d instanceof C1344e1 ? (C1388t0) ((C1344e1) interfaceC5238gMo12687d).f5516b : (C1388t0) interfaceC5238gMo12687d;
        if (algorithmParameterSpec instanceof C1489a) {
            C1489a c1489a = (C1489a) algorithmParameterSpec;
            interfaceC5238gMo12687d = new C1330a(c1388t0, c1489a.f5984b, c1489a.getIV(), AbstractC1064d.m2647h(c1489a.f5983a));
        } else if (algorithmParameterSpec instanceof IvParameterSpec) {
            interfaceC5238gMo12687d = new C1344e1(c1388t0, ((IvParameterSpec) algorithmParameterSpec).getIV());
        } else if (algorithmParameterSpec instanceof RC2ParameterSpec) {
            RC2ParameterSpec rC2ParameterSpec = (RC2ParameterSpec) algorithmParameterSpec;
            interfaceC5238gMo12687d = new C1344e1(new C1356i1(c1388t0.f5653a, rC2ParameterSpec.getEffectiveKeyBits()), rC2ParameterSpec.getIV());
        } else if (algorithmParameterSpec == null) {
            interfaceC5238gMo12687d = new C1388t0(key.getEncoded());
        } else if (GcmSpecUtil.m16907f(algorithmParameterSpec)) {
            try {
                interfaceC5238gMo12687d = (C1330a) AccessController.doPrivileged(new GcmSpecUtil.C79573(c1388t0, algorithmParameterSpec));
            } catch (Exception unused3) {
                throw new InvalidAlgorithmParameterException("Cannot process GCMParameterSpec.");
            }
        } else if (!(algorithmParameterSpec instanceof PBEParameterSpec)) {
            throw new InvalidAlgorithmParameterException("unknown parameter type: ".concat(algorithmParameterSpec.getClass().getName()));
        }
        try {
            interfaceC5227a0.mo307a(interfaceC5238gMo12687d);
        } catch (Exception e2) {
            throw new InvalidAlgorithmParameterException(AbstractC8471a.m17565z(e2, new StringBuilder("cannot initialize MAC: ")));
        }
    }

    @Override // javax.crypto.MacSpi
    public final void engineReset() {
        this.f33667a.reset();
    }

    @Override // javax.crypto.MacSpi
    public final void engineUpdate(byte b9) {
        this.f33667a.mo310d(b9);
    }

    public BaseMac(InterfaceC5227a0 interfaceC5227a0, int i11) {
        this.f33667a = interfaceC5227a0;
    }

    @Override // javax.crypto.MacSpi
    public final void engineUpdate(byte[] bArr, int i11, int i12) {
        this.f33667a.mo311e(i11, i12, bArr);
    }

    public BaseMac(C11592b c11592b) {
        this.f33667a = c11592b;
    }
}
