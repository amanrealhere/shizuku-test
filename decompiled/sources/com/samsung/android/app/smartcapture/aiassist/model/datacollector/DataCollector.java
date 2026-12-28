package com.samsung.android.app.smartcapture.aiassist.model.datacollector;

import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.util.OcrConverterUtil;
import com.samsung.android.app.smartcapture.aiassist.util.RectSelectionUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.p064ia.support.C2740a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import p257k3.AbstractC6317a;
import p554xk.C12033a;
import p585yh.C12807a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/datacollector/DataCollector;", "", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DataCollector {

    /* JADX INFO: renamed from: d */
    public static final Companion f12077d = new Companion(0);

    /* JADX INFO: renamed from: e */
    public static DataCollector f12078e;

    /* JADX INFO: renamed from: a */
    public final ArrayList f12079a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final ArrayList f12080b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final LoggerBase f12081c;

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/datacollector/DataCollector$Companion;", "", "<init>", "()V", "Lcom/samsung/android/app/smartcapture/aiassist/model/datacollector/DataCollector;", "instance", "Lcom/samsung/android/app/smartcapture/aiassist/model/datacollector/DataCollector;", "", "TAG", "Ljava/lang/String;", "", "DEBUG_RESULTS", "Z", "", "THRESHOLD_BOUNDARY_IS_INTERSECTED_ON_TEXT", "I", "THRESHOLD_OBJECT_IS_INTERSECTED_ON_BOUNDARY", "THRESHOLD_NAVIGATION_BAR_OVERLAP", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    public DataCollector() {
        Logger.f13199a.getClass();
        this.f12081c = Logger.Companion.m6513b("DataCollector");
        f12078e = this;
    }

    /* JADX INFO: renamed from: a */
    public final void m5989a(ArrayList arrayList) {
        this.f12079a.addAll(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m5990b(Rect rect) {
        ArrayList<OnScreenEntity> arrayListM5991c = m5991c(rect);
        Rect rect2 = new Rect();
        for (OnScreenEntity onScreenEntity : arrayListM5991c) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListM5991c) {
                OnScreenEntity onScreenEntity2 = (OnScreenEntity) obj;
                boolean z9 = false;
                boolean z11 = onScreenEntity.hashCode() == onScreenEntity2.hashCode();
                boolean zIntersects = Rect.intersects(onScreenEntity.getF16738a(), onScreenEntity2.getF16738a());
                Rect f16738a = onScreenEntity.getF16738a();
                int iHeight = f16738a.height() * f16738a.width();
                Rect f16738a2 = onScreenEntity2.getF16738a();
                boolean z12 = iHeight >= f16738a2.height() * f16738a2.width();
                boolean zContains = rect.contains(onScreenEntity2.getF16738a());
                rect2.set(rect);
                if (rect2.intersect(onScreenEntity2.getF16738a())) {
                    int iHeight2 = rect2.height() * rect2.width() * 2;
                    Rect f16738a3 = onScreenEntity2.getF16738a();
                    if (iHeight2 >= f16738a3.height() * f16738a3.width()) {
                        z9 = true;
                    }
                }
                if (z11 || !zIntersects || z12 || zContains || z9) {
                    arrayList.add(obj);
                }
            }
            arrayListM5991c = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        AbstractC7332o.m15757s0(arrayListM5991c, arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m5991c(Rect intersectRect) {
        AbstractC6405j.m14278f(intersectRect, "intersectRect");
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f12079a) {
            if (((OnScreenEntity) obj).getF16738a().intersects(intersectRect.left, intersectRect.top, intersectRect.right, intersectRect.bottom)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final Pair m5992d(Rect rect) {
        Object next;
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f12079a) {
            if (obj instanceof TextEntity) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (Rect.intersects(((TextEntity) obj2).f16754a, rect)) {
                arrayList2.add(obj2);
            }
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                TextEntity textEntity = (TextEntity) next;
                int iHeight = textEntity.f16754a.height() * textEntity.f16754a.width();
                do {
                    Object next2 = it.next();
                    TextEntity textEntity2 = (TextEntity) next2;
                    int iHeight2 = textEntity2.f16754a.height() * textEntity2.f16754a.width();
                    if (iHeight < iHeight2) {
                        next = next2;
                        iHeight = iHeight2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        TextEntity textEntity3 = (TextEntity) next;
        if (textEntity3 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            StringBuilder sb2 = new StringBuilder();
            int i11 = 0;
            int i12 = 0;
            for (Object obj3 : textEntity3.f16756c.getLineList()) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                OcrData.LineInfo lineInfo = (OcrData.LineInfo) obj3;
                if (i11 > 0) {
                    sb2.append('\n');
                    i12++;
                }
                int i14 = 0;
                for (Object obj4 : lineInfo.getWordList()) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        AbstractC7333p.m15785o();
                        throw null;
                    }
                    OcrData.WordInfo wordInfo = (OcrData.WordInfo) obj4;
                    if (i14 > 0) {
                        sb2.append(' ');
                        i12++;
                    }
                    for (OcrData.CharInfo charInfo : wordInfo.getCharList()) {
                        linkedHashMap.put(Integer.valueOf(i12), charInfo);
                        sb2.append(charInfo.toString());
                        i12++;
                    }
                    i14 = i15;
                }
                i11 = i13;
            }
            int i16 = -1;
            int i17 = -1;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                if (rect.contains(((OcrData.CharInfo) entry.getValue()).getRect())) {
                    if (i16 == -1 || iIntValue < i16) {
                        i16 = iIntValue;
                    }
                    if (iIntValue > i17) {
                        i17 = iIntValue;
                    }
                }
            }
            if (i16 != -1) {
                String string = sb2.toString();
                AbstractC6405j.m14277e(string, "toString(...)");
                String strSubstring = string.substring(0, i16);
                AbstractC6405j.m14277e(strSubstring, "substring(...)");
                String strSubstring2 = string.substring(i17 + 1);
                AbstractC6405j.m14277e(strSubstring2, "substring(...)");
                return new Pair(strSubstring, strSubstring2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m5993e(KClass entityType) {
        AbstractC6405j.m14278f(entityType, "entityType");
        this.f12079a.removeIf(new C2740a(26, new C12807a(entityType, 0)));
    }

    /* JADX INFO: renamed from: f */
    public final void m5994f() {
        float fHeight;
        ArrayList<BoundaryEntity> arrayList = new ArrayList();
        ArrayList arrayList2 = this.f12079a;
        for (Object obj : arrayList2) {
            if (obj instanceof BoundaryEntity) {
                arrayList.add(obj);
            }
        }
        LoggerBase loggerBase = this.f12081c;
        loggerBase.m6514d(AbstractC8471a.m17545f(arrayList.size(), "Before boundary size = "), new Object[0]);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (BoundaryEntity boundaryEntity : arrayList) {
            if (!arrayList3.isEmpty()) {
                Iterator it = arrayList3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((BoundaryEntity) it.next()).f16660a.equals(boundaryEntity.f16660a)) {
                            arrayList4.add(boundaryEntity);
                            break;
                        }
                    }
                }
            }
            arrayList3.add(boundaryEntity);
        }
        loggerBase.m6514d(AbstractC8471a.m17545f(arrayList4.size(), "Duplicated boundary size = "), new Object[0]);
        arrayList2.removeAll(arrayList4);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (obj2 instanceof BoundaryEntity) {
                arrayList5.add(obj2);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (obj3 instanceof ClippedImageEntity) {
                arrayList6.add(obj3);
            }
        }
        ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(arrayList6);
        ArrayList arrayList7 = new ArrayList();
        for (Object obj4 : arrayListM15766x0) {
            ClippedImageEntity clippedImageEntity = (ClippedImageEntity) obj4;
            if (!arrayList5.isEmpty()) {
                Iterator it2 = arrayList5.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Rect rect = new Rect(((BoundaryEntity) it2.next()).f16660a);
                        Rect rect2 = clippedImageEntity.f16664a;
                        if (rect.intersect(rect2)) {
                            if (((rect.height() * rect.width()) * 100) / (rect2.height() * rect2.width()) > 90) {
                                break;
                            }
                        }
                    }
                }
            }
            arrayList7.add(obj4);
        }
        arrayList2.removeAll(AbstractC7332o.m15711A0(arrayList7));
        ArrayList<TextEntity> arrayList8 = new ArrayList();
        for (Object obj5 : arrayList2) {
            if (obj5 instanceof TextEntity) {
                arrayList8.add(obj5);
            }
        }
        ArrayList<OcrData.LineInfo> arrayList9 = new ArrayList();
        for (TextEntity textEntity : arrayList8) {
            OcrConverterUtil ocrConverterUtil = OcrConverterUtil.f12445a;
            OcrData ocrData = textEntity.f16755b;
            ocrConverterUtil.getClass();
            AbstractC7337t.m15788r(arrayList9, OcrConverterUtil.m6097b(ocrData));
        }
        ArrayList arrayList10 = new ArrayList();
        for (Object obj6 : arrayList2) {
            if (obj6 instanceof BoundaryEntity) {
                arrayList10.add(obj6);
            }
        }
        ArrayList<BoundaryEntity> arrayListM15766x1 = AbstractC7332o.m15766x0(arrayList10);
        ArrayList arrayList11 = new ArrayList();
        loggerBase.m6514d(AbstractC8471a.m17545f(arrayListM15766x1.size(), "boundary list size = "), new Object[0]);
        for (OcrData.LineInfo lineInfo : arrayList9) {
            for (BoundaryEntity boundaryEntity2 : arrayListM15766x1) {
                Rect rect3 = new Rect(lineInfo.getRect());
                Rect rect4 = boundaryEntity2.f16660a;
                Rect rect5 = new Rect(rect4);
                Rect rect6 = new Rect(rect4);
                if (rect6.intersect(rect3)) {
                    rect6.sort();
                    if (((rect6.height() * rect6.width()) * 100) / (rect5.height() * rect5.width()) > 75) {
                        loggerBase.m6514d(AbstractC6317a.m14164h(rect4, "store boundary to remove = "), new Object[0]);
                        arrayList11.add(boundaryEntity2);
                    }
                }
            }
            arrayListM15766x1.removeAll(arrayList11);
        }
        arrayList2.removeAll(AbstractC7332o.m15711A0(arrayList11));
        ArrayList<BoundaryEntity> arrayList12 = new ArrayList();
        for (Object obj7 : arrayList2) {
            if (obj7 instanceof BoundaryEntity) {
                arrayList12.add(obj7);
            }
        }
        loggerBase.m6514d(AbstractC8471a.m17545f(arrayList12.size(), "IOU case - Before boundary size = "), new Object[0]);
        ArrayList<OnScreenEntity> arrayList13 = new ArrayList();
        for (Object obj8 : arrayList2) {
            if (!(((OnScreenEntity) obj8) instanceof BoundaryEntity)) {
                arrayList13.add(obj8);
            }
        }
        ArrayList arrayList14 = new ArrayList();
        for (BoundaryEntity source : arrayList12) {
            if (!arrayList13.isEmpty()) {
                for (OnScreenEntity target : arrayList13) {
                    RectSelectionUtils.f12450a.getClass();
                    LoggerBase loggerBase2 = RectSelectionUtils.f12451b;
                    AbstractC6405j.m14278f(source, "source");
                    Rect rect7 = source.f16660a;
                    AbstractC6405j.m14278f(target, "target");
                    if (!(target instanceof BoundaryEntity)) {
                        Rect f16738a = target.getF16738a();
                        RectF rectF = new RectF(rect7);
                        RectF rectF2 = new RectF(f16738a);
                        RectF rectF3 = new RectF(rectF);
                        if (rectF3.intersect(rectF2)) {
                            float fHeight2 = rectF3.height() * rectF3.width();
                            fHeight = fHeight2 / (((rectF2.height() * rectF2.width()) + (rectF.height() * rectF.width())) - fHeight2);
                        } else {
                            fHeight = 0.0f;
                        }
                        if (fHeight >= 0.9d) {
                            loggerBase2.m6514d("source " + rect7 + " is intersected as target " + target.getF16738a(), new Object[0]);
                            arrayList14.add(source);
                            break;
                        }
                    } else {
                        loggerBase2.m6514d("Cannot compare both Boundary type data", new Object[0]);
                    }
                }
            }
        }
        loggerBase.m6514d(AbstractC8471a.m17545f(arrayList14.size(), "IOU case - intersected boundary size = "), new Object[0]);
        arrayList2.removeAll(arrayList14);
        arrayList2.removeIf(new C2740a(27, new C12033a(9)));
        ScreenBoundaryInfo.f11993o.getClass();
        ScreenBoundaryInfo screenBoundaryInfo = ScreenBoundaryInfo.f11996r;
        if (screenBoundaryInfo == null) {
            loggerBase.mo6509a("ScreenBoundaryInfo instance is null, skip removeOverlappedWithNavigationBar", new Object[0]);
            return;
        }
        Insets insetsM5973c = screenBoundaryInfo.m5973c();
        if (insetsM5973c.bottom <= 0) {
            loggerBase.m6514d("No navigation bar detected, skip removeOverlappedWithNavigationBar", new Object[0]);
            return;
        }
        Point pointM5977g = screenBoundaryInfo.m5977g();
        int i11 = pointM5977g.y;
        Rect rect8 = new Rect(0, i11 - insetsM5973c.bottom, pointM5977g.x, i11);
        ArrayList arrayList15 = new ArrayList();
        for (Object obj9 : arrayList2) {
            Rect f16738a2 = ((OnScreenEntity) obj9).getF16738a();
            Rect rect9 = new Rect(f16738a2);
            if (rect9.intersect(rect8)) {
                int iHeight = f16738a2.height() * f16738a2.width();
                if (iHeight > 0) {
                    if (((rect9.height() * rect9.width()) * 100) / iHeight >= 50) {
                        arrayList15.add(obj9);
                    }
                }
            }
        }
        loggerBase.m6514d(AbstractC8471a.m17545f(arrayList15.size(), "Navigation bar overlap - remove size = "), new Object[0]);
        arrayList2.removeAll(AbstractC7332o.m15711A0(arrayList15));
    }
}
