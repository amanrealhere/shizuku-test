package org.bouncycastle.jcajce.provider.asymmetric.compositesignatures;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.InterfaceC5263v;
import h20.C5285b;
import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.HashMap;
import l00.C6479c0;
import l00.C6481d0;
import l00.C6485f0;
import l00.C6489h0;
import p410qz.C8783q;
import p514vz.InterfaceC10888a;
import t10.InterfaceC9705c;

/* JADX INFO: loaded from: classes2.dex */
public class CompositeIndex {

    /* JADX INFO: renamed from: a */
    public static final HashMap f32855a;

    /* JADX INFO: renamed from: b */
    public static final HashMap f32856b;

    /* JADX INFO: renamed from: c */
    public static final HashMap f32857c;

    static {
        HashMap map = new HashMap();
        f32855a = map;
        HashMap map2 = new HashMap();
        f32856b = map2;
        HashMap map3 = new HashMap();
        f32857c = map3;
        C8783q c8783q = InterfaceC10888a.f43402h;
        map.put(c8783q, new String[]{"ML-DSA-44", "RSASSA-PSS"});
        C8783q c8783q2 = InterfaceC10888a.f43403i;
        map.put(c8783q2, new String[]{"ML-DSA-44", "SHA256withRSA"});
        C8783q c8783q3 = InterfaceC10888a.f43404j;
        map.put(c8783q3, new String[]{"ML-DSA-44", "Ed25519"});
        C8783q c8783q4 = InterfaceC10888a.f43405k;
        map.put(c8783q4, new String[]{"ML-DSA-44", "SHA256withECDSA"});
        C8783q c8783q5 = InterfaceC10888a.f43406l;
        map.put(c8783q5, new String[]{"ML-DSA-65", "RSASSA-PSS"});
        C8783q c8783q6 = InterfaceC10888a.f43407m;
        map.put(c8783q6, new String[]{"ML-DSA-65", "SHA256withRSA"});
        C8783q c8783q7 = InterfaceC10888a.f43408n;
        map.put(c8783q7, new String[]{"ML-DSA-65", "RSASSA-PSS"});
        C8783q c8783q8 = InterfaceC10888a.f43409o;
        map.put(c8783q8, new String[]{"ML-DSA-65", "SHA384withRSA"});
        C8783q c8783q9 = InterfaceC10888a.f43410p;
        map.put(c8783q9, new String[]{"ML-DSA-65", "SHA256withECDSA"});
        C8783q c8783q10 = InterfaceC10888a.f43411q;
        map.put(c8783q10, new String[]{"ML-DSA-65", "SHA384withECDSA"});
        C8783q c8783q11 = InterfaceC10888a.f43412r;
        map.put(c8783q11, new String[]{"ML-DSA-65", "SHA256withECDSA"});
        C8783q c8783q12 = InterfaceC10888a.f43413s;
        map.put(c8783q12, new String[]{"ML-DSA-65", "Ed25519"});
        C8783q c8783q13 = InterfaceC10888a.f43414t;
        map.put(c8783q13, new String[]{"ML-DSA-87", "SHA384withECDSA"});
        C8783q c8783q14 = InterfaceC10888a.f43415u;
        map.put(c8783q14, new String[]{"ML-DSA-87", "SHA384withECDSA"});
        C8783q c8783q15 = InterfaceC10888a.f43416v;
        map.put(c8783q15, new String[]{"ML-DSA-87", "Ed448"});
        C8783q c8783q16 = InterfaceC10888a.f43417w;
        map.put(c8783q16, new String[]{"ML-DSA-87", "RSASSA-PSS"});
        C8783q c8783q17 = InterfaceC10888a.f43418x;
        map.put(c8783q17, new String[]{"ML-DSA-87", "RSASSA-PSS"});
        C8783q c8783q18 = InterfaceC10888a.f43419y;
        map.put(c8783q18, new String[]{"ML-DSA-87", "SHA512withECDSA"});
        C8783q c8783q19 = InterfaceC9705c.f40067x;
        BigInteger bigInteger = RSAKeyGenParameterSpec.F4;
        map2.put(c8783q19, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(SpenSettingSelectionInfo.FIND_TYPE_TABLE, bigInteger)});
        C8783q c8783q20 = InterfaceC9705c.f40068y;
        map2.put(c8783q20, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(SpenSettingSelectionInfo.FIND_TYPE_TABLE, bigInteger)});
        C8783q c8783q21 = InterfaceC9705c.f40069z;
        map2.put(c8783q21, new AlgorithmParameterSpec[]{null, null});
        C8783q c8783q22 = InterfaceC9705c.f40033A;
        map2.put(c8783q22, new AlgorithmParameterSpec[]{null, new C5285b("P-256")});
        C8783q c8783q23 = InterfaceC9705c.f40034B;
        map2.put(c8783q23, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(3072, bigInteger)});
        C8783q c8783q24 = InterfaceC9705c.f40035C;
        map2.put(c8783q24, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(3072, bigInteger)});
        C8783q c8783q25 = InterfaceC9705c.f40036D;
        map2.put(c8783q25, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(SpenSettingSelectionInfo.FIND_TYPE_WEB, bigInteger)});
        C8783q c8783q26 = InterfaceC9705c.f40037E;
        map2.put(c8783q26, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(SpenSettingSelectionInfo.FIND_TYPE_WEB, bigInteger)});
        C8783q c8783q27 = InterfaceC9705c.f40038F;
        map2.put(c8783q27, new AlgorithmParameterSpec[]{null, new C5285b("P-384")});
        C8783q c8783q28 = InterfaceC9705c.f40039G;
        map2.put(c8783q28, new AlgorithmParameterSpec[]{null, new C5285b("brainpoolP256r1")});
        C8783q c8783q29 = InterfaceC9705c.f40040H;
        map2.put(c8783q29, new AlgorithmParameterSpec[]{null, null});
        C8783q c8783q30 = InterfaceC9705c.f40041I;
        map2.put(c8783q30, new AlgorithmParameterSpec[]{null, new C5285b("P-384")});
        C8783q c8783q31 = InterfaceC9705c.f40042J;
        map2.put(c8783q31, new AlgorithmParameterSpec[]{null, new C5285b("brainpoolP384r1")});
        C8783q c8783q32 = InterfaceC9705c.f40043K;
        map2.put(c8783q32, new AlgorithmParameterSpec[]{null, null});
        map2.put(c8783q, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(SpenSettingSelectionInfo.FIND_TYPE_TABLE, bigInteger)});
        map2.put(c8783q2, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(SpenSettingSelectionInfo.FIND_TYPE_TABLE, bigInteger)});
        map2.put(c8783q3, new AlgorithmParameterSpec[]{null, null});
        map2.put(c8783q4, new AlgorithmParameterSpec[]{null, new C5285b("P-256")});
        map2.put(c8783q5, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(3072, bigInteger)});
        map2.put(c8783q6, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(3072, bigInteger)});
        map2.put(c8783q7, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(SpenSettingSelectionInfo.FIND_TYPE_WEB, bigInteger)});
        map2.put(c8783q8, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(SpenSettingSelectionInfo.FIND_TYPE_WEB, bigInteger)});
        map2.put(c8783q9, new AlgorithmParameterSpec[]{null, new C5285b("P-256")});
        map2.put(c8783q10, new AlgorithmParameterSpec[]{null, new C5285b("P-384")});
        map2.put(c8783q11, new AlgorithmParameterSpec[]{null, new C5285b("brainpoolP256r1")});
        map2.put(c8783q12, new AlgorithmParameterSpec[]{null, null});
        map2.put(c8783q13, new AlgorithmParameterSpec[]{null, new C5285b("P-384")});
        map2.put(c8783q14, new AlgorithmParameterSpec[]{null, new C5285b("brainpoolP384r1")});
        map2.put(c8783q15, new AlgorithmParameterSpec[]{null, null});
        map2.put(c8783q17, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(SpenSettingSelectionInfo.FIND_TYPE_WEB, bigInteger)});
        map2.put(c8783q18, new AlgorithmParameterSpec[]{null, new C5285b("P-521")});
        map2.put(c8783q16, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(3072, bigInteger)});
        map3.put(c8783q19, "HashMLDSA44-RSA2048-PSS-SHA256");
        map3.put(c8783q20, "HashMLDSA44-RSA2048-PKCS15-SHA256");
        map3.put(c8783q21, "HashMLDSA44-Ed25519-SHA512");
        map3.put(c8783q22, "HashMLDSA44-ECDSA-P256-SHA256");
        map3.put(c8783q23, "HashMLDSA65-RSA3072-PSS-SHA512");
        map3.put(c8783q24, "HashMLDSA65-RSA3072-PKCS15-SHA512");
        map3.put(c8783q25, "HashMLDSA65-RSA4096-PSS-SHA512");
        map3.put(c8783q26, "HashMLDSA65-RSA4096-PKCS15-SHA512");
        map3.put(c8783q27, "HashMLDSA65-ECDSA-P384-SHA512");
        map3.put(c8783q28, "HashMLDSA65-ECDSA-brainpoolP256r1-SHA512");
        map3.put(c8783q29, "HashMLDSA65-Ed25519-SHA512");
        map3.put(c8783q30, "HashMLDSA87-ECDSA-P384-SHA512");
        map3.put(c8783q31, "HashMLDSA87-ECDSA-brainpoolP384r1-SHA512");
        map3.put(c8783q32, "HashMLDSA87-Ed448-SHA512");
        map3.put(c8783q, "MLDSA44-RSA2048-PSS-SHA256");
        map3.put(c8783q2, "MLDSA44-RSA2048-PKCS15-SHA256");
        map3.put(c8783q3, "MLDSA44-Ed25519-SHA512");
        map3.put(c8783q4, "MLDSA44-ECDSA-P256-SHA256");
        map3.put(c8783q5, "MLDSA65-RSA3072-PSS-SHA512");
        map3.put(c8783q6, "MLDSA65-RSA3072-PKCS15-SHA512");
        map3.put(c8783q7, "MLDSA65-RSA4096-PSS-SHA512");
        map3.put(c8783q8, "MLDSA65-RSA4096-PKCS15-SHA512");
        map3.put(c8783q9, "MLDSA65-ECDSA-P256-SHA512");
        map3.put(c8783q10, "MLDSA65-ECDSA-P384-SHA512");
        map3.put(c8783q11, "MLDSA65-ECDSA-brainpoolP256r1-SHA512");
        map3.put(c8783q12, "MLDSA65-Ed25519-SHA512");
        map3.put(c8783q13, "MLDSA87-ECDSA-P384-SHA512");
        map3.put(c8783q14, "MLDSA87-ECDSA-brainpoolP384r1-SHA512");
        map3.put(c8783q15, "MLDSA87-Ed448-SHAKE256");
        map3.put(c8783q17, "MLDSA87-RSA4096-PSS-SHA512");
        map3.put(c8783q18, "MLDSA87-ECDSA-P521-SHA512");
        map3.put(c8783q16, "MLDSA87-RSA3072-PSS-SHA512");
    }

    /* JADX INFO: renamed from: a */
    public static String m16647a(String str) {
        if (str.indexOf("RSA") >= 0) {
            return "RSA";
        }
        return str.indexOf("ECDSA") >= 0 ? "EC" : str;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC5263v m16648b(C8783q c8783q) {
        String str = (String) f32857c.get(c8783q);
        if (str.endsWith("SHA256")) {
            return new C6479c0();
        }
        if (str.endsWith("SHA384")) {
            return new C6481d0();
        }
        return str.endsWith("SHA512") ? new C6485f0() : new C6489h0(256);
    }
}
