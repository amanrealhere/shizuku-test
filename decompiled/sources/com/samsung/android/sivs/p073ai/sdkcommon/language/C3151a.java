package com.samsung.android.sivs.p073ai.sdkcommon.language;

import android.os.Parcel;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntConsumer;

/* JADX INFO: renamed from: com.samsung.android.sivs.ai.sdkcommon.language.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3151a implements IntConsumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18611a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Parcel f18612b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map f18613c;

    public /* synthetic */ C3151a(Parcel parcel, HashMap map, int i11) {
        this.f18611a = i11;
        this.f18612b = parcel;
        this.f18613c = map;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i11) {
        switch (this.f18611a) {
            case 0:
                IClassificationService.Stub.lambda$onTransact$0(this.f18612b, this.f18613c, i11);
                break;
            case 1:
                IClassificationService.Stub.lambda$onTransact$1(this.f18612b, this.f18613c, i11);
                break;
            case 2:
                IClassificationService.Stub.lambda$onTransact$2(this.f18612b, this.f18613c, i11);
                break;
            case 3:
                IClassificationService.Stub.lambda$onTransact$3(this.f18612b, this.f18613c, i11);
                break;
            case 4:
                IConfigurationService.Stub.lambda$onTransact$0(this.f18612b, this.f18613c, i11);
                break;
            case 5:
                IConfigurationService.Stub.lambda$onTransact$1(this.f18612b, this.f18613c, i11);
                break;
            case 6:
                IConfigurationService.Stub.lambda$onTransact$2(this.f18612b, this.f18613c, i11);
                break;
            case 7:
                IConfigurationService.Stub.lambda$onTransact$3(this.f18612b, this.f18613c, i11);
                break;
            case 8:
                IConfigurationService.Stub.lambda$onTransact$4(this.f18612b, this.f18613c, i11);
                break;
            case 9:
                IConfigurationService.Stub.lambda$onTransact$5(this.f18612b, this.f18613c, i11);
                break;
            case 10:
                IConfigurationService.Stub.lambda$onTransact$6(this.f18612b, this.f18613c, i11);
                break;
            case 11:
                IConfigurationService.Stub.lambda$onTransact$7(this.f18612b, this.f18613c, i11);
                break;
            case 12:
                IConfigurationService.Stub.lambda$onTransact$8(this.f18612b, this.f18613c, i11);
                break;
            case 13:
                IConfigurationService.Stub.lambda$onTransact$9(this.f18612b, this.f18613c, i11);
                break;
            case 14:
                ICorrectionService.Stub.lambda$onTransact$0(this.f18612b, this.f18613c, i11);
                break;
            case 15:
                ICorrectionService.Stub.lambda$onTransact$1(this.f18612b, this.f18613c, i11);
                break;
            case 16:
                ICorrectionService.Stub.lambda$onTransact$2(this.f18612b, this.f18613c, i11);
                break;
            case 17:
                ICorrectionService.Stub.lambda$onTransact$3(this.f18612b, this.f18613c, i11);
                break;
            case 18:
                IEmojiAugmentationService.Stub.lambda$onTransact$0(this.f18612b, this.f18613c, i11);
                break;
            case 19:
                IEmojiAugmentationService.Stub.lambda$onTransact$1(this.f18612b, this.f18613c, i11);
                break;
            case 20:
                IEmojiAugmentationService.Stub.lambda$onTransact$2(this.f18612b, this.f18613c, i11);
                break;
            case 21:
                IEmojiAugmentationService.Stub.lambda$onTransact$3(this.f18612b, this.f18613c, i11);
                break;
            case 22:
                IExtractionService.Stub.lambda$onTransact$0(this.f18612b, this.f18613c, i11);
                break;
            case 23:
                IExtractionService.Stub.lambda$onTransact$1(this.f18612b, this.f18613c, i11);
                break;
            case 24:
                IExtractionService.Stub.lambda$onTransact$2(this.f18612b, this.f18613c, i11);
                break;
            case 25:
                IExtractionService.Stub.lambda$onTransact$3(this.f18612b, this.f18613c, i11);
                break;
            case 26:
                IExtractionService.Stub.lambda$onTransact$4(this.f18612b, this.f18613c, i11);
                break;
            case 27:
                IExtractionService.Stub.lambda$onTransact$5(this.f18612b, this.f18613c, i11);
                break;
            case 28:
                IExtractionService.Stub.lambda$onTransact$6(this.f18612b, this.f18613c, i11);
                break;
            default:
                IExtractionService.Stub.lambda$onTransact$7(this.f18612b, this.f18613c, i11);
                break;
        }
    }
}
