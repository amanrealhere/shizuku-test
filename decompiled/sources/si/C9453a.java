package si;

import com.samsung.android.app.sdk.deepsky.objectcapture.popover.DesignStudioPopOverUtil;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.sep.SemFloatingFeatureWrapper;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import kotlin.jvm.functions.Function0;
import sy.C9565c0;
import sy.C9569g;
import sy.C9581s;
import sy.C9584v;
import sy.C9588z;

/* JADX INFO: renamed from: si.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9453a implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38873a;

    public /* synthetic */ C9453a(int i11) {
        this.f38873a = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Configuration.RuneDefined runeDefinedM6904v0;
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q;
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q2;
        Configuration.RuneDefined runeDefinedM6899q0;
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q3;
        boolean z9 = false;
        switch (this.f38873a) {
            case 0:
                Rune.f13043a.getClass();
                Rune.m6389h();
                return Boolean.FALSE;
            case 1:
                Rune rune = Rune.f13043a;
                boolean z11 = Rune.f13027S;
                Configuration configuration = Rune.f13011K;
                if (configuration == null || (screenAiEngineConfigurationM6776Q = configuration.m6776Q()) == null || (runeDefinedM6904v0 = screenAiEngineConfigurationM6776Q.m6904v0()) == null) {
                    runeDefinedM6904v0 = Configuration.RuneDefined.UNRECOGNIZED;
                }
                rune.getClass();
                return Boolean.valueOf(Rune.m6382a(z11, runeDefinedM6904v0));
            case 2:
                Configuration configuration2 = Rune.f13011K;
                if (((configuration2 == null || (screenAiEngineConfigurationM6776Q2 = configuration2.m6776Q()) == null) ? null : screenAiEngineConfigurationM6776Q2.m6892J0()) != Configuration.MultimodalInferenceSolution.NONE) {
                    DeviceUtils.m6313f0();
                }
                return Boolean.FALSE;
            case 3:
                Rune rune2 = Rune.f13043a;
                if (Rune.f13049c) {
                    rune2.getClass();
                    if (Rune.m6388g()) {
                        z9 = true;
                    }
                }
                Configuration configuration3 = Rune.f13011K;
                if (configuration3 == null || (screenAiEngineConfigurationM6776Q3 = configuration3.m6776Q()) == null || (runeDefinedM6899q0 = screenAiEngineConfigurationM6776Q3.m6899q0()) == null) {
                    runeDefinedM6899q0 = Configuration.RuneDefined.UNRECOGNIZED;
                }
                rune2.getClass();
                return Boolean.valueOf(Rune.m6382a(z9, runeDefinedM6899q0));
            case 4:
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6383b());
            case 5:
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6383b());
            case 6:
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6383b());
            case 7:
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6383b());
            case 8:
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6383b());
            case 9:
                Rune.f13043a.getClass();
                if (Rune.m6386e() && SemFloatingFeatureWrapper.m6628a("SEC_FLOATING_FEATURE_GENAI_SUPPORT_C2PA")) {
                    z9 = true;
                }
                return Boolean.valueOf(z9);
            case 10:
                Rune.f13043a.getClass();
                if (Rune.m6386e() && Rune.f13007I) {
                    z9 = true;
                }
                return Boolean.valueOf(z9);
            case 11:
                Classification.Companion companion = Classification.INSTANCE;
                return Boolean.TRUE;
            case 12:
                Classification.Companion companion2 = Classification.INSTANCE;
                Rune.f13043a.getClass();
                return Boolean.valueOf(!Rune.m6396o());
            case 13:
                Classification.Companion companion3 = Classification.INSTANCE;
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6394m());
            case 14:
                Classification.Companion companion4 = Classification.INSTANCE;
                return Boolean.FALSE;
            case 15:
                Classification.Companion companion5 = Classification.INSTANCE;
                Rune.f13043a.getClass();
                return Boolean.valueOf(!Rune.m6396o());
            case 16:
                Classification.Companion companion6 = Classification.INSTANCE;
                Rune.f13043a.getClass();
                return Boolean.valueOf(!Rune.m6396o());
            case 17:
                Classification.Companion companion7 = Classification.INSTANCE;
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6394m());
            case 18:
                Classification.Companion companion8 = Classification.INSTANCE;
                Rune.f13043a.getClass();
                return Boolean.valueOf(!Rune.m6396o());
            case 19:
                Classification.Companion companion9 = Classification.INSTANCE;
                Rune.f13043a.getClass();
                return Boolean.valueOf(!Rune.m6396o());
            case 20:
                Classification.Companion companion10 = Classification.INSTANCE;
                Rune.f13043a.getClass();
                return Boolean.valueOf(!Rune.m6396o());
            case 21:
                Classification.Companion companion11 = Classification.INSTANCE;
                return Boolean.valueOf(Rune.f13018N0);
            case 22:
                Classification.Companion companion12 = Classification.INSTANCE;
                Rune.f13043a.getClass();
                return Boolean.valueOf(!Rune.m6396o());
            case 23:
                return C9565c0.f39268b;
            case 24:
                return C9584v.f39308b;
            case 25:
                return C9581s.f39306b;
            case 26:
                return C9588z.f39314b;
            case 27:
                return C9569g.f39274b;
            case 28:
                return Boolean.valueOf(DesignStudioPopOverUtil.isDesktopDevice_delegate$lambda$0());
            default:
                return Boolean.valueOf(DesignStudioPopOverUtil.isFoldDevice_delegate$lambda$1());
        }
    }
}
