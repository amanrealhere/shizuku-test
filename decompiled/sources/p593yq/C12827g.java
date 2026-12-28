package p593yq;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import io.grpc.ManagedChannel;
import kotlin.jvm.internal.AbstractC6405j;
import p099dq.AbstractC4012c;
import p559xq.C12067g;

/* JADX INFO: renamed from: yq.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C12827g extends ConnectivityManager.NetworkCallback {
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        AbstractC6405j.m14278f(network, "network");
        AbstractC4012c.m11453e("SpacRuntime", "Network: The network is " + network);
        if (!C12832l.f47460J) {
            C12067g.f45921a.m21508z();
        }
        synchronized (C12832l.f47462L) {
            C12832l.f47460J = true;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        AbstractC6405j.m14278f(network, "network");
        AbstractC6405j.m14278f(networkCapabilities, "networkCapabilities");
        super.onCapabilitiesChanged(network, networkCapabilities);
        AbstractC4012c.m11453e("SpacRuntime", "Network: Capabilities changed for " + network + ". Capabilities: " + networkCapabilities);
        boolean zHasCapability = networkCapabilities.hasCapability(12);
        boolean zHasCapability2 = networkCapabilities.hasCapability(16);
        if (!zHasCapability || !zHasCapability2) {
            synchronized (C12832l.f47462L) {
                C12832l.f47460J = false;
            }
        } else {
            C12067g.f45921a.m21508z();
            synchronized (C12832l.f47462L) {
                C12832l.f47460J = true;
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        AbstractC6405j.m14278f(network, "network");
        AbstractC4012c.m11453e("SpacRuntime", "Network: The application no longer has a default network. The last default network was " + network);
        synchronized (C12067g.f45921a) {
            ManagedChannel managedChannel = C12067g.f45926f;
            C12067g.m21486e(managedChannel, "policyChannel");
            if (managedChannel != null) {
                managedChannel.mo13217P();
            }
            C12067g.m21489i(C12067g.f45934n, "gatewayChannel");
            C12067g.m21489i(C12067g.f45935o, "gatewayOhttpRelayChannel");
            C12067g.m21489i(C12067g.f45936p, "idsChannel");
            C12067g.m21489i(C12067g.f45937q, "tgsChannel");
            C12067g.m21489i(C12067g.f45938r, "tgsOhttpRelayChannel");
            C12067g.m21489i(C12067g.f45939s, "policyChannel");
            C12067g.m21489i(C12067g.f45940t, "fdsChannel");
        }
        synchronized (C12832l.f47462L) {
            C12832l.f47460J = false;
        }
    }
}
