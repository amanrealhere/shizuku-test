package com.samsung.android.app.smartcapture.smartselect.factory;

import android.content.Context;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollectListener;
import com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollector;
import com.samsung.android.app.smartcapture.smartselect.collector.PinClipDataCollector;
import com.samsung.android.app.smartcapture.smartselect.filelooker.FileLooker;
import com.samsung.android.app.smartcapture.smartselect.filelooker.PinFileLooker;
import com.samsung.android.app.smartcapture.smartselect.intentbuilder.IntentBuilder;
import com.samsung.android.app.smartcapture.smartselect.intentbuilder.PinIntentBuilder;
import com.samsung.android.app.smartcapture.smartselect.view.CropView;
import com.samsung.android.app.smartcapture.smartselect.view.CropViewSelectListener;
import com.samsung.android.app.smartcapture.smartselect.view.PinResizableCropView;

/* JADX INFO: loaded from: classes.dex */
public class PinClipperFactory implements ClipperFactory {
    @Override // com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory
    /* JADX INFO: renamed from: a */
    public final FileLooker mo7648a(Context context) {
        PinFileLooker pinFileLooker = new PinFileLooker();
        pinFileLooker.f15829a = context;
        return pinFileLooker;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory
    /* JADX INFO: renamed from: b */
    public final ClipDataCollector mo7649b(Context context, SmartClipMainService smartClipMainService, Rect rect, ClipDataCollectListener clipDataCollectListener) {
        PinClipDataCollector pinClipDataCollector = new PinClipDataCollector();
        pinClipDataCollector.f15811a = context;
        pinClipDataCollector.f15814d = smartClipMainService;
        pinClipDataCollector.f15812b = rect;
        pinClipDataCollector.f15815e = clipDataCollectListener;
        return pinClipDataCollector;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory
    /* JADX INFO: renamed from: c */
    public final IntentBuilder mo7650c(Context context) {
        PinIntentBuilder pinIntentBuilder = new PinIntentBuilder();
        pinIntentBuilder.f15848i = context;
        return pinIntentBuilder;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory
    /* JADX INFO: renamed from: d */
    public final CropView mo7651d(Context context, SmartClipMainService smartClipMainService, CropViewSelectListener cropViewSelectListener) {
        PinResizableCropView pinResizableCropView = new PinResizableCropView(context, smartClipMainService, cropViewSelectListener);
        pinResizableCropView.f16254H2 = cropViewSelectListener;
        Log.m6501a("PinResizableCropView", "PinResizableCropView()");
        SmartCaptureSamsungAnalyticsUtils.m6200f("304");
        return pinResizableCropView;
    }
}
