package com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy;

import android.graphics.Rect;
import android.graphics.RectF;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataTypeUtils;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectionData;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/selectiontype/strategy/ComplexCaseStrategy;", "Lcom/samsung/android/app/smartcapture/aiassist/model/selectiontype/strategy/SelectionStrategy;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ComplexCaseStrategy extends SelectionStrategy {
    /* JADX WARN: Code duplicated, block: B:66:0x0108 A[RETURN] */
    @Override // com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy.SelectionStrategy
    /* JADX INFO: renamed from: a */
    public final SelectedDataType mo6002a(SelectionData selectionData) {
        boolean z9 = selectionData.f12090d;
        List<OnScreenEntity> list = selectionData.f12087a;
        RectF rectF = selectionData.f12088b;
        if (list == null || !list.isEmpty()) {
            for (OnScreenEntity onScreenEntity : list) {
                if ((onScreenEntity instanceof ClippedImageEntity) || (onScreenEntity instanceof BoundaryEntity)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        OnScreenEntity onScreenEntity2 = (OnScreenEntity) obj;
                        if (!(onScreenEntity2 instanceof ClippedImageEntity) && !(onScreenEntity2 instanceof BoundaryEntity) && !(onScreenEntity2 instanceof TextEntity)) {
                            arrayList.add(obj);
                        }
                    }
                    SelectedDataTypeUtils.f12085a.getClass();
                    if (SelectedDataTypeUtils.m6001c(list, rectF)) {
                        break;
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Rect f16738a = ((OnScreenEntity) it.next()).getF16738a();
                                Rect rect = new Rect();
                                rectF.roundOut(rect);
                                if (Rect.intersects(f16738a, rect)) {
                                    break;
                                }
                            }
                        }
                    }
                    SelectedDataTypeUtils.f12085a.getClass();
                    SelectedDataTypeUtils.f12086b.m6514d("It contains image, and it isn't intersected other objects", new Object[0]);
                    Rune.f13043a.getClass();
                    return (Rune.m6393l() && z9) ? SelectedDataType.LAZY_TEXT_WITH_IMAGE : SelectedDataType.IMAGE_ONLY;
                }
            }
        }
        SelectedDataTypeUtils.f12085a.getClass();
        if (!SelectedDataTypeUtils.m6001c(list, rectF)) {
            SelectedDataTypeUtils.f12086b.m6514d("It is selected empty area", new Object[0]);
            Rune.f13043a.getClass();
            return (Rune.m6393l() && z9) ? SelectedDataType.LAZY_TEXT_ONLY : SelectedDataType.IMAGE_ONLY;
        }
        if (list.isEmpty()) {
            SelectedDataTypeUtils.f12085a.getClass();
            if (!SelectedDataTypeUtils.m6001c(list, rectF)) {
                return null;
            }
        } else {
            for (OnScreenEntity onScreenEntity3 : list) {
                if ((onScreenEntity3 instanceof ClippedImageEntity) || (onScreenEntity3 instanceof BoundaryEntity)) {
                }
            }
            SelectedDataTypeUtils.f12085a.getClass();
            if (!SelectedDataTypeUtils.m6001c(list, rectF)) {
                return null;
            }
        }
        SelectedDataTypeUtils.f12085a.getClass();
        SelectedDataTypeUtils.f12086b.m6514d("it contains both types", new Object[0]);
        return SelectedDataType.TEXT_IMAGE;
    }
}
