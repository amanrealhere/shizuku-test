package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceRunnable;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2994a implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18348a;

    public /* synthetic */ C2994a(int i11) {
        this.f18348a = i11;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f18348a) {
            case 0:
                return LlmServiceRunnable.singleResultMapper((List) obj);
            case 1:
                return LlmServiceRunnable.listResultMapper((List) obj);
            case 2:
                return Integer.valueOf(((List) obj).size());
            default:
                return Integer.valueOf(((Map) obj).size());
        }
    }
}
