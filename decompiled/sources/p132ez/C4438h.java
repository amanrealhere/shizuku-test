package p132ez;

import dz.C4081d;
import dz.C4090m;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.AbstractC6405j;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import p474u9.AbstractC10085c7;

/* JADX INFO: renamed from: ez.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C4438h implements InterfaceC4443m {

    /* JADX INFO: renamed from: a */
    public static final C4437g f21960a = new C4437g();

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: a */
    public final boolean mo11858a(SSLSocket sSLSocket) {
        return false;
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: b */
    public final boolean mo11859b() {
        boolean z9 = C4081d.f20970d;
        return C4081d.f20970d;
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: c */
    public final String mo11860c(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: d */
    public final void mo11861d(SSLSocket sSLSocket, String str, List protocols) {
        AbstractC6405j.m14278f(protocols, "protocols");
        if (mo11858a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            C4090m c4090m = C4090m.f20986a;
            parameters.setApplicationProtocols((String[]) AbstractC10085c7.m19335a(protocols).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
