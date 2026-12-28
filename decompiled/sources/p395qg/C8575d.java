package p395qg;

import com.samsung.android.app.settings.developermenu.ComposableSingletons$DeveloperMenuActivityKt;
import com.samsung.android.app.settings.developermenu.DeveloperMenuActivityKt;
import com.samsung.android.app.settings.developermenu.DeveloperMenuScreenshotHistoryKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p302m4.C7152d;
import p382q0.AbstractC8468z0;
import p450t0.C9629d;
import p450t0.C9654l;
import p450t0.C9663o;

/* JADX INFO: renamed from: qg.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8575d implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36205a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function0 f36206b;

    public /* synthetic */ C8575d(Function0 function0) {
        this.f36205a = 10;
        this.f36206b = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f36205a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM18758P = C9629d.m18758P(7);
                DeveloperMenuActivityKt.m5511h(this.f36206b, (C9663o) obj, iM18758P);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM18758P2 = C9629d.m18758P(7);
                DeveloperMenuActivityKt.m5513j(this.f36206b, (C9663o) obj, iM18758P2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iM18758P3 = C9629d.m18758P(7);
                DeveloperMenuActivityKt.m5504a(this.f36206b, (C9663o) obj, iM18758P3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iM18758P4 = C9629d.m18758P(7);
                DeveloperMenuActivityKt.m5518o(this.f36206b, (C9663o) obj, iM18758P4);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iM18758P5 = C9629d.m18758P(7);
                DeveloperMenuActivityKt.m5505b(this.f36206b, (C9663o) obj, iM18758P5);
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iM18758P6 = C9629d.m18758P(7);
                DeveloperMenuActivityKt.m5508e(this.f36206b, (C9663o) obj, iM18758P6);
                break;
            case 6:
                ((Integer) obj2).getClass();
                int iM18758P7 = C9629d.m18758P(7);
                DeveloperMenuActivityKt.m5506c(this.f36206b, (C9663o) obj, iM18758P7);
                break;
            case 7:
                ((Integer) obj2).getClass();
                int iM18758P8 = C9629d.m18758P(7);
                DeveloperMenuActivityKt.m5517n(this.f36206b, (C9663o) obj, iM18758P8);
                break;
            case 8:
                ((Integer) obj2).getClass();
                int iM18758P9 = C9629d.m18758P(7);
                DeveloperMenuActivityKt.m5507d(this.f36206b, (C9663o) obj, iM18758P9);
                break;
            case 9:
                ((Integer) obj2).getClass();
                int iM18758P10 = C9629d.m18758P(7);
                DeveloperMenuActivityKt.m5512i(this.f36206b, (C9663o) obj, iM18758P10);
                break;
            case 10:
                C9663o c9663o = (C9663o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    Function0 function0 = this.f36206b;
                    boolean zM18861f = c9663o.m18861f(function0);
                    Object objM18834G = c9663o.m18834G();
                    if (zM18861f || objM18834G == C9654l.f39858a) {
                        objM18834G = new C7152d(3, function0);
                        c9663o.m18852Z(objM18834G);
                    }
                    ComposableSingletons$DeveloperMenuActivityKt.f10048a.getClass();
                    AbstractC8468z0.m17535f((Function0) objM18834G, null, false, null, null, null, ComposableSingletons$DeveloperMenuActivityKt.f10055h, c9663o, 805306368);
                }
                return Unit.f28134a;
            case 11:
                ((Integer) obj2).getClass();
                int iM18758P11 = C9629d.m18758P(7);
                DeveloperMenuActivityKt.m5514k(this.f36206b, (C9663o) obj, iM18758P11);
                break;
            case 12:
                ((Integer) obj2).getClass();
                int iM18758P12 = C9629d.m18758P(7);
                DeveloperMenuActivityKt.m5516m(this.f36206b, (C9663o) obj, iM18758P12);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM18758P13 = C9629d.m18758P(7);
                DeveloperMenuScreenshotHistoryKt.m5534b(this.f36206b, (C9663o) obj, iM18758P13);
                break;
        }
        return Unit.f28134a;
    }

    public /* synthetic */ C8575d(Function0 function0, int i11, int i12) {
        this.f36205a = i12;
        this.f36206b = function0;
    }
}
