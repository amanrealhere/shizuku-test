package com.samsung.android.aidrawing.imagen.executor;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.data.SgeBitmaps;
import com.samsung.android.aidrawing.sketchedit.SGEComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/executor/SketchGuidedEditExecutor;", "Lcom/samsung/android/aidrawing/imagen/executor/ImagenExecutor;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SketchGuidedEditExecutor extends ImagenExecutor {

    /* JADX INFO: renamed from: b */
    public final SgeBitmaps f9225b;

    public SketchGuidedEditExecutor(DrawingActivity drawingActivity, SgeBitmaps sgeBitmaps) {
        AbstractC6405j.m14278f(sgeBitmaps, "sgeBitmaps");
        this.f9225b = sgeBitmaps;
    }

    /* JADX INFO: renamed from: c */
    public final void m4960c(CoroutineScope scope, SGEComponent sgeComponent) {
        AbstractC6405j.m14278f(scope, "scope");
        AbstractC6405j.m14278f(sgeComponent, "sgeComponent");
        AbstractC0878d0.m2345C(scope, null, null, new SketchGuidedEditExecutor$execute$1(this, sgeComponent, null), 3);
    }
}
