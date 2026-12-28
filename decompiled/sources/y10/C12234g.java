package y10;

import f00.C4469b;
import java.security.KeyStore;
import p410qz.C8799v0;
import w10.InterfaceC10920b;

/* JADX INFO: renamed from: y10.g */
/* JADX INFO: loaded from: classes2.dex */
public class C12234g implements KeyStore.LoadStoreParameter {

    /* JADX INFO: renamed from: a */
    public final KeyStore.ProtectionParameter f46419a;

    /* JADX INFO: renamed from: b */
    public final C4469b f46420b;

    public C12234g(KeyStore.ProtectionParameter protectionParameter) {
        C4469b c4469b = new C4469b(InterfaceC10920b.f43526f, C8799v0.f36735b);
        this.f46419a = protectionParameter;
        this.f46420b = c4469b;
    }

    @Override // java.security.KeyStore.LoadStoreParameter
    public final KeyStore.ProtectionParameter getProtectionParameter() {
        return this.f46419a;
    }
}
