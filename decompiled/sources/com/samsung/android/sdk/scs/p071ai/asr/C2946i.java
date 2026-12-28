package com.samsung.android.sdk.scs.p071ai.asr;

import android.content.SharedPreferences;
import com.samsung.android.sdk.scs.p071ai.asr_6_0.Repository;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.ServerFeature;
import java.util.function.Function;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.i */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2946i implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18298a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SharedPreferences f18299b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18300c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Enum f18301d;

    public /* synthetic */ C2946i(Enum r1, SharedPreferences sharedPreferences, String str, int i11) {
        this.f18298a = i11;
        this.f18301d = r1;
        this.f18299b = sharedPreferences;
        this.f18300c = str;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f18298a) {
            case 0:
                return Repository.SharedPrefRepository.lambda$getServerType$1((ServerFeature) this.f18301d, this.f18299b, this.f18300c, (String) obj);
            default:
                return Repository.SharedPrefRepository.lambda$getServerType$1((com.samsung.android.scs.p069ai.sdkcommon.asr.ServerFeature) this.f18301d, this.f18299b, this.f18300c, (String) obj);
        }
    }
}
