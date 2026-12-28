package p395qg;

import android.content.Context;
import android.content.Intent;
import androidx.room.C0636e0;
import com.samsung.android.app.settings.developermenu.DeveloperMenuComponentKt;
import com.samsung.android.app.settings.developermenu.DeveloperMenuScreenshotHistoryKt;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ne.C7540a;
import ng.C7551d;
import p015ak.C0270e;
import p078d.C3624g;
import p302m4.C7152d;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.InterfaceC9679t0;

/* JADX INFO: renamed from: qg.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8582k implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36220a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Configuration.ScreenAiEngineConfiguration f36221b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function0 f36222c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Configuration.AiSelectConfiguration f36223d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f36224e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f36225f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f36226s;

    public /* synthetic */ C8582k(Configuration.AiSelectConfiguration aiSelectConfiguration, Function0 function0, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration, Context context, C3624g c3624g, Intent intent) {
        this.f36223d = aiSelectConfiguration;
        this.f36222c = function0;
        this.f36221b = screenAiEngineConfiguration;
        this.f36224e = context;
        this.f36225f = c3624g;
        this.f36226s = intent;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f36220a) {
            case 0:
                Context context = (Context) this.f36224e;
                C3624g c3624g = (C3624g) this.f36225f;
                Intent intent = (Intent) this.f36226s;
                C9663o c9663o = (C9663o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    Configuration.AiSelectConfiguration aiSelectConfiguration = this.f36223d;
                    boolean zM18861f = c9663o.m18861f(aiSelectConfiguration);
                    Object objM18834G = c9663o.m18834G();
                    C9664o0 c9664o0 = C9654l.f39858a;
                    if (zM18861f || objM18834G == c9664o0) {
                        objM18834G = new C8574c(aiSelectConfiguration, 2);
                        c9663o.m18852Z(objM18834G);
                    }
                    Function0 function0 = (Function0) objM18834G;
                    Object objM18834G2 = c9663o.m18834G();
                    if (objM18834G2 == c9664o0) {
                        objM18834G2 = new C7540a(28);
                        c9663o.m18852Z(objM18834G2);
                    }
                    DeveloperMenuComponentKt.m5530l(function0, (Function1) objM18834G2, "Free selection by drag", c9663o, 432);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    boolean zM18861f2 = c9663o.m18861f(aiSelectConfiguration);
                    Object objM18834G3 = c9663o.m18834G();
                    if (zM18861f2 || objM18834G3 == c9664o0) {
                        objM18834G3 = new C8574c(aiSelectConfiguration, 3);
                        c9663o.m18852Z(objM18834G3);
                    }
                    Function0 function1 = (Function0) objM18834G3;
                    Object objM18834G4 = c9663o.m18834G();
                    if (objM18834G4 == c9664o0) {
                        objM18834G4 = new C7540a(29);
                        c9663o.m18852Z(objM18834G4);
                    }
                    DeveloperMenuComponentKt.m5526h(function1, (Function1) objM18834G4, c9663o, 432);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    boolean zM18861f3 = c9663o.m18861f(aiSelectConfiguration);
                    Object objM18834G5 = c9663o.m18834G();
                    if (zM18861f3 || objM18834G5 == c9664o0) {
                        objM18834G5 = new C8574c(aiSelectConfiguration, 4);
                        c9663o.m18852Z(objM18834G5);
                    }
                    Function0 function2 = (Function0) objM18834G5;
                    Object objM18834G6 = c9663o.m18834G();
                    if (objM18834G6 == c9664o0) {
                        objM18834G6 = new C8576e(0);
                        c9663o.m18852Z(objM18834G6);
                    }
                    DeveloperMenuComponentKt.m5530l(function2, (Function1) objM18834G6, "CTS capsule call cts", c9663o, 432);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    boolean zM18861f4 = c9663o.m18861f(aiSelectConfiguration);
                    Object objM18834G7 = c9663o.m18834G();
                    if (zM18861f4 || objM18834G7 == c9664o0) {
                        objM18834G7 = new C8574c(aiSelectConfiguration, 5);
                        c9663o.m18852Z(objM18834G7);
                    }
                    Function0 function3 = (Function0) objM18834G7;
                    Function0 function4 = this.f36222c;
                    boolean zM18861f5 = c9663o.m18861f(function4);
                    Object objM18834G8 = c9663o.m18834G();
                    if (zM18861f5 || objM18834G8 == c9664o0) {
                        objM18834G8 = new C0636e0(1, function4);
                        c9663o.m18852Z(objM18834G8);
                    }
                    DeveloperMenuComponentKt.m5525g(function3, (Function1) objM18834G8, "Rune.SUPPORT_FAST_SELECTION", c9663o, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration = this.f36221b;
                    boolean zM18861f6 = c9663o.m18861f(screenAiEngineConfiguration);
                    Object objM18834G9 = c9663o.m18834G();
                    if (zM18861f6 || objM18834G9 == c9664o0) {
                        objM18834G9 = new C8577f(screenAiEngineConfiguration, 0);
                        c9663o.m18852Z(objM18834G9);
                    }
                    Function0 function5 = (Function0) objM18834G9;
                    boolean zM18861f7 = c9663o.m18861f(function4);
                    Object objM18834G10 = c9663o.m18834G();
                    if (zM18861f7 || objM18834G10 == c9664o0) {
                        objM18834G10 = new C0636e0(2, function4);
                        c9663o.m18852Z(objM18834G10);
                    }
                    DeveloperMenuComponentKt.m5530l(function5, (Function1) objM18834G10, "Enable telemetry data", c9663o, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    boolean zM18863h = c9663o.m18863h(context);
                    Object objM18834G11 = c9663o.m18834G();
                    if (zM18863h || objM18834G11 == c9664o0) {
                        objM18834G11 = new C7551d(context, 9);
                        c9663o.m18852Z(objM18834G11);
                    }
                    DeveloperMenuComponentKt.m5519a((Function0) objM18834G11, "Launch Selectopia (GoodLock)", c9663o, 48);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    boolean zM18863h2 = c9663o.m18863h(c3624g) | c9663o.m18863h(intent);
                    Object objM18834G12 = c9663o.m18834G();
                    if (zM18863h2 || objM18834G12 == c9664o0) {
                        objM18834G12 = new C0270e(19, c3624g, intent);
                        c9663o.m18852Z(objM18834G12);
                    }
                    DeveloperMenuComponentKt.m5519a((Function0) objM18834G12, "Extract data", c9663o, 48);
                }
                break;
            default:
                Function0 function6 = (Function0) this.f36224e;
                Function0 function7 = (Function0) this.f36225f;
                InterfaceC9679t0 interfaceC9679t0 = (InterfaceC9679t0) this.f36226s;
                C9663o c9663o2 = (C9663o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && c9663o2.m18879x()) {
                    c9663o2.m18838L();
                } else {
                    Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration2 = this.f36221b;
                    boolean zM18861f8 = c9663o2.m18861f(screenAiEngineConfiguration2);
                    Object objM18834G13 = c9663o2.m18834G();
                    C9664o0 c9664o1 = C9654l.f39858a;
                    if (zM18861f8 || objM18834G13 == c9664o1) {
                        objM18834G13 = new C8577f(screenAiEngineConfiguration2, 8);
                        c9663o2.m18852Z(objM18834G13);
                    }
                    Function0 function8 = (Function0) objM18834G13;
                    Function0 function9 = this.f36222c;
                    boolean zM18861f9 = c9663o2.m18861f(function9);
                    Object objM18834G14 = c9663o2.m18834G();
                    if (zM18861f9 || objM18834G14 == c9664o1) {
                        objM18834G14 = new C0636e0(10, function9);
                        c9663o2.m18852Z(objM18834G14);
                    }
                    DeveloperMenuComponentKt.m5525g(function8, (Function1) objM18834G14, "Rune.SUPPORT_MULTIMODAL_INFERENCE", c9663o2, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o2, 0);
                    Configuration.AiSelectConfiguration aiSelectConfiguration2 = this.f36223d;
                    boolean zM18861f10 = c9663o2.m18861f(aiSelectConfiguration2);
                    Object objM18834G15 = c9663o2.m18834G();
                    if (zM18861f10 || objM18834G15 == c9664o1) {
                        objM18834G15 = new C8574c(aiSelectConfiguration2, 11);
                        c9663o2.m18852Z(objM18834G15);
                    }
                    Function0 function10 = (Function0) objM18834G15;
                    boolean zM18861f11 = c9663o2.m18861f(function9);
                    Object objM18834G16 = c9663o2.m18834G();
                    if (zM18861f11 || objM18834G16 == c9664o1) {
                        objM18834G16 = new C0636e0(12, function9);
                        c9663o2.m18852Z(objM18834G16);
                    }
                    DeveloperMenuComponentKt.m5525g(function10, (Function1) objM18834G16, "Rune.SUPPORT_INSTAGRAM_CAPSULE", c9663o2, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o2, 0);
                    boolean zM18861f12 = c9663o2.m18861f(screenAiEngineConfiguration2);
                    Object objM18834G17 = c9663o2.m18834G();
                    if (zM18861f12 || objM18834G17 == c9664o1) {
                        objM18834G17 = new C8577f(screenAiEngineConfiguration2, 14);
                        c9663o2.m18852Z(objM18834G17);
                    }
                    Function0 function11 = (Function0) objM18834G17;
                    boolean zM18861f13 = c9663o2.m18861f(function9);
                    Object objM18834G18 = c9663o2.m18834G();
                    if (zM18861f13 || objM18834G18 == c9664o1) {
                        objM18834G18 = new C0636e0(13, function9);
                        c9663o2.m18852Z(objM18834G18);
                    }
                    DeveloperMenuComponentKt.m5525g(function11, (Function1) objM18834G18, "Rune.SUPPORT_OPEN_GRAPH", c9663o2, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o2, 0);
                    boolean zM18861f14 = c9663o2.m18861f(aiSelectConfiguration2);
                    Object objM18834G19 = c9663o2.m18834G();
                    if (zM18861f14 || objM18834G19 == c9664o1) {
                        objM18834G19 = new C8574c(aiSelectConfiguration2, 12);
                        c9663o2.m18852Z(objM18834G19);
                    }
                    Function0 function12 = (Function0) objM18834G19;
                    boolean zM18861f15 = c9663o2.m18861f(function9);
                    Object objM18834G20 = c9663o2.m18834G();
                    if (zM18861f15 || objM18834G20 == c9664o1) {
                        objM18834G20 = new C0636e0(14, function9);
                        c9663o2.m18852Z(objM18834G20);
                    }
                    DeveloperMenuComponentKt.m5525g(function12, (Function1) objM18834G20, "Rune.SUPPORT_AUTOMATION_READY", c9663o2, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o2, 0);
                    boolean zM18861f16 = c9663o2.m18861f(screenAiEngineConfiguration2);
                    Object objM18834G21 = c9663o2.m18834G();
                    if (zM18861f16 || objM18834G21 == c9664o1) {
                        objM18834G21 = new C8577f(screenAiEngineConfiguration2, 15);
                        c9663o2.m18852Z(objM18834G21);
                    }
                    Function0 function13 = (Function0) objM18834G21;
                    Object objM18834G22 = c9663o2.m18834G();
                    if (objM18834G22 == c9664o1) {
                        objM18834G22 = new C8576e(10);
                        c9663o2.m18852Z(objM18834G22);
                    }
                    DeveloperMenuComponentKt.m5530l(function13, (Function1) objM18834G22, "Enable Pre-classification", c9663o2, 432);
                    DeveloperMenuComponentKt.m5521c(c9663o2, 0);
                    boolean zM18861f17 = c9663o2.m18861f(screenAiEngineConfiguration2);
                    Object objM18834G23 = c9663o2.m18834G();
                    if (zM18861f17 || objM18834G23 == c9664o1) {
                        objM18834G23 = new C8577f(screenAiEngineConfiguration2, 9);
                        c9663o2.m18852Z(objM18834G23);
                    }
                    Function0 function14 = (Function0) objM18834G23;
                    Object objM18834G24 = c9663o2.m18834G();
                    if (objM18834G24 == c9664o1) {
                        objM18834G24 = new C8576e(5);
                        c9663o2.m18852Z(objM18834G24);
                    }
                    DeveloperMenuComponentKt.m5530l(function14, (Function1) objM18834G24, "Enable Post-classification", c9663o2, 432);
                    DeveloperMenuComponentKt.m5521c(c9663o2, 0);
                    boolean zM18861f18 = c9663o2.m18861f(aiSelectConfiguration2);
                    Object objM18834G25 = c9663o2.m18834G();
                    if (zM18861f18 || objM18834G25 == c9664o1) {
                        objM18834G25 = new C8574c(aiSelectConfiguration2, 9);
                        c9663o2.m18852Z(objM18834G25);
                    }
                    Function0 function15 = (Function0) objM18834G25;
                    Object objM18834G26 = c9663o2.m18834G();
                    if (objM18834G26 == c9664o1) {
                        objM18834G26 = new C8576e(6);
                        c9663o2.m18852Z(objM18834G26);
                    }
                    DeveloperMenuComponentKt.m5530l(function15, (Function1) objM18834G26, "Show MultimodalInference", c9663o2, 432);
                    DeveloperMenuComponentKt.m5521c(c9663o2, 0);
                    boolean zM18861f19 = c9663o2.m18861f(screenAiEngineConfiguration2);
                    Object objM18834G27 = c9663o2.m18834G();
                    if (zM18861f19 || objM18834G27 == c9664o1) {
                        objM18834G27 = new C8577f(screenAiEngineConfiguration2, 10);
                        c9663o2.m18852Z(objM18834G27);
                    }
                    Function0 function16 = (Function0) objM18834G27;
                    Object objM18834G28 = c9663o2.m18834G();
                    if (objM18834G28 == c9664o1) {
                        objM18834G28 = new C8576e(7);
                        c9663o2.m18852Z(objM18834G28);
                    }
                    DeveloperMenuComponentKt.m5524f(function16, (Function1) objM18834G28, "Default Small Vision Language Model", c9663o2, 432);
                    DeveloperMenuComponentKt.m5521c(c9663o2, 0);
                    boolean zM18861f20 = c9663o2.m18861f(screenAiEngineConfiguration2);
                    Object objM18834G29 = c9663o2.m18834G();
                    if (zM18861f20 || objM18834G29 == c9664o1) {
                        objM18834G29 = new C8577f(screenAiEngineConfiguration2, 11);
                        c9663o2.m18852Z(objM18834G29);
                    }
                    Function0 function17 = (Function0) objM18834G29;
                    boolean zM18861f21 = c9663o2.m18861f(function9);
                    Object objM18834G30 = c9663o2.m18834G();
                    if (zM18861f21 || objM18834G30 == c9664o1) {
                        objM18834G30 = new C0636e0(9, function9);
                        c9663o2.m18852Z(objM18834G30);
                    }
                    DeveloperMenuComponentKt.m5524f(function17, (Function1) objM18834G30, "Default LMM Solution", c9663o2, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o2, 0);
                    boolean zM18861f22 = c9663o2.m18861f(screenAiEngineConfiguration2);
                    Object objM18834G31 = c9663o2.m18834G();
                    if (zM18861f22 || objM18834G31 == c9664o1) {
                        objM18834G31 = new C8577f(screenAiEngineConfiguration2, 12);
                        c9663o2.m18852Z(objM18834G31);
                    }
                    Function0 function18 = (Function0) objM18834G31;
                    Object objM18834G32 = c9663o2.m18834G();
                    if (objM18834G32 == c9664o1) {
                        objM18834G32 = new C8576e(8);
                        c9663o2.m18852Z(objM18834G32);
                    }
                    DeveloperMenuComponentKt.m5530l(function18, (Function1) objM18834G32, "Enable Prompt with ocr results", c9663o2, 432);
                    DeveloperMenuComponentKt.m5521c(c9663o2, 0);
                    boolean zM18861f23 = c9663o2.m18861f(screenAiEngineConfiguration2);
                    Object objM18834G33 = c9663o2.m18834G();
                    if (zM18861f23 || objM18834G33 == c9664o1) {
                        objM18834G33 = new C8577f(screenAiEngineConfiguration2, 13);
                        c9663o2.m18852Z(objM18834G33);
                    }
                    Function0 function19 = (Function0) objM18834G33;
                    boolean zM18861f24 = c9663o2.m18861f(function9);
                    Object objM18834G34 = c9663o2.m18834G();
                    if (zM18861f24 || objM18834G34 == c9664o1) {
                        objM18834G34 = new C0636e0(11, function9);
                        c9663o2.m18852Z(objM18834G34);
                    }
                    DeveloperMenuComponentKt.m5530l(function19, (Function1) objM18834G34, "Enable NoDelay ScreenshotWork", c9663o2, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o2, 0);
                    Object objM18834G35 = c9663o2.m18834G();
                    if (objM18834G35 == c9664o1) {
                        objM18834G35 = new C7152d(2, function7);
                        c9663o2.m18852Z(objM18834G35);
                    }
                    DeveloperMenuComponentKt.m5519a((Function0) objM18834G35, "Show Screenshot History", c9663o2, 54);
                    if (((Boolean) interfaceC9679t0.getValue()).booleanValue()) {
                        c9663o2.m18843Q(1106551946);
                        DeveloperMenuScreenshotHistoryKt.m5534b(function6, c9663o2, 6);
                    } else {
                        c9663o2.m18843Q(1083155254);
                    }
                    c9663o2.m18871p(false);
                    boolean zM18861f25 = c9663o2.m18861f(aiSelectConfiguration2);
                    Object objM18834G36 = c9663o2.m18834G();
                    if (zM18861f25 || objM18834G36 == c9664o1) {
                        objM18834G36 = new C8574c(aiSelectConfiguration2, 10);
                        c9663o2.m18852Z(objM18834G36);
                    }
                    Function0 function20 = (Function0) objM18834G36;
                    Object objM18834G37 = c9663o2.m18834G();
                    if (objM18834G37 == c9664o1) {
                        objM18834G37 = new C8576e(9);
                        c9663o2.m18852Z(objM18834G37);
                    }
                    DeveloperMenuComponentKt.m5530l(function20, (Function1) objM18834G37, "Enable Past Data Include (AiSelect)", c9663o2, 432);
                }
                break;
        }
        return Unit.f28134a;
    }

    public /* synthetic */ C8582k(Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration, Function0 function0, Configuration.AiSelectConfiguration aiSelectConfiguration, Function0 function1, Function0 function2, InterfaceC9679t0 interfaceC9679t0) {
        this.f36221b = screenAiEngineConfiguration;
        this.f36222c = function0;
        this.f36223d = aiSelectConfiguration;
        this.f36224e = function1;
        this.f36225f = function2;
        this.f36226s = interfaceC9679t0;
    }
}
