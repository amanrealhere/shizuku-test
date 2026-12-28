package com.samsung.android.aidrawing.imagen.executor;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate;
import com.samsung.android.aidrawing.imagen.delegate.GeminiDelegate;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/executor/SketchToImageWeightBatchTestExecutor;", "Lcom/samsung/android/aidrawing/imagen/executor/ImagenExecutor;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SketchToImageWeightBatchTestExecutor extends ImagenExecutor {

    /* JADX INFO: renamed from: b */
    public final DrawingActivity f9269b;

    /* JADX INFO: renamed from: c */
    public final ControlNetDelegate f9270c;

    /* JADX INFO: renamed from: d */
    public final GeminiDelegate f9271d;

    public SketchToImageWeightBatchTestExecutor(DrawingActivity drawingActivity, ControlNetDelegate scribbleDelegate, GeminiDelegate geminiDelegate) {
        AbstractC6405j.m14278f(scribbleDelegate, "scribbleDelegate");
        AbstractC6405j.m14278f(geminiDelegate, "geminiDelegate");
        this.f9269b = drawingActivity;
        this.f9270c = scribbleDelegate;
        this.f9271d = geminiDelegate;
    }

    /* JADX INFO: renamed from: c */
    public final void m4963c(int i11, String str, String str2) throws IOException {
        if (str == null || str2 == null) {
            this.f9209a.m4852c("there is no sketch Image... return.", new Object[0]);
        } else {
            C6237f c6237f = AbstractC0899k0.f3948a;
            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new SketchToImageWeightBatchTestExecutor$execute$1(this, str, str2, i11, null), 3);
        }
    }
}
