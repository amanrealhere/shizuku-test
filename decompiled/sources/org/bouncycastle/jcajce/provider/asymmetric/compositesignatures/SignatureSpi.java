package org.bouncycastle.jcajce.provider.asymmetric.compositesignatures;

import b50.AbstractC1064d;
import c20.C1491c;
import c50.AbstractC1559c;
import com.samsung.android.security.keystore.AttestationUtils;
import d20.C3821a;
import d20.C3824d;
import f00.C4469b;
import f00.C4478f0;
import h00.InterfaceC5263v;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.AccessController;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import l00.C6479c0;
import l00.C6485f0;
import l00.C6489h0;
import p410qz.C8783q;
import p514vz.InterfaceC10888a;
import p536wz.InterfaceC11575d;
import y10.C12228a;
import y10.C12229b;
import z10.InterfaceC12962a;

/* JADX INFO: loaded from: classes2.dex */
public class SignatureSpi extends java.security.SignatureSpi {

    /* JADX INFO: renamed from: m */
    public static final byte[] f32863m = AbstractC1559c.m3436a("436f6d706f73697465416c676f726974686d5369676e61747572657332303235");

    /* JADX INFO: renamed from: n */
    public static final LinkedHashMap f32864n;

    /* JADX INFO: renamed from: o */
    public static final HashMap f32865o;

    /* JADX INFO: renamed from: a */
    public Key f32866a;

    /* JADX INFO: renamed from: b */
    public final boolean f32867b;

    /* JADX INFO: renamed from: c */
    public C8783q f32868c;

    /* JADX INFO: renamed from: d */
    public String[] f32869d;

    /* JADX INFO: renamed from: e */
    public Signature[] f32870e;

    /* JADX INFO: renamed from: f */
    public byte[] f32871f;

    /* JADX INFO: renamed from: g */
    public InterfaceC5263v f32872g;

    /* JADX INFO: renamed from: i */
    public InterfaceC5263v f32874i;

    /* JADX INFO: renamed from: j */
    public C1491c f32875j;

    /* JADX INFO: renamed from: h */
    public final C3821a f32873h = new C3821a();

    /* JADX INFO: renamed from: k */
    public AlgorithmParameters f32876k = null;

    /* JADX INFO: renamed from: l */
    public boolean f32877l = true;

    public static final class COMPOSITE extends SignatureSpi {
        public COMPOSITE() {
            super(null, null, false);
        }
    }

    public static final class ErasableOutputStream extends ByteArrayOutputStream {
    }

    public static final class MLDSA44_ECDSA_P256_SHA256 extends SignatureSpi {
        public MLDSA44_ECDSA_P256_SHA256() {
            super(InterfaceC10888a.f43405k, new C6479c0(), false);
        }
    }

    public static final class MLDSA44_ECDSA_P256_SHA256_PREHASH extends SignatureSpi {
        public MLDSA44_ECDSA_P256_SHA256_PREHASH() {
            super(InterfaceC10888a.f43405k, new C6479c0(), true);
        }
    }

    public static final class MLDSA44_Ed25519_SHA512 extends SignatureSpi {
        public MLDSA44_Ed25519_SHA512() {
            super(InterfaceC10888a.f43404j, new C6485f0(), false);
        }
    }

    public static final class MLDSA44_Ed25519_SHA512_PREHASH extends SignatureSpi {
        public MLDSA44_Ed25519_SHA512_PREHASH() {
            super(InterfaceC10888a.f43404j, new C6485f0(), true);
        }
    }

    public static final class MLDSA44_RSA2048_PKCS15_SHA256 extends SignatureSpi {
        public MLDSA44_RSA2048_PKCS15_SHA256() {
            super(InterfaceC10888a.f43403i, new C6479c0(), false);
        }
    }

    public static final class MLDSA44_RSA2048_PKCS15_SHA256_PREHASH extends SignatureSpi {
        public MLDSA44_RSA2048_PKCS15_SHA256_PREHASH() {
            super(InterfaceC10888a.f43403i, new C6479c0(), true);
        }
    }

    public static final class MLDSA44_RSA2048_PSS_SHA256 extends SignatureSpi {
        public MLDSA44_RSA2048_PSS_SHA256() {
            super(InterfaceC10888a.f43402h, new C6479c0(), false);
        }
    }

