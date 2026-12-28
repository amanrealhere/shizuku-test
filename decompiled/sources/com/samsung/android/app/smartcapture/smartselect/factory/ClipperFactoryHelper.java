package com.samsung.android.app.smartcapture.smartselect.factory;

import android.content.Context;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollectListener;
import com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollector;
import com.samsung.android.app.smartcapture.smartselect.collector.ShapeClipDataCollector;
import com.samsung.android.app.smartcapture.smartselect.filelooker.FileLooker;
import com.samsung.android.app.smartcapture.smartselect.filelooker.ShapeFileLooker;

/* JADX INFO: loaded from: classes.dex */
public interface ClipperFactoryHelper extends ClipperFactory {
    @Override // com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory
    /* JADX INFO: renamed from: a */
    default FileLooker mo7648a(Context context) {
        ShapeFileLooker shapeFileLooker = new ShapeFileLooker();
        shapeFileLooker.f15831a = context;
        return shapeFileLooker;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory
    /* JADX INFO: renamed from: b */
    default ClipDataCollector mo7649b(Context context, SmartClipMainService smartClipMainService, Rect rect, ClipDataCollectListener clipDataCollectListener) {
        ShapeClipDataCollector shapeClipDataCollector = new ShapeClipDataCollector();
        shapeClipDataCollector.f15817a = context;
        shapeClipDataCollector.f15819c = smartClipMainService;
        shapeClipDataCollector.f15818b = rect;
        shapeClipDataCollector.f15820d = clipDataCollectListener;
        return shapeClipDataCollector;
    }
}
