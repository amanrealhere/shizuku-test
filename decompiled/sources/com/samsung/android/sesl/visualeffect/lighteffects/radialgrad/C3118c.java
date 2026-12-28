package com.samsung.android.sesl.visualeffect.lighteffects.radialgrad;

import android.animation.ValueAnimator;
import com.samsung.android.app.smartcapture.baseutil.log.FileLogger;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Pipeline;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkVideoObjectRemover;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3118c implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18557a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f18558b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18559c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f18560d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f18561e;

    public /* synthetic */ C3118c(PipelineDelegate pipelineDelegate, int i11, ScreenAiOption screenAiOption, ScreenAiOption screenAiOption2) {
        this.f18557a = 1;
        this.f18559c = pipelineDelegate;
        this.f18558b = i11;
        this.f18560d = screenAiOption;
        this.f18561e = screenAiOption2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f18557a;
        int i12 = this.f18558b;
        Object obj2 = this.f18561e;
        Object obj3 = this.f18560d;
        Object obj4 = this.f18559c;
        switch (i11) {
            case 0:
                return RadialGradControl.buildAnimations$lambda$10$lambda$9$buildWiggle$lambda$8((RadialGradControl) obj4, (SpotConfig) obj3, (RadialGradRenderEffect) obj2, i12, (ValueAnimator) obj);
            case 1:
                ScreenAiOption it = (ScreenAiOption) obj;
                int i13 = PipelineDelegate.f16513j;
                AbstractC6405j.m14278f(it, "it");
                FileLogger fileLogger = ((PipelineDelegate) obj4).f16516c;
                String strM7845a = ((ScreenAiOption) obj3).m7845a();
                fileLogger.mo6511c(AbstractC0073a.m167s(AbstractC2834b.m8499p("Create Dependency Pipeline ", i12, " - [", strM7845a, " -> "), ((ScreenAiOption) obj2).m7845a(), "]"), new Object[0]);
                Pipeline.f16509d.getClass();
                return Pipeline.Companion.m7849a();
            default:
                return VexFwkVideoObjectRemover.removeObject$lambda$9$lambda$3((VexFwkVideoObjectRemover.ObjectMask) obj4, (String) obj3, (String) obj2, i12, (VexFwkMetadataNative) obj);
        }
    }

    public /* synthetic */ C3118c(Object obj, Object obj2, Object obj3, int i11, int i12) {
        this.f18557a = i12;
        this.f18559c = obj;
        this.f18560d = obj2;
        this.f18561e = obj3;
        this.f18558b = i11;
    }
}
