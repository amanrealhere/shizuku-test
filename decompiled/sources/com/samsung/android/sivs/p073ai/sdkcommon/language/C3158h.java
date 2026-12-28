package com.samsung.android.sivs.p073ai.sdkcommon.language;

import android.os.Parcel;
import java.util.function.BiConsumer;

/* JADX INFO: renamed from: com.samsung.android.sivs.ai.sdkcommon.language.h */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3158h implements BiConsumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18629a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Parcel f18630b;

    public /* synthetic */ C3158h(Parcel parcel, int i11) {
        this.f18629a = i11;
        this.f18630b = parcel;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i11 = this.f18629a;
        String str = (String) obj;
        String str2 = (String) obj2;
        Parcel parcel = this.f18630b;
        switch (i11) {
            case 0:
                ITranslationService.Stub.Proxy.lambda$translateWithHeader2$2(parcel, str, str2);
                break;
            case 1:
                ITranslationService.Stub.Proxy.lambda$interpret$3(parcel, str, str2);
                break;
            case 2:
                ITranslationService.Stub.Proxy.lambda$interpret$4(parcel, str, str2);
                break;
            case 3:
                ITranslationService.Stub.Proxy.lambda$translateWithHeader$0(parcel, str, str2);
                break;
            case 4:
                IUsageService.Stub.Proxy.lambda$usageWithHeader$0(parcel, str, str2);
                break;
            case 5:
                IWritingComposerService.Stub.Proxy.lambda$composeDynamicStyle$2(parcel, str, str2);
                break;
            case 6:
                IWritingComposerService.Stub.Proxy.lambda$composeDynamicStyle$3(parcel, str, str2);
                break;
            case 7:
                IWritingComposerService.Stub.Proxy.lambda$compose$0(parcel, str, str2);
                break;
            case 8:
                IWritingComposerService.Stub.Proxy.lambda$compose$1(parcel, str, str2);
                break;
            case 9:
                IWritingComposerService.Stub.Proxy.lambda$compose2$4(parcel, str, str2);
                break;
            default:
                IWritingComposerService.Stub.Proxy.lambda$compose2$5(parcel, str, str2);
                break;
        }
    }
}
