package com.samsung.android.aidrawing.settings;

import android.content.SharedPreferences;
import com.samsung.android.aidrawing.application.DrawingActivity;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/settings/AiDrawingSettingsDialog;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingSettingsDialog {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f9464a;

    /* JADX INFO: renamed from: b */
    public final AiDrawingSettingsProvider f9465b;

    public AiDrawingSettingsDialog(DrawingActivity drawingActivity) {
        this.f9464a = drawingActivity.getSharedPreferences("ai_drawing", 0);
        this.f9465b = new AiDrawingSettingsProvider(drawingActivity);
    }
}
