package com.samsung.android.app.smartcapture.aiassist.controller.screenentity;

import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.model.IconEntity;
import com.samsung.android.p064ia.support.C2740a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.reflect.KClass;
import p585yh.C12807a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/IconEntityHandler;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/ScreenEntityProcessable;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class IconEntityHandler implements ScreenEntityProcessable {

    /* JADX INFO: renamed from: a */
    public final DataCollector f11541a;

    /* JADX INFO: renamed from: b */
    public final ScreenAiFeature f11542b;

    public IconEntityHandler(DataCollector dataCollector) {
        AbstractC6405j.m14278f(dataCollector, "dataCollector");
        this.f11541a = dataCollector;
        this.f11542b = ScreenAiFeature.ICON_CLASSIFICATION;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ScreenAiFeature getF11542b() {
        return this.f11542b;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessable
    /* JADX INFO: renamed from: b */
    public final void mo5877b(List list) {
        AbstractC6405j.m14278f(list, "list");
        KClass kClassMo14287b = AbstractC6416u.f28156a.mo14287b(IconEntity.class);
        DataCollector dataCollector = this.f11541a;
        dataCollector.getClass();
        ArrayList arrayList = dataCollector.f12080b;
        arrayList.removeIf(new C2740a(28, new C12807a(kClassMo14287b, 1)));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof IconEntity) {
                arrayList2.add(obj);
            }
        }
        arrayList.addAll(arrayList2);
    }
}
