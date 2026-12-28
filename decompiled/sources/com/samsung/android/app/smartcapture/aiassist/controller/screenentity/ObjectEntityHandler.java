package com.samsung.android.app.smartcapture.aiassist.controller.screenentity;

import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.model.ObjectEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/ObjectEntityHandler;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/ScreenEntityProcessable;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ObjectEntityHandler implements ScreenEntityProcessable {

    /* JADX INFO: renamed from: a */
    public final DataCollector f11554a;

    /* JADX INFO: renamed from: b */
    public final ScreenAiFeature f11555b;

    public ObjectEntityHandler(DataCollector dataCollector) {
        AbstractC6405j.m14278f(dataCollector, "dataCollector");
        this.f11554a = dataCollector;
        this.f11555b = ScreenAiFeature.OBJECT_DETECTION;
        Logger.f13199a.getClass();
        Logger.Companion.m6513b("ObjectEntityHandler");
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ScreenAiFeature getF11555b() {
        return this.f11555b;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessable
    /* JADX INFO: renamed from: b */
    public final void mo5877b(List list) {
        AbstractC6405j.m14278f(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof ObjectEntity) {
                arrayList.add(obj);
            }
        }
        KClass kClassMo14287b = AbstractC6416u.f28156a.mo14287b(ObjectEntity.class);
        DataCollector dataCollector = this.f11554a;
        dataCollector.m5993e(kClassMo14287b);
        dataCollector.m5989a(arrayList);
        dataCollector.m5994f();
    }
}
