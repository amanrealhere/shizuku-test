package com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy;

import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataTypeUtils;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectionData;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/selectiontype/strategy/BaseCaseStrategy;", "Lcom/samsung/android/app/smartcapture/aiassist/model/selectiontype/strategy/SelectionStrategy;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BaseCaseStrategy extends SelectionStrategy {
    @Override // com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy.SelectionStrategy
    /* JADX INFO: renamed from: a */
    public final SelectedDataType mo6002a(SelectionData selectionData) {
        if (!selectionData.f12087a.isEmpty()) {
            return null;
        }
        SelectedDataTypeUtils selectedDataTypeUtils = SelectedDataTypeUtils.f12085a;
        boolean z9 = selectionData.f12090d;
        selectedDataTypeUtils.getClass();
        Rune.f13043a.getClass();
        return (Rune.m6393l() && z9) ? SelectedDataType.LAZY_TEXT_ONLY : SelectedDataType.IMAGE_ONLY;
    }
}
