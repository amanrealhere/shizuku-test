package com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy;

import android.graphics.RectF;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataTypeUtils;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectionData;
import com.samsung.android.app.smartcapture.aiassist.util.RectSelectionUtils;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/selectiontype/strategy/SelectionStrategy;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class SelectionStrategy {
    /* JADX INFO: renamed from: b */
    public static boolean m6003b(List dataList, OnScreenEntity onScreenEntity) {
        AbstractC6405j.m14278f(dataList, "dataList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : dataList) {
            if (obj instanceof TextEntity) {
                arrayList.add(obj);
            }
        }
        RectSelectionUtils rectSelectionUtils = RectSelectionUtils.f12450a;
        RectF rectF = new RectF(onScreenEntity.getF16695a());
        rectSelectionUtils.getClass();
        if (!RectSelectionUtils.m6106b(rectF, arrayList) || arrayList.isEmpty()) {
            return false;
        }
        SelectedDataTypeUtils.f12085a.getClass();
        SelectedDataTypeUtils.f12086b.m6514d("image contains text inside boundary, thus, this is text image type.", new Object[0]);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6004c(List dataList, OnScreenEntity onScreenEntity) {
        AbstractC6405j.m14278f(dataList, "dataList");
        List listM15754p0 = AbstractC7332o.m15754p0(dataList, new Comparator() { // from class: com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy.SelectionStrategy$isEntityIncludesText$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                OnScreenEntity onScreenEntity2 = (OnScreenEntity) obj2;
                OnScreenEntity onScreenEntity3 = (OnScreenEntity) obj;
                return AbstractC11726g0.m21021b(Integer.valueOf(onScreenEntity2.getF16695a().height() * onScreenEntity2.getF16695a().width()), Integer.valueOf(onScreenEntity3.getF16695a().height() * onScreenEntity3.getF16695a().width()));
            }
        });
        int iIndexOf = listM15754p0.indexOf(onScreenEntity);
        if (iIndexOf != -1) {
            if (iIndexOf != AbstractC7333p.m15778h(listM15754p0)) {
                return m6003b(dataList, onScreenEntity);
            }
            SelectedDataTypeUtils.f12085a.getClass();
            SelectedDataTypeUtils.f12086b.m6514d("image index is last. so it didn't include anything..", new Object[0]);
            return false;
        }
        SelectedDataTypeUtils.f12085a.getClass();
        SelectedDataTypeUtils.f12086b.mo6510b("Unintended case, please check! " + onScreenEntity, new Object[0]);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public abstract SelectedDataType mo6002a(SelectionData selectionData);
}
