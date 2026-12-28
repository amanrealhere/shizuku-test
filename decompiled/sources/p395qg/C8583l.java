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

/* JADX INFO: renamed from: qg.l */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8583l implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36227a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Configuration.ScreenAiEngineConfiguration f36228b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function0 f36229c;

    public /* synthetic */ C8583l(Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration, Function0 function0, int i11) {
        this.f36227a = i11;
        this.f36228b = screenAiEngineConfiguration;
        this.f36229c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i11 = this.f36227a;
        C9663o c9663o = (C9663o) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i11) {
            case 0:
                if ((iIntValue & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration = this.f36228b;
                    boolean zM18861f = c9663o.m18861f(screenAiEngineConfiguration);
                    Object objM18834G = c9663o.m18834G();
                    C9664o0 c9664o0 = C9654l.f39858a;
                    if (zM18861f || objM18834G == c9664o0) {
                        objM18834G = new C8577f(screenAiEngineConfiguration, 5);
                        c9663o.m18852Z(objM18834G);
                    }
                    Function0 function0 = (Function0) objM18834G;
                    Function0 function1 = this.f36229c;
                    boolean zM18861f2 = c9663o.m18861f(function1);
                    Object objM18834G2 = c9663o.m18834G();
                    if (zM18861f2 || objM18834G2 == c9664o0) {
                        objM18834G2 = new C0636e0(7, function1);
                        c9663o.m18852Z(objM18834G2);
                    }
                    DeveloperMenuComponentKt.m5525g(function0, (Function1) objM18834G2, "Rune.SUPPORT_BARCODE_DETECTOR", c9663o, 384);
                }
                break;
            default:
                if ((iIntValue & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration2 = this.f36228b;
                    boolean zM18861f3 = c9663o.m18861f(screenAiEngineConfiguration2);
                    Object objM18834G3 = c9663o.m18834G();
                    C9664o0 c9664o1 = C9654l.f39858a;
                    if (zM18861f3 || objM18834G3 == c9664o1) {
                        objM18834G3 = new C8577f(screenAiEngineConfiguration2, 19);
                        c9663o.m18852Z(objM18834G3);
                    }
                    Function0 function2 = (Function0) objM18834G3;
                    Function0 function3 = this.f36229c;
                    boolean zM18861f4 = c9663o.m18861f(function3);
                    Object objM18834G4 = c9663o.m18834G();
                    if (zM18861f4 || objM18834G4 == c9664o1) {
                        objM18834G4 = new C0636e0(16, function3);
                        c9663o.m18852Z(objM18834G4);
                    }
                    DeveloperMenuComponentKt.m5525g(function2, (Function1) objM18834G4, "Rune.AI_VERSION_OVER_20271", c9663o, 384);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    boolean zM18861f5 = c9663o.m18861f(screenAiEngineConfiguration2);
                    Object objM18834G5 = c9663o.m18834G();
                    if (zM18861f5 || objM18834G5 == c9664o1) {
                        objM18834G5 = new C8577f(screenAiEngineConfiguration2, 20);
                        c9663o.m18852Z(objM18834G5);
                    }
                    Function0 function4 = (Function0) objM18834G5;
                    boolean zM18861f6 = c9663o.m18861f(function3);
                    Object objM18834G6 = c9663o.m18834G();
                    if (zM18861f6 || objM18834G6 == c9664o1) {
                        objM18834G6 = new C0636e0(17, function3);
                        c9663o.m18852Z(objM18834G6);
                    }
                    DeveloperMenuComponentKt.m5525g(function4, (Function1) objM18834G6, "Rune.SUPPORT_AFTER_ONEUI_9_5", c9663o, 384);
                }
                break;
        }
        return Unit.f28134a;
    }
}
