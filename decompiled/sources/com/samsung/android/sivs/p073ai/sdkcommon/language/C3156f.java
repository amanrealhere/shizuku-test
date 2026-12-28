package com.samsung.android.sivs.p073ai.sdkcommon.language;

import android.os.Parcel;
import java.util.function.BiConsumer;

/* JADX INFO: renamed from: com.samsung.android.sivs.ai.sdkcommon.language.f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3156f implements BiConsumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18624a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Parcel f18625b;

    public /* synthetic */ C3156f(Parcel parcel, int i11) {
        this.f18624a = i11;
        this.f18625b = parcel;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i11 = this.f18624a;
        String str = (String) obj;
        String str2 = (String) obj2;
        Parcel parcel = this.f18625b;
        switch (i11) {
            case 0:
                ISuggestionService.Stub.Proxy.lambda$reportGeneration$9(parcel, str, str2);
                break;
            case 1:
                ISuggestionService.Stub.Proxy.lambda$reportGeneration$10(parcel, str, str2);
                break;
            case 2:
                ISuggestionService.Stub.Proxy.lambda$suggestionWithHeaderOnDevice$4(parcel, str, str2);
                break;
            case 3:
                ISuggestionService.Stub.Proxy.lambda$suggestion$0(parcel, str, str2);
                break;
            case 4:
                ISuggestionService.Stub.Proxy.lambda$suggestionWithHeader$1(parcel, str, str2);
                break;
            case 5:
                ISuggestionService.Stub.Proxy.lambda$suggestionWithHeader$2(parcel, str, str2);
                break;
            case 6:
                ISuggestionService.Stub.Proxy.lambda$suggestionMultiModal$7(parcel, str, str2);
                break;
            case 7:
                ISuggestionService.Stub.Proxy.lambda$suggestionMultiModal$8(parcel, str, str2);
                break;
            case 8:
                ISuggestionService.Stub.Proxy.lambda$suggestionWithCategory$5(parcel, str, str2);
                break;
            case 9:
                ISuggestionService.Stub.Proxy.lambda$suggestionWithCategory$6(parcel, str, str2);
                break;
            case 10:
                ISuggestionService.Stub.Proxy.lambda$suggestionWithParams$11(parcel, str, str2);
                break;
            case 11:
                ISuggestionServiceForExternal.Stub.Proxy.lambda$suggestionWithHeaderForExternal$1(parcel, str, str2);
                break;
            case 12:
                ISuggestionServiceForExternal.Stub.Proxy.lambda$suggestionWithHeaderForExternal$2(parcel, str, str2);
                break;
            case 13:
                ISuggestionServiceForExternal.Stub.Proxy.lambda$suggestionForExternal$0(parcel, str, str2);
                break;
            case 14:
                ISummarizationService.Stub.Proxy.lambda$summarizeOnDevice$4(parcel, str, str2);
                break;
            case 15:
                ISummarizationService.Stub.Proxy.lambda$summarizeWithHeader3$2(parcel, str, str2);
                break;
            case 16:
                ISummarizationService.Stub.Proxy.lambda$summarizeWithHeader3$3(parcel, str, str2);
                break;
            case 17:
                ISummarizationService.Stub.Proxy.lambda$getTokenCount$5(parcel, str, str2);
                break;
            case 18:
                ISummarizationService.Stub.Proxy.lambda$getTokenCount$6(parcel, str, str2);
                break;
            case 19:
                ISummarizationService.Stub.Proxy.lambda$summarizeWithHeader$0(parcel, str, str2);
                break;
            case 20:
                ISummarizationService.Stub.Proxy.lambda$summarizeWithHeader2$1(parcel, str, str2);
                break;
            case 21:
                ISummarizationService.Stub.Proxy.lambda$summarizeOnDeviceWithExtraPrompt$7(parcel, str, str2);
                break;
            case 22:
                ISummarizationService.Stub.Proxy.lambda$summarizeOnDeviceWithExtraPrompt$8(parcel, str, str2);
                break;
            case 23:
                IToneConvertService.Stub.Proxy.lambda$toneConverterWithHeader2$1(parcel, str, str2);
                break;
            case 24:
                IToneConvertService.Stub.Proxy.lambda$toneConverterWithHeader3$2(parcel, str, str2);
                break;
            case 25:
                IToneConvertService.Stub.Proxy.lambda$toneConverterWithHeader3$3(parcel, str, str2);
                break;
            case 26:
                IToneConvertService.Stub.Proxy.lambda$toneConvertDynamicStyle$4(parcel, str, str2);
                break;
            case 27:
                IToneConvertService.Stub.Proxy.lambda$toneConvertDynamicStyle$5(parcel, str, str2);
                break;
            case 28:
                IToneConvertService.Stub.Proxy.lambda$toneConverterWithHeader$0(parcel, str, str2);
                break;
            default:
                ITranslationService.Stub.Proxy.lambda$translateWithHeader2$1(parcel, str, str2);
                break;
        }
    }
}
