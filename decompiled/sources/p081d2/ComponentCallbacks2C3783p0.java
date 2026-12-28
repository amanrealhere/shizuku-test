package p081d2;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import p165g2.C5033b;

/* JADX INFO: renamed from: d2.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C3783p0 implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5033b f20146a;

    public ComponentCallbacks2C3783p0(C5033b c5033b) {
        this.f20146a = c5033b;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        C5033b c5033b = this.f20146a;
        synchronized (c5033b) {
            c5033b.f23752a.m22450a();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        C5033b c5033b = this.f20146a;
        synchronized (c5033b) {
            c5033b.f23752a.m22450a();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i11) {
        C5033b c5033b = this.f20146a;
        synchronized (c5033b) {
            c5033b.f23752a.m22450a();
        }
    }
}
