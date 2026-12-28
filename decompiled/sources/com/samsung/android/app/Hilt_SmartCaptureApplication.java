package com.samsung.android.app;

import android.app.Application;
import dagger.hilt.android.internal.managers.ApplicationComponentManager;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.internal.GeneratedComponentManager;
import nr.InterfaceC7643f;

/* JADX INFO: loaded from: classes.dex */
public abstract class Hilt_SmartCaptureApplication extends Application implements GeneratedComponentManager {
    private boolean injected = false;
    private final ApplicationComponentManager componentManager = new ApplicationComponentManager(new InterfaceC7643f() { // from class: com.samsung.android.app.Hilt_SmartCaptureApplication.1
        @Override // nr.InterfaceC7643f
        public Object get() {
            return DaggerSmartCaptureApplication_HiltComponents_SingletonC.builder().applicationContextModule(new ApplicationContextModule(Hilt_SmartCaptureApplication.this)).build();
        }
    });

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object generatedComponent() {
        return m22714componentManager().generatedComponent();
    }

    public void hiltInternalInject() {
        if (this.injected) {
            return;
        }
        this.injected = true;
        ((SmartCaptureApplication_GeneratedInjector) generatedComponent()).injectSmartCaptureApplication((SmartCaptureApplication) this);
    }

    @Override // android.app.Application
    public void onCreate() {
        hiltInternalInject();
        super.onCreate();
    }

    /* JADX INFO: renamed from: componentManager, reason: merged with bridge method [inline-methods] */
    public final ApplicationComponentManager m22714componentManager() {
        return this.componentManager;
    }
}
