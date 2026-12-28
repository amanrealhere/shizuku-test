package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslationOnboardingHelper;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorEN;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorFR;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorIT;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorJA;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorKO;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.model.Block;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7323g0;
import p566xx.C12161k;
import p566xx.InterfaceC12160j;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3341b0 implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18855a;

    public /* synthetic */ C3341b0(int i11) {
        this.f18855a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f18855a;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                return TokenValidationPolicyDao_Impl.lambda$getAll$5((SQLiteConnection) obj);
            case 1:
                return TokenValidationPolicyDao_Impl.lambda$deleteAll$8((SQLiteConnection) obj);
            case 2:
                ((Boolean) obj).getClass();
                LoggerBase loggerBase = TranslationOnboardingHelper.f12319f;
                return unit;
            case 3:
                ImageOverlayHelper it = (ImageOverlayHelper) obj;
                AbstractC6405j.m14278f(it, "it");
                it.setNeedToDownloadLangPack(true);
                return unit;
            case 4:
                ImageOverlayHelper it2 = (ImageOverlayHelper) obj;
                AbstractC6405j.m14278f(it2, "it");
                it2.setCheckImageMinimumSizeOnTranslation(false);
                return unit;
            case 5:
                ImageOverlayHelper it3 = (ImageOverlayHelper) obj;
                AbstractC6405j.m14278f(it3, "it");
                it3.cancelCurrentTask();
                return unit;
            case 6:
                OcrData.WordInfo it4 = (OcrData.WordInfo) obj;
                OcrDataUtils ocrDataUtils = OcrDataUtils.f13439a;
                AbstractC6405j.m14278f(it4, "it");
                return it4.toString();
            case 7:
                OcrData.BlockInfo it5 = (OcrData.BlockInfo) obj;
                OcrDataUtils ocrDataUtils2 = OcrDataUtils.f13439a;
                AbstractC6405j.m14278f(it5, "it");
                OcrDataUtils.f13439a.getClass();
                return AbstractC7332o.m15727O(OcrDataUtils.m6709c(it5), "\n", null, null, new C3341b0(9), 30);
            case 8:
                OcrData.BlockInfo it6 = (OcrData.BlockInfo) obj;
                OcrDataUtils ocrDataUtils3 = OcrDataUtils.f13439a;
                AbstractC6405j.m14278f(it6, "it");
                OcrDataUtils.f13439a.getClass();
                return Boolean.valueOf(it6.getRect().bottom < 120);
            case 9:
                OcrDataUtils.Sentence it7 = (OcrDataUtils.Sentence) obj;
                OcrDataUtils ocrDataUtils4 = OcrDataUtils.f13439a;
                AbstractC6405j.m14278f(it7, "it");
                return it7.f13440a;
            case 10:
                TextExtractionDrawHelper it8 = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it8, "it");
                it8.clearAllSelection();
                return unit;
            case 11:
                TextExtractionDrawHelper it9 = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it9, "it");
                it9.setSelectionHandleGradientEnabled(true);
                return unit;
            case 12:
                TextExtractionDrawHelper it10 = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it10, "it");
                it10.setEnableCopyPastePopup(false);
                return unit;
            case 13:
                TextExtractionDrawHelper it11 = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it11, "it");
                it11.selectAll();
                return unit;
            case 14:
                TextExtractionDrawHelper it12 = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it12, "it");
                it12.setDragAndDropEnabled(false);
                return unit;
            case 15:
                TextExtractionDrawHelper it13 = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it13, "it");
                it13.setUnderlineVisible(false);
                return unit;
            case 16:
                InterfaceC12160j it14 = (InterfaceC12160j) obj;
                int i12 = CouponExtractorEN.f17317o;
                AbstractC6405j.m14278f(it14, "it");
                return ((C12161k) it14).m21637c();
            case 17:
                InterfaceC12160j it15 = (InterfaceC12160j) obj;
                int i13 = CouponExtractorFR.f17327r;
                AbstractC6405j.m14278f(it15, "it");
                return ((C12161k) it15).m21637c();
            case 18:
                InterfaceC12160j it16 = (InterfaceC12160j) obj;
                int i14 = CouponExtractorIT.f17335r;
                AbstractC6405j.m14278f(it16, "it");
                return ((C12161k) it16).m21637c();
            case 19:
                InterfaceC12160j it17 = (InterfaceC12160j) obj;
                CouponExtractorJA.Companion companion = CouponExtractorJA.f17342g;
                AbstractC6405j.m14278f(it17, "it");
                return ((C12161k) it17).m21637c();
            case 20:
                InterfaceC12160j it18 = (InterfaceC12160j) obj;
                CouponExtractorJA.Companion companion2 = CouponExtractorJA.f17342g;
                AbstractC6405j.m14278f(it18, "it");
                return ((C12161k) it18).m21637c();
            case 21:
                InterfaceC12160j it19 = (InterfaceC12160j) obj;
                int i15 = CouponExtractorKO.f17345f;
                AbstractC6405j.m14278f(it19, "it");
                return ((C12161k) it19).m21637c();
            case 22:
                InterfaceC12160j it20 = (InterfaceC12160j) obj;
                int i16 = CouponExtractorKO.f17345f;
                AbstractC6405j.m14278f(it20, "it");
                return ((C12161k) it20).m21637c();
            case 23:
                Block it21 = (Block) obj;
                int i17 = CouponExtractorKO.f17345f;
                AbstractC6405j.m14278f(it21, "it");
                String str = it21.f17466b;
                AbstractC6405j.m14277e(str, "getText(...)");
                return str;
            case 24:
                Block drawItem = (Block) obj;
                int i18 = CouponExtractorKO.f17345f;
                AbstractC6405j.m14278f(drawItem, "drawItem");
                String str2 = drawItem.f17466b;
                AbstractC6405j.m14277e(str2, "getText(...)");
                return str2;
            case 25:
                String it22 = (String) obj;
                AbstractC6405j.m14278f(it22, "it");
                String strQuote = Pattern.quote(it22);
                AbstractC6405j.m14277e(strQuote, "quote(...)");
                return strQuote;
            case 26:
                InterfaceC12160j match = (InterfaceC12160j) obj;
                AbstractC6405j.m14278f(match, "match");
                C12161k c12161k = (C12161k) match;
                return ((C7323g0) c12161k.m21635a()).get(1) + ((C7323g0) c12161k.m21635a()).get(2) + "[REDACTED]";
            case 27:
                InterfaceC12160j match2 = (InterfaceC12160j) obj;
                AbstractC6405j.m14278f(match2, "match");
                return ((C7323g0) ((C12161k) match2).m21635a()).get(1) + " [REDACTED]";
            case 28:
                InterfaceC12160j match3 = (InterfaceC12160j) obj;
                AbstractC6405j.m14278f(match3, "match");
                C12161k c12161k2 = (C12161k) match3;
                return ((C7323g0) c12161k2.m21635a()).get(1) + "[REDACTED]" + ((C7323g0) c12161k2.m21635a()).get(3);
            default:
                InterfaceC12160j match4 = (InterfaceC12160j) obj;
                AbstractC6405j.m14278f(match4, "match");
                return ((C7323g0) ((C12161k) match4).m21635a()).get(1) + "[REDACTED]";
        }
    }
}
