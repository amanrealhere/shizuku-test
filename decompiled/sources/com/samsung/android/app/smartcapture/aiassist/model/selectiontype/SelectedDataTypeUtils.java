package com.samsung.android.app.smartcapture.aiassist.model.selectiontype;

import android.graphics.Rect;
import android.graphics.RectF;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy.BaseCaseStrategy;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy.ComplexCaseStrategy;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy.IncludedItemCaseStrategy;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy.SameRegionStrategy;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy.SelectionStrategy;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.strategy.SingleTypeCaseStrategy;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/selectiontype/SelectedDataTypeUtils;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SelectedDataTypeUtils {

    /* JADX INFO: renamed from: a */
    public static final SelectedDataTypeUtils f12085a = new SelectedDataTypeUtils();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f12086b;

    static {
        Logger.f13199a.getClass();
        f12086b = Logger.Companion.m6513b("SelectedDataType");
    }

    private SelectedDataTypeUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static SelectedDataType m5999a(List dataList, RectF boundaryRect, int i11, boolean z9) {
        AbstractC6405j.m14278f(dataList, "dataList");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        SelectionData selectionData = new SelectionData(dataList, boundaryRect, i11, z9);
        Iterator it = AbstractC7333p.m15780j(new BaseCaseStrategy(), new SingleTypeCaseStrategy(), new IncludedItemCaseStrategy(), new SameRegionStrategy(), new ComplexCaseStrategy()).iterator();
        while (it.hasNext()) {
            SelectedDataType selectedDataTypeMo6002a = ((SelectionStrategy) it.next()).mo6002a(selectionData);
            if (selectedDataTypeMo6002a != null && selectedDataTypeMo6002a != SelectedDataType.UNDEFINED) {
                return selectedDataTypeMo6002a;
            }
        }
        f12086b.m6514d("mode is undefined, so, set mode as Image", new Object[0]);
        Rune.f13043a.getClass();
        return (Rune.m6393l() && z9) ? SelectedDataType.LAZY_TEXT_ONLY : SelectedDataType.IMAGE_ONLY;
    }

    /* JADX INFO: renamed from: b */
    public static SelectedDataType m6000b() {
        Rune.f13043a.getClass();
        return Rune.m6393l() ? SelectedDataType.LAZY_TEXT_ONLY : SelectedDataType.TEXT_ONLY;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6001c(List dataList, RectF boundaryRect) {
        List arrayList;
        AbstractC6405j.m14278f(dataList, "dataList");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : dataList) {
            if (obj instanceof TextEntity) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList = C7339v.f30921a;
        } else {
            arrayList = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                AbstractC7337t.m15788r(arrayList, ((TextEntity) it.next()).f16756c.getLineList());
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (boundaryRect.contains(new RectF(((OcrData.LineInfo) obj2).getRect()))) {
                arrayList3.add(obj2);
            }
        }
        boolean zIsEmpty = arrayList3.isEmpty();
        LoggerBase loggerBase = f12086b;
        if (!zIsEmpty) {
            loggerBase.m6514d("Boundary includes text line", new Object[0]);
            return true;
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            Rect rect = ((OcrData.LineInfo) obj3).getRect();
            Rect rect2 = new Rect();
            boundaryRect.roundOut(rect2);
            if (Rect.intersects(rect, rect2)) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            AbstractC7337t.m15788r(arrayList5, ((OcrData.LineInfo) it2.next()).getWordList());
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj4 : arrayList5) {
            if (boundaryRect.contains(new RectF(((OcrData.WordInfo) obj4).getRect()))) {
                arrayList6.add(obj4);
            }
        }
        if (!arrayList6.isEmpty()) {
            loggerBase.m6514d("Boundary includes text word", new Object[0]);
            return true;
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj5 : arrayList5) {
            Rect rect3 = ((OcrData.WordInfo) obj5).getRect();
            Rect rect4 = new Rect();
            boundaryRect.roundOut(rect4);
            if (Rect.intersects(rect3, rect4)) {
                arrayList7.add(obj5);
            }
        }
        ArrayList arrayList8 = new ArrayList();
        Iterator it3 = arrayList7.iterator();
        while (it3.hasNext()) {
            AbstractC7337t.m15788r(arrayList8, ((OcrData.WordInfo) it3.next()).getCharList());
        }
        ArrayList arrayList9 = new ArrayList();
        for (Object obj6 : arrayList8) {
            if (boundaryRect.contains(new RectF(((OcrData.CharInfo) obj6).getRect()))) {
                arrayList9.add(obj6);
            }
        }
        if (arrayList9.isEmpty()) {
            loggerBase.m6514d("Boundary includes nothing..", new Object[0]);
            return false;
        }
        loggerBase.m6514d("Boundary includes text char", new Object[0]);
        return true;
    }
}
