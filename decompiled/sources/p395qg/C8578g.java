package p395qg;

import androidx.room.C0636e0;
import com.samsung.android.app.settings.developermenu.DeveloperMenuComponentKt;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;

/* JADX INFO: renamed from: qg.g */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8578g implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36210a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Configuration.ScreenAiEngineConfiguration f36211b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function0 f36212c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Configuration.AiSelectConfiguration f36213d;

    public /* synthetic */ C8578g(Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration, Function0 function0, Configuration.AiSelectConfiguration aiSelectConfiguration, int i11) {
        this.f36210a = i11;
        this.f36211b = screenAiEngineConfiguration;
        this.f36212c = function0;
        this.f36213d = aiSelectConfiguration;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i11 = this.f36210a;
        C9663o c9663o = (C9663o) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i11) {
            case 0:
                if ((iIntValue & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration = this.f36211b;
                    boolean zM18861f = c9663o.m18861f(screenAiEngineConfiguration);
                    Object objM18834G = c9663o.m18834G();
                    C9664o0 c9664o0 = C9654l.f39858a;
                    if (zM18861f || objM18834G == c9664o0) {
                        objM18834G = new C8577f(screenAiEngineConfiguration, 24);
                        c9663o.m18852Z(objM18834G);
                    }
                    Function0 function0 = (Function0) objM18834G;
                    Function0 function1 = this.f36212c;
                    boolean zM18861f2 = c9663o.m18861f(function1);
                    Object objM18834G2 = c9663o.m18834G();
                    if (zM18861f2 || objM18834G2 == c9664o0) {
                        objM18834G2 = new C0636e0(20, function1);
                        c9663o.m18852Z(objM18834G2);
                    }
                    DeveloperMenuComponentKt.m5525g(function0, (Function1) objM18834G2, "Rune.SUPPORT_OBJECT_DETECTION", c9663o, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    boolean zM18861f3 = c9663o.m18861f(screenAiEngineConfiguration);
                    Object objM18834G3 = c9663o.m18834G();
                    if (zM18861f3 || objM18834G3 == c9664o0) {
                        objM18834G3 = new C8577f(screenAiEngineConfiguration, 25);
                        c9663o.m18852Z(objM18834G3);
                    }
                    Function0 function2 = (Function0) objM18834G3;
                    Object objM18834G4 = c9663o.m18834G();
                    if (objM18834G4 == c9664o0) {
                        objM18834G4 = new C8576e(16);
                        c9663o.m18852Z(objM18834G4);
                    }
                    DeveloperMenuComponentKt.m5524f(function2, (Function1) objM18834G4, "Default Solution", c9663o, 432);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    Configuration.AiSelectConfiguration aiSelectConfiguration = this.f36213d;
                    boolean zM18861f4 = c9663o.m18861f(aiSelectConfiguration);
                    Object objM18834G5 = c9663o.m18834G();
                    if (zM18861f4 || objM18834G5 == c9664o0) {
                        objM18834G5 = new C8574c(aiSelectConfiguration, 15);
                        c9663o.m18852Z(objM18834G5);
                    }
                    Function0 function3 = (Function0) objM18834G5;
                    Object objM18834G6 = c9663o.m18834G();
                    if (objM18834G6 == c9664o0) {
                        objM18834G6 = new C8576e(17);
                        c9663o.m18852Z(objM18834G6);
                    }
                    DeveloperMenuComponentKt.m5530l(function3, (Function1) objM18834G6, "Show Object Detection", c9663o, 432);
                }
                break;
            case 1:
                if ((iIntValue & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration2 = this.f36211b;
                    boolean zM18861f5 = c9663o.m18861f(screenAiEngineConfiguration2);
                    Object objM18834G7 = c9663o.m18834G();
                    C9664o0 c9664o1 = C9654l.f39858a;
                    if (zM18861f5 || objM18834G7 == c9664o1) {
                        objM18834G7 = new C8577f(screenAiEngineConfiguration2, 21);
                        c9663o.m18852Z(objM18834G7);
                    }
                    Function0 function4 = (Function0) objM18834G7;
                    Function0 function5 = this.f36212c;
                    boolean zM18861f6 = c9663o.m18861f(function5);
                    Object objM18834G8 = c9663o.m18834G();
                    if (zM18861f6 || objM18834G8 == c9664o1) {
                        objM18834G8 = new C0636e0(18, function5);
                        c9663o.m18852Z(objM18834G8);
                    }
                    DeveloperMenuComponentKt.m5525g(function4, (Function1) objM18834G8, "Rune.SUPPORT_AI_SELECT_TEXT_EXTRACTION_SUPPORTED", c9663o, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    boolean zM18861f7 = c9663o.m18861f(screenAiEngineConfiguration2);
                    Object objM18834G9 = c9663o.m18834G();
                    if (zM18861f7 || objM18834G9 == c9664o1) {
                        objM18834G9 = new C8577f(screenAiEngineConfiguration2, 22);
                        c9663o.m18852Z(objM18834G9);
                    }
                    Function0 function6 = (Function0) objM18834G9;
                    boolean zM18861f8 = c9663o.m18861f(function5);
                    Object objM18834G10 = c9663o.m18834G();
                    if (zM18861f8 || objM18834G10 == c9664o1) {
                        objM18834G10 = new C0636e0(19, function5);
                        c9663o.m18852Z(objM18834G10);
                    }
                    DeveloperMenuComponentKt.m5525g(function6, (Function1) objM18834G10, "Rune.SUPPORT_LAZY_TEXT_EXTRACTION", c9663o, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    boolean zM18861f9 = c9663o.m18861f(screenAiEngineConfiguration2);
                    Object objM18834G11 = c9663o.m18834G();
                    if (zM18861f9 || objM18834G11 == c9664o1) {
                        objM18834G11 = new C8577f(screenAiEngineConfiguration2, 23);
                        c9663o.m18852Z(objM18834G11);
                    }
                    Function0 function7 = (Function0) objM18834G11;
                    Object objM18834G12 = c9663o.m18834G();
                    if (objM18834G12 == c9664o1) {
                        objM18834G12 = new C8576e(14);
                        c9663o.m18852Z(objM18834G12);
                    }
                    DeveloperMenuComponentKt.m5524f(function7, (Function1) objM18834G12, "Default OCR Solution", c9663o, 432);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    Configuration.AiSelectConfiguration aiSelectConfiguration2 = this.f36213d;
                    boolean zM18861f10 = c9663o.m18861f(aiSelectConfiguration2);
                    Object objM18834G13 = c9663o.m18834G();
                    if (zM18861f10 || objM18834G13 == c9664o1) {
                        objM18834G13 = new C8574c(aiSelectConfiguration2, 14);
                        c9663o.m18852Z(objM18834G13);
                    }
                    Function0 function8 = (Function0) objM18834G13;
                    Object objM18834G14 = c9663o.m18834G();
                    if (objM18834G14 == c9664o1) {
                        objM18834G14 = new C8576e(15);
                        c9663o.m18852Z(objM18834G14);
                    }
                    DeveloperMenuComponentKt.m5530l(function8, (Function1) objM18834G14, "Show Text Extraction", c9663o, 432);
                }
                break;
            case 2:
                if ((iIntValue & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration3 = this.f36211b;
                    boolean zM18861f11 = c9663o.m18861f(screenAiEngineConfiguration3);
                    Object objM18834G15 = c9663o.m18834G();
                    C9664o0 c9664o2 = C9654l.f39858a;
                    if (zM18861f11 || objM18834G15 == c9664o2) {
                        objM18834G15 = new C8577f(screenAiEngineConfiguration3, 1);
                        c9663o.m18852Z(objM18834G15);
                    }
                    Function0 function9 = (Function0) objM18834G15;
                    Function0 function10 = this.f36212c;
                    boolean zM18861f12 = c9663o.m18861f(function10);
                    Object objM18834G16 = c9663o.m18834G();
                    if (zM18861f12 || objM18834G16 == c9664o2) {
                        objM18834G16 = new C0636e0(3, function10);
                        c9663o.m18852Z(objM18834G16);
                    }
                    DeveloperMenuComponentKt.m5525g(function9, (Function1) objM18834G16, "Rune.SUPPORT_AUTO_HIGHLIGHT", c9663o, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    Configuration.AiSelectConfiguration aiSelectConfiguration3 = this.f36213d;
                    boolean zM18861f13 = c9663o.m18861f(aiSelectConfiguration3);
                    Object objM18834G17 = c9663o.m18834G();
                    if (zM18861f13 || objM18834G17 == c9664o2) {
                        objM18834G17 = new C8574c(aiSelectConfiguration3, 6);
                        c9663o.m18852Z(objM18834G17);
                    }
                    Function0 function11 = (Function0) objM18834G17;
                    Object objM18834G18 = c9663o.m18834G();
                    if (objM18834G18 == c9664o2) {
                        objM18834G18 = new C8576e(1);
                        c9663o.m18852Z(objM18834G18);
                    }
                    DeveloperMenuComponentKt.m5530l(function11, (Function1) objM18834G18, "Show HeroRect", c9663o, 432);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    boolean zM18861f14 = c9663o.m18861f(screenAiEngineConfiguration3);
                    Object objM18834G19 = c9663o.m18834G();
                    if (zM18861f14 || objM18834G19 == c9664o2) {
                        objM18834G19 = new C8577f(screenAiEngineConfiguration3, 2);
                        c9663o.m18852Z(objM18834G19);
                    }
                    Function0 function12 = (Function0) objM18834G19;
                    boolean zM18861f15 = c9663o.m18861f(function10);
                    Object objM18834G20 = c9663o.m18834G();
                    if (zM18861f15 || objM18834G20 == c9664o2) {
                        objM18834G20 = new C0636e0(4, function10);
                        c9663o.m18852Z(objM18834G20);
                    }
                    DeveloperMenuComponentKt.m5525g(function12, (Function1) objM18834G20, "Rune.SUPPORT_SEMANTIC_HIGHLIGHT", c9663o, 384);
                }
                break;
            case 3:
                if ((iIntValue & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration4 = this.f36211b;
                    boolean zM18861f16 = c9663o.m18861f(screenAiEngineConfiguration4);
                    Object objM18834G21 = c9663o.m18834G();
                    C9664o0 c9664o3 = C9654l.f39858a;
                    if (zM18861f16 || objM18834G21 == c9664o3) {
                        objM18834G21 = new C8577f(screenAiEngineConfiguration4, 16);
                        c9663o.m18852Z(objM18834G21);
                    }
                    Function0 function13 = (Function0) objM18834G21;
                    Function0 function14 = this.f36212c;
                    boolean zM18861f17 = c9663o.m18861f(function14);
                    Object objM18834G22 = c9663o.m18834G();
                    if (zM18861f17 || objM18834G22 == c9664o3) {
                        objM18834G22 = new C0636e0(15, function14);
                        c9663o.m18852Z(objM18834G22);
                    }
                    DeveloperMenuComponentKt.m5525g(function13, (Function1) objM18834G22, "Rune.SUPPORT_TABLE_DETECTION", c9663o, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    Configuration.AiSelectConfiguration aiSelectConfiguration4 = this.f36213d;
                    boolean zM18861f18 = c9663o.m18861f(aiSelectConfiguration4);
                    Object objM18834G23 = c9663o.m18834G();
                    if (zM18861f18 || objM18834G23 == c9664o3) {
                        objM18834G23 = new C8574c(aiSelectConfiguration4, 13);
                        c9663o.m18852Z(objM18834G23);
                    }
                    Function0 function15 = (Function0) objM18834G23;
                    Object objM18834G24 = c9663o.m18834G();
                    if (objM18834G24 == c9664o3) {
                        objM18834G24 = new C8576e(11);
                        c9663o.m18852Z(objM18834G24);
                    }
                    DeveloperMenuComponentKt.m5530l(function15, (Function1) objM18834G24, "Show Table Detection", c9663o, 432);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    boolean zM18861f19 = c9663o.m18861f(screenAiEngineConfiguration4);
                    Object objM18834G25 = c9663o.m18834G();
                    if (zM18861f19 || objM18834G25 == c9664o3) {
                        objM18834G25 = new C8577f(screenAiEngineConfiguration4, 17);
                        c9663o.m18852Z(objM18834G25);
                    }
                    Function0 function16 = (Function0) objM18834G25;
                    Object objM18834G26 = c9663o.m18834G();
                    if (objM18834G26 == c9664o3) {
                        objM18834G26 = new C8576e(12);
                        c9663o.m18852Z(objM18834G26);
                    }
                    DeveloperMenuComponentKt.m5530l(function16, (Function1) objM18834G26, "Enable Table Dewarp (warp document before MOCR)", c9663o, 432);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    boolean zM18861f20 = c9663o.m18861f(screenAiEngineConfiguration4);
                    Object objM18834G27 = c9663o.m18834G();
                    if (zM18861f20 || objM18834G27 == c9664o3) {
                        objM18834G27 = new C8577f(screenAiEngineConfiguration4, 18);
                        c9663o.m18852Z(objM18834G27);
                    }
                    Function0 function17 = (Function0) objM18834G27;
                    Object objM18834G28 = c9663o.m18834G();
                    if (objM18834G28 == c9664o3) {
                        objM18834G28 = new C8576e(13);
                        c9663o.m18852Z(objM18834G28);
                    }
                    DeveloperMenuComponentKt.m5524f(function17, (Function1) objM18834G28, "Table Solution (force)", c9663o, 432);
                }
                break;
            case 4:
                if ((iIntValue & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration5 = this.f36211b;
                    boolean zM18861f21 = c9663o.m18861f(screenAiEngineConfiguration5);
                    Object objM18834G29 = c9663o.m18834G();
                    C9664o0 c9664o4 = C9654l.f39858a;
                    if (zM18861f21 || objM18834G29 == c9664o4) {
                        objM18834G29 = new C8577f(screenAiEngineConfiguration5, 6);
                        c9663o.m18852Z(objM18834G29);
                    }
                    Function0 function18 = (Function0) objM18834G29;
                    Function0 function19 = this.f36212c;
                    boolean zM18861f22 = c9663o.m18861f(function19);
                    Object objM18834G30 = c9663o.m18834G();
                    if (zM18861f22 || objM18834G30 == c9664o4) {
                        objM18834G30 = new C0636e0(8, function19);
                        c9663o.m18852Z(objM18834G30);
                    }
                    DeveloperMenuComponentKt.m5525g(function18, (Function1) objM18834G30, "Rune.SUPPORT_BOUNDARY_DETECTOR", c9663o, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    Configuration.AiSelectConfiguration aiSelectConfiguration5 = this.f36213d;
                    boolean zM18861f23 = c9663o.m18861f(aiSelectConfiguration5);
                    Object objM18834G31 = c9663o.m18834G();
                    if (zM18861f23 || objM18834G31 == c9664o4) {
                        objM18834G31 = new C8574c(aiSelectConfiguration5, 8);
                        c9663o.m18852Z(objM18834G31);
                    }
                    Function0 function20 = (Function0) objM18834G31;
                    Object objM18834G32 = c9663o.m18834G();
                    if (objM18834G32 == c9664o4) {
                        objM18834G32 = new C8576e(3);
                        c9663o.m18852Z(objM18834G32);
                    }
                    DeveloperMenuComponentKt.m5530l(function20, (Function1) objM18834G32, "Show Boundary", c9663o, 432);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    boolean zM18861f24 = c9663o.m18861f(screenAiEngineConfiguration5);
                    Object objM18834G33 = c9663o.m18834G();
                    if (zM18861f24 || objM18834G33 == c9664o4) {
                        objM18834G33 = new C8577f(screenAiEngineConfiguration5, 7);
                        c9663o.m18852Z(objM18834G33);
                    }
                    Function0 function21 = (Function0) objM18834G33;
                    Object objM18834G34 = c9663o.m18834G();
                    if (objM18834G34 == c9664o4) {
                        objM18834G34 = new C8576e(4);
                        c9663o.m18852Z(objM18834G34);
                    }
                    DeveloperMenuComponentKt.m5530l(function21, (Function1) objM18834G34, "Filter", c9663o, 432);
                }
                break;
            default:
                if ((iIntValue & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration6 = this.f36211b;
                    boolean zM18861f25 = c9663o.m18861f(screenAiEngineConfiguration6);
                    Object objM18834G35 = c9663o.m18834G();
                    C9664o0 c9664o5 = C9654l.f39858a;
                    if (zM18861f25 || objM18834G35 == c9664o5) {
                        objM18834G35 = new C8577f(screenAiEngineConfiguration6, 3);
                        c9663o.m18852Z(objM18834G35);
                    }
                    Function0 function22 = (Function0) objM18834G35;
                    Function0 function23 = this.f36212c;
                    boolean zM18861f26 = c9663o.m18861f(function23);
                    Object objM18834G36 = c9663o.m18834G();
                    if (zM18861f26 || objM18834G36 == c9664o5) {
                        objM18834G36 = new C0636e0(5, function23);
                        c9663o.m18852Z(objM18834G36);
                    }
                    DeveloperMenuComponentKt.m5525g(function22, (Function1) objM18834G36, "Rune.SUPPORT_IMAGE_CAPTURE_IN_SMARTSELECT", c9663o, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    boolean zM18861f27 = c9663o.m18861f(screenAiEngineConfiguration6);
                    Object objM18834G37 = c9663o.m18834G();
                    if (zM18861f27 || objM18834G37 == c9664o5) {
                        objM18834G37 = new C8577f(screenAiEngineConfiguration6, 4);
                        c9663o.m18852Z(objM18834G37);
                    }
                    Function0 function24 = (Function0) objM18834G37;
                    boolean zM18861f28 = c9663o.m18861f(function23);
                    Object objM18834G38 = c9663o.m18834G();
                    if (zM18861f28 || objM18834G38 == c9664o5) {
                        objM18834G38 = new C0636e0(6, function23);
                        c9663o.m18852Z(objM18834G38);
                    }
                    DeveloperMenuComponentKt.m5525g(function24, (Function1) objM18834G38, "Rune.SUPPORT_RUN_OBJECT_CLIPPER_AT_SELECTED_REGION", c9663o, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    Configuration.AiSelectConfiguration aiSelectConfiguration6 = this.f36213d;
                    boolean zM18861f29 = c9663o.m18861f(aiSelectConfiguration6);
                    Object objM18834G39 = c9663o.m18834G();
                    if (zM18861f29 || objM18834G39 == c9664o5) {
                        objM18834G39 = new C8574c(aiSelectConfiguration6, 7);
                        c9663o.m18852Z(objM18834G39);
                    }
                    Function0 function25 = (Function0) objM18834G39;
                    Object objM18834G40 = c9663o.m18834G();
                    if (objM18834G40 == c9664o5) {
                        objM18834G40 = new C8576e(2);
                        c9663o.m18852Z(objM18834G40);
                    }
                    DeveloperMenuComponentKt.m5530l(function25, (Function1) objM18834G40, "Use Object Capture", c9663o, 432);
                }
                break;
        }
        return Unit.f28134a;
    }
}
