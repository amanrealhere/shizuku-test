package com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy;

import android.graphics.Rect;
import android.graphics.RectF;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectionData;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.ObjectEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/selectiontype/strategy/IncludedItemCaseStrategy;", "Lcom/samsung/android/app/smartcapture/aiassist/model/selectiontype/strategy/SelectionStrategy;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class IncludedItemCaseStrategy extends SelectionStrategy {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f12091a;

    public IncludedItemCaseStrategy() {
        Logger.f13199a.getClass();
        this.f12091a = Logger.Companion.m6513b("IncludedItemCaseStrategy");
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy.SelectionStrategy
    /* JADX INFO: renamed from: a */
    public final SelectedDataType mo6002a(SelectionData selectionData) {
        Object next;
        Rect f16700a;
        Rect rect;
        RectF rectF = selectionData.f12088b;
        List<OnScreenEntity> list = selectionData.f12087a;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            f16700a = ((OnScreenEntity) next).getF16700a();
            rect = new Rect();
            rectF.roundOut(rect);
        } while (!AbstractC6405j.m14274b(f16700a, rect));
        OnScreenEntity onScreenEntity = (OnScreenEntity) next;
        if (onScreenEntity == null) {
            onScreenEntity = null;
        }
        if (!list.isEmpty()) {
            for (OnScreenEntity onScreenEntity2 : list) {
                if ((onScreenEntity2 instanceof ObjectEntity) && rectF.contains(new RectF(((ObjectEntity) onScreenEntity2).f16700a))) {
                    this.f12091a.mo6511c("context includes object entity", new Object[0]);
                    return (onScreenEntity == null || !SelectionStrategy.m6004c(list, onScreenEntity)) ? SelectedDataType.OBJECT_ENTITY : SelectedDataType.OBJECT_ENTITY_TEXT;
                }
            }
        }
        return null;
    }
}
