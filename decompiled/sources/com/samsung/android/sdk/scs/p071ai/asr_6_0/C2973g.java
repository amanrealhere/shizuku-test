package com.samsung.android.sdk.scs.p071ai.asr_6_0;

import android.content.SharedPreferences;
import com.samsung.android.scs.p069ai.sdkcommon.asr.ServerFeature;
import com.samsung.android.scs.p069ai.sdkcommon.asr.ServerType;
import java.util.function.Function;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr_6_0.g */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2973g implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18332a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18333b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18334c;

    public /* synthetic */ C2973g(ServerType serverType, String str) {
        this.f18334c = serverType;
        this.f18333b = str;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f18332a) {
            case 0:
                return Repository.SharedPrefRepository.lambda$setServerType$0((ServerType) this.f18334c, this.f18333b, (SharedPreferences.Editor) obj);
            default:
                return Repository.SharedPrefRepository.lambda$getServerType$2(this.f18333b, (ServerFeature) this.f18334c, (SharedPreferences) obj);
        }
    }

    public /* synthetic */ C2973g(String str, ServerFeature serverFeature) {
        this.f18333b = str;
        this.f18334c = serverFeature;
    }
}
