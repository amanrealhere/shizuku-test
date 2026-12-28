package com.samsung.android.app.smartcapture.solution.solutionadapter.herorect;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.BoundaryType;
import com.samsung.android.app.smartcapture.solution.model.HeroEntity;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/herorect/RuleBaseModel;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "<init>", "()V", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RuleBaseModel implements SolutionAdapter {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f17057a;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/herorect/RuleBaseModel$Companion;", "", "<init>", "()V", "TAG", "", "DISPLAY_AREA_MINIMUM_THRESHOLD_RATIO", "", "DISPLAY_AREA_MAXIMUM_THRESHOLD_RATIO", "MINIMUM_IMAGE_TEXT_RATIO", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public RuleBaseModel() {
        Logger.f13199a.getClass();
        this.f17057a = Logger.Companion.m6513b("RuleBaseModel");
    }

    /* JADX INFO: renamed from: c */
    public static int m8097c(Rect rect) {
        return rect.height() * rect.width();
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectedOnScreenEntityList) {
            if (obj instanceof MultimodalEntity) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : collectedOnScreenEntityList) {
            if (obj2 instanceof BarcodeEntity) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(arrayList, arrayList2);
        if (arrayListM15744f0.isEmpty()) {
            arrayListM15744f0 = null;
        }
        LoggerBase loggerBase = this.f17057a;
        if (arrayListM15744f0 != null) {
            ArrayList<MultimodalEntity> arrayList3 = new ArrayList();
            for (Object obj3 : arrayListM15744f0) {
                if (obj3 instanceof MultimodalEntity) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList3, 10));
            for (MultimodalEntity multimodalEntity : arrayList3) {
                arrayList4.add(new HeroEntity(multimodalEntity.f16686a, 1.0f, multimodalEntity));
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : arrayList4) {
                int iM8097c = m8097c(((HeroEntity) obj4).f16677a);
                float width = bitmap.getWidth() * bitmap.getHeight() * 0.9f;
                loggerBase.m6514d("MAX threshold: " + width, new Object[0]);
                if (iM8097c < width) {
                    arrayList5.add(obj4);
                }
            }
            loggerBase.mo6511c(AbstractC8471a.m17545f(arrayList5.size(), "MultimodalEntity found: "), new Object[0]);
            ArrayList<BarcodeEntity> arrayList6 = new ArrayList();
            for (Object obj5 : arrayListM15744f0) {
                if (obj5 instanceof BarcodeEntity) {
                    arrayList6.add(obj5);
                }
            }
            ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(arrayList6, 10));
            for (BarcodeEntity barcodeEntity : arrayList6) {
                arrayList7.add(new HeroEntity(barcodeEntity.f16647a, 0.9f, barcodeEntity));
            }
            loggerBase.mo6511c(AbstractC8471a.m17545f(arrayList7.size(), "BarcodeEntity found: "), new Object[0]);
            return AbstractC7332o.m15754p0(AbstractC7332o.m15744f0(arrayList5, arrayList7), new RuleBaseModel$findHeroEntity$$inlined$sortedByDescending$1());
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj6 : collectedOnScreenEntityList) {
            if (obj6 instanceof BoundaryEntity) {
                arrayList8.add(obj6);
            }
        }
        float width2 = bitmap.getWidth() * bitmap.getHeight() * 0.3f;
        loggerBase.m6514d("MIN threshold: " + width2, new Object[0]);
        float width3 = ((float) (bitmap.getWidth() * bitmap.getHeight())) * 0.9f;
        loggerBase.m6514d("MAX threshold: " + width3, new Object[0]);
        ArrayList arrayList9 = new ArrayList();
        for (Object obj7 : arrayList8) {
            if (obj7 instanceof BoundaryEntity) {
                arrayList9.add(obj7);
            }
        }
        ArrayList arrayList10 = new ArrayList();
        for (Object obj8 : arrayList9) {
            if (((BoundaryEntity) obj8).f16662c == BoundaryType.IMAGE) {
                arrayList10.add(obj8);
            }
        }
        ArrayList arrayList11 = new ArrayList();
        for (Object obj9 : arrayList10) {
            int iM8097c2 = m8097c(((BoundaryEntity) obj9).f16660a);
            loggerBase.m6514d(AbstractC8471a.m17545f(iM8097c2, "candidate Area: "), new Object[0]);
            float f11 = iM8097c2;
            if (f11 > width2 && f11 < width3) {
                arrayList11.add(obj9);
            }
        }
        List<BoundaryEntity> listM15754p0 = AbstractC7332o.m15754p0(arrayList11, new RuleBaseModel$findHeroEntityByRect$$inlined$sortedByDescending$1());
        BoundaryEntity boundaryEntity = (BoundaryEntity) AbstractC7332o.m15722J(listM15754p0);
        if (boundaryEntity == null) {
            boundaryEntity = new BoundaryEntity(new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), BoundaryType.IMAGE);
        }
        loggerBase.mo6511c("largestBoundary: " + boundaryEntity, new Object[0]);
        ArrayList arrayList12 = new ArrayList(AbstractC7333p.m15774d(listM15754p0, 10));
        for (BoundaryEntity boundaryEntity2 : listM15754p0) {
            arrayList12.add(new HeroEntity(boundaryEntity2.f16660a, 0.1f, boundaryEntity2));
        }
        return AbstractC7332o.m15766x0(arrayList12);
    }
}
