package p143f9;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p419r9.HandlerC8928e;

/* JADX INFO: renamed from: f9.c */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C4670c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: e */
    public static final ComponentCallbacks2C4670c f22863e = new ComponentCallbacks2C4670c();

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f22864a = new AtomicBoolean();

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f22865b = new AtomicBoolean();

    /* JADX INFO: renamed from: c */
    public final ArrayList f22866c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public boolean f22867d = false;

    /* JADX INFO: renamed from: a */
    public final void m12116a(boolean z9) {
        synchronized (f22863e) {
            try {
                Iterator it = this.f22866c.iterator();
                while (it.hasNext()) {
                    HandlerC8928e handlerC8928e = ((C4681n) it.next()).f22899a.f22884m;
                    handlerC8928e.sendMessage(handlerC8928e.obtainMessage(1, Boolean.valueOf(z9)));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean zCompareAndSet = this.f22864a.compareAndSet(true, false);
        this.f22865b.set(true);
        if (zCompareAndSet) {
            m12116a(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        boolean zCompareAndSet = this.f22864a.compareAndSet(true, false);
        this.f22865b.set(true);
        if (zCompareAndSet) {
            m12116a(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i11) {
        if (i11 == 20 && this.f22864a.compareAndSet(false, true)) {
            this.f22865b.set(true);
            m12116a(true);
        }
    }
}
