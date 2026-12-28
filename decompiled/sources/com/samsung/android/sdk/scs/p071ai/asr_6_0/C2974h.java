package com.samsung.android.sdk.scs.p071ai.asr_6_0;

import android.content.Context;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr_6_0.h */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2974h implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18335a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18336b;

    public /* synthetic */ C2974h(int i11, Object obj) {
        this.f18335a = i11;
        this.f18336b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i11 = this.f18335a;
        Object obj = this.f18336b;
        switch (i11) {
            case 0:
                return SpeechRecognizerControl.lambda$new$1((Context) obj);
            case 1:
                return Environment.getLangpackConfigInfoFromCP((Context) obj);
            case 2:
                return Environment.lambda$getSupportedLocales$4((Context) obj);
            case 3:
                return Environment.getSupportedBTCLocaleInfosFromCP((Context) obj);
            case 4:
                return Environment.getSupportedServerLists((Context) obj);
            default:
                return ((ExpiringData) obj).lambda$getOrCompute$3();
        }
    }
}
