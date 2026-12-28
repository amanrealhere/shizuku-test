package com.samsung.android.app.smartcapture.aiassist.controller.selectiontype;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import aq.C0731e;
import com.samsung.android.app.smartcapture.aiassist.SelectionInfoData;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectUtils;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataTypeUtils;
import com.samsung.android.app.smartcapture.aiassist.util.RectSelectionUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.ObjectEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/ResizeSelectionTypeFactory;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/BaseSelectionTypeFactory;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ResizeSelectionTypeFactory extends BaseSelectionTypeFactory {
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.BaseSelectionTypeFactory
    /* JADX INFO: renamed from: f */
    public final SelectionInfoData mo5916f(MotionEvent event, C0731e c0731e) {
        SelectedDataType selectedDataTypeM6000b;
        AbstractC6405j.m14278f(event, "event");
        CropBoundaryHolder cropBoundaryHolder = this.f11743f;
        if (cropBoundaryHolder == null) {
            AbstractC6405j.m14283k("cropBoundaryHolder");
            throw null;
        }
        RectF rectF = cropBoundaryHolder.f11653b;
        AbstractC6405j.m14278f(rectF, "<set-?>");
        this.f11746i = rectF;
        CropBoundaryRectUtils cropBoundaryRectUtils = CropBoundaryRectUtils.f11660a;
        ScreenBoundaryInfo screenBoundaryInfoM5915e = m5915e();
        cropBoundaryRectUtils.getClass();
        this.f11748k = CropBoundaryRectUtils.m5893b(rectF, screenBoundaryInfoM5915e);
        DataCollector dataCollectorM5913c = m5913c();
        RectF rectF2 = this.f11748k;
        Rect rect = new Rect();
        rectF2.roundOut(rect);
        ArrayList arrayListM5991c = dataCollectorM5913c.m5991c(rect);
        ArrayList arrayList = new ArrayList();
        AbstractC7332o.m15757s0(arrayListM5991c, arrayList);
        this.f11747j = arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof TextEntity) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = this.f11747j;
        ArrayList<BarcodeEntity> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (obj2 instanceof BarcodeEntity) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : arrayList2) {
            TextEntity textEntity = (TextEntity) obj3;
            if (!arrayList4.isEmpty()) {
                for (BarcodeEntity barcodeEntity : arrayList4) {
                    RectSelectionUtils rectSelectionUtils = RectSelectionUtils.f12450a;
                    RectF rectF3 = new RectF(textEntity.f16754a);
                    RectF rectF4 = new RectF(barcodeEntity.f16647a);
                    rectSelectionUtils.getClass();
                    float f11 = 2;
                    if (rectF3.left >= rectF4.left - f11 && rectF3.right <= rectF4.right + f11 && rectF3.top >= rectF4.top - f11 && rectF3.bottom <= rectF4.bottom + f11) {
                        arrayList5.add(obj3);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj4 : arrayList2) {
            if (!arrayList5.contains((TextEntity) obj4)) {
                arrayList6.add(obj4);
            }
        }
        ArrayList arrayList7 = this.f11747j;
        ArrayList arrayList8 = new ArrayList();
        for (Object obj5 : arrayList7) {
            if (obj5 instanceof ObjectEntity) {
                arrayList8.add(obj5);
            }
        }
        boolean z9 = false;
        if (!arrayList8.isEmpty()) {
            Iterator it = arrayList8.iterator();
            while (it.hasNext()) {
                if (RectF.intersects(this.f11746i, new RectF(((ObjectEntity) it.next()).f16700a))) {
                    z9 = true;
                    break;
                }
            }
        }
        RectSelectionUtils rectSelectionUtils2 = RectSelectionUtils.f12450a;
        RectF rectF5 = this.f11746i;
        rectSelectionUtils2.getClass();
        boolean zM6106b = RectSelectionUtils.m6106b(rectF5, arrayList6);
        SelectionMethod selectionMethod = this.f11744g;
        if (selectionMethod == null) {
            AbstractC6405j.m14283k("selectionMode");
            throw null;
        }
        if (selectionMethod == SelectionMethod.SELECTION_METHOD_RESIZE_TEXT_HANDLER) {
            SelectedDataTypeUtils.f12085a.getClass();
            selectedDataTypeM6000b = SelectedDataTypeUtils.m6000b();
        } else if (z9) {
            selectedDataTypeM6000b = zM6106b ? SelectedDataType.OBJECT_ENTITY_TEXT : SelectedDataType.OBJECT_ENTITY;
        } else if (zM6106b) {
            SelectedDataTypeUtils.f12085a.getClass();
            Rune.f13043a.getClass();
            selectedDataTypeM6000b = Rune.m6393l() ? SelectedDataType.LAZY_TEXT_WITH_IMAGE : SelectedDataType.TEXT_IMAGE;
        } else {
            selectedDataTypeM6000b = SelectedDataType.IMAGE_ONLY;
        }
        m5918h(selectedDataTypeM6000b);
        return new SelectionInfoData(this.f11746i, this.f11747j, this.f11748k, this.f11749l, null, null, 192);
    }
}
