package com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy;

import android.graphics.RectF;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataTypeUtils;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectionData;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/selectiontype/strategy/SingleTypeCaseStrategy;", "Lcom/samsung/android/app/smartcapture/aiassist/model/selectiontype/strategy/SelectionStrategy;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SingleTypeCaseStrategy extends SelectionStrategy {
    /* JADX WARN: Code duplicated, block: B:19:0x0035  */
    @Override // com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy.SelectionStrategy
    /* JADX INFO: renamed from: a */
    public final SelectedDataType mo6002a(SelectionData selectionData) {
        List<OnScreenEntity> list = selectionData.f12087a;
        if (selectionData.f12089c == 3) {
            return SelectedDataType.OBJECT_CAPTURE;
        }
        RectF rectF = selectionData.f12088b;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    SelectedDataTypeUtils.f12085a.getClass();
                    if (SelectedDataTypeUtils.m6001c(list, rectF)) {
                        return SelectedDataTypeUtils.m6000b();
                    }
                } else if (!(((OnScreenEntity) it.next()) instanceof TextEntity)) {
                }
            }
        } else {
            SelectedDataTypeUtils.f12085a.getClass();
            if (SelectedDataTypeUtils.m6001c(list, rectF)) {
                return SelectedDataTypeUtils.m6000b();
            }
        }
        SelectedDataTypeUtils.f12085a.getClass();
        SelectedDataTypeUtils.f12086b.m6514d("Boundary is intersected text block only, but it isn't intersected lines. so, continue!", new Object[0]);
        if (list == null || !list.isEmpty()) {
            for (OnScreenEntity onScreenEntity : list) {
                if (!(onScreenEntity instanceof ClippedImageEntity) && !(onScreenEntity instanceof BoundaryEntity)) {
                    return null;
                }
            }
        }
        SelectedDataTypeUtils.f12085a.getClass();
        SelectedDataTypeUtils.f12086b.m6514d("Boundary is intersected Image block only", new Object[0]);
        boolean z9 = selectionData.f12090d;
        Rune.f13043a.getClass();
        return (Rune.m6393l() && z9) ? SelectedDataType.LAZY_TEXT_WITH_IMAGE : SelectedDataType.IMAGE_ONLY;
    }
}
