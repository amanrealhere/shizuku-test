package org.bouncycastle.jcajce.provider.asymmetric.p353ec;

import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1384s;
import c10.C1399x;
import c20.AbstractC1509u;
import com.samsung.android.ocr.AbstractC2834b;
import g20.InterfaceC5035b;
import g20.InterfaceC5036c;
import h00.InterfaceC5243i0;
import h00.InterfaceC5261t;
import h00.InterfaceC5263v;
import i00.C5587b;
import i00.C5588c;
import i00.C5589d;
import j10.AbstractC5985a;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.AlgorithmParameterSpec;
import l00.C6477b0;
import l00.C6479c0;
import l00.C6481d0;
import l00.C6485f0;
import l00.C6512w;
import l00.C6515z;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi;
import p306m8.C7238b;
import p403qr.C8626f1;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class KeyAgreementSpi extends BaseAgreementSpi {

    /* JADX INFO: renamed from: h */
    public final String f33005h;

    /* JADX INFO: renamed from: i */
    public C1384s f33006i;

    /* JADX INFO: renamed from: j */
    public final Object f33007j;

    /* JADX INFO: renamed from: k */
    public byte[] f33008k;

    public static class CDHwithSHA1KDFAndSharedInfo extends KeyAgreementSpi {
        public CDHwithSHA1KDFAndSharedInfo() {
            C5587b c5587b = new C5587b(0);
            int i11 = AbstractC5985a.f26833a;
            super("ECCDHwithSHA1KDF", c5587b, new C7238b(new C6515z()));
        }
    }

    public static class CDHwithSHA224KDFAndSharedInfo extends KeyAgreementSpi {
        public CDHwithSHA224KDFAndSharedInfo() {
            C5587b c5587b = new C5587b(0);
            int i11 = AbstractC5985a.f26833a;
            super("ECCDHwithSHA224KDF", c5587b, new C7238b(new C6477b0()));
        }
    }

    public static class CDHwithSHA256KDFAndSharedInfo extends KeyAgreementSpi {
        public CDHwithSHA256KDFAndSharedInfo() {
            C5587b c5587b = new C5587b(0);
            int i11 = AbstractC5985a.f26833a;
            super("ECCDHwithSHA256KDF", c5587b, new C7238b(new C6479c0()));
        }
    }

    public static class CDHwithSHA384KDFAndSharedInfo extends KeyAgreementSpi {
        public CDHwithSHA384KDFAndSharedInfo() {
            C5587b c5587b = new C5587b(0);
            int i11 = AbstractC5985a.f26833a;
            super("ECCDHwithSHA384KDF", c5587b, new C7238b(new C6481d0()));
        }
    }

    public static class CDHwithSHA512KDFAndSharedInfo extends KeyAgreementSpi {
        public CDHwithSHA512KDFAndSharedInfo() {
            C5587b c5587b = new C5587b(0);
            int i11 = AbstractC5985a.f26833a;
            super("ECCDHwithSHA512KDF", c5587b, new C7238b(new C6485f0()));
        }
    }

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DH */
    public static class C7900DH extends KeyAgreementSpi {
        public C7900DH() {
            super("ECDH", new C5587b(1), (InterfaceC5261t) null);
        }
    }

    public static class DHC extends KeyAgreementSpi {
        public DHC() {
            super("ECDHC", new C5587b(0), (InterfaceC5261t) null);
        }
    }

    public static class DHUC extends KeyAgreementSpi {
        public DHUC() {
            super("ECCDHU", new C5588c(), (InterfaceC5261t) null);
        }
    }

    public static class DHUwithSHA1CKDF extends KeyAgreementSpi {
        public DHUwithSHA1CKDF() {
            C5588c c5588c = new C5588c();
            int i11 = AbstractC5985a.f26833a;
            super("ECCDHUwithSHA1CKDF", c5588c, new C8626f1(new C6515z()));
        }
    }

    public static class DHUwithSHA1KDF extends KeyAgreementSpi {
        public DHUwithSHA1KDF() {
            C5588c c5588c = new C5588c();
            int i11 = AbstractC5985a.f26833a;
            super("ECCDHUwithSHA1KDF", c5588c, new C7238b(new C6515z()));
        }
    }

    public static class DHUwithSHA224CKDF extends KeyAgreementSpi {
        public DHUwithSHA224CKDF() {
            C5588c c5588c = new C5588c();
            int i11 = AbstractC5985a.f26833a;
            super("ECCDHUwithSHA224CKDF", c5588c, new C8626f1(new C6477b0()));
        }
    }

    public static class DHUwithSHA224KDF extends KeyAgreementSpi {
        public DHUwithSHA224KDF() {
            C5588c c5588c = new C5588c();
            int i11 = AbstractC5985a.f26833a;
            super("ECCDHUwithSHA224KDF", c5588c, new C7238b(new C6477b0()));
        }
    }

    public static class DHUwithSHA256CKDF extends KeyAgreementSpi {
        public DHUwithSHA256CKDF() {
            C5588c c5588c = new C5588c();
            int i11 = AbstractC5985a.f26833a;
            super("ECCDHUwithSHA256CKDF", c5588c, new C8626f1(new C6479c0()));
        }
    }

    public static class DHUwithSHA256KDF extends KeyAgreementSpi {
        public DHUwithSHA256KDF() {
            C5588c c5588c = new C5588c();
            int i11 = AbstractC5985a.f26833a;
            super("ECCDHUwithSHA256KDF", c5588c, new C7238b(new C6479c0()));
        }
    }

    public static class DHUwithSHA384CKDF extends KeyAgreementSpi {
        public DHUwithSHA384CKDF() {
            C5588c c5588c = new C5588c();
            int i11 = AbstractC5985a.f26833a;
            super("ECCDHUwithSHA384CKDF", c5588c, new C8626f1((InterfaceC5263v) new C6481d0()));
        }
    }

    public static class DHUwithSHA384KDF extends KeyAgreementSpi {
        public DHUwithSHA384KDF() {
            C5588c c5588c = new C5588c();
            int i11 = AbstractC5985a.f26833a;
            super("ECCDHUwithSHA384KDF", c5588c, new C7238b(new C6481d0()));
        }
    }

    public static class DHUwithSHA512CKDF extends KeyAgreementSpi {
        public DHUwithSHA512CKDF() {
            C5588c c5588c = new C5588c();
            int i11 = AbstractC5985a.f26833a;
            super("ECCDHUwithSHA512CKDF", c5588c, new C8626f1((InterfaceC5263v) new C6485f0()));
        }
    }

    public static class DHUwithSHA512KDF extends KeyAgreementSpi {
        public DHUwithSHA512KDF() {
            C5588c c5588c = new C5588c();
            int i11 = AbstractC5985a.f26833a;
            super("ECCDHUwithSHA512KDF", c5588c, new C7238b(new C6485f0()));
        }
    }

    public static class DHwithSHA1CKDF extends KeyAgreementSpi {
        public DHwithSHA1CKDF() {
            C5587b c5587b = new C5587b(0);
            int i11 = AbstractC5985a.f26833a;
            super("ECDHwithSHA1CKDF", c5587b, new C8626f1(new C6515z()));
        }
    }

    public static class DHwithSHA1KDF extends KeyAgreementSpi {
        public DHwithSHA1KDF() {
            C5587b c5587b = new C5587b(1);
            int i11 = AbstractC5985a.f26833a;
            super("ECDHwithSHA1KDF", c5587b, new C7238b(new C6515z()));
        }
    }

    public static class DHwithSHA1KDFAndSharedInfo extends KeyAgreementSpi {
        public DHwithSHA1KDFAndSharedInfo() {
            C5587b c5587b = new C5587b(1);
            int i11 = AbstractC5985a.f26833a;
            super("ECDHwithSHA1KDF", c5587b, new C7238b(new C6515z()));
        }
    }

    public static class DHwithSHA224KDFAndSharedInfo extends KeyAgreementSpi {
        public DHwithSHA224KDFAndSharedInfo() {
            C5587b c5587b = new C5587b(1);
            int i11 = AbstractC5985a.f26833a;
            super("ECDHwithSHA224KDF", c5587b, new C7238b(new C6477b0()));
        }
    }

    public static class DHwithSHA256CKDF extends KeyAgreementSpi {
        public DHwithSHA256CKDF() {
            C5587b c5587b = new C5587b(0);
            int i11 = AbstractC5985a.f26833a;
            super("ECDHwithSHA256CKDF", c5587b, new C8626f1(new C6479c0()));
        }
    }

    public static class DHwithSHA256KDFAndSharedInfo extends KeyAgreementSpi {
        public DHwithSHA256KDFAndSharedInfo() {
            C5587b c5587b = new C5587b(1);
            int i11 = AbstractC5985a.f26833a;
            super("ECDHwithSHA256KDF", c5587b, new C7238b(new C6479c0()));
        }
    }

    public static class DHwithSHA384CKDF extends KeyAgreementSpi {
        public DHwithSHA384CKDF() {
            C5587b c5587b = new C5587b(0);
            int i11 = AbstractC5985a.f26833a;
            super("ECDHwithSHA384CKDF", c5587b, new C8626f1((InterfaceC5263v) new C6481d0()));
        }
    }

    public static class DHwithSHA384KDFAndSharedInfo extends KeyAgreementSpi {
        public DHwithSHA384KDFAndSharedInfo() {
            C5587b c5587b = new C5587b(1);
            int i11 = AbstractC5985a.f26833a;
            super("ECDHwithSHA384KDF", c5587b, new C7238b(new C6481d0()));
        }
    }

    public static class DHwithSHA512CKDF extends KeyAgreementSpi {
        public DHwithSHA512CKDF() {
            C5587b c5587b = new C5587b(0);
            int i11 = AbstractC5985a.f26833a;
            super("ECDHwithSHA512CKDF", c5587b, new C8626f1((InterfaceC5263v) new C6485f0()));
        }
    }

    public static class DHwithSHA512KDFAndSharedInfo extends KeyAgreementSpi {
        public DHwithSHA512KDFAndSharedInfo() {
            C5587b c5587b = new C5587b(1);
            int i11 = AbstractC5985a.f26833a;
            super("ECDHwithSHA512KDF", c5587b, new C7238b(new C6485f0()));
        }
    }

    public static class ECKAEGwithRIPEMD160KDF extends KeyAgreementSpi {
        public ECKAEGwithRIPEMD160KDF() {
            super("ECKAEGwithRIPEMD160KDF", new C5587b(1), new C7238b(new C6512w()));
        }
    }

    public static class ECKAEGwithSHA1KDF extends KeyAgreementSpi {
        public ECKAEGwithSHA1KDF() {
            C5587b c5587b = new C5587b(1);
            int i11 = AbstractC5985a.f26833a;
            super("ECKAEGwithSHA1KDF", c5587b, new C7238b(new C6515z()));
        }
    }

    public static class ECKAEGwithSHA224KDF extends KeyAgreementSpi {
        public ECKAEGwithSHA224KDF() {
            C5587b c5587b = new C5587b(1);
            int i11 = AbstractC5985a.f26833a;
            super("ECKAEGwithSHA224KDF", c5587b, new C7238b(new C6477b0()));
        }
    }

    public static class ECKAEGwithSHA256KDF extends KeyAgreementSpi {
        public ECKAEGwithSHA256KDF() {
            C5587b c5587b = new C5587b(1);
            int i11 = AbstractC5985a.f26833a;
            super("ECKAEGwithSHA256KDF", c5587b, new C7238b(new C6479c0()));
        }
    }

    public static class ECKAEGwithSHA384KDF extends KeyAgreementSpi {
        public ECKAEGwithSHA384KDF() {
            C5587b c5587b = new C5587b(1);
            int i11 = AbstractC5985a.f26833a;
            super("ECKAEGwithSHA384KDF", c5587b, new C7238b(new C6481d0()));
        }
    }

    public static class ECKAEGwithSHA512KDF extends KeyAgreementSpi {
        public ECKAEGwithSHA512KDF() {
            C5587b c5587b = new C5587b(1);
            int i11 = AbstractC5985a.f26833a;
            super("ECKAEGwithSHA512KDF", c5587b, new C7238b(new C6485f0()));
        }
    }

    public static class MQV extends KeyAgreementSpi {
        public MQV() {
            super("ECMQV", new C5589d(), (InterfaceC5261t) null);
        }
    }

    public static class MQVwithSHA1CKDF extends KeyAgreementSpi {
        public MQVwithSHA1CKDF() {
            C5589d c5589d = new C5589d();
            int i11 = AbstractC5985a.f26833a;
            super("ECMQVwithSHA1CKDF", c5589d, new C8626f1(new C6515z()));
        }
    }

    public static class MQVwithSHA1KDF extends KeyAgreementSpi {
        public MQVwithSHA1KDF() {
            C5589d c5589d = new C5589d();
            int i11 = AbstractC5985a.f26833a;
            super("ECMQVwithSHA1KDF", c5589d, new C7238b(new C6515z()));
        }
    }

    public static class MQVwithSHA1KDFAndSharedInfo extends KeyAgreementSpi {
        public MQVwithSHA1KDFAndSharedInfo() {
            C5589d c5589d = new C5589d();
            int i11 = AbstractC5985a.f26833a;
            super("ECMQVwithSHA1KDF", c5589d, new C7238b(new C6515z()));
        }
    }

    public static class MQVwithSHA224CKDF extends KeyAgreementSpi {
        public MQVwithSHA224CKDF() {
            C5589d c5589d = new C5589d();
            int i11 = AbstractC5985a.f26833a;
            super("ECMQVwithSHA224CKDF", c5589d, new C8626f1(new C6477b0()));
        }
    }

    public static class MQVwithSHA224KDF extends KeyAgreementSpi {
        public MQVwithSHA224KDF() {
            C5589d c5589d = new C5589d();
            int i11 = AbstractC5985a.f26833a;
            super("ECMQVwithSHA224KDF", c5589d, new C7238b(new C6477b0()));
        }
    }

    public static class MQVwithSHA224KDFAndSharedInfo extends KeyAgreementSpi {
        public MQVwithSHA224KDFAndSharedInfo() {
            C5589d c5589d = new C5589d();
            int i11 = AbstractC5985a.f26833a;
            super("ECMQVwithSHA224KDF", c5589d, new C7238b(new C6477b0()));
        }
    }

    public static class MQVwithSHA256CKDF extends KeyAgreementSpi {
        public MQVwithSHA256CKDF() {
            C5589d c5589d = new C5589d();
            int i11 = AbstractC5985a.f26833a;
            super("ECMQVwithSHA256CKDF", c5589d, new C8626f1(new C6479c0()));
        }
    }

    public static class MQVwithSHA256KDF extends KeyAgreementSpi {
        public MQVwithSHA256KDF() {
            C5589d c5589d = new C5589d();
            int i11 = AbstractC5985a.f26833a;
            super("ECMQVwithSHA256KDF", c5589d, new C7238b(new C6479c0()));
        }
    }

    public static class MQVwithSHA256KDFAndSharedInfo extends KeyAgreementSpi {
        public MQVwithSHA256KDFAndSharedInfo() {
            C5589d c5589d = new C5589d();
            int i11 = AbstractC5985a.f26833a;
            super("ECMQVwithSHA256KDF", c5589d, new C7238b(new C6479c0()));
        }
    }

    public static class MQVwithSHA384CKDF extends KeyAgreementSpi {
        public MQVwithSHA384CKDF() {
            C5589d c5589d = new C5589d();
            int i11 = AbstractC5985a.f26833a;
            super("ECMQVwithSHA384CKDF", c5589d, new C8626f1((InterfaceC5263v) new C6481d0()));
        }
    }

    public static class MQVwithSHA384KDF extends KeyAgreementSpi {
        public MQVwithSHA384KDF() {
            C5589d c5589d = new C5589d();
            int i11 = AbstractC5985a.f26833a;
            super("ECMQVwithSHA384KDF", c5589d, new C7238b(new C6481d0()));
        }
    }

    public static class MQVwithSHA384KDFAndSharedInfo extends KeyAgreementSpi {
        public MQVwithSHA384KDFAndSharedInfo() {
            C5589d c5589d = new C5589d();
            int i11 = AbstractC5985a.f26833a;
            super("ECMQVwithSHA384KDF", c5589d, new C7238b(new C6481d0()));
        }
    }

    public static class MQVwithSHA512CKDF extends KeyAgreementSpi {
        public MQVwithSHA512CKDF() {
            C5589d c5589d = new C5589d();
            int i11 = AbstractC5985a.f26833a;
            super("ECMQVwithSHA512CKDF", c5589d, new C8626f1((InterfaceC5263v) new C6485f0()));
        }
    }

    public static class MQVwithSHA512KDF extends KeyAgreementSpi {
        public MQVwithSHA512KDF() {
            C5589d c5589d = new C5589d();
            int i11 = AbstractC5985a.f26833a;
            super("ECMQVwithSHA512KDF", c5589d, new C7238b(new C6485f0()));
        }
    }

    public static class MQVwithSHA512KDFAndSharedInfo extends KeyAgreementSpi {
        public MQVwithSHA512KDFAndSharedInfo() {
            C5589d c5589d = new C5589d();
            int i11 = AbstractC5985a.f26833a;
            super("ECMQVwithSHA512KDF", c5589d, new C7238b(new C6485f0()));
        }
    }

    public KeyAgreementSpi(String str, InterfaceC5243i0 interfaceC5243i0, InterfaceC5261t interfaceC5261t) {
        super(str, interfaceC5261t);
        this.f33005h = str;
        this.f33007j = interfaceC5243i0;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    /* JADX INFO: renamed from: a */
    public final byte[] mo16660a() {
        return AbstractC1064d.m2647h(this.f33008k);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    /* JADX INFO: renamed from: b */
    public final void mo16661b(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (algorithmParameterSpec != null) {
            throw new InvalidAlgorithmParameterException("No algorithm parameters supported");
        }
        Object obj = this.f33007j;
        boolean z9 = obj instanceof C5589d;
        String str = this.f33005h;
        if (z9) {
            StringBuilder sbM8500q = AbstractC2834b.m8500q(str, " key agreement requires ");
            String name = AbstractC1509u.class.getName();
            sbM8500q.append(name.substring(name.lastIndexOf(46) + 1));
            sbM8500q.append(" for initialisation");
            throw new InvalidAlgorithmParameterException(sbM8500q.toString());
        }
        if (key instanceof PrivateKey) {
            C1399x c1399x = (C1399x) ECUtils.m16675a((PrivateKey) key);
            this.f33006i = c1399x.f5659b;
            this.f33301c = null;
            ((InterfaceC5243i0) obj).mo12714a(c1399x);
            return;
        }
        StringBuilder sbM8500q2 = AbstractC2834b.m8500q(str, " key agreement requires ");
        String name2 = InterfaceC5035b.class.getName();
        sbM8500q2.append(name2.substring(name2.lastIndexOf(46) + 1));
        sbM8500q2.append(" for initialisation");
        throw new InvalidKeyException(sbM8500q2.toString());
    }

    @Override // javax.crypto.KeyAgreementSpi
    public final Key engineDoPhase(Key key, boolean z9) throws InvalidKeyException {
        C1384s c1384s = this.f33006i;
        String str = this.f33005h;
        if (c1384s == null) {
            throw new IllegalStateException(AbstractC10177l0.m19441g(str, " not initialised."));
        }
        if (!z9) {
            throw new IllegalStateException(AbstractC10177l0.m19441g(str, " can only be between two parties."));
        }
        Object obj = this.f33007j;
        if (obj instanceof C5589d) {
            throw null;
        }
        if (obj instanceof C5588c) {
            throw null;
        }
        if (!(key instanceof PublicKey)) {
            StringBuilder sbM8500q = AbstractC2834b.m8500q(str, " key agreement requires ");
            String name = InterfaceC5036c.class.getName();
            sbM8500q.append(name.substring(name.lastIndexOf(46) + 1));
            sbM8500q.append(" for doPhase");
            throw new InvalidKeyException(sbM8500q.toString());
        }
        AbstractC1333b abstractC1333bM16676b = ECUtils.m16676b((PublicKey) key);
        try {
            if (!(obj instanceof InterfaceC5243i0)) {
                ((C5588c) obj).getClass();
                AbstractC2834b.m8509z(abstractC1333bM16676b);
                throw null;
            }
            InterfaceC5243i0 interfaceC5243i0 = (InterfaceC5243i0) obj;
            byte[] bArr = new byte[interfaceC5243i0.mo12716c()];
            this.f33008k = bArr;
            interfaceC5243i0.mo12715b(abstractC1333bM16676b, bArr, 0);
            return null;
        } catch (Exception e2) {
            throw new InvalidKeyException(AbstractC8471a.m17565z(e2, new StringBuilder("calculation failed: "))) { // from class: org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi.1
                @Override // java.lang.Throwable
                public final Throwable getCause() {
                    return e2;
                }
            };
        }
    }

    public KeyAgreementSpi(String str, C5588c c5588c, InterfaceC5261t interfaceC5261t) {
        super(str, interfaceC5261t);
        this.f33005h = str;
        this.f33007j = c5588c;
    }
}
