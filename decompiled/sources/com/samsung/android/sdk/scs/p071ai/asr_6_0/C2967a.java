package com.samsung.android.sdk.scs.p071ai.asr_6_0;

import com.samsung.android.scs.p069ai.sdkcommon.asr.BTCLocaleInfo;
import com.samsung.android.scs.p069ai.sdkcommon.asr.LocaleInfo;
import com.samsung.android.scs.p069ai.sdkcommon.asr.ServerInfo;
import java.util.Objects;
import java.util.function.Predicate;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr_6_0.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2967a implements Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18324a;

    public /* synthetic */ C2967a(int i11) {
        this.f18324a = i11;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f18324a) {
            case 0:
                return Objects.nonNull((LocaleInfo) obj);
            case 1:
                return Objects.nonNull((BTCLocaleInfo) obj);
            case 2:
                return Environment.lambda$getSupportedBTCLocaleInfosFromCP$19((BTCLocaleInfo) obj);
            default:
                return Objects.nonNull((ServerInfo) obj);
        }
    }
}
