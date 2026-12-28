package com.aman.shizukutest;

import android.app.Application;

/** Initializes process-wide repositories and the shared Shizuku connection. */
public final class ScreenshotApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        CaptureCategoryStore.initialize(this);
        ScreenshotUserServiceManager.get(this).refreshAvailability();
        ScreenshotCaptureCoordinator.get(this);
    }
}
