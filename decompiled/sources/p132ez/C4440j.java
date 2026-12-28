package p132ez;

import dz.C4084g;
import dz.C4090m;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.AbstractC6405j;
import org.conscrypt.Conscrypt;
import p474u9.AbstractC10085c7;

/* JADX INFO: renamed from: ez.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C4440j implements InterfaceC4443m {

    /* JADX INFO: renamed from: a */
    public static final C4439i f21961a = new C4439i();

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: a */
    public final boolean mo11858a(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: b */
    public final boolean mo11859b() {
        boolean z9 = C4084g.f20973d;
        return C4084g.f20973d;
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: c */
    public final String mo11860c(SSLSocket sSLSocket) {
        if (mo11858a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: d */
    public final void mo11861d(SSLSocket sSLSocket, String str, List protocols) {
        AbstractC6405j.m14278f(protocols, "protocols");
        if (mo11858a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            C4090m c4090m = C4090m.f20986a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) AbstractC10085c7.m19335a(protocols).toArray(new String[0]));
        }
    }
}
