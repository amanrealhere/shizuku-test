package org.bouncycastle.jcajce.provider.symmetric;

import c20.C1512x;
import com.samsung.android.ocr.AbstractC2834b;
import h00.EnumC5241h0;
import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.KeySpec;
import java.util.HashMap;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.symmetric.util.PBE;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;
import p410qz.AbstractC8792t;
import p410qz.C8783q;
import p514vz.InterfaceC10888a;
import p536wz.InterfaceC11575d;
import p599yz.C12913l;
import p599yz.InterfaceC12916o;
import tz.InterfaceC9928a;
import uz.InterfaceC10491b;
import y10.C12232e;

/* JADX INFO: loaded from: classes2.dex */
public class PBEPBKDF2 {

    /* JADX INFO: renamed from: a */
    public static final HashMap f33592a;

    public static class AlgParams extends BaseAlgorithmParameters {

        /* JADX INFO: renamed from: a */
        public C12913l f33593a;

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public final AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
            if (cls == PBEParameterSpec.class || cls == AlgorithmParameterSpec.class) {
                return new PBEParameterSpec(this.f33593a.m22405t(), this.f33593a.f47709b.m17999D().intValue());
            }
            throw new InvalidParameterSpecException("unknown parameter spec passed to PBKDF2 PBE parameters object.");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            try {
                return this.f33593a.m18007m("DER");
            } catch (IOException e2) {
                throw new RuntimeException("Oooops! " + e2.toString());
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (!(algorithmParameterSpec instanceof PBEParameterSpec)) {
                throw new InvalidParameterSpecException("PBEParameterSpec required to initialise a PBKDF2 PBE parameters algorithm parameters object");
            }
            PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
            this.f33593a = new C12913l(pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount(), 0, null);
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "PBKDF2 Parameters";
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) {
            if (BaseAlgorithmParameters.m16888a(str)) {
                return engineGetEncoded();
            }
            return null;
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) {
            this.f33593a = C12913l.m22402q(AbstractC8792t.m18030y(bArr));
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            if (!BaseAlgorithmParameters.m16888a(str)) {
                throw new IOException("Unknown parameters format in PBKDF2 parameters object");
            }
            engineInit(bArr);
        }
    }

    public static class BasePBKDF2 extends BaseSecretKeyFactory {

        /* JADX INFO: renamed from: c */
        public final int f33594c;

        /* JADX INFO: renamed from: d */
        public final int f33595d;

