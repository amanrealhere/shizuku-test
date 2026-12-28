package com.samsung.android.sivs.p073ai.sdkcommon.language;

import android.os.Parcel;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntConsumer;

/* JADX INFO: renamed from: com.samsung.android.sivs.ai.sdkcommon.language.e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3155e implements IntConsumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18621a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Parcel f18622b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map f18623c;

    public /* synthetic */ C3155e(Parcel parcel, HashMap map, int i11) {
        this.f18621a = i11;
        this.f18622b = parcel;
        this.f18623c = map;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i11) {
        switch (this.f18621a) {
            case 0:
                ISuggestionService.Stub.lambda$onTransact$8(this.f18622b, this.f18623c, i11);
                break;
            case 1:
                ISuggestionService.Stub.lambda$onTransact$9(this.f18622b, this.f18623c, i11);
                break;
            case 2:
                ISuggestionService.Stub.lambda$onTransact$10(this.f18622b, this.f18623c, i11);
                break;
            case 3:
                ISuggestionService.Stub.lambda$onTransact$11(this.f18622b, this.f18623c, i11);
                break;
            case 4:
                ISuggestionService.Stub.lambda$onTransact$12(this.f18622b, this.f18623c, i11);
                break;
            case 5:
                ISuggestionService.Stub.lambda$onTransact$1(this.f18622b, this.f18623c, i11);
                break;
            case 6:
                ISuggestionService.Stub.lambda$onTransact$2(this.f18622b, this.f18623c, i11);
                break;
            case 7:
                ISuggestionService.Stub.lambda$onTransact$3(this.f18622b, this.f18623c, i11);
                break;
            case 8:
                ISuggestionService.Stub.lambda$onTransact$4(this.f18622b, this.f18623c, i11);
                break;
            case 9:
                ISuggestionService.Stub.lambda$onTransact$5(this.f18622b, this.f18623c, i11);
                break;
            case 10:
                ISuggestionService.Stub.lambda$onTransact$6(this.f18622b, this.f18623c, i11);
                break;
            case 11:
                ISuggestionServiceForExternal.Stub.lambda$onTransact$0(this.f18622b, this.f18623c, i11);
                break;
            case 12:
                ISuggestionServiceForExternal.Stub.lambda$onTransact$1(this.f18622b, this.f18623c, i11);
                break;
            case 13:
                ISuggestionServiceForExternal.Stub.lambda$onTransact$2(this.f18622b, this.f18623c, i11);
                break;
            case 14:
                ISummarizationService.Stub.lambda$onTransact$0(this.f18622b, this.f18623c, i11);
                break;
            case 15:
                ISummarizationService.Stub.lambda$onTransact$1(this.f18622b, this.f18623c, i11);
                break;
            case 16:
                ISummarizationService.Stub.lambda$onTransact$2(this.f18622b, this.f18623c, i11);
                break;
            case 17:
                ISummarizationService.Stub.lambda$onTransact$3(this.f18622b, this.f18623c, i11);
                break;
            case 18:
                ISummarizationService.Stub.lambda$onTransact$4(this.f18622b, this.f18623c, i11);
                break;
            case 19:
                ISummarizationService.Stub.lambda$onTransact$5(this.f18622b, this.f18623c, i11);
                break;
            case 20:
                ISummarizationService.Stub.lambda$onTransact$6(this.f18622b, this.f18623c, i11);
                break;
            case 21:
                ISummarizationService.Stub.lambda$onTransact$7(this.f18622b, this.f18623c, i11);
                break;
            case 22:
                ISummarizationService.Stub.lambda$onTransact$8(this.f18622b, this.f18623c, i11);
                break;
            case 23:
                IToneConvertService.Stub.lambda$onTransact$0(this.f18622b, this.f18623c, i11);
                break;
            case 24:
                IToneConvertService.Stub.lambda$onTransact$1(this.f18622b, this.f18623c, i11);
                break;
            case 25:
                IToneConvertService.Stub.lambda$onTransact$2(this.f18622b, this.f18623c, i11);
                break;
            case 26:
                IToneConvertService.Stub.lambda$onTransact$3(this.f18622b, this.f18623c, i11);
                break;
            case 27:
                IToneConvertService.Stub.lambda$onTransact$4(this.f18622b, this.f18623c, i11);
                break;
            case 28:
                IToneConvertService.Stub.lambda$onTransact$5(this.f18622b, this.f18623c, i11);
                break;
            default:
                ITranslationService.Stub.lambda$onTransact$0(this.f18622b, this.f18623c, i11);
                break;
        }
    }
}
