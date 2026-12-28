package p395qg;

import com.samsung.android.app.settings.developermenu.DeveloperMenuComponentKt;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindPolicy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p450t0.C9629d;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.InterfaceC9679t0;

/* JADX INFO: renamed from: qg.o */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8586o implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36238a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36239b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f36240c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f36241d;

    public /* synthetic */ C8586o(RewindPolicy rewindPolicy, RewindPolicy rewindPolicy2, InterfaceC9679t0 interfaceC9679t0) {
        this.f36238a = 4;
        this.f36239b = rewindPolicy;
        this.f36240c = rewindPolicy2;
        this.f36241d = interfaceC9679t0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f36238a) {
            case 0:
                ((Integer) obj2).getClass();
                DeveloperMenuComponentKt.m5529k((Function0) this.f36239b, (Function1) this.f36240c, (String) this.f36241d, (C9663o) obj, C9629d.m18758P(433));
                break;
            case 1:
                ((Integer) obj2).getClass();
                DeveloperMenuComponentKt.m5528j((Function0) this.f36239b, (Function1) this.f36240c, (String) this.f36241d, (C9663o) obj, C9629d.m18758P(433));
                break;
            case 2:
                ((Integer) obj2).getClass();
                DeveloperMenuComponentKt.m5525g((Function0) this.f36239b, (Function1) this.f36240c, (String) this.f36241d, (C9663o) obj, C9629d.m18758P(385));
                break;
            case 3:
                ((Integer) obj2).getClass();
                DeveloperMenuComponentKt.m5527i((Function0) this.f36239b, (Function1) this.f36240c, (String) this.f36241d, (C9663o) obj, C9629d.m18758P(433));
                break;
            default:
                final RewindPolicy rewindPolicy = (RewindPolicy) this.f36239b;
                final RewindPolicy rewindPolicy2 = (RewindPolicy) this.f36240c;
                final InterfaceC9679t0 interfaceC9679t0 = (InterfaceC9679t0) this.f36241d;
                C9663o c9663o = (C9663o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    boolean zM18863h = c9663o.m18863h(rewindPolicy);
                    Object objM18834G = c9663o.m18834G();
                    C9664o0 c9664o0 = C9654l.f39858a;
                    if (zM18863h || objM18834G == c9664o0) {
                        final int i11 = 0;
                        objM18834G = new Function0() { // from class: qg.m
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (i11) {
                                    case 0:
                                        RewindPolicy rewindPolicy3 = rewindPolicy;
                                        if (rewindPolicy3 != null) {
                                            interfaceC9679t0.setValue(new Pair("SCPM", rewindPolicy3));
                                        }
                                        break;
                                    default:
                                        RewindPolicy rewindPolicy4 = rewindPolicy;
                                        if (rewindPolicy4 != null) {
                                            interfaceC9679t0.setValue(new Pair("Local", rewindPolicy4));
                                        }
                                        break;
                                }
                                return Unit.f28134a;
                            }
                        };
                        c9663o.m18852Z(objM18834G);
                    }
                    DeveloperMenuComponentKt.m5519a((Function0) objM18834G, "SCPM version: ".concat(rewindPolicy != null ? rewindPolicy.f12198a : "N/A"), c9663o, 0);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    boolean zM18863h2 = c9663o.m18863h(rewindPolicy2);
                    Object objM18834G2 = c9663o.m18834G();
                    if (zM18863h2 || objM18834G2 == c9664o0) {
                        final int i12 = 1;
                        objM18834G2 = new Function0() { // from class: qg.m
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (i12) {
                                    case 0:
                                        RewindPolicy rewindPolicy3 = rewindPolicy2;
                                        if (rewindPolicy3 != null) {
                                            interfaceC9679t0.setValue(new Pair("SCPM", rewindPolicy3));
                                        }
                                        break;
                                    default:
                                        RewindPolicy rewindPolicy4 = rewindPolicy2;
                                        if (rewindPolicy4 != null) {
                                            interfaceC9679t0.setValue(new Pair("Local", rewindPolicy4));
                                        }
                                        break;
                                }
                                return Unit.f28134a;
                            }
                        };
                        c9663o.m18852Z(objM18834G2);
                    }
                    DeveloperMenuComponentKt.m5519a((Function0) objM18834G2, "Local version: ".concat(rewindPolicy2 != null ? rewindPolicy2.f12198a : "N/A"), c9663o, 0);
                }
                return Unit.f28134a;
        }
        return Unit.f28134a;
    }

    public /* synthetic */ C8586o(Function0 function0, Function1 function1, String str, int i11, int i12) {
        this.f36238a = i12;
        this.f36239b = function0;
        this.f36240c = function1;
        this.f36241d = str;
    }
}
