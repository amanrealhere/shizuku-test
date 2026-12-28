package com.samsung.android.sivs.p073ai.sdkcommon.language;

import android.os.Parcel;
import java.util.function.BiConsumer;

/* JADX INFO: renamed from: com.samsung.android.sivs.ai.sdkcommon.language.d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3154d implements BiConsumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18619a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Parcel f18620b;

    public /* synthetic */ C3154d(Parcel parcel, int i11) {
        this.f18619a = i11;
        this.f18620b = parcel;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i11 = this.f18619a;
        String str = (String) obj;
        String str2 = (String) obj2;
        Parcel parcel = this.f18620b;
        switch (i11) {
            case 0:
                IExtractionService.Stub.Proxy.lambda$extractorMultiModal$6(parcel, str, str2);
                break;
            case 1:
                IExtractionService.Stub.Proxy.lambda$extractorMultiModal$7(parcel, str, str2);
                break;
            case 2:
                IFormatConversionService.Stub.Proxy.lambda$convert$0(parcel, str, str2);
                break;
            case 3:
                IFormatConversionService.Stub.Proxy.lambda$convert$1(parcel, str, str2);
                break;
            case 4:
                IGenericService.Stub.Proxy.lambda$genericWithHeader3$2(parcel, str, str2);
                break;
            case 5:
                IGenericService.Stub.Proxy.lambda$genericWithHeader3$3(parcel, str, str2);
                break;
            case 6:
                IGenericService.Stub.Proxy.lambda$genericWithHeader$0(parcel, str, str2);
                break;
            case 7:
                IGenericService.Stub.Proxy.lambda$genericWithHeader2$1(parcel, str, str2);
                break;
            case 8:
                ILlmClientService.Stub.Proxy.lambda$requestWithParams$0(parcel, str, str2);
                break;
            case 9:
                ILlmClientService.Stub.Proxy.lambda$requestWithParams$1(parcel, str, str2);
                break;
            case 10:
                INotesOrganizationService.Stub.Proxy.lambda$organizeWithHeader$0(parcel, str, str2);
                break;
            case 11:
                INotesOrganizationService.Stub.Proxy.lambda$organizeWithType$1(parcel, str, str2);
                break;
            case 12:
                INotesOrganizationService.Stub.Proxy.lambda$organizeWithType3$3(parcel, str, str2);
                break;
            case 13:
                INotesOrganizationService.Stub.Proxy.lambda$organizeWithType3$4(parcel, str, str2);
                break;
            case 14:
                INotesOrganizationService.Stub.Proxy.lambda$organizeWithType2$2(parcel, str, str2);
                break;
            case 15:
                ISmartCaptureService.Stub.Proxy.lambda$captureWithHeader$0(parcel, str, str2);
                break;
            case 16:
                ISmartCoverService.Stub.Proxy.lambda$coverWithHeader$0(parcel, str, str2);
                break;
            case 17:
                ISmartCoverService.Stub.Proxy.lambda$coverWithHeader3$2(parcel, str, str2);
                break;
            case 18:
                ISmartCoverService.Stub.Proxy.lambda$coverWithHeader3$3(parcel, str, str2);
                break;
            case 19:
                ISmartCoverService.Stub.Proxy.lambda$coverWithHeader2$1(parcel, str, str2);
                break;
            case 20:
                ISmartReplyService.Stub.Proxy.lambda$replyWithCategory$5(parcel, str, str2);
                break;
            case 21:
                ISmartReplyService.Stub.Proxy.lambda$replyWithCategory$6(parcel, str, str2);
                break;
            case 22:
                ISmartReplyService.Stub.Proxy.lambda$replyWithHeader$0(parcel, str, str2);
                break;
            case 23:
                ISmartReplyService.Stub.Proxy.lambda$replyWithHeader2$1(parcel, str, str2);
                break;
            case 24:
                ISmartReplyService.Stub.Proxy.lambda$identifyLanguage$4(parcel, str, str2);
                break;
            case 25:
                ISmartReplyService.Stub.Proxy.lambda$replyWithHeader3$2(parcel, str, str2);
                break;
            case 26:
                ISmartReplyService.Stub.Proxy.lambda$replyWithHeader3$3(parcel, str, str2);
                break;
            case 27:
                ISpacClientService.Stub.Proxy.lambda$requestWithAppInfo$0(parcel, str, str2);
                break;
            case 28:
                ISuggestionService.Stub.Proxy.lambda$suggestionWithHeaderOnDevice$3(parcel, str, str2);
                break;
            default:
                ISuggestionService.Stub.Proxy.lambda$suggestionWithParams$12(parcel, str, str2);
                break;
        }
    }
}
