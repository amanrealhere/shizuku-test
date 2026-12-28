package org.bouncycastle.jcajce.provider.asymmetric.p353ec;

import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.AbstractC1393v;
import c10.C1384s;
import c10.C1399x;
import c10.C1402y;
import com.samsung.android.ocr.AbstractC2834b;
import d20.C3821a;
import g20.InterfaceC5034a;
import h00.AbstractC5254o;
import h00.C5248l;
import h00.InterfaceC5266y;
import h20.C5296m;
import i00.C5587b;
import j10.AbstractC5985a;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.NoSuchPaddingException;
import l00.C6479c0;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi;
import p306m8.C7238b;
import p522w9.AbstractC11246pc;
import q00.AbstractC8471a;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class IESKEMCipher extends BaseCipherSpi {

    /* JADX INFO: renamed from: b */
    public final C5587b f32997b;

    /* JADX INFO: renamed from: c */
    public final int f32998c;

    /* JADX INFO: renamed from: d */
    public final int f32999d;

    /* JADX INFO: renamed from: e */
    public int f33000e;

    /* JADX INFO: renamed from: f */
    public final ByteArrayOutputStream f33001f;

    /* JADX INFO: renamed from: g */
    public AlgorithmParameters f33002g;

    /* JADX INFO: renamed from: h */
    public AbstractC1333b f33003h;

    /* JADX INFO: renamed from: i */
    public SecureRandom f33004i;

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.asymmetric.ec.IESKEMCipher$1 */
    class C78981 implements InterfaceC5266y {
        @Override // h00.InterfaceC5266y
        /* JADX INFO: renamed from: a */
        public final byte[] mo12733a(AbstractC1333b abstractC1333b) {
            AbstractC6013p abstractC6013p = ((C1402y) abstractC1333b).f5684c;
            throw null;
        }
    }

    public static class KEM extends IESKEMCipher {
    }

    public static class KEMwithSHA256 extends KEM {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KEMwithSHA256() {
            super(new C5587b(0), new C7238b(new C6479c0()), new C11592b(new C6479c0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public IESKEMCipher(C5587b c5587b, C7238b c7238b, C11592b c11592b) {
        new C3821a();
        this.f33000e = -1;
        this.f33001f = new ByteArrayOutputStream();
        this.f33002g = null;
        this.f32997b = c5587b;
        this.f32998c = 32;
        this.f32999d = 16;
    }

    @Override // javax.crypto.CipherSpi
    public final int engineDoFinal(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        engineDoFinal(bArr, i11, i12);
        throw null;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetBlockSize() {
        return 0;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final byte[] engineGetIV() {
        return null;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetKeySize(Key key) {
        if (key instanceof InterfaceC5034a) {
            return ((InterfaceC5034a) key).getParameters().f24521a.mo13761l();
        }
        throw new IllegalArgumentException("not an EC key");
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetOutputSize(int i11) {
        if (this.f33003h == null) {
            throw new IllegalStateException("cipher not initialised");
        }
        throw null;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final AlgorithmParameters engineGetParameters() {
        return this.f33002g;
    }

    @Override // javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec parameterSpec;
        if (algorithmParameters != null) {
            try {
                parameterSpec = algorithmParameters.getParameterSpec(C5296m.class);
            } catch (Exception e2) {
                throw new InvalidAlgorithmParameterException(AbstractC8471a.m17548i(e2, new StringBuilder("cannot recognise parameters: ")));
            }
        } else {
            parameterSpec = null;
        }
        this.f33002g = algorithmParameters;
        engineInit(i11, key, parameterSpec, secureRandom);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final void engineSetMode(String str) throws NoSuchAlgorithmException {
        throw new NoSuchAlgorithmException(AbstractC2834b.m8492i("can't support mode ", str));
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final void engineSetPadding(String str) throws NoSuchPaddingException {
        throw new NoSuchPaddingException("padding not available with IESCipher");
    }

    @Override // javax.crypto.CipherSpi
    public final int engineUpdate(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        this.f33001f.write(bArr, i11, i12);
        return 0;
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineDoFinal(byte[] bArr, int i11, int i12) {
        ByteArrayOutputStream byteArrayOutputStream = this.f33001f;
        if (i12 != 0) {
            byteArrayOutputStream.write(bArr, i11, i12);
        }
        byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.reset();
        AbstractC1333b abstractC1333b = this.f33003h;
        C1384s c1384s = ((AbstractC1393v) abstractC1333b).f5659b;
        int i13 = this.f33000e;
        if (i13 == 1 || i13 == 3) {
            SecureRandom secureRandom = this.f33004i;
            c1384s.f5643d.bitLength();
            if (secureRandom == null) {
                AbstractC5254o.m12722b();
            } else {
                ThreadLocal threadLocal = AbstractC5254o.f24432a;
            }
            AbstractC11246pc.m20524a(c1384s.f5640a);
            ((C5248l) AbstractC5254o.f24436e.get()).getClass();
            throw null;
        }
        if (i13 != 2 && i13 != 4) {
            throw new IllegalStateException("cipher not initialised");
        }
        C1399x c1399x = (C1399x) abstractC1333b;
        AbstractC6005h abstractC6005h = c1399x.f5659b.f5640a;
        int iMo13761l = (abstractC6005h.mo13761l() + 7) / 8;
        if (bArr[i11] == 4) {
            iMo13761l *= 2;
        }
        int i14 = iMo13761l + 1;
        int i15 = i12 - (this.f32999d + i14);
        AbstractC6013p abstractC6013pM13765g = abstractC6005h.m13765g(AbstractC1064d.m2659t(i11, i14 + i11, bArr));
        AbstractC1333b abstractC1333b2 = this.f33003h;
        C5587b c5587b = this.f32997b;
        c5587b.mo12714a(abstractC1333b2);
        c5587b.mo12715b(new C1402y(abstractC6013pM13765g, c1399x.f5659b), new byte[c5587b.mo12716c()], 0);
        byte[] bArr2 = new byte[i15 + this.f32998c];
        throw null;
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineUpdate(byte[] bArr, int i11, int i12) {
        this.f33001f.write(bArr, i11, i12);
        return null;
    }

    @Override // javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i11, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e2) {
            throw AbstractC1064d.m2613A(e2, "cannot handle supplied parameter spec");
        }
    }

    @Override // javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException {
        AbstractC1333b abstractC1333bM16676b;
        if (algorithmParameterSpec != null) {
            throw new ClassCastException();
        }
        if (i11 == 1 || i11 == 3) {
            if (!(key instanceof PublicKey)) {
                throw new InvalidKeyException("must be passed recipient's public EC key for encryption");
            }
            abstractC1333bM16676b = ECUtils.m16676b((PublicKey) key);
        } else {
            if (i11 != 2 && i11 != 4) {
                throw new InvalidKeyException("must be passed EC key");
            }
            if (!(key instanceof PrivateKey)) {
                throw new InvalidKeyException("must be passed recipient's private EC key for decryption");
            }
            abstractC1333bM16676b = ECUtils.m16675a((PrivateKey) key);
        }
        this.f33003h = abstractC1333bM16676b;
        this.f33004i = secureRandom;
        this.f33000e = i11;
        this.f33001f.reset();
    }
}
