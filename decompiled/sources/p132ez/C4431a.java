package p132ez;

import android.net.ssl.SSLSockets;
import dz.C4090m;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10085c7;

/* JADX INFO: renamed from: ez.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4431a implements InterfaceC4443m {
    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: a */
    public final boolean mo11858a(SSLSocket sSLSocket) {
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: b */
    public final boolean mo11859b() {
        C4090m c4090m = C4090m.f20986a;
        return AbstractC10085c7.m19337c();
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: c */
    public final String mo11860c(SSLSocket sSLSocket) {
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol == null ? true : applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: d */
    public final void mo11861d(SSLSocket sSLSocket, String str, List protocols) throws IOException {
        AbstractC6405j.m14278f(protocols, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            C4090m c4090m = C4090m.f20986a;
            sSLParameters.setApplicationProtocols((String[]) AbstractC10085c7.m19335a(protocols).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e2) {
            throw new IOException("Android internal error", e2);
        }
    }
}
