package org.bouncycastle.jcajce.provider.asymmetric.compositekem;

import b50.AbstractC1071k;
import c50.AbstractC1559c;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h20.C5285b;
import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.HashMap;
import p410qz.C8783q;
import p514vz.InterfaceC10888a;

/* JADX INFO: loaded from: classes2.dex */
public class CompositeIndex {

    /* JADX INFO: renamed from: a */
    public static final HashMap f32839a = new HashMap();

    /* JADX INFO: renamed from: b */
    public static final HashMap f32840b = new HashMap();

    /* JADX INFO: renamed from: c */
    public static final HashMap f32841c = new HashMap();

    /* JADX INFO: renamed from: d */
    public static final HashMap f32842d;

    static {
        HashMap map = new HashMap();
        f32842d = map;
        C8783q c8783q = InterfaceC10888a.f43420z;
        m16636c(c8783q, "MLKEM768-RSA2048-SHA3-256", AbstractC1071k.m2676d("MLKEM768-RSAOAEP2048"), new String[]{"ML-KEM-768", "RSA"});
        C8783q c8783q2 = InterfaceC10888a.f43384A;
        m16636c(c8783q2, "MLKEM768-RSA3072-SHA3-256", AbstractC1071k.m2676d("MLKEM768-RSAOAEP3072"), new String[]{"ML-KEM-768", "RSA"});
        C8783q c8783q3 = InterfaceC10888a.f43385B;
        m16636c(c8783q3, "MLKEM768-RSA4096-SHA3-256", AbstractC1071k.m2676d("MLKEM768-RSAOAEP4096"), new String[]{"ML-KEM-768", "RSA"});
        C8783q c8783q4 = InterfaceC10888a.f43386C;
        m16636c(c8783q4, "MLKEM768-X25519-SHA3-256", AbstractC1559c.m3436a("5c2e2f2f5e5c"), new String[]{"ML-KEM-768", "X25519"});
        C8783q c8783q5 = InterfaceC10888a.f43387D;
        m16636c(c8783q5, "MLKEM768-ECDH-P256-SHA3-256", AbstractC1071k.m2676d("MLKEM768-P256"), new String[]{"ML-KEM-768", "EC"});
        C8783q c8783q6 = InterfaceC10888a.f43388E;
        m16636c(c8783q6, "MLKEM768-ECDH-P384-SHA3-256", AbstractC1071k.m2676d("MLKEM768-P384"), new String[]{"ML-KEM-768", "EC"});
        C8783q c8783q7 = InterfaceC10888a.f43389F;
        m16636c(c8783q7, "MLKEM768-ECDH-BP256-SHA3-256", AbstractC1071k.m2676d("MLKEM768-BP256"), new String[]{"ML-KEM-768", "EC"});
        C8783q c8783q8 = InterfaceC10888a.f43390G;
        m16636c(c8783q8, "MLKEM1024-RSA3072-SHA3-256", AbstractC1071k.m2676d("MLKEM1024-RSAOAEP3072"), new String[]{"ML-KEM-1024", "RSA"});
        C8783q c8783q9 = InterfaceC10888a.f43391H;
        m16636c(c8783q9, "MLKEM1024-ECDH-P384-SHA3-256", AbstractC1071k.m2676d("MLKEM1024-P384"), new String[]{"ML-KEM-1024", "EC"});
        C8783q c8783q10 = InterfaceC10888a.f43392I;
        m16636c(c8783q10, "MLKEM1024-ECDH-BP384-SHA3-256", AbstractC1071k.m2676d("MLKEM1024-BP384"), new String[]{"ML-KEM-1024", "EC"});
        C8783q c8783q11 = InterfaceC10888a.f43393J;
        m16636c(c8783q11, "MLKEM1024-X448-SHA3-256", AbstractC1071k.m2676d("MLKEM1024-X448"), new String[]{"ML-KEM-1024", "X448"});
        C8783q c8783q12 = InterfaceC10888a.f43394K;
        m16636c(c8783q12, "MLKEM1024-ECDH-P521-SHA3-256", AbstractC1071k.m2676d("MLKEM1024-P521"), new String[]{"ML-KEM-1024", "EC"});
        BigInteger bigInteger = RSAKeyGenParameterSpec.F4;
        map.put(c8783q, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(SpenSettingSelectionInfo.FIND_TYPE_TABLE, bigInteger)});
        map.put(c8783q2, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(3072, bigInteger)});
        map.put(c8783q3, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(SpenSettingSelectionInfo.FIND_TYPE_WEB, bigInteger)});
        map.put(c8783q4, new AlgorithmParameterSpec[]{null, null});
        map.put(c8783q5, new AlgorithmParameterSpec[]{null, new C5285b("P-256")});
        map.put(c8783q6, new AlgorithmParameterSpec[]{null, new C5285b("P-384")});
        map.put(c8783q7, new AlgorithmParameterSpec[]{null, new C5285b("brainpoolP256r1")});
        map.put(c8783q8, new AlgorithmParameterSpec[]{null, new RSAKeyGenParameterSpec(3072, bigInteger)});
        map.put(c8783q9, new AlgorithmParameterSpec[]{null, new C5285b("P-384")});
        map.put(c8783q10, new AlgorithmParameterSpec[]{null, new C5285b("brainpoolP384r1")});
        map.put(c8783q11, new AlgorithmParameterSpec[]{null, null});
        map.put(c8783q12, new AlgorithmParameterSpec[]{null, new C5285b("P-521")});
    }

    /* JADX INFO: renamed from: a */
    public static String m16634a(String str) {
        if (str.indexOf("RSA") >= 0) {
            return "RSA";
        }
        return str.indexOf("ECDSA") >= 0 ? "EC" : str;
    }

    /* JADX INFO: renamed from: b */
    public static String m16635b(C8783q c8783q) {
        String str = (String) f32840b.get(c8783q);
        if (str == null) {
            return null;
        }
        if (str.contains("RSA")) {
            return "RSA";
        }
        if (str.contains("ECDH")) {
            return "ECDH";
        }
        if (str.contains("X25519")) {
            return "X25519";
        }
        if (str.contains("X448")) {
            return "X448";
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static void m16636c(C8783q c8783q, String str, byte[] bArr, String[] strArr) {
        f32839a.put(c8783q, strArr);
        f32840b.put(c8783q, str);
        f32841c.put(c8783q, bArr);
    }
}