        public BasePBKDF2(int i11, int i12) {
            super("PBKDF2", InterfaceC12916o.f47770j1);
            this.f33594c = i11;
            this.f33595d = i12;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory, javax.crypto.SecretKeyFactorySpi
        public final SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            if (!(keySpec instanceof PBEKeySpec)) {
                throw new InvalidKeySpecException("Invalid KeySpec");
            }
            PBEKeySpec pBEKeySpec = (PBEKeySpec) keySpec;
            byte[] salt = pBEKeySpec.getSalt();
            int i11 = this.f33594c;
            if (salt == null) {
                return new C12232e(pBEKeySpec.getPassword(), i11 == 1 ? EnumC5241h0.ASCII : EnumC5241h0.UTF8);
            }
            if (pBEKeySpec.getIterationCount() <= 0) {
                throw new InvalidKeySpecException("positive iteration count required: " + pBEKeySpec.getIterationCount());
            }
            if (pBEKeySpec.getKeyLength() <= 0) {
                throw new InvalidKeySpecException("positive key length required: " + pBEKeySpec.getKeyLength());
            }
            if (pBEKeySpec.getPassword().length == 0) {
                throw new IllegalArgumentException("password empty");
            }
            if (!(pBEKeySpec instanceof C1512x)) {
                int keyLength = pBEKeySpec.getKeyLength();
                int i12 = this.f33595d;
                return new BCPBEKey(this.f33668a, this.f33669b, this.f33594c, i12, keyLength, -1, pBEKeySpec, PBE.Util.m16910c(pBEKeySpec, i11, i12, keyLength));
            }
            C8783q c8783q = ((C1512x) pBEKeySpec).f6065a.f21996a;
            Integer num = (Integer) PBEPBKDF2.f33592a.get(c8783q);
            if (num == null) {
                throw new InvalidKeySpecException(AbstractC2834b.m8495l("Invalid KeySpec: unknown PRF algorithm ", c8783q));
            }
            int iIntValue = num.intValue();
            int keyLength2 = pBEKeySpec.getKeyLength();
            return new BCPBEKey(this.f33668a, this.f33669b, this.f33594c, iIntValue, keyLength2, -1, pBEKeySpec, PBE.Util.m16910c(pBEKeySpec, i11, iIntValue, keyLength2));
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33596a = PBEPBKDF2.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33596a;
            StringBuilder sbM14172p = AbstractC6317a.m14172p(str, "$AlgParams", configurableProvider, "AlgorithmParameters.PBKDF2", "Alg.Alias.AlgorithmParameters.");
            C8783q c8783q = InterfaceC12916o.f47770j1;
            AbstractC6317a.m14179w(sbM14172p, c8783q, configurableProvider, "PBKDF2");
            configurableProvider.mo16803e("SecretKeyFactory.PBKDF2", str.concat("$PBKDF2withUTF8"));
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBKDF2WITHHMACSHA1", "PBKDF2");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBKDF2WITHHMACSHA1ANDUTF8", "PBKDF2");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory." + c8783q, "PBKDF2");
            configurableProvider.mo16803e("SecretKeyFactory.PBKDF2WITHASCII", str.concat("$PBKDF2with8BIT"));
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBKDF2WITH8BIT", "PBKDF2WITHASCII");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBKDF2WITHHMACSHA1AND8BIT", "PBKDF2WITHASCII");
            configurableProvider.mo16803e("SecretKeyFactory.PBKDF2WITHHMACSHA256", AbstractC6317a.m14168l(str, "$PBKDF2withSHA224", configurableProvider, "SecretKeyFactory.PBKDF2WITHHMACSHA224", "$PBKDF2withSHA256"));
            configurableProvider.mo16803e("SecretKeyFactory.PBKDF2WITHHMACSHA512", AbstractC6317a.m14168l(str, "$PBKDF2withSHA384", configurableProvider, "SecretKeyFactory.PBKDF2WITHHMACSHA384", "$PBKDF2withSHA512"));
            configurableProvider.mo16803e("SecretKeyFactory.PBKDF2WITHHMACSHA512-256", AbstractC6317a.m14168l(str, "$PBKDF2withSHA512_224", configurableProvider, "SecretKeyFactory.PBKDF2WITHHMACSHA512-224", "$PBKDF2withSHA512_256"));
            configurableProvider.mo16803e("SecretKeyFactory.PBKDF2WITHHMACSHA3-256", AbstractC6317a.m14168l(str, "$PBKDF2withSHA3_224", configurableProvider, "SecretKeyFactory.PBKDF2WITHHMACSHA3-224", "$PBKDF2withSHA3_256"));
            configurableProvider.mo16803e("SecretKeyFactory.PBKDF2WITHHMACSHA3-512", AbstractC6317a.m14168l(str, "$PBKDF2withSHA3_384", configurableProvider, "SecretKeyFactory.PBKDF2WITHHMACSHA3-384", "$PBKDF2withSHA3_512"));
            configurableProvider.mo16803e("SecretKeyFactory.PBKDF2WITHHMACSM3", AbstractC6317a.m14168l(str, "$PBKDF2withGOST3411", configurableProvider, "SecretKeyFactory.PBKDF2WITHHMACGOST3411", "$PBKDF2withSM3"));
        }
    }

    public static class PBKDF2with8BIT extends BasePBKDF2 {
        public PBKDF2with8BIT() {
            super(1, 1);
        }
    }

    public static class PBKDF2withGOST3411 extends BasePBKDF2 {
        public PBKDF2withGOST3411() {
            super(5, 6);
        }
    }

    public static class PBKDF2withSHA224 extends BasePBKDF2 {
        public PBKDF2withSHA224() {
            super(5, 7);
        }
    }

    public static class PBKDF2withSHA256 extends BasePBKDF2 {
        public PBKDF2withSHA256() {
            super(5, 4);
        }
    }

    public static class PBKDF2withSHA384 extends BasePBKDF2 {
        public PBKDF2withSHA384() {
            super(5, 8);
        }
    }

    public static class PBKDF2withSHA3_224 extends BasePBKDF2 {
        public PBKDF2withSHA3_224() {
            super(5, 10);
        }
    }

    public static class PBKDF2withSHA3_256 extends BasePBKDF2 {
        public PBKDF2withSHA3_256() {
            super(5, 11);
        }
    }

    public static class PBKDF2withSHA3_384 extends BasePBKDF2 {
        public PBKDF2withSHA3_384() {
            super(5, 12);
        }
    }

    public static class PBKDF2withSHA3_512 extends BasePBKDF2 {
        public PBKDF2withSHA3_512() {
            super(5, 13);
        }
    }

    public static class PBKDF2withSHA512 extends BasePBKDF2 {
        public PBKDF2withSHA512() {
            super(5, 9);
        }
    }

    public static class PBKDF2withSHA512_224 extends BasePBKDF2 {
        public PBKDF2withSHA512_224() {
            super(5, 15);
        }
    }

    public static class PBKDF2withSHA512_256 extends BasePBKDF2 {
        public PBKDF2withSHA512_256() {
            super(5, 16);
        }
    }

    public static class PBKDF2withSM3 extends BasePBKDF2 {
        public PBKDF2withSM3() {
            super(5, 14);
        }
    }

    public static class PBKDF2withUTF8 extends BasePBKDF2 {
        public PBKDF2withUTF8() {
            super(5, 1);
        }
    }

    static {
        HashMap map = new HashMap();
        f33592a = map;
        map.put(InterfaceC9928a.f40634b, 6);
        map.put(InterfaceC12916o.f47779s1, 1);
        map.put(InterfaceC12916o.f47781u1, 4);
        map.put(InterfaceC12916o.f47780t1, 7);
        map.put(InterfaceC12916o.f47782v1, 8);
        map.put(InterfaceC12916o.f47783w1, 9);
        map.put(InterfaceC12916o.f47784x1, 15);
        map.put(InterfaceC12916o.f47785y1, 16);
        map.put(InterfaceC11575d.f44777n, 11);
        map.put(InterfaceC11575d.f44775m, 10);
        map.put(InterfaceC11575d.f44779o, 12);
        map.put(InterfaceC11575d.f44781p, 13);
        map.put(InterfaceC10888a.f43398d, 2);
        map.put(InterfaceC10491b.f41970v, 14);
    }
}
