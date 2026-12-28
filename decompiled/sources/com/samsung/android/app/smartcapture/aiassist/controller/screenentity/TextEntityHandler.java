package com.samsung.android.app.smartcapture.aiassist.controller.screenentity;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualActionController;
import com.samsung.android.app.smartcapture.aiassist.controller.AiSelectUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectUtils;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import mu.AbstractC7332o;
import p474u9.AbstractC10177l0;
import p526wg.C11450b;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/TextEntityHandler;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/ScreenEntityProcessable;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextEntityHandler implements ScreenEntityProcessable {

    /* JADX INFO: renamed from: a */
    public final Context f11576a;

    /* JADX INFO: renamed from: b */
    public final DataCollector f11577b;

    /* JADX INFO: renamed from: c */
    public final ScreenAiFeature f11578c;

    /* JADX INFO: renamed from: d */
    public final LoggerBase f11579d;

    /* JADX INFO: renamed from: e */
    public final CropBoundaryHolder f11580e;

    /* JADX INFO: renamed from: f */
    public AiSelectMainLayoutBinding f11581f;

    /* JADX INFO: renamed from: g */
    public TextExtractionViewModel f11582g;

    /* JADX INFO: renamed from: h */
    public ContextualActionController f11583h;

    /* JADX INFO: renamed from: i */
    public CapsuleUiViewModel f11584i;

    /* JADX INFO: renamed from: j */
    public AiSelectUiViewModel f11585j;

    /* JADX INFO: renamed from: k */
    public C11450b f11586k;

    public TextEntityHandler(Context context, DataCollector dataCollector) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(dataCollector, "dataCollector");
        this.f11576a = context;
        this.f11577b = dataCollector;
        this.f11578c = ScreenAiFeature.TEXT_EXTRACTION;
        Logger.f13199a.getClass();
        this.f11579d = Logger.Companion.m6513b("TextEntityHandler");
        this.f11580e = CropBoundaryHolder.f11650c.m5889a();
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ScreenAiFeature getF11578c() {
        return this.f11578c;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessable
    /* JADX INFO: renamed from: b */
    public final void mo5877b(List list) {
        TextExtractionViewModel textExtractionViewModel;
        OcrData ocrData;
        List<OcrData.BlockInfo> blockList;
        AbstractC6405j.m14278f(list, "list");
        Rune.f13043a.getClass();
        if (Rune.m6393l()) {
            return;
        }
        if (this.f11581f == null || (textExtractionViewModel = this.f11582g) == null || this.f11583h == null || this.f11584i == null || this.f11585j == null || this.f11586k == null) {
            this.f11579d.mo6510b("TextEntityHandler is not initialized", new Object[0]);
            return;
        }
        if (!textExtractionViewModel.f11876L) {
            this.f11579d.mo6511c("text data is not allowed, skip the replaced screen's contextual pass", new Object[0]);
            return;
        }
        ArrayList arrayListM5879c = m5879c(list, !Rune.f12994B0);
        LoggerBase loggerBase = this.f11579d;
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayListM5879c);
        String str = textEntity != null ? textEntity.f16758e : null;
        TextEntity textEntity2 = (TextEntity) AbstractC7332o.m15722J(arrayListM5879c);
        loggerBase.mo6511c("TextData(ocrResult) is updated. solution: " + str + ", blockSize: " + ((textEntity2 == null || (ocrData = textEntity2.f16755b) == null || (blockList = ocrData.getBlockList()) == null) ? null : Integer.valueOf(blockList.size())), new Object[0]);
        Rect rectM6336r = DeviceUtils.m6336r(this.f11576a);
        ArrayList arrayList = this.f11577b.f12079a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof TextEntity) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        AbstractC7332o.m15757s0(arrayList2, arrayList3);
        TextExtractionViewModel textExtractionViewModel2 = this.f11582g;
        if (textExtractionViewModel2 == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        AbstractC6405j.m14275c(rectM6336r);
        Rect rectM19436b = AbstractC10177l0.m19436b(new RectF(rectM6336r));
        if (textExtractionViewModel2.f11878Q == null) {
            AbstractC6405j.m14283k("textExtractionViewHelper");
            throw null;
        }
        ArrayList arrayListM5928b = TextExtractionViewHelper.m5928b(rectM19436b, arrayList3);
        TextExtractionViewModel textExtractionViewModel3 = this.f11582g;
        if (textExtractionViewModel3 == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        TextExtractionViewHelper textExtractionViewHelper = textExtractionViewModel3.f11878Q;
        if (textExtractionViewHelper == null) {
            AbstractC6405j.m14283k("textExtractionViewHelper");
            throw null;
        }
        TextData textDataM5930c = textExtractionViewHelper.m5930c(arrayListM5928b);
        List<OcrData.BlockInfo> blockList2 = textDataM5930c.getOcrData().getBlockList();
        if (!blockList2.isEmpty()) {
            if (!blockList2.isEmpty()) {
                Iterator<T> it = blockList2.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (((OcrData.BlockInfo) it.next()).toString(" ").length() == 0);
            }
            this.f11579d.mo6509a("no characters in any text block, skip", new Object[0]);
            return;
        }
        ContextualActionController contextualActionController = this.f11583h;
        if (contextualActionController == null) {
            AbstractC6405j.m14283k("contextualActionController");
            throw null;
        }
        contextualActionController.f10230h = textDataM5930c;
        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6490b(new TextEntityHandler$process$1(this, textDataM5930c, rectM6336r, null)).m6492d(new TextEntityHandler$process$2(this, null)), null, null, 15);
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m5879c(List list, boolean z9) {
        AbstractC6405j.m14278f(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof TextEntity) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        AbstractC7332o.m15757s0(arrayList, arrayList2);
        TextExtractionViewModel textExtractionViewModel = this.f11582g;
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        if (textExtractionViewModel.f11878Q == null) {
            return arrayList2;
        }
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        if (!textExtractionViewModel.f11876L) {
            this.f11579d.mo6511c(AbstractC8471a.m17546g(arrayList2.size(), "text data is not allowed, skip ", " entity(s) of a replaced screen"), new Object[0]);
            return arrayList2;
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList2);
        if (textEntity != null) {
            TextExtractionViewModel textExtractionViewModel2 = this.f11582g;
            if (textExtractionViewModel2 == null) {
                AbstractC6405j.m14283k("textExtractionViewModel");
                throw null;
            }
            TextData textData = new TextData(textEntity.f16755b, null, 2, null);
            if (textExtractionViewModel2.f11876L) {
                textExtractionViewModel2.f11875H = textData;
                TextExtractionViewHelper textExtractionViewHelper = textExtractionViewModel2.f11878Q;
                if (textExtractionViewHelper != null) {
                    textExtractionViewHelper.f11852n = textData;
                }
            }
        }
        if (z9) {
            ArrayList arrayList3 = this.f11577b.f12079a;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (obj2 instanceof TextEntity) {
                    arrayList4.add(obj2);
                }
            }
            TextExtractionViewModel textExtractionViewModel3 = this.f11582g;
            if (textExtractionViewModel3 == null) {
                AbstractC6405j.m14283k("textExtractionViewModel");
                throw null;
            }
            Context context = this.f11576a;
            ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(arrayList2, arrayList4);
            HashSet hashSet = new HashSet();
            ArrayList<TextEntity> arrayList5 = new ArrayList();
            for (Object obj3 : arrayListM15744f0) {
                if (hashSet.add(((TextEntity) obj3).f16754a)) {
                    arrayList5.add(obj3);
                }
            }
            AbstractC6405j.m14278f(context, "context");
            textExtractionViewModel3.f11885d.m6514d("addOffset", new Object[0]);
            Point pointM6332p = DeviceUtils.m6332p(context, null);
            for (TextEntity textEntity2 : arrayList5) {
                CropBoundaryRectUtils cropBoundaryRectUtils = CropBoundaryRectUtils.f11660a;
                RectF rectF = new RectF(textEntity2.f16754a);
                cropBoundaryRectUtils.getClass();
                CropBoundaryRectUtils.m5892a(rectF, context, pointM6332p);
                Rect rect = textEntity2.f16754a;
                rect.left = (int) rectF.left;
                rect.top = (int) rectF.top;
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
            }
        }
        this.f11577b.m5993e(AbstractC6416u.f28156a.mo14287b(TextEntity.class));
        this.f11577b.m5989a(arrayList2);
        this.f11577b.m5994f();
        return arrayList2;
    }
}
