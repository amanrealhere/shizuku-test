package com.samsung.android.aidrawing.imagen.data.factory;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/factory/GeminiFactory;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class GeminiFactory {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f9173a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f9174b;

    public GeminiFactory(DrawingActivity drawingActivity) {
        this.f9173a = drawingActivity;
        Logger.f8663a.getClass();
        this.f9174b = Logger.Companion.m4849a("GeminiFactory");
    }
}
