package com.samsung.android.app.smartcapture.aiassist.controller.display;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.display.DisplayManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.TentStateManager;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p099dq.C4010a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/display/DisplayStateManager;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DisplayStateManager {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f11286a;

    /* JADX INFO: renamed from: b */
    public int f11287b;

    /* JADX INFO: renamed from: c */
    public int f11288c;

    /* JADX INFO: renamed from: d */
    public boolean f11289d;

    /* JADX INFO: renamed from: e */
    public boolean f11290e;

    /* JADX INFO: renamed from: f */
    public int f11291f;

    /* JADX INFO: renamed from: g */
    public WeakReference f11292g;

    /* JADX INFO: renamed from: h */
    public Function1 f11293h;

    /* JADX INFO: renamed from: i */
    public final DisplayStateManager$displayListener$1 f11294i;

    /* JADX WARN: Type inference failed for: r0v4, types: [com.samsung.android.app.smartcapture.aiassist.controller.display.DisplayStateManager$displayListener$1] */
    public DisplayStateManager() {
        Logger.f13199a.getClass();
        this.f11286a = Logger.Companion.m6513b("DisplayStateManager");
        this.f11293h = new C4010a(24);
        this.f11294i = new DisplayManager.DisplayListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.display.DisplayStateManager$displayListener$1
            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayAdded(int i11) {
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayChanged(int i11) {
                Context baseContext;
                Resources resources;
                Activity activity = (Activity) this.f11295a.m5813a().get();
                boolean z9 = TentStateManager.m6373a(activity != null ? activity.getBaseContext() : null).f12988g;
                Activity activity2 = (Activity) this.f11295a.m5813a().get();
                int iM6334q = DeviceUtils.m6334q(activity2 != null ? activity2.getBaseContext() : null);
                LoggerBase loggerBase = this.f11295a.f11286a;
                StringBuilder sbM8502s = AbstractC2834b.m8502s("onDisplayChanged: displayId = ", ", folderState = ", " (1:Close, 0:Open) Tent mode = ", i11, iM6334q);
                sbM8502s.append(z9);
                loggerBase.m6514d(sbM8502s.toString(), new Object[0]);
                Activity activity3 = (Activity) this.f11295a.m5813a().get();
                if (DeviceUtils.m6339s0(activity3 != null ? activity3.getBaseContext() : null)) {
                    Activity activity4 = (Activity) this.f11295a.m5813a().get();
                    Configuration configuration = (activity4 == null || (baseContext = activity4.getBaseContext()) == null || (resources = baseContext.getResources()) == null) ? null : resources.getConfiguration();
                    Integer numValueOf = configuration != null ? Integer.valueOf(configuration.orientation) : null;
                    this.f11295a.f11286a.m6514d("onDisplayChanged orientation : ".concat((numValueOf != null && numValueOf.intValue() == 2) ? "LANDSCAPE" : "PORTRAIT"), new Object[0]);
                    int i12 = this.f11295a.f11287b;
                    if (numValueOf == null || i12 != numValueOf.intValue()) {
                        this.f11295a.f11293h.invoke(Boolean.TRUE);
                    }
                }
                DisplayStateManager displayStateManager = this.f11295a;
                boolean z11 = displayStateManager.f11289d;
                if (z9 != z11 && displayStateManager.f11288c != iM6334q) {
                    displayStateManager.f11289d = z9;
                    displayStateManager.f11288c = iM6334q;
                } else {
                    if (i11 >= 1) {
                        displayStateManager.f11286a.m6514d("onDisplayChanged : ai assist on cover screen", new Object[0]);
                        return;
                    }
                    if (z11 != z9 || displayStateManager.f11288c != iM6334q) {
                        displayStateManager.f11286a.m6514d("onDisplayChanged: stop ai assist", new Object[0]);
                        this.f11295a.f11293h.invoke(Boolean.TRUE);
                    }
                    DisplayStateManager displayStateManager2 = this.f11295a;
                    displayStateManager2.f11289d = z9;
                    displayStateManager2.f11288c = iM6334q;
                }
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayRemoved(int i11) {
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final WeakReference m5813a() {
        WeakReference weakReference = this.f11292g;
        if (weakReference != null) {
            return weakReference;
        }
        AbstractC6405j.m14283k("weakContext");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final void m5814b(Activity activity) {
        Resources resources;
        Configuration configuration;
        Resources resources2;
        Configuration configuration2;
        Resources resources3;
        Configuration configuration3;
        this.f11292g = new WeakReference(activity);
        Activity activity2 = (Activity) m5813a().get();
        int i11 = 0;
        this.f11287b = (activity2 == null || (resources3 = activity2.getResources()) == null || (configuration3 = resources3.getConfiguration()) == null) ? 0 : configuration3.orientation;
        Activity activity3 = (Activity) m5813a().get();
        this.f11290e = (activity3 == null || (resources2 = activity3.getResources()) == null || (configuration2 = resources2.getConfiguration()) == null) ? false : configuration2.isNightModeActive();
        Activity activity4 = (Activity) m5813a().get();
        if (activity4 != null && (resources = activity4.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
            i11 = configuration.densityDpi;
        }
        this.f11291f = i11;
        Activity activity5 = (Activity) m5813a().get();
        this.f11289d = TentStateManager.m6373a(activity5 != null ? activity5.getApplicationContext() : null).f12988g;
        Activity activity6 = (Activity) m5813a().get();
        this.f11288c = DeviceUtils.m6334q(activity6 != null ? activity6.getApplicationContext() : null);
    }
}
