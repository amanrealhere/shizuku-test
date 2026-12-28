package dz;

import android.net.http.X509TrustManagerExtensions;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p132ez.C4431a;
import p132ez.C4432b;
import p132ez.C4436f;
import p132ez.C4438h;
import p132ez.C4440j;
import p132ez.C4442l;
import p132ez.InterfaceC4443m;
import p204hz.C5539a;
import p474u9.AbstractC10085c7;
import p522w9.AbstractC10952a2;

/* JADX INFO: renamed from: dz.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4078a extends C4090m {

    /* JADX INFO: renamed from: d */
    public static final boolean f20967d = AbstractC10085c7.m19337c();

    /* JADX INFO: renamed from: c */
    public final ArrayList f20968c;

    public C4078a() {
        ArrayList arrayListM15704u = AbstractC7329l.m15704u(new InterfaceC4443m[]{AbstractC10085c7.m19337c() ? new C4431a() : null, new C4442l(C4436f.f21954f), new C4442l(C4440j.f21961a), new C4442l(C4438h.f21960a)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListM15704u) {
            if (((InterfaceC4443m) obj).mo11859b()) {
                arrayList.add(obj);
            }
        }
        this.f20968c = arrayList;
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: b */
    public final AbstractC10952a2 mo11519b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        C4432b c4432b = x509TrustManagerExtensions != null ? new C4432b(x509TrustManager, x509TrustManagerExtensions) : null;
        return c4432b != null ? c4432b : new C5539a(m11531c(x509TrustManager));
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: d */
    public final void mo11520d(SSLSocket sSLSocket, String str, List protocols) {
        Object next;
        AbstractC6405j.m14278f(protocols, "protocols");
        Iterator it = this.f20968c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((InterfaceC4443m) next).mo11858a(sSLSocket));
        InterfaceC4443m interfaceC4443m = (InterfaceC4443m) next;
        if (interfaceC4443m != null) {
            interfaceC4443m.mo11861d(sSLSocket, str, protocols);
        }
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: e */
    public final String mo11521e(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.f20968c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((InterfaceC4443m) next).mo11858a(sSLSocket));
        InterfaceC4443m interfaceC4443m = (InterfaceC4443m) next;
        if (interfaceC4443m != null) {
            return interfaceC4443m.mo11860c(sSLSocket);
        }
        return null;
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: f */
    public final boolean mo11522f(String hostname) {
        AbstractC6405j.m14278f(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }
}