    public static final class MLDSA44_RSA2048_PSS_SHA256_PREHASH extends SignatureSpi {
        public MLDSA44_RSA2048_PSS_SHA256_PREHASH() {
            super(InterfaceC10888a.f43402h, new C6479c0(), true);
        }
    }

    public static final class MLDSA65_ECDSA_P256_SHA512 extends SignatureSpi {
        public MLDSA65_ECDSA_P256_SHA512() {
            super(InterfaceC10888a.f43410p, new C6485f0(), false);
        }
    }

    public static final class MLDSA65_ECDSA_P256_SHA512_PREHASH extends SignatureSpi {
        public MLDSA65_ECDSA_P256_SHA512_PREHASH() {
            super(InterfaceC10888a.f43410p, new C6485f0(), true);
        }
    }

    public static final class MLDSA65_ECDSA_P384_SHA512 extends SignatureSpi {
        public MLDSA65_ECDSA_P384_SHA512() {
            super(InterfaceC10888a.f43411q, new C6485f0(), false);
        }
    }

    public static final class MLDSA65_ECDSA_P384_SHA512_PREHASH extends SignatureSpi {
        public MLDSA65_ECDSA_P384_SHA512_PREHASH() {
            super(InterfaceC10888a.f43411q, new C6485f0(), true);
        }
    }

    public static final class MLDSA65_ECDSA_brainpoolP256r1_SHA512 extends SignatureSpi {
        public MLDSA65_ECDSA_brainpoolP256r1_SHA512() {
            super(InterfaceC10888a.f43412r, new C6485f0(), false);
        }
    }

    public static final class MLDSA65_ECDSA_brainpoolP256r1_SHA512_PREHASH extends SignatureSpi {
        public MLDSA65_ECDSA_brainpoolP256r1_SHA512_PREHASH() {
            super(InterfaceC10888a.f43412r, new C6485f0(), true);
        }
    }

    public static final class MLDSA65_Ed25519_SHA512 extends SignatureSpi {
        public MLDSA65_Ed25519_SHA512() {
            super(InterfaceC10888a.f43413s, new C6485f0(), false);
        }
    }

    public static final class MLDSA65_Ed25519_SHA512_PREHASH extends SignatureSpi {
        public MLDSA65_Ed25519_SHA512_PREHASH() {
            super(InterfaceC10888a.f43413s, new C6485f0(), true);
        }
    }

    public static final class MLDSA65_RSA3072_PKCS15_SHA512 extends SignatureSpi {
        public MLDSA65_RSA3072_PKCS15_SHA512() {
            super(InterfaceC10888a.f43407m, new C6485f0(), false);
        }
    }

    public static final class MLDSA65_RSA3072_PKCS15_SHA512_PREHASH extends SignatureSpi {
        public MLDSA65_RSA3072_PKCS15_SHA512_PREHASH() {
            super(InterfaceC10888a.f43407m, new C6485f0(), true);
        }
    }

    public static final class MLDSA65_RSA3072_PSS_SHA512 extends SignatureSpi {
        public MLDSA65_RSA3072_PSS_SHA512() {
            super(InterfaceC10888a.f43406l, new C6485f0(), false);
        }
    }

    public static final class MLDSA65_RSA3072_PSS_SHA512_PREHASH extends SignatureSpi {
        public MLDSA65_RSA3072_PSS_SHA512_PREHASH() {
            super(InterfaceC10888a.f43406l, new C6485f0(), true);
        }
    }

    public static final class MLDSA65_RSA4096_PKCS15_SHA512 extends SignatureSpi {
        public MLDSA65_RSA4096_PKCS15_SHA512() {
            super(InterfaceC10888a.f43409o, new C6485f0(), false);
        }
    }

    public static final class MLDSA65_RSA4096_PKCS15_SHA512_PREHASH extends SignatureSpi {
        public MLDSA65_RSA4096_PKCS15_SHA512_PREHASH() {
            super(InterfaceC10888a.f43409o, new C6485f0(), true);
        }
    }

    public static final class MLDSA65_RSA4096_PSS_SHA512 extends SignatureSpi {
        public MLDSA65_RSA4096_PSS_SHA512() {
            super(InterfaceC10888a.f43408n, new C6485f0(), false);
        }
    }

