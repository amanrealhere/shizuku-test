package com.samsung.android.scs.p069ai.sdkcommon.tts;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.vexfwk.ocr.VexFwkImageOcrOptionVersion;
import com.samsung.android.vexfwk.ocr.VexFwkImageOcrResultVersion;
import com.samsung.android.vexfwk.param.VexFwkBarcodeList;
import com.samsung.android.vexfwk.param.VexFwkBokehEffectFeature;
import com.samsung.android.vexfwk.param.VexFwkBokehEffectParams;
import com.samsung.android.vexfwk.param.VexFwkBokehEffectParamsV1;
import com.samsung.android.vexfwk.param.VexFwkDepthMapParams;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerModes;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerParams;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerResult;
import com.samsung.android.vexfwk.param.VexFwkFocalLengthParams;
import com.samsung.android.vexfwk.param.VexFwkImageEffectParams;
import com.samsung.android.vexfwk.param.VexFwkImageEnhancerParams;
import com.samsung.android.vexfwk.param.VexFwkImageTaggerResult;
import com.samsung.android.vexfwk.param.VexFwkImageTaggerV2Result;
import com.samsung.android.vexfwk.param.VexFwkObjectRemoverMode;
import com.samsung.android.vexfwk.param.VexFwkOcrAdditionalMeta;
import com.samsung.android.vexfwk.param.VexFwkOcrResultMeta;
import com.samsung.android.vexfwk.param.VexFwkOcrResultMetaV2;
import com.samsung.android.vexfwk.param.VexFwkUnifiedDetectorResult;
import com.samsung.android.vexfwk.param.VexFwkUnifiedDetectorSupportedTagsPerMode;
import java.util.Collections;
import java.util.HashMap;
import java.util.function.Supplier;
import mu.C7339v;

/* JADX INFO: renamed from: com.samsung.android.scs.ai.sdkcommon.tts.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2848a implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17918a;

    public /* synthetic */ C2848a(int i11) {
        this.f17918a = i11;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f17918a) {
            case 0:
                return Collections.EMPTY_LIST;
            case 1:
                return new IllegalStateException();
            case 2:
                return VexFwkBarcodeList.CREATOR;
            case 3:
                return VexFwkBokehEffectFeature.CREATOR;
            case 4:
                return VexFwkBokehEffectParams.CREATOR;
            case 5:
                return VexFwkBokehEffectParamsV1.CREATOR;
            case 6:
                return VexFwkDepthMapParams.CREATOR;
            case 7:
                return VexFwkDocumentRefinerModes.CREATOR;
            case 8:
                return VexFwkDocumentRefinerParams.CREATOR;
            case 9:
                return VexFwkDocumentRefinerResult.CREATOR;
            case 10:
                return VexFwkFocalLengthParams.CREATOR;
            case 11:
                return VexFwkImageEffectParams.CREATOR;
            case 12:
                return VexFwkImageEnhancerParams.CREATOR;
            case 13:
                return VexFwkImageTaggerResult.CREATOR;
            case 14:
                return VexFwkImageTaggerV2Result.CREATOR;
            case 15:
                return VexFwkObjectRemoverMode.CREATOR;
            case 16:
                return VexFwkOcrAdditionalMeta.CREATOR;
            case 17:
                return VexFwkOcrResultMeta.CREATOR;
            case 18:
                return VexFwkOcrResultMetaV2.CREATOR;
            case 19:
                return VexFwkUnifiedDetectorResult.CREATOR;
            case 20:
                return VexFwkUnifiedDetectorSupportedTagsPerMode.CREATOR;
            case 21:
                return Boolean.FALSE;
            case 22:
                return C7339v.f30921a;
            case 23:
                return C7339v.f30921a;
            case 24:
                return VexFwkImageOcrOptionVersion.CREATOR;
            case 25:
                return VexFwkImageOcrResultVersion.CREATOR;
            case 26:
                return new HashMap();
            case 27:
                return new byte[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
            case 28:
                return new char[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
            default:
                return null;
        }
    }
}
