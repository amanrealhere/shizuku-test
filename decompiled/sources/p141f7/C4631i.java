package p141f7;

import android.content.Context;
import android.net.ConnectivityManager;
import aq.C0726b0;
import kotlin.jvm.internal.AbstractC6405j;
import p606z6.C13066y;

/* JADX INFO: renamed from: f7.i */
/* JADX INFO: loaded from: classes.dex */
public final class C4631i extends AbstractC4628f {

    /* JADX INFO: renamed from: f */
    public final ConnectivityManager f22790f;

    /* JADX INFO: renamed from: g */
    public final C4630h f22791g;

    public C4631i(Context context, C0726b0 c0726b0) {
        super(context, c0726b0);
        Object systemService = ((Context) this.f22784b).getSystemService("connectivity");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f22790f = (ConnectivityManager) systemService;
        this.f22791g = new C4630h(this);
    }

    @Override // p141f7.AbstractC4628f
    /* JADX INFO: renamed from: e */
    public final Object mo12079e() {
        return AbstractC4632j.m12090a(this.f22790f);
    }

    @Override // p141f7.AbstractC4628f
    /* JADX INFO: renamed from: i */
    public final void mo12080i() {
        try {
            C13066y.m22547e().m22549a(AbstractC4632j.f22792a, "Registering network callback");
            ConnectivityManager connectivityManager = this.f22790f;
            C4630h networkCallback = this.f22791g;
            AbstractC6405j.m14278f(connectivityManager, "<this>");
            AbstractC6405j.m14278f(networkCallback, "networkCallback");
            connectivityManager.registerDefaultNetworkCallback(networkCallback);
        } catch (IllegalArgumentException e2) {
            C13066y.m22547e().m22552d(AbstractC4632j.f22792a, "Received exception while registering network callback", e2);
        } catch (SecurityException e11) {
            C13066y.m22547e().m22552d(AbstractC4632j.f22792a, "Received exception while registering network callback", e11);
        }
    }

    @Override // p141f7.AbstractC4628f
    /* JADX INFO: renamed from: j */
    public final void mo12081j() {
        try {
            C13066y.m22547e().m22549a(AbstractC4632j.f22792a, "Unregistering network callback");
            this.f22790f.unregisterNetworkCallback(this.f22791g);
        } catch (IllegalArgumentException e2) {
            C13066y.m22547e().m22552d(AbstractC4632j.f22792a, "Received exception while unregistering network callback", e2);
        } catch (SecurityException e11) {
            C13066y.m22547e().m22552d(AbstractC4632j.f22792a, "Received exception while unregistering network callback", e11);
        }
    }
}
