package p395qg;

import com.samsung.android.app.settings.developermenu.DeveloperMenuActivityKt;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import p462tu.C9887a;

/* JADX INFO: renamed from: qg.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8577f implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36208a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Configuration.ScreenAiEngineConfiguration f36209b;

    public /* synthetic */ C8577f(Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration, int i11) {
        this.f36208a = i11;
        this.f36209b = screenAiEngineConfiguration;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zM6888F0;
        switch (this.f36208a) {
            case 0:
                zM6888F0 = this.f36209b.m6888F0();
                break;
            case 1:
                C9887a c9887a = DeveloperMenuActivityKt.EntriesMappings.f10064a;
                ArrayList arrayList = new ArrayList();
                for (Object obj : c9887a) {
                    if (((Configuration.RuneDefined) obj) != Configuration.RuneDefined.UNRECOGNIZED) {
                        arrayList.add(obj);
                    }
                }
                int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList, 10));
                if (iM15647a < 16) {
                    iM15647a = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
                for (Object obj2 : arrayList) {
                    linkedHashMap.put(obj2, Boolean.valueOf(((Configuration.RuneDefined) obj2) == this.f36209b.m6898p0()));
                }
                return linkedHashMap;
            case 2:
                C9887a c9887a2 = DeveloperMenuActivityKt.EntriesMappings.f10064a;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : c9887a2) {
                    if (((Configuration.RuneDefined) obj3) != Configuration.RuneDefined.UNRECOGNIZED) {
                        arrayList2.add(obj3);
                    }
                }
                int iM15647a2 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList2, 10));
                if (iM15647a2 < 16) {
                    iM15647a2 = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM15647a2);
                for (Object obj4 : arrayList2) {
                    linkedHashMap2.put(obj4, Boolean.valueOf(((Configuration.RuneDefined) obj4) == this.f36209b.m6885C0()));
                }
                return linkedHashMap2;
            case 3:
                C9887a c9887a3 = DeveloperMenuActivityKt.EntriesMappings.f10064a;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj5 : c9887a3) {
                    if (((Configuration.RuneDefined) obj5) != Configuration.RuneDefined.UNRECOGNIZED) {
                        arrayList3.add(obj5);
                    }
                }
                int iM15647a3 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList3, 10));
                if (iM15647a3 < 16) {
                    iM15647a3 = 16;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iM15647a3);
                for (Object obj6 : arrayList3) {
                    linkedHashMap3.put(obj6, Boolean.valueOf(((Configuration.RuneDefined) obj6) == this.f36209b.m6901s0()));
                }
                return linkedHashMap3;
            case 4:
                C9887a c9887a4 = DeveloperMenuActivityKt.EntriesMappings.f10064a;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj7 : c9887a4) {
                    if (((Configuration.RuneDefined) obj7) != Configuration.RuneDefined.UNRECOGNIZED) {
                        arrayList4.add(obj7);
                    }
                }
                int iM15647a4 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList4, 10));
                if (iM15647a4 < 16) {
                    iM15647a4 = 16;
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(iM15647a4);
                for (Object obj8 : arrayList4) {
                    linkedHashMap4.put(obj8, Boolean.valueOf(((Configuration.RuneDefined) obj8) == this.f36209b.m6902t0()));
                }
                return linkedHashMap4;
            case 5:
                C9887a c9887a5 = DeveloperMenuActivityKt.EntriesMappings.f10064a;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj9 : c9887a5) {
                    if (((Configuration.RuneDefined) obj9) != Configuration.RuneDefined.UNRECOGNIZED) {
                        arrayList5.add(obj9);
                    }
                }
                int iM15647a5 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList5, 10));
                if (iM15647a5 < 16) {
                    iM15647a5 = 16;
                }
                LinkedHashMap linkedHashMap5 = new LinkedHashMap(iM15647a5);
                for (Object obj10 : arrayList5) {
                    linkedHashMap5.put(obj10, Boolean.valueOf(((Configuration.RuneDefined) obj10) == this.f36209b.m6899q0()));
                }
                return linkedHashMap5;
            case 6:
                C9887a c9887a6 = DeveloperMenuActivityKt.EntriesMappings.f10064a;
                ArrayList arrayList6 = new ArrayList();
                for (Object obj11 : c9887a6) {
                    if (((Configuration.RuneDefined) obj11) != Configuration.RuneDefined.UNRECOGNIZED) {
                        arrayList6.add(obj11);
                    }
                }
                int iM15647a6 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList6, 10));
                if (iM15647a6 < 16) {
                    iM15647a6 = 16;
                }
                LinkedHashMap linkedHashMap6 = new LinkedHashMap(iM15647a6);
                for (Object obj12 : arrayList6) {
                    linkedHashMap6.put(obj12, Boolean.valueOf(((Configuration.RuneDefined) obj12) == this.f36209b.m6900r0()));
                }
                return linkedHashMap6;
            case 7:
                zM6888F0 = this.f36209b.m6897n0();
                break;
            case 8:
                C9887a c9887a7 = DeveloperMenuActivityKt.EntriesMappings.f10064a;
                ArrayList arrayList7 = new ArrayList();
                for (Object obj13 : c9887a7) {
                    if (((Configuration.RuneDefined) obj13) != Configuration.RuneDefined.UNRECOGNIZED) {
                        arrayList7.add(obj13);
                    }
                }
                int iM15647a7 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList7, 10));
                if (iM15647a7 < 16) {
                    iM15647a7 = 16;
                }
                LinkedHashMap linkedHashMap7 = new LinkedHashMap(iM15647a7);
                for (Object obj14 : arrayList7) {
                    linkedHashMap7.put(obj14, Boolean.valueOf(((Configuration.RuneDefined) obj14) == this.f36209b.m6904v0()));
                }
                return linkedHashMap7;
            case 9:
                zM6888F0 = this.f36209b.m6883A0();
                break;
            case 10:
                C9887a c9887a8 = DeveloperMenuActivityKt.EntriesMappings.f10068e;
                ArrayList arrayList8 = new ArrayList();
                for (Object obj15 : c9887a8) {
                    if (((Configuration.SmallVisionLanguageModel) obj15) != Configuration.SmallVisionLanguageModel.UNRECOGNIZED) {
                        arrayList8.add(obj15);
                    }
                }
                int iM15647a8 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList8, 10));
                if (iM15647a8 < 16) {
                    iM15647a8 = 16;
                }
                LinkedHashMap linkedHashMap8 = new LinkedHashMap(iM15647a8);
                for (Object obj16 : arrayList8) {
                    linkedHashMap8.put(obj16, Boolean.valueOf(((Configuration.SmallVisionLanguageModel) obj16) == this.f36209b.m6895M0()));
                }
                return linkedHashMap8;
            case 11:
                C9887a c9887a9 = DeveloperMenuActivityKt.EntriesMappings.f10069f;
                ArrayList arrayList9 = new ArrayList();
                for (Object obj17 : c9887a9) {
                    if (((Configuration.MultimodalInferenceSolution) obj17) != Configuration.MultimodalInferenceSolution.UNRECOGNIZED) {
                        arrayList9.add(obj17);
                    }
                }
                int iM15647a9 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList9, 10));
                if (iM15647a9 < 16) {
                    iM15647a9 = 16;
                }
                LinkedHashMap linkedHashMap9 = new LinkedHashMap(iM15647a9);
                for (Object obj18 : arrayList9) {
                    linkedHashMap9.put(obj18, Boolean.valueOf(((Configuration.MultimodalInferenceSolution) obj18) == this.f36209b.m6892J0()));
                }
                return linkedHashMap9;
            case 12:
                zM6888F0 = this.f36209b.m6907y0();
                break;
            case 13:
                zM6888F0 = this.f36209b.m6905w0();
                break;
            case 14:
                C9887a c9887a10 = DeveloperMenuActivityKt.EntriesMappings.f10064a;
                ArrayList arrayList10 = new ArrayList();
                for (Object obj19 : c9887a10) {
                    if (((Configuration.RuneDefined) obj19) != Configuration.RuneDefined.UNRECOGNIZED) {
                        arrayList10.add(obj19);
                    }
                }
                int iM15647a10 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList10, 10));
                if (iM15647a10 < 16) {
                    iM15647a10 = 16;
                }
                LinkedHashMap linkedHashMap10 = new LinkedHashMap(iM15647a10);
                for (Object obj20 : arrayList10) {
                    linkedHashMap10.put(obj20, Boolean.valueOf(((Configuration.RuneDefined) obj20) == this.f36209b.m6908z0()));
                }
                return linkedHashMap10;
            case 15:
                zM6888F0 = this.f36209b.m6884B0();
                break;
            case 16:
                C9887a c9887a11 = DeveloperMenuActivityKt.EntriesMappings.f10064a;
                ArrayList arrayList11 = new ArrayList();
                for (Object obj21 : c9887a11) {
                    if (((Configuration.RuneDefined) obj21) != Configuration.RuneDefined.UNRECOGNIZED) {
                        arrayList11.add(obj21);
                    }
                }
                int iM15647a11 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList11, 10));
                if (iM15647a11 < 16) {
                    iM15647a11 = 16;
                }
                LinkedHashMap linkedHashMap11 = new LinkedHashMap(iM15647a11);
                for (Object obj22 : arrayList11) {
                    linkedHashMap11.put(obj22, Boolean.valueOf(((Configuration.RuneDefined) obj22) == this.f36209b.m6886D0()));
                }
                return linkedHashMap11;
            case 17:
                zM6888F0 = this.f36209b.m6887E0();
                break;
            case 18:
                C9887a c9887a12 = DeveloperMenuActivityKt.EntriesMappings.f10066c;
                ArrayList arrayList12 = new ArrayList();
                for (Object obj23 : c9887a12) {
                    if (((Configuration.TableSolution) obj23) != Configuration.TableSolution.UNRECOGNIZED) {
                        arrayList12.add(obj23);
                    }
                }
                int iM15647a12 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList12, 10));
                if (iM15647a12 < 16) {
                    iM15647a12 = 16;
                }
                LinkedHashMap linkedHashMap12 = new LinkedHashMap(iM15647a12);
                for (Object obj24 : arrayList12) {
                    linkedHashMap12.put(obj24, Boolean.valueOf(((Configuration.TableSolution) obj24) == this.f36209b.m6896N0()));
                }
                return linkedHashMap12;
            case 19:
                C9887a c9887a13 = DeveloperMenuActivityKt.EntriesMappings.f10064a;
                ArrayList arrayList13 = new ArrayList();
                for (Object obj25 : c9887a13) {
                    if (((Configuration.RuneDefined) obj25) != Configuration.RuneDefined.UNRECOGNIZED) {
                        arrayList13.add(obj25);
                    }
                }
                int iM15647a13 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList13, 10));
                if (iM15647a13 < 16) {
                    iM15647a13 = 16;
                }
                LinkedHashMap linkedHashMap13 = new LinkedHashMap(iM15647a13);
                for (Object obj26 : arrayList13) {
                    linkedHashMap13.put(obj26, Boolean.valueOf(((Configuration.RuneDefined) obj26) == this.f36209b.m6891I0()));
                }
                return linkedHashMap13;
            case 20:
                C9887a c9887a14 = DeveloperMenuActivityKt.EntriesMappings.f10064a;
                ArrayList arrayList14 = new ArrayList();
                for (Object obj27 : c9887a14) {
                    if (((Configuration.RuneDefined) obj27) != Configuration.RuneDefined.UNRECOGNIZED) {
                        arrayList14.add(obj27);
                    }
                }
                int iM15647a14 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList14, 10));
                if (iM15647a14 < 16) {
                    iM15647a14 = 16;
                }
                LinkedHashMap linkedHashMap14 = new LinkedHashMap(iM15647a14);
                for (Object obj28 : arrayList14) {
                    linkedHashMap14.put(obj28, Boolean.valueOf(((Configuration.RuneDefined) obj28) == this.f36209b.m6890H0()));
                }
                return linkedHashMap14;
            case 21:
                C9887a c9887a15 = DeveloperMenuActivityKt.EntriesMappings.f10064a;
                ArrayList arrayList15 = new ArrayList();
                for (Object obj29 : c9887a15) {
                    if (((Configuration.RuneDefined) obj29) != Configuration.RuneDefined.UNRECOGNIZED) {
                        arrayList15.add(obj29);
                    }
                }
                int iM15647a15 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList15, 10));
                if (iM15647a15 < 16) {
                    iM15647a15 = 16;
                }
                LinkedHashMap linkedHashMap15 = new LinkedHashMap(iM15647a15);
                for (Object obj30 : arrayList15) {
                    linkedHashMap15.put(obj30, Boolean.valueOf(((Configuration.RuneDefined) obj30) == this.f36209b.m6889G0()));
                }
                return linkedHashMap15;
            case 22:
                C9887a c9887a16 = DeveloperMenuActivityKt.EntriesMappings.f10064a;
                ArrayList arrayList16 = new ArrayList();
                for (Object obj31 : c9887a16) {
                    if (((Configuration.RuneDefined) obj31) != Configuration.RuneDefined.UNRECOGNIZED) {
                        arrayList16.add(obj31);
                    }
                }
                int iM15647a16 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList16, 10));
                if (iM15647a16 < 16) {
                    iM15647a16 = 16;
                }
                LinkedHashMap linkedHashMap16 = new LinkedHashMap(iM15647a16);
                for (Object obj32 : arrayList16) {
                    linkedHashMap16.put(obj32, Boolean.valueOf(((Configuration.RuneDefined) obj32) == this.f36209b.m6903u0()));
                }
                return linkedHashMap16;
            case 23:
                C9887a c9887a17 = DeveloperMenuActivityKt.EntriesMappings.f10065b;
                ArrayList arrayList17 = new ArrayList();
                for (Object obj33 : c9887a17) {
                    if (((Configuration.OcrSolution) obj33) != Configuration.OcrSolution.UNRECOGNIZED) {
                        arrayList17.add(obj33);
                    }
                }
                int iM15647a17 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList17, 10));
                if (iM15647a17 < 16) {
                    iM15647a17 = 16;
                }
                LinkedHashMap linkedHashMap17 = new LinkedHashMap(iM15647a17);
                for (Object obj34 : arrayList17) {
                    linkedHashMap17.put(obj34, Boolean.valueOf(((Configuration.OcrSolution) obj34) == this.f36209b.m6894L0()));
                }
                return linkedHashMap17;
            case 24:
                C9887a c9887a18 = DeveloperMenuActivityKt.EntriesMappings.f10064a;
                ArrayList arrayList18 = new ArrayList();
                for (Object obj35 : c9887a18) {
                    if (((Configuration.RuneDefined) obj35) != Configuration.RuneDefined.UNRECOGNIZED) {
                        arrayList18.add(obj35);
                    }
                }
                int iM15647a18 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList18, 10));
                if (iM15647a18 < 16) {
                    iM15647a18 = 16;
                }
                LinkedHashMap linkedHashMap18 = new LinkedHashMap(iM15647a18);
                for (Object obj36 : arrayList18) {
                    linkedHashMap18.put(obj36, Boolean.valueOf(((Configuration.RuneDefined) obj36) == this.f36209b.m6906x0()));
                }
                return linkedHashMap18;
            default:
                C9887a c9887a19 = DeveloperMenuActivityKt.EntriesMappings.f10067d;
                ArrayList arrayList19 = new ArrayList();
                for (Object obj37 : c9887a19) {
                    if (((Configuration.ObjectExtractionSolution) obj37) != Configuration.ObjectExtractionSolution.UNRECOGNIZED) {
                        arrayList19.add(obj37);
                    }
                }
                int iM15647a19 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList19, 10));
                if (iM15647a19 < 16) {
                    iM15647a19 = 16;
                }
                LinkedHashMap linkedHashMap19 = new LinkedHashMap(iM15647a19);
                for (Object obj38 : arrayList19) {
                    linkedHashMap19.put(obj38, Boolean.valueOf(((Configuration.ObjectExtractionSolution) obj38) == this.f36209b.m6893K0()));
                }
                return linkedHashMap19;
        }
        return Boolean.valueOf(zM6888F0);
    }
}
