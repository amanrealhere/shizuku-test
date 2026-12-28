package org.bouncycastle.jcajce.provider.symmetric.util;

import b50.AbstractC1071k;
import c10.AbstractC1348g;
import c10.C1344e1;
import c10.C1388t0;
import h00.AbstractC5233d0;
import h00.EnumC5244j;
import h00.InterfaceC5238g;
import j10.AbstractC5985a;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import l00.C6477b0;
import l00.C6479c0;
import l00.C6481d0;
import l00.C6483e0;
import l00.C6484f;
import l00.C6485f0;
import l00.C6487g0;
import l00.C6491i0;
import l00.C6497l0;
import l00.C6504p;
import l00.C6507r;
import l00.C6512w;
import l00.C6515z;
import q00.C8484n;
import q00.C8485o;
import q00.C8486p;

/* JADX INFO: loaded from: classes2.dex */
public interface PBE {

    public static class Util {
        /* JADX INFO: renamed from: a */
        public static byte[] m16908a(int i11, PBEKeySpec pBEKeySpec) {
            if (i11 == 2) {
                return AbstractC5233d0.m12684a(pBEKeySpec.getPassword());
            }
            if (i11 != 5 && i11 != 4) {
                return AbstractC5233d0.m12685b(pBEKeySpec.getPassword());
            }
            char[] password = pBEKeySpec.getPassword();
            return password != null ? AbstractC1071k.m2679g(password) : new byte[0];
        }

