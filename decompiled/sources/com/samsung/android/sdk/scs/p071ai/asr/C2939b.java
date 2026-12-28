package com.samsung.android.sdk.scs.p071ai.asr;

import com.samsung.android.sivs.p073ai.sdkcommon.asr.BTCLocaleInfo;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.LocaleInfo;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.ServerInfo;
import java.util.ArrayList;
import java.util.Objects;
import java.util.function.Predicate;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2939b implements Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18285a;

    public /* synthetic */ C2939b(int i11) {
        this.f18285a = i11;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f18285a) {
            case 0:
                return Objects.nonNull((ArrayList) obj);
            case 1:
                return Objects.nonNull((LocaleInfo) obj);
            case 2:
                return Objects.nonNull((ServerInfo) obj);
            case 3:
                return Objects.nonNull((BTCLocaleInfo) obj);
            default:
                return Environment.lambda$getSupportedBTCLocaleInfosFromCP$25((BTCLocaleInfo) obj);
        }
    }
}
