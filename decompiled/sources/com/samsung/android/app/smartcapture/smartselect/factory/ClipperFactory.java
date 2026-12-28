package com.samsung.android.app.smartcapture.smartselect.factory;

import android.content.Context;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollectListener;
import com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollector;
import com.samsung.android.app.smartcapture.smartselect.filelooker.FileLooker;
import com.samsung.android.app.smartcapture.smartselect.intentbuilder.IntentBuilder;
import com.samsung.android.app.smartcapture.smartselect.view.CropView;
import com.samsung.android.app.smartcapture.smartselect.view.CropViewSelectListener;

/* JADX INFO: loaded from: classes.dex */
public interface ClipperFactory {
    /* JADX INFO: renamed from: a */
    FileLooker mo7648a(Context context);

    /* JADX INFO: renamed from: b */
    ClipDataCollector mo7649b(Context context, SmartClipMainService smartClipMainService, Rect rect, ClipDataCollectListener clipDataCollectListener);

    /* JADX INFO: renamed from: c */
    IntentBuilder mo7650c(Context context);

    /* JADX INFO: renamed from: d */
    CropView mo7651d(Context context, SmartClipMainService smartClipMainService, CropViewSelectListener cropViewSelectListener);
}
