package com.samsung.android.aidrawing.imagen.executor;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate;
import com.samsung.android.aidrawing.imagen.delegate.GeminiDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p405qu.C8703g;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/executor/ScribbleAutoBatchTestExecutor;", "Lcom/samsung/android/aidrawing/imagen/executor/ImagenExecutor;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScribbleAutoBatchTestExecutor extends ImagenExecutor {

    /* JADX INFO: renamed from: b */
    public final DrawingActivity f9210b;

    /* JADX INFO: renamed from: c */
    public final ControlNetDelegate f9211c;

    /* JADX INFO: renamed from: d */
    public final GeminiDelegate f9212d;

    public ScribbleAutoBatchTestExecutor(DrawingActivity drawingActivity, ControlNetDelegate scribbleDelegate, GeminiDelegate geminiDelegate) {
        AbstractC6405j.m14278f(scribbleDelegate, "scribbleDelegate");
        AbstractC6405j.m14278f(geminiDelegate, "geminiDelegate");
        this.f9210b = drawingActivity;
        this.f9211c = scribbleDelegate;
        this.f9212d = geminiDelegate;
    }

    /* JADX INFO: renamed from: c */
    public final void m4959c(String str, String str2, String str3) throws Throwable {
        if (str != null && str2 != null) {
            AbstractC0878d0.m2349G(C8703g.f36530a, new ScribbleAutoBatchTestExecutor$execute$1(this, str, str2, str3, null));
        } else {
            this.f9209a.m4852c("there is no sketch Image... return.", new Object[0]);
        }
    }
}
