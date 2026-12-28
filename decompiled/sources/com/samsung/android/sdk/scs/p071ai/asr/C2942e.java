package com.samsung.android.sdk.scs.p071ai.asr;

import com.samsung.android.sivs.p073ai.sdkcommon.asr.ServerFeature;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.ServerInfo;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.ServerType;
import java.util.function.Predicate;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2942e implements Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18293a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18294b;

    public /* synthetic */ C2942e(int i11, Object obj) {
        this.f18293a = i11;
        this.f18294b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i11 = this.f18293a;
        Object obj2 = this.f18294b;
        switch (i11) {
            case 0:
                return ((ExpiringData) obj2).lambda$getOrCompute$2(obj);
            case 1:
                return Environment.lambda$getCurrentServerInfo$10((ServerType) obj2, (ServerInfo) obj);
            default:
                return Environment.lambda$getSupportedServerInfos$12((ServerFeature) obj2, (ServerInfo) obj);
        }
    }
}
