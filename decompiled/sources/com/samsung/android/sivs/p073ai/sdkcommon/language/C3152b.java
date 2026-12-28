package com.samsung.android.sivs.p073ai.sdkcommon.language;

import android.os.Parcel;
import java.util.function.BiConsumer;

/* JADX INFO: renamed from: com.samsung.android.sivs.ai.sdkcommon.language.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3152b implements BiConsumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18614a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Parcel f18615b;

    public /* synthetic */ C3152b(Parcel parcel, int i11) {
        this.f18614a = i11;
        this.f18615b = parcel;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i11 = this.f18614a;
        String str = (String) obj;
        String str2 = (String) obj2;
        Parcel parcel = this.f18615b;
        switch (i11) {
            case 0:
                IClassificationService.Stub.Proxy.lambda$classify2$1(parcel, str, str2);
                break;
            case 1:
                IClassificationService.Stub.Proxy.lambda$classify$0(parcel, str, str2);
                break;
            case 2:
                IClassificationService.Stub.Proxy.lambda$classify3$2(parcel, str, str2);
                break;
            case 3:
                IClassificationService.Stub.Proxy.lambda$classify3$3(parcel, str, str2);
                break;
            case 4:
                IConfigurationService.Stub.Proxy.lambda$getCloudSafetyCheck$8(parcel, str, str2);
                break;
            case 5:
                IConfigurationService.Stub.Proxy.lambda$getCloudSafetyCheck$9(parcel, str, str2);
                break;
            case 6:
                IConfigurationService.Stub.Proxy.lambda$getOndeviceSafetyCheck$3(parcel, str, str2);
                break;
            case 7:
                IConfigurationService.Stub.Proxy.lambda$getModelInfo$4(parcel, str, str2);
                break;
            case 8:
                IConfigurationService.Stub.Proxy.lambda$getModelInfo$5(parcel, str, str2);
                break;
            case 9:
                IConfigurationService.Stub.Proxy.lambda$getLlmSupportLanguage$2(parcel, str, str2);
                break;
            case 10:
                IConfigurationService.Stub.Proxy.lambda$getTranslateSupportLanguage$0(parcel, str, str2);
                break;
            case 11:
                IConfigurationService.Stub.Proxy.lambda$getConfig$1(parcel, str, str2);
                break;
            case 12:
                IConfigurationService.Stub.Proxy.lambda$prewarmLlm$6(parcel, str, str2);
                break;
            case 13:
                IConfigurationService.Stub.Proxy.lambda$prewarmLlm$7(parcel, str, str2);
                break;
            case 14:
                ICorrectionService.Stub.Proxy.lambda$correctWithHeader2$1(parcel, str, str2);
                break;
            case 15:
                ICorrectionService.Stub.Proxy.lambda$correctWithHeader$0(parcel, str, str2);
                break;
            case 16:
                ICorrectionService.Stub.Proxy.lambda$correctWithHeader3$2(parcel, str, str2);
                break;
            case 17:
                ICorrectionService.Stub.Proxy.lambda$correctWithHeader3$3(parcel, str, str2);
                break;
            case 18:
                IEmojiAugmentationService.Stub.Proxy.lambda$augmentWithHeader$0(parcel, str, str2);
                break;
            case 19:
                IEmojiAugmentationService.Stub.Proxy.lambda$augmentWithHeader2$1(parcel, str, str2);
                break;
            case 20:
                IEmojiAugmentationService.Stub.Proxy.lambda$augmentWithHeader3$2(parcel, str, str2);
                break;
            case 21:
                IEmojiAugmentationService.Stub.Proxy.lambda$augmentWithHeader3$3(parcel, str, str2);
                break;
            case 22:
                IExtractionService.Stub.Proxy.lambda$extractor$0(parcel, str, str2);
                break;
            case 23:
                IExtractionService.Stub.Proxy.lambda$extractor3$2(parcel, str, str2);
                break;
            case 24:
                IExtractionService.Stub.Proxy.lambda$extractor3$3(parcel, str, str2);
                break;
            case 25:
                IExtractionService.Stub.Proxy.lambda$extractor2$1(parcel, str, str2);
                break;
            case 26:
                IExtractionService.Stub.Proxy.lambda$extractorMultiModalOnDeviceOnly$4(parcel, str, str2);
                break;
            case 27:
                IExtractionService.Stub.Proxy.lambda$extractorMultiModalOnDeviceOnly$5(parcel, str, str2);
                break;
            case 28:
                IExtractionService.Stub.Proxy.lambda$extractorMultiModal2$8(parcel, str, str2);
                break;
            default:
                IExtractionService.Stub.Proxy.lambda$extractorMultiModal2$9(parcel, str, str2);
                break;
        }
    }
}
