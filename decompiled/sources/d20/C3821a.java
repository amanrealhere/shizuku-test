package d20;

import java.security.Security;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p115e8.C4206c;

/* JADX INFO: renamed from: d20.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3821a extends C4206c {

    /* JADX INFO: renamed from: c */
    public static volatile BouncyCastleProvider f20311c;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3821a() {
        Object provider;
        synchronized (C3821a.class) {
            try {
                provider = Security.getProvider("BC");
                if (!(provider instanceof BouncyCastleProvider)) {
                    if (f20311c == null) {
                        f20311c = new BouncyCastleProvider();
                    }
                    provider = f20311c;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        super(6, provider);
    }
}
