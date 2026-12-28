package w30;

import com.samsung.android.ocr.AbstractC2834b;
import d20.C3824d;
import java.security.AccessController;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import p410qz.C8783q;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: w30.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10927a extends Provider implements ConfigurableProvider {

    /* JADX INFO: renamed from: a */
    public static final HashMap f43549a = new HashMap();

    /* JADX INFO: renamed from: b */
    public static final String[] f43550b = {"SPHINCS", "LMS", "NH", "XMSS", "CMCE", "Frodo", "SABER", "Picnic", "NTRU", "Falcon", "NTRUPrime", "BIKE", "HQC", "Rainbow", "Mayo", "Snova", "NTRUPlus", "AIMer", "Faest", "QRUOV", "Haetae", "UOV", "MQOM", "SQIsign", "Hawk", "SDitH"};

    public C10927a() {
        super("BCPQC", 1.85d, "BouncyCastle Post-Quantum Security Provider v1.85");
        AccessController.doPrivileged(new C3824d(2, this));
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    /* JADX INFO: renamed from: a */
    public final boolean mo16799a(String str) {
        return containsKey("MessageDigest.".concat(str)) || containsKey("Alg.Alias.MessageDigest.".concat(str));
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    /* JADX INFO: renamed from: b */
    public final void mo16800b(String str, String str2, Map map) {
        mo16803e(str, str2);
        mo16801c(str, map);
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    /* JADX INFO: renamed from: c */
    public final void mo16801c(String str, Map map) {
        for (String str2 : map.keySet()) {
            String strM19442h = AbstractC10177l0.m19442h(str, " ", str2);
            if (containsKey(strM19442h)) {
                throw new IllegalStateException(AbstractC2834b.m8493j("duplicate provider attribute key (", strM19442h, ") found"));
            }
            put(strM19442h, map.get(str2));
        }
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    /* JADX INFO: renamed from: d */
    public final void mo16802d(String str, C8783q c8783q, String str2) {
        if (!containsKey(str + "." + str2)) {
            throw new IllegalStateException(AbstractC2834b.m8494k("primary key (", str, ".", str2, ") not found"));
        }
        mo16803e(str + "." + c8783q, str2);
        mo16803e(str + ".OID." + c8783q, str2);
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    /* JADX INFO: renamed from: e */
    public final void mo16803e(String str, String str2) {
        if (containsKey(str)) {
            throw new IllegalStateException(AbstractC2834b.m8493j("duplicate provider key (", str, ") found"));
        }
        put(str, str2);
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    /* JADX INFO: renamed from: f */
    public final void mo16804f(String str, C8783q c8783q, String str2, Map map) {
        mo16802d(str, c8783q, str2);
        mo16801c(str + "." + c8783q, map);
        mo16801c(str + ".OID." + c8783q, map);
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    /* JADX INFO: renamed from: g */
    public final void mo16805g(C8783q c8783q, AsymmetricKeyInfoConverter asymmetricKeyInfoConverter) {
        HashMap map = f43549a;
        synchronized (map) {
            map.put(c8783q, asymmetricKeyInfoConverter);
        }
    }
}
