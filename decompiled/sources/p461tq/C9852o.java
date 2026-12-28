package p461tq;

import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import md.C7247b;
import mu.AbstractC7329l;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p426rm.C8956d;
import p558xp.AbstractC12060b;
import p566xx.C12163m;

/* JADX INFO: renamed from: tq.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C9852o {

    /* JADX INFO: renamed from: d */
    public static final C12163m f40400d = new C12163m("^\\u2014 (.+) (.+)$");

    /* JADX INFO: renamed from: a */
    public final Long f40401a = 300L;

    /* JADX INFO: renamed from: b */
    public final Long f40402b = null;

    /* JADX INFO: renamed from: c */
    public final HashMap f40403c;

    public C9852o(int i11, ArrayList arrayList) {
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C9854p c9854p = (C9854p) it.next();
            String str = c9854p.f40407a;
            Pair pair = new Pair(str, m19075a(c9854p.f40408b));
            C9854p c9854p2 = (C9854p) map.get(pair);
            if (c9854p2 == null) {
                map.put(pair, c9854p);
                if (c9854p.f40409c == 4) {
                    Pair pair2 = new Pair(str, m19075a(C7247b.m15591x(c9854p.f40410d, str, 1)));
                    C9854p c9854p3 = (C9854p) map.get(pair2);
                    if (c9854p3 != null && !c9854p3.equals(c9854p)) {
                        throw new IllegalArgumentException("conflicting trusted vkey alias for " + pair2);
                    }
                    map.put(pair2, c9854p);
                } else {
                    continue;
                }
            } else if (!c9854p2.equals(c9854p)) {
                throw new IllegalArgumentException("conflicting trusted vkey for " + pair);
            }
        }
        this.f40403c = map;
    }

    /* JADX INFO: renamed from: a */
    public static String m19075a(byte[] bArr) {
        return AbstractC7329l.m15670D(bArr, "", new C8956d(12), 30);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m19076b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        try {
            byte[] bArrM15673G = AbstractC7329l.m15673G(new byte[]{48, 42, 48, 5, 6, 3, 43, 101, 112, 3, 33, 0}, bArr);
            BouncyCastleProvider bouncyCastleProvider = AbstractC12060b.f45906a;
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("Ed25519", bouncyCastleProvider).generatePublic(new X509EncodedKeySpec(bArrM15673G));
            AbstractC6405j.m14277e(publicKeyGeneratePublic, "generatePublic(...)");
            Signature signature = Signature.getInstance("Ed25519", bouncyCastleProvider);
            signature.initVerify(publicKeyGeneratePublic);
            signature.update(bArr2);
            return signature.verify(bArr3);
        } catch (SignatureException | Exception unused) {
            return false;
        }
    }
}
