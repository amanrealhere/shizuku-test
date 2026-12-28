package p141f7;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import kotlin.jvm.internal.AbstractC6405j;
import p086d7.C3947e;
import p606z6.C13066y;

/* JADX INFO: renamed from: f7.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4632j {

    /* JADX INFO: renamed from: a */
    public static final String f22792a;

    static {
        String strM22548g = C13066y.m22548g("NetworkStateTracker");
        AbstractC6405j.m14277e(strM22548g, "tagWithPrefix(...)");
        f22792a = strM22548g;
    }

    /* JADX INFO: renamed from: a */
    public static final C3947e m12090a(ConnectivityManager connectivityManager) {
        boolean zHasCapability;
        String str = f22792a;
        AbstractC6405j.m14278f(connectivityManager, "<this>");
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            boolean z9 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
            try {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                zHasCapability = networkCapabilities != null ? networkCapabilities.hasCapability(16) : false;
            } catch (SecurityException e2) {
                C13066y.m22547e().m22552d(str, "Unable to validate active network", e2);
            }
            return new C3947e(z9, zHasCapability, connectivityManager.isActiveNetworkMetered(), (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) ? false : true);
        } catch (SecurityException e11) {
            C13066y.m22547e().m22552d(str, "Unable to get active network state", e11);
            return new C3947e(false, false, false, true);
        }
    }
}
