package com.samsung.ai_select_object_detection;

import android.graphics.Bitmap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class Yolov11Ncnn {

    /* JADX INFO: renamed from: b */
    public static final AtomicBoolean f8360b = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    public long f8361a;

    public native float[] forward(long j11, Bitmap bitmap);

    public native long init();

    public native void release(long j11);
}
