package org.bouncycastle.jcajce.provider.symmetric.util;

import b10.C0979b;
import b10.C0980c;
import b10.InterfaceC0978a;
import b50.AbstractC1064d;
import b50.AbstractC1068h;
import b50.AbstractC1071k;
import c10.C1330a;
import c10.C1344e1;
import c10.C1347f1;
import c10.C1350g1;
import c10.C1356i1;
import c10.C1359j1;
import c10.C1388t0;
import c20.C1489a;
import c20.C1495g;
import com.samsung.android.ocr.AbstractC2834b;
import d20.C3821a;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5234e;
import h00.C5258q;
import h00.C5259r;
import h00.C5265x;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import l10.C6522a;
import l10.C6523b;
import md.C7247b;
import o00.C7742n;
import org.bouncycastle.jcajce.provider.util.SecurityExceptions;
import p00.C8098a;
import p004a3.AbstractC0073a;
import p115e8.C4208e;
import p257k3.AbstractC6317a;
import p321nd.C7539a;
import p334o2.C7783n;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.C8805x0;
import p457t9.C9781v;
import p500v9.C10736h;
import p599yz.InterfaceC12916o;
import v30.C10679t;
import y00.C12204c;
import y00.C12205d;
import y00.C12206e;
import y00.C12207f;
import y00.C12208g;
import y00.C12209h;
import y00.C12213l;
import y00.C12214m;
import y00.C12216o;
import y00.C12217p;
import y00.C12218q;
import y00.C12219r;
import y00.C12220s;
import y00.C12221t;
import y00.C12222u;
import y00.C12223v;
import y00.C12224w;
import y00.InterfaceC12202a;
import y00.InterfaceC12203b;
import y10.C12231d;
import y10.C12232e;
import y10.C12233f;

/* JADX INFO: loaded from: classes2.dex */
public class BaseBlockCipher extends BaseWrapCipher implements PBE {

    /* JADX INFO: renamed from: w */
    public static final Class[] f33643w = {RC2ParameterSpec.class, RC5ParameterSpec.class, GcmSpecUtil.f33688a, C1495g.class, IvParameterSpec.class, PBEParameterSpec.class};

    /* JADX INFO: renamed from: i */
    public final InterfaceC5232d f33644i;

    /* JADX INFO: renamed from: j */
    public final BlockCipherProvider f33645j;

    /* JADX INFO: renamed from: k */
    public GenericBlockCipher f33646k;

    /* JADX INFO: renamed from: l */
    public C1344e1 f33647l;

    /* JADX INFO: renamed from: m */
    public C1330a f33648m;

    /* JADX INFO: renamed from: n */
    public final int f33649n;

    /* JADX INFO: renamed from: o */
    public final int f33650o;

    /* JADX INFO: renamed from: p */
    public final int f33651p;

    /* JADX INFO: renamed from: q */
    public int f33652q;

    /* JADX INFO: renamed from: r */
    public boolean f33653r;

    /* JADX INFO: renamed from: s */
    public boolean f33654s;

    /* JADX INFO: renamed from: t */
    public PBEParameterSpec f33655t;

    /* JADX INFO: renamed from: u */
    public String f33656u;

    /* JADX INFO: renamed from: v */
    public String f33657v;

    public static class AEADGenericBlockCipher implements GenericBlockCipher {

        /* JADX INFO: renamed from: b */
        public static final Constructor f33658b;

        /* JADX INFO: renamed from: a */
        public final InterfaceC12203b f33659a;

        static {
            Class clsM16901a = ClassUtil.m16901a("javax.crypto.AEADBadTagException", BaseBlockCipher.class);
            Constructor constructor = null;
            if (clsM16901a == null) {
                f33658b = null;
            } else {
                try {
                    constructor = clsM16901a.getConstructor(String.class);
                } catch (Exception unused) {
                }
                f33658b = constructor;
            }
        }

