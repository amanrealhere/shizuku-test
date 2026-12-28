package com.samsung.android.sivs.p073ai.sdkcommon.language;

import android.os.Parcel;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntConsumer;

/* JADX INFO: renamed from: com.samsung.android.sivs.ai.sdkcommon.language.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3153c implements IntConsumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18616a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Parcel f18617b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map f18618c;

    public /* synthetic */ C3153c(Parcel parcel, HashMap map, int i11) {
        this.f18616a = i11;
        this.f18617b = parcel;
        this.f18618c = map;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i11) {
        switch (this.f18616a) {
            case 0:
                IExtractionService.Stub.lambda$onTransact$8(this.f18617b, this.f18618c, i11);
                break;
            case 1:
                IExtractionService.Stub.lambda$onTransact$9(this.f18617b, this.f18618c, i11);
                break;
            case 2:
                IFormatConversionService.Stub.lambda$onTransact$0(this.f18617b, this.f18618c, i11);
                break;
            case 3:
                IFormatConversionService.Stub.lambda$onTransact$1(this.f18617b, this.f18618c, i11);
                break;
            case 4:
                IGenericService.Stub.lambda$onTransact$0(this.f18617b, this.f18618c, i11);
                break;
            case 5:
                IGenericService.Stub.lambda$onTransact$1(this.f18617b, this.f18618c, i11);
                break;
            case 6:
                IGenericService.Stub.lambda$onTransact$2(this.f18617b, this.f18618c, i11);
                break;
            case 7:
                IGenericService.Stub.lambda$onTransact$3(this.f18617b, this.f18618c, i11);
                break;
            case 8:
                ILlmClientService.Stub.lambda$onTransact$0(this.f18617b, this.f18618c, i11);
                break;
            case 9:
                ILlmClientService.Stub.lambda$onTransact$1(this.f18617b, this.f18618c, i11);
                break;
            case 10:
                INotesOrganizationService.Stub.lambda$onTransact$0(this.f18617b, this.f18618c, i11);
                break;
            case 11:
                INotesOrganizationService.Stub.lambda$onTransact$1(this.f18617b, this.f18618c, i11);
                break;
            case 12:
                INotesOrganizationService.Stub.lambda$onTransact$2(this.f18617b, this.f18618c, i11);
                break;
            case 13:
                INotesOrganizationService.Stub.lambda$onTransact$3(this.f18617b, this.f18618c, i11);
                break;
            case 14:
                INotesOrganizationService.Stub.lambda$onTransact$4(this.f18617b, this.f18618c, i11);
                break;
            case 15:
                ISmartCaptureService.Stub.lambda$onTransact$0(this.f18617b, this.f18618c, i11);
                break;
            case 16:
                ISmartCoverService.Stub.lambda$onTransact$0(this.f18617b, this.f18618c, i11);
                break;
            case 17:
                ISmartCoverService.Stub.lambda$onTransact$1(this.f18617b, this.f18618c, i11);
                break;
            case 18:
                ISmartCoverService.Stub.lambda$onTransact$2(this.f18617b, this.f18618c, i11);
                break;
            case 19:
                ISmartCoverService.Stub.lambda$onTransact$3(this.f18617b, this.f18618c, i11);
                break;
            case 20:
                ISmartReplyService.Stub.lambda$onTransact$0(this.f18617b, this.f18618c, i11);
                break;
            case 21:
                ISmartReplyService.Stub.lambda$onTransact$1(this.f18617b, this.f18618c, i11);
                break;
            case 22:
                ISmartReplyService.Stub.lambda$onTransact$2(this.f18617b, this.f18618c, i11);
                break;
            case 23:
                ISmartReplyService.Stub.lambda$onTransact$3(this.f18617b, this.f18618c, i11);
                break;
            case 24:
                ISmartReplyService.Stub.lambda$onTransact$4(this.f18617b, this.f18618c, i11);
                break;
            case 25:
                ISmartReplyService.Stub.lambda$onTransact$5(this.f18617b, this.f18618c, i11);
                break;
            case 26:
                ISmartReplyService.Stub.lambda$onTransact$6(this.f18617b, this.f18618c, i11);
                break;
            case 27:
                ISpacClientService.Stub.lambda$onTransact$0(this.f18617b, this.f18618c, i11);
                break;
            case 28:
                ISuggestionService.Stub.lambda$onTransact$0(this.f18617b, this.f18618c, i11);
                break;
            default:
                ISuggestionService.Stub.lambda$onTransact$7(this.f18617b, this.f18618c, i11);
                break;
        }
    }
}
