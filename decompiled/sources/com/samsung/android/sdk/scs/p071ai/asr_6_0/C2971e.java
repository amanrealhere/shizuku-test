package com.samsung.android.sdk.scs.p071ai.asr_6_0;

import com.samsung.android.scs.p069ai.sdkcommon.asr.ServerFeature;
import com.samsung.android.scs.p069ai.sdkcommon.asr.ServerInfo;
import com.samsung.android.scs.p069ai.sdkcommon.asr.ServerType;
import java.util.function.Predicate;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr_6_0.e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2971e implements Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18329a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18330b;

    public /* synthetic */ C2971e(int i11, Object obj) {
        this.f18329a = i11;
        this.f18330b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i11 = this.f18329a;
        Object obj2 = this.f18330b;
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
