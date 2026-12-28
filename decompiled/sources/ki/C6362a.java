package ki;

import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.ContextualIAManager;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.ScreenAiEngineIAManager;
import com.samsung.android.p064ia.support.IaLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ki.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6362a implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28070a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ IaLog.Builder f28071b;

    public /* synthetic */ C6362a(IaLog.Builder builder, int i11) {
        this.f28070a = i11;
        this.f28071b = builder;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i11 = this.f28070a;
        Unit unit = Unit.f28134a;
        IaLog.Builder builder = this.f28071b;
        String key = (String) obj;
        String value = (String) obj2;
        switch (i11) {
            case 0:
                ContextualIAManager.Companion companion = ContextualIAManager.f12843j;
                AbstractC6405j.m14278f(key, "key");
                AbstractC6405j.m14278f(value, "value");
                builder.putLog(key, value);
                break;
            default:
                ScreenAiEngineIAManager.Companion companion2 = ScreenAiEngineIAManager.f12857k;
                AbstractC6405j.m14278f(key, "key");
                AbstractC6405j.m14278f(value, "value");
                builder.putLog("duration_".concat(key), value);
                break;
        }
        return unit;
    }
}
