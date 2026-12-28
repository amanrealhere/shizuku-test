package p132ez;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ez.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C4442l implements InterfaceC4443m {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4441k f21962a;

    /* JADX INFO: renamed from: b */
    public InterfaceC4443m f21963b;

    public C4442l(InterfaceC4441k interfaceC4441k) {
        this.f21962a = interfaceC4441k;
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: a */
    public final boolean mo11858a(SSLSocket sSLSocket) {
        return this.f21962a.mo11863a(sSLSocket);
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: b */
    public final boolean mo11859b() {
        return true;
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: c */
    public final String mo11860c(SSLSocket sSLSocket) {
        InterfaceC4443m interfaceC4443mM11865e = m11865e(sSLSocket);
        if (interfaceC4443mM11865e != null) {
            return interfaceC4443mM11865e.mo11860c(sSLSocket);
        }
        return null;
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: d */
    public final void mo11861d(SSLSocket sSLSocket, String str, List protocols) {
        AbstractC6405j.m14278f(protocols, "protocols");
        InterfaceC4443m interfaceC4443mM11865e = m11865e(sSLSocket);
        if (interfaceC4443mM11865e != null) {
            interfaceC4443mM11865e.mo11861d(sSLSocket, str, protocols);
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized InterfaceC4443m m11865e(SSLSocket sSLSocket) {
        try {
            if (this.f21963b == null && this.f21962a.mo11863a(sSLSocket)) {
                this.f21963b = this.f21962a.mo11864b(sSLSocket);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f21963b;
    }
}
