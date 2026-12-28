package com.samsung.android.sdk.scs.p071ai.asr;

import android.content.SharedPreferences;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.ServerFeature;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.ServerType;
import java.util.function.Function;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.j */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2947j implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18302a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18303b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18304c;

    public /* synthetic */ C2947j(ServerType serverType, String str) {
        this.f18304c = serverType;
        this.f18303b = str;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f18302a) {
            case 0:
                return Repository.SharedPrefRepository.lambda$setServerType$0((ServerType) this.f18304c, this.f18303b, (SharedPreferences.Editor) obj);
            default:
                return Repository.SharedPrefRepository.lambda$getServerType$2(this.f18303b, (ServerFeature) this.f18304c, (SharedPreferences) obj);
        }
    }

    public /* synthetic */ C2947j(String str, ServerFeature serverFeature) {
        this.f18303b = str;
        this.f18304c = serverFeature;
    }
}
