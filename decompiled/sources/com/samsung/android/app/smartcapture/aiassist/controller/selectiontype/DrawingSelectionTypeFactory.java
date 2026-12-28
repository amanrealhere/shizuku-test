package com.samsung.android.app.smartcapture.aiassist.controller.selectiontype;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import aq.C0731e;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.aiassist.SelectionInfoData;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectUtils;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataTypeUtils;
import com.samsung.android.app.smartcapture.aiassist.util.RectSelectionUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.BoundaryType;
import com.samsung.android.app.smartcapture.solution.model.ObjectEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7337t;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/DrawingSelectionTypeFactory;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/BaseSelectionTypeFactory;", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DrawingSelectionTypeFactory extends BaseSelectionTypeFactory {

    /* JADX INFO: renamed from: o */
    public static final Set f11752o;

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/DrawingSelectionTypeFactory$Companion;", "", "<init>", "()V", "TABLE_STRUCTURE_TYPES", "", "Lcom/samsung/android/app/smartcapture/solution/model/BoundaryType;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f11752o = AbstractC7329l.m15683Q(new BoundaryType[]{BoundaryType.TABLE, BoundaryType.ROW, BoundaryType.COLUMN});
    }

    /* JADX WARN: Code duplicated, block: B:120:0x028e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0294  */
    /* JADX WARN: Code duplicated, block: B:125:0x029a  */
    /* JADX WARN: Code duplicated, block: B:128:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:134:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:139:0x0307  */
    /* JADX WARN: Code duplicated, block: B:142:0x0325 A[LOOP:17: B:140:0x031f->B:142:0x0325, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x0351  */
    /* JADX WARN: Code duplicated, block: B:147:0x036c  */
    /* JADX WARN: Code duplicated, block: B:148:0x038e  */
    /* JADX WARN: Code duplicated, block: B:150:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:153:0x03ba A[LOOP:18: B:151:0x03b4->B:153:0x03ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:210:0x02c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x02ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x02ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:? A[LOOP:16: B:132:0x02c9->B:217:?, LOOP_END, SYNTHETIC] */
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.BaseSelectionTypeFactory
    /* JADX INFO: renamed from: f */
    public final SelectionInfoData mo5916f(MotionEvent event, C0731e c0731e) {
        boolean z9;
        SelectedDataType selectedDataType;
        Iterator it;
        ArrayList arrayList;
        RectF rectF;
        float f11;
        RectF rectF2;
        Iterator it2;
        OcrData.WordInfo wordInfo;
        List<PointF> listM5917g;
        Rect rect;
        Point point;
        AbstractC6405j.m14278f(event, "event");
        RectF rectF3 = this.f11742e;
        if (rectF3 == null) {
            AbstractC6405j.m14283k("drawSelectedRect");
            throw null;
        }
        this.f11746i = rectF3;
        CropBoundaryRectUtils cropBoundaryRectUtils = CropBoundaryRectUtils.f11660a;
        ScreenBoundaryInfo screenBoundaryInfoM5915e = m5915e();
        cropBoundaryRectUtils.getClass();
        this.f11748k = CropBoundaryRectUtils.m5893b(rectF3, screenBoundaryInfoM5915e);
        DataCollector dataCollectorM5913c = m5913c();
        RectF rectF4 = this.f11748k;
        Rect rect2 = new Rect();
        rectF4.roundOut(rect2);
        ArrayList arrayListM5991c = dataCollectorM5913c.m5991c(rect2);
        ArrayList arrayList2 = new ArrayList();
        AbstractC7332o.m15757s0(arrayListM5991c, arrayList2);
        this.f11747j = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (obj instanceof TextEntity) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = this.f11747j;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : arrayList4) {
            if (obj2 instanceof ObjectEntity) {
                arrayList5.add(obj2);
            }
        }
        boolean z11 = false;
        if (arrayList5.isEmpty()) {
            z9 = false;
            break;
        }
        Iterator it3 = arrayList5.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z9 = false;
                break;
            }
            if (RectF.intersects(this.f11746i, new RectF(((ObjectEntity) it3.next()).f16700a))) {
                z9 = true;
                break;
            }
        }
        RectSelectionUtils rectSelectionUtils = RectSelectionUtils.f12450a;
        RectF itemBoundary = this.f11748k;
        rectSelectionUtils.getClass();
        AbstractC6405j.m14278f(itemBoundary, "itemBoundary");
        Iterator it4 = arrayList3.iterator();
        loop2: while (it4.hasNext()) {
            Iterator<T> it5 = ((TextEntity) it4.next()).f16756c.getLineList().iterator();
            while (it5.hasNext()) {
                Iterator<T> it6 = ((OcrData.LineInfo) it5.next()).getWordList().iterator();
                while (it6.hasNext()) {
                    Iterator<T> it7 = ((OcrData.WordInfo) it6.next()).getCharList().iterator();
                    while (it7.hasNext()) {
                        if (Rect.intersects(AbstractC10177l0.m19436b(itemBoundary), ((OcrData.CharInfo) it7.next()).getRect())) {
                            z11 = true;
                            break loop2;
                        }
                    }
                }
            }
        }
        ArrayList arrayList6 = new ArrayList();
        Rune.f13043a.getClass();
        if (Rune.f13039Y) {
            ArrayList arrayList7 = new ArrayList();
            Iterator it8 = arrayList3.iterator();
            while (it8.hasNext()) {
                AbstractC7337t.m15788r(arrayList7, ((TextEntity) it8.next()).f16756c.getLineList());
            }
            ArrayList arrayList8 = new ArrayList();
            for (Object obj3 : arrayList7) {
                OcrData.LineInfo lineInfo = (OcrData.LineInfo) obj3;
                List<PointF> listM5917g2 = m5917g();
                if (!listM5917g2.isEmpty()) {
                    for (PointF pointF : listM5917g2) {
                        Rect rect3 = lineInfo.getRect();
                        Point point2 = new Point((int) pointF.x, (int) pointF.y);
                        if (rect3.contains(point2.x, point2.y)) {
                            arrayList8.add(obj3);
                            break;
                        }
                    }
                }
            }
            arrayList6 = arrayList8;
        }
        if (z9 && z11) {
            selectedDataType = SelectedDataType.OBJECT_ENTITY_TEXT;
        } else if (z9) {
            selectedDataType = SelectedDataType.OBJECT_ENTITY;
        } else if (z11) {
            SelectedDataTypeUtils.f12085a.getClass();
            Rune.f13043a.getClass();
            selectedDataType = Rune.m6393l() ? SelectedDataType.LAZY_TEXT_WITH_IMAGE : SelectedDataType.TEXT_IMAGE;
        } else {
            selectedDataType = SelectedDataType.IMAGE_ONLY;
        }
        m5918h(selectedDataType);
        if (!arrayList6.isEmpty()) {
            ArrayList arrayList9 = this.f11747j;
            ArrayList arrayList10 = new ArrayList();
            for (Object obj4 : arrayList9) {
                if (obj4 instanceof BoundaryEntity) {
                    arrayList10.add(obj4);
                }
            }
            ArrayList<BoundaryEntity> arrayList11 = new ArrayList();
            for (Object obj5 : arrayList10) {
                BoundaryEntity boundaryEntity = (BoundaryEntity) obj5;
                if (!f11752o.contains(boundaryEntity.f16662c)) {
                    List<PointF> listM5917g3 = m5917g();
                    if (!listM5917g3.isEmpty()) {
                        for (PointF pointF2 : listM5917g3) {
                            Rect rect4 = boundaryEntity.f16660a;
                            Point point3 = new Point((int) pointF2.x, (int) pointF2.y);
                            if (rect4.contains(point3.x, point3.y)) {
                                arrayList11.add(obj5);
                                break;
                            }
                        }
                    }
                }
            }
            ArrayList arrayList12 = this.f11747j;
            ArrayList arrayList13 = new ArrayList();
            for (Object obj6 : arrayList12) {
                if (obj6 instanceof TextEntity) {
                    arrayList13.add(obj6);
                }
            }
            if (arrayList11.isEmpty() || arrayList11.isEmpty()) {
                Rune.f13043a.getClass();
                if (!Rune.m6393l()) {
                    if (Rune.f13039Y) {
                        if (arrayList6.size() == 1) {
                            List<OcrData.WordInfo> wordList = ((OcrData.LineInfo) AbstractC7332o.m15720H(arrayList6)).getWordList();
                            arrayList = new ArrayList();
                            for (Object obj7 : wordList) {
                                wordInfo = (OcrData.WordInfo) obj7;
                                listM5917g = m5917g();
                                if (listM5917g.isEmpty()) {
                                    for (PointF pointF3 : listM5917g) {
                                        rect = wordInfo.getRect();
                                        point = new Point((int) pointF3.x, (int) pointF3.y);
                                        if (rect.contains(point.x, point.y)) {
                                            arrayList.add(obj7);
                                            break;
                                            break;
                                        }
                                    }
                                }
                            }
                            rectF = new RectF(((OcrData.LineInfo) AbstractC7332o.m15720H(arrayList6)).getRect());
                            if (arrayList.isEmpty()) {
                                RectF rectF5 = this.f11748k;
                                rectF5.left = rectF.left;
                                rectF5.right = rectF.right;
                            } else {
                                rectF2 = new RectF(new RectF(((OcrData.WordInfo) AbstractC7332o.m15720H(arrayList)).getRect()));
                                it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    rectF2.union(new RectF(((OcrData.WordInfo) it2.next()).getRect()));
                                }
                                RectF rectF6 = this.f11748k;
                                rectF6.left = Math.min(rectF2.left, rectF6.left);
                                RectF rectF7 = this.f11748k;
                                rectF7.right = Math.max(rectF2.right, rectF7.right);
                            }
                            f11 = 2;
                            if (this.f11748k.height() < rectF.height() * f11) {
                                float fMax = Math.max(this.f11748k.height(), rectF.height()) / f11;
                                this.f11748k.top = rectF.centerY() - fMax;
                                this.f11748k.bottom = rectF.centerY() + fMax;
                            } else {
                                RectF rectF8 = this.f11748k;
                                rectF8.top = Math.min(rectF.top, rectF8.top);
                                RectF rectF9 = this.f11748k;
                                rectF9.bottom = Math.max(rectF.bottom, rectF9.bottom);
                            }
                            RectF rectF10 = this.f11748k;
                            AbstractC6405j.m14278f(rectF10, "<set-?>");
                            this.f11746i = rectF10;
                        } else {
                            it = arrayList6.iterator();
                            while (it.hasNext()) {
                                RectF rectF11 = new RectF(((OcrData.LineInfo) it.next()).getRect());
                                RectF rectF12 = this.f11748k;
                                rectF12.left = Math.min(rectF11.left, rectF12.left);
                                RectF rectF13 = this.f11748k;
                                rectF13.top = Math.min(rectF11.top, rectF13.top);
                                RectF rectF14 = this.f11748k;
                                rectF14.right = Math.max(rectF11.right, rectF14.right);
                                RectF rectF15 = this.f11748k;
                                rectF15.bottom = Math.max(rectF11.bottom, rectF15.bottom);
                            }
                        }
                    }
                    c0731e.invoke(event, this.f11748k);
                }
            } else {
                for (BoundaryEntity boundaryEntity2 : arrayList11) {
                    if (boundaryEntity2.f16662c == BoundaryType.ICON && !arrayList13.isEmpty()) {
                        Iterator it9 = arrayList13.iterator();
                        do {
                            if (it9.hasNext()) {
                            }
                        } while (!((TextEntity) it9.next()).f16754a.contains(boundaryEntity2.f16660a));
                    }
                }
                Rune.f13043a.getClass();
                if (!Rune.m6393l()) {
                    if (Rune.f13039Y) {
                        if (arrayList6.size() == 1) {
                            List<OcrData.WordInfo> wordList2 = ((OcrData.LineInfo) AbstractC7332o.m15720H(arrayList6)).getWordList();
                            arrayList = new ArrayList();
                            while (r0.hasNext()) {
                                wordInfo = (OcrData.WordInfo) obj7;
                                listM5917g = m5917g();
                                if (listM5917g.isEmpty()) {
                                    while (r5.hasNext()) {
                                        rect = wordInfo.getRect();
                                        point = new Point((int) pointF3.x, (int) pointF3.y);
                                        if (rect.contains(point.x, point.y)) {
                                            arrayList.add(obj7);
                                            break;
                                        }
                                    }
                                }
                            }
                            rectF = new RectF(((OcrData.LineInfo) AbstractC7332o.m15720H(arrayList6)).getRect());
                            if (arrayList.isEmpty()) {
                                rectF2 = new RectF(new RectF(((OcrData.WordInfo) AbstractC7332o.m15720H(arrayList)).getRect()));
                                it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    rectF2.union(new RectF(((OcrData.WordInfo) it2.next()).getRect()));
                                }
                                RectF rectF16 = this.f11748k;
                                rectF16.left = Math.min(rectF2.left, rectF16.left);
                                RectF rectF17 = this.f11748k;
                                rectF17.right = Math.max(rectF2.right, rectF17.right);
                            } else {
                                RectF rectF18 = this.f11748k;
                                rectF18.left = rectF.left;
                                rectF18.right = rectF.right;
                            }
                            f11 = 2;
                            if (this.f11748k.height() < rectF.height() * f11) {
                                float fMax2 = Math.max(this.f11748k.height(), rectF.height()) / f11;
                                this.f11748k.top = rectF.centerY() - fMax2;
                                this.f11748k.bottom = rectF.centerY() + fMax2;
                            } else {
                                RectF rectF19 = this.f11748k;
                                rectF19.top = Math.min(rectF.top, rectF19.top);
                                RectF rectF20 = this.f11748k;
                                rectF20.bottom = Math.max(rectF.bottom, rectF20.bottom);
                            }
                            RectF rectF110 = this.f11748k;
                            AbstractC6405j.m14278f(rectF110, "<set-?>");
                            this.f11746i = rectF110;
                        } else {
                            it = arrayList6.iterator();
                            while (it.hasNext()) {
                                RectF rectF111 = new RectF(((OcrData.LineInfo) it.next()).getRect());
                                RectF rectF112 = this.f11748k;
                                rectF112.left = Math.min(rectF111.left, rectF112.left);
                                RectF rectF113 = this.f11748k;
                                rectF113.top = Math.min(rectF111.top, rectF113.top);
                                RectF rectF114 = this.f11748k;
                                rectF114.right = Math.max(rectF111.right, rectF114.right);
                                RectF rectF115 = this.f11748k;
                                rectF115.bottom = Math.max(rectF111.bottom, rectF115.bottom);
                            }
                        }
                    }
                    c0731e.invoke(event, this.f11748k);
                }
            }
        }
        RectF rectF21 = this.f11746i;
        ArrayList arrayList14 = this.f11747j;
        RectF rectF22 = this.f11748k;
        SelectedDataType selectedDataType2 = this.f11749l;
        List listM5917g4 = m5917g();
        ArrayList arrayList15 = new ArrayList();
        AbstractC7332o.m15757s0(listM5917g4, arrayList15);
        return new SelectionInfoData(rectF21, arrayList14, rectF22, selectedDataType2, null, arrayList15, 64);
    }
}
