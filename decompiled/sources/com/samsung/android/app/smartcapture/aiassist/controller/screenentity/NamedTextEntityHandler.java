package com.samsung.android.app.smartcapture.aiassist.controller.screenentity;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.reflect.KClass;
import mu.AbstractC7332o;
import p526wg.C11449a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/NamedTextEntityHandler;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/ScreenEntityProcessable;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class NamedTextEntityHandler implements ScreenEntityProcessable {

    /* JADX INFO: renamed from: a */
    public final DataCollector f11549a;

    /* JADX INFO: renamed from: b */
    public final ScreenAiFeature f11550b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f11551c;

    /* JADX INFO: renamed from: d */
    public AiSelectMainLayoutBinding f11552d;

    /* JADX INFO: renamed from: e */
    public C11449a f11553e;

    public NamedTextEntityHandler(DataCollector dataCollector) {
        AbstractC6405j.m14278f(dataCollector, "dataCollector");
        this.f11549a = dataCollector;
        this.f11550b = ScreenAiFeature.NAMED_TEXT_EXTRACTION;
        Logger.f13199a.getClass();
        this.f11551c = Logger.Companion.m6513b("NamedTextEntityHandler");
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ScreenAiFeature getF11575b() {
        return this.f11550b;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessable
    /* JADX INFO: renamed from: b */
    public final void mo5877b(List list) {
        AbstractC6405j.m14278f(list, "list");
        if (this.f11552d == null || this.f11553e == null) {
            this.f11551c.mo6510b("NamedTextEntityHandler is not initialized", new Object[0]);
            return;
        }
        ArrayList<NamedTextEntity> arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof NamedTextEntity) {
                arrayList.add(obj);
            }
        }
        KClass kClassMo14287b = AbstractC6416u.f28156a.mo14287b(NamedTextEntity.class);
        DataCollector dataCollector = this.f11549a;
        dataCollector.m5993e(kClassMo14287b);
        for (NamedTextEntity namedTextEntity : arrayList) {
            Rect rect = namedTextEntity.f16695a;
            EntityData.EntityInfo entityInfo = namedTextEntity.f16697c;
            ArrayList arrayListM5990b = dataCollector.m5990b(rect);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayListM5990b) {
                if (obj2 instanceof TextEntity) {
                    arrayList2.add(obj2);
                }
            }
            TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList2);
            if (textEntity != null && !AbstractC6405j.m14274b(entityInfo.getType(), "instagram_id")) {
                for (OcrData.LineInfo lineInfo : textEntity.f16756c.getLineList()) {
                    Iterator<T> it = lineInfo.getWordList().iterator();
                    while (it.hasNext()) {
                        for (OcrData.CharInfo charInfo : ((OcrData.WordInfo) it.next()).getCharList()) {
                            if (Rect.intersects(rect, charInfo.getRect())) {
                                rect.union(charInfo.getRect());
                                rect.top = Math.min(rect.top, lineInfo.getRect().top);
                                rect.bottom = Math.max(rect.bottom, lineInfo.getRect().bottom);
                            }
                        }
                    }
                }
            }
            C11449a c11449a = this.f11553e;
            if (c11449a == null) {
                AbstractC6405j.m14283k("screenBoundaryInfoProvider");
                throw null;
            }
            Point pointM5977g = ((ScreenBoundaryInfo) c11449a.invoke()).m5977g();
            for (EntityData.UnderlineInfo underlineInfo : entityInfo.getUnderlineList()) {
                PointF start = underlineInfo.getStart();
                float f11 = start.x;
                if (f11 <= rect.left) {
                    rect.left = Math.max(0, ((int) f11) - 1);
                }
                float f12 = start.y;
                if (f12 >= rect.bottom) {
                    rect.bottom = Math.min(((int) f12) + 1, pointM5977g.y);
                }
                PointF end = underlineInfo.getEnd();
                float f13 = rect.right;
                float f14 = end.x;
                if (f13 <= f14) {
                    rect.right = Math.min(((int) f14) + 1, pointM5977g.x);
                }
                float f15 = end.y;
                if (f15 >= rect.bottom) {
                    rect.bottom = Math.min(((int) f15) + 1, pointM5977g.y);
                }
            }
        }
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding = this.f11552d;
        if (aiSelectMainLayoutBinding == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        aiSelectMainLayoutBinding.f11951r2.m6175w(arrayList);
        dataCollector.m5989a(arrayList);
        dataCollector.m5994f();
    }
}
