package com.samsung.android.app.smartcapture.aiassist.controller.selectiontype;

import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import aq.C0731e;
import com.samsung.android.app.smartcapture.aiassist.SelectionInfoData;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectUtils;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataTypeUtils;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtilsKt;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.p064ia.support.C2740a;
import dj.C3999c;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7336s;
import p257k3.AbstractC6317a;
import p395qg.C8576e;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11726g0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/NextObjectSelectionTypeFactory;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/BaseSelectionTypeFactory;", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class NextObjectSelectionTypeFactory extends BaseSelectionTypeFactory {

    /* JADX INFO: renamed from: o */
    public static final float f11753o;

    /* JADX INFO: renamed from: p */
    public static final float f11754p;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/NextObjectSelectionTypeFactory$Companion;", "", "<init>", "()V", "TAP_BASE_WIDTH", "", "TAP_BASE_HEIGHT", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f11753o = DimensionUtilsKt.m6136a(100.0f);
        f11754p = DimensionUtilsKt.m6136a(120.0f);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:128:0x030a  */
    /* JADX WARN: Code duplicated, block: B:130:0x030d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0315  */
    /* JADX WARN: Code duplicated, block: B:134:0x0331  */
    /* JADX WARN: Code duplicated, block: B:135:0x033b  */
    /* JADX WARN: Code duplicated, block: B:137:0x038c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x038e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0398  */
    /* JADX WARN: Code duplicated, block: B:147:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:148:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:154:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:160:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:162:0x043e  */
    /* JADX WARN: Code duplicated, block: B:169:0x049f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:170:0x04a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:173:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:175:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:177:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:181:0x0511  */
    /* JADX WARN: Code duplicated, block: B:185:0x0522  */
    /* JADX WARN: Code duplicated, block: B:191:0x0545  */
    /* JADX WARN: Code duplicated, block: B:196:0x0565  */
    /* JADX WARN: Code duplicated, block: B:236:0x053f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x053d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:? A[LOOP:10: B:183:0x051c->B:238:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x03bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x025e  */
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.BaseSelectionTypeFactory
    /* JADX INFO: renamed from: f */
    public final SelectionInfoData mo5916f(MotionEvent event, C0731e c0731e) {
        Rect rect;
        RectF rectF;
        SelectionInfoData selectionInfoData;
        OnScreenEntity onScreenEntity;
        RectF rectFM5893b;
        Iterator it;
        Object obj;
        OnScreenEntity onScreenEntity2;
        Object next;
        Rect f16738a;
        Rect rect2;
        boolean z9;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        Iterator it2;
        Object next2;
        OnScreenEntity onScreenEntity3;
        boolean z15;
        OnScreenEntity onScreenEntity4;
        OnScreenEntity onScreenEntity5;
        RectF rectF2;
        RectF rectF3;
        AbstractC6405j.m14278f(event, "event");
        ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(m5914d());
        ArrayList arrayListM5914d = m5914d();
        ArrayList<NamedTextEntity> arrayList = new ArrayList();
        for (Object obj2 : arrayListM5914d) {
            if (obj2 instanceof NamedTextEntity) {
                arrayList.add(obj2);
            }
        }
        for (NamedTextEntity namedTextEntity : arrayList) {
            ArrayList arrayListM5914d2 = m5914d();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : arrayListM5914d2) {
                if (obj3 instanceof TextEntity) {
                    arrayList2.add(obj3);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : arrayList2) {
                if (AbstractC6405j.m14274b(namedTextEntity.f16697c.getText(), ((TextEntity) obj4).f16756c.toString())) {
                    arrayList3.add(obj4);
                }
            }
            if (arrayList3.isEmpty()) {
                Iterator it3 = BaseSelectionTypeFactory.m5912b(namedTextEntity.f16695a, m5914d()).iterator();
                while (it3.hasNext()) {
                    arrayListM15766x0.add((TextEntity) it3.next());
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        AbstractC7332o.m15757s0(arrayListM15766x0, arrayList4);
        ArrayList arrayListM15766x1 = AbstractC7332o.m15766x0(arrayList4);
        if (arrayListM15766x1.size() > 1) {
            AbstractC7336s.m15787q(arrayListM15766x1, new C2292x76d8cd9e());
        }
        Rune.f13043a.getClass();
        if (Rune.m6393l()) {
            arrayListM15766x1.removeIf(new C2740a(18, new C8576e(25)));
        }
        arrayListM15766x1.removeIf(new C2740a(19, new C3999c(3, arrayListM15766x1)));
        Rect rectM19436b = AbstractC10177l0.m19436b(new RectF(m5915e().m5975e(), m5915e().m5980j(), m5915e().m5976f(), m5915e().m5971a()));
        CropBoundaryHolder cropBoundaryHolder = this.f11743f;
        if (cropBoundaryHolder == null) {
            AbstractC6405j.m14283k("cropBoundaryHolder");
            throw null;
        }
        RectF rectF4 = cropBoundaryHolder.f11653b;
        boolean z16 = false;
        int i11 = 0;
        int i12 = 0;
        for (Object obj5 : arrayListM15766x1) {
            int i13 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            OnScreenEntity onScreenEntity6 = (OnScreenEntity) obj5;
            Rect f16738a2 = onScreenEntity6.getF16738a();
            f16738a2.intersect(rectM19436b);
            if ((onScreenEntity6 instanceof TextEntity) || (onScreenEntity6 instanceof NamedTextEntity)) {
                rectF3 = new RectF(f16738a2);
            } else {
                CropBoundaryRectUtils cropBoundaryRectUtils = CropBoundaryRectUtils.f11660a;
                RectF rectF5 = new RectF(f16738a2);
                ScreenBoundaryInfo screenBoundaryInfoM5915e = m5915e();
                cropBoundaryRectUtils.getClass();
                rectF3 = CropBoundaryRectUtils.m5893b(rectF5, screenBoundaryInfoM5915e);
            }
            if (rectF3.equals(rectF4)) {
                z16 = true;
                i12 = i11;
            }
            i11 = i13;
        }
        int size = arrayListM15766x1.size();
        LoggerBase loggerBase = this.f11745h;
        loggerBase.mo6511c("object = " + z16 + " , data = " + size, new Object[0]);
        Iterator it4 = arrayListM15766x1.iterator();
        while (it4.hasNext()) {
            loggerBase.m6514d(AbstractC6317a.m14164h(((OnScreenEntity) it4.next()).getF16738a(), "sortedIntersectDataList rect = "), new Object[0]);
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj6 : arrayListM15766x1) {
            if (obj6 instanceof TextEntity) {
                arrayList5.add(obj6);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj7 : arrayList5) {
            if (((TextEntity) obj7).f16754a.contains((int) event.getX(), (int) event.getY())) {
                arrayList6.add(obj7);
            }
        }
        Pair pairM5911a = BaseSelectionTypeFactory.m5911a(arrayList6, event);
        Rect rect3 = pairM5911a != null ? (Rect) pairM5911a.f28131a : null;
        if (rect3 != null) {
            if (arrayListM15766x1.isEmpty()) {
                z9 = true;
                break;
            }
            Iterator it5 = arrayListM15766x1.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z9 = true;
                    break;
                }
                OnScreenEntity onScreenEntity7 = (OnScreenEntity) it5.next();
                if (!(onScreenEntity7 instanceof TextEntity) && !(onScreenEntity7 instanceof NamedTextEntity)) {
                    z9 = false;
                    break;
                }
            }
            boolean zEquals = new RectF(rect3).equals(rectF4);
            if (zEquals && arrayListM15766x1.size() == 1) {
                OnScreenEntity onScreenEntity8 = (OnScreenEntity) AbstractC7332o.m15720H(arrayListM15766x1);
                if ((onScreenEntity8 instanceof TextEntity) && AbstractC6405j.m14274b(((TextEntity) onScreenEntity8).f16754a, rect3)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            float fHeight = rectF4.height() * rectF4.width();
            int iWidth = rect3.width() * rect3.height();
            if (iWidth > fHeight) {
                ArrayList arrayList7 = new ArrayList();
                for (Object obj8 : arrayListM15766x1) {
                    Rect rect4 = rectM19436b;
                    OnScreenEntity onScreenEntity9 = (OnScreenEntity) obj8;
                    RectF rectF6 = rectF4;
                    if (fHeight < onScreenEntity9.getF16738a().height() * onScreenEntity9.getF16738a().width()) {
                        arrayList7.add(obj8);
                    }
                    rectM19436b = rect4;
                    rectF4 = rectF6;
                }
                rect = rectM19436b;
                rectF = rectF4;
                OnScreenEntity onScreenEntity10 = (OnScreenEntity) AbstractC7332o.m15722J(arrayList7);
                if (onScreenEntity10 != null) {
                    z12 = onScreenEntity10.getF16738a().height() * onScreenEntity10.getF16738a().width() > iWidth;
                }
                if (i12 != arrayListM15766x1.size() - 1 && z9 && AbstractC10177l0.m19436b(rectF).equals(((OnScreenEntity) arrayListM15766x1.get(i12)).getF16738a())) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (zEquals || arrayListM15766x1.isEmpty() || z11) {
                    z14 = false;
                } else {
                    z14 = true;
                }
                if (z13) {
                    onScreenEntity5 = (OnScreenEntity) AbstractC7332o.m15722J(arrayListM15766x1);
                    if (onScreenEntity5 != null) {
                        rectF2 = new RectF(rect3);
                    } else if (onScreenEntity5.getF16738a().height() * onScreenEntity5.getF16738a().width() < rect3.width() * rect3.height()) {
                        rectF2 = new RectF(onScreenEntity5.getF16738a());
                    } else {
                        rectF2 = new RectF(rect3);
                    }
                    this.f11746i = rectF2;
                    this.f11748k = rectF2;
                    SelectedDataTypeUtils.f12085a.getClass();
                    m5918h(SelectedDataTypeUtils.m6000b());
                    c0731e.invoke(event, this.f11748k);
                    DataCollector dataCollectorM5913c = m5913c();
                    RectF rectF7 = this.f11746i;
                    Rect rect5 = new Rect();
                    rectF7.roundOut(rect5);
                    ArrayList arrayListM5991c = dataCollectorM5913c.m5991c(rect5);
                    ArrayList arrayList8 = new ArrayList();
                    AbstractC7332o.m15757s0(arrayListM5991c, arrayList8);
                    this.f11747j = arrayList8;
                    selectionInfoData = new SelectionInfoData(this.f11746i, arrayList8, this.f11748k, this.f11749l, null, null, 192);
                } else if (z14) {
                    it2 = arrayListM15766x1.iterator();
                    do {
                        if (it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                        onScreenEntity4 = (OnScreenEntity) next2;
                    } while (onScreenEntity4.getF16738a().height() * onScreenEntity4.getF16738a().width() < rect3.height() * rect3.width());
                    onScreenEntity3 = (OnScreenEntity) next2;
                    if (onScreenEntity3 == null) {
                        this.f11746i = new RectF(rect3);
                    } else {
                        this.f11746i = new RectF(onScreenEntity3.getF16738a());
                    }
                    RectF rectF8 = this.f11746i;
                    AbstractC6405j.m14278f(rectF8, "<set-?>");
                    this.f11748k = rectF8;
                    if ((onScreenEntity3 instanceof MultimodalEntity) || ((MultimodalEntity) onScreenEntity3).f16688c != Classification.MEDIA) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    if ((onScreenEntity3 instanceof TextEntity) || (onScreenEntity3 instanceof NamedTextEntity) || z15) {
                        SelectedDataTypeUtils.f12085a.getClass();
                        m5918h(SelectedDataTypeUtils.m6000b());
                        c0731e.invoke(event, this.f11748k);
                    }
                    DataCollector dataCollectorM5913c2 = m5913c();
                    RectF rectF9 = this.f11746i;
                    Rect rect6 = new Rect();
                    rectF9.roundOut(rect6);
                    ArrayList arrayListM5991c2 = dataCollectorM5913c2.m5991c(rect6);
                    ArrayList arrayList9 = new ArrayList();
                    AbstractC7332o.m15757s0(arrayListM5991c2, arrayList9);
                    this.f11747j = arrayList9;
                    selectionInfoData = new SelectionInfoData(this.f11746i, arrayList9, this.f11748k, this.f11749l, null, null, 192);
                } else if (!z11 || z12) {
                    RectF rectF10 = new RectF(rect3);
                    this.f11746i = rectF10;
                    this.f11748k = rectF10;
                    SelectedDataTypeUtils.f12085a.getClass();
                    m5918h(SelectedDataTypeUtils.m6000b());
                    c0731e.invoke(event, this.f11748k);
                    DataCollector dataCollectorM5913c3 = m5913c();
                    RectF rectF11 = this.f11746i;
                    Rect rect7 = new Rect();
                    rectF11.roundOut(rect7);
                    ArrayList arrayListM5991c3 = dataCollectorM5913c3.m5991c(rect7);
                    ArrayList arrayList10 = new ArrayList();
                    AbstractC7332o.m15757s0(arrayListM5991c3, arrayList10);
                    this.f11747j = arrayList10;
                    selectionInfoData = new SelectionInfoData(this.f11746i, arrayList10, this.f11748k, this.f11749l, null, null, 192);
                }
                if (selectionInfoData != null) {
                    return selectionInfoData;
                }
                if (!z16) {
                    loggerBase.mo6511c("there is no previous object with current rect. so, select new object", new Object[0]);
                    return m5921j(arrayListM15766x1, rect, event, rectF, c0731e, false);
                }
                if (i12 == arrayListM15766x1.size() - 1) {
                    loggerBase.mo6511c("target index is latest. so, select empty rect.", new Object[0]);
                    return m5921j(arrayListM15766x1, rect, event, rectF, c0731e, true);
                }
                loggerBase.mo6511c("select next object", new Object[0]);
                onScreenEntity = (OnScreenEntity) arrayListM15766x1.get(i12 + 1);
                this.f11746i = new RectF(onScreenEntity.getF16738a());
                DataCollector dataCollectorM5913c4 = m5913c();
                RectF intersectRect = this.f11746i;
                AbstractC6405j.m14278f(intersectRect, "intersectRect");
                Rect rect8 = new Rect();
                intersectRect.roundOut(rect8);
                ArrayList arrayListM5991c4 = dataCollectorM5913c4.m5991c(rect8);
                ArrayList arrayList11 = new ArrayList();
                AbstractC7332o.m15757s0(arrayListM5991c4, arrayList11);
                this.f11747j = arrayList11;
                if (!(onScreenEntity instanceof NamedTextEntity) || (onScreenEntity instanceof TextEntity)) {
                    rectFM5893b = this.f11746i;
                } else {
                    CropBoundaryRectUtils cropBoundaryRectUtils2 = CropBoundaryRectUtils.f11660a;
                    RectF rectF12 = this.f11746i;
                    ScreenBoundaryInfo screenBoundaryInfoM5915e2 = m5915e();
                    cropBoundaryRectUtils2.getClass();
                    rectFM5893b = CropBoundaryRectUtils.m5893b(rectF12, screenBoundaryInfoM5915e2);
                }
                AbstractC6405j.m14278f(rectFM5893b, "<set-?>");
                this.f11748k = rectFM5893b;
                it = arrayListM15766x1.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    next = it.next();
                    f16738a = ((OnScreenEntity) next).getF16738a();
                    RectF rectF13 = this.f11746i;
                    rect2 = new Rect();
                    rectF13.roundOut(rect2);
                    if (AbstractC6405j.m14274b(f16738a, rect2)) {
                        obj = next;
                        break;
                    }
                }
                onScreenEntity2 = (OnScreenEntity) obj;
                if (onScreenEntity2 != null && (onScreenEntity2 instanceof TextEntity)) {
                    c0731e.invoke(event, this.f11748k);
                }
                RectF rectF14 = this.f11748k;
                AbstractC6405j.m14278f(rectF14, "<set-?>");
                this.f11746i = rectF14;
                return new SelectionInfoData(rectF14, this.f11747j, this.f11748k, this.f11749l, null, null, 192);
            }
            rect = rectM19436b;
            rectF = rectF4;
            if (i12 != arrayListM15766x1.size() - 1) {
                z13 = false;
            } else {
                z13 = false;
            }
            if (zEquals) {
                z14 = false;
            } else {
                z14 = false;
            }
            if (z13) {
                onScreenEntity5 = (OnScreenEntity) AbstractC7332o.m15722J(arrayListM15766x1);
                if (onScreenEntity5 != null) {
                    rectF2 = new RectF(rect3);
                } else if (onScreenEntity5.getF16738a().height() * onScreenEntity5.getF16738a().width() < rect3.width() * rect3.height()) {
                    rectF2 = new RectF(onScreenEntity5.getF16738a());
                } else {
                    rectF2 = new RectF(rect3);
                }
                this.f11746i = rectF2;
                this.f11748k = rectF2;
                SelectedDataTypeUtils.f12085a.getClass();
                m5918h(SelectedDataTypeUtils.m6000b());
                c0731e.invoke(event, this.f11748k);
                DataCollector dataCollectorM5913c5 = m5913c();
                RectF rectF15 = this.f11746i;
                Rect rect9 = new Rect();
                rectF15.roundOut(rect9);
                ArrayList arrayListM5991c5 = dataCollectorM5913c5.m5991c(rect9);
                ArrayList arrayList12 = new ArrayList();
                AbstractC7332o.m15757s0(arrayListM5991c5, arrayList12);
                this.f11747j = arrayList12;
                selectionInfoData = new SelectionInfoData(this.f11746i, arrayList12, this.f11748k, this.f11749l, null, null, 192);
            } else if (z14) {
                it2 = arrayListM15766x1.iterator();
                do {
                    if (it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    onScreenEntity4 = (OnScreenEntity) next2;
                } while (onScreenEntity4.getF16738a().height() * onScreenEntity4.getF16738a().width() < rect3.height() * rect3.width());
                onScreenEntity3 = (OnScreenEntity) next2;
                if (onScreenEntity3 == null) {
                    this.f11746i = new RectF(rect3);
                } else {
                    this.f11746i = new RectF(onScreenEntity3.getF16738a());
                }
                RectF rectF16 = this.f11746i;
                AbstractC6405j.m14278f(rectF16, "<set-?>");
                this.f11748k = rectF16;
                if (onScreenEntity3 instanceof MultimodalEntity) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                if (onScreenEntity3 instanceof TextEntity) {
                    SelectedDataTypeUtils.f12085a.getClass();
                    m5918h(SelectedDataTypeUtils.m6000b());
                    c0731e.invoke(event, this.f11748k);
                } else {
                    SelectedDataTypeUtils.f12085a.getClass();
                    m5918h(SelectedDataTypeUtils.m6000b());
                    c0731e.invoke(event, this.f11748k);
                }
                DataCollector dataCollectorM5913c6 = m5913c();
                RectF rectF17 = this.f11746i;
                Rect rect10 = new Rect();
                rectF17.roundOut(rect10);
                ArrayList arrayListM5991c6 = dataCollectorM5913c6.m5991c(rect10);
                ArrayList arrayList13 = new ArrayList();
                AbstractC7332o.m15757s0(arrayListM5991c6, arrayList13);
                this.f11747j = arrayList13;
                selectionInfoData = new SelectionInfoData(this.f11746i, arrayList13, this.f11748k, this.f11749l, null, null, 192);
            } else {
                if (!z11) {
                }
                RectF rectF18 = new RectF(rect3);
                this.f11746i = rectF18;
                this.f11748k = rectF18;
                SelectedDataTypeUtils.f12085a.getClass();
                m5918h(SelectedDataTypeUtils.m6000b());
                c0731e.invoke(event, this.f11748k);
                DataCollector dataCollectorM5913c7 = m5913c();
                RectF rectF19 = this.f11746i;
                Rect rect11 = new Rect();
                rectF19.roundOut(rect11);
                ArrayList arrayListM5991c7 = dataCollectorM5913c7.m5991c(rect11);
                ArrayList arrayList14 = new ArrayList();
                AbstractC7332o.m15757s0(arrayListM5991c7, arrayList14);
                this.f11747j = arrayList14;
                selectionInfoData = new SelectionInfoData(this.f11746i, arrayList14, this.f11748k, this.f11749l, null, null, 192);
            }
            if (selectionInfoData != null) {
                return selectionInfoData;
            }
            if (!z16) {
                loggerBase.mo6511c("there is no previous object with current rect. so, select new object", new Object[0]);
                return m5921j(arrayListM15766x1, rect, event, rectF, c0731e, false);
            }
            if (i12 == arrayListM15766x1.size() - 1) {
                loggerBase.mo6511c("target index is latest. so, select empty rect.", new Object[0]);
                return m5921j(arrayListM15766x1, rect, event, rectF, c0731e, true);
            }
            loggerBase.mo6511c("select next object", new Object[0]);
            onScreenEntity = (OnScreenEntity) arrayListM15766x1.get(i12 + 1);
            this.f11746i = new RectF(onScreenEntity.getF16738a());
            DataCollector dataCollectorM5913c8 = m5913c();
            RectF intersectRect2 = this.f11746i;
            AbstractC6405j.m14278f(intersectRect2, "intersectRect");
            Rect rect12 = new Rect();
            intersectRect2.roundOut(rect12);
            ArrayList arrayListM5991c8 = dataCollectorM5913c8.m5991c(rect12);
            ArrayList arrayList15 = new ArrayList();
            AbstractC7332o.m15757s0(arrayListM5991c8, arrayList15);
            this.f11747j = arrayList15;
            if (onScreenEntity instanceof NamedTextEntity) {
                rectFM5893b = this.f11746i;
            } else {
                rectFM5893b = this.f11746i;
            }
            AbstractC6405j.m14278f(rectFM5893b, "<set-?>");
            this.f11748k = rectFM5893b;
            it = arrayListM15766x1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                next = it.next();
                f16738a = ((OnScreenEntity) next).getF16738a();
                RectF rectF110 = this.f11746i;
                rect2 = new Rect();
                rectF110.roundOut(rect2);
                if (AbstractC6405j.m14274b(f16738a, rect2)) {
                    obj = next;
                    break;
                }
            }
            onScreenEntity2 = (OnScreenEntity) obj;
            if (onScreenEntity2 != null) {
                c0731e.invoke(event, this.f11748k);
            }
            RectF rectF111 = this.f11748k;
            AbstractC6405j.m14278f(rectF111, "<set-?>");
            this.f11746i = rectF111;
            return new SelectionInfoData(rectF111, this.f11747j, this.f11748k, this.f11749l, null, null, 192);
        }
        rect = rectM19436b;
        rectF = rectF4;
        selectionInfoData = null;
        if (selectionInfoData != null) {
            return selectionInfoData;
        }
        if (!z16) {
            loggerBase.mo6511c("there is no previous object with current rect. so, select new object", new Object[0]);
            return m5921j(arrayListM15766x1, rect, event, rectF, c0731e, false);
        }
        if (i12 == arrayListM15766x1.size() - 1) {
            loggerBase.mo6511c("target index is latest. so, select empty rect.", new Object[0]);
            return m5921j(arrayListM15766x1, rect, event, rectF, c0731e, true);
        }
        loggerBase.mo6511c("select next object", new Object[0]);
        onScreenEntity = (OnScreenEntity) arrayListM15766x1.get(i12 + 1);
        this.f11746i = new RectF(onScreenEntity.getF16738a());
        DataCollector dataCollectorM5913c9 = m5913c();
        RectF intersectRect3 = this.f11746i;
        AbstractC6405j.m14278f(intersectRect3, "intersectRect");
        Rect rect13 = new Rect();
        intersectRect3.roundOut(rect13);
        ArrayList arrayListM5991c9 = dataCollectorM5913c9.m5991c(rect13);
        ArrayList arrayList16 = new ArrayList();
        AbstractC7332o.m15757s0(arrayListM5991c9, arrayList16);
        this.f11747j = arrayList16;
        if (onScreenEntity instanceof NamedTextEntity) {
            rectFM5893b = this.f11746i;
        } else {
            rectFM5893b = this.f11746i;
        }
        AbstractC6405j.m14278f(rectFM5893b, "<set-?>");
        this.f11748k = rectFM5893b;
        it = arrayListM15766x1.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            next = it.next();
            f16738a = ((OnScreenEntity) next).getF16738a();
            RectF rectF112 = this.f11746i;
            rect2 = new Rect();
            rectF112.roundOut(rect2);
            if (AbstractC6405j.m14274b(f16738a, rect2)) {
                obj = next;
                break;
            }
        }
        onScreenEntity2 = (OnScreenEntity) obj;
        if (onScreenEntity2 != null) {
            c0731e.invoke(event, this.f11748k);
        }
        RectF rectF113 = this.f11748k;
        AbstractC6405j.m14278f(rectF113, "<set-?>");
        this.f11746i = rectF113;
        return new SelectionInfoData(rectF113, this.f11747j, this.f11748k, this.f11749l, null, null, 192);
    }

    /* JADX INFO: renamed from: i */
    public final SelectionInfoData m5920i(SelectionMethod selectionMode, MotionEvent event, C0731e c0731e) {
        AbstractC6405j.m14278f(selectionMode, "selectionMode");
        AbstractC6405j.m14278f(event, "event");
        BaseSelectionTypeFactory.f11737n.getClass();
        BaseSelectionTypeFactory baseSelectionTypeFactoryM5919a = BaseSelectionTypeFactory.Companion.m5919a(selectionMode);
        baseSelectionTypeFactoryM5919a.f11738a = m5914d();
        CropBoundaryHolder cropBoundaryHolder = this.f11743f;
        if (cropBoundaryHolder == null) {
            AbstractC6405j.m14283k("cropBoundaryHolder");
            throw null;
        }
        baseSelectionTypeFactoryM5919a.f11743f = cropBoundaryHolder;
        baseSelectionTypeFactoryM5919a.f11744g = selectionMode;
        RectF rectF = this.f11742e;
        if (rectF == null) {
            AbstractC6405j.m14283k("drawSelectedRect");
            throw null;
        }
        baseSelectionTypeFactoryM5919a.f11742e = rectF;
        baseSelectionTypeFactoryM5919a.f11741d = m5913c();
        baseSelectionTypeFactoryM5919a.f11740c = m5917g();
        baseSelectionTypeFactoryM5919a.f11739b = m5915e();
        return baseSelectionTypeFactoryM5919a.mo5916f(event, c0731e);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00ca A[PHI: r16
      0x00ca: PHI (r16v1 java.util.Iterator) = (r16v0 java.util.Iterator), (r16v3 java.util.Iterator), (r16v3 java.util.Iterator) binds: [B:22:0x00c8, B:17:0x00a7, B:18:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: j */
    public final SelectionInfoData m5921j(ArrayList arrayList, Rect rect, MotionEvent motionEvent, RectF rectF, C0731e c0731e, boolean z9) {
        LoggerBase loggerBase;
        Iterator it;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            loggerBase = this.f11745h;
            if (!zHasNext) {
                break;
            }
            Object next = it2.next();
            OnScreenEntity onScreenEntity = (OnScreenEntity) next;
            Rect rect2 = new Rect(onScreenEntity.getF16738a());
            rect2.intersect(rect);
            Rect f16738a = onScreenEntity.getF16738a();
            Point point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            boolean zContains = f16738a.contains(point.x, point.y);
            Rect rect3 = new Rect();
            rectF.roundOut(rect3);
            boolean zEquals = rect2.equals(rect3);
            boolean z11 = !zEquals;
            if (z9) {
                boolean z12 = onScreenEntity instanceof TextEntity;
                it = it2;
                boolean z13 = ((float) rect2.width()) < f11753o || ((float) rect2.height()) < f11754p;
                loggerBase.mo6511c("isTouched = " + zContains + " isDifferentRegion = " + z11 + ", isText = " + z12 + ", isSmallClipData = " + z13, new Object[0]);
                if (zContains && !zEquals && (z12 || z13)) {
                    arrayList2.add(next);
                }
            } else {
                it = it2;
                loggerBase.mo6511c("isTouched = " + zContains + " isDifferentRegion = " + z11, new Object[0]);
                if (zContains && !zEquals) {
                    arrayList2.add(next);
                }
            }
            it2 = it;
        }
        List listM15754p0 = AbstractC7332o.m15754p0(arrayList2, new Comparator() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.NextObjectSelectionTypeFactory$selectionInfoData$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                OnScreenEntity onScreenEntity2 = (OnScreenEntity) obj;
                OnScreenEntity onScreenEntity3 = (OnScreenEntity) obj2;
                return AbstractC11726g0.m21021b(Integer.valueOf(onScreenEntity2.getF16738a().height() * onScreenEntity2.getF16738a().width()), Integer.valueOf(onScreenEntity3.getF16738a().height() * onScreenEntity3.getF16738a().width()));
            }
        });
        loggerBase.mo6511c(AbstractC8471a.m17545f(listM15754p0.size(), "filteredDataList.size = "), new Object[0]);
        Iterator it3 = listM15754p0.iterator();
        while (it3.hasNext()) {
            loggerBase.m6514d(AbstractC6317a.m14164h(((OnScreenEntity) it3.next()).getF16738a(), "filteredList rect = "), new Object[0]);
        }
        if (((OnScreenEntity) AbstractC7332o.m15722J(listM15754p0)) != null) {
            loggerBase.mo6511c("there are least one objects in touch point", new Object[0]);
            return m5920i(SelectionMethod.SELECTION_METHOD_TAP_OBJECT, motionEvent, c0731e);
        }
        loggerBase.mo6511c("there is no object in touch point", new Object[0]);
        return m5920i(SelectionMethod.SELECTION_METHOD_TAP_EMPTY_AREA, motionEvent, c0731e);
    }
}
