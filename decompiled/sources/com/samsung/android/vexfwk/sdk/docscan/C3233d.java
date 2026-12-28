package com.samsung.android.vexfwk.sdk.docscan;

import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3233d implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18686a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f18687b;

    public /* synthetic */ C3233d(int i11, boolean z9) {
        this.f18686a = i11;
        this.f18687b = z9;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18686a) {
            case 0:
                return VexFwkDocDewarper.configure$lambda$2$lambda$1(this.f18687b, (VexFwkSessionConfigRequest.Builder) obj);
            case 1:
                return VexFwkDocDewarper.configure$lambda$2(this.f18687b, (VexFwkDocDewarper) obj);
            case 2:
                return VexFwkDocRefiner.configure$lambda$2(this.f18687b, (VexFwkDocRefiner) obj);
            case 3:
                return VexFwkDocRefiner.configure$lambda$2$lambda$1(this.f18687b, (VexFwkSessionConfigRequest.Builder) obj);
            case 4:
                TextExtractionDrawHelper it = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it, "it");
                it.setSelectionHandleMovingEnabled(this.f18687b);
                return Unit.f28134a;
            case 5:
                TextExtractionDrawHelper it2 = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it2, "it");
                it2.setMagnifierEnabled(this.f18687b);
                return Unit.f28134a;
            case 6:
                TextExtractionDrawHelper it3 = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it3, "it");
                it3.setImeVisible(this.f18687b);
                return Unit.f28134a;
            case 7:
                Configuration.AiSelectConfiguration.Builder builder = (Configuration.AiSelectConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder, "builder");
                builder.m6821I(this.f18687b);
                return builder;
            case 8:
                Configuration.AiSelectConfiguration.Builder builder2 = (Configuration.AiSelectConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder2, "builder");
                builder2.m6830R(this.f18687b);
                return builder2;
            case 9:
                Configuration.AiSelectConfiguration.Builder builder3 = (Configuration.AiSelectConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder3, "builder");
                builder3.m6831S(this.f18687b);
                return builder3;
            case 10:
                Configuration.AiSelectConfiguration.Builder builder4 = (Configuration.AiSelectConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder4, "builder");
                builder4.m6833U(this.f18687b);
                return builder4;
            case 11:
                Configuration.AiSelectVIConfiguration.Builder builder5 = (Configuration.AiSelectVIConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder5, "builder");
                builder5.m6843C(this.f18687b);
                return builder5;
            case 12:
                Configuration.AiSelectConfiguration.Builder builder6 = (Configuration.AiSelectConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder6, "builder");
                builder6.m6826N(this.f18687b);
                return builder6;
            case 13:
                Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder7, "builder");
                builder7.m6909C(this.f18687b);
                return builder7;
            case 14:
                Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder8, "builder");
                builder8.m6922Q(this.f18687b);
                return builder8;
            case 15:
                Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder9, "builder");
                builder9.m6822J(this.f18687b);
                return builder9;
            case 16:
                Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder10, "builder");
                builder10.m6919N(this.f18687b);
                return builder10;
            case 17:
                Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder11, "builder");
                builder11.m6917L(this.f18687b);
                return builder11;
            case 18:
                Configuration.ScreenAiEngineConfiguration.Builder builder12 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder12, "builder");
                builder12.m6925T(this.f18687b);
                return builder12;
            case 19:
                Configuration.AiSelectConfiguration.Builder builder13 = (Configuration.AiSelectConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder13, "builder");
                builder13.m6828P(this.f18687b);
                return builder13;
            case 20:
                Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder14, "builder");
                builder14.m6921P(this.f18687b);
                return builder14;
            case 21:
                Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder15, "builder");
                builder15.m6926U(this.f18687b);
                return builder15;
            case 22:
                Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder16, "builder");
                builder16.m6818F(this.f18687b);
                return builder16;
            case 23:
                Configuration.AiSelectConfiguration.Builder builder17 = (Configuration.AiSelectConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder17, "builder");
                builder17.m6827O(this.f18687b);
                return builder17;
            default:
                Configuration.AiSelectConfiguration.Builder builder18 = (Configuration.AiSelectConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder18, "builder");
                builder18.m6829Q(this.f18687b);
                return builder18;
        }
    }
}
