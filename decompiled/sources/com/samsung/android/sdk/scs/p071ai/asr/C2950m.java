package com.samsung.android.sdk.scs.p071ai.asr;

import android.content.Context;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.m */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2950m implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18307a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18308b;

    public /* synthetic */ C2950m(int i11, Object obj) {
        this.f18307a = i11;
        this.f18308b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i11 = this.f18307a;
        Object obj = this.f18308b;
        switch (i11) {
            case 0:
                return SpeechRecognizerControl.lambda$new$2((Context) obj);
            case 1:
                return Environment.getSupportedBTCLocaleInfosFromCP((Context) obj);
            case 2:
                return Environment.lambda$getSupportedLocales$4((Context) obj);
            case 3:
                return Environment.getSupportedServerLists((Context) obj);
            case 4:
                return Environment.getLangpackConfigInfoFromCP((Context) obj);
            default:
                return ((ExpiringData) obj).lambda$getOrCompute$3();
        }
    }
}