        public AEADGenericBlockCipher(InterfaceC12203b interfaceC12203b) {
            this.f33659a = interfaceC12203b;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: a */
        public final void mo16890a(boolean z9, InterfaceC5238g interfaceC5238g) {
            this.f33659a.mo21736a(z9, interfaceC5238g);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: b */
        public final String mo16891b() {
            InterfaceC12203b interfaceC12203b = this.f33659a;
            return interfaceC12203b instanceof InterfaceC12202a ? ((InterfaceC12202a) interfaceC12203b).mo21735e().mo11669b() : interfaceC12203b.mo21737b();
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: c */
        public final int mo16892c(int i11, byte[] bArr) throws BadPaddingException {
            BadPaddingException badPaddingException;
            try {
                return this.f33659a.mo21738c(i11, bArr);
            } catch (C5265x e2) {
                Constructor constructor = f33658b;
                if (constructor != null) {
                    try {
                        badPaddingException = (BadPaddingException) constructor.newInstance(e2.getMessage());
                    } catch (Exception unused) {
                        badPaddingException = null;
                    }
                    if (badPaddingException != null) {
                        throw badPaddingException;
                    }
                }
                throw ((BadPaddingException) new BadPaddingException(e2.getMessage()).initCause(e2));
            }
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: d */
        public final int mo16893d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
            return this.f33659a.mo21739d(bArr, i11, i12, bArr2, i13);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: e */
        public final InterfaceC5232d mo16894e() {
            InterfaceC12203b interfaceC12203b = this.f33659a;
            if (interfaceC12203b instanceof InterfaceC12202a) {
                return ((InterfaceC12202a) interfaceC12203b).mo21735e();
            }
            return null;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: f */
        public final int mo16895f(int i11) {
            return this.f33659a.mo21740f(i11);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: g */
        public final int mo16896g(int i11) {
            return this.f33659a.mo21741g(i11);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: h */
        public final boolean mo16897h() {
            return false;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: i */
        public final void mo16898i(int i11, int i12, byte[] bArr) {
            this.f33659a.mo21742h(i11, i12, bArr);
        }
    }

    public static class BufferedFPEBlockCipher implements GenericBlockCipher {

        /* JADX INFO: renamed from: a */
        public final C8098a f33660a;

        /* JADX INFO: renamed from: b */
        public final BaseWrapCipher.ErasableOutputStream f33661b = new BaseWrapCipher.ErasableOutputStream();

        public BufferedFPEBlockCipher(C8098a c8098a) {
            this.f33660a = c8098a;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: a */
        public final void mo16890a(boolean z9, InterfaceC5238g interfaceC5238g) {
            int i11 = this.f33660a.f34226a;
            AbstractC2834b.m8509z(interfaceC5238g);
            switch (i11) {
                case 0:
                    throw null;
                default:
                    throw null;
            }
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: b */
        public final String mo16891b() {
            switch (this.f33660a.f34226a) {
                case 0:
                    return "FF1";
                default:
                    return "FF3-1";
            }
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: c */
        public final int mo16892c(int i11, byte[] bArr) {
            BaseWrapCipher.ErasableOutputStream erasableOutputStream = this.f33661b;
            try {
                C8098a c8098a = this.f33660a;
                erasableOutputStream.m16900d();
                erasableOutputStream.size();
                c8098a.getClass();
                throw new IllegalStateException("FPE engine not initialized");
            } catch (Throwable th2) {
                erasableOutputStream.m16899a();
                throw th2;
            }
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: d */
        public final int mo16893d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IOException {
            this.f33661b.write(bArr, i11, i12);
            return 0;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: e */
        public final InterfaceC5232d mo16894e() {
            throw new IllegalStateException("not applicable for FPE");
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: f */
        public final int mo16895f(int i11) {
            return 0;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: g */
        public final int mo16896g(int i11) {
            return this.f33661b.size() + i11;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: h */
        public final boolean mo16897h() {
            return false;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: i */
        public final void mo16898i(int i11, int i12, byte[] bArr) {
            throw new UnsupportedOperationException("AAD is not supported in the current mode.");
        }
    }

    public interface GenericBlockCipher {
        /* JADX INFO: renamed from: a */
        void mo16890a(boolean z9, InterfaceC5238g interfaceC5238g);

        /* JADX INFO: renamed from: b */
        String mo16891b();

        /* JADX INFO: renamed from: c */
        int mo16892c(int i11, byte[] bArr);

        /* JADX INFO: renamed from: d */
        int mo16893d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13);

        /* JADX INFO: renamed from: e */
        InterfaceC5232d mo16894e();

        /* JADX INFO: renamed from: f */
        int mo16895f(int i11);

        /* JADX INFO: renamed from: g */
        int mo16896g(int i11);

        /* JADX INFO: renamed from: h */
        boolean mo16897h();

        /* JADX INFO: renamed from: i */
        void mo16898i(int i11, int i12, byte[] bArr);
    }

    public BaseBlockCipher(int i11, C5234e c5234e) {
        this.f33650o = -1;
        this.f33652q = 0;
        this.f33654s = true;
        this.f33655t = null;
        this.f33656u = null;
        this.f33657v = null;
        this.f33649n = i11;
        this.f33644i = c5234e.mo12707d();
        this.f33646k = new BufferedGenericBlockCipher(c5234e);
        this.f33654s = true;
        this.f33652q = 16;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m16889a(String str) {
        return "CCM".equals(str) || "EAX".equals(str) || "GCM".equals(str) || "GCM-SIV".equals(str) || "OCB".equals(str);
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final int engineDoFinal(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IllegalBlockSizeException, ShortBufferException {
        byte[] bArr3;
        int i14;
        int iMo16893d;
        if (this.f33646k.mo16896g(i12) + i13 > bArr2.length) {
            throw new ShortBufferException("output buffer too short for input.");
        }
        if (i12 != 0) {
            try {
                bArr3 = bArr2;
                i14 = i13;
                iMo16893d = this.f33646k.mo16893d(bArr, i11, i12, bArr3, i14);
            } catch (C5231c0 e2) {
                throw SecurityExceptions.m16930a(e2, e2.getMessage());
            } catch (C5258q e11) {
                throw SecurityExceptions.m16930a(e11, e11.getMessage());
            }
        } else {
            bArr3 = bArr2;
            i14 = i13;
            iMo16893d = 0;
        }
        return iMo16893d + this.f33646k.mo16892c(i14 + iMo16893d, bArr3);
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final int engineGetBlockSize() {
        InterfaceC5232d interfaceC5232d = this.f33644i;
        if (interfaceC5232d == null) {
            return -1;
        }
        return interfaceC5232d.mo11673p();
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final byte[] engineGetIV() {
        C1330a c1330a = this.f33648m;
        if (c1330a != null) {
            return AbstractC1064d.m2647h(c1330a.f5465b);
        }
        C1344e1 c1344e1 = this.f33647l;
        if (c1344e1 != null) {
            return c1344e1.f5515a;
        }
        return null;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final int engineGetKeySize(Key key) {
        return key.getEncoded().length * 8;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final int engineGetOutputSize(int i11) {
        return this.f33646k.mo16896g(i11);
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final AlgorithmParameters engineGetParameters() {
        if (this.f33679b == null) {
            PBEParameterSpec pBEParameterSpec = this.f33655t;
            C3821a c3821a = this.f33685h;
            if (pBEParameterSpec != null) {
                try {
                    AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(this.f33656u, (Provider) c3821a.f21320b);
                    this.f33679b = algorithmParameters;
                    algorithmParameters.init(this.f33655t);
                } catch (Exception unused) {
                    return null;
                }
            } else if (this.f33648m != null) {
                if (this.f33644i == null) {
                    try {
                        AlgorithmParameters algorithmParameters2 = AlgorithmParameters.getInstance(InterfaceC12916o.f47732O1.m18019E(), (Provider) c3821a.f21320b);
                        this.f33679b = algorithmParameters2;
                        algorithmParameters2.init(new C8805x0(AbstractC1064d.m2647h(this.f33648m.f5465b)).getEncoded());
                    } catch (Exception e2) {
                        throw new RuntimeException(e2.toString());
                    }
                } else {
                    try {
                        GenericBlockCipher genericBlockCipher = this.f33646k;
                        if (!(genericBlockCipher instanceof AEADGenericBlockCipher) || ((AEADGenericBlockCipher) genericBlockCipher).f33659a.mo21737b().indexOf("/CCM") < 0) {
                            AlgorithmParameters algorithmParameters3 = AlgorithmParameters.getInstance("GCM", (Provider) c3821a.f21320b);
                            this.f33679b = algorithmParameters3;
                            byte[] bArrM2647h = AbstractC1064d.m2647h(this.f33648m.f5465b);
                            int i11 = this.f33648m.f5467d / 8;
                            byte[] bArrM2647h2 = AbstractC1064d.m2647h(bArrM2647h);
                            C6523b.m14545r(i11);
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            C8756h c8756h = new C8756h(2);
                            c8756h.m17969a(new C8805x0(bArrM2647h2));
                            if (i11 != 12) {
                                c8756h.m17969a(C8768l.m17997K(i11));
                            }
                            C8737a1 c8737a1 = new C8737a1(c8756h);
                            c8737a1.f36616c = -1;
                            c8737a1.mo17940r(new C7783n(byteArrayOutputStream), true);
                            algorithmParameters3.init(byteArrayOutputStream.toByteArray());
                        } else {
                            AlgorithmParameters algorithmParameters4 = AlgorithmParameters.getInstance("CCM", (Provider) c3821a.f21320b);
                            this.f33679b = algorithmParameters4;
                            byte[] bArrM2647h3 = AbstractC1064d.m2647h(this.f33648m.f5465b);
                            int i12 = this.f33648m.f5467d / 8;
                            byte[] bArrM2647h4 = AbstractC1064d.m2647h(bArrM2647h3);
                            C6522a.m14543r(i12);
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            C8756h c8756h2 = new C8756h(2);
                            c8756h2.m17969a(new C8805x0(bArrM2647h4));
                            if (i12 != 12) {
                                c8756h2.m17969a(C8768l.m17997K(i12));
                            }
                            C8737a1 c8737a2 = new C8737a1(c8756h2);
                            c8737a2.f36616c = -1;
                            c8737a2.mo17940r(new C7783n(byteArrayOutputStream2), true);
                            algorithmParameters4.init(byteArrayOutputStream2.toByteArray());
                        }
                    } catch (Exception e11) {
                        throw new RuntimeException(e11.toString());
                    }
                }
            } else if (this.f33647l != null) {
                String strMo11669b = this.f33646k.mo16894e().mo11669b();
                if (strMo11669b.indexOf(47) >= 0) {
                    strMo11669b = strMo11669b.substring(0, strMo11669b.indexOf(47));
                }
                try {
                    AlgorithmParameters algorithmParameters5 = AlgorithmParameters.getInstance(strMo11669b, (Provider) c3821a.f21320b);
                    this.f33679b = algorithmParameters5;
                    algorithmParameters5.init(new IvParameterSpec(this.f33647l.f5515a));
                } catch (Exception e12) {
                    throw new RuntimeException(e12.toString());
                }
            }
        }
        return this.f33679b;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec algorithmParameterSpecM16914a;
        if (algorithmParameters != null) {
            algorithmParameterSpecM16914a = SpecUtil.m16914a(algorithmParameters, f33643w);
            if (algorithmParameterSpecM16914a == null) {
                throw new InvalidAlgorithmParameterException("can't handle parameter " + algorithmParameters.toString());
            }
        } else {
            algorithmParameterSpecM16914a = null;
        }
        engineInit(i11, key, algorithmParameterSpecM16914a, secureRandom);
        this.f33679b = algorithmParameters;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final void engineSetMode(String str) throws NoSuchAlgorithmException {
        InterfaceC5232d interfaceC5232d = this.f33644i;
        if (interfaceC5232d == null) {
            throw new NoSuchAlgorithmException("no mode supported for this algorithm");
        }
        String strM2680h = AbstractC1071k.m2680h(str);
        this.f33657v = strM2680h;
        if (strM2680h.equals("ECB")) {
            this.f33652q = 0;
            this.f33646k = new BufferedGenericBlockCipher(interfaceC5232d);
            return;
        }
        if (this.f33657v.equals("CBC")) {
            this.f33652q = interfaceC5232d.mo11673p();
            this.f33646k = new BufferedGenericBlockCipher(new C12204c(interfaceC5232d));
            return;
        }
        if (this.f33657v.startsWith("OFB")) {
            this.f33652q = interfaceC5232d.mo11673p();
            if (this.f33657v.length() != 3) {
                this.f33646k = new BufferedGenericBlockCipher(new C12222u(interfaceC5232d, Integer.parseInt(this.f33657v.substring(3))));
                return;
            } else {
                this.f33646k = new BufferedGenericBlockCipher(new C12222u(interfaceC5232d, interfaceC5232d.mo11673p() * 8));
                return;
            }
        }
        if (this.f33657v.startsWith("CFB")) {
            this.f33652q = interfaceC5232d.mo11673p();
            if (this.f33657v.length() != 3) {
                this.f33646k = new BufferedGenericBlockCipher(new C12206e(interfaceC5232d, Integer.parseInt(this.f33657v.substring(3))));
                return;
            } else {
                this.f33646k = new BufferedGenericBlockCipher(new C12206e(interfaceC5232d, interfaceC5232d.mo11673p() * 8));
                return;
            }
        }
        if (this.f33657v.startsWith("PGPCFB")) {
            boolean zEquals = this.f33657v.equals("PGPCFBWITHIV");
            if (!zEquals && this.f33657v.length() != 6) {
                throw new NoSuchAlgorithmException("no mode support for " + this.f33657v);
            }
            this.f33652q = interfaceC5232d.mo11673p();
            C12224w c12224w = new C12224w();
            c12224w.f46400e = interfaceC5232d;
            c12224w.f46395L = zEquals;
            int iMo11673p = interfaceC5232d.mo11673p();
            c12224w.f46402s = iMo11673p;
            c12224w.f46396a = new byte[iMo11673p];
            c12224w.f46397b = new byte[iMo11673p];
            c12224w.f46398c = new byte[iMo11673p];
            c12224w.f46399d = new byte[iMo11673p];
            this.f33646k = new BufferedGenericBlockCipher(c12224w);
            return;
        }
        if (this.f33657v.equals("OPENPGPCFB")) {
            this.f33652q = 0;
            C12223v c12223v = new C12223v();
            c12223v.f46390d = interfaceC5232d;
            int iMo11673p2 = interfaceC5232d.mo11673p();
            c12223v.f46392f = iMo11673p2;
            c12223v.f46387a = new byte[iMo11673p2];
            c12223v.f46388b = new byte[iMo11673p2];
            c12223v.f46389c = new byte[iMo11673p2];
            this.f33646k = new BufferedGenericBlockCipher(c12223v);
            return;
        }
        if (this.f33657v.equals("FF1")) {
            this.f33652q = 0;
            C8098a c8098a = new C8098a(interfaceC5232d, 0);
            if (interfaceC5232d.mo11673p() != 16) {
                throw new IllegalArgumentException("base cipher needs to be 128 bits");
            }
            if (AbstractC1068h.m2669c("org.bouncycastle.fpe.disable") || AbstractC1068h.m2669c("org.bouncycastle.fpe.disable_ff1")) {
                throw new UnsupportedOperationException("FF1 encryption disabled");
            }
            this.f33646k = new BufferedFPEBlockCipher(c8098a);
            return;
        }
        if (this.f33657v.equals("FF3-1")) {
            this.f33652q = 0;
            C8098a c8098a2 = new C8098a(interfaceC5232d, 1);
            if (interfaceC5232d.mo11673p() != 16) {
                throw new IllegalArgumentException("base cipher needs to be 128 bits");
            }
            if (AbstractC1068h.m2669c("org.bouncycastle.fpe.disable")) {
                throw new UnsupportedOperationException("FPE disabled");
            }
            this.f33646k = new BufferedFPEBlockCipher(c8098a2);
            return;
        }
        if (this.f33657v.equals("SIC")) {
            int iMo11673p3 = interfaceC5232d.mo11673p();
            this.f33652q = iMo11673p3;
            if (iMo11673p3 < 16) {
                throw new IllegalArgumentException("Warning: SIC-Mode can become a twotime-pad if the blocksize of the cipher is too small. Use a cipher with a block size of at least 128 bits (e.g. AES)");
            }
            this.f33654s = false;
            this.f33646k = new BufferedGenericBlockCipher(new C5259r(new C12222u(interfaceC5232d)));
            return;
        }
        if (this.f33657v.equals("CTR")) {
            this.f33652q = interfaceC5232d.mo11673p();
            this.f33654s = false;
            if (interfaceC5232d instanceof C7742n) {
                this.f33646k = new BufferedGenericBlockCipher(new C5259r(new C12219r(interfaceC5232d)));
                return;
            } else {
                this.f33646k = new BufferedGenericBlockCipher(new C5259r(new C12222u(interfaceC5232d)));
                return;
            }
        }
        if (this.f33657v.equals("GOFB")) {
            this.f33652q = interfaceC5232d.mo11673p();
            this.f33646k = new BufferedGenericBlockCipher(new C5259r(new C12217p(interfaceC5232d)));
            return;
        }
        if (this.f33657v.equals("GCFB")) {
            this.f33652q = interfaceC5232d.mo11673p();
            this.f33646k = new BufferedGenericBlockCipher(new C5259r(new C12213l(interfaceC5232d)));
            return;
        }
        if (this.f33657v.equals("CTS")) {
            this.f33652q = interfaceC5232d.mo11673p();
            this.f33646k = new BufferedGenericBlockCipher(new C12207f(new C12204c(interfaceC5232d)));
            return;
        }
        if (this.f33657v.equals("CCM")) {
            this.f33652q = 12;
            if (interfaceC5232d instanceof C7742n) {
                this.f33646k = new AEADGenericBlockCipher(new C12218q(interfaceC5232d));
                return;
            } else {
                this.f33646k = new AEADGenericBlockCipher(C12205d.m21744k(interfaceC5232d));
                return;
            }
        }
        if (this.f33657v.equals("OCB")) {
            BlockCipherProvider blockCipherProvider = this.f33645j;
            if (blockCipherProvider == null) {
                throw new NoSuchAlgorithmException("can't support mode ".concat(str));
            }
            this.f33652q = 15;
            InterfaceC5232d interfaceC5232d2 = blockCipherProvider.get();
            C12221t c12221t = new C12221t();
            c12221t.f46364i = null;
            c12221t.f46365j = new byte[24];
            c12221t.f46366k = new byte[16];
            c12221t.f46367l = null;
            c12221t.f46368m = null;
            c12221t.f46377v = new byte[16];
            if (interfaceC5232d.mo11673p() != 16) {
                throw new IllegalArgumentException("'hashCipher' must have a block size of 16");
            }
            if (interfaceC5232d2.mo11673p() != 16) {
                throw new IllegalArgumentException("'mainCipher' must have a block size of 16");
            }
            if (!interfaceC5232d.mo11669b().equals(interfaceC5232d2.mo11669b())) {
                throw new IllegalArgumentException("'hashCipher' and 'mainCipher' must be the same algorithm");
            }
            c12221t.f46356a = interfaceC5232d;
            c12221t.f46357b = interfaceC5232d2;
            this.f33646k = new AEADGenericBlockCipher(c12221t);
            return;
        }
        if (this.f33657v.equals("EAX")) {
            this.f33652q = interfaceC5232d.mo11673p();
            C12209h c12209h = new C12209h();
            int iMo11673p4 = interfaceC5232d.mo11673p();
            c12209h.f46227c = iMo11673p4;
            C10679t c10679t = new C10679t(interfaceC5232d);
            c12209h.f46228d = c10679t;
            c12209h.f46231g = new byte[iMo11673p4];
            int i11 = c10679t.f42651f;
            c12209h.f46230f = new byte[i11];
            c12209h.f46229e = new byte[i11];
            c12209h.f46225a = new C12222u(interfaceC5232d);
            this.f33646k = new AEADGenericBlockCipher(c12209h);
            return;
        }
        if (this.f33657v.equals("GCM-SIV")) {
            this.f33652q = 12;
            this.f33646k = new AEADGenericBlockCipher(new C12216o(interfaceC5232d));
        } else {
            if (!this.f33657v.equals("GCM")) {
                throw new NoSuchAlgorithmException("can't support mode ".concat(str));
            }
            if (interfaceC5232d instanceof C7742n) {
                this.f33652q = interfaceC5232d.mo11673p();
                this.f33646k = new AEADGenericBlockCipher(new C12220s(interfaceC5232d));
            } else {
                this.f33652q = 12;
                this.f33646k = new AEADGenericBlockCipher(C12214m.m21755p(interfaceC5232d));
            }
        }
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final void engineSetPadding(String str) throws NoSuchPaddingException {
        if (this.f33644i == null) {
            throw new NoSuchPaddingException("no padding supported for this algorithm");
        }
        String strM2680h = AbstractC1071k.m2680h(str);
        if (strM2680h.equals("NOPADDING")) {
            if (this.f33646k.mo16897h()) {
                this.f33646k = new BufferedGenericBlockCipher(new C5259r(this.f33646k.mo16894e()));
                return;
            }
            return;
        }
        if (strM2680h.equals("WITHCTS") || strM2680h.equals("CTSPADDING") || strM2680h.equals("CS3PADDING")) {
            this.f33646k = new BufferedGenericBlockCipher(new C12207f(this.f33646k.mo16894e()));
            return;
        }
        this.f33653r = true;
        if (m16889a(this.f33657v)) {
            throw new NoSuchPaddingException("Only NoPadding can be used with AEAD modes.");
        }
        if (strM2680h.equals("PKCS5PADDING") || strM2680h.equals("PKCS7PADDING")) {
            this.f33646k = new BufferedGenericBlockCipher(this.f33646k.mo16894e());
            return;
        }
        if (strM2680h.equals("ZEROBYTEPADDING")) {
            this.f33646k = new BufferedGenericBlockCipher(this.f33646k.mo16894e(), new C10736h(2));
            return;
        }
        if (strM2680h.equals("ISO10126PADDING") || strM2680h.equals("ISO10126-2PADDING")) {
            this.f33646k = new BufferedGenericBlockCipher(this.f33646k.mo16894e(), new C0979b());
            return;
        }
        if (strM2680h.equals("X9.23PADDING") || strM2680h.equals("X923PADDING")) {
            InterfaceC5232d interfaceC5232dMo16894e = this.f33646k.mo16894e();
            C4208e c4208e = new C4208e(2, false);
            c4208e.f21324b = null;
            this.f33646k = new BufferedGenericBlockCipher(interfaceC5232dMo16894e, c4208e);
            return;
        }
        if (strM2680h.equals("ISO7816-4PADDING") || strM2680h.equals("ISO9797-1PADDING")) {
            this.f33646k = new BufferedGenericBlockCipher(this.f33646k.mo16894e(), new C7247b(2));
        } else {
            if (!strM2680h.equals("TBCPADDING")) {
                throw new NoSuchPaddingException(AbstractC2834b.m8493j("Padding ", str, " unknown."));
            }
            this.f33646k = new BufferedGenericBlockCipher(this.f33646k.mo16894e(), new C9781v());
        }
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final int engineUpdate(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws ShortBufferException {
        if (this.f33646k.mo16895f(i12) + i13 > bArr2.length) {
            throw new ShortBufferException("output buffer too short for input.");
        }
        try {
            return this.f33646k.mo16893d(bArr, i11, i12, bArr2, i13);
        } catch (C5258q e2) {
            throw new IllegalStateException(e2.toString());
        }
    }

    @Override // javax.crypto.CipherSpi
    public final void engineUpdateAAD(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining < 1) {
            return;
        }
        if (byteBuffer.hasArray()) {
            engineUpdateAAD(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), iRemaining);
            byteBuffer.position(byteBuffer.limit());
            return;
        }
        if (iRemaining <= 512) {
            byte[] bArr = new byte[iRemaining];
            byteBuffer.get(bArr);
            engineUpdateAAD(bArr, 0, iRemaining);
            Arrays.fill(bArr, (byte) 0);
            return;
        }
        byte[] bArr2 = new byte[512];
        do {
            int iMin = Math.min(512, iRemaining);
            byteBuffer.get(bArr2, 0, iMin);
            engineUpdateAAD(bArr2, 0, iMin);
            iRemaining -= iMin;
        } while (iRemaining > 0);
        Arrays.fill(bArr2, (byte) 0);
    }

    public static class BufferedGenericBlockCipher implements GenericBlockCipher {

        /* JADX INFO: renamed from: a */
        public final C5234e f33662a;

        public BufferedGenericBlockCipher(InterfaceC5232d interfaceC5232d) {
            this(interfaceC5232d, new C7539a(2));
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: a */
        public final void mo16890a(boolean z9, InterfaceC5238g interfaceC5238g) {
            this.f33662a.mo2530f(z9, interfaceC5238g);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: b */
        public final String mo16891b() {
            return this.f33662a.mo12707d().mo11669b();
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: c */
        public final int mo16892c(int i11, byte[] bArr) throws BadPaddingException {
            try {
                return this.f33662a.mo2527a(i11, bArr);
            } catch (C5265x e2) {
                throw ((BadPaddingException) new BadPaddingException(e2.getMessage()).initCause(e2));
            }
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: d */
        public final int mo16893d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
            return this.f33662a.mo2531h(bArr, i11, i12, bArr2, i13);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: e */
        public final InterfaceC5232d mo16894e() {
            return this.f33662a.mo12707d();
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: f */
        public final int mo16895f(int i11) {
            return this.f33662a.mo2529e(i11);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: g */
        public final int mo16896g(int i11) {
            return this.f33662a.mo2528c(i11);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: h */
        public final boolean mo16897h() {
            return !(this.f33662a instanceof C12207f);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        /* JADX INFO: renamed from: i */
        public final void mo16898i(int i11, int i12, byte[] bArr) {
            throw new UnsupportedOperationException("AAD is not supported in the current mode.");
        }

        public BufferedGenericBlockCipher(InterfaceC5232d interfaceC5232d, InterfaceC0978a interfaceC0978a) {
            this.f33662a = new C0980c(interfaceC5232d, interfaceC0978a);
        }

        public BufferedGenericBlockCipher(C5234e c5234e) {
            this.f33662a = c5234e;
        }
    }

    public BaseBlockCipher(int i11, BlockCipherProvider blockCipherProvider) {
        this.f33650o = -1;
        this.f33652q = 0;
        this.f33654s = true;
        this.f33655t = null;
        this.f33656u = null;
        this.f33657v = null;
        this.f33644i = blockCipherProvider.get();
        this.f33645j = blockCipherProvider;
        this.f33649n = i11;
        this.f33646k = new BufferedGenericBlockCipher(blockCipherProvider.get());
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i11, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e2) {
            throw new InvalidKeyException(e2.getMessage());
        }
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final byte[] engineUpdate(byte[] bArr, int i11, int i12) {
        int iMo16895f = this.f33646k.mo16895f(i12);
        if (iMo16895f <= 0) {
            this.f33646k.mo16893d(bArr, i11, i12, null, 0);
            return null;
        }
        byte[] bArr2 = new byte[iMo16895f];
        int iMo16893d = this.f33646k.mo16893d(bArr, i11, i12, bArr2, 0);
        if (iMo16893d == 0) {
            return null;
        }
        if (iMo16893d == iMo16895f) {
            return bArr2;
        }
        byte[] bArr3 = new byte[iMo16893d];
        System.arraycopy(bArr2, 0, bArr3, 0, iMo16893d);
        return bArr3;
    }

    public BaseBlockCipher(int i11, InterfaceC12202a interfaceC12202a) {
        this.f33650o = -1;
        this.f33652q = 0;
        this.f33654s = true;
        this.f33655t = null;
        this.f33656u = null;
        this.f33657v = null;
        this.f33649n = i11;
        InterfaceC5232d interfaceC5232dMo21735e = interfaceC12202a.mo21735e();
        this.f33644i = interfaceC5232dMo21735e;
        this.f33652q = interfaceC12202a.mo21737b().indexOf("GCM") >= 0 ? 12 : interfaceC5232dMo21735e.mo11673p();
        this.f33646k = new AEADGenericBlockCipher(interfaceC12202a);
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final byte[] engineDoFinal(byte[] bArr, int i11, int i12) throws IllegalBlockSizeException {
        int iMo16896g = this.f33646k.mo16896g(i12);
        byte[] bArr2 = new byte[iMo16896g];
        int iMo16893d = i12 != 0 ? this.f33646k.mo16893d(bArr, i11, i12, bArr2, 0) : 0;
        try {
            int iMo16892c = iMo16893d + this.f33646k.mo16892c(iMo16893d, bArr2);
            if (iMo16892c == iMo16896g) {
                return bArr2;
            }
            if (iMo16892c > iMo16896g) {
                throw new IllegalBlockSizeException("internal buffer overflow");
            }
            byte[] bArr3 = new byte[iMo16892c];
            System.arraycopy(bArr2, 0, bArr3, 0, iMo16892c);
            return bArr3;
        } catch (C5258q e2) {
            throw SecurityExceptions.m16930a(e2, e2.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:246:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:248:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:250:0x04ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:251:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:252:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:261:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:267:0x0513  */
    /* JADX WARN: Code duplicated, block: B:268:0x0515 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:269:0x0517  */
    /* JADX WARN: Code duplicated, block: B:272:0x051b A[Catch: Exception -> 0x0565, IllegalArgumentException -> 0x0570, TRY_ENTER, TryCatch #4 {IllegalArgumentException -> 0x0570, Exception -> 0x0565, blocks: (B:272:0x051b, B:273:0x0531, B:274:0x0532, B:276:0x053d, B:278:0x0543, B:280:0x0547, B:275:0x0538), top: B:294:0x0511 }] */
    /* JADX WARN: Code duplicated, block: B:275:0x0538 A[Catch: Exception -> 0x0565, IllegalArgumentException -> 0x0570, TryCatch #4 {IllegalArgumentException -> 0x0570, Exception -> 0x0565, blocks: (B:272:0x051b, B:273:0x0531, B:274:0x0532, B:276:0x053d, B:278:0x0543, B:280:0x0547, B:275:0x0538), top: B:294:0x0511 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x008f A[PHI: r9
      0x008f: PHI (r9v57 h00.g) = (r9v65 h00.g), (r9v66 h00.g) binds: [B:36:0x00c3, B:28:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x0109 A[PHI: r14
      0x0109: PHI (r14v14 h00.g) = (r14v25 h00.g), (r14v26 h00.g), (r14v27 h00.g) binds: [B:67:0x0163, B:69:0x0167, B:51:0x00fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x0190 A[PHI: r9
      0x0190: PHI (r9v13 h00.g) = (r9v87 h00.g), (r9v88 h00.g), (r9v89 h00.g) binds: [B:124:0x0292, B:83:0x01cf, B:76:0x018e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:272:0x051b, please report this as an issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        InterfaceC5238g interfaceC5238gM16913f;
        InterfaceC5238g interfaceC5238g;
        InterfaceC5238g c1388t0;
        C1344e1 c1344e1;
        InterfaceC5238g interfaceC5238g2;
        InterfaceC5238g interfaceC5238g3;
        InterfaceC5238g c1347f1;
        GenericBlockCipher genericBlockCipher;
        boolean z9;
        boolean z11;
        SecureRandom secureRandomM12722b;
        C1330a c1330a;
        String strM18019E;
        InterfaceC5238g interfaceC5238gM16912e;
        InterfaceC5238g c1344e2;
        InterfaceC5238g interfaceC5238g4;
        InterfaceC5238g interfaceC5238g5;
        AlgorithmParameterSpec algorithmParameterSpec2 = algorithmParameterSpec;
        this.f33655t = null;
        this.f33656u = null;
        this.f33679b = null;
        this.f33648m = null;
        if (!(key instanceof SecretKey)) {
            throw new InvalidKeyException(AbstractC0073a.m167s(new StringBuilder("Key for algorithm "), key != null ? key.getAlgorithm() : null, " not suitable for symmetric enryption."));
        }
        InterfaceC5232d interfaceC5232d = this.f33644i;
        if (algorithmParameterSpec2 == null && interfaceC5232d != null && interfaceC5232d.mo11669b().startsWith("RC5-64")) {
            throw new InvalidAlgorithmParameterException("RC5 requires an RC5ParametersSpec to be passed in.");
        }
        int i12 = this.f33650o;
        if (i12 == 2 || (key instanceof C12233f)) {
            try {
                SecretKey secretKey = (SecretKey) key;
                if (algorithmParameterSpec2 instanceof PBEParameterSpec) {
                    this.f33655t = (PBEParameterSpec) algorithmParameterSpec2;
                }
                boolean z12 = secretKey instanceof PBEKey;
                if (z12 && this.f33655t == null) {
                    PBEKey pBEKey = (PBEKey) secretKey;
                    if (pBEKey.getSalt() == null) {
                        throw new InvalidAlgorithmParameterException("PBEKey requires parameters to specify salt");
                    }
                    this.f33655t = new PBEParameterSpec(pBEKey.getSalt(), pBEKey.getIterationCount());
                }
                if (this.f33655t == null && !z12) {
                    throw new InvalidKeyException("Algorithm requires a PBE key");
                }
                this.f33656u = "PKCS12PBE";
                if (key instanceof BCPBEKey) {
                    BCPBEKey bCPBEKey = (BCPBEKey) key;
                    InterfaceC5238g interfaceC5238gM16913f2 = bCPBEKey.f33633Q;
                    BCPBEKey.m16885a(bCPBEKey);
                    if (!(interfaceC5238gM16913f2 instanceof C1344e1)) {
                        if (interfaceC5238gM16913f2 != null) {
                            throw new InvalidKeyException("Algorithm requires a PBE key suitable for PKCS12");
                        }
                        interfaceC5238gM16913f2 = PBE.Util.m16913f(secretKey.getEncoded(), 2, this.f33651p, this.f33649n, this.f33652q * 8, this.f33655t, this.f33646k.mo16891b());
                    }
                    interfaceC5238gM16913f = interfaceC5238gM16913f2;
                } else {
                    interfaceC5238gM16913f = PBE.Util.m16913f(secretKey.getEncoded(), 2, this.f33651p, this.f33649n, this.f33652q * 8, this.f33655t, this.f33646k.mo16891b());
                }
                boolean z13 = interfaceC5238gM16913f instanceof C1344e1;
                c1388t0 = interfaceC5238gM16913f;
                interfaceC5238g = interfaceC5238gM16913f;
                if (z13) {
                    this.f33647l = (C1344e1) interfaceC5238g;
                    c1388t0 = interfaceC5238g;
                }
            } catch (Exception unused) {
                throw new InvalidKeyException("PKCS12 requires a SecretKey/PBEKey");
            }
        } else if (key instanceof C12231d) {
            C12231d c12231d = (C12231d) key;
            if (algorithmParameterSpec2 instanceof PBEParameterSpec) {
                this.f33655t = (PBEParameterSpec) algorithmParameterSpec2;
            }
            InterfaceC5238g interfaceC5238gM16913f3 = PBE.Util.m16913f(c12231d.getEncoded(), 0, this.f33651p, this.f33649n, this.f33652q * 8, this.f33655t, this.f33646k.mo16891b());
            boolean z14 = interfaceC5238gM16913f3 instanceof C1344e1;
            interfaceC5238g5 = interfaceC5238gM16913f3;
            c1388t0 = interfaceC5238gM16913f3;
            if (z14) {
                this.f33647l = (C1344e1) interfaceC5238g5;
                c1388t0 = interfaceC5238g5;
            }
        } else if (key instanceof C12232e) {
            C12232e c12232e = (C12232e) key;
            if (algorithmParameterSpec2 instanceof PBEParameterSpec) {
                this.f33655t = (PBEParameterSpec) algorithmParameterSpec2;
            }
            InterfaceC5238g interfaceC5238gM16913f4 = PBE.Util.m16913f(c12232e.getEncoded(), 1, 9, this.f33649n, 0, this.f33655t, this.f33646k.mo16891b());
            boolean z15 = interfaceC5238gM16913f4 instanceof C1344e1;
            interfaceC5238g5 = interfaceC5238gM16913f4;
            c1388t0 = interfaceC5238gM16913f4;
            if (z15) {
                this.f33647l = (C1344e1) interfaceC5238g5;
                c1388t0 = interfaceC5238g5;
            }
        } else if (key instanceof BCPBEKey) {
            BCPBEKey bCPBEKey2 = (BCPBEKey) key;
            InterfaceC5238g interfaceC5238g6 = bCPBEKey2.f33633Q;
            C8783q c8783q = bCPBEKey2.f33636c;
            BCPBEKey.m16885a(bCPBEKey2);
            if (c8783q != null) {
                BCPBEKey.m16885a(bCPBEKey2);
                strM18019E = c8783q.m18019E();
            } else {
                strM18019E = bCPBEKey2.f33635b;
                BCPBEKey.m16885a(bCPBEKey2);
            }
            this.f33656u = strM18019E;
            BCPBEKey.m16885a(bCPBEKey2);
            if (interfaceC5238g6 != null) {
                BCPBEKey.m16885a(bCPBEKey2);
                if (interfaceC5238g6 instanceof C1344e1) {
                    InterfaceC5238g interfaceC5238g7 = ((C1344e1) interfaceC5238g6).f5516b;
                    if (algorithmParameterSpec2 instanceof IvParameterSpec) {
                        C1344e1 c1344e3 = new C1344e1(interfaceC5238g7, ((IvParameterSpec) algorithmParameterSpec2).getIV());
                        this.f33647l = c1344e3;
                        interfaceC5238g4 = c1344e3;
                        c1344e2 = interfaceC5238g4;
                    } else {
                        c1344e2 = interfaceC5238g6;
                        if (algorithmParameterSpec2 instanceof C1495g) {
                            C1495g c1495g = (C1495g) algorithmParameterSpec2;
                            byte[] bArr = c1495g.f6022a;
                            C1350g1 c1350g1 = new C1350g1(interfaceC5238g6, AbstractC1064d.m2647h(c1495g.f6023b));
                            if (AbstractC1064d.m2647h(bArr) == null || this.f33652q == 0) {
                                c1344e2 = c1350g1;
                            } else {
                                C1344e1 c1344e4 = new C1344e1(interfaceC5238g7, AbstractC1064d.m2647h(bArr));
                                this.f33647l = c1344e4;
                                c1344e2 = c1344e4;
                            }
                        }
                    }
                } else if (algorithmParameterSpec2 instanceof IvParameterSpec) {
                    C1344e1 c1344e5 = new C1344e1(interfaceC5238g6, ((IvParameterSpec) algorithmParameterSpec2).getIV());
                    this.f33647l = c1344e5;
                    c1344e2 = c1344e5;
                } else {
                    c1344e2 = interfaceC5238g6;
                    if (algorithmParameterSpec2 instanceof C1495g) {
                        C1495g c1495g2 = (C1495g) algorithmParameterSpec2;
                        byte[] bArr2 = c1495g2.f6022a;
                        C1350g1 c1350g2 = new C1350g1(interfaceC5238g6, AbstractC1064d.m2647h(c1495g2.f6023b));
                        interfaceC5238g4 = c1350g2;
                        if (AbstractC1064d.m2647h(bArr2) != null) {
                            interfaceC5238g4 = c1350g2;
                            if (this.f33652q != 0) {
                                c1344e2 = new C1344e1(c1350g2, AbstractC1064d.m2647h(bArr2));
                            } else {
                                c1344e2 = interfaceC5238g4;
                            }
                        } else {
                            c1344e2 = interfaceC5238g4;
                        }
                    }
                }
                interfaceC5238gM16912e = c1344e2;
            } else {
                if (!(algorithmParameterSpec2 instanceof PBEParameterSpec)) {
                    throw new InvalidAlgorithmParameterException("PBE requires PBE parameters to be set.");
                }
                PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec2;
                this.f33655t = pBEParameterSpec;
                interfaceC5238gM16912e = PBE.Util.m16912e(bCPBEKey2, pBEParameterSpec, this.f33646k.mo16894e().mo11669b());
            }
            boolean z16 = interfaceC5238gM16912e instanceof C1344e1;
            c1388t0 = interfaceC5238gM16912e;
            interfaceC5238g = interfaceC5238gM16912e;
            if (z16) {
                this.f33647l = (C1344e1) interfaceC5238g;
                c1388t0 = interfaceC5238g;
            }
        } else if (key instanceof PBEKey) {
            this.f33655t = (PBEParameterSpec) algorithmParameterSpec2;
            InterfaceC5238g interfaceC5238gM16913f5 = PBE.Util.m16913f(((PBEKey) key).getEncoded(), this.f33650o, this.f33651p, this.f33649n, this.f33652q * 8, this.f33655t, this.f33646k.mo16891b());
            boolean z17 = interfaceC5238gM16913f5 instanceof C1344e1;
            c1388t0 = interfaceC5238gM16913f5;
            interfaceC5238g = interfaceC5238gM16913f5;
            if (z17) {
                this.f33647l = (C1344e1) interfaceC5238g;
                c1388t0 = interfaceC5238g;
            }
        } else {
            if (i12 == 0 || i12 == 4 || i12 == 1 || i12 == 5) {
                throw new InvalidKeyException("Algorithm requires a PBE key");
            }
            c1388t0 = new C1388t0(key.getEncoded());
        }
        if (algorithmParameterSpec2 instanceof PBEParameterSpec) {
            AlgorithmParameterSpec parameterSpec = ((PBEParameterSpec) algorithmParameterSpec2).getParameterSpec();
            if (!(parameterSpec instanceof IvParameterSpec) || ((IvParameterSpec) parameterSpec).getIV().length != 0) {
                algorithmParameterSpec2 = parameterSpec;
            }
        }
        try {
            if (!(algorithmParameterSpec2 instanceof C1489a)) {
                if (algorithmParameterSpec2 instanceof IvParameterSpec) {
                    if (this.f33652q != 0) {
                        IvParameterSpec ivParameterSpec = (IvParameterSpec) algorithmParameterSpec2;
                        if (ivParameterSpec.getIV().length != this.f33652q && !(this.f33646k instanceof AEADGenericBlockCipher) && this.f33654s) {
                            throw new InvalidAlgorithmParameterException(AbstractC6317a.m14169m(new StringBuilder("IV must be "), this.f33652q, " bytes long."));
                        }
                        C1344e1 c1344e6 = c1388t0 instanceof C1344e1 ? new C1344e1(((C1344e1) c1388t0).f5516b, ivParameterSpec.getIV()) : new C1344e1(c1388t0, ivParameterSpec.getIV());
                        this.f33647l = c1344e6;
                        interfaceC5238g3 = c1344e6;
                    } else {
                        String str = this.f33657v;
                        interfaceC5238g3 = c1388t0;
                        if (str != null) {
                            interfaceC5238g3 = c1388t0;
                            if (str.equals("ECB")) {
                                throw new InvalidAlgorithmParameterException("ECB mode does not use an IV");
                            }
                        }
                    }
                } else if (algorithmParameterSpec2 instanceof C1495g) {
                    C1495g c1495g3 = (C1495g) algorithmParameterSpec2;
                    byte[] bArr3 = c1495g3.f6022a;
                    C1350g1 c1350g3 = new C1350g1(new C1388t0(key.getEncoded()), AbstractC1064d.m2647h(c1495g3.f6023b));
                    if (AbstractC1064d.m2647h(bArr3) == null || this.f33652q == 0) {
                        interfaceC5238g3 = c1350g3;
                    } else {
                        c1344e1 = new C1344e1(c1350g3, AbstractC1064d.m2647h(bArr3));
                        this.f33647l = c1344e1;
                        interfaceC5238g3 = c1344e1;
                    }
                } else if (algorithmParameterSpec2 instanceof RC2ParameterSpec) {
                    RC2ParameterSpec rC2ParameterSpec = (RC2ParameterSpec) algorithmParameterSpec2;
                    C1356i1 c1356i1 = new C1356i1(key.getEncoded(), rC2ParameterSpec.getEffectiveKeyBits());
                    interfaceC5238g2 = c1356i1;
                    if (rC2ParameterSpec.getIV() != null) {
                        interfaceC5238g2 = c1356i1;
                        if (this.f33652q != 0) {
                            c1344e1 = new C1344e1(c1356i1, rC2ParameterSpec.getIV());
                            this.f33647l = c1344e1;
                            interfaceC5238g3 = c1344e1;
                        }
                    }
                    interfaceC5238g3 = interfaceC5238g2;
                } else if (algorithmParameterSpec2 instanceof RC5ParameterSpec) {
                    RC5ParameterSpec rC5ParameterSpec = (RC5ParameterSpec) algorithmParameterSpec2;
                    byte[] encoded = key.getEncoded();
                    int rounds = rC5ParameterSpec.getRounds();
                    C1359j1 c1359j1 = new C1359j1();
                    if (encoded.length <= 255) {
                        byte[] bArr4 = new byte[encoded.length];
                        c1359j1.f5555a = bArr4;
                        c1359j1.f5556b = rounds;
                        System.arraycopy(encoded, 0, bArr4, 0, encoded.length);
                        if (!interfaceC5232d.mo11669b().startsWith("RC5")) {
                            throw new InvalidAlgorithmParameterException("RC5 parameters passed to a cipher that is not RC5.");
                        }
                        if (interfaceC5232d.mo11669b().equals("RC5-32")) {
                            if (rC5ParameterSpec.getWordSize() != 32) {
                                throw new InvalidAlgorithmParameterException("RC5 already set up for a word size of 32 not " + rC5ParameterSpec.getWordSize() + ".");
                            }
                        } else if (interfaceC5232d.mo11669b().equals("RC5-64") && rC5ParameterSpec.getWordSize() != 64) {
                            throw new InvalidAlgorithmParameterException("RC5 already set up for a word size of 64 not " + rC5ParameterSpec.getWordSize() + ".");
                        }
                        interfaceC5238g2 = c1359j1;
                        if (rC5ParameterSpec.getIV() != null) {
                            interfaceC5238g2 = c1359j1;
                            if (this.f33652q != 0) {
                                c1344e1 = new C1344e1(c1359j1, rC5ParameterSpec.getIV());
                                this.f33647l = c1344e1;
                                interfaceC5238g3 = c1344e1;
                            }
                        }
                        interfaceC5238g3 = interfaceC5238g2;
                    } else {
                        throw new IllegalArgumentException("RC5 key length can be no greater than 255");
                    }
                } else {
                    interfaceC5238g3 = c1388t0;
                    if (GcmSpecUtil.m16907f(algorithmParameterSpec2)) {
                        if (!m16889a(this.f33657v) && !(this.f33646k instanceof AEADGenericBlockCipher)) {
                            throw new InvalidAlgorithmParameterException("GCMParameterSpec can only be used with AEAD modes.");
                        }
                        try {
                            c1330a = (C1330a) AccessController.doPrivileged(new GcmSpecUtil.C79573(c1388t0 instanceof C1344e1 ? (C1388t0) ((C1344e1) c1388t0).f5516b : (C1388t0) c1388t0, algorithmParameterSpec2));
                        } catch (Exception unused2) {
                            throw new InvalidAlgorithmParameterException("Cannot process GCMParameterSpec.");
                        }
                    } else if (algorithmParameterSpec2 != null) {
                        interfaceC5238g3 = c1388t0;
                        if (!(algorithmParameterSpec2 instanceof PBEParameterSpec)) {
                            throw new InvalidAlgorithmParameterException("unknown parameter type.");
                        }
                    }
                }
                c1347f1 = interfaceC5238g3;
                if (this.f33652q != 0) {
                    z9 = interfaceC5238g3 instanceof C1344e1;
                    c1347f1 = interfaceC5238g3;
                    if (!z9) {
                        z11 = interfaceC5238g3 instanceof C1330a;
                        c1347f1 = interfaceC5238g3;
                        if (!z11) {
                            if (secureRandom == null) {
                                secureRandomM12722b = AbstractC5254o.m12722b();
                            } else {
                                secureRandomM12722b = secureRandom;
                            }
                            if (i11 != 1 || i11 == 3) {
                                int i13 = this.f33652q;
                                byte[] bArr5 = new byte[i13];
                                secureRandomM12722b.nextBytes(bArr5);
                                C1344e1 c1344e7 = new C1344e1(interfaceC5238g3, bArr5, 0, i13);
                                this.f33647l = c1344e7;
                                c1347f1 = c1344e7;
                            } else {
                                c1347f1 = interfaceC5238g3;
                                if (this.f33646k.mo16894e().mo11669b().indexOf("PGPCFB") < 0) {
                                    throw new InvalidAlgorithmParameterException("no IV set when one expected");
                                }
                            }
                        }
                    }
                }
                if (secureRandom != null && this.f33653r) {
                    c1347f1 = new C1347f1(c1347f1, secureRandom);
                }
                if (i11 == 1) {
                    this.f33646k.mo16890a(true, c1347f1);
                } else {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            this.f33646k.mo16890a(true, c1347f1);
                        } else if (i11 != 4) {
                            throw new InvalidParameterException("unknown opmode " + i11 + " passed");
                        }
                    }
                    this.f33646k.mo16890a(false, c1347f1);
                }
                genericBlockCipher = this.f33646k;
                if ((genericBlockCipher instanceof AEADGenericBlockCipher) || this.f33648m != null) {
                    return;
                }
                this.f33648m = new C1330a((C1388t0) this.f33647l.f5516b, ((AEADGenericBlockCipher) genericBlockCipher).f33659a.mo21743i().length * 8, this.f33647l.f5515a, null);
                return;
            }
            if (!m16889a(this.f33657v) && !(this.f33646k instanceof AEADGenericBlockCipher)) {
                throw new InvalidAlgorithmParameterException("AEADParameterSpec can only be used with AEAD modes.");
            }
            C1489a c1489a = (C1489a) algorithmParameterSpec2;
            c1330a = new C1330a(c1388t0 instanceof C1344e1 ? (C1388t0) ((C1344e1) c1388t0).f5516b : (C1388t0) c1388t0, c1489a.f5984b, c1489a.getIV(), AbstractC1064d.m2647h(c1489a.f5983a));
            if (i11 == 1) {
                this.f33646k.mo16890a(true, c1347f1);
            } else {
                if (i11 != 2) {
                    if (i11 != 3) {
                        this.f33646k.mo16890a(true, c1347f1);
                    } else if (i11 != 4) {
                        throw new InvalidParameterException("unknown opmode " + i11 + " passed");
                    }
                }
                this.f33646k.mo16890a(false, c1347f1);
            }
            genericBlockCipher = this.f33646k;
            if (genericBlockCipher instanceof AEADGenericBlockCipher) {
                return;
            } else {
                return;
            }
        } catch (IllegalArgumentException e2) {
            throw new InvalidAlgorithmParameterException(e2.getMessage(), e2);
        } catch (Exception e11) {
            throw new BaseWrapCipher.InvalidKeyOrParametersException(e11, e11.getMessage());
        }
        this.f33648m = c1330a;
        interfaceC5238g3 = c1330a;
        c1347f1 = interfaceC5238g3;
        if (this.f33652q != 0) {
            z9 = interfaceC5238g3 instanceof C1344e1;
            c1347f1 = interfaceC5238g3;
            if (!z9) {
                z11 = interfaceC5238g3 instanceof C1330a;
                c1347f1 = interfaceC5238g3;
                if (!z11) {
                    if (secureRandom == null) {
                        secureRandomM12722b = AbstractC5254o.m12722b();
                    } else {
                        secureRandomM12722b = secureRandom;
                    }
                    if (i11 != 1) {
                        int i14 = this.f33652q;
                        byte[] bArr6 = new byte[i14];
                        secureRandomM12722b.nextBytes(bArr6);
                        C1344e1 c1344e8 = new C1344e1(interfaceC5238g3, bArr6, 0, i14);
                        this.f33647l = c1344e8;
                        c1347f1 = c1344e8;
                    } else {
                        int i15 = this.f33652q;
                        byte[] bArr7 = new byte[i15];
                        secureRandomM12722b.nextBytes(bArr7);
                        C1344e1 c1344e9 = new C1344e1(interfaceC5238g3, bArr7, 0, i15);
                        this.f33647l = c1344e9;
                        c1347f1 = c1344e9;
                    }
                }
            }
        }
        if (secureRandom != null) {
            c1347f1 = new C1347f1(c1347f1, secureRandom);
        }
    }

    public BaseBlockCipher(int i11, C12204c c12204c) {
        this.f33650o = -1;
        this.f33652q = 0;
        this.f33655t = null;
        this.f33656u = null;
        this.f33657v = null;
        this.f33649n = i11;
        this.f33644i = c12204c;
        this.f33654s = true;
        this.f33646k = new BufferedGenericBlockCipher(c12204c);
        this.f33652q = 16;
    }

    @Override // javax.crypto.CipherSpi
    public final void engineUpdateAAD(byte[] bArr, int i11, int i12) {
        this.f33646k.mo16898i(i11, i12, bArr);
    }

    public BaseBlockCipher(int i11, C12205d c12205d) {
        this.f33650o = -1;
        this.f33655t = null;
        this.f33656u = null;
        this.f33657v = null;
        this.f33649n = i11;
        this.f33644i = c12205d.f46193a;
        this.f33654s = false;
        this.f33652q = 12;
        this.f33646k = new AEADGenericBlockCipher(c12205d);
    }

    public BaseBlockCipher(InterfaceC5232d interfaceC5232d) {
        this.f33650o = -1;
        this.f33652q = 0;
        this.f33654s = true;
        this.f33655t = null;
        this.f33656u = null;
        this.f33657v = null;
        this.f33644i = interfaceC5232d;
        this.f33646k = new BufferedGenericBlockCipher(interfaceC5232d);
    }

    public BaseBlockCipher(InterfaceC5232d interfaceC5232d, boolean z9, int i11) {
        this.f33650o = -1;
        this.f33652q = 0;
        this.f33655t = null;
        this.f33656u = null;
        this.f33657v = null;
        this.f33644i = interfaceC5232d;
        this.f33654s = z9;
        this.f33646k = new BufferedGenericBlockCipher(interfaceC5232d);
        this.f33652q = i11 / 8;
    }

    public BaseBlockCipher(C5234e c5234e, boolean z9, int i11) {
        this.f33650o = -1;
        this.f33652q = 0;
        this.f33654s = true;
        this.f33655t = null;
        this.f33656u = null;
        this.f33657v = null;
        this.f33644i = c5234e.mo12707d();
        this.f33646k = new BufferedGenericBlockCipher(c5234e);
        this.f33654s = z9;
        this.f33652q = i11 / 8;
    }

    public BaseBlockCipher(BlockCipherProvider blockCipherProvider) {
        this.f33650o = -1;
        this.f33652q = 0;
        this.f33654s = true;
        this.f33655t = null;
        this.f33656u = null;
        this.f33657v = null;
        this.f33644i = blockCipherProvider.get();
        this.f33645j = blockCipherProvider;
        this.f33646k = new BufferedGenericBlockCipher(blockCipherProvider.get());
    }

    public BaseBlockCipher(C12204c c12204c, int i11, int i12, int i13, int i14) {
        this.f33654s = true;
        this.f33655t = null;
        this.f33656u = null;
        this.f33657v = null;
        this.f33644i = c12204c;
        this.f33650o = i11;
        this.f33651p = i12;
        this.f33649n = i13;
        this.f33652q = i14;
        this.f33646k = new BufferedGenericBlockCipher(c12204c);
    }

    public BaseBlockCipher(C12208g c12208g, int i11) {
        this.f33650o = -1;
        this.f33655t = null;
        this.f33656u = null;
        this.f33657v = null;
        this.f33644i = null;
        this.f33654s = true;
        this.f33652q = i11;
        this.f33646k = new AEADGenericBlockCipher(c12208g);
    }
}