    public static final class MLDSA65_RSA4096_PSS_SHA512_PREHASH extends SignatureSpi {
        public MLDSA65_RSA4096_PSS_SHA512_PREHASH() {
            super(InterfaceC10888a.f43408n, new C6485f0(), true);
        }
    }

    public static final class MLDSA87_ECDSA_P384_SHA512 extends SignatureSpi {
        public MLDSA87_ECDSA_P384_SHA512() {
            super(InterfaceC10888a.f43414t, new C6485f0(), false);
        }
    }

    public static final class MLDSA87_ECDSA_P384_SHA512_PREHASH extends SignatureSpi {
        public MLDSA87_ECDSA_P384_SHA512_PREHASH() {
            super(InterfaceC10888a.f43414t, new C6485f0(), true);
        }
    }

    public static final class MLDSA87_ECDSA_P521_SHA512 extends SignatureSpi {
        public MLDSA87_ECDSA_P521_SHA512() {
            super(InterfaceC10888a.f43419y, new C6485f0(), false);
        }
    }

    public static final class MLDSA87_ECDSA_P521_SHA512_PREHASH extends SignatureSpi {
        public MLDSA87_ECDSA_P521_SHA512_PREHASH() {
            super(InterfaceC10888a.f43419y, new C6485f0(), true);
        }
    }

    public static final class MLDSA87_ECDSA_brainpoolP384r1_SHA512 extends SignatureSpi {
        public MLDSA87_ECDSA_brainpoolP384r1_SHA512() {
            super(InterfaceC10888a.f43415u, new C6485f0(), false);
        }
    }

    public static final class MLDSA87_ECDSA_brainpoolP384r1_SHA512_PREHASH extends SignatureSpi {
        public MLDSA87_ECDSA_brainpoolP384r1_SHA512_PREHASH() {
            super(InterfaceC10888a.f43415u, new C6485f0(), true);
        }
    }

    public static final class MLDSA87_Ed448_SHAKE256 extends SignatureSpi {
        public MLDSA87_Ed448_SHAKE256() {
            super(InterfaceC10888a.f43416v, new C6489h0(256), false);
        }
    }

    public static final class MLDSA87_Ed448_SHAKE256_PREHASH extends SignatureSpi {
        public MLDSA87_Ed448_SHAKE256_PREHASH() {
            super(InterfaceC10888a.f43416v, new C6489h0(256), true);
        }
    }

    public static final class MLDSA87_RSA3072_PSS_SHA512 extends SignatureSpi {
        public MLDSA87_RSA3072_PSS_SHA512() {
            super(InterfaceC10888a.f43417w, new C6485f0(), false);
        }
    }

    public static final class MLDSA87_RSA3072_PSS_SHA512_PREHASH extends SignatureSpi {
        public MLDSA87_RSA3072_PSS_SHA512_PREHASH() {
            super(InterfaceC10888a.f43417w, new C6485f0(), true);
        }
    }

    public static final class MLDSA87_RSA4096_PSS_SHA512 extends SignatureSpi {
        public MLDSA87_RSA4096_PSS_SHA512() {
            super(InterfaceC10888a.f43418x, new C6485f0(), false);
        }
    }

    public static final class MLDSA87_RSA4096_PSS_SHA512_PREHASH extends SignatureSpi {
        public MLDSA87_RSA4096_PSS_SHA512_PREHASH() {
            super(InterfaceC10888a.f43418x, new C6485f0(), true);
        }
    }

    public static class NullDigest implements InterfaceC5263v {

        /* JADX INFO: renamed from: a */
        public final int f32878a;

        /* JADX INFO: renamed from: b */
        public final OpenByteArrayOutputStream f32879b = new OpenByteArrayOutputStream();

        public static class OpenByteArrayOutputStream extends ByteArrayOutputStream {
            /* JADX INFO: renamed from: a */
            public final void m16657a(int i11, byte[] bArr) {
                System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArr, i11, size());
            }

            @Override // java.io.ByteArrayOutputStream
            public final void reset() {
                super.reset();
                AbstractC1064d.m2646g(((ByteArrayOutputStream) this).buf);
            }
        }

        public NullDigest(int i11) {
            this.f32878a = i11;
        }

        @Override // h00.InterfaceC5263v
        /* JADX INFO: renamed from: b */
        public final String mo11224b() {
            return "NULL";
        }

