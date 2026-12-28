package com.samsung.android.aidrawing.imagen.bitmap;

import android.graphics.Bitmap;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.aidrawing.imagen.data.factory.ControlNetFactory;
import com.samsung.android.aidrawing.imagen.utils.BitmapProcessingUtil;
import com.samsung.android.aidrawing.imagen.utils.ImageDecoder;
import com.samsung.android.aidrawing.view.spen.SpenDrawingView;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0884f0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/bitmap/BitmapProvider;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BitmapProvider {

    /* JADX INFO: renamed from: a */
    public static final BitmapProvider f9156a = new BitmapProvider();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f9157b;

    static {
        Logger.f8663a.getClass();
        f9157b = Logger.Companion.m4849a("BitmapProvider");
    }

    private BitmapProvider() {
    }

    /* JADX INFO: renamed from: a */
    public static C0884f0 m4946a(DrawingActivity drawingActivity, ControlNetFactory scribbleFactory, SpenDrawingView spenDrawingView, Bitmap bitmap, String str) {
        AbstractC6405j.m14278f(scribbleFactory, "scribbleFactory");
        AbstractC6405j.m14278f(spenDrawingView, "spenDrawingView");
        C6237f c6237f = AbstractC0899k0.f3948a;
        return AbstractC0878d0.m2365g(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new BitmapProvider$getSourceImageForControlNetAsync$1(spenDrawingView, bitmap, scribbleFactory, drawingActivity, str, null), 3);
    }

    /* JADX INFO: renamed from: b */
    public static String m4947b(DrawingActivity drawingActivity, SpenDrawingView spenDrawingView, Bitmap bitmap) {
        AbstractC6405j.m14278f(spenDrawingView, "spenDrawingView");
        BitmapProvider bitmapProvider = f9156a;
        LoggerBase loggerBase = f9157b;
        if (bitmap != null) {
            loggerBase.m4853d("from AutoBatchImage.", new Object[0]);
            ImageDecoder imageDecoder = ImageDecoder.f9331a;
            bitmapProvider.getClass();
            Bitmap bitmapM4950e = m4950e(drawingActivity, bitmap);
            imageDecoder.getClass();
            return ImageDecoder.m4987c(bitmapM4950e);
        }
        if (spenDrawingView.m5139h()) {
            Bitmap bitmapM5132a = spenDrawingView.m5132a();
            if (bitmapM5132a == null) {
                return null;
            }
            loggerBase.m4853d("from sketch", new Object[0]);
            ImageDecoder imageDecoder2 = ImageDecoder.f9331a;
            bitmapProvider.getClass();
            Bitmap bitmapM4950e2 = m4950e(drawingActivity, bitmapM5132a);
            imageDecoder2.getClass();
            return ImageDecoder.m4987c(bitmapM4950e2);
        }
        FlowFactory.f8474a.getClass();
        Bitmap bitmap2 = (Bitmap) FlowFactory.f8475b.f8632Q.f8594e.f21943a.getValue();
        if (bitmap2 == null) {
            return null;
        }
        loggerBase.m4853d("from resultImage", new Object[0]);
        ImageDecoder imageDecoder3 = ImageDecoder.f9331a;
        bitmapProvider.getClass();
        Bitmap bitmapM4950e3 = m4950e(drawingActivity, bitmap2);
        imageDecoder3.getClass();
        return ImageDecoder.m4987c(bitmapM4950e3);
    }

    /* JADX INFO: renamed from: c */
    public static C0884f0 m4948c(BitmapProvider bitmapProvider, DrawingActivity drawingActivity, SpenDrawingView spenDrawingView) {
        bitmapProvider.getClass();
        AbstractC6405j.m14278f(spenDrawingView, "spenDrawingView");
        C6237f c6237f = AbstractC0899k0.f3948a;
        return AbstractC0878d0.m2365g(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new BitmapProvider$getSourceImageForScsAsync$1(spenDrawingView, drawingActivity, null), 3);
    }

    /* JADX INFO: renamed from: d */
    public static C0884f0 m4949d(DrawingActivity drawingActivity, Bitmap inputImage, String str) {
        AbstractC6405j.m14278f(inputImage, "inputImage");
        C6237f c6237f = AbstractC0899k0.f3948a;
        return AbstractC0878d0.m2365g(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new BitmapProvider$getSourceImageForScsAsyncForTest$1(inputImage, drawingActivity, str, null), 3);
    }

    /* JADX INFO: renamed from: e */
    public static Bitmap m4950e(DrawingActivity drawingActivity, Bitmap bitmap) {
        BitmapProcessingUtil.f9315a.getClass();
        Bitmap bitmapM4979f = BitmapProcessingUtil.m4979f(drawingActivity, bitmap);
        DeviceUtils.f8709a.getClass();
        return DeviceUtils.m4886e(drawingActivity) ? BitmapProcessingUtil.m4978e(bitmapM4979f) : bitmapM4979f;
    }
}
