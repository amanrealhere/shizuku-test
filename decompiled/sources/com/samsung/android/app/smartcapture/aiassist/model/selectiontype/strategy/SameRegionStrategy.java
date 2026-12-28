package com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy;

import android.graphics.Rect;
import android.graphics.RectF;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataTypeUtils;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectionData;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.ObjectEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/selectiontype/strategy/SameRegionStrategy;", "Lcom/samsung/android/app/smartcapture/aiassist/model/selectiontype/strategy/SelectionStrategy;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SameRegionStrategy extends SelectionStrategy {
    @Override // com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy.SelectionStrategy
    /* JADX INFO: renamed from: a */
    public final SelectedDataType mo6002a(SelectionData selectionData) {
        Object next;
        Rect f16738a;
        Rect rect;
        List list = selectionData.f12087a;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            f16738a = ((OnScreenEntity) next).getF16738a();
            RectF rectF = selectionData.f12088b;
            rect = new Rect();
            rectF.roundOut(rect);
        } while (!AbstractC6405j.m14274b(f16738a, rect));
        OnScreenEntity onScreenEntity = (OnScreenEntity) next;
        if (onScreenEntity != null) {
            boolean z9 = onScreenEntity instanceof BoundaryEntity;
            if ((z9 || (onScreenEntity instanceof ClippedImageEntity)) ? SelectionStrategy.m6004c(list, onScreenEntity) : false) {
                return SelectedDataType.TEXT_IMAGE;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof BarcodeEntity) {
                    arrayList.add(obj);
                }
            }
            if (AbstractC7332o.m15763w(arrayList)) {
                return SelectedDataType.QR;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof ObjectEntity) {
                    arrayList2.add(obj2);
                }
            }
            if (AbstractC7332o.m15763w(arrayList2)) {
                return SelectionStrategy.m6004c(list, onScreenEntity) ? SelectedDataType.OBJECT_ENTITY_TEXT : SelectedDataType.OBJECT_ENTITY;
            }
            if (onScreenEntity instanceof MultimodalEntity) {
                return SelectionStrategy.m6003b(list, onScreenEntity) ? SelectedDataType.MULTIMODAL_TEXT : SelectedDataType.MULTIMODAL;
            }
            if (onScreenEntity instanceof TextEntity) {
                SelectedDataTypeUtils.f12085a.getClass();
                return SelectedDataTypeUtils.m6000b();
            }
            if (z9 || (onScreenEntity instanceof ClippedImageEntity)) {
                SelectedDataTypeUtils selectedDataTypeUtils = SelectedDataTypeUtils.f12085a;
                boolean z11 = selectionData.f12090d;
                selectedDataTypeUtils.getClass();
                Rune.f13043a.getClass();
                return (Rune.m6393l() && z11) ? SelectedDataType.LAZY_TEXT_WITH_IMAGE : SelectedDataType.IMAGE_ONLY;
            }
            if (onScreenEntity instanceof ObjectEntity) {
                return SelectionStrategy.m6004c(list, onScreenEntity) ? SelectedDataType.SEGMENTATION_TEXT : SelectedDataType.SEGMENTATION;
            }
        }
        return null;
    }
}
