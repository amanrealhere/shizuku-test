package com.samsung.android.app.smartcapture.smartselect.factory;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.intentbuilder.IntentBuilder;
import com.samsung.android.app.smartcapture.smartselect.intentbuilder.RectangleIntentBuilder;
import com.samsung.android.app.smartcapture.smartselect.view.CropView;
import com.samsung.android.app.smartcapture.smartselect.view.CropViewSelectListener;
import com.samsung.android.app.smartcapture.smartselect.view.RectangleResizableCropView;

/* JADX INFO: loaded from: classes.dex */
public class RectangleResizableClipperFactory extends ResizableActionFactory implements ClipperFactoryHelper {
    @Override // com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory
    /* JADX INFO: renamed from: c */
    public final IntentBuilder mo7650c(Context context) {
        return new RectangleIntentBuilder(context, m7647g());
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory
    /* JADX INFO: renamed from: d */
    public final CropView mo7651d(Context context, SmartClipMainService smartClipMainService, CropViewSelectListener cropViewSelectListener) {
        RectangleResizableCropView rectangleResizableCropView = new RectangleResizableCropView(context, smartClipMainService, cropViewSelectListener);
        Log.m6501a("RectangleResizableCropView", "RectangleResizableCropView()");
        SmartCaptureSamsungAnalyticsUtils.m6200f("304");
        return rectangleResizableCropView;
    }
}
