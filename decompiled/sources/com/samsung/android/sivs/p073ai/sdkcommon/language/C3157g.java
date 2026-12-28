package com.samsung.android.sivs.p073ai.sdkcommon.language;

import android.os.Parcel;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntConsumer;

/* JADX INFO: renamed from: com.samsung.android.sivs.ai.sdkcommon.language.g */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3157g implements IntConsumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18626a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Parcel f18627b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map f18628c;

    public /* synthetic */ C3157g(Parcel parcel, HashMap map, int i11) {
        this.f18626a = i11;
        this.f18627b = parcel;
        this.f18628c = map;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i11) {
        switch (this.f18626a) {
            case 0:
                ITranslationService.Stub.lambda$onTransact$1(this.f18627b, this.f18628c, i11);
                break;
            case 1:
                ITranslationService.Stub.lambda$onTransact$2(this.f18627b, this.f18628c, i11);
                break;
            case 2:
                ITranslationService.Stub.lambda$onTransact$3(this.f18627b, this.f18628c, i11);
                break;
            case 3:
                ITranslationService.Stub.lambda$onTransact$4(this.f18627b, this.f18628c, i11);
                break;
            case 4:
                IUsageService.Stub.lambda$onTransact$0(this.f18627b, this.f18628c, i11);
                break;
            case 5:
                IWritingComposerService.Stub.lambda$onTransact$0(this.f18627b, this.f18628c, i11);
                break;
            case 6:
                IWritingComposerService.Stub.lambda$onTransact$1(this.f18627b, this.f18628c, i11);
                break;
            case 7:
                IWritingComposerService.Stub.lambda$onTransact$2(this.f18627b, this.f18628c, i11);
                break;
            case 8:
                IWritingComposerService.Stub.lambda$onTransact$3(this.f18627b, this.f18628c, i11);
                break;
            case 9:
                IWritingComposerService.Stub.lambda$onTransact$4(this.f18627b, this.f18628c, i11);
                break;
            default:
                IWritingComposerService.Stub.lambda$onTransact$5(this.f18627b, this.f18628c, i11);
                break;
        }
    }
}
