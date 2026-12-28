package org.bouncycastle.jcajce.provider.asymmetric.p353ec;

import aq.C0726b0;
import c10.AbstractC1333b;
import c10.C1347f1;
import g10.C5027l;
import g10.InterfaceC5016a;
import h00.InterfaceC5256p;
import h00.InterfaceC5263v;
import j10.AbstractC5985a;
import java.security.AlgorithmParameters;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import je.C6146a;
import l00.C6477b0;
import l00.C6479c0;
import l00.C6481d0;
import l00.C6485f0;
import l00.C6489h0;
import l00.C6509t;
import l00.C6512w;
import l00.C6515z;
import org.bouncycastle.jcajce.provider.asymmetric.util.DSABase;
import p004a3.C0076d;

/* JADX INFO: loaded from: classes2.dex */
public class SignatureSpi extends DSABase {

    public static class ecCVCDSA extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecCVCDSA() {
            super(new C6515z(), new C0076d(17), C5027l.f23720b);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecCVCDSA224 extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecCVCDSA224() {
            super(new C6477b0(), new C0076d(17), C5027l.f23720b);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecCVCDSA256 extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecCVCDSA256() {
            super(new C6479c0(), new C0076d(17), C5027l.f23720b);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecCVCDSA384 extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecCVCDSA384() {
            super(new C6481d0(), new C0076d(17), C5027l.f23720b);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecCVCDSA3_224 extends SignatureSpi {
        public ecCVCDSA3_224() {
            super(AbstractC5985a.m13688a(), new C0076d(17), C5027l.f23720b);
        }
    }

    public static class ecCVCDSA3_256 extends SignatureSpi {
        public ecCVCDSA3_256() {
            super(AbstractC5985a.m13689b(), new C0076d(17), C5027l.f23720b);
        }
    }

    public static class ecCVCDSA3_384 extends SignatureSpi {
        public ecCVCDSA3_384() {
            super(AbstractC5985a.m13690c(), new C0076d(17), C5027l.f23720b);
        }
    }

    public static class ecCVCDSA3_512 extends SignatureSpi {
        public ecCVCDSA3_512() {
            super(AbstractC5985a.m13691d(), new C0076d(17), C5027l.f23720b);
        }
    }

    public static class ecCVCDSA512 extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecCVCDSA512() {
            super(new C6485f0(), new C0076d(17), C5027l.f23720b);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecCVCDSANone extends SignatureSpi {
        public ecCVCDSANone() {
            super(new C6509t(), new C0076d(17), C5027l.f23720b);
        }
    }

    public static class ecDSA extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecDSA() {
            super(new C6515z(), new C0076d(17), C5027l.f23721c);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecDSA224 extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecDSA224() {
            super(new C6477b0(), new C0076d(17), C5027l.f23721c);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecDSA256 extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecDSA256() {
            super(new C6479c0(), new C0076d(17), C5027l.f23721c);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecDSA384 extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecDSA384() {
            super(new C6481d0(), new C0076d(17), C5027l.f23721c);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecDSA512 extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecDSA512() {
            super(new C6485f0(), new C0076d(17), C5027l.f23721c);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecDSARipeMD160 extends SignatureSpi {
        public ecDSARipeMD160() {
            super(new C6512w(), new C0076d(17), C5027l.f23721c);
        }
    }

    public static class ecDSASha3_224 extends SignatureSpi {
        public ecDSASha3_224() {
            super(AbstractC5985a.m13688a(), new C0076d(17), C5027l.f23721c);
        }
    }

    public static class ecDSASha3_256 extends SignatureSpi {
        public ecDSASha3_256() {
            super(AbstractC5985a.m13689b(), new C0076d(17), C5027l.f23721c);
        }
    }

    public static class ecDSASha3_384 extends SignatureSpi {
        public ecDSASha3_384() {
            super(AbstractC5985a.m13690c(), new C0076d(17), C5027l.f23721c);
        }
    }

    public static class ecDSASha3_512 extends SignatureSpi {
        public ecDSASha3_512() {
            super(AbstractC5985a.m13691d(), new C0076d(17), C5027l.f23721c);
        }
    }

    public static class ecDSAShake128 extends SignatureSpi {
        public ecDSAShake128() {
            super(new C6489h0(128), new C0076d(new C0726b0(new C6489h0(128)), 17), C5027l.f23721c);
        }
    }

    public static class ecDSAShake256 extends SignatureSpi {
        public ecDSAShake256() {
            super(new C6489h0(256), new C0076d(new C0726b0(new C6489h0(256)), 17), C5027l.f23721c);
        }
    }

    public static class ecDSAnone extends SignatureSpi {
        public ecDSAnone() {
            super(new C6509t(), new C0076d(17), C5027l.f23721c);
        }
    }

    public static class ecDetDSA extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecDetDSA() {
            super(new C6515z(), new C0076d(new C0726b0(new C6515z()), 17), C5027l.f23721c);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecDetDSA224 extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecDetDSA224() {
            super(new C6477b0(), new C0076d(new C0726b0(new C6477b0()), 17), C5027l.f23721c);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecDetDSA256 extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecDetDSA256() {
            super(new C6479c0(), new C0076d(new C0726b0(new C6479c0()), 17), C5027l.f23721c);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecDetDSA384 extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecDetDSA384() {
            super(new C6481d0(), new C0076d(new C0726b0(new C6481d0()), 17), C5027l.f23721c);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecDetDSA512 extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecDetDSA512() {
            super(new C6485f0(), new C0076d(new C0726b0(new C6485f0()), 17), C5027l.f23721c);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecDetDSASha3_224 extends SignatureSpi {
        public ecDetDSASha3_224() {
            super(AbstractC5985a.m13688a(), new C0076d(new C0726b0(AbstractC5985a.m13688a()), 17), C5027l.f23721c);
        }
    }

    public static class ecDetDSASha3_256 extends SignatureSpi {
        public ecDetDSASha3_256() {
            super(AbstractC5985a.m13689b(), new C0076d(new C0726b0(AbstractC5985a.m13689b()), 17), C5027l.f23721c);
        }
    }

    public static class ecDetDSASha3_384 extends SignatureSpi {
        public ecDetDSASha3_384() {
            super(AbstractC5985a.m13690c(), new C0076d(new C0726b0(AbstractC5985a.m13690c()), 17), C5027l.f23721c);
        }
    }

    public static class ecDetDSASha3_512 extends SignatureSpi {
        public ecDetDSASha3_512() {
            super(AbstractC5985a.m13691d(), new C0076d(new C0726b0(AbstractC5985a.m13691d()), 17), C5027l.f23721c);
        }
    }

    public static class ecNR extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecNR() {
            super(new C6515z(), new C6146a(), C5027l.f23721c);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecNR224 extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecNR224() {
            super(new C6477b0(), new C6146a(), C5027l.f23721c);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecNR256 extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecNR256() {
            super(new C6479c0(), new C6146a(), C5027l.f23721c);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecNR384 extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecNR384() {
            super(new C6481d0(), new C6146a(), C5027l.f23721c);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecNR512 extends SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ecNR512() {
            super(new C6485f0(), new C6146a(), C5027l.f23721c);
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ecPlainDSARP160 extends SignatureSpi {
        public ecPlainDSARP160() {
            super(new C6512w(), new C0076d(17), C5027l.f23720b);
        }
    }

    public SignatureSpi(InterfaceC5263v interfaceC5263v, InterfaceC5256p interfaceC5256p, InterfaceC5016a interfaceC5016a) {
        this.f33313a = interfaceC5263v;
        this.f33314b = interfaceC5256p;
        this.f33315c = interfaceC5016a;
    }

    @Override // java.security.SignatureSpi
    public final AlgorithmParameters engineGetParameters() {
        return null;
    }

    @Override // java.security.SignatureSpi
    public final void engineInitSign(PrivateKey privateKey) {
        InterfaceC5256p interfaceC5256p = this.f33314b;
        AbstractC1333b abstractC1333bM16675a = ECUtils.m16675a(privateKey);
        this.f33313a.reset();
        SecureRandom secureRandom = ((java.security.SignatureSpi) this).appRandom;
        if (secureRandom != null) {
            interfaceC5256p.mo208a(true, new C1347f1(abstractC1333bM16675a, secureRandom));
        } else {
            interfaceC5256p.mo208a(true, abstractC1333bM16675a);
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineInitVerify(PublicKey publicKey) {
        AbstractC1333b abstractC1333bM16676b = ECUtils.m16676b(publicKey);
        this.f33313a.reset();
        this.f33314b.mo208a(false, abstractC1333bM16676b);
    }
}
