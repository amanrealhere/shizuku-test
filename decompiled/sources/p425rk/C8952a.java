package p425rk;

import android.os.Handler;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.IntelligentAnalyticsHelperWrapper;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.ScreenAiEngineIAManager;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineStage;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineState;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.p064ia.support.IaLog;
import com.samsung.android.p064ia.support.IaStatus;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p131ey.InterfaceC4422v0;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: rk.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8952a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PipelineStage f37257a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4422v0 f37258b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ScreenAiOption f37259c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f37260d;

    public /* synthetic */ C8952a(PipelineStage pipelineStage, InterfaceC4422v0 interfaceC4422v0, ScreenAiOption screenAiOption, long j11) {
        this.f37257a = pipelineStage;
        this.f37258b = interfaceC4422v0;
        this.f37259c = screenAiOption;
        this.f37260d = j11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ScreenAiEngineIAManager screenAiEngineIAManager;
        Handler handler;
        Snapshot snapShot = (Snapshot) obj;
        int i11 = PipelineStage.f16575k;
        AbstractC6405j.m14278f(snapShot, "snapShot");
        PipelineStage pipelineStage = this.f37257a;
        if (AbstractC0878d0.m2384z(pipelineStage.f16583h)) {
            boolean zMo4803e = this.f37258b.mo4803e(snapShot);
            pipelineStage.f16576a.mo6511c(pipelineStage.f16585j + " try emit - " + snapShot + " : " + zMo4803e, new Object[0]);
            if (snapShot.f16639b == PipelineState.END && (screenAiEngineIAManager = pipelineStage.f16584i) != null) {
                ScreenAiOption screenAiOption = this.f37259c;
                String strName = screenAiOption.f16502a.name();
                Locale locale = Locale.ROOT;
                String lowerCase = strName.toLowerCase(locale);
                AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
                String lowerCase2 = screenAiOption.f16503b.name().toLowerCase(locale);
                AbstractC6405j.m14277e(lowerCase2, "toLowerCase(...)");
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f37260d;
                int size = snapShot.data.size();
                ScreenAiEngineIAManager.Companion companion = ScreenAiEngineIAManager.f12857k;
                ConcurrentHashMap concurrentHashMap = screenAiEngineIAManager.f12861g;
                if (screenAiEngineIAManager.m6206a().mo6204a() == IaStatus.AVAILABLE) {
                    IntelligentAnalyticsHelperWrapper intelligentAnalyticsHelperWrapperM6206a = screenAiEngineIAManager.m6206a();
                    IaLog iaLogBuild = new IaLog.Builder("screen_ai_engine_pipeline").putLog("duration", String.valueOf(jCurrentTimeMillis)).putLog(CaptureRoutineContract.Tool.PARAM_SIZE, String.valueOf(size)).putLog(ExtensionConst.KEY_PARAM_FEATURE, lowerCase).putLog("sub_feature", lowerCase2).build();
                    AbstractC6405j.m14277e(iaLogBuild, "build(...)");
                    intelligentAnalyticsHelperWrapperM6206a.mo6205b(iaLogBuild);
                    if (screenAiEngineIAManager.f12863i && (handler = screenAiEngineIAManager.f12860f) != null) {
                        handler.removeCallbacksAndMessages(null);
                        CharSequence charSequence = (CharSequence) concurrentHashMap.get(lowerCase + "-" + lowerCase2);
                        if (charSequence == null || charSequence.length() == 0) {
                            concurrentHashMap.put(AbstractC10177l0.m19442h(lowerCase, "-", lowerCase2), String.valueOf(jCurrentTimeMillis));
                        } else {
                            concurrentHashMap.put(AbstractC10177l0.m19442h(lowerCase, "-", lowerCase2), String.valueOf(jCurrentTimeMillis));
                        }
                        concurrentHashMap.put("all_duration", String.valueOf(System.currentTimeMillis() - screenAiEngineIAManager.f12859e));
                        handler.postDelayed(screenAiEngineIAManager.f12864j, 2000L);
                    }
                }
            }
        }
        return Unit.f28134a;
    }
}
