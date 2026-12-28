package com.samsung.android.aidrawing.imagen.executor;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.flow.state.StateFlow;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate;
import com.samsung.android.aidrawing.imagen.delegate.GeminiDelegate;
import com.samsung.android.aidrawing.imagen.prompt.PromptGenerator;
import com.samsung.android.aidrawing.imagen.prompt.StyleRepository;
import com.samsung.android.aidrawing.imagen.prompt.StyleSet;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/executor/SketchToImageExecutor;", "Lcom/samsung/android/aidrawing/imagen/executor/ImagenExecutor;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SketchToImageExecutor extends ImagenExecutor {

    /* JADX INFO: renamed from: b */
    public final DrawingActivity f9228b;

    /* JADX INFO: renamed from: c */
    public final ControlNetDelegate f9229c;

    /* JADX INFO: renamed from: d */
    public final GeminiDelegate f9230d;

    /* JADX INFO: renamed from: e */
    public final StyleRepository f9231e;

    /* JADX INFO: renamed from: f */
    public final AiDrawingSettingsProvider f9232f;

    /* JADX INFO: renamed from: g */
    public final StateFlow f9233g;

    /* JADX INFO: renamed from: h */
    public final LoggerBase f9234h;

    public SketchToImageExecutor(DrawingActivity drawingActivity, ControlNetDelegate scribbleDelegate, GeminiDelegate geminiDelegate, StyleRepository styleRepository, AiDrawingSettingsProvider settingsProvider, StateFlow stateFlow) {
        AbstractC6405j.m14278f(scribbleDelegate, "scribbleDelegate");
        AbstractC6405j.m14278f(geminiDelegate, "geminiDelegate");
        AbstractC6405j.m14278f(styleRepository, "styleRepository");
        AbstractC6405j.m14278f(settingsProvider, "settingsProvider");
        AbstractC6405j.m14278f(stateFlow, "stateFlow");
        this.f9228b = drawingActivity;
        this.f9229c = scribbleDelegate;
        this.f9230d = geminiDelegate;
        this.f9231e = styleRepository;
        this.f9232f = settingsProvider;
        this.f9233g = stateFlow;
        Logger.f8663a.getClass();
        this.f9234h = Logger.Companion.m4849a("SketchToImageExecutor");
    }

    /* JADX INFO: renamed from: c */
    public final void m4961c(CoroutineScope scope, String str, String str2) throws IOException {
        AbstractC6405j.m14278f(scope, "scope");
        if (str == null || str2 == null) {
            this.f9234h.m4852c("there is no sketch Image... return.", new Object[0]);
            return;
        }
        StyleSet styleSet = (StyleSet) this.f9231e.f9310a.get(this.f9232f.m5037c());
        PromptGenerator.f9301b.getClass();
        PromptGenerator.Companion.m4972a(this.f9228b);
        styleSet.getClass();
        AbstractC0878d0.m2345C(scope, null, null, new SketchToImageExecutor$execute$1(this, str, PromptGenerator.m4968a(), str2, null), 3);
    }
}
