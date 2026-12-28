package com.samsung.android.sdk.scs.p071ai.translation;

import com.samsung.android.sivs.p073ai.sdkcommon.translation.LanguageDirection;
import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.translation.h */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3059h implements Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18463a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18464b;

    public /* synthetic */ C3059h(int i11, Object obj) {
        this.f18463a = i11;
        this.f18464b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i11 = this.f18463a;
        Object obj2 = this.f18464b;
        switch (i11) {
            case 0:
                return NeuralTranslator.lambda$getTargetLanguageList$8((String) obj2, (LanguageDirection) obj);
            default:
                return NeuralTranslator.lambda$getAvailableLanguageDirectionStringList$9((LanguageDirectionState) obj2, (Map.Entry) obj);
        }
    }
}
