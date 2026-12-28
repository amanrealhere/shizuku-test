package com.samsung.android.app.smartcapture.aiassist.controller.selectiontype;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import aq.C0731e;
import com.samsung.android.app.smartcapture.aiassist.SelectionInfoData;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectUtils;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataTypeUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.p064ia.support.C2740a;
import dj.C3999c;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7336s;
import p395qg.C8576e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/TapObjectSelectionTypeFactory;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/BaseSelectionTypeFactory;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TapObjectSelectionTypeFactory extends BaseSelectionTypeFactory {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ int f11758o = 0;

    /* JADX WARN: Code duplicated, block: B:53:0x014d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.BaseSelectionTypeFactory
    /* JADX INFO: renamed from: f */
    public final SelectionInfoData mo5916f(MotionEvent event, C0731e c0731e) {
        OnScreenEntity onScreenEntity;
        Object next;
        TextEntity textEntity;
        Rect rect;
        AbstractC6405j.m14278f(event, "event");
        ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(m5914d());
        ArrayList arrayListM5914d = m5914d();
        ArrayList<NamedTextEntity> arrayList = new ArrayList();
        for (Object obj : arrayListM5914d) {
            if (obj instanceof NamedTextEntity) {
                arrayList.add(obj);
            }
        }
        for (NamedTextEntity namedTextEntity : arrayList) {
            ArrayList arrayListM5914d2 = m5914d();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayListM5914d2) {
                if (obj2 instanceof TextEntity) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : arrayList2) {
                if (AbstractC6405j.m14274b(namedTextEntity.f16697c.getText(), ((TextEntity) obj3).f16756c.toString())) {
                    arrayList3.add(obj3);
                }
            }
            if (arrayList3.isEmpty()) {
                Iterator it = BaseSelectionTypeFactory.m5912b(namedTextEntity.f16695a, m5914d()).iterator();
                while (it.hasNext()) {
                    arrayListM15766x0.add((TextEntity) it.next());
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
            arrayListM15766x1.removeIf(new C2740a(20, new C8576e(26)));
        }
        arrayListM15766x1.removeIf(new C2740a(21, new C3999c(4, arrayListM15766x1)));
        OnScreenEntity onScreenEntity2 = (OnScreenEntity) arrayListM15766x1.get(0);
        this.f11746i = new RectF(onScreenEntity2.getF16738a());
        boolean z9 = onScreenEntity2 instanceof NamedTextEntity;
        if (z9) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : arrayListM15766x1) {
                if (obj4 instanceof TextEntity) {
                    arrayList5.add(obj4);
                }
            }
            Iterator it2 = arrayList5.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                textEntity = (TextEntity) next;
                Rect rect2 = textEntity.f16754a;
                rect = ((NamedTextEntity) onScreenEntity2).f16695a;
                rect2.contains(rect);
            } while (!Rect.intersects(textEntity.f16754a, rect));
            onScreenEntity = (TextEntity) next;
            if (onScreenEntity == null) {
                onScreenEntity = onScreenEntity2;
            }
        } else {
            onScreenEntity = onScreenEntity2;
        }
        if (onScreenEntity instanceof TextEntity) {
            Pair pairM5911a = BaseSelectionTypeFactory.m5911a(AbstractC7333p.m15782l(onScreenEntity), event);
            if (pairM5911a != null) {
                this.f11746i = ((TextEntity) onScreenEntity).f16756c.toString().length() < ((String) pairM5911a.f28132b).length() ? new RectF(onScreenEntity2.getF16738a()) : new RectF((Rect) pairM5911a.f28131a);
            }
            RectF rectF = this.f11746i;
            AbstractC6405j.m14278f(rectF, "<set-?>");
            this.f11748k = rectF;
        } else {
            CropBoundaryRectUtils cropBoundaryRectUtils = CropBoundaryRectUtils.f11660a;
            RectF rectF2 = this.f11746i;
            ScreenBoundaryInfo screenBoundaryInfoM5915e = m5915e();
            cropBoundaryRectUtils.getClass();
            this.f11748k = CropBoundaryRectUtils.m5893b(rectF2, screenBoundaryInfoM5915e);
        }
        DataCollector dataCollectorM5913c = m5913c();
        RectF rectF3 = this.f11746i;
        Rect rect3 = new Rect();
        rectF3.roundOut(rect3);
        ArrayList arrayListM5991c = dataCollectorM5913c.m5991c(rect3);
        ArrayList arrayList6 = new ArrayList();
        AbstractC7332o.m15757s0(arrayListM5991c, arrayList6);
        this.f11747j = arrayList6;
        boolean z11 = (onScreenEntity2 instanceof MultimodalEntity) && ((MultimodalEntity) onScreenEntity2).f16688c == Classification.MEDIA;
        if ((onScreenEntity2 instanceof TextEntity) || z9 || z11) {
            if (!AbstractC6405j.m14274b(this.f11746i, this.f11748k)) {
                RectF rectF4 = this.f11746i;
                AbstractC6405j.m14278f(rectF4, "<set-?>");
                this.f11750m = rectF4;
            }
            SelectedDataTypeUtils.f12085a.getClass();
            m5918h(SelectedDataTypeUtils.m6000b());
            c0731e.invoke(event, this.f11748k);
        }
        return new SelectionInfoData(this.f11746i, this.f11747j, this.f11748k, this.f11749l, this.f11750m, null, 128);
    }
}