        /* JADX INFO: renamed from: b */
        public static AbstractC5233d0 m16909b(int i11, int i12) {
            if (i11 == 0 || i11 == 4) {
                if (i12 == 0) {
                    int i13 = AbstractC5985a.f26833a;
                    return new C8484n(new C6507r());
                }
                if (i12 == 1) {
                    int i14 = AbstractC5985a.f26833a;
                    return new C8484n(new C6515z());
                }
                if (i12 == 5) {
                    return new C8484n(new C6504p());
                }
                throw new IllegalStateException("PKCS5 scheme 1 only supports MD2, MD5 and SHA1.");
            }
            if (i11 != 1 && i11 != 5) {
                if (i11 != 2) {
                    return new C8484n();
                }
                switch (i12) {
                    case 0:
                        int i15 = AbstractC5985a.f26833a;
                        return new C8485o(new C6507r());
                    case 1:
                        int i16 = AbstractC5985a.f26833a;
                        return new C8485o(new C6515z(EnumC5244j.PRF));
                    case 2:
                        return new C8485o(new C6512w(EnumC5244j.PRF));
                    case 3:
                        return new C8485o(new C6497l0(EnumC5244j.PRF));
                    case 4:
                        int i17 = AbstractC5985a.f26833a;
                        return new C8485o(new C6479c0(EnumC5244j.PRF));
                    case 5:
                        return new C8485o(new C6504p(EnumC5244j.PRF));
                    case 6:
                        return new C8485o(new C6484f(EnumC5244j.PRF));
                    case 7:
                        int i18 = AbstractC5985a.f26833a;
                        return new C8485o(new C6477b0(EnumC5244j.PRF));
                    case 8:
                        int i19 = AbstractC5985a.f26833a;
                        return new C8485o(new C6481d0(EnumC5244j.PRF));
                    case 9:
                        int i21 = AbstractC5985a.f26833a;
                        return new C8485o(new C6485f0(EnumC5244j.PRF));
                    default:
                        throw new IllegalStateException("unknown digest scheme for PBE encryption.");
                }
            }
            switch (i12) {
                case 0:
                    int i22 = AbstractC5985a.f26833a;
                    return new C8486p(new C6507r());
                case 1:
                    int i23 = AbstractC5985a.f26833a;
                    return new C8486p(new C6515z(EnumC5244j.PRF));
                case 2:
                    return new C8486p(new C6512w(EnumC5244j.PRF));
                case 3:
                    return new C8486p(new C6497l0(EnumC5244j.PRF));
                case 4:
                    int i24 = AbstractC5985a.f26833a;
                    return new C8486p(new C6479c0(EnumC5244j.PRF));
                case 5:
                    return new C8486p(new C6504p(EnumC5244j.PRF));
                case 6:
                    return new C8486p(new C6484f(EnumC5244j.PRF));
                case 7:
                    int i25 = AbstractC5985a.f26833a;
                    return new C8486p(new C6477b0(EnumC5244j.PRF));
                case 8:
                    int i26 = AbstractC5985a.f26833a;
                    return new C8486p(new C6481d0(EnumC5244j.PRF));
                case 9:
                    int i27 = AbstractC5985a.f26833a;
                    return new C8486p(new C6485f0(EnumC5244j.PRF));
                case 10:
                    int i28 = AbstractC5985a.f26833a;
                    return new C8486p(new C6483e0(224, EnumC5244j.PRF));
                case 11:
                    int i29 = AbstractC5985a.f26833a;
                    return new C8486p(new C6483e0(256, EnumC5244j.PRF));
                case 12:
                    int i31 = AbstractC5985a.f26833a;
                    return new C8486p(new C6483e0(384, EnumC5244j.PRF));
                case 13:
                    int i32 = AbstractC5985a.f26833a;
                    return new C8486p(new C6483e0(512, EnumC5244j.PRF));
                case 14:
                    return new C8486p(new C6491i0(EnumC5244j.PRF));
                case 15:
                    int i33 = AbstractC5985a.f26833a;
                    return new C8486p(new C6487g0(224, 0));
                case 16:
                    int i34 = AbstractC5985a.f26833a;
                    return new C8486p(new C6487g0(256, 0));
                default:
                    throw new IllegalStateException("unknown digest scheme for PBE PKCS5S2 encryption.");
            }
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC5238g m16910c(PBEKeySpec pBEKeySpec, int i11, int i12, int i13) {
            AbstractC5233d0 abstractC5233d0M16909b = m16909b(i11, i12);
            byte[] bArrM16908a = m16908a(i11, pBEKeySpec);
            abstractC5233d0M16909b.m12704u(pBEKeySpec.getIterationCount(), bArrM16908a, pBEKeySpec.getSalt());
            C1388t0 c1388t0Mo12687d = abstractC5233d0M16909b.mo12687d(i13);
            for (int i14 = 0; i14 != bArrM16908a.length; i14++) {
                bArrM16908a[i14] = 0;
            }
            return c1388t0Mo12687d;
        }

        /* JADX INFO: renamed from: d */
        public static InterfaceC5238g m16911d(PBEKeySpec pBEKeySpec, int i11, int i12, int i13, int i14) {
            AbstractC5233d0 abstractC5233d0M16909b = m16909b(i11, i12);
            byte[] bArrM16908a = m16908a(i11, pBEKeySpec);
            abstractC5233d0M16909b.m12704u(pBEKeySpec.getIterationCount(), bArrM16908a, pBEKeySpec.getSalt());
            InterfaceC5238g interfaceC5238gMo12689f = i14 != 0 ? abstractC5233d0M16909b.mo12689f(i13, i14) : abstractC5233d0M16909b.mo12688e(i13);
            for (int i15 = 0; i15 != bArrM16908a.length; i15++) {
                bArrM16908a[i15] = 0;
            }
            return interfaceC5238gMo12689f;
        }

        /* JADX INFO: renamed from: e */
        public static InterfaceC5238g m16912e(BCPBEKey bCPBEKey, PBEParameterSpec pBEParameterSpec, String str) {
            InterfaceC5238g interfaceC5238gMo12688e;
            int i11 = bCPBEKey.f33637d;
            int i12 = bCPBEKey.f33639f;
            int i13 = bCPBEKey.f33640s;
            BCPBEKey.m16885a(bCPBEKey);
            int i14 = bCPBEKey.f33638e;
            BCPBEKey.m16885a(bCPBEKey);
            AbstractC5233d0 abstractC5233d0M16909b = m16909b(i11, i14);
            abstractC5233d0M16909b.m12704u(pBEParameterSpec.getIterationCount(), bCPBEKey.getEncoded(), pBEParameterSpec.getSalt());
            BCPBEKey.m16885a(bCPBEKey);
            if (i13 != 0) {
                BCPBEKey.m16885a(bCPBEKey);
                BCPBEKey.m16885a(bCPBEKey);
                interfaceC5238gMo12688e = abstractC5233d0M16909b.mo12689f(i12, i13);
            } else {
                BCPBEKey.m16885a(bCPBEKey);
                interfaceC5238gMo12688e = abstractC5233d0M16909b.mo12688e(i12);
            }
            if (str.startsWith("DES")) {
                if (interfaceC5238gMo12688e instanceof C1344e1) {
                    AbstractC1348g.m3050c(((C1388t0) ((C1344e1) interfaceC5238gMo12688e).f5516b).f5653a);
                    return interfaceC5238gMo12688e;
                }
                AbstractC1348g.m3050c(((C1388t0) interfaceC5238gMo12688e).f5653a);
            }
            return interfaceC5238gMo12688e;
        }

        /* JADX INFO: renamed from: f */
        public static InterfaceC5238g m16913f(byte[] bArr, int i11, int i12, int i13, int i14, AlgorithmParameterSpec algorithmParameterSpec, String str) throws InvalidAlgorithmParameterException {
            if (algorithmParameterSpec == null || !(algorithmParameterSpec instanceof PBEParameterSpec)) {
                throw new InvalidAlgorithmParameterException("Need a PBEParameter spec with a PBE key.");
            }
            PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
            AbstractC5233d0 abstractC5233d0M16909b = m16909b(i11, i12);
            abstractC5233d0M16909b.m12704u(pBEParameterSpec.getIterationCount(), bArr, pBEParameterSpec.getSalt());
            InterfaceC5238g interfaceC5238gMo12689f = i14 != 0 ? abstractC5233d0M16909b.mo12689f(i13, i14) : abstractC5233d0M16909b.mo12688e(i13);
            if (str.startsWith("DES")) {
                if (interfaceC5238gMo12689f instanceof C1344e1) {
                    AbstractC1348g.m3050c(((C1388t0) ((C1344e1) interfaceC5238gMo12689f).f5516b).f5653a);
                    return interfaceC5238gMo12689f;
                }
                AbstractC1348g.m3050c(((C1388t0) interfaceC5238gMo12689f).f5653a);
            }
            return interfaceC5238gMo12689f;
        }
    }
}
