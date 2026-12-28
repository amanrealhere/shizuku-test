package com.samsung.android.aidrawing.imagen.data.factory;

import android.graphics.Bitmap;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/factory/ControlNetFactory;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class ControlNetFactory {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f9172a;

    public ControlNetFactory(DrawingActivity drawingActivity) {
        this.f9172a = drawingActivity;
        new AiDrawingSettingsProvider(drawingActivity);
    }

    /* JADX INFO: renamed from: a */
    public abstract Bitmap mo4951a(Bitmap bitmap);
}
