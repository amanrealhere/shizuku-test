package com.samsung.android.app.smartcapture.smartselect.factory;

import android.content.Context;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollectListener;
import com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollector;
import com.samsung.android.app.smartcapture.smartselect.collector.GifClipDataCollector;
import com.samsung.android.app.smartcapture.smartselect.filelooker.FileLooker;
import com.samsung.android.app.smartcapture.smartselect.filelooker.GifFileLooker;
import com.samsung.android.app.smartcapture.smartselect.intentbuilder.GifIntentBuilder;
import com.samsung.android.app.smartcapture.smartselect.intentbuilder.IntentBuilder;
import com.samsung.android.app.smartcapture.smartselect.view.CropView;
import com.samsung.android.app.smartcapture.smartselect.view.CropViewSelectListener;
import com.samsung.android.app.smartcapture.smartselect.view.GifResizableCropView;

/* JADX INFO: loaded from: classes.dex */
public class GifClipperFactory implements ClipperFactory {
    @Override // com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory
    /* JADX INFO: renamed from: a */
    public final FileLooker mo7648a(Context context) {
        return new GifFileLooker(context);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory
    /* JADX INFO: renamed from: b */
    public final ClipDataCollector mo7649b(Context context, SmartClipMainService smartClipMainService, Rect rect, ClipDataCollectListener clipDataCollectListener) {
        return new GifClipDataCollector(context, rect, clipDataCollectListener);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory
    /* JADX INFO: renamed from: c */
    public final IntentBuilder mo7650c(Context context) {
        GifIntentBuilder gifIntentBuilder = new GifIntentBuilder();
        gifIntentBuilder.f15835i = context;
        return gifIntentBuilder;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory
    /* JADX INFO: renamed from: d */
    public final CropView mo7651d(Context context, SmartClipMainService smartClipMainService, CropViewSelectListener cropViewSelectListener) {
        return new GifResizableCropView(context, smartClipMainService, cropViewSelectListener);
    }
}
