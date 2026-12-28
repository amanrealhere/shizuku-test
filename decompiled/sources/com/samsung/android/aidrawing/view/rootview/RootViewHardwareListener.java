package com.samsung.android.aidrawing.view.rootview;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.utils.HardwareKeyWatcher;
import com.samsung.android.aidrawing.common.utils.HardwareKeyWatcher.InnerReceiver;
import com.samsung.android.aidrawing.databinding.ActivityDrawingBinding;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/rootview/RootViewHardwareListener;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RootViewHardwareListener {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f9768a;

    /* JADX INFO: renamed from: b */
    public final HardwareKeyWatcher f9769b;

    public RootViewHardwareListener(DrawingActivity drawingActivity, ActivityDrawingBinding activityDrawingBinding) {
        Logger.f8663a.getClass();
        this.f9768a = Logger.Companion.m4849a("RootViewHardwareListener");
        HardwareKeyWatcher hardwareKeyWatcher = new HardwareKeyWatcher(drawingActivity);
        hardwareKeyWatcher.f8730d = new RootViewHardwareListener$hardwareKeyWatcher$1$1(this);
        hardwareKeyWatcher.f8731e = hardwareKeyWatcher.new InnerReceiver();
        this.f9769b = hardwareKeyWatcher;
    }
}
