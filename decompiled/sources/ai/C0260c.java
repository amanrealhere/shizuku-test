package ai;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import com.samsung.android.app.settings.developermenu.ComposableSingletons$DeveloperMenuActivityKt;
import com.samsung.android.app.settings.developermenu.DeveloperMenuComponentKt;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindContext;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindPolicy;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindViewController;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import ne.C7540a;
import ng.C7548a;
import p015ak.C0270e;
import p382q0.AbstractC8454v2;
import p382q0.AbstractC8468z0;
import p395qg.C8574c;
import p395qg.C8576e;
import p450t0.C9629d;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p522w9.AbstractC10989c1;
import p546xa.AbstractC11977g0;
import p546xa.AbstractC12005u0;

/* JADX INFO: renamed from: ai.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0260c implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f764a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f765b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f766c;

    public /* synthetic */ C0260c(int i11, Object obj, Object obj2) {
        this.f764a = i11;
        this.f765b = obj;
        this.f766c = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f764a) {
            case 0:
                RewindViewController rewindViewController = (RewindViewController) this.f765b;
                RewindContext rewindContext = (RewindContext) this.f766c;
                int iIntValue = ((Integer) obj2).intValue();
                AbstractC6405j.m14278f((Bitmap) obj, "<unused var>");
                rewindViewController.f12207b = iIntValue;
                rewindContext.f12164d.m5648g((Bitmap) rewindContext.f12163c.get(iIntValue));
                break;
            case 1:
                final Configuration.AiSelectVIConfiguration aiSelectVIConfiguration = (Configuration.AiSelectVIConfiguration) this.f765b;
                Configuration.AiSelectConfiguration aiSelectConfiguration = (Configuration.AiSelectConfiguration) this.f766c;
                C9663o c9663o = (C9663o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    boolean zM18861f = c9663o.m18861f(aiSelectVIConfiguration);
                    Object objM18834G = c9663o.m18834G();
                    C9664o0 c9664o0 = C9654l.f39858a;
                    if (zM18861f || objM18834G == c9664o0) {
                        final int i11 = 2;
                        objM18834G = new Function0() { // from class: qg.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i12 = i11;
                                Configuration.AiSelectVIConfiguration aiSelectVIConfiguration2 = aiSelectVIConfiguration;
                                switch (i12) {
                                    case 0:
                                        return Long.valueOf(aiSelectVIConfiguration2.m6842Q());
                                    case 1:
                                        return Boolean.valueOf(aiSelectVIConfiguration2.m6840O());
                                    default:
                                        return Long.valueOf(aiSelectVIConfiguration2.m6841P());
                                }
                            }
                        };
                        c9663o.m18852Z(objM18834G);
                    }
                    Function0 function0 = (Function0) objM18834G;
                    Object objM18834G2 = c9663o.m18834G();
                    if (objM18834G2 == c9664o0) {
                        objM18834G2 = new C7540a(23);
                        c9663o.m18852Z(objM18834G2);
                    }
                    DeveloperMenuComponentKt.m5527i(function0, (Function1) objM18834G2, "Outline Renderer Duration", c9663o, 432);
                    boolean zM18861f2 = c9663o.m18861f(aiSelectVIConfiguration);
                    Object objM18834G3 = c9663o.m18834G();
                    if (zM18861f2 || objM18834G3 == c9664o0) {
                        final int i12 = 0;
                        objM18834G3 = new Function0() { // from class: qg.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i13 = i12;
                                Configuration.AiSelectVIConfiguration aiSelectVIConfiguration2 = aiSelectVIConfiguration;
                                switch (i13) {
                                    case 0:
                                        return Long.valueOf(aiSelectVIConfiguration2.m6842Q());
                                    case 1:
                                        return Boolean.valueOf(aiSelectVIConfiguration2.m6840O());
                                    default:
                                        return Long.valueOf(aiSelectVIConfiguration2.m6841P());
                                }
                            }
                        };
                        c9663o.m18852Z(objM18834G3);
                    }
                    Function0 function1 = (Function0) objM18834G3;
                    Object objM18834G4 = c9663o.m18834G();
                    if (objM18834G4 == c9664o0) {
                        objM18834G4 = new C7540a(24);
                        c9663o.m18852Z(objM18834G4);
                    }
                    DeveloperMenuComponentKt.m5527i(function1, (Function1) objM18834G4, "Processing Renderer Duration", c9663o, 432);
                    DeveloperMenuComponentKt.m5521c(c9663o, 0);
                    boolean zM18861f3 = c9663o.m18861f(aiSelectVIConfiguration);
                    Object objM18834G5 = c9663o.m18834G();
                    if (zM18861f3 || objM18834G5 == c9664o0) {
                        final int i13 = 1;
                        objM18834G5 = new Function0() { // from class: qg.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i14 = i13;
                                Configuration.AiSelectVIConfiguration aiSelectVIConfiguration2 = aiSelectVIConfiguration;
                                switch (i14) {
                                    case 0:
                                        return Long.valueOf(aiSelectVIConfiguration2.m6842Q());
                                    case 1:
                                        return Boolean.valueOf(aiSelectVIConfiguration2.m6840O());
                                    default:
                                        return Long.valueOf(aiSelectVIConfiguration2.m6841P());
                                }
                            }
                        };
                        c9663o.m18852Z(objM18834G5);
                    }
                    Function0 function2 = (Function0) objM18834G5;
                    Object objM18834G6 = c9663o.m18834G();
                    if (objM18834G6 == c9664o0) {
                        objM18834G6 = new C7540a(25);
                        c9663o.m18852Z(objM18834G6);
                    }
                    DeveloperMenuComponentKt.m5530l(function2, (Function1) objM18834G6, "Disable AI Guide View", c9663o, 432);
                    boolean zM18861f4 = c9663o.m18861f(aiSelectConfiguration);
                    Object objM18834G7 = c9663o.m18834G();
                    if (zM18861f4 || objM18834G7 == c9664o0) {
                        objM18834G7 = new C8574c(aiSelectConfiguration, 0);
                        c9663o.m18852Z(objM18834G7);
                    }
                    Function0 function3 = (Function0) objM18834G7;
                    Object objM18834G8 = c9663o.m18834G();
                    if (objM18834G8 == c9664o0) {
                        objM18834G8 = new C7540a(26);
                        c9663o.m18852Z(objM18834G8);
                    }
                    DeveloperMenuComponentKt.m5528j(function3, (Function1) objM18834G8, "Translate threshold (Contextual action)", c9663o, 432);
                    boolean zM18861f5 = c9663o.m18861f(aiSelectConfiguration);
                    Object objM18834G9 = c9663o.m18834G();
                    if (zM18861f5 || objM18834G9 == c9664o0) {
                        objM18834G9 = new C8574c(aiSelectConfiguration, 1);
                        c9663o.m18852Z(objM18834G9);
                    }
                    Function0 function4 = (Function0) objM18834G9;
                    Object objM18834G10 = c9663o.m18834G();
                    if (objM18834G10 == c9664o0) {
                        objM18834G10 = new C7540a(27);
                        c9663o.m18852Z(objM18834G10);
                    }
                    DeveloperMenuComponentKt.m5529k(function4, (Function1) objM18834G10, "Translate min text (Contextual action)", c9663o, 432);
                    boolean zM18861f6 = c9663o.m18861f(aiSelectConfiguration);
                    Object objM18834G11 = c9663o.m18834G();
                    if (zM18861f6 || objM18834G11 == c9664o0) {
                        objM18834G11 = new C8574c(aiSelectConfiguration, 16);
                        c9663o.m18852Z(objM18834G11);
                    }
                    Function0 function5 = (Function0) objM18834G11;
                    Object objM18834G12 = c9663o.m18834G();
                    if (objM18834G12 == c9664o0) {
                        objM18834G12 = new C8576e(18);
                        c9663o.m18852Z(objM18834G12);
                    }
                    DeveloperMenuComponentKt.m5528j(function5, (Function1) objM18834G12, "Translate threshold (Selected text)", c9663o, 432);
                    boolean zM18861f7 = c9663o.m18861f(aiSelectConfiguration);
                    Object objM18834G13 = c9663o.m18834G();
                    if (zM18861f7 || objM18834G13 == c9664o0) {
                        objM18834G13 = new C8574c(aiSelectConfiguration, 17);
                        c9663o.m18852Z(objM18834G13);
                    }
                    Function0 function6 = (Function0) objM18834G13;
                    Object objM18834G14 = c9663o.m18834G();
                    if (objM18834G14 == c9664o0) {
                        objM18834G14 = new C8576e(19);
                        c9663o.m18852Z(objM18834G14);
                    }
                    DeveloperMenuComponentKt.m5529k(function6, (Function1) objM18834G14, "Translate min text (Selected text)", c9663o, 432);
                }
                return Unit.f28134a;
            case 2:
                String str = (String) this.f765b;
                RewindPolicy rewindPolicy = (RewindPolicy) this.f766c;
                C9663o c9663o2 = (C9663o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && c9663o2.m18879x()) {
                    c9663o2.m18838L();
                } else {
                    AbstractC8454v2.m17528b(str + " allowlist (" + rewindPolicy.f12198a + ")", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o2, 0, 131070);
                }
                return Unit.f28134a;
            case 3:
                Function0 function7 = (Function0) this.f765b;
                Context context = (Context) this.f766c;
                C9663o c9663o3 = (C9663o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && c9663o3.m18879x()) {
                    c9663o3.m18838L();
                } else {
                    boolean zM18861f8 = c9663o3.m18861f(function7) | c9663o3.m18863h(context);
                    Object objM18834G15 = c9663o3.m18834G();
                    if (zM18861f8 || objM18834G15 == C9654l.f39858a) {
                        objM18834G15 = new C0270e(20, function7, context);
                        c9663o3.m18852Z(objM18834G15);
                    }
                    ComposableSingletons$DeveloperMenuActivityKt.f10048a.getClass();
                    AbstractC8468z0.m17535f((Function0) objM18834G15, null, false, null, null, null, ComposableSingletons$DeveloperMenuActivityKt.f10054g, c9663o3, 805306368);
                }
                return Unit.f28134a;
            case 4:
                ((Integer) obj2).getClass();
                DeveloperMenuComponentKt.m5526h((Function0) this.f765b, (Function1) this.f766c, (C9663o) obj, C9629d.m18758P(433));
                break;
            case 5:
                List list = (List) this.f765b;
                Function1 function8 = (Function1) this.f766c;
                C9663o c9663o4 = (C9663o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && c9663o4.m18879x()) {
                    c9663o4.m18838L();
                } else {
                    boolean zM18863h = c9663o4.m18863h(list) | c9663o4.m18861f(function8);
                    Object objM18834G16 = c9663o4.m18834G();
                    if (zM18863h || objM18834G16 == C9654l.f39858a) {
                        objM18834G16 = new C7548a(7, list, function8);
                        c9663o4.m18852Z(objM18834G16);
                    }
                    AbstractC10989c1.m20348a(null, null, null, null, null, null, false, (Function1) objM18834G16, c9663o4, 0);
                }
                return Unit.f28134a;
            default:
                ArrayList arrayList = (ArrayList) this.f765b;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.f766c;
                View view = (View) obj;
                Rect prePos = (Rect) obj2;
                AbstractC6405j.m14278f(view, "view");
                AbstractC6405j.m14278f(prePos, "prePos");
                if (AbstractC11977g0.m21382n(view)) {
                    Rect rect = new Rect();
                    if (view.getGlobalVisibleRect(rect) && !prePos.equals(rect)) {
                        arrayList.add(view);
                        linkedHashMap.put(view, rect);
                    }
                }
                return Unit.f28134a;
        }
        return Unit.f28134a;
    }

    public /* synthetic */ C0260c(Function0 function0, Function1 function1, int i11) {
        this.f764a = 4;
        this.f765b = function0;
        this.f766c = function1;
    }

    public /* synthetic */ C0260c(AbstractC12005u0 abstractC12005u0, ArrayList arrayList, LinkedHashMap linkedHashMap) {
        this.f764a = 6;
        this.f765b = arrayList;
        this.f766c = linkedHashMap;
    }
}
