package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import c10.C1384s;
import c10.C1399x;
import com.samsung.android.ocr.AbstractC2834b;
import g20.InterfaceC5035b;
import g20.InterfaceC5036c;
import i00.C5590e;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.AlgorithmParameterSpec;
import l00.C6488h;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class KeyAgreementSpi extends BaseAgreementSpi {

    /* JADX INFO: renamed from: h */
    public final String f33059h;

    /* JADX INFO: renamed from: i */
    public C1384s f33060i;

    /* JADX INFO: renamed from: j */
    public final C5590e f33061j;

    /* JADX INFO: renamed from: k */
    public byte[] f33062k;

    public static class ECVKO256 extends KeyAgreementSpi {
        public ECVKO256() {
            super("ECGOST3410-2012-256", new C5590e(new C6488h()));
        }
    }

    public static class ECVKO512 extends KeyAgreementSpi {
        public ECVKO512() {
            super("ECGOST3410-2012-512", new C5590e(new C6488h()));
        }
    }

    public KeyAgreementSpi(String str, C5590e c5590e) {
        super(str, null);
        this.f33059h = str;
        this.f33061j = c5590e;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    /* JADX INFO: renamed from: a */
    public final byte[] mo16660a() {
        return this.f33062k;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    /* JADX INFO: renamed from: b */
    public final void mo16661b(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (key instanceof PrivateKey) {
            if (algorithmParameterSpec != null) {
                throw new InvalidAlgorithmParameterException("No algorithm parameters supported");
            }
            this.f33060i = ((C1399x) ECUtil.m16742b((PrivateKey) key)).f5659b;
            this.f33301c = null;
            throw null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f33059h);
        sb2.append(" key agreement requires ");
        String name = InterfaceC5035b.class.getName();
        sb2.append(name.substring(name.lastIndexOf(46) + 1));
        sb2.append(" for initialisation");
        throw new InvalidKeyException(sb2.toString());
    }

    @Override // javax.crypto.KeyAgreementSpi
    public final Key engineDoPhase(Key key, boolean z9) throws InvalidKeyException {
        C1384s c1384s = this.f33060i;
        String str = this.f33059h;
        if (c1384s == null) {
            throw new IllegalStateException(AbstractC10177l0.m19441g(str, " not initialised."));
        }
        if (!z9) {
            throw new IllegalStateException(AbstractC10177l0.m19441g(str, " can only be between two parties."));
        }
        if (key instanceof PublicKey) {
            PublicKey publicKey = (PublicKey) key;
            try {
                this.f33062k = this.f33061j.m13104a(publicKey instanceof BCECGOST3410_2012PublicKey ? ((BCECGOST3410_2012PublicKey) publicKey).f33048b : ECUtil.m16743c(publicKey));
                return null;
            } catch (Exception e2) {
                throw new InvalidKeyException(AbstractC8471a.m17565z(e2, new StringBuilder("calculation failed: "))) { // from class: org.bouncycastle.jcajce.provider.asymmetric.ecgost12.KeyAgreementSpi.1
                    @Override // java.lang.Throwable
                    public final Throwable getCause() {
                        return e2;
                    }
                };
            }
        }
        StringBuilder sbM8500q = AbstractC2834b.m8500q(str, " key agreement requires ");
        String name = InterfaceC5036c.class.getName();
        sbM8500q.append(name.substring(name.lastIndexOf(46) + 1));
        sbM8500q.append(" for doPhase");
        throw new InvalidKeyException(sbM8500q.toString());
    }
}
