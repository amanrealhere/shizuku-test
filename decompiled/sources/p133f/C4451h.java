package p133f;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import p039c.C1248j;
import p162g.AbstractC4939b;

/* JADX INFO: renamed from: f.h */
/* JADX INFO: loaded from: classes.dex */
public final class C4451h extends AbstractC4446c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21975a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1248j f21976b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f21977c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC4939b f21978d;

    public /* synthetic */ C4451h(C1248j c1248j, String str, AbstractC4939b abstractC4939b, int i11) {
        this.f21975a = i11;
        this.f21976b = c1248j;
        this.f21977c = str;
        this.f21978d = abstractC4939b;
    }

    @Override // p133f.AbstractC4446c
    /* JADX INFO: renamed from: a */
    public final void mo1469a(Object obj) throws Exception {
        switch (this.f21975a) {
            case 0:
                C1248j c1248j = this.f21976b;
                ArrayList arrayList = c1248j.f5197d;
                LinkedHashMap linkedHashMap = c1248j.f5195b;
                String str = this.f21977c;
                Object obj2 = linkedHashMap.get(str);
                AbstractC4939b abstractC4939b = this.f21978d;
                if (obj2 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC4939b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    c1248j.m2972b(iIntValue, abstractC4939b, obj);
                    return;
                } catch (Exception e2) {
                    arrayList.remove(str);
                    throw e2;
                }
            default:
                C1248j c1248j2 = this.f21976b;
                ArrayList arrayList2 = c1248j2.f5197d;
                LinkedHashMap linkedHashMap2 = c1248j2.f5195b;
                String str2 = this.f21977c;
                Object obj3 = linkedHashMap2.get(str2);
                AbstractC4939b abstractC4939b2 = this.f21978d;
                if (obj3 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC4939b2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str2);
                try {
                    c1248j2.m2972b(iIntValue2, abstractC4939b2, obj);
                    return;
                } catch (Exception e11) {
                    arrayList2.remove(str2);
                    throw e11;
                }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m11866b() {
        this.f21976b.m2976f(this.f21977c);
    }
}
