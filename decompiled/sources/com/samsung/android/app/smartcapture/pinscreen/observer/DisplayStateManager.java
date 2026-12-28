package com.samsung.android.app.smartcapture.pinscreen.observer;

import android.content.Context;
import android.hardware.display.DisplayManager;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/observer/DisplayStateManager;", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DisplayStateManager {

    /* JADX INFO: renamed from: a */
    public final Context f13780a;

    /* JADX INFO: renamed from: b */
    public final int f13781b;

    /* JADX INFO: renamed from: c */
    public final Function0 f13782c;

    /* JADX INFO: renamed from: d */
    public final PinLoggerImpl f13783d;

    /* JADX INFO: renamed from: e */
    public DisplayManager f13784e;

    /* JADX INFO: renamed from: f */
    public DisplayStateManager$register$1 f13785f;

    public DisplayStateManager(Context context, int i11, Function0 stopServiceCallbacks) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(stopServiceCallbacks, "stopServiceCallbacks");
        this.f13780a = context;
        this.f13781b = i11;
        this.f13782c = stopServiceCallbacks;
        PinLogger.f13827a.getClass();
        this.f13783d = PinLogger.Companion.m6994a("DisplayStateManager");
    }
}
