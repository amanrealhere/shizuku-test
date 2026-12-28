package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier;

import android.content.Context;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/postclassifier/EventPostClassifier;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/postclassifier/PostClassifier;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class EventPostClassifier implements PostClassifier {
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier.PostClassifier
    /* JADX INFO: renamed from: a */
    public final boolean mo8234a(List list) {
        return AbstractC7332o.m15724L(list, AbstractC7332o.m15711A0(AbstractC7333p.m15779i(Classification.BOARDING_PASS))).isEmpty();
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier.PostClassifier
    /* JADX INFO: renamed from: b */
    public final boolean mo8235b(Context context, MultimodalEntity multimodalEntity, List collectedOnScreenEntityList) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(multimodalEntity, "multimodalEntity");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        MessageScreenDetector.f17514a.getClass();
        if (MessageScreenDetector.m8237a(context, collectedOnScreenEntityList)) {
            return false;
        }
        List listM15780j = AbstractC7333p.m15780j(Classification.MEMBERSHIP, Classification.COUPON, Classification.RESERVATION, Classification.TRANSPORT);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectedOnScreenEntityList) {
            if (obj instanceof MultimodalEntity) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (listM15780j.contains(((MultimodalEntity) obj2).f16688c)) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.isEmpty()) {
            return true;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((MultimodalEntity) it.next()).f16687b > multimodalEntity.f16687b) {
                return false;
            }
        }
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier.PostClassifier
    /* JADX INFO: renamed from: c */
    public final MultimodalEntity mo8236c(Context context, MultimodalEntity multimodalEntity, List collectedOnScreenEntityList) {
        Object next;
        Rect rectM6348x;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(multimodalEntity, "multimodalEntity");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        if (!multimodalEntity.f16686a.isEmpty()) {
            return multimodalEntity;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectedOnScreenEntityList) {
            if (obj instanceof BoundaryEntity) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                BoundaryEntity boundaryEntity = (BoundaryEntity) next;
                int iHeight = boundaryEntity.f16660a.height() * boundaryEntity.f16660a.width();
                do {
                    Object next2 = it.next();
                    BoundaryEntity boundaryEntity2 = (BoundaryEntity) next2;
                    int iHeight2 = boundaryEntity2.f16660a.height() * boundaryEntity2.f16660a.width();
                    if (iHeight < iHeight2) {
                        next = next2;
                        iHeight = iHeight2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        BoundaryEntity boundaryEntity3 = (BoundaryEntity) next;
        if (boundaryEntity3 == null || (rectM6348x = boundaryEntity3.f16660a) == null) {
            rectM6348x = DeviceUtils.m6348x(context);
        }
        return MultimodalEntity.m7887d(multimodalEntity, rectM6348x, null, 510);
    }
}
