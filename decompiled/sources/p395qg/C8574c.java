package p395qg;

import com.samsung.android.app.settings.developermenu.DeveloperMenuActivityKt;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import p462tu.C9887a;

/* JADX INFO: renamed from: qg.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8574c implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36203a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Configuration.AiSelectConfiguration f36204b;

    public /* synthetic */ C8574c(Configuration.AiSelectConfiguration aiSelectConfiguration, int i11) {
        this.f36203a = i11;
        this.f36204b = aiSelectConfiguration;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f36203a) {
            case 0:
                return Float.valueOf(this.f36204b.m6799d0());
            case 1:
                return Integer.valueOf(this.f36204b.m6798c0());
            case 2:
                return Boolean.valueOf(this.f36204b.m6804j0());
            case 3:
                return Float.valueOf(this.f36204b.m6805k0());
            case 4:
                return Boolean.valueOf(this.f36204b.m6800e0());
            case 5:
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
                    linkedHashMap.put(obj2, Boolean.valueOf(((Configuration.RuneDefined) obj2) == this.f36204b.m6814t0()));
                }
                return linkedHashMap;
            case 6:
                return Boolean.valueOf(this.f36204b.m6809o0());
            case 7:
                return Boolean.valueOf(this.f36204b.m6815u0());
            case 8:
                return Boolean.valueOf(this.f36204b.m6808n0());
            case 9:
                return Boolean.valueOf(this.f36204b.m6810p0());
            case 10:
                return Boolean.valueOf(this.f36204b.m6803i0());
            case 11:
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
                    linkedHashMap2.put(obj4, Boolean.valueOf(((Configuration.RuneDefined) obj4) == this.f36204b.m6802h0()));
                }
                return linkedHashMap2;
            case 12:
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
                    linkedHashMap3.put(obj6, Boolean.valueOf(((Configuration.RuneDefined) obj6) == this.f36204b.m6801g0()));
                }
                return linkedHashMap3;
            case 13:
                return Boolean.valueOf(this.f36204b.m6812r0());
            case 14:
                return Boolean.valueOf(this.f36204b.m6813s0());
            case 15:
                return Boolean.valueOf(this.f36204b.m6811q0());
            case 16:
                return Float.valueOf(this.f36204b.m6807m0());
            default:
                return Integer.valueOf(this.f36204b.m6806l0());
        }
    }
}
