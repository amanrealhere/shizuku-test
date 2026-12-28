package p081d2;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import p165g2.C5032a;

/* JADX INFO: renamed from: d2.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C3779o0 implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Configuration f20129a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5032a f20130b;

    public ComponentCallbacks2C3779o0(Configuration configuration, C5032a c5032a) {
        this.f20129a = configuration;
        this.f20130b = c5032a;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.f20129a;
        configuration2.updateFrom(configuration);
        Iterator it = this.f20130b.f23751a.entrySet().iterator();
        while (it.hasNext()) {
            if (((WeakReference) ((Map.Entry) it.next()).getValue()).get() != null) {
                throw new ClassCastException();
            }
            it.remove();
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f20130b.f23751a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i11) {
        this.f20130b.f23751a.clear();
    }
}
