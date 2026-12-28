package p086d7;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p606z6.C13066y;

/* JADX INFO: renamed from: d7.g */
/* JADX INFO: loaded from: classes.dex */
public final class C3949g extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a */
    public static final C3949g f20560a = new C3949g();

    /* JADX INFO: renamed from: b */
    public static final Object f20561b = new Object();

    /* JADX INFO: renamed from: c */
    public static final LinkedHashMap f20562c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public static NetworkCapabilities f20563d;

    /* JADX INFO: renamed from: e */
    public static boolean f20564e;

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        AbstractC6405j.m14278f(network, "network");
        AbstractC6405j.m14278f(networkCapabilities, "networkCapabilities");
        C13066y.m22547e().m22549a(AbstractC3954l.f20574a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        synchronized (f20561b) {
            try {
                f20563d = networkCapabilities;
                for (Map.Entry entry : f20562c.entrySet()) {
                    ((Function1) entry.getKey()).invoke(((NetworkRequest) entry.getValue()).canBeSatisfiedBy(networkCapabilities) ? C3943a.f20553a : new C3944b(7));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        AbstractC6405j.m14278f(network, "network");
        C13066y.m22547e().m22549a(AbstractC3954l.f20574a, "NetworkRequestConstraintController onLost callback");
        synchronized (f20561b) {
            f20563d = null;
            Iterator it = f20562c.keySet().iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(new C3944b(7));
            }
        }
    }
}
