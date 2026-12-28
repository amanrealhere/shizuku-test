package p141f7;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.jvm.internal.AbstractC6405j;
import p086d7.C3947e;
import p606z6.C13066y;

/* JADX INFO: renamed from: f7.h */
/* JADX INFO: loaded from: classes.dex */
public final class C4630h extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4631i f22789a;

    public C4630h(C4631i c4631i) {
        this.f22789a = c4631i;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
        AbstractC6405j.m14278f(network, "network");
        AbstractC6405j.m14278f(capabilities, "capabilities");
        C13066y.m22547e().m22549a(AbstractC4632j.f22792a, "Network capabilities changed: " + capabilities);
        this.f22789a.m12089h(new C3947e(capabilities.hasCapability(12), capabilities.hasCapability(16), capabilities.hasCapability(11) ^ true, capabilities.hasCapability(18)));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        AbstractC6405j.m14278f(network, "network");
        C13066y.m22547e().m22549a(AbstractC4632j.f22792a, "Network connection lost");
        C4631i c4631i = this.f22789a;
        c4631i.m12089h(AbstractC4632j.m12090a(c4631i.f22790f));
    }
}
