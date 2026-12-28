package p132ez;

import dz.C4084g;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: renamed from: ez.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C4439i implements InterfaceC4441k {
    @Override // p132ez.InterfaceC4441k
    /* JADX INFO: renamed from: a */
    public final boolean mo11863a(SSLSocket sSLSocket) {
        return C4084g.f20973d && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // p132ez.InterfaceC4441k
    /* JADX INFO: renamed from: b */
    public final InterfaceC4443m mo11864b(SSLSocket sSLSocket) {
        return new C4440j();
    }
}