        @Override // h00.InterfaceC5263v
        /* JADX INFO: renamed from: c */
        public final int mo11225c(int i11, byte[] bArr) {
            OpenByteArrayOutputStream openByteArrayOutputStream = this.f32879b;
            int size = openByteArrayOutputStream.size();
            if (size != this.f32878a) {
                throw new IllegalStateException("provided pre-hash digest is the wrong length");
            }
            openByteArrayOutputStream.m16657a(i11, bArr);
            reset();
            return size;
        }

        @Override // h00.InterfaceC5263v
        /* JADX INFO: renamed from: d */
        public final void mo11226d(byte b9) throws IOException {
            this.f32879b.write(b9);
        }

        @Override // h00.InterfaceC5263v
        /* JADX INFO: renamed from: e */
        public final void mo11227e(int i11, int i12, byte[] bArr) throws IOException {
            this.f32879b.write(bArr, i11, i12);
        }

        @Override // h00.InterfaceC5263v
        /* JADX INFO: renamed from: i */
        public final int mo11228i() {
            return this.f32879b.size();
        }

        @Override // h00.InterfaceC5263v
        public final void reset() {
            this.f32879b.reset();
        }
    }

    static {
        HashMap map = new HashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f32864n = linkedHashMap;
        HashMap map2 = new HashMap();
        f32865o = map2;
        map.put("MLDSA44", "ML-DSA-44");
        map.put("MLDSA65", "ML-DSA-65");
        map.put("MLDSA87", "ML-DSA-87");
        map.put(InterfaceC11575d.f44778n0.m18019E(), "ML-DSA-44");
        map.put(InterfaceC11575d.f44780o0.m18019E(), "ML-DSA-65");
        map.put(InterfaceC11575d.f44782p0.m18019E(), "ML-DSA-87");
        C8783q c8783q = InterfaceC10888a.f43402h;
        linkedHashMap.put(c8783q, AbstractC1559c.m3436a("434f4d505349472d4d4c44534134342d525341323034382d5053532d534841323536"));
        linkedHashMap.put(InterfaceC10888a.f43403i, AbstractC1559c.m3436a("434f4d505349472d4d4c44534134342d525341323034382d504b435331352d534841323536"));
        linkedHashMap.put(InterfaceC10888a.f43404j, AbstractC1559c.m3436a("434f4d505349472d4d4c44534134342d456432353531392d534841353132"));
        linkedHashMap.put(InterfaceC10888a.f43405k, AbstractC1559c.m3436a("434f4d505349472d4d4c44534134342d45434453412d503235362d534841323536"));
        C8783q c8783q2 = InterfaceC10888a.f43406l;
        linkedHashMap.put(c8783q2, AbstractC1559c.m3436a("434f4d505349472d4d4c44534136352d525341333037322d5053532d534841353132"));
        linkedHashMap.put(InterfaceC10888a.f43407m, AbstractC1559c.m3436a("434f4d505349472d4d4c44534136352d525341333037322d504b435331352d534841353132"));
        C8783q c8783q3 = InterfaceC10888a.f43408n;
        linkedHashMap.put(c8783q3, AbstractC1559c.m3436a("434f4d505349472d4d4c44534136352d525341343039362d5053532d534841353132"));
        linkedHashMap.put(InterfaceC10888a.f43409o, AbstractC1559c.m3436a("434f4d505349472d4d4c44534136352d525341343039362d504b435331352d534841353132"));
        linkedHashMap.put(InterfaceC10888a.f43410p, AbstractC1559c.m3436a("434f4d505349472d4d4c44534136352d45434453412d503235362d534841353132"));
        linkedHashMap.put(InterfaceC10888a.f43411q, AbstractC1559c.m3436a("434f4d505349472d4d4c44534136352d45434453412d503338342d534841353132"));
        linkedHashMap.put(InterfaceC10888a.f43412r, AbstractC1559c.m3436a("434f4d505349472d4d4c44534136352d45434453412d42503235362d534841353132"));
        linkedHashMap.put(InterfaceC10888a.f43413s, AbstractC1559c.m3436a("434f4d505349472d4d4c44534136352d456432353531392d534841353132"));
        linkedHashMap.put(InterfaceC10888a.f43415u, AbstractC1559c.m3436a("434f4d505349472d4d4c44534138372d45434453412d42503338342d534841353132"));
        linkedHashMap.put(InterfaceC10888a.f43416v, AbstractC1559c.m3436a("434f4d505349472d4d4c44534138372d45643434382d5348414b45323536"));
        C8783q c8783q4 = InterfaceC10888a.f43417w;
        linkedHashMap.put(c8783q4, AbstractC1559c.m3436a("434f4d505349472d4d4c44534138372d525341333037322d5053532d534841353132"));
        C8783q c8783q5 = InterfaceC10888a.f43418x;
        linkedHashMap.put(c8783q5, AbstractC1559c.m3436a("434f4d505349472d4d4c44534138372d525341343039362d5053532d534841353132"));
        linkedHashMap.put(InterfaceC10888a.f43414t, AbstractC1559c.m3436a("434f4d505349472d4d4c44534138372d45434453412d503338342d534841353132"));
        linkedHashMap.put(InterfaceC10888a.f43419y, AbstractC1559c.m3436a("434f4d505349472d4d4c44534138372d45434453412d503532312d534841353132"));
        map2.put(c8783q, new PSSParameterSpec(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, "MGF1", new MGF1ParameterSpec(AttestationUtils.PUBKEY_DIGEST_ALGORITHM), 32, 1));
        map2.put(c8783q2, new PSSParameterSpec(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, "MGF1", new MGF1ParameterSpec(AttestationUtils.PUBKEY_DIGEST_ALGORITHM), 32, 1));
        map2.put(c8783q3, new PSSParameterSpec("SHA-384", "MGF1", new MGF1ParameterSpec("SHA-384"), 48, 1));
        map2.put(c8783q5, new PSSParameterSpec("SHA-384", "MGF1", new MGF1ParameterSpec("SHA-384"), 48, 1));
        map2.put(c8783q4, new PSSParameterSpec(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, "MGF1", new MGF1ParameterSpec(AttestationUtils.PUBKEY_DIGEST_ALGORITHM), 32, 1));
    }

    public SignatureSpi(C8783q c8783q, InterfaceC5263v interfaceC5263v, boolean z9) {
        this.f32868c = c8783q;
        this.f32867b = z9;
        if (c8783q != null) {
            this.f32872g = interfaceC5263v;
            this.f32874i = z9 ? new NullDigest(interfaceC5263v.mo11228i()) : interfaceC5263v;
            this.f32871f = (byte[]) f32864n.get(c8783q);
            String[] strArr = (String[]) CompositeIndex.f32855a.get(c8783q);
            this.f32869d = strArr;
            this.f32870e = new Signature[strArr.length];
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m16652a() {
        try {
            this.f32870e[0].setParameter(new C1491c(this.f32871f));
            AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) f32865o.get(this.f32868c);
            if (algorithmParameterSpec != null) {
                this.f32870e[1].setParameter(algorithmParameterSpec);
            }
            this.f32877l = false;
        } catch (InvalidAlgorithmParameterException e2) {
            throw AbstractC1064d.m2614B(e2, "unable to set context on ML-DSA");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m16653b(List list, List list2) {
        C3821a c3821a = this.f32873h;
        int i11 = 0;
        try {
            if (list2 != null) {
                while (i11 != this.f32870e.length) {
                    if (((Provider) list2.get(i11)) == null) {
                        Signature[] signatureArr = this.f32870e;
                        String str = this.f32869d[i11];
                        signatureArr[i11] = list.get(i11) instanceof InterfaceC12962a ? Signature.getInstance(str, (Provider) c3821a.f21320b) : Signature.getInstance(str);
                    } else {
                        this.f32870e[i11] = Signature.getInstance(this.f32869d[i11], (Provider) list2.get(i11));
                    }
                    i11++;
                }
                return;
            }
            while (true) {
                Signature[] signatureArr2 = this.f32870e;
                if (i11 == signatureArr2.length) {
                    return;
                }
                String str2 = this.f32869d[i11];
                signatureArr2[i11] = list.get(i11) instanceof InterfaceC12962a ? Signature.getInstance(str2, (Provider) c3821a.f21320b) : Signature.getInstance(str2);
                i11++;
            }
        } catch (GeneralSecurityException e2) {
            throw AbstractC1064d.m2614B(e2, e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m16654c() throws SignatureException {
        int iMo11228i = this.f32872g.mo11228i();
        byte[] bArr = new byte[iMo11228i];
        try {
            this.f32874i.mo11225c(0, bArr);
            int i11 = 0;
            while (true) {
                Signature[] signatureArr = this.f32870e;
                if (i11 >= signatureArr.length) {
                    return;
                }
                Signature signature = signatureArr[i11];
                signature.update(f32863m);
                signature.update(this.f32871f);
                C1491c c1491c = this.f32875j;
                if (c1491c == null) {
                    signature.update((byte) 0);
                } else {
                    byte[] bArrM2647h = AbstractC1064d.m2647h(c1491c.f6004a);
                    signature.update((byte) bArrM2647h.length);
                    signature.update(bArrM2647h);
                }
                signature.update(bArr, 0, iMo11228i);
                i11++;
            }
        } catch (IllegalStateException e2) {
            throw new SignatureException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m16655d() throws InvalidKeyException {
        C12228a c12228a = (C12228a) this.f32866a;
        int i11 = 0;
        while (true) {
            Signature[] signatureArr = this.f32870e;
            if (i11 >= signatureArr.length) {
                this.f32877l = true;
                return;
            } else {
                signatureArr[i11].initSign((PrivateKey) c12228a.f46404a.get(i11));
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m16656e() throws InvalidKeyException {
        C12229b c12229b = (C12229b) this.f32866a;
        int i11 = 0;
        while (true) {
            Signature[] signatureArr = this.f32870e;
            if (i11 >= signatureArr.length) {
                this.f32877l = true;
                return;
            } else {
                signatureArr[i11].initVerify((PublicKey) c12229b.f46407a.get(i11));
                i11++;
            }
        }
    }

    @Override // java.security.SignatureSpi
    public final Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineGetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final AlgorithmParameters engineGetParameters() {
        if (this.f32876k == null && this.f32875j != null) {
            try {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("CONTEXT", (Provider) this.f32873h.f21320b);
                this.f32876k = algorithmParameters;
                algorithmParameters.init(this.f32875j);
            } catch (Exception e2) {
                throw AbstractC1064d.m2614B(e2, e2.toString());
            }
        }
        return this.f32876k;
    }

    @Override // java.security.SignatureSpi
    public final void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        if (!(privateKey instanceof C12228a)) {
            throw new InvalidKeyException("Private key is not composite.");
        }
        this.f32866a = privateKey;
        C12228a c12228a = (C12228a) privateKey;
        C4469b c4469b = c12228a.f46406c;
        C8783q c8783q = this.f32868c;
        if (c8783q == null) {
            C8783q c8783q2 = c4469b.f21996a;
            this.f32868c = c8783q2;
            InterfaceC5263v interfaceC5263vM16648b = CompositeIndex.m16648b(c8783q2);
            this.f32872g = interfaceC5263vM16648b;
            if (this.f32867b) {
                interfaceC5263vM16648b = new NullDigest(interfaceC5263vM16648b.mo11228i());
            }
            this.f32874i = interfaceC5263vM16648b;
            this.f32871f = (byte[]) f32864n.get(c8783q2);
            String[] strArr = (String[]) CompositeIndex.f32855a.get(c8783q2);
            this.f32869d = strArr;
            this.f32870e = new Signature[strArr.length];
        } else if (!c4469b.f21996a.m18033x(c8783q)) {
            throw new InvalidKeyException("provided composite public key cannot be used with the composite signature algorithm");
        }
        m16653b(c12228a.f46404a, c12228a.f46405b);
        m16655d();
    }

    @Override // java.security.SignatureSpi
    public final void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        if (!(publicKey instanceof C12229b)) {
            throw new InvalidKeyException("public key is not composite");
        }
        this.f32866a = publicKey;
        C12229b c12229b = (C12229b) publicKey;
        C8783q c8783q = this.f32868c;
        if (c8783q == null) {
            C8783q c8783q2 = C4478f0.m11895q(c12229b.getEncoded()).f22022a.f21996a;
            this.f32868c = c8783q2;
            InterfaceC5263v interfaceC5263vM16648b = CompositeIndex.m16648b(c8783q2);
            this.f32872g = interfaceC5263vM16648b;
            if (this.f32867b) {
                interfaceC5263vM16648b = new NullDigest(interfaceC5263vM16648b.mo11228i());
            }
            this.f32874i = interfaceC5263vM16648b;
            this.f32871f = (byte[]) f32864n.get(c8783q2);
            String[] strArr = (String[]) CompositeIndex.f32855a.get(c8783q2);
            this.f32869d = strArr;
            this.f32870e = new Signature[strArr.length];
        } else if (!c12229b.f46409c.f21996a.m18033x(c8783q)) {
            throw new InvalidKeyException("provided composite public key cannot be used with the composite signature algorithm");
        }
        m16653b(c12229b.f46407a, c12229b.f46408b);
        m16656e();
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final byte[] engineSign() throws SignatureException {
        if (this.f32874i != null) {
            m16654c();
        }
        byte[] bArrSign = this.f32870e[0].sign();
        byte[] bArrSign2 = this.f32870e[1].sign();
        byte[] bArr = new byte[bArrSign.length + bArrSign2.length];
        System.arraycopy(bArrSign, 0, bArr, 0, bArrSign.length);
        System.arraycopy(bArrSign2, 0, bArr, bArrSign.length, bArrSign2.length);
        return bArr;
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte b9) throws SignatureException {
        if (this.f32877l) {
            m16652a();
        }
        InterfaceC5263v interfaceC5263v = this.f32874i;
        if (interfaceC5263v != null) {
            interfaceC5263v.mo11226d(b9);
            return;
        }
        int i11 = 0;
        while (true) {
            Signature[] signatureArr = this.f32870e;
            if (i11 >= signatureArr.length) {
                return;
            }
            signatureArr[i11].update(b9);
            i11++;
        }
    }

    @Override // java.security.SignatureSpi
    public final boolean engineVerify(byte[] bArr) throws SignatureException {
        int i11;
        int i12 = 0;
        if (this.f32869d[0].indexOf("44") > 0) {
            i11 = 2420;
        } else if (this.f32869d[0].indexOf("65") > 0) {
            i11 = 3309;
        } else {
            i11 = this.f32869d[0].indexOf("87") > 0 ? 4627 : 0;
        }
        if (i11 == 0 || bArr.length < i11) {
            throw new SignatureException("malformed composite signature");
        }
        byte[] bArr2 = new byte[i11];
        int length = bArr.length - i11;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        System.arraycopy(bArr, i11, bArr3, 0, length);
        byte[][] bArr4 = {bArr2, bArr3};
        if (this.f32874i != null) {
            m16654c();
        }
        boolean z9 = false;
        while (true) {
            Signature[] signatureArr = this.f32870e;
            if (i12 >= signatureArr.length) {
                return !z9;
            }
            if (!signatureArr[i12].verify(bArr4[i12])) {
                z9 = true;
            }
            i12++;
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidAlgorithmParameterException {
        if (!this.f32877l) {
            throw new InvalidAlgorithmParameterException("attempt to set parameter after update");
        }
        if (algorithmParameterSpec instanceof C1491c) {
            this.f32875j = (C1491c) algorithmParameterSpec;
            try {
                if (this.f32866a instanceof PublicKey) {
                    m16656e();
                    return;
                } else {
                    m16655d();
                    return;
                }
            } catch (InvalidKeyException e2) {
                throw new InvalidAlgorithmParameterException("keys invalid on reset: " + e2.getMessage(), e2);
            }
        }
        byte[] bArr = (byte[]) AccessController.doPrivileged(new C3824d(1, algorithmParameterSpec));
        if (bArr != null) {
            this.f32875j = new C1491c(bArr);
            try {
                if (this.f32866a instanceof PublicKey) {
                    m16656e();
                } else {
                    m16655d();
                }
            } catch (InvalidKeyException e11) {
                throw new InvalidAlgorithmParameterException("keys invalid on reset: " + e11.getMessage(), e11);
            }
        }
        throw new InvalidAlgorithmParameterException("unknown parameterSpec passed to composite signature");
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte[] bArr, int i11, int i12) throws SignatureException {
        if (this.f32877l) {
            m16652a();
        }
        InterfaceC5263v interfaceC5263v = this.f32874i;
        if (interfaceC5263v != null) {
            interfaceC5263v.mo11227e(i11, i12, bArr);
            return;
        }
        int i13 = 0;
        while (true) {
            Signature[] signatureArr = this.f32870e;
            if (i13 >= signatureArr.length) {
                return;
            }
            signatureArr[i13].update(bArr, i11, i12);
            i13++;
        }
    }
}
