package com.samsung.android.vexfwk.sdk.docscan;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.aiassist.SelectionInfoData;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$selectionHandlerInterface$1;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.baseutil.captureplugin.CapturePluginUtils;
import com.samsung.android.app.smartcapture.baseutil.image.BitmapCropper;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysis;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.XorFilterHelper;
import com.samsung.android.vexfwk.sdk.imageremovalsuggestion.VexFwkImageRemovalSuggestion;
import com.samsung.android.vexfwk.sdk.imagesegmentation.VexFwkHumanSegmentor;
import com.samsung.android.vexfwk.sdk.imgclipper.VexFwkImageClipper;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjSegmentor;
import com.samsung.android.vexfwk.sdk.winedetector.VexFwkWineDetector;
import java.io.IOException;
import java.util.function.Supplier;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3231b implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18681a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18682b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18683c;

    public /* synthetic */ C3231b(int i11, Object obj, Object obj2) {
        this.f18681a = i11;
        this.f18682b = obj;
        this.f18683c = obj2;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i11 = this.f18681a;
        Object obj = this.f18683c;
        Object obj2 = this.f18682b;
        switch (i11) {
            case 0:
                return VexFwkDocDetector.detectDocumentImpl$lambda$11(obj2, (VexFwkDocDetector) obj);
            case 1:
                AssetManager assetManager = (AssetManager) obj2;
                String str = (String) obj;
                XorFilterHelper xorFilterHelper = XorFilterHelper.f17456b;
                try {
                    return assetManager.open(str);
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            case 2:
                Uri uri = CapturePluginUtils.f12888a;
                return ((Context) obj2).getContentResolver().call(CapturePluginUtils.f12888a, "readPreference", (String) obj, (Bundle) null);
            case 3:
                return VexFwkImageRemovalSuggestion.getMask$lambda$9((Bitmap) obj2, (VexFwkImageRemovalSuggestion) obj);
            case 4:
                return VexFwkHumanSegmentor.doSegmentationImpl$lambda$9(obj2, (VexFwkHumanSegmentor) obj);
            case 5:
                SelectionHandler selectionHandler = (SelectionHandler) obj2;
                int i12 = SelectionHandler.f11612A;
                RectF rectF = ((SelectionInfoData) obj).f10201c;
                Bitmap bitmap = selectionHandler.f11635w;
                Bitmap bitmapM6440a = bitmap != null ? BitmapCropper.m6440a(bitmap, rectF) : null;
                boolean z9 = false;
                if (bitmapM6440a != null) {
                    AiAssistSmartSelectActivity$selectionHandlerInterface$1 aiAssistSmartSelectActivity$selectionHandlerInterface$1 = selectionHandler.f11616d;
                    if (aiAssistSmartSelectActivity$selectionHandlerInterface$1 == null) {
                        AbstractC6405j.m14283k("selectionHandlerInterface");
                        throw null;
                    }
                    AiAssistSmartSelectActivity aiAssistSmartSelectActivity = aiAssistSmartSelectActivity$selectionHandlerInterface$1.f10427a;
                    AiAssistSmartSelectActivity.Companion companion = AiAssistSmartSelectActivity.f10317q4;
                    if (ScreenAnalysis.m7824a(aiAssistSmartSelectActivity.m5600R().m5642p(), bitmapM6440a, new ScreenAiOption(ScreenAiFeature.TEXT_EXTRACTION))) {
                        z9 = true;
                    }
                }
                return Boolean.valueOf(z9);
            case 6:
                return VexFwkImageClipper.objectCapture$lambda$8((Bitmap) obj2, (VexFwkImageClipper) obj);
            case 7:
                return VexFwkObjSegmentor.segmentObject$lambda$10((Bitmap) obj2, (VexFwkObjSegmentor) obj);
            default:
                return VexFwkWineDetector.detectWineImpl$lambda$8(obj2, (VexFwkWineDetector) obj);
        }
    }
}
